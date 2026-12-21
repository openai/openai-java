package com.openai.services.beta.agents

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.JsonNode
import com.openai.core.http.Headers
import com.openai.core.jsonMapper
import com.openai.errors.BadRequestException
import com.openai.models.beta.agents.*
import com.openai.models.beta.agents.sessions.SessionCreateParams
import com.openai.models.beta.agents.sessions.SessionRetrieveParams
import com.openai.models.beta.agents.sessions.events.EventCreateParams
import com.openai.models.beta.agents.sessions.events.EventStreamParams
import java.util.UUID
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.CompletionStage
import java.util.concurrent.ExecutionException
import java.util.function.Function
import kotlin.jvm.optionals.getOrNull

private fun SessionCreateParams.expectsTurn(): Boolean {
    if (!_input().isMissing() && !_input().isNull()) return true

    val events = _events()
    val typed = events.asKnown().getOrNull()
    if (typed != null) return typed.any { it.isAgentSessionInputMessage() }

    // Raw JSON events can start the same turn without a typed input.
    return events.asArray().orElse(emptyList()).any { event ->
        event.asObject().getOrNull()?.get("type")?.asString()?.getOrNull() ==
            "agent.session.input.message"
    }
}

internal class AgentSessionStreamSupport
private constructor(
    private val params: AgentSessionStreamParams?,
    private val handlers: Map<String, Function<Map<String, Any?>, CompletionStage<*>>>,
    private val headers: Headers,
    private val expectsTurn: Boolean = true,
) {
    constructor(params: AgentSessionStreamParams) : this(params, params.handlers, params.headers)

    constructor(
        handlers: AgentToolHandlers,
        creation: SessionCreateParams,
    ) : this(
        null,
        handlers.handlers,
        creation._headers().toBuilder().remove("Idempotency-Key").build(),
        expectsTurn = creation.expectsTurn(),
    )

    private val onToolError = params?.onToolError
    private var sessionId = params?.sessionId
    private val mapper = jsonMapper()
    private val inputKey = params?.idempotencyKey ?: UUID.randomUUID().toString()
    private val eventIds = linkedSetOf<String>()
    private val handledCalls = hashSetOf<Pair<String, String>>()
    private var turnId: String? = null
    private var turnEnded = false
    private var budgetPaused = false

    fun retrieveParams() =
        SessionRetrieveParams.builder()
            .sessionId(checkNotNull(sessionId) { "Creation stream has not identified its session" })
            .putAllAdditionalHeaders(headers)
            .build()

    fun streamParams() =
        EventStreamParams.builder()
            .sessionId(checkNotNull(sessionId) { "Creation stream has not identified its session" })
            .putAllAdditionalHeaders(headers)
            .build()

    fun inputParams() =
        EventCreateParams.builder()
            .sessionId(checkNotNull(sessionId) { "Creation stream has not identified its session" })
            .idempotencyKey(inputKey)
            .putAllAdditionalHeaders(headers)
            .addAgentSessionInputMessageEvent(checkNotNull(params).input)
            .build()

    fun checkIdle(session: AgentSession) {
        require(session.statusOrThrow() == AgentSession.Status.IDLE) {
            "stream requires an idle session; use events().streamStreaming() to follow an active session"
        }
    }

    fun accept(event: AgentSessionEvent): Boolean {
        val frame = mapper.valueToTree<JsonNode>(event)
        val budgetReached = frame.path("type").textValue() == "agent.session.budget_reached"
        val budgetSessionId =
            if (budgetReached)
                frame.path("session").path("id").textValue()?.takeIf { it.isNotEmpty() }
            else null
        if (sessionId == null) {
            sessionId =
                event.created().getOrNull()?.sessionOrThrow()?.idOrThrow() ?: budgetSessionId
        }
        if (!eventIds.add(frame.path("event_id").asText())) return false
        if (eventIds.size > 1024)
            eventIds.iterator().let {
                it.next()
                it.remove()
            }
        val snapshot = frame.path("session")
        if (
            sessionId != null &&
                snapshot.path("id").textValue() == sessionId &&
                (budgetReached || snapshot.hasNonNull("status"))
        ) {
            budgetPaused = budgetReached
        }
        event.turnCreated().getOrNull()?.let {
            if (turnId == null && !it.turnOrThrow().subagentId().isPresent) {
                turnId = it.turnIdOrThrow()
                sessionId = sessionId ?: frame.path("session_id").textValue()
            }
        }
        val ended =
            event.turnCompleted().getOrNull()?.turnIdOrThrow()
                ?: event.turnFailed().getOrNull()?.turnIdOrThrow()
                ?: event.turnCancelled().getOrNull()?.turnIdOrThrow()
        if (turnId != null && ended == turnId) turnEnded = true
        return true
    }

    fun terminal(event: AgentSessionEvent) =
        event.isFailed() ||
            (event.isExpired() &&
                !sessionId.isNullOrEmpty() &&
                event.asExpired().session().getOrNull()?.id()?.getOrNull() == sessionId) ||
            (sessionId?.isNotEmpty() == true &&
                (turnId == null || turnEnded) &&
                mapper.valueToTree<JsonNode>(event).let {
                    it.path("type").textValue() == "agent.session.budget_reached" &&
                        it.path("session").path("id").textValue() == sessionId
                }) ||
            (event.isIdle() && (!expectsTurn || turnEnded))

    fun result(event: AgentSessionEvent): CompletableFuture<EventCreateParams?> {
        val call =
            event.turnItemAdded().getOrNull()?.itemOrThrow()?.functionCall()?.getOrNull()
                ?: return CompletableFuture.completedFuture(null)
        val handler = handlers[call.nameOrThrow()] ?: return CompletableFuture.completedFuture(null)
        checkNotNull(sessionId) { "Creation stream has not identified its session" }
        if (!handledCalls.add(call.turnIdOrThrow() to call.callIdOrThrow()))
            return CompletableFuture.completedFuture(null)
        var stage = AgentToolError.Stage.ARGUMENTS
        val output =
            try {
                val raw = mapper.valueToTree<JsonNode>(call._arguments())
                val args = if (raw.isTextual) mapper.readTree(raw.asText()) else raw
                require(args.isObject) { "Function arguments must be a JSON object" }
                // convertValue recursively copies objects and lists so handlers cannot mutate
                // events.
                val copy = mapper.convertValue(args, object : TypeReference<Map<String, Any?>>() {})
                stage = AgentToolError.Stage.EXECUTION
                handler.apply(copy).toCompletableFuture()
            } catch (error: Exception) {
                CompletableFuture<Any?>().apply { completeExceptionally(error) }
            }
        val future =
            output.handle { value, error ->
                val result =
                    AgentSessionInputParam.AgentSessionInputToolResult.builder()
                        .turnId(call.turnIdOrThrow())
                        .callId(call.callIdOrThrow())
                var failure = error?.let(::unwrap)
                if (failure == null)
                    try {
                        stage = AgentToolError.Stage.OUTPUT
                        result
                            .success(true)
                            .output(
                                when (value) {
                                    null -> null
                                    is String -> AgentFunctionCallOutputParam.ofString(value)
                                    is Map<*, *> ->
                                        AgentFunctionCallOutputParam.ofString(
                                            mapper.writeValueAsString(value)
                                        )
                                    is AgentFunctionCallOutputParam -> value
                                    is List<*> ->
                                        AgentFunctionCallOutputParam.ofInputContentParams(
                                            value.map { it as InputContentParam }
                                        )
                                    else -> throw IllegalArgumentException()
                                }
                            )
                        mapper.writeValueAsString(result.build())
                    } catch (conversionError: Exception) {
                        failure = conversionError
                    }
                failure?.let { failure ->
                    val original =
                        if (failure is AgentToolArgumentException) failure.original else failure
                    val failureStage =
                        if (failure is AgentToolArgumentException) AgentToolError.Stage.ARGUMENTS
                        else stage
                    try {
                        onToolError?.accept(
                            AgentToolError(
                                original,
                                call.nameOrThrow(),
                                checkNotNull(sessionId),
                                call.turnIdOrThrow(),
                                call.callIdOrThrow(),
                                failureStage,
                            )
                        )
                    } catch (_: Exception) {
                        // An observer cannot prevent delivery of the original tool failure.
                    }
                    result
                        .success(false)
                        .output(null as AgentFunctionCallOutputParam?)
                        .error("Tool handler failed.")
                }
                EventCreateParams.builder()
                    .sessionId(
                        checkNotNull(sessionId) { "Creation stream has not identified its session" }
                    )
                    .idempotencyKey(UUID.randomUUID().toString())
                    .putAllAdditionalHeaders(headers)
                    .addEvent(result.build())
                    .build()
            }
        future.whenComplete { _, _ -> if (future.isCancelled) output.cancel(true) }
        return future
    }

    fun pendingCallRace(error: Throwable, result: EventCreateParams): Boolean {
        val cause = unwrap(error)
        if (cause !is BadRequestException) return false
        val body = mapper.valueToTree<JsonNode>(cause.body())
        return body.path("code").asText() == "invalid_request_error" &&
            body.path("message").asText() ==
                "Unknown pending tool call: ${result.eventsOrThrow().single().asAgentSessionInputToolResult().callIdOrThrow()}"
    }

    fun checkStreamEnd() {
        check(budgetPaused) { "Session event stream ended before the turn reached idle or failed" }
    }
}

internal fun unwrap(error: Throwable): Throwable =
    if ((error is CompletionException || error is ExecutionException) && error.cause != null)
        unwrap(error.cause!!)
    else error
