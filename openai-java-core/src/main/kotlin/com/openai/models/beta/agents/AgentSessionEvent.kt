// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluation
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** An event emitted by a Managed Agents session. */
@JsonDeserialize(using = AgentSessionEvent.Deserializer::class)
@JsonSerialize(using = AgentSessionEvent.Serializer::class)
class AgentSessionEvent
private constructor(
    private val outcomeSet: AgentSessionOutcomeSet? = null,
    private val outcomeCleared: AgentSessionOutcomeCleared? = null,
    private val outcomeEvaluationStarted: AgentSessionOutcomeEvaluationStarted? = null,
    private val outcomeEvaluationHeartbeat: AgentSessionOutcomeEvaluationHeartbeat? = null,
    private val outcomeEvaluationCompleted: AgentSessionOutcomeEvaluationCompleted? = null,
    private val outcomeEvaluationFailed: AgentSessionOutcomeEvaluationFailed? = null,
    private val outcomeEvaluationInterrupted: AgentSessionOutcomeEvaluationInterrupted? = null,
    private val error: AgentSessionErrorEvent? = null,
    private val budgetConsumedPercentage: AgentSessionBudgetConsumedPercentageEvent? = null,
    private val environmentReady: AgentSessionEnvironmentReadyEvent? = null,
    private val environmentSuspended: AgentSessionEnvironmentSuspendedEvent? = null,
    private val environmentExpired: AgentSessionEnvironmentExpiredEvent? = null,
    private val environmentReset: AgentSessionEnvironmentResetEvent? = null,
    private val outputCommandExecutionOutputDelta: AgentOutputCommandExecutionOutputDeltaEvent? =
        null,
    private val created: AgentSessionCreatedEvent? = null,
    private val turnCreated: AgentSessionTurnCreatedEvent? = null,
    private val turnInProgress: AgentSessionTurnInProgressEvent? = null,
    private val turnCompleted: AgentSessionTurnCompletedEvent? = null,
    private val turnFailed: AgentSessionTurnFailedEvent? = null,
    private val turnCancelled: AgentSessionTurnCancelledEvent? = null,
    private val turnItemAdded: AgentSessionTurnItemAddedEvent? = null,
    private val expired: AgentSessionExpiredEvent? = null,
    private val idle: AgentSessionIdleEvent? = null,
    private val budgetReached: AgentSessionBudgetReachedEvent? = null,
    private val inProgress: AgentSessionInProgressEvent? = null,
    private val requiresAction: AgentSessionRequiresActionEvent? = null,
    private val failed: AgentSessionFailedEvent? = null,
    private val environmentPending: AgentSessionEnvironmentPendingEvent? = null,
    private val environmentConnected: AgentSessionEnvironmentConnectedEvent? = null,
    private val environmentDisconnected: AgentSessionEnvironmentDisconnectedEvent? = null,
    private val environmentFailed: AgentSessionEnvironmentFailedEvent? = null,
    private val subagentCreated: AgentSessionSubagentCreatedEvent? = null,
    private val subagentActive: AgentSessionSubagentActiveEvent? = null,
    private val subagentClosed: AgentSessionSubagentClosedEvent? = null,
    private val turnItemDone: AgentSessionTurnItemDoneEvent? = null,
    private val turnContentPartAdded: AgentSessionTurnContentPartAddedEvent? = null,
    private val turnContentPartDone: AgentSessionTurnContentPartDoneEvent? = null,
    private val turnOutputTextDelta: AgentSessionTurnOutputTextDeltaEvent? = null,
    private val turnOutputTextDone: AgentSessionTurnOutputTextDoneEvent? = null,
    private val turnReasoningSummaryPartAdded: AgentSessionTurnReasoningSummaryPartAddedEvent? =
        null,
    private val turnReasoningSummaryPartDone: AgentSessionTurnReasoningSummaryPartDoneEvent? = null,
    private val turnReasoningSummaryTextDelta: AgentSessionTurnReasoningSummaryTextDeltaEvent? =
        null,
    private val turnReasoningSummaryTextDone: AgentSessionTurnReasoningSummaryTextDoneEvent? = null,
    private val _json: JsonValue? = null,
) {

    /** The outcome is available for evaluation lookups, even before the first turn. */
    fun outcomeSet(): Optional<AgentSessionOutcomeSet> = Optional.ofNullable(outcomeSet)

    /** The outcome removed by a clear_outcome command. */
    fun outcomeCleared(): Optional<AgentSessionOutcomeCleared> = Optional.ofNullable(outcomeCleared)

    fun outcomeEvaluationStarted(): Optional<AgentSessionOutcomeEvaluationStarted> =
        Optional.ofNullable(outcomeEvaluationStarted)

    fun outcomeEvaluationHeartbeat(): Optional<AgentSessionOutcomeEvaluationHeartbeat> =
        Optional.ofNullable(outcomeEvaluationHeartbeat)

    fun outcomeEvaluationCompleted(): Optional<AgentSessionOutcomeEvaluationCompleted> =
        Optional.ofNullable(outcomeEvaluationCompleted)

    fun outcomeEvaluationFailed(): Optional<AgentSessionOutcomeEvaluationFailed> =
        Optional.ofNullable(outcomeEvaluationFailed)

    fun outcomeEvaluationInterrupted(): Optional<AgentSessionOutcomeEvaluationInterrupted> =
        Optional.ofNullable(outcomeEvaluationInterrupted)

    /** Emitted when a turn or session fails. */
    fun error(): Optional<AgentSessionErrorEvent> = Optional.ofNullable(error)

    /**
     * Emitted when recorded spend crosses an OpenAI-defined percentage of the session limit. A jump
     * across several thresholds emits only the highest newly crossed threshold.
     */
    fun budgetConsumedPercentage(): Optional<AgentSessionBudgetConsumedPercentageEvent> =
        Optional.ofNullable(budgetConsumedPercentage)

    /** Emitted when a hosted session environment is ready to connect. */
    fun environmentReady(): Optional<AgentSessionEnvironmentReadyEvent> =
        Optional.ofNullable(environmentReady)

    /** Emitted after an idle hosted session environment is checkpointed and stopped. */
    fun environmentSuspended(): Optional<AgentSessionEnvironmentSuspendedEvent> =
        Optional.ofNullable(environmentSuspended)

    /** Emitted after a suspended hosted session environment and its checkpoint expire. */
    fun environmentExpired(): Optional<AgentSessionEnvironmentExpiredEvent> =
        Optional.ofNullable(environmentExpired)

    /**
     * Emitted after a hosted sandbox is replaced. Conversation history survives; changes to the
     * previous sandbox's files and processes do not.
     */
    fun environmentReset(): Optional<AgentSessionEnvironmentResetEvent> =
        Optional.ofNullable(environmentReset)

    /** Emitted when command execution produces an output delta. */
    fun outputCommandExecutionOutputDelta(): Optional<AgentOutputCommandExecutionOutputDeltaEvent> =
        Optional.ofNullable(outputCommandExecutionOutputDelta)

    /** Emitted when a session is created. */
    fun created(): Optional<AgentSessionCreatedEvent> = Optional.ofNullable(created)

    /** Emitted when a turn is created. */
    fun turnCreated(): Optional<AgentSessionTurnCreatedEvent> = Optional.ofNullable(turnCreated)

    /** Emitted when a turn starts running. */
    fun turnInProgress(): Optional<AgentSessionTurnInProgressEvent> =
        Optional.ofNullable(turnInProgress)

    /** Emitted when a turn completes. */
    fun turnCompleted(): Optional<AgentSessionTurnCompletedEvent> =
        Optional.ofNullable(turnCompleted)

    /** Emitted when a turn fails. */
    fun turnFailed(): Optional<AgentSessionTurnFailedEvent> = Optional.ofNullable(turnFailed)

    /** Emitted when a turn is cancelled. */
    fun turnCancelled(): Optional<AgentSessionTurnCancelledEvent> =
        Optional.ofNullable(turnCancelled)

    /** Emitted when an item is added to a turn. */
    fun turnItemAdded(): Optional<AgentSessionTurnItemAddedEvent> =
        Optional.ofNullable(turnItemAdded)

    /** Emitted before the stream closes when the session expires. */
    fun expired(): Optional<AgentSessionExpiredEvent> = Optional.ofNullable(expired)

    /** Emitted when a session becomes idle. */
    fun idle(): Optional<AgentSessionIdleEvent> = Optional.ofNullable(idle)

    /** Emitted when a session pauses because its spending limit was reached. */
    fun budgetReached(): Optional<AgentSessionBudgetReachedEvent> =
        Optional.ofNullable(budgetReached)

    /** Emitted when a session starts processing a turn. */
    fun inProgress(): Optional<AgentSessionInProgressEvent> = Optional.ofNullable(inProgress)

    /** Emitted when a session is waiting for one or more required actions. */
    fun requiresAction(): Optional<AgentSessionRequiresActionEvent> =
        Optional.ofNullable(requiresAction)

    /** Emitted when a session fails. */
    fun failed(): Optional<AgentSessionFailedEvent> = Optional.ofNullable(failed)

    /** Emitted while a session environment is being prepared. */
    fun environmentPending(): Optional<AgentSessionEnvironmentPendingEvent> =
        Optional.ofNullable(environmentPending)

    /** Emitted when a session environment connects. */
    fun environmentConnected(): Optional<AgentSessionEnvironmentConnectedEvent> =
        Optional.ofNullable(environmentConnected)

    /** Emitted when a session environment disconnects. */
    fun environmentDisconnected(): Optional<AgentSessionEnvironmentDisconnectedEvent> =
        Optional.ofNullable(environmentDisconnected)

    /** Emitted when a session environment fails. */
    fun environmentFailed(): Optional<AgentSessionEnvironmentFailedEvent> =
        Optional.ofNullable(environmentFailed)

    /** Emitted when a subagent is created. */
    fun subagentCreated(): Optional<AgentSessionSubagentCreatedEvent> =
        Optional.ofNullable(subagentCreated)

    /** Emitted when a closed subagent successfully resumes. */
    fun subagentActive(): Optional<AgentSessionSubagentActiveEvent> =
        Optional.ofNullable(subagentActive)

    /** Emitted when a subagent is closed. */
    fun subagentClosed(): Optional<AgentSessionSubagentClosedEvent> =
        Optional.ofNullable(subagentClosed)

    /** Emitted when an output item is complete. */
    fun turnItemDone(): Optional<AgentSessionTurnItemDoneEvent> = Optional.ofNullable(turnItemDone)

    /** Emitted when an output text content part is added. */
    fun turnContentPartAdded(): Optional<AgentSessionTurnContentPartAddedEvent> =
        Optional.ofNullable(turnContentPartAdded)

    /** Emitted when an output content part is complete. */
    fun turnContentPartDone(): Optional<AgentSessionTurnContentPartDoneEvent> =
        Optional.ofNullable(turnContentPartDone)

    /** Emitted when text is appended to an output text content part. */
    fun turnOutputTextDelta(): Optional<AgentSessionTurnOutputTextDeltaEvent> =
        Optional.ofNullable(turnOutputTextDelta)

    /** Emitted when an output text content part is complete. */
    fun turnOutputTextDone(): Optional<AgentSessionTurnOutputTextDoneEvent> =
        Optional.ofNullable(turnOutputTextDone)

    /** Emitted when a reasoning summary content part is added. */
    fun turnReasoningSummaryPartAdded(): Optional<AgentSessionTurnReasoningSummaryPartAddedEvent> =
        Optional.ofNullable(turnReasoningSummaryPartAdded)

    /** Emitted when a reasoning summary part is complete. */
    fun turnReasoningSummaryPartDone(): Optional<AgentSessionTurnReasoningSummaryPartDoneEvent> =
        Optional.ofNullable(turnReasoningSummaryPartDone)

    /** Emitted when text is appended to a reasoning summary. */
    fun turnReasoningSummaryTextDelta(): Optional<AgentSessionTurnReasoningSummaryTextDeltaEvent> =
        Optional.ofNullable(turnReasoningSummaryTextDelta)

    /** Emitted when a reasoning summary content part is complete. */
    fun turnReasoningSummaryTextDone(): Optional<AgentSessionTurnReasoningSummaryTextDoneEvent> =
        Optional.ofNullable(turnReasoningSummaryTextDone)

    fun isOutcomeSet(): Boolean = outcomeSet != null

    fun isOutcomeCleared(): Boolean = outcomeCleared != null

    fun isOutcomeEvaluationStarted(): Boolean = outcomeEvaluationStarted != null

    fun isOutcomeEvaluationHeartbeat(): Boolean = outcomeEvaluationHeartbeat != null

    fun isOutcomeEvaluationCompleted(): Boolean = outcomeEvaluationCompleted != null

    fun isOutcomeEvaluationFailed(): Boolean = outcomeEvaluationFailed != null

    fun isOutcomeEvaluationInterrupted(): Boolean = outcomeEvaluationInterrupted != null

    fun isError(): Boolean = error != null

    fun isBudgetConsumedPercentage(): Boolean = budgetConsumedPercentage != null

    fun isEnvironmentReady(): Boolean = environmentReady != null

    fun isEnvironmentSuspended(): Boolean = environmentSuspended != null

    fun isEnvironmentExpired(): Boolean = environmentExpired != null

    fun isEnvironmentReset(): Boolean = environmentReset != null

    fun isOutputCommandExecutionOutputDelta(): Boolean = outputCommandExecutionOutputDelta != null

    fun isCreated(): Boolean = created != null

    fun isTurnCreated(): Boolean = turnCreated != null

    fun isTurnInProgress(): Boolean = turnInProgress != null

    fun isTurnCompleted(): Boolean = turnCompleted != null

    fun isTurnFailed(): Boolean = turnFailed != null

    fun isTurnCancelled(): Boolean = turnCancelled != null

    fun isTurnItemAdded(): Boolean = turnItemAdded != null

    fun isExpired(): Boolean = expired != null

    fun isIdle(): Boolean = idle != null

    fun isBudgetReached(): Boolean = budgetReached != null

    fun isInProgress(): Boolean = inProgress != null

    fun isRequiresAction(): Boolean = requiresAction != null

    fun isFailed(): Boolean = failed != null

    fun isEnvironmentPending(): Boolean = environmentPending != null

    fun isEnvironmentConnected(): Boolean = environmentConnected != null

    fun isEnvironmentDisconnected(): Boolean = environmentDisconnected != null

    fun isEnvironmentFailed(): Boolean = environmentFailed != null

    fun isSubagentCreated(): Boolean = subagentCreated != null

    fun isSubagentActive(): Boolean = subagentActive != null

    fun isSubagentClosed(): Boolean = subagentClosed != null

    fun isTurnItemDone(): Boolean = turnItemDone != null

    fun isTurnContentPartAdded(): Boolean = turnContentPartAdded != null

    fun isTurnContentPartDone(): Boolean = turnContentPartDone != null

    fun isTurnOutputTextDelta(): Boolean = turnOutputTextDelta != null

    fun isTurnOutputTextDone(): Boolean = turnOutputTextDone != null

    fun isTurnReasoningSummaryPartAdded(): Boolean = turnReasoningSummaryPartAdded != null

    fun isTurnReasoningSummaryPartDone(): Boolean = turnReasoningSummaryPartDone != null

    fun isTurnReasoningSummaryTextDelta(): Boolean = turnReasoningSummaryTextDelta != null

    fun isTurnReasoningSummaryTextDone(): Boolean = turnReasoningSummaryTextDone != null

    /** The outcome is available for evaluation lookups, even before the first turn. */
    fun asOutcomeSet(): AgentSessionOutcomeSet = outcomeSet.getOrThrow("outcomeSet")

    /** The outcome removed by a clear_outcome command. */
    fun asOutcomeCleared(): AgentSessionOutcomeCleared = outcomeCleared.getOrThrow("outcomeCleared")

    fun asOutcomeEvaluationStarted(): AgentSessionOutcomeEvaluationStarted =
        outcomeEvaluationStarted.getOrThrow("outcomeEvaluationStarted")

    fun asOutcomeEvaluationHeartbeat(): AgentSessionOutcomeEvaluationHeartbeat =
        outcomeEvaluationHeartbeat.getOrThrow("outcomeEvaluationHeartbeat")

    fun asOutcomeEvaluationCompleted(): AgentSessionOutcomeEvaluationCompleted =
        outcomeEvaluationCompleted.getOrThrow("outcomeEvaluationCompleted")

    fun asOutcomeEvaluationFailed(): AgentSessionOutcomeEvaluationFailed =
        outcomeEvaluationFailed.getOrThrow("outcomeEvaluationFailed")

    fun asOutcomeEvaluationInterrupted(): AgentSessionOutcomeEvaluationInterrupted =
        outcomeEvaluationInterrupted.getOrThrow("outcomeEvaluationInterrupted")

    /** Emitted when a turn or session fails. */
    fun asError(): AgentSessionErrorEvent = error.getOrThrow("error")

    /**
     * Emitted when recorded spend crosses an OpenAI-defined percentage of the session limit. A jump
     * across several thresholds emits only the highest newly crossed threshold.
     */
    fun asBudgetConsumedPercentage(): AgentSessionBudgetConsumedPercentageEvent =
        budgetConsumedPercentage.getOrThrow("budgetConsumedPercentage")

    /** Emitted when a hosted session environment is ready to connect. */
    fun asEnvironmentReady(): AgentSessionEnvironmentReadyEvent =
        environmentReady.getOrThrow("environmentReady")

    /** Emitted after an idle hosted session environment is checkpointed and stopped. */
    fun asEnvironmentSuspended(): AgentSessionEnvironmentSuspendedEvent =
        environmentSuspended.getOrThrow("environmentSuspended")

    /** Emitted after a suspended hosted session environment and its checkpoint expire. */
    fun asEnvironmentExpired(): AgentSessionEnvironmentExpiredEvent =
        environmentExpired.getOrThrow("environmentExpired")

    /**
     * Emitted after a hosted sandbox is replaced. Conversation history survives; changes to the
     * previous sandbox's files and processes do not.
     */
    fun asEnvironmentReset(): AgentSessionEnvironmentResetEvent =
        environmentReset.getOrThrow("environmentReset")

    /** Emitted when command execution produces an output delta. */
    fun asOutputCommandExecutionOutputDelta(): AgentOutputCommandExecutionOutputDeltaEvent =
        outputCommandExecutionOutputDelta.getOrThrow("outputCommandExecutionOutputDelta")

    /** Emitted when a session is created. */
    fun asCreated(): AgentSessionCreatedEvent = created.getOrThrow("created")

    /** Emitted when a turn is created. */
    fun asTurnCreated(): AgentSessionTurnCreatedEvent = turnCreated.getOrThrow("turnCreated")

    /** Emitted when a turn starts running. */
    fun asTurnInProgress(): AgentSessionTurnInProgressEvent =
        turnInProgress.getOrThrow("turnInProgress")

    /** Emitted when a turn completes. */
    fun asTurnCompleted(): AgentSessionTurnCompletedEvent =
        turnCompleted.getOrThrow("turnCompleted")

    /** Emitted when a turn fails. */
    fun asTurnFailed(): AgentSessionTurnFailedEvent = turnFailed.getOrThrow("turnFailed")

    /** Emitted when a turn is cancelled. */
    fun asTurnCancelled(): AgentSessionTurnCancelledEvent =
        turnCancelled.getOrThrow("turnCancelled")

    /** Emitted when an item is added to a turn. */
    fun asTurnItemAdded(): AgentSessionTurnItemAddedEvent =
        turnItemAdded.getOrThrow("turnItemAdded")

    /** Emitted before the stream closes when the session expires. */
    fun asExpired(): AgentSessionExpiredEvent = expired.getOrThrow("expired")

    /** Emitted when a session becomes idle. */
    fun asIdle(): AgentSessionIdleEvent = idle.getOrThrow("idle")

    /** Emitted when a session pauses because its spending limit was reached. */
    fun asBudgetReached(): AgentSessionBudgetReachedEvent =
        budgetReached.getOrThrow("budgetReached")

    /** Emitted when a session starts processing a turn. */
    fun asInProgress(): AgentSessionInProgressEvent = inProgress.getOrThrow("inProgress")

    /** Emitted when a session is waiting for one or more required actions. */
    fun asRequiresAction(): AgentSessionRequiresActionEvent =
        requiresAction.getOrThrow("requiresAction")

    /** Emitted when a session fails. */
    fun asFailed(): AgentSessionFailedEvent = failed.getOrThrow("failed")

    /** Emitted while a session environment is being prepared. */
    fun asEnvironmentPending(): AgentSessionEnvironmentPendingEvent =
        environmentPending.getOrThrow("environmentPending")

    /** Emitted when a session environment connects. */
    fun asEnvironmentConnected(): AgentSessionEnvironmentConnectedEvent =
        environmentConnected.getOrThrow("environmentConnected")

    /** Emitted when a session environment disconnects. */
    fun asEnvironmentDisconnected(): AgentSessionEnvironmentDisconnectedEvent =
        environmentDisconnected.getOrThrow("environmentDisconnected")

    /** Emitted when a session environment fails. */
    fun asEnvironmentFailed(): AgentSessionEnvironmentFailedEvent =
        environmentFailed.getOrThrow("environmentFailed")

    /** Emitted when a subagent is created. */
    fun asSubagentCreated(): AgentSessionSubagentCreatedEvent =
        subagentCreated.getOrThrow("subagentCreated")

    /** Emitted when a closed subagent successfully resumes. */
    fun asSubagentActive(): AgentSessionSubagentActiveEvent =
        subagentActive.getOrThrow("subagentActive")

    /** Emitted when a subagent is closed. */
    fun asSubagentClosed(): AgentSessionSubagentClosedEvent =
        subagentClosed.getOrThrow("subagentClosed")

    /** Emitted when an output item is complete. */
    fun asTurnItemDone(): AgentSessionTurnItemDoneEvent = turnItemDone.getOrThrow("turnItemDone")

    /** Emitted when an output text content part is added. */
    fun asTurnContentPartAdded(): AgentSessionTurnContentPartAddedEvent =
        turnContentPartAdded.getOrThrow("turnContentPartAdded")

    /** Emitted when an output content part is complete. */
    fun asTurnContentPartDone(): AgentSessionTurnContentPartDoneEvent =
        turnContentPartDone.getOrThrow("turnContentPartDone")

    /** Emitted when text is appended to an output text content part. */
    fun asTurnOutputTextDelta(): AgentSessionTurnOutputTextDeltaEvent =
        turnOutputTextDelta.getOrThrow("turnOutputTextDelta")

    /** Emitted when an output text content part is complete. */
    fun asTurnOutputTextDone(): AgentSessionTurnOutputTextDoneEvent =
        turnOutputTextDone.getOrThrow("turnOutputTextDone")

    /** Emitted when a reasoning summary content part is added. */
    fun asTurnReasoningSummaryPartAdded(): AgentSessionTurnReasoningSummaryPartAddedEvent =
        turnReasoningSummaryPartAdded.getOrThrow("turnReasoningSummaryPartAdded")

    /** Emitted when a reasoning summary part is complete. */
    fun asTurnReasoningSummaryPartDone(): AgentSessionTurnReasoningSummaryPartDoneEvent =
        turnReasoningSummaryPartDone.getOrThrow("turnReasoningSummaryPartDone")

    /** Emitted when text is appended to a reasoning summary. */
    fun asTurnReasoningSummaryTextDelta(): AgentSessionTurnReasoningSummaryTextDeltaEvent =
        turnReasoningSummaryTextDelta.getOrThrow("turnReasoningSummaryTextDelta")

    /** Emitted when a reasoning summary content part is complete. */
    fun asTurnReasoningSummaryTextDone(): AgentSessionTurnReasoningSummaryTextDoneEvent =
        turnReasoningSummaryTextDone.getOrThrow("turnReasoningSummaryTextDone")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.openai.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = agentSessionEvent.accept(new AgentSessionEvent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitOutcomeSet(AgentSessionOutcomeSet outcomeSet) {
     *         return Optional.of(outcomeSet.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            outcomeSet != null -> visitor.visitOutcomeSet(outcomeSet)
            outcomeCleared != null -> visitor.visitOutcomeCleared(outcomeCleared)
            outcomeEvaluationStarted != null ->
                visitor.visitOutcomeEvaluationStarted(outcomeEvaluationStarted)
            outcomeEvaluationHeartbeat != null ->
                visitor.visitOutcomeEvaluationHeartbeat(outcomeEvaluationHeartbeat)
            outcomeEvaluationCompleted != null ->
                visitor.visitOutcomeEvaluationCompleted(outcomeEvaluationCompleted)
            outcomeEvaluationFailed != null ->
                visitor.visitOutcomeEvaluationFailed(outcomeEvaluationFailed)
            outcomeEvaluationInterrupted != null ->
                visitor.visitOutcomeEvaluationInterrupted(outcomeEvaluationInterrupted)
            error != null -> visitor.visitError(error)
            budgetConsumedPercentage != null ->
                visitor.visitBudgetConsumedPercentage(budgetConsumedPercentage)
            environmentReady != null -> visitor.visitEnvironmentReady(environmentReady)
            environmentSuspended != null -> visitor.visitEnvironmentSuspended(environmentSuspended)
            environmentExpired != null -> visitor.visitEnvironmentExpired(environmentExpired)
            environmentReset != null -> visitor.visitEnvironmentReset(environmentReset)
            outputCommandExecutionOutputDelta != null ->
                visitor.visitOutputCommandExecutionOutputDelta(outputCommandExecutionOutputDelta)
            created != null -> visitor.visitCreated(created)
            turnCreated != null -> visitor.visitTurnCreated(turnCreated)
            turnInProgress != null -> visitor.visitTurnInProgress(turnInProgress)
            turnCompleted != null -> visitor.visitTurnCompleted(turnCompleted)
            turnFailed != null -> visitor.visitTurnFailed(turnFailed)
            turnCancelled != null -> visitor.visitTurnCancelled(turnCancelled)
            turnItemAdded != null -> visitor.visitTurnItemAdded(turnItemAdded)
            expired != null -> visitor.visitExpired(expired)
            idle != null -> visitor.visitIdle(idle)
            budgetReached != null -> visitor.visitBudgetReached(budgetReached)
            inProgress != null -> visitor.visitInProgress(inProgress)
            requiresAction != null -> visitor.visitRequiresAction(requiresAction)
            failed != null -> visitor.visitFailed(failed)
            environmentPending != null -> visitor.visitEnvironmentPending(environmentPending)
            environmentConnected != null -> visitor.visitEnvironmentConnected(environmentConnected)
            environmentDisconnected != null ->
                visitor.visitEnvironmentDisconnected(environmentDisconnected)
            environmentFailed != null -> visitor.visitEnvironmentFailed(environmentFailed)
            subagentCreated != null -> visitor.visitSubagentCreated(subagentCreated)
            subagentActive != null -> visitor.visitSubagentActive(subagentActive)
            subagentClosed != null -> visitor.visitSubagentClosed(subagentClosed)
            turnItemDone != null -> visitor.visitTurnItemDone(turnItemDone)
            turnContentPartAdded != null -> visitor.visitTurnContentPartAdded(turnContentPartAdded)
            turnContentPartDone != null -> visitor.visitTurnContentPartDone(turnContentPartDone)
            turnOutputTextDelta != null -> visitor.visitTurnOutputTextDelta(turnOutputTextDelta)
            turnOutputTextDone != null -> visitor.visitTurnOutputTextDone(turnOutputTextDone)
            turnReasoningSummaryPartAdded != null ->
                visitor.visitTurnReasoningSummaryPartAdded(turnReasoningSummaryPartAdded)
            turnReasoningSummaryPartDone != null ->
                visitor.visitTurnReasoningSummaryPartDone(turnReasoningSummaryPartDone)
            turnReasoningSummaryTextDelta != null ->
                visitor.visitTurnReasoningSummaryTextDelta(turnReasoningSummaryTextDelta)
            turnReasoningSummaryTextDone != null ->
                visitor.visitTurnReasoningSummaryTextDone(turnReasoningSummaryTextDone)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): AgentSessionEvent = apply {
        if (validated) {
            return@apply
        }

        when {
            outcomeSet != null -> outcomeSet.validate()
            outcomeCleared != null -> outcomeCleared.validate()
            outcomeEvaluationStarted != null -> outcomeEvaluationStarted.validate()
            outcomeEvaluationHeartbeat != null -> outcomeEvaluationHeartbeat.validate()
            outcomeEvaluationCompleted != null -> outcomeEvaluationCompleted.validate()
            outcomeEvaluationFailed != null -> outcomeEvaluationFailed.validate()
            outcomeEvaluationInterrupted != null -> outcomeEvaluationInterrupted.validate()
            error != null -> error.validate()
            budgetConsumedPercentage != null -> budgetConsumedPercentage.validate()
            environmentReady != null -> environmentReady.validate()
            environmentSuspended != null -> environmentSuspended.validate()
            environmentExpired != null -> environmentExpired.validate()
            environmentReset != null -> environmentReset.validate()
            outputCommandExecutionOutputDelta != null ->
                outputCommandExecutionOutputDelta.validate()
            created != null -> created.validate()
            turnCreated != null -> turnCreated.validate()
            turnInProgress != null -> turnInProgress.validate()
            turnCompleted != null -> turnCompleted.validate()
            turnFailed != null -> turnFailed.validate()
            turnCancelled != null -> turnCancelled.validate()
            turnItemAdded != null -> turnItemAdded.validate()
            expired != null -> expired.validate()
            idle != null -> idle.validate()
            budgetReached != null -> budgetReached.validate()
            inProgress != null -> inProgress.validate()
            requiresAction != null -> requiresAction.validate()
            failed != null -> failed.validate()
            environmentPending != null -> environmentPending.validate()
            environmentConnected != null -> environmentConnected.validate()
            environmentDisconnected != null -> environmentDisconnected.validate()
            environmentFailed != null -> environmentFailed.validate()
            subagentCreated != null -> subagentCreated.validate()
            subagentActive != null -> subagentActive.validate()
            subagentClosed != null -> subagentClosed.validate()
            turnItemDone != null -> turnItemDone.validate()
            turnContentPartAdded != null -> turnContentPartAdded.validate()
            turnContentPartDone != null -> turnContentPartDone.validate()
            turnOutputTextDelta != null -> turnOutputTextDelta.validate()
            turnOutputTextDone != null -> turnOutputTextDone.validate()
            turnReasoningSummaryPartAdded != null -> turnReasoningSummaryPartAdded.validate()
            turnReasoningSummaryPartDone != null -> turnReasoningSummaryPartDone.validate()
            turnReasoningSummaryTextDelta != null -> turnReasoningSummaryTextDelta.validate()
            turnReasoningSummaryTextDone != null -> turnReasoningSummaryTextDone.validate()
            else -> throw OpenAIInvalidDataException("Unknown AgentSessionEvent")
        }
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: OpenAIInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        when {
            outcomeSet != null -> outcomeSet.validity()
            outcomeCleared != null -> outcomeCleared.validity()
            outcomeEvaluationStarted != null -> outcomeEvaluationStarted.validity()
            outcomeEvaluationHeartbeat != null -> outcomeEvaluationHeartbeat.validity()
            outcomeEvaluationCompleted != null -> outcomeEvaluationCompleted.validity()
            outcomeEvaluationFailed != null -> outcomeEvaluationFailed.validity()
            outcomeEvaluationInterrupted != null -> outcomeEvaluationInterrupted.validity()
            error != null -> error.validity()
            budgetConsumedPercentage != null -> budgetConsumedPercentage.validity()
            environmentReady != null -> environmentReady.validity()
            environmentSuspended != null -> environmentSuspended.validity()
            environmentExpired != null -> environmentExpired.validity()
            environmentReset != null -> environmentReset.validity()
            outputCommandExecutionOutputDelta != null ->
                outputCommandExecutionOutputDelta.validity()
            created != null -> created.validity()
            turnCreated != null -> turnCreated.validity()
            turnInProgress != null -> turnInProgress.validity()
            turnCompleted != null -> turnCompleted.validity()
            turnFailed != null -> turnFailed.validity()
            turnCancelled != null -> turnCancelled.validity()
            turnItemAdded != null -> turnItemAdded.validity()
            expired != null -> expired.validity()
            idle != null -> idle.validity()
            budgetReached != null -> budgetReached.validity()
            inProgress != null -> inProgress.validity()
            requiresAction != null -> requiresAction.validity()
            failed != null -> failed.validity()
            environmentPending != null -> environmentPending.validity()
            environmentConnected != null -> environmentConnected.validity()
            environmentDisconnected != null -> environmentDisconnected.validity()
            environmentFailed != null -> environmentFailed.validity()
            subagentCreated != null -> subagentCreated.validity()
            subagentActive != null -> subagentActive.validity()
            subagentClosed != null -> subagentClosed.validity()
            turnItemDone != null -> turnItemDone.validity()
            turnContentPartAdded != null -> turnContentPartAdded.validity()
            turnContentPartDone != null -> turnContentPartDone.validity()
            turnOutputTextDelta != null -> turnOutputTextDelta.validity()
            turnOutputTextDone != null -> turnOutputTextDone.validity()
            turnReasoningSummaryPartAdded != null -> turnReasoningSummaryPartAdded.validity()
            turnReasoningSummaryPartDone != null -> turnReasoningSummaryPartDone.validity()
            turnReasoningSummaryTextDelta != null -> turnReasoningSummaryTextDelta.validity()
            turnReasoningSummaryTextDone != null -> turnReasoningSummaryTextDone.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentSessionEvent &&
            outcomeSet == other.outcomeSet &&
            outcomeCleared == other.outcomeCleared &&
            outcomeEvaluationStarted == other.outcomeEvaluationStarted &&
            outcomeEvaluationHeartbeat == other.outcomeEvaluationHeartbeat &&
            outcomeEvaluationCompleted == other.outcomeEvaluationCompleted &&
            outcomeEvaluationFailed == other.outcomeEvaluationFailed &&
            outcomeEvaluationInterrupted == other.outcomeEvaluationInterrupted &&
            error == other.error &&
            budgetConsumedPercentage == other.budgetConsumedPercentage &&
            environmentReady == other.environmentReady &&
            environmentSuspended == other.environmentSuspended &&
            environmentExpired == other.environmentExpired &&
            environmentReset == other.environmentReset &&
            outputCommandExecutionOutputDelta == other.outputCommandExecutionOutputDelta &&
            created == other.created &&
            turnCreated == other.turnCreated &&
            turnInProgress == other.turnInProgress &&
            turnCompleted == other.turnCompleted &&
            turnFailed == other.turnFailed &&
            turnCancelled == other.turnCancelled &&
            turnItemAdded == other.turnItemAdded &&
            expired == other.expired &&
            idle == other.idle &&
            budgetReached == other.budgetReached &&
            inProgress == other.inProgress &&
            requiresAction == other.requiresAction &&
            failed == other.failed &&
            environmentPending == other.environmentPending &&
            environmentConnected == other.environmentConnected &&
            environmentDisconnected == other.environmentDisconnected &&
            environmentFailed == other.environmentFailed &&
            subagentCreated == other.subagentCreated &&
            subagentActive == other.subagentActive &&
            subagentClosed == other.subagentClosed &&
            turnItemDone == other.turnItemDone &&
            turnContentPartAdded == other.turnContentPartAdded &&
            turnContentPartDone == other.turnContentPartDone &&
            turnOutputTextDelta == other.turnOutputTextDelta &&
            turnOutputTextDone == other.turnOutputTextDone &&
            turnReasoningSummaryPartAdded == other.turnReasoningSummaryPartAdded &&
            turnReasoningSummaryPartDone == other.turnReasoningSummaryPartDone &&
            turnReasoningSummaryTextDelta == other.turnReasoningSummaryTextDelta &&
            turnReasoningSummaryTextDone == other.turnReasoningSummaryTextDone &&
            (outcomeSet != null ||
                outcomeCleared != null ||
                outcomeEvaluationStarted != null ||
                outcomeEvaluationHeartbeat != null ||
                outcomeEvaluationCompleted != null ||
                outcomeEvaluationFailed != null ||
                outcomeEvaluationInterrupted != null ||
                error != null ||
                budgetConsumedPercentage != null ||
                environmentReady != null ||
                environmentSuspended != null ||
                environmentExpired != null ||
                environmentReset != null ||
                outputCommandExecutionOutputDelta != null ||
                created != null ||
                turnCreated != null ||
                turnInProgress != null ||
                turnCompleted != null ||
                turnFailed != null ||
                turnCancelled != null ||
                turnItemAdded != null ||
                expired != null ||
                idle != null ||
                budgetReached != null ||
                inProgress != null ||
                requiresAction != null ||
                failed != null ||
                environmentPending != null ||
                environmentConnected != null ||
                environmentDisconnected != null ||
                environmentFailed != null ||
                subagentCreated != null ||
                subagentActive != null ||
                subagentClosed != null ||
                turnItemDone != null ||
                turnContentPartAdded != null ||
                turnContentPartDone != null ||
                turnOutputTextDelta != null ||
                turnOutputTextDone != null ||
                turnReasoningSummaryPartAdded != null ||
                turnReasoningSummaryPartDone != null ||
                turnReasoningSummaryTextDelta != null ||
                turnReasoningSummaryTextDone != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            outcomeSet == null &&
                outcomeCleared == null &&
                outcomeEvaluationStarted == null &&
                outcomeEvaluationHeartbeat == null &&
                outcomeEvaluationCompleted == null &&
                outcomeEvaluationFailed == null &&
                outcomeEvaluationInterrupted == null &&
                error == null &&
                budgetConsumedPercentage == null &&
                environmentReady == null &&
                environmentSuspended == null &&
                environmentExpired == null &&
                environmentReset == null &&
                outputCommandExecutionOutputDelta == null &&
                created == null &&
                turnCreated == null &&
                turnInProgress == null &&
                turnCompleted == null &&
                turnFailed == null &&
                turnCancelled == null &&
                turnItemAdded == null &&
                expired == null &&
                idle == null &&
                budgetReached == null &&
                inProgress == null &&
                requiresAction == null &&
                failed == null &&
                environmentPending == null &&
                environmentConnected == null &&
                environmentDisconnected == null &&
                environmentFailed == null &&
                subagentCreated == null &&
                subagentActive == null &&
                subagentClosed == null &&
                turnItemDone == null &&
                turnContentPartAdded == null &&
                turnContentPartDone == null &&
                turnOutputTextDelta == null &&
                turnOutputTextDone == null &&
                turnReasoningSummaryPartAdded == null &&
                turnReasoningSummaryPartDone == null &&
                turnReasoningSummaryTextDelta == null &&
                turnReasoningSummaryTextDone == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                outcomeSet,
                outcomeCleared,
                outcomeEvaluationStarted,
                outcomeEvaluationHeartbeat,
                outcomeEvaluationCompleted,
                outcomeEvaluationFailed,
                outcomeEvaluationInterrupted,
                error,
                budgetConsumedPercentage,
                environmentReady,
                environmentSuspended,
                environmentExpired,
                environmentReset,
                outputCommandExecutionOutputDelta,
                created,
                turnCreated,
                turnInProgress,
                turnCompleted,
                turnFailed,
                turnCancelled,
                turnItemAdded,
                expired,
                idle,
                budgetReached,
                inProgress,
                requiresAction,
                failed,
                environmentPending,
                environmentConnected,
                environmentDisconnected,
                environmentFailed,
                subagentCreated,
                subagentActive,
                subagentClosed,
                turnItemDone,
                turnContentPartAdded,
                turnContentPartDone,
                turnOutputTextDelta,
                turnOutputTextDone,
                turnReasoningSummaryPartAdded,
                turnReasoningSummaryPartDone,
                turnReasoningSummaryTextDelta,
                turnReasoningSummaryTextDone,
            )

    override fun toString(): String =
        when {
            outcomeSet != null -> "AgentSessionEvent{outcomeSet=$outcomeSet}"
            outcomeCleared != null -> "AgentSessionEvent{outcomeCleared=$outcomeCleared}"
            outcomeEvaluationStarted != null ->
                "AgentSessionEvent{outcomeEvaluationStarted=$outcomeEvaluationStarted}"
            outcomeEvaluationHeartbeat != null ->
                "AgentSessionEvent{outcomeEvaluationHeartbeat=$outcomeEvaluationHeartbeat}"
            outcomeEvaluationCompleted != null ->
                "AgentSessionEvent{outcomeEvaluationCompleted=$outcomeEvaluationCompleted}"
            outcomeEvaluationFailed != null ->
                "AgentSessionEvent{outcomeEvaluationFailed=$outcomeEvaluationFailed}"
            outcomeEvaluationInterrupted != null ->
                "AgentSessionEvent{outcomeEvaluationInterrupted=$outcomeEvaluationInterrupted}"
            error != null -> "AgentSessionEvent{error=$error}"
            budgetConsumedPercentage != null ->
                "AgentSessionEvent{budgetConsumedPercentage=$budgetConsumedPercentage}"
            environmentReady != null -> "AgentSessionEvent{environmentReady=$environmentReady}"
            environmentSuspended != null ->
                "AgentSessionEvent{environmentSuspended=$environmentSuspended}"
            environmentExpired != null ->
                "AgentSessionEvent{environmentExpired=$environmentExpired}"
            environmentReset != null -> "AgentSessionEvent{environmentReset=$environmentReset}"
            outputCommandExecutionOutputDelta != null ->
                "AgentSessionEvent{outputCommandExecutionOutputDelta=$outputCommandExecutionOutputDelta}"
            created != null -> "AgentSessionEvent{created=$created}"
            turnCreated != null -> "AgentSessionEvent{turnCreated=$turnCreated}"
            turnInProgress != null -> "AgentSessionEvent{turnInProgress=$turnInProgress}"
            turnCompleted != null -> "AgentSessionEvent{turnCompleted=$turnCompleted}"
            turnFailed != null -> "AgentSessionEvent{turnFailed=$turnFailed}"
            turnCancelled != null -> "AgentSessionEvent{turnCancelled=$turnCancelled}"
            turnItemAdded != null -> "AgentSessionEvent{turnItemAdded=$turnItemAdded}"
            expired != null -> "AgentSessionEvent{expired=$expired}"
            idle != null -> "AgentSessionEvent{idle=$idle}"
            budgetReached != null -> "AgentSessionEvent{budgetReached=$budgetReached}"
            inProgress != null -> "AgentSessionEvent{inProgress=$inProgress}"
            requiresAction != null -> "AgentSessionEvent{requiresAction=$requiresAction}"
            failed != null -> "AgentSessionEvent{failed=$failed}"
            environmentPending != null ->
                "AgentSessionEvent{environmentPending=$environmentPending}"
            environmentConnected != null ->
                "AgentSessionEvent{environmentConnected=$environmentConnected}"
            environmentDisconnected != null ->
                "AgentSessionEvent{environmentDisconnected=$environmentDisconnected}"
            environmentFailed != null -> "AgentSessionEvent{environmentFailed=$environmentFailed}"
            subagentCreated != null -> "AgentSessionEvent{subagentCreated=$subagentCreated}"
            subagentActive != null -> "AgentSessionEvent{subagentActive=$subagentActive}"
            subagentClosed != null -> "AgentSessionEvent{subagentClosed=$subagentClosed}"
            turnItemDone != null -> "AgentSessionEvent{turnItemDone=$turnItemDone}"
            turnContentPartAdded != null ->
                "AgentSessionEvent{turnContentPartAdded=$turnContentPartAdded}"
            turnContentPartDone != null ->
                "AgentSessionEvent{turnContentPartDone=$turnContentPartDone}"
            turnOutputTextDelta != null ->
                "AgentSessionEvent{turnOutputTextDelta=$turnOutputTextDelta}"
            turnOutputTextDone != null ->
                "AgentSessionEvent{turnOutputTextDone=$turnOutputTextDone}"
            turnReasoningSummaryPartAdded != null ->
                "AgentSessionEvent{turnReasoningSummaryPartAdded=$turnReasoningSummaryPartAdded}"
            turnReasoningSummaryPartDone != null ->
                "AgentSessionEvent{turnReasoningSummaryPartDone=$turnReasoningSummaryPartDone}"
            turnReasoningSummaryTextDelta != null ->
                "AgentSessionEvent{turnReasoningSummaryTextDelta=$turnReasoningSummaryTextDelta}"
            turnReasoningSummaryTextDone != null ->
                "AgentSessionEvent{turnReasoningSummaryTextDone=$turnReasoningSummaryTextDone}"
            _json != null -> "AgentSessionEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid AgentSessionEvent")
        }

    companion object {

        /** The outcome is available for evaluation lookups, even before the first turn. */
        @JvmStatic
        fun ofOutcomeSet(outcomeSet: AgentSessionOutcomeSet) =
            AgentSessionEvent(outcomeSet = outcomeSet)

        /** The outcome removed by a clear_outcome command. */
        @JvmStatic
        fun ofOutcomeCleared(outcomeCleared: AgentSessionOutcomeCleared) =
            AgentSessionEvent(outcomeCleared = outcomeCleared)

        @JvmStatic
        fun ofOutcomeEvaluationStarted(
            outcomeEvaluationStarted: AgentSessionOutcomeEvaluationStarted
        ) = AgentSessionEvent(outcomeEvaluationStarted = outcomeEvaluationStarted)

        @JvmStatic
        fun ofOutcomeEvaluationHeartbeat(
            outcomeEvaluationHeartbeat: AgentSessionOutcomeEvaluationHeartbeat
        ) = AgentSessionEvent(outcomeEvaluationHeartbeat = outcomeEvaluationHeartbeat)

        @JvmStatic
        fun ofOutcomeEvaluationCompleted(
            outcomeEvaluationCompleted: AgentSessionOutcomeEvaluationCompleted
        ) = AgentSessionEvent(outcomeEvaluationCompleted = outcomeEvaluationCompleted)

        @JvmStatic
        fun ofOutcomeEvaluationFailed(
            outcomeEvaluationFailed: AgentSessionOutcomeEvaluationFailed
        ) = AgentSessionEvent(outcomeEvaluationFailed = outcomeEvaluationFailed)

        @JvmStatic
        fun ofOutcomeEvaluationInterrupted(
            outcomeEvaluationInterrupted: AgentSessionOutcomeEvaluationInterrupted
        ) = AgentSessionEvent(outcomeEvaluationInterrupted = outcomeEvaluationInterrupted)

        /** Emitted when a turn or session fails. */
        @JvmStatic fun ofError(error: AgentSessionErrorEvent) = AgentSessionEvent(error = error)

        /**
         * Emitted when recorded spend crosses an OpenAI-defined percentage of the session limit. A
         * jump across several thresholds emits only the highest newly crossed threshold.
         */
        @JvmStatic
        fun ofBudgetConsumedPercentage(
            budgetConsumedPercentage: AgentSessionBudgetConsumedPercentageEvent
        ) = AgentSessionEvent(budgetConsumedPercentage = budgetConsumedPercentage)

        /** Emitted when a hosted session environment is ready to connect. */
        @JvmStatic
        fun ofEnvironmentReady(environmentReady: AgentSessionEnvironmentReadyEvent) =
            AgentSessionEvent(environmentReady = environmentReady)

        /** Emitted after an idle hosted session environment is checkpointed and stopped. */
        @JvmStatic
        fun ofEnvironmentSuspended(environmentSuspended: AgentSessionEnvironmentSuspendedEvent) =
            AgentSessionEvent(environmentSuspended = environmentSuspended)

        /** Emitted after a suspended hosted session environment and its checkpoint expire. */
        @JvmStatic
        fun ofEnvironmentExpired(environmentExpired: AgentSessionEnvironmentExpiredEvent) =
            AgentSessionEvent(environmentExpired = environmentExpired)

        /**
         * Emitted after a hosted sandbox is replaced. Conversation history survives; changes to the
         * previous sandbox's files and processes do not.
         */
        @JvmStatic
        fun ofEnvironmentReset(environmentReset: AgentSessionEnvironmentResetEvent) =
            AgentSessionEvent(environmentReset = environmentReset)

        /** Emitted when command execution produces an output delta. */
        @JvmStatic
        fun ofOutputCommandExecutionOutputDelta(
            outputCommandExecutionOutputDelta: AgentOutputCommandExecutionOutputDeltaEvent
        ) = AgentSessionEvent(outputCommandExecutionOutputDelta = outputCommandExecutionOutputDelta)

        /** Emitted when a session is created. */
        @JvmStatic
        fun ofCreated(created: AgentSessionCreatedEvent) = AgentSessionEvent(created = created)

        /** Emitted when a turn is created. */
        @JvmStatic
        fun ofTurnCreated(turnCreated: AgentSessionTurnCreatedEvent) =
            AgentSessionEvent(turnCreated = turnCreated)

        /** Emitted when a turn starts running. */
        @JvmStatic
        fun ofTurnInProgress(turnInProgress: AgentSessionTurnInProgressEvent) =
            AgentSessionEvent(turnInProgress = turnInProgress)

        /** Emitted when a turn completes. */
        @JvmStatic
        fun ofTurnCompleted(turnCompleted: AgentSessionTurnCompletedEvent) =
            AgentSessionEvent(turnCompleted = turnCompleted)

        /** Emitted when a turn fails. */
        @JvmStatic
        fun ofTurnFailed(turnFailed: AgentSessionTurnFailedEvent) =
            AgentSessionEvent(turnFailed = turnFailed)

        /** Emitted when a turn is cancelled. */
        @JvmStatic
        fun ofTurnCancelled(turnCancelled: AgentSessionTurnCancelledEvent) =
            AgentSessionEvent(turnCancelled = turnCancelled)

        /** Emitted when an item is added to a turn. */
        @JvmStatic
        fun ofTurnItemAdded(turnItemAdded: AgentSessionTurnItemAddedEvent) =
            AgentSessionEvent(turnItemAdded = turnItemAdded)

        /** Emitted before the stream closes when the session expires. */
        @JvmStatic
        fun ofExpired(expired: AgentSessionExpiredEvent) = AgentSessionEvent(expired = expired)

        /** Emitted when a session becomes idle. */
        @JvmStatic fun ofIdle(idle: AgentSessionIdleEvent) = AgentSessionEvent(idle = idle)

        /** Emitted when a session pauses because its spending limit was reached. */
        @JvmStatic
        fun ofBudgetReached(budgetReached: AgentSessionBudgetReachedEvent) =
            AgentSessionEvent(budgetReached = budgetReached)

        /** Emitted when a session starts processing a turn. */
        @JvmStatic
        fun ofInProgress(inProgress: AgentSessionInProgressEvent) =
            AgentSessionEvent(inProgress = inProgress)

        /** Emitted when a session is waiting for one or more required actions. */
        @JvmStatic
        fun ofRequiresAction(requiresAction: AgentSessionRequiresActionEvent) =
            AgentSessionEvent(requiresAction = requiresAction)

        /** Emitted when a session fails. */
        @JvmStatic
        fun ofFailed(failed: AgentSessionFailedEvent) = AgentSessionEvent(failed = failed)

        /** Emitted while a session environment is being prepared. */
        @JvmStatic
        fun ofEnvironmentPending(environmentPending: AgentSessionEnvironmentPendingEvent) =
            AgentSessionEvent(environmentPending = environmentPending)

        /** Emitted when a session environment connects. */
        @JvmStatic
        fun ofEnvironmentConnected(environmentConnected: AgentSessionEnvironmentConnectedEvent) =
            AgentSessionEvent(environmentConnected = environmentConnected)

        /** Emitted when a session environment disconnects. */
        @JvmStatic
        fun ofEnvironmentDisconnected(
            environmentDisconnected: AgentSessionEnvironmentDisconnectedEvent
        ) = AgentSessionEvent(environmentDisconnected = environmentDisconnected)

        /** Emitted when a session environment fails. */
        @JvmStatic
        fun ofEnvironmentFailed(environmentFailed: AgentSessionEnvironmentFailedEvent) =
            AgentSessionEvent(environmentFailed = environmentFailed)

        /** Emitted when a subagent is created. */
        @JvmStatic
        fun ofSubagentCreated(subagentCreated: AgentSessionSubagentCreatedEvent) =
            AgentSessionEvent(subagentCreated = subagentCreated)

        /** Emitted when a closed subagent successfully resumes. */
        @JvmStatic
        fun ofSubagentActive(subagentActive: AgentSessionSubagentActiveEvent) =
            AgentSessionEvent(subagentActive = subagentActive)

        /** Emitted when a subagent is closed. */
        @JvmStatic
        fun ofSubagentClosed(subagentClosed: AgentSessionSubagentClosedEvent) =
            AgentSessionEvent(subagentClosed = subagentClosed)

        /** Emitted when an output item is complete. */
        @JvmStatic
        fun ofTurnItemDone(turnItemDone: AgentSessionTurnItemDoneEvent) =
            AgentSessionEvent(turnItemDone = turnItemDone)

        /** Emitted when an output text content part is added. */
        @JvmStatic
        fun ofTurnContentPartAdded(turnContentPartAdded: AgentSessionTurnContentPartAddedEvent) =
            AgentSessionEvent(turnContentPartAdded = turnContentPartAdded)

        /** Emitted when an output content part is complete. */
        @JvmStatic
        fun ofTurnContentPartDone(turnContentPartDone: AgentSessionTurnContentPartDoneEvent) =
            AgentSessionEvent(turnContentPartDone = turnContentPartDone)

        /** Emitted when text is appended to an output text content part. */
        @JvmStatic
        fun ofTurnOutputTextDelta(turnOutputTextDelta: AgentSessionTurnOutputTextDeltaEvent) =
            AgentSessionEvent(turnOutputTextDelta = turnOutputTextDelta)

        /** Emitted when an output text content part is complete. */
        @JvmStatic
        fun ofTurnOutputTextDone(turnOutputTextDone: AgentSessionTurnOutputTextDoneEvent) =
            AgentSessionEvent(turnOutputTextDone = turnOutputTextDone)

        /** Emitted when a reasoning summary content part is added. */
        @JvmStatic
        fun ofTurnReasoningSummaryPartAdded(
            turnReasoningSummaryPartAdded: AgentSessionTurnReasoningSummaryPartAddedEvent
        ) = AgentSessionEvent(turnReasoningSummaryPartAdded = turnReasoningSummaryPartAdded)

        /** Emitted when a reasoning summary part is complete. */
        @JvmStatic
        fun ofTurnReasoningSummaryPartDone(
            turnReasoningSummaryPartDone: AgentSessionTurnReasoningSummaryPartDoneEvent
        ) = AgentSessionEvent(turnReasoningSummaryPartDone = turnReasoningSummaryPartDone)

        /** Emitted when text is appended to a reasoning summary. */
        @JvmStatic
        fun ofTurnReasoningSummaryTextDelta(
            turnReasoningSummaryTextDelta: AgentSessionTurnReasoningSummaryTextDeltaEvent
        ) = AgentSessionEvent(turnReasoningSummaryTextDelta = turnReasoningSummaryTextDelta)

        /** Emitted when a reasoning summary content part is complete. */
        @JvmStatic
        fun ofTurnReasoningSummaryTextDone(
            turnReasoningSummaryTextDone: AgentSessionTurnReasoningSummaryTextDoneEvent
        ) = AgentSessionEvent(turnReasoningSummaryTextDone = turnReasoningSummaryTextDone)
    }

    /**
     * An interface that defines how to map each variant of [AgentSessionEvent] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /** The outcome is available for evaluation lookups, even before the first turn. */
        fun visitOutcomeSet(outcomeSet: AgentSessionOutcomeSet): T =
            unknown(JsonValue.from(outcomeSet))

        /** The outcome removed by a clear_outcome command. */
        fun visitOutcomeCleared(outcomeCleared: AgentSessionOutcomeCleared): T =
            unknown(JsonValue.from(outcomeCleared))

        fun visitOutcomeEvaluationStarted(
            outcomeEvaluationStarted: AgentSessionOutcomeEvaluationStarted
        ): T = unknown(JsonValue.from(outcomeEvaluationStarted))

        fun visitOutcomeEvaluationHeartbeat(
            outcomeEvaluationHeartbeat: AgentSessionOutcomeEvaluationHeartbeat
        ): T = unknown(JsonValue.from(outcomeEvaluationHeartbeat))

        fun visitOutcomeEvaluationCompleted(
            outcomeEvaluationCompleted: AgentSessionOutcomeEvaluationCompleted
        ): T = unknown(JsonValue.from(outcomeEvaluationCompleted))

        fun visitOutcomeEvaluationFailed(
            outcomeEvaluationFailed: AgentSessionOutcomeEvaluationFailed
        ): T = unknown(JsonValue.from(outcomeEvaluationFailed))

        fun visitOutcomeEvaluationInterrupted(
            outcomeEvaluationInterrupted: AgentSessionOutcomeEvaluationInterrupted
        ): T = unknown(JsonValue.from(outcomeEvaluationInterrupted))

        /** Emitted when a turn or session fails. */
        fun visitError(error: AgentSessionErrorEvent): T = unknown(JsonValue.from(error))

        /**
         * Emitted when recorded spend crosses an OpenAI-defined percentage of the session limit. A
         * jump across several thresholds emits only the highest newly crossed threshold.
         */
        fun visitBudgetConsumedPercentage(
            budgetConsumedPercentage: AgentSessionBudgetConsumedPercentageEvent
        ): T = unknown(JsonValue.from(budgetConsumedPercentage))

        /** Emitted when a hosted session environment is ready to connect. */
        fun visitEnvironmentReady(environmentReady: AgentSessionEnvironmentReadyEvent): T =
            unknown(JsonValue.from(environmentReady))

        /** Emitted after an idle hosted session environment is checkpointed and stopped. */
        fun visitEnvironmentSuspended(
            environmentSuspended: AgentSessionEnvironmentSuspendedEvent
        ): T = unknown(JsonValue.from(environmentSuspended))

        /** Emitted after a suspended hosted session environment and its checkpoint expire. */
        fun visitEnvironmentExpired(environmentExpired: AgentSessionEnvironmentExpiredEvent): T =
            unknown(JsonValue.from(environmentExpired))

        /**
         * Emitted after a hosted sandbox is replaced. Conversation history survives; changes to the
         * previous sandbox's files and processes do not.
         */
        fun visitEnvironmentReset(environmentReset: AgentSessionEnvironmentResetEvent): T =
            unknown(JsonValue.from(environmentReset))

        /** Emitted when command execution produces an output delta. */
        fun visitOutputCommandExecutionOutputDelta(
            outputCommandExecutionOutputDelta: AgentOutputCommandExecutionOutputDeltaEvent
        ): T = unknown(JsonValue.from(outputCommandExecutionOutputDelta))

        /** Emitted when a session is created. */
        fun visitCreated(created: AgentSessionCreatedEvent): T = unknown(JsonValue.from(created))

        /** Emitted when a turn is created. */
        fun visitTurnCreated(turnCreated: AgentSessionTurnCreatedEvent): T =
            unknown(JsonValue.from(turnCreated))

        /** Emitted when a turn starts running. */
        fun visitTurnInProgress(turnInProgress: AgentSessionTurnInProgressEvent): T =
            unknown(JsonValue.from(turnInProgress))

        /** Emitted when a turn completes. */
        fun visitTurnCompleted(turnCompleted: AgentSessionTurnCompletedEvent): T =
            unknown(JsonValue.from(turnCompleted))

        /** Emitted when a turn fails. */
        fun visitTurnFailed(turnFailed: AgentSessionTurnFailedEvent): T =
            unknown(JsonValue.from(turnFailed))

        /** Emitted when a turn is cancelled. */
        fun visitTurnCancelled(turnCancelled: AgentSessionTurnCancelledEvent): T =
            unknown(JsonValue.from(turnCancelled))

        /** Emitted when an item is added to a turn. */
        fun visitTurnItemAdded(turnItemAdded: AgentSessionTurnItemAddedEvent): T =
            unknown(JsonValue.from(turnItemAdded))

        /** Emitted before the stream closes when the session expires. */
        fun visitExpired(expired: AgentSessionExpiredEvent): T = unknown(JsonValue.from(expired))

        /** Emitted when a session becomes idle. */
        fun visitIdle(idle: AgentSessionIdleEvent): T = unknown(JsonValue.from(idle))

        /** Emitted when a session pauses because its spending limit was reached. */
        fun visitBudgetReached(budgetReached: AgentSessionBudgetReachedEvent): T =
            unknown(JsonValue.from(budgetReached))

        /** Emitted when a session starts processing a turn. */
        fun visitInProgress(inProgress: AgentSessionInProgressEvent): T =
            unknown(JsonValue.from(inProgress))

        /** Emitted when a session is waiting for one or more required actions. */
        fun visitRequiresAction(requiresAction: AgentSessionRequiresActionEvent): T =
            unknown(JsonValue.from(requiresAction))

        /** Emitted when a session fails. */
        fun visitFailed(failed: AgentSessionFailedEvent): T = unknown(JsonValue.from(failed))

        /** Emitted while a session environment is being prepared. */
        fun visitEnvironmentPending(environmentPending: AgentSessionEnvironmentPendingEvent): T =
            unknown(JsonValue.from(environmentPending))

        /** Emitted when a session environment connects. */
        fun visitEnvironmentConnected(
            environmentConnected: AgentSessionEnvironmentConnectedEvent
        ): T = unknown(JsonValue.from(environmentConnected))

        /** Emitted when a session environment disconnects. */
        fun visitEnvironmentDisconnected(
            environmentDisconnected: AgentSessionEnvironmentDisconnectedEvent
        ): T = unknown(JsonValue.from(environmentDisconnected))

        /** Emitted when a session environment fails. */
        fun visitEnvironmentFailed(environmentFailed: AgentSessionEnvironmentFailedEvent): T =
            unknown(JsonValue.from(environmentFailed))

        /** Emitted when a subagent is created. */
        fun visitSubagentCreated(subagentCreated: AgentSessionSubagentCreatedEvent): T =
            unknown(JsonValue.from(subagentCreated))

        /** Emitted when a closed subagent successfully resumes. */
        fun visitSubagentActive(subagentActive: AgentSessionSubagentActiveEvent): T =
            unknown(JsonValue.from(subagentActive))

        /** Emitted when a subagent is closed. */
        fun visitSubagentClosed(subagentClosed: AgentSessionSubagentClosedEvent): T =
            unknown(JsonValue.from(subagentClosed))

        /** Emitted when an output item is complete. */
        fun visitTurnItemDone(turnItemDone: AgentSessionTurnItemDoneEvent): T =
            unknown(JsonValue.from(turnItemDone))

        /** Emitted when an output text content part is added. */
        fun visitTurnContentPartAdded(
            turnContentPartAdded: AgentSessionTurnContentPartAddedEvent
        ): T = unknown(JsonValue.from(turnContentPartAdded))

        /** Emitted when an output content part is complete. */
        fun visitTurnContentPartDone(turnContentPartDone: AgentSessionTurnContentPartDoneEvent): T =
            unknown(JsonValue.from(turnContentPartDone))

        /** Emitted when text is appended to an output text content part. */
        fun visitTurnOutputTextDelta(turnOutputTextDelta: AgentSessionTurnOutputTextDeltaEvent): T =
            unknown(JsonValue.from(turnOutputTextDelta))

        /** Emitted when an output text content part is complete. */
        fun visitTurnOutputTextDone(turnOutputTextDone: AgentSessionTurnOutputTextDoneEvent): T =
            unknown(JsonValue.from(turnOutputTextDone))

        /** Emitted when a reasoning summary content part is added. */
        fun visitTurnReasoningSummaryPartAdded(
            turnReasoningSummaryPartAdded: AgentSessionTurnReasoningSummaryPartAddedEvent
        ): T = unknown(JsonValue.from(turnReasoningSummaryPartAdded))

        /** Emitted when a reasoning summary part is complete. */
        fun visitTurnReasoningSummaryPartDone(
            turnReasoningSummaryPartDone: AgentSessionTurnReasoningSummaryPartDoneEvent
        ): T = unknown(JsonValue.from(turnReasoningSummaryPartDone))

        /** Emitted when text is appended to a reasoning summary. */
        fun visitTurnReasoningSummaryTextDelta(
            turnReasoningSummaryTextDelta: AgentSessionTurnReasoningSummaryTextDeltaEvent
        ): T = unknown(JsonValue.from(turnReasoningSummaryTextDelta))

        /** Emitted when a reasoning summary content part is complete. */
        fun visitTurnReasoningSummaryTextDone(
            turnReasoningSummaryTextDone: AgentSessionTurnReasoningSummaryTextDoneEvent
        ): T = unknown(JsonValue.from(turnReasoningSummaryTextDone))

        /**
         * Maps an unknown variant of [AgentSessionEvent] to a value of type [T].
         *
         * An instance of [AgentSessionEvent] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown AgentSessionEvent")
        }
    }

    internal class Deserializer : BaseDeserializer<AgentSessionEvent>(AgentSessionEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): AgentSessionEvent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "agent.session.outcome.set" -> {
                    return tryDeserialize(node, AgentSessionOutcomeSet::class.javaObjectType)?.let {
                        AgentSessionEvent(outcomeSet = it, _json = json)
                    } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.cleared" -> {
                    return tryDeserialize(node, AgentSessionOutcomeCleared::class.javaObjectType)
                        ?.let { AgentSessionEvent(outcomeCleared = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.evaluation.started" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionOutcomeEvaluationStarted::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(outcomeEvaluationStarted = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.evaluation.heartbeat" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionOutcomeEvaluationHeartbeat::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(outcomeEvaluationHeartbeat = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.evaluation.completed" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionOutcomeEvaluationCompleted::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(outcomeEvaluationCompleted = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.evaluation.failed" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionOutcomeEvaluationFailed::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(outcomeEvaluationFailed = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.outcome.evaluation.interrupted" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionOutcomeEvaluationInterrupted::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(outcomeEvaluationInterrupted = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "error" -> {
                    return tryDeserialize(node, AgentSessionErrorEvent::class.javaObjectType)?.let {
                        AgentSessionEvent(error = it, _json = json)
                    } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.budget_consumed_percentage" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionBudgetConsumedPercentageEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(budgetConsumedPercentage = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.ready" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentReadyEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentReady = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.suspended" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentSuspendedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentSuspended = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.expired" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentExpiredEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentExpired = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.reset" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentResetEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentReset = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.output.command_execution_output.delta" -> {
                    return tryDeserialize(
                            node,
                            AgentOutputCommandExecutionOutputDeltaEvent::class.javaObjectType,
                        )
                        ?.let {
                            AgentSessionEvent(outputCommandExecutionOutputDelta = it, _json = json)
                        } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.created" -> {
                    return tryDeserialize(node, AgentSessionCreatedEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(created = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.created" -> {
                    return tryDeserialize(node, AgentSessionTurnCreatedEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(turnCreated = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.in_progress" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnInProgressEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnInProgress = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.completed" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnCompletedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnCompleted = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.failed" -> {
                    return tryDeserialize(node, AgentSessionTurnFailedEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(turnFailed = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.cancelled" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnCancelledEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnCancelled = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.item.added" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnItemAddedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnItemAdded = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.expired" -> {
                    return tryDeserialize(node, AgentSessionExpiredEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(expired = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.idle" -> {
                    return tryDeserialize(node, AgentSessionIdleEvent::class.javaObjectType)?.let {
                        AgentSessionEvent(idle = it, _json = json)
                    } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.budget_reached" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionBudgetReachedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(budgetReached = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.in_progress" -> {
                    return tryDeserialize(node, AgentSessionInProgressEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(inProgress = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.requires_action" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionRequiresActionEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(requiresAction = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.failed" -> {
                    return tryDeserialize(node, AgentSessionFailedEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(failed = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.pending" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentPendingEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentPending = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.connected" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentConnectedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentConnected = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.disconnected" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentDisconnectedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentDisconnected = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.environment.failed" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionEnvironmentFailedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(environmentFailed = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.subagent.created" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionSubagentCreatedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(subagentCreated = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.subagent.active" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionSubagentActiveEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(subagentActive = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.subagent.closed" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionSubagentClosedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(subagentClosed = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.item.done" -> {
                    return tryDeserialize(node, AgentSessionTurnItemDoneEvent::class.javaObjectType)
                        ?.let { AgentSessionEvent(turnItemDone = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.content_part.added" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnContentPartAddedEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnContentPartAdded = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.content_part.done" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnContentPartDoneEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnContentPartDone = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.output_text.delta" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnOutputTextDeltaEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnOutputTextDelta = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.output_text.done" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnOutputTextDoneEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnOutputTextDone = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.reasoning_summary_part.added" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnReasoningSummaryPartAddedEvent::class.javaObjectType,
                        )
                        ?.let {
                            AgentSessionEvent(turnReasoningSummaryPartAdded = it, _json = json)
                        } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.reasoning_summary_part.done" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnReasoningSummaryPartDoneEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnReasoningSummaryPartDone = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.reasoning_summary_text.delta" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnReasoningSummaryTextDeltaEvent::class.javaObjectType,
                        )
                        ?.let {
                            AgentSessionEvent(turnReasoningSummaryTextDelta = it, _json = json)
                        } ?: AgentSessionEvent(_json = json)
                }
                "agent.session.turn.reasoning_summary_text.done" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionTurnReasoningSummaryTextDoneEvent::class.javaObjectType,
                        )
                        ?.let { AgentSessionEvent(turnReasoningSummaryTextDone = it, _json = json) }
                        ?: AgentSessionEvent(_json = json)
                }
            }

            return AgentSessionEvent(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<AgentSessionEvent>(AgentSessionEvent::class) {

        override fun serialize(
            value: AgentSessionEvent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.outcomeSet != null -> generator.writeObject(value.outcomeSet)
                value.outcomeCleared != null -> generator.writeObject(value.outcomeCleared)
                value.outcomeEvaluationStarted != null ->
                    generator.writeObject(value.outcomeEvaluationStarted)
                value.outcomeEvaluationHeartbeat != null ->
                    generator.writeObject(value.outcomeEvaluationHeartbeat)
                value.outcomeEvaluationCompleted != null ->
                    generator.writeObject(value.outcomeEvaluationCompleted)
                value.outcomeEvaluationFailed != null ->
                    generator.writeObject(value.outcomeEvaluationFailed)
                value.outcomeEvaluationInterrupted != null ->
                    generator.writeObject(value.outcomeEvaluationInterrupted)
                value.error != null -> generator.writeObject(value.error)
                value.budgetConsumedPercentage != null ->
                    generator.writeObject(value.budgetConsumedPercentage)
                value.environmentReady != null -> generator.writeObject(value.environmentReady)
                value.environmentSuspended != null ->
                    generator.writeObject(value.environmentSuspended)
                value.environmentExpired != null -> generator.writeObject(value.environmentExpired)
                value.environmentReset != null -> generator.writeObject(value.environmentReset)
                value.outputCommandExecutionOutputDelta != null ->
                    generator.writeObject(value.outputCommandExecutionOutputDelta)
                value.created != null -> generator.writeObject(value.created)
                value.turnCreated != null -> generator.writeObject(value.turnCreated)
                value.turnInProgress != null -> generator.writeObject(value.turnInProgress)
                value.turnCompleted != null -> generator.writeObject(value.turnCompleted)
                value.turnFailed != null -> generator.writeObject(value.turnFailed)
                value.turnCancelled != null -> generator.writeObject(value.turnCancelled)
                value.turnItemAdded != null -> generator.writeObject(value.turnItemAdded)
                value.expired != null -> generator.writeObject(value.expired)
                value.idle != null -> generator.writeObject(value.idle)
                value.budgetReached != null -> generator.writeObject(value.budgetReached)
                value.inProgress != null -> generator.writeObject(value.inProgress)
                value.requiresAction != null -> generator.writeObject(value.requiresAction)
                value.failed != null -> generator.writeObject(value.failed)
                value.environmentPending != null -> generator.writeObject(value.environmentPending)
                value.environmentConnected != null ->
                    generator.writeObject(value.environmentConnected)
                value.environmentDisconnected != null ->
                    generator.writeObject(value.environmentDisconnected)
                value.environmentFailed != null -> generator.writeObject(value.environmentFailed)
                value.subagentCreated != null -> generator.writeObject(value.subagentCreated)
                value.subagentActive != null -> generator.writeObject(value.subagentActive)
                value.subagentClosed != null -> generator.writeObject(value.subagentClosed)
                value.turnItemDone != null -> generator.writeObject(value.turnItemDone)
                value.turnContentPartAdded != null ->
                    generator.writeObject(value.turnContentPartAdded)
                value.turnContentPartDone != null ->
                    generator.writeObject(value.turnContentPartDone)
                value.turnOutputTextDelta != null ->
                    generator.writeObject(value.turnOutputTextDelta)
                value.turnOutputTextDone != null -> generator.writeObject(value.turnOutputTextDone)
                value.turnReasoningSummaryPartAdded != null ->
                    generator.writeObject(value.turnReasoningSummaryPartAdded)
                value.turnReasoningSummaryPartDone != null ->
                    generator.writeObject(value.turnReasoningSummaryPartDone)
                value.turnReasoningSummaryTextDelta != null ->
                    generator.writeObject(value.turnReasoningSummaryTextDelta)
                value.turnReasoningSummaryTextDone != null ->
                    generator.writeObject(value.turnReasoningSummaryTextDone)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid AgentSessionEvent")
            }
        }
    }

    /** The outcome is available for evaluation lookups, even before the first turn. */
    class AgentSessionOutcomeSet
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val outcomeId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("outcome_id")
            @ExcludeMissing
            outcomeId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(eventId, outcomeId, sessionId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun outcomeId(): java.util.Optional<String> = outcomeId.getOptional("outcome_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outcomeIdOrThrow(): String = outcomeId.getRequired("outcome_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The type of the object. Always `agent.session.outcome.set`. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.set")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [outcomeId].
         *
         * Unlike [outcomeId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outcome_id") @ExcludeMissing fun _outcomeId(): JsonField<String> = outcomeId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "outcome_id" to this.outcomeId,
                "session_id" to this.sessionId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AgentSessionOutcomeSet].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .outcomeId()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeSet]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var outcomeId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("agent.session.outcome.set")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agentSessionOutcomeSet: AgentSessionOutcomeSet) = apply {
                eventId = agentSessionOutcomeSet.eventId
                outcomeId = agentSessionOutcomeSet.outcomeId
                sessionId = agentSessionOutcomeSet.sessionId
                type = agentSessionOutcomeSet.type
                obfuscation = agentSessionOutcomeSet.obfuscation
                additionalProperties = agentSessionOutcomeSet.additionalProperties.toMutableMap()
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun outcomeId(outcomeId: String) = outcomeId(JsonField.of(outcomeId))

            /**
             * Sets [Builder.outcomeId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outcomeId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outcomeId(outcomeId: JsonField<String>) = apply { this.outcomeId = outcomeId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.set")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeSet].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .outcomeId()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeSet =
                AgentSessionOutcomeSet(
                    checkRequired("eventId", eventId),
                    checkRequired("outcomeId", outcomeId),
                    checkRequired("sessionId", sessionId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeSet = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            outcomeIdOrThrow()
            sessionIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (outcomeId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("agent.session.outcome.set")) 1 else 0 } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeSet &&
                eventId == other.eventId &&
                outcomeId == other.outcomeId &&
                sessionId == other.sessionId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, outcomeId, sessionId, type, obfuscation, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeSet{eventId=$eventId, outcomeId=$outcomeId, sessionId=$sessionId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    /** The outcome removed by a clear_outcome command. */
    class AgentSessionOutcomeCleared
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val outcomeId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("outcome_id")
            @ExcludeMissing
            outcomeId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(eventId, outcomeId, sessionId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun outcomeId(): java.util.Optional<String> = outcomeId.getOptional("outcome_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outcomeIdOrThrow(): String = outcomeId.getRequired("outcome_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The type of the object. Always `agent.session.outcome.cleared`. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.cleared")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [outcomeId].
         *
         * Unlike [outcomeId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outcome_id") @ExcludeMissing fun _outcomeId(): JsonField<String> = outcomeId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "outcome_id" to this.outcomeId,
                "session_id" to this.sessionId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeCleared].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .outcomeId()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeCleared]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var outcomeId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("agent.session.outcome.cleared")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agentSessionOutcomeCleared: AgentSessionOutcomeCleared) = apply {
                eventId = agentSessionOutcomeCleared.eventId
                outcomeId = agentSessionOutcomeCleared.outcomeId
                sessionId = agentSessionOutcomeCleared.sessionId
                type = agentSessionOutcomeCleared.type
                obfuscation = agentSessionOutcomeCleared.obfuscation
                additionalProperties =
                    agentSessionOutcomeCleared.additionalProperties.toMutableMap()
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun outcomeId(outcomeId: String) = outcomeId(JsonField.of(outcomeId))

            /**
             * Sets [Builder.outcomeId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outcomeId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outcomeId(outcomeId: JsonField<String>) = apply { this.outcomeId = outcomeId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.cleared")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeCleared].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .outcomeId()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeCleared =
                AgentSessionOutcomeCleared(
                    checkRequired("eventId", eventId),
                    checkRequired("outcomeId", outcomeId),
                    checkRequired("sessionId", sessionId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeCleared = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            outcomeIdOrThrow()
            sessionIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (outcomeId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("agent.session.outcome.cleared")) 1 else 0 } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeCleared &&
                eventId == other.eventId &&
                outcomeId == other.outcomeId &&
                sessionId == other.sessionId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, outcomeId, sessionId, type, obfuscation, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeCleared{eventId=$eventId, outcomeId=$outcomeId, sessionId=$sessionId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    class AgentSessionOutcomeEvaluationStarted
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val evaluation: JsonField<OutcomeEvaluation>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("evaluation")
            @ExcludeMissing
            evaluation: JsonField<OutcomeEvaluation> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(evaluation, eventId, sessionId, turnId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun evaluation(): java.util.Optional<OutcomeEvaluation> =
            evaluation.getOptional("evaluation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun evaluationOrThrow(): OutcomeEvaluation = evaluation.getRequired("evaluation")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.outcome.evaluation.started`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.evaluation.started")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [evaluation].
         *
         * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluation")
        @ExcludeMissing
        fun _evaluation(): JsonField<OutcomeEvaluation> = evaluation

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "evaluation" to this.evaluation,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "turn_id" to this.turnId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeEvaluationStarted].
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeEvaluationStarted]. */
        class Builder internal constructor() {

            private var evaluation: JsonField<OutcomeEvaluation>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("agent.session.outcome.evaluation.started")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionOutcomeEvaluationStarted: AgentSessionOutcomeEvaluationStarted
            ) = apply {
                evaluation = agentSessionOutcomeEvaluationStarted.evaluation
                eventId = agentSessionOutcomeEvaluationStarted.eventId
                sessionId = agentSessionOutcomeEvaluationStarted.sessionId
                turnId = agentSessionOutcomeEvaluationStarted.turnId
                type = agentSessionOutcomeEvaluationStarted.type
                obfuscation = agentSessionOutcomeEvaluationStarted.obfuscation
                additionalProperties =
                    agentSessionOutcomeEvaluationStarted.additionalProperties.toMutableMap()
            }

            fun evaluation(evaluation: OutcomeEvaluation) = evaluation(JsonField.of(evaluation))

            /**
             * Sets [Builder.evaluation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluation] with a well-typed [OutcomeEvaluation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluation(evaluation: JsonField<OutcomeEvaluation>) = apply {
                this.evaluation = evaluation
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.evaluation.started")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeEvaluationStarted].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeEvaluationStarted =
                AgentSessionOutcomeEvaluationStarted(
                    checkRequired("evaluation", evaluation),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    checkRequired("turnId", turnId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeEvaluationStarted = apply {
            if (validated) {
                return@apply
            }

            evaluationOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.outcome.evaluation.started")) 1 else 0
                } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeEvaluationStarted &&
                evaluation == other.evaluation &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                turnId == other.turnId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                evaluation,
                eventId,
                sessionId,
                turnId,
                type,
                obfuscation,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeEvaluationStarted{evaluation=$evaluation, eventId=$eventId, sessionId=$sessionId, turnId=$turnId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    class AgentSessionOutcomeEvaluationHeartbeat
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val evaluation: JsonField<OutcomeEvaluation>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("evaluation")
            @ExcludeMissing
            evaluation: JsonField<OutcomeEvaluation> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(evaluation, eventId, sessionId, turnId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun evaluation(): java.util.Optional<OutcomeEvaluation> =
            evaluation.getOptional("evaluation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun evaluationOrThrow(): OutcomeEvaluation = evaluation.getRequired("evaluation")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.outcome.evaluation.heartbeat`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.evaluation.heartbeat")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [evaluation].
         *
         * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluation")
        @ExcludeMissing
        fun _evaluation(): JsonField<OutcomeEvaluation> = evaluation

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "evaluation" to this.evaluation,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "turn_id" to this.turnId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeEvaluationHeartbeat].
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeEvaluationHeartbeat]. */
        class Builder internal constructor() {

            private var evaluation: JsonField<OutcomeEvaluation>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue =
                JsonValue.from("agent.session.outcome.evaluation.heartbeat")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionOutcomeEvaluationHeartbeat: AgentSessionOutcomeEvaluationHeartbeat
            ) = apply {
                evaluation = agentSessionOutcomeEvaluationHeartbeat.evaluation
                eventId = agentSessionOutcomeEvaluationHeartbeat.eventId
                sessionId = agentSessionOutcomeEvaluationHeartbeat.sessionId
                turnId = agentSessionOutcomeEvaluationHeartbeat.turnId
                type = agentSessionOutcomeEvaluationHeartbeat.type
                obfuscation = agentSessionOutcomeEvaluationHeartbeat.obfuscation
                additionalProperties =
                    agentSessionOutcomeEvaluationHeartbeat.additionalProperties.toMutableMap()
            }

            fun evaluation(evaluation: OutcomeEvaluation) = evaluation(JsonField.of(evaluation))

            /**
             * Sets [Builder.evaluation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluation] with a well-typed [OutcomeEvaluation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluation(evaluation: JsonField<OutcomeEvaluation>) = apply {
                this.evaluation = evaluation
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.evaluation.heartbeat")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeEvaluationHeartbeat].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeEvaluationHeartbeat =
                AgentSessionOutcomeEvaluationHeartbeat(
                    checkRequired("evaluation", evaluation),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    checkRequired("turnId", turnId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeEvaluationHeartbeat = apply {
            if (validated) {
                return@apply
            }

            evaluationOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.outcome.evaluation.heartbeat")) 1 else 0
                } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeEvaluationHeartbeat &&
                evaluation == other.evaluation &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                turnId == other.turnId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                evaluation,
                eventId,
                sessionId,
                turnId,
                type,
                obfuscation,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeEvaluationHeartbeat{evaluation=$evaluation, eventId=$eventId, sessionId=$sessionId, turnId=$turnId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    class AgentSessionOutcomeEvaluationCompleted
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val evaluation: JsonField<OutcomeEvaluation>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("evaluation")
            @ExcludeMissing
            evaluation: JsonField<OutcomeEvaluation> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(evaluation, eventId, sessionId, turnId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun evaluation(): java.util.Optional<OutcomeEvaluation> =
            evaluation.getOptional("evaluation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun evaluationOrThrow(): OutcomeEvaluation = evaluation.getRequired("evaluation")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.outcome.evaluation.completed`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.evaluation.completed")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [evaluation].
         *
         * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluation")
        @ExcludeMissing
        fun _evaluation(): JsonField<OutcomeEvaluation> = evaluation

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "evaluation" to this.evaluation,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "turn_id" to this.turnId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeEvaluationCompleted].
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeEvaluationCompleted]. */
        class Builder internal constructor() {

            private var evaluation: JsonField<OutcomeEvaluation>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue =
                JsonValue.from("agent.session.outcome.evaluation.completed")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionOutcomeEvaluationCompleted: AgentSessionOutcomeEvaluationCompleted
            ) = apply {
                evaluation = agentSessionOutcomeEvaluationCompleted.evaluation
                eventId = agentSessionOutcomeEvaluationCompleted.eventId
                sessionId = agentSessionOutcomeEvaluationCompleted.sessionId
                turnId = agentSessionOutcomeEvaluationCompleted.turnId
                type = agentSessionOutcomeEvaluationCompleted.type
                obfuscation = agentSessionOutcomeEvaluationCompleted.obfuscation
                additionalProperties =
                    agentSessionOutcomeEvaluationCompleted.additionalProperties.toMutableMap()
            }

            fun evaluation(evaluation: OutcomeEvaluation) = evaluation(JsonField.of(evaluation))

            /**
             * Sets [Builder.evaluation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluation] with a well-typed [OutcomeEvaluation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluation(evaluation: JsonField<OutcomeEvaluation>) = apply {
                this.evaluation = evaluation
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.evaluation.completed")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeEvaluationCompleted].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeEvaluationCompleted =
                AgentSessionOutcomeEvaluationCompleted(
                    checkRequired("evaluation", evaluation),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    checkRequired("turnId", turnId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeEvaluationCompleted = apply {
            if (validated) {
                return@apply
            }

            evaluationOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.outcome.evaluation.completed")) 1 else 0
                } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeEvaluationCompleted &&
                evaluation == other.evaluation &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                turnId == other.turnId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                evaluation,
                eventId,
                sessionId,
                turnId,
                type,
                obfuscation,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeEvaluationCompleted{evaluation=$evaluation, eventId=$eventId, sessionId=$sessionId, turnId=$turnId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    class AgentSessionOutcomeEvaluationFailed
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val evaluation: JsonField<OutcomeEvaluation>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("evaluation")
            @ExcludeMissing
            evaluation: JsonField<OutcomeEvaluation> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(evaluation, eventId, sessionId, turnId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun evaluation(): java.util.Optional<OutcomeEvaluation> =
            evaluation.getOptional("evaluation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun evaluationOrThrow(): OutcomeEvaluation = evaluation.getRequired("evaluation")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.outcome.evaluation.failed`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.evaluation.failed")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [evaluation].
         *
         * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluation")
        @ExcludeMissing
        fun _evaluation(): JsonField<OutcomeEvaluation> = evaluation

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "evaluation" to this.evaluation,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "turn_id" to this.turnId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeEvaluationFailed].
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeEvaluationFailed]. */
        class Builder internal constructor() {

            private var evaluation: JsonField<OutcomeEvaluation>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("agent.session.outcome.evaluation.failed")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionOutcomeEvaluationFailed: AgentSessionOutcomeEvaluationFailed
            ) = apply {
                evaluation = agentSessionOutcomeEvaluationFailed.evaluation
                eventId = agentSessionOutcomeEvaluationFailed.eventId
                sessionId = agentSessionOutcomeEvaluationFailed.sessionId
                turnId = agentSessionOutcomeEvaluationFailed.turnId
                type = agentSessionOutcomeEvaluationFailed.type
                obfuscation = agentSessionOutcomeEvaluationFailed.obfuscation
                additionalProperties =
                    agentSessionOutcomeEvaluationFailed.additionalProperties.toMutableMap()
            }

            fun evaluation(evaluation: OutcomeEvaluation) = evaluation(JsonField.of(evaluation))

            /**
             * Sets [Builder.evaluation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluation] with a well-typed [OutcomeEvaluation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluation(evaluation: JsonField<OutcomeEvaluation>) = apply {
                this.evaluation = evaluation
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.evaluation.failed")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeEvaluationFailed].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeEvaluationFailed =
                AgentSessionOutcomeEvaluationFailed(
                    checkRequired("evaluation", evaluation),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    checkRequired("turnId", turnId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeEvaluationFailed = apply {
            if (validated) {
                return@apply
            }

            evaluationOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.outcome.evaluation.failed")) 1 else 0
                } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeEvaluationFailed &&
                evaluation == other.evaluation &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                turnId == other.turnId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                evaluation,
                eventId,
                sessionId,
                turnId,
                type,
                obfuscation,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeEvaluationFailed{evaluation=$evaluation, eventId=$eventId, sessionId=$sessionId, turnId=$turnId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }

    class AgentSessionOutcomeEvaluationInterrupted
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val evaluation: JsonField<OutcomeEvaluation>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val obfuscation: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("evaluation")
            @ExcludeMissing
            evaluation: JsonField<OutcomeEvaluation> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("obfuscation")
            @ExcludeMissing
            obfuscation: JsonField<String> = JsonMissing.of(),
        ) : this(evaluation, eventId, sessionId, turnId, type, obfuscation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun evaluation(): java.util.Optional<OutcomeEvaluation> =
            evaluation.getOptional("evaluation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun evaluationOrThrow(): OutcomeEvaluation = evaluation.getRequired("evaluation")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.outcome.evaluation.interrupted`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.outcome.evaluation.interrupted")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

        /**
         * Returns the raw JSON value of [evaluation].
         *
         * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluation")
        @ExcludeMissing
        fun _evaluation(): JsonField<OutcomeEvaluation> = evaluation

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [obfuscation].
         *
         * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obfuscation")
        @ExcludeMissing
        fun _obfuscation(): JsonField<String> = obfuscation

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "evaluation" to this.evaluation,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "turn_id" to this.turnId,
                "type" to this.type,
                "obfuscation" to this.obfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionOutcomeEvaluationInterrupted].
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionOutcomeEvaluationInterrupted]. */
        class Builder internal constructor() {

            private var evaluation: JsonField<OutcomeEvaluation>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue =
                JsonValue.from("agent.session.outcome.evaluation.interrupted")
            private var obfuscation: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionOutcomeEvaluationInterrupted: AgentSessionOutcomeEvaluationInterrupted
            ) = apply {
                evaluation = agentSessionOutcomeEvaluationInterrupted.evaluation
                eventId = agentSessionOutcomeEvaluationInterrupted.eventId
                sessionId = agentSessionOutcomeEvaluationInterrupted.sessionId
                turnId = agentSessionOutcomeEvaluationInterrupted.turnId
                type = agentSessionOutcomeEvaluationInterrupted.type
                obfuscation = agentSessionOutcomeEvaluationInterrupted.obfuscation
                additionalProperties =
                    agentSessionOutcomeEvaluationInterrupted.additionalProperties.toMutableMap()
            }

            fun evaluation(evaluation: OutcomeEvaluation) = evaluation(JsonField.of(evaluation))

            /**
             * Sets [Builder.evaluation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluation] with a well-typed [OutcomeEvaluation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun evaluation(evaluation: JsonField<OutcomeEvaluation>) = apply {
                this.evaluation = evaluation
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.outcome.evaluation.interrupted")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
            fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

            /**
             * Sets [Builder.obfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obfuscation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun obfuscation(obfuscation: JsonField<String>) = apply {
                this.obfuscation = obfuscation
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AgentSessionOutcomeEvaluationInterrupted].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .evaluation()
             * .eventId()
             * .sessionId()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionOutcomeEvaluationInterrupted =
                AgentSessionOutcomeEvaluationInterrupted(
                    checkRequired("evaluation", evaluation),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    checkRequired("turnId", turnId),
                    type,
                    obfuscation,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AgentSessionOutcomeEvaluationInterrupted = apply {
            if (validated) {
                return@apply
            }

            evaluationOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            obfuscation()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.outcome.evaluation.interrupted")) 1
                    else 0
                } +
                (if (obfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionOutcomeEvaluationInterrupted &&
                evaluation == other.evaluation &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                turnId == other.turnId &&
                type == other.type &&
                obfuscation == other.obfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                evaluation,
                eventId,
                sessionId,
                turnId,
                type,
                obfuscation,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionOutcomeEvaluationInterrupted{evaluation=$evaluation, eventId=$eventId, sessionId=$sessionId, turnId=$turnId, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
    }
}
