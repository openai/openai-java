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
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.allMaxBy
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A Managed Agents session. */
class AgentSession
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val agent: JsonField<Agent>,
    private val createdAt: JsonField<Long>,
    private val environment: JsonField<Environment>,
    private val error: JsonField<String>,
    private val lastActiveAt: JsonField<Long>,
    private val metadata: JsonField<Metadata>,
    private val object_: JsonValue,
    private val requiredActions: JsonField<List<RequiredAction>>,
    private val spendControl: JsonField<SpendControl>,
    private val status: JsonField<Status>,
    private val usage: JsonField<TokenUsage>,
    private val vaultIds: JsonField<List<String>>,
    private val accessPrograms: JsonField<AccessPrograms>,
    private val expiresAfter: JsonField<AgentSessionExpiration>,
    private val outcome: JsonField<Outcome>,
    private val promptCacheOptions: JsonField<PromptCacheOptions>,
    private val review: JsonField<Review>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("environment")
        @ExcludeMissing
        environment: JsonField<Environment> = JsonMissing.of(),
        @JsonProperty("error") @ExcludeMissing error: JsonField<String> = JsonMissing.of(),
        @JsonProperty("last_active_at")
        @ExcludeMissing
        lastActiveAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("required_actions")
        @ExcludeMissing
        requiredActions: JsonField<List<RequiredAction>> = JsonMissing.of(),
        @JsonProperty("spend_control")
        @ExcludeMissing
        spendControl: JsonField<SpendControl> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("usage") @ExcludeMissing usage: JsonField<TokenUsage> = JsonMissing.of(),
        @JsonProperty("vault_ids")
        @ExcludeMissing
        vaultIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("access_programs")
        @ExcludeMissing
        accessPrograms: JsonField<AccessPrograms> = JsonMissing.of(),
        @JsonProperty("expires_after")
        @ExcludeMissing
        expiresAfter: JsonField<AgentSessionExpiration> = JsonMissing.of(),
        @JsonProperty("outcome") @ExcludeMissing outcome: JsonField<Outcome> = JsonMissing.of(),
        @JsonProperty("prompt_cache_options")
        @ExcludeMissing
        promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of(),
        @JsonProperty("review") @ExcludeMissing review: JsonField<Review> = JsonMissing.of(),
    ) : this(
        id,
        agent,
        createdAt,
        environment,
        error,
        lastActiveAt,
        metadata,
        object_,
        requiredActions.map { it.toImmutable() },
        spendControl,
        status,
        usage,
        vaultIds.map { it.toImmutable() },
        accessPrograms,
        expiresAfter,
        outcome,
        promptCacheOptions,
        review,
        mutableMapOf(),
    )

    /**
     * The ID of the session. The schema requires this property. Returns empty if the JSON property
     * is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * The agent running in the session. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun agent(): java.util.Optional<Agent> = agent.getOptional("agent")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun agentOrThrow(): Agent = agent.getRequired("agent")

    /**
     * The Unix timestamp, in seconds, when the session was created. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * The execution environment for the session. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun environment(): java.util.Optional<Environment> = environment.getOptional("environment")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun environmentOrThrow(): Environment = environment.getRequired("environment")

    /**
     * The error that caused the session to fail, if any. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun error(): java.util.Optional<String> = error.getOptional("error")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun errorOrThrow(): String = error.getRequired("error")

    /**
     * The Unix timestamp, in seconds, when the session was last active. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun lastActiveAt(): java.util.Optional<Long> = lastActiveAt.getOptional("last_active_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun lastActiveAtOrThrow(): Long = lastActiveAt.getRequired("last_active_at")

    /**
     * Custom string key-value pairs attached to the session. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun metadata(): java.util.Optional<Metadata> = metadata.getOptional("metadata")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun metadataOrThrow(): Metadata = metadata.getRequired("metadata")

    /**
     * The object type. Always `agent.session`. The schema requires this property. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("agent.session")) ->
                throw OpenAIInvalidDataException("`object` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

    /**
     * Actions that must be completed before the session can continue. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun requiredActions(): java.util.Optional<List<RequiredAction>> =
        requiredActions.getOptional("required_actions")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun requiredActionsOrThrow(): List<RequiredAction> =
        requiredActions.getRequired("required_actions")

    /**
     * Spending limit and best-effort consumption, in USD cents. The limit is null for an unlimited
     * session. Consumption is null when unavailable. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun spendControl(): java.util.Optional<SpendControl> = spendControl.getOptional("spend_control")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun spendControlOrThrow(): SpendControl = spendControl.getRequired("spend_control")

    /**
     * The current status of the session. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun status(): java.util.Optional<Status> = status.getOptional("status")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun statusOrThrow(): Status = status.getRequired("status")

    /**
     * Best-effort token usage for the session, including its subagents, or null if unknown.
     * Recorded usage may change. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun usage(): java.util.Optional<TokenUsage> = usage.getOptional("usage")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun usageOrThrow(): TokenUsage = usage.getRequired("usage")

    /**
     * The IDs of vaults made available to the session. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun vaultIds(): java.util.Optional<List<String>> = vaultIds.getOptional("vault_ids")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun vaultIdsOrThrow(): List<String> = vaultIds.getRequired("vault_ids")

    /**
     * Access programs explicitly selected for this session. Omitted when the session uses the model
     * default. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun accessPrograms(): java.util.Optional<AccessPrograms> =
        accessPrograms.getOptional("access_programs")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun accessProgramsOrThrow(): AccessPrograms = accessPrograms.getRequired("access_programs")

    /**
     * Inactivity timeout, or null if the session does not expire. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun expiresAfter(): java.util.Optional<AgentSessionExpiration> =
        expiresAfter.getOptional("expires_after")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun expiresAfterOrThrow(): AgentSessionExpiration = expiresAfter.getRequired("expires_after")

    /**
     * The outcome configured by input events, if any. Returns empty if the JSON property is missing
     * or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun outcome(): java.util.Optional<Outcome> = outcome.getOptional("outcome")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun outcomeOrThrow(): Outcome = outcome.getRequired("outcome")

    /**
     * Default prompt cache lifetime for turns in this session, when configured. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun promptCacheOptions(): java.util.Optional<PromptCacheOptions> =
        promptCacheOptions.getOptional("prompt_cache_options")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun promptCacheOptionsOrThrow(): PromptCacheOptions =
        promptCacheOptions.getRequired("prompt_cache_options")

    /**
     * Review applied to eligible actions in this session. Omission means none. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun review(): java.util.Optional<Review> = review.getOptional("review")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun reviewOrThrow(): Review = review.getRequired("review")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

    /**
     * Returns the raw JSON value of [environment].
     *
     * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("environment")
    @ExcludeMissing
    fun _environment(): JsonField<Environment> = environment

    /**
     * Returns the raw JSON value of [error].
     *
     * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<String> = error

    /**
     * Returns the raw JSON value of [lastActiveAt].
     *
     * Unlike [lastActiveAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("last_active_at")
    @ExcludeMissing
    fun _lastActiveAt(): JsonField<Long> = lastActiveAt

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [requiredActions].
     *
     * Unlike [requiredActions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("required_actions")
    @ExcludeMissing
    fun _requiredActions(): JsonField<List<RequiredAction>> = requiredActions

    /**
     * Returns the raw JSON value of [spendControl].
     *
     * Unlike [spendControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("spend_control")
    @ExcludeMissing
    fun _spendControl(): JsonField<SpendControl> = spendControl

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [usage].
     *
     * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("usage") @ExcludeMissing fun _usage(): JsonField<TokenUsage> = usage

    /**
     * Returns the raw JSON value of [vaultIds].
     *
     * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vault_ids") @ExcludeMissing fun _vaultIds(): JsonField<List<String>> = vaultIds

    /**
     * Returns the raw JSON value of [accessPrograms].
     *
     * Unlike [accessPrograms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("access_programs")
    @ExcludeMissing
    fun _accessPrograms(): JsonField<AccessPrograms> = accessPrograms

    /**
     * Returns the raw JSON value of [expiresAfter].
     *
     * Unlike [expiresAfter], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_after")
    @ExcludeMissing
    fun _expiresAfter(): JsonField<AgentSessionExpiration> = expiresAfter

    /**
     * Returns the raw JSON value of [outcome].
     *
     * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outcome") @ExcludeMissing fun _outcome(): JsonField<Outcome> = outcome

    /**
     * Returns the raw JSON value of [promptCacheOptions].
     *
     * Unlike [promptCacheOptions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prompt_cache_options")
    @ExcludeMissing
    fun _promptCacheOptions(): JsonField<PromptCacheOptions> = promptCacheOptions

    /**
     * Returns the raw JSON value of [review].
     *
     * Unlike [review], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("review") @ExcludeMissing fun _review(): JsonField<Review> = review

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
            "id" to this.id,
            "agent" to this.agent,
            "created_at" to this.createdAt,
            "environment" to this.environment,
            "error" to this.error,
            "last_active_at" to this.lastActiveAt,
            "metadata" to this.metadata,
            "object" to this.object_,
            "required_actions" to this.requiredActions,
            "spend_control" to this.spendControl,
            "status" to this.status,
            "usage" to this.usage,
            "vault_ids" to this.vaultIds,
            "access_programs" to this.accessPrograms,
            "expires_after" to this.expiresAfter,
            "outcome" to this.outcome,
            "prompt_cache_options" to this.promptCacheOptions,
            "review" to this.review,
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
         * Returns a mutable builder for constructing an instance of [AgentSession].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .createdAt()
         * .environment()
         * .lastActiveAt()
         * .metadata()
         * .requiredActions()
         * .status()
         * .vaultIds()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AgentSession]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var agent: JsonField<Agent>? = null
        private var createdAt: JsonField<Long>? = null
        private var environment: JsonField<Environment>? = null
        private var error: JsonField<String>? = JsonNull.of()
        private var lastActiveAt: JsonField<Long>? = null
        private var metadata: JsonField<Metadata>? = null
        private var object_: JsonValue = JsonValue.from("agent.session")
        private var requiredActions: JsonField<MutableList<RequiredAction>>? = null
        private var spendControl: JsonField<SpendControl>? =
            JsonField.of(SpendControl.builder().build())
        private var status: JsonField<Status>? = null
        private var usage: JsonField<TokenUsage>? = JsonNull.of()
        private var vaultIds: JsonField<MutableList<String>>? = null
        private var accessPrograms: JsonField<AccessPrograms> = JsonMissing.of()
        private var expiresAfter: JsonField<AgentSessionExpiration> = JsonMissing.of()
        private var outcome: JsonField<Outcome> = JsonMissing.of()
        private var promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of()
        private var review: JsonField<Review> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(agentSession: AgentSession) = apply {
            id = agentSession.id
            agent = agentSession.agent
            createdAt = agentSession.createdAt
            environment = agentSession.environment
            error = agentSession.error
            lastActiveAt = agentSession.lastActiveAt
            metadata = agentSession.metadata
            object_ = agentSession.object_
            requiredActions = agentSession.requiredActions.map { it.toMutableList() }
            spendControl = agentSession.spendControl
            status = agentSession.status
            usage = agentSession.usage
            vaultIds = agentSession.vaultIds.map { it.toMutableList() }
            accessPrograms = agentSession.accessPrograms
            expiresAfter = agentSession.expiresAfter
            outcome = agentSession.outcome
            promptCacheOptions = agentSession.promptCacheOptions
            review = agentSession.review
            additionalProperties = agentSession.additionalProperties.toMutableMap()
        }

        /** The ID of the session. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The agent running in the session. */
        fun agent(agent: Agent) = agent(JsonField.of(agent))

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

        /** The Unix timestamp, in seconds, when the session was created. */
        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        /** The execution environment for the session. */
        fun environment(environment: Environment) = environment(JsonField.of(environment))

        /**
         * Sets [Builder.environment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environment] with a well-typed [Environment] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun environment(environment: JsonField<Environment>) = apply {
            this.environment = environment
        }

        /** Alias for calling [environment] with `Environment.ofNone()`. */
        fun environmentNone() = environment(Environment.ofNone())

        /** Alias for calling [environment] with `Environment.ofOpenAIHosted(openaiHosted)`. */
        fun environment(openaiHosted: Environment.OpenAIHosted) =
            environment(Environment.ofOpenAIHosted(openaiHosted))

        /** Alias for calling [environment] with `Environment.ofSelfHosted(selfHosted)`. */
        fun environment(selfHosted: Environment.SelfHosted) =
            environment(Environment.ofSelfHosted(selfHosted))

        /** The error that caused the session to fail, if any. */
        fun error(error: String?) = error(JsonField.ofNullable(error))

        /** Alias for calling [Builder.error] with `error.orElse(null)`. */
        fun error(error: Optional<String>) = error(error.getOrNull())

        /**
         * Sets [Builder.error] to an arbitrary JSON value.
         *
         * You should usually call [Builder.error] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun error(error: JsonField<String>) = apply { this.error = error }

        /** The Unix timestamp, in seconds, when the session was last active. */
        fun lastActiveAt(lastActiveAt: Long) = lastActiveAt(JsonField.of(lastActiveAt))

        /**
         * Sets [Builder.lastActiveAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActiveAt] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun lastActiveAt(lastActiveAt: JsonField<Long>) = apply { this.lastActiveAt = lastActiveAt }

        /** Custom string key-value pairs attached to the session. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent.session")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        /** Actions that must be completed before the session can continue. */
        fun requiredActions(requiredActions: List<RequiredAction>) =
            requiredActions(JsonField.of(requiredActions))

        /**
         * Sets [Builder.requiredActions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requiredActions] with a well-typed
         * `List<RequiredAction>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun requiredActions(requiredActions: JsonField<List<RequiredAction>>) = apply {
            this.requiredActions = requiredActions.map { it.toMutableList() }
        }

        /**
         * Adds a single [RequiredAction] to [requiredActions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRequiredAction(requiredAction: RequiredAction) = apply {
            requiredActions =
                (requiredActions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("requiredActions", it).add(requiredAction)
                }
        }

        /**
         * Alias for calling [addRequiredAction] with
         * `RequiredAction.ofMcpApprovalRequest(mcpApprovalRequest)`.
         */
        fun addRequiredAction(mcpApprovalRequest: RequiredAction.McpApprovalRequest) =
            addRequiredAction(RequiredAction.ofMcpApprovalRequest(mcpApprovalRequest))

        /**
         * Alias for calling [addRequiredAction] with
         * `RequiredAction.ofComputerUseApprovalRequest(computerUseApprovalRequest)`.
         */
        fun addRequiredAction(
            computerUseApprovalRequest: RequiredAction.ComputerUseApprovalRequest
        ) =
            addRequiredAction(
                RequiredAction.ofComputerUseApprovalRequest(computerUseApprovalRequest)
            )

        /**
         * Alias for calling [addRequiredAction] with `RequiredAction.ofFunctionCall(functionCall)`.
         */
        fun addRequiredAction(functionCall: RequiredAction.FunctionCall) =
            addRequiredAction(RequiredAction.ofFunctionCall(functionCall))

        /**
         * Alias for calling [addRequiredAction] with
         * `RequiredAction.ofEnvironmentConnection(environmentConnection)`.
         */
        fun addRequiredAction(environmentConnection: RequiredAction.EnvironmentConnection) =
            addRequiredAction(RequiredAction.ofEnvironmentConnection(environmentConnection))

        /**
         * Alias for calling [addRequiredAction] with the following:
         * ```java
         * RequiredAction.EnvironmentConnection.builder()
         *     .environmentId(environmentId)
         *     .build()
         * ```
         */
        fun addEnvironmentConnectionRequiredAction(environmentId: String) =
            addRequiredAction(
                RequiredAction.EnvironmentConnection.builder().environmentId(environmentId).build()
            )

        /**
         * Spending limit and best-effort consumption, in USD cents. The limit is null for an
         * unlimited session. Consumption is null when unavailable.
         */
        fun spendControl(spendControl: SpendControl) = spendControl(JsonField.of(spendControl))

        /**
         * Sets [Builder.spendControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendControl] with a well-typed [SpendControl] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spendControl(spendControl: JsonField<SpendControl>) = apply {
            this.spendControl = spendControl
        }

        /** The current status of the session. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /**
         * Best-effort token usage for the session, including its subagents, or null if unknown.
         * Recorded usage may change.
         */
        fun usage(usage: TokenUsage?) = usage(JsonField.ofNullable(usage))

        /** Alias for calling [Builder.usage] with `usage.orElse(null)`. */
        fun usage(usage: Optional<TokenUsage>) = usage(usage.getOrNull())

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed [TokenUsage] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun usage(usage: JsonField<TokenUsage>) = apply { this.usage = usage }

        /** The IDs of vaults made available to the session. */
        fun vaultIds(vaultIds: List<String>) = vaultIds(JsonField.of(vaultIds))

        /**
         * Sets [Builder.vaultIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vaultIds(vaultIds: JsonField<List<String>>) = apply {
            this.vaultIds = vaultIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [vaultIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVaultId(vaultId: String) = apply {
            vaultIds =
                (vaultIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("vaultIds", it).add(vaultId)
                }
        }

        /**
         * Access programs explicitly selected for this session. Omitted when the session uses the
         * model default.
         */
        fun accessPrograms(accessPrograms: AccessPrograms) =
            accessPrograms(JsonField.of(accessPrograms))

        /**
         * Sets [Builder.accessPrograms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accessPrograms] with a well-typed [AccessPrograms] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun accessPrograms(accessPrograms: JsonField<AccessPrograms>) = apply {
            this.accessPrograms = accessPrograms
        }

        /** Inactivity timeout, or null if the session does not expire. */
        fun expiresAfter(expiresAfter: AgentSessionExpiration?) =
            expiresAfter(JsonField.ofNullable(expiresAfter))

        /** Alias for calling [Builder.expiresAfter] with `expiresAfter.orElse(null)`. */
        fun expiresAfter(expiresAfter: Optional<AgentSessionExpiration>) =
            expiresAfter(expiresAfter.getOrNull())

        /**
         * Sets [Builder.expiresAfter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAfter] with a well-typed [AgentSessionExpiration]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun expiresAfter(expiresAfter: JsonField<AgentSessionExpiration>) = apply {
            this.expiresAfter = expiresAfter
        }

        /** The outcome configured by input events, if any. */
        fun outcome(outcome: Outcome?) = outcome(JsonField.ofNullable(outcome))

        /** Alias for calling [Builder.outcome] with `outcome.orElse(null)`. */
        fun outcome(outcome: Optional<Outcome>) = outcome(outcome.getOrNull())

        /**
         * Sets [Builder.outcome] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcome] with a well-typed [Outcome] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun outcome(outcome: JsonField<Outcome>) = apply { this.outcome = outcome }

        /** Default prompt cache lifetime for turns in this session, when configured. */
        fun promptCacheOptions(promptCacheOptions: PromptCacheOptions?) =
            promptCacheOptions(JsonField.ofNullable(promptCacheOptions))

        /**
         * Alias for calling [Builder.promptCacheOptions] with `promptCacheOptions.orElse(null)`.
         */
        fun promptCacheOptions(promptCacheOptions: Optional<PromptCacheOptions>) =
            promptCacheOptions(promptCacheOptions.getOrNull())

        /**
         * Sets [Builder.promptCacheOptions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCacheOptions] with a well-typed
         * [PromptCacheOptions] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun promptCacheOptions(promptCacheOptions: JsonField<PromptCacheOptions>) = apply {
            this.promptCacheOptions = promptCacheOptions
        }

        /** Review applied to eligible actions in this session. Omission means none. */
        fun review(review: Review) = review(JsonField.of(review))

        /**
         * Sets [Builder.review] to an arbitrary JSON value.
         *
         * You should usually call [Builder.review] with a well-typed [Review] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun review(review: JsonField<Review>) = apply { this.review = review }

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
         * Returns an immutable instance of [AgentSession].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .createdAt()
         * .environment()
         * .lastActiveAt()
         * .metadata()
         * .requiredActions()
         * .status()
         * .vaultIds()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AgentSession =
            AgentSession(
                checkRequired("id", id),
                checkRequired("agent", agent),
                checkRequired("createdAt", createdAt),
                checkRequired("environment", environment),
                checkRequired("error", error),
                checkRequired("lastActiveAt", lastActiveAt),
                checkRequired("metadata", metadata),
                object_,
                checkRequired("requiredActions", requiredActions).map { it.toImmutable() },
                checkRequired("spendControl", spendControl),
                checkRequired("status", status),
                checkRequired("usage", usage),
                checkRequired("vaultIds", vaultIds).map { it.toImmutable() },
                accessPrograms,
                expiresAfter,
                outcome,
                promptCacheOptions,
                review,
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): AgentSession = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        agentOrThrow().validate()
        createdAtOrThrow()
        environmentOrThrow().validate()
        error()
        lastActiveAtOrThrow()
        metadataOrThrow().validate()
        object_OrThrow()
        requiredActionsOrThrow().forEach { it.validate() }
        spendControlOrThrow().validate()
        statusOrThrow().validate()
        usage().ifPresent { it.validate() }
        vaultIdsOrThrow()
        accessPrograms().ifPresent { it.validate() }
        expiresAfter().ifPresent { it.validate() }
        outcome().ifPresent { it.validate() }
        promptCacheOptions().ifPresent { it.validate() }
        review().ifPresent { it.validate() }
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (agent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (environment.asKnown().getOrNull()?.validity() ?: 0) +
            (if (error.asKnown().isPresent) 1 else 0) +
            (if (lastActiveAt.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            object_.let { if (it == JsonValue.from("agent.session")) 1 else 0 } +
            (requiredActions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (spendControl.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (usage.asKnown().getOrNull()?.validity() ?: 0) +
            (vaultIds.asKnown().getOrNull()?.size ?: 0) +
            (accessPrograms.asKnown().getOrNull()?.validity() ?: 0) +
            (expiresAfter.asKnown().getOrNull()?.validity() ?: 0) +
            (outcome.asKnown().getOrNull()?.validity() ?: 0) +
            (promptCacheOptions.asKnown().getOrNull()?.validity() ?: 0) +
            (review.asKnown().getOrNull()?.validity() ?: 0)

    /** The agent running in the session. */
    class Agent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val instructions: JsonField<String>,
        private val model: JsonField<String>,
        private val multiAgent: JsonField<MultiAgentConfig>,
        private val name: JsonField<String>,
        private val reasoning: JsonField<AgentReasoning>,
        private val serviceTier: JsonField<ServiceTier>,
        private val text: JsonField<AgentText>,
        private val tools: JsonField<List<AgentTool>>,
        private val compaction: JsonField<Compaction>,
        private val experimental: JsonField<Experimental>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("multi_agent")
            @ExcludeMissing
            multiAgent: JsonField<MultiAgentConfig> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reasoning")
            @ExcludeMissing
            reasoning: JsonField<AgentReasoning> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
            @JsonProperty("text") @ExcludeMissing text: JsonField<AgentText> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<AgentTool>> = JsonMissing.of(),
            @JsonProperty("compaction")
            @ExcludeMissing
            compaction: JsonField<Compaction> = JsonMissing.of(),
            @JsonProperty("experimental")
            @ExcludeMissing
            experimental: JsonField<Experimental> = JsonMissing.of(),
        ) : this(
            id,
            instructions,
            model,
            multiAgent,
            name,
            reasoning,
            serviceTier,
            text,
            tools.map { it.toImmutable() },
            compaction,
            experimental,
            mutableMapOf(),
        )

        /**
         * The ID of the agent. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun id(): java.util.Optional<String> = id.getOptional("id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun idOrThrow(): String = id.getRequired("id")

        /**
         * Custom instructions appended to the agent's default base instructions. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun instructions(): java.util.Optional<String> = instructions.getOptional("instructions")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun instructionsOrThrow(): String = instructions.getRequired("instructions")

        /**
         * The model used by the agent. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun model(): java.util.Optional<String> = model.getOptional("model")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelOrThrow(): String = model.getRequired("model")

        /**
         * Configuration for creating and coordinating subagents. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun multiAgent(): java.util.Optional<MultiAgentConfig> =
            multiAgent.getOptional("multi_agent")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun multiAgentOrThrow(): MultiAgentConfig = multiAgent.getRequired("multi_agent")

        /**
         * The reusable agent's name when the session was created, or null if no name was saved.
         * Later changes to the agent's name do not affect this value. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun name(): java.util.Optional<String> = name.getOptional("name")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun nameOrThrow(): String = name.getRequired("name")

        /**
         * The agent's reasoning configuration. The schema requires this property. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun reasoning(): java.util.Optional<AgentReasoning> = reasoning.getOptional("reasoning")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun reasoningOrThrow(): AgentReasoning = reasoning.getRequired("reasoning")

        /**
         * The effective service-tier policy for model requests. Defaults to `auto`. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serviceTier(): java.util.Optional<ServiceTier> = serviceTier.getOptional("service_tier")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serviceTierOrThrow(): ServiceTier = serviceTier.getRequired("service_tier")

        /**
         * Configuration for text generated by the agent. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun text(): java.util.Optional<AgentText> = text.getOptional("text")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun textOrThrow(): AgentText = text.getRequired("text")

        /**
         * Tools available to the agent. The schema requires this property. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun tools(): java.util.Optional<List<AgentTool>> = tools.getOptional("tools")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun toolsOrThrow(): List<AgentTool> = tools.getRequired("tools")

        /**
         * The effective context compaction settings. Returns empty if the JSON property is missing
         * or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun compaction(): java.util.Optional<Compaction> = compaction.getOptional("compaction")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun compactionOrThrow(): Compaction = compaction.getRequired("compaction")

        /**
         * The effective experimental settings for the agent. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun experimental(): java.util.Optional<Experimental> =
            experimental.getOptional("experimental")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun experimentalOrThrow(): Experimental = experimental.getRequired("experimental")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [instructions].
         *
         * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [multiAgent].
         *
         * Unlike [multiAgent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("multi_agent")
        @ExcludeMissing
        fun _multiAgent(): JsonField<MultiAgentConfig> = multiAgent

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [reasoning].
         *
         * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reasoning")
        @ExcludeMissing
        fun _reasoning(): JsonField<AgentReasoning> = reasoning

        /**
         * Returns the raw JSON value of [serviceTier].
         *
         * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("service_tier")
        @ExcludeMissing
        fun _serviceTier(): JsonField<ServiceTier> = serviceTier

        /**
         * Returns the raw JSON value of [text].
         *
         * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<AgentText> = text

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<AgentTool>> = tools

        /**
         * Returns the raw JSON value of [compaction].
         *
         * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("compaction")
        @ExcludeMissing
        fun _compaction(): JsonField<Compaction> = compaction

        /**
         * Returns the raw JSON value of [experimental].
         *
         * Unlike [experimental], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("experimental")
        @ExcludeMissing
        fun _experimental(): JsonField<Experimental> = experimental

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
                "id" to this.id,
                "instructions" to this.instructions,
                "model" to this.model,
                "multi_agent" to this.multiAgent,
                "name" to this.name,
                "reasoning" to this.reasoning,
                "service_tier" to this.serviceTier,
                "text" to this.text,
                "tools" to this.tools,
                "compaction" to this.compaction,
                "experimental" to this.experimental,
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
             * Returns a mutable builder for constructing an instance of [Agent].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .model()
             * .multiAgent()
             * .reasoning()
             * .serviceTier()
             * .text()
             * .tools()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Agent]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var instructions: JsonField<String>? = JsonNull.of()
            private var model: JsonField<String>? = null
            private var multiAgent: JsonField<MultiAgentConfig>? = null
            private var name: JsonField<String>? = JsonNull.of()
            private var reasoning: JsonField<AgentReasoning>? = null
            private var serviceTier: JsonField<ServiceTier>? = null
            private var text: JsonField<AgentText>? = null
            private var tools: JsonField<MutableList<AgentTool>>? = null
            private var compaction: JsonField<Compaction> = JsonMissing.of()
            private var experimental: JsonField<Experimental> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agent: Agent) = apply {
                id = agent.id
                instructions = agent.instructions
                model = agent.model
                multiAgent = agent.multiAgent
                name = agent.name
                reasoning = agent.reasoning
                serviceTier = agent.serviceTier
                text = agent.text
                tools = agent.tools.map { it.toMutableList() }
                compaction = agent.compaction
                experimental = agent.experimental
                additionalProperties = agent.additionalProperties.toMutableMap()
            }

            /** The ID of the agent. */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** Custom instructions appended to the agent's default base instructions. */
            fun instructions(instructions: String?) =
                instructions(JsonField.ofNullable(instructions))

            /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
            fun instructions(instructions: Optional<String>) =
                instructions(instructions.getOrNull())

            /**
             * Sets [Builder.instructions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.instructions] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun instructions(instructions: JsonField<String>) = apply {
                this.instructions = instructions
            }

            /** The model used by the agent. */
            fun model(model: String) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            /** Configuration for creating and coordinating subagents. */
            fun multiAgent(multiAgent: MultiAgentConfig) = multiAgent(JsonField.of(multiAgent))

            /**
             * Sets [Builder.multiAgent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.multiAgent] with a well-typed [MultiAgentConfig]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun multiAgent(multiAgent: JsonField<MultiAgentConfig>) = apply {
                this.multiAgent = multiAgent
            }

            /**
             * The reusable agent's name when the session was created, or null if no name was saved.
             * Later changes to the agent's name do not affect this value.
             */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** The agent's reasoning configuration. */
            fun reasoning(reasoning: AgentReasoning) = reasoning(JsonField.of(reasoning))

            /**
             * Sets [Builder.reasoning] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reasoning] with a well-typed [AgentReasoning] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reasoning(reasoning: JsonField<AgentReasoning>) = apply {
                this.reasoning = reasoning
            }

            /** The effective service-tier policy for model requests. Defaults to `auto`. */
            fun serviceTier(serviceTier: ServiceTier) = serviceTier(JsonField.of(serviceTier))

            /**
             * Sets [Builder.serviceTier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceTier] with a well-typed [ServiceTier] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serviceTier(serviceTier: JsonField<ServiceTier>) = apply {
                this.serviceTier = serviceTier
            }

            /** Configuration for text generated by the agent. */
            fun text(text: AgentText) = text(JsonField.of(text))

            /**
             * Sets [Builder.text] to an arbitrary JSON value.
             *
             * You should usually call [Builder.text] with a well-typed [AgentText] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun text(text: JsonField<AgentText>) = apply { this.text = text }

            /** Tools available to the agent. */
            fun tools(tools: List<AgentTool>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<AgentTool>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<AgentTool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [AgentTool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: AgentTool) = apply {
                tools =
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `AgentTool.ofFunction(function)`. */
            fun addTool(function: AgentTool.Function) = addTool(AgentTool.ofFunction(function))

            /**
             * Alias for calling [addTool] with
             * `AgentTool.ofProgrammaticToolCalling(programmaticToolCalling)`.
             */
            fun addTool(programmaticToolCalling: AgentTool.ProgrammaticToolCalling) =
                addTool(AgentTool.ofProgrammaticToolCalling(programmaticToolCalling))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AgentTool.ProgrammaticToolCalling.builder()
             *     .enabled(enabled)
             *     .build()
             * ```
             */
            fun addProgrammaticToolCallingTool(enabled: Boolean) =
                addTool(AgentTool.ProgrammaticToolCalling.builder().enabled(enabled).build())

            /** Alias for calling [addTool] with `AgentTool.ofMcp(mcp)`. */
            fun addTool(mcp: AgentTool.Mcp) = addTool(AgentTool.ofMcp(mcp))

            /** Alias for calling [addTool] with `AgentTool.ofWebSearch(webSearch)`. */
            fun addTool(webSearch: AgentTool.WebSearch) = addTool(AgentTool.ofWebSearch(webSearch))

            /** Alias for calling [addTool] with `AgentTool.ofComputerUse(computerUse)`. */
            fun addTool(computerUse: AgentTool.ComputerUse) =
                addTool(AgentTool.ofComputerUse(computerUse))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AgentTool.ComputerUse.builder()
             *     .includeScreenshots(includeScreenshots)
             *     .build()
             * ```
             */
            fun addComputerUseTool(includeScreenshots: Boolean) =
                addTool(
                    AgentTool.ComputerUse.builder().includeScreenshots(includeScreenshots).build()
                )

            /** Alias for calling [addTool] with `AgentTool.ofAutomations()`. */
            fun addToolAutomations() = addTool(AgentTool.ofAutomations())

            /** Alias for calling [addTool] with `AgentTool.ofMemory(memory)`. */
            fun addTool(memory: AgentTool.Memory) = addTool(AgentTool.ofMemory(memory))

            /** Alias for calling [addTool] with `AgentTool.ofHistory(history)`. */
            fun addTool(history: AgentTool.History) = addTool(AgentTool.ofHistory(history))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AgentTool.History.builder()
             *     .storeId(storeId)
             *     .build()
             * ```
             */
            fun addHistoryTool(storeId: String?) =
                addTool(AgentTool.History.builder().storeId(storeId).build())

            /** Alias for calling [addHistoryTool] with `storeId.orElse(null)`. */
            fun addHistoryTool(storeId: Optional<String>) = addHistoryTool(storeId.getOrNull())

            /** The effective context compaction settings. */
            fun compaction(compaction: Compaction) = compaction(JsonField.of(compaction))

            /**
             * Sets [Builder.compaction] to an arbitrary JSON value.
             *
             * You should usually call [Builder.compaction] with a well-typed [Compaction] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun compaction(compaction: JsonField<Compaction>) = apply {
                this.compaction = compaction
            }

            /** The effective experimental settings for the agent. */
            fun experimental(experimental: Experimental) = experimental(JsonField.of(experimental))

            /**
             * Sets [Builder.experimental] to an arbitrary JSON value.
             *
             * You should usually call [Builder.experimental] with a well-typed [Experimental] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun experimental(experimental: JsonField<Experimental>) = apply {
                this.experimental = experimental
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
             * Returns an immutable instance of [Agent].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .model()
             * .multiAgent()
             * .reasoning()
             * .serviceTier()
             * .text()
             * .tools()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Agent =
                Agent(
                    checkRequired("id", id),
                    checkRequired("instructions", instructions),
                    checkRequired("model", model),
                    checkRequired("multiAgent", multiAgent),
                    checkRequired("name", name),
                    checkRequired("reasoning", reasoning),
                    checkRequired("serviceTier", serviceTier),
                    checkRequired("text", text),
                    checkRequired("tools", tools).map { it.toImmutable() },
                    compaction,
                    experimental,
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
        fun validate(): Agent = apply {
            if (validated) {
                return@apply
            }

            idOrThrow()
            instructions()
            modelOrThrow()
            multiAgentOrThrow().validate()
            name()
            reasoningOrThrow().validate()
            serviceTierOrThrow().validate()
            textOrThrow().validate()
            toolsOrThrow().forEach { it.validate() }
            compaction().ifPresent { it.validate() }
            experimental().ifPresent { it.validate() }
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (multiAgent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (text.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (compaction.asKnown().getOrNull()?.validity() ?: 0) +
                (experimental.asKnown().getOrNull()?.validity() ?: 0)

        /** The effective service-tier policy for model requests. Defaults to `auto`. */
        class ServiceTier @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val AUTO = of("auto")

                @JvmField val DEFAULT = of("default")

                @JvmField val FLEX = of("flex")

                @JvmField val PRIORITY = of("priority")

                @JvmField val FAST = of("fast")

                @JvmField val ULTRAFAST = of("ultrafast")

                @JvmStatic fun of(value: String) = ServiceTier(JsonField.of(value))
            }

            /** An enum containing [ServiceTier]'s known values. */
            enum class Known {
                AUTO,
                DEFAULT,
                FLEX,
                PRIORITY,
                FAST,
                ULTRAFAST,
            }

            /**
             * An enum containing [ServiceTier]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ServiceTier] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                DEFAULT,
                FLEX,
                PRIORITY,
                FAST,
                ULTRAFAST,
                /**
                 * An enum member indicating that [ServiceTier] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    AUTO -> Value.AUTO
                    DEFAULT -> Value.DEFAULT
                    FLEX -> Value.FLEX
                    PRIORITY -> Value.PRIORITY
                    FAST -> Value.FAST
                    ULTRAFAST -> Value.ULTRAFAST
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    AUTO -> Known.AUTO
                    DEFAULT -> Known.DEFAULT
                    FLEX -> Known.FLEX
                    PRIORITY -> Known.PRIORITY
                    FAST -> Known.FAST
                    ULTRAFAST -> Known.ULTRAFAST
                    else -> throw OpenAIInvalidDataException("Unknown ServiceTier: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    OpenAIInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ServiceTier = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ServiceTier && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The effective context compaction settings. */
        class Compaction
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val async: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("async") @ExcludeMissing async: JsonField<Boolean> = JsonMissing.of()
            ) : this(async, mutableMapOf())

            /**
             * Always false. Context compaction is blocking. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun async(): java.util.Optional<Boolean> = async.getOptional("async")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun asyncOrThrow(): Boolean = async.getRequired("async")

            /**
             * Returns the raw JSON value of [async].
             *
             * Unlike [async], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("async") @ExcludeMissing fun _async(): JsonField<Boolean> = async

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(additionalProperties, "async" to this.async)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Compaction].
                 *
                 * The following fields are required:
                 * ```java
                 * .async()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Compaction]. */
            class Builder internal constructor() {

                private var async: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(compaction: Compaction) = apply {
                    async = compaction.async
                    additionalProperties = compaction.additionalProperties.toMutableMap()
                }

                /** Always false. Context compaction is blocking. */
                fun async(async: Boolean) = async(JsonField.of(async))

                /**
                 * Sets [Builder.async] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.async] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun async(async: JsonField<Boolean>) = apply { this.async = async }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Compaction].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .async()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Compaction =
                    Compaction(checkRequired("async", async), additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Compaction = apply {
                if (validated) {
                    return@apply
                }

                asyncOrThrow()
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
            @JvmSynthetic internal fun validity(): Int = (if (async.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Compaction &&
                    async == other.async &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(async, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Compaction{async=$async, additionalProperties=$additionalProperties}"
        }

        /** The effective experimental settings for the agent. */
        class Experimental
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val timeAwareness: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("time_awareness")
                @ExcludeMissing
                timeAwareness: JsonField<Boolean> = JsonMissing.of()
            ) : this(timeAwareness, mutableMapOf())

            /**
             * Whether the model receives periodic current-time reminders. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun timeAwareness(): java.util.Optional<Boolean> =
                timeAwareness.getOptional("time_awareness")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun timeAwarenessOrThrow(): Boolean = timeAwareness.getRequired("time_awareness")

            /**
             * Returns the raw JSON value of [timeAwareness].
             *
             * Unlike [timeAwareness], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("time_awareness")
            @ExcludeMissing
            fun _timeAwareness(): JsonField<Boolean> = timeAwareness

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(additionalProperties, "time_awareness" to this.timeAwareness)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Experimental].
                 *
                 * The following fields are required:
                 * ```java
                 * .timeAwareness()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Experimental]. */
            class Builder internal constructor() {

                private var timeAwareness: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(experimental: Experimental) = apply {
                    timeAwareness = experimental.timeAwareness
                    additionalProperties = experimental.additionalProperties.toMutableMap()
                }

                /** Whether the model receives periodic current-time reminders. */
                fun timeAwareness(timeAwareness: Boolean) =
                    timeAwareness(JsonField.of(timeAwareness))

                /**
                 * Sets [Builder.timeAwareness] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timeAwareness] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun timeAwareness(timeAwareness: JsonField<Boolean>) = apply {
                    this.timeAwareness = timeAwareness
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Experimental].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .timeAwareness()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Experimental =
                    Experimental(
                        checkRequired("timeAwareness", timeAwareness),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Experimental = apply {
                if (validated) {
                    return@apply
                }

                timeAwarenessOrThrow()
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
            internal fun validity(): Int = (if (timeAwareness.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Experimental &&
                    timeAwareness == other.timeAwareness &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(timeAwareness, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Experimental{timeAwareness=$timeAwareness, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Agent &&
                id == other.id &&
                instructions == other.instructions &&
                model == other.model &&
                multiAgent == other.multiAgent &&
                name == other.name &&
                reasoning == other.reasoning &&
                serviceTier == other.serviceTier &&
                text == other.text &&
                tools == other.tools &&
                compaction == other.compaction &&
                experimental == other.experimental &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                instructions,
                model,
                multiAgent,
                name,
                reasoning,
                serviceTier,
                text,
                tools,
                compaction,
                experimental,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Agent{id=$id, instructions=$instructions, model=$model, multiAgent=$multiAgent, name=$name, reasoning=$reasoning, serviceTier=$serviceTier, text=$text, tools=$tools, compaction=$compaction, experimental=$experimental, additionalProperties=$additionalProperties}"
    }

    /** Custom string key-value pairs attached to the session. */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> = collectAllProperties(additionalProperties)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            /** Adds a string-valued property. */
            fun putProperty(key: String, value: String) = apply {
                putAdditionalProperty(key, JsonValue.from(value))
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    /** An action that must be completed before a session can continue. */
    @JsonDeserialize(using = RequiredAction.Deserializer::class)
    @JsonSerialize(using = RequiredAction.Serializer::class)
    class RequiredAction
    private constructor(
        private val mcpApprovalRequest: McpApprovalRequest? = null,
        private val computerUseApprovalRequest: ComputerUseApprovalRequest? = null,
        private val functionCall: FunctionCall? = null,
        private val environmentConnection: EnvironmentConnection? = null,
        private val _json: JsonValue? = null,
    ) {

        /** Respond to an MCP tool-call approval request. */
        fun mcpApprovalRequest(): Optional<McpApprovalRequest> =
            Optional.ofNullable(mcpApprovalRequest)

        /** Respond to a computer-use request. */
        fun computerUseApprovalRequest(): Optional<ComputerUseApprovalRequest> =
            Optional.ofNullable(computerUseApprovalRequest)

        /** Run a function tool and submit its result. */
        fun functionCall(): Optional<FunctionCall> = Optional.ofNullable(functionCall)

        /** Reconnect a session environment. */
        fun environmentConnection(): Optional<EnvironmentConnection> =
            Optional.ofNullable(environmentConnection)

        fun isMcpApprovalRequest(): Boolean = mcpApprovalRequest != null

        fun isComputerUseApprovalRequest(): Boolean = computerUseApprovalRequest != null

        fun isFunctionCall(): Boolean = functionCall != null

        fun isEnvironmentConnection(): Boolean = environmentConnection != null

        /** Respond to an MCP tool-call approval request. */
        fun asMcpApprovalRequest(): McpApprovalRequest =
            mcpApprovalRequest.getOrThrow("mcpApprovalRequest")

        /** Respond to a computer-use request. */
        fun asComputerUseApprovalRequest(): ComputerUseApprovalRequest =
            computerUseApprovalRequest.getOrThrow("computerUseApprovalRequest")

        /** Run a function tool and submit its result. */
        fun asFunctionCall(): FunctionCall = functionCall.getOrThrow("functionCall")

        /** Reconnect a session environment. */
        fun asEnvironmentConnection(): EnvironmentConnection =
            environmentConnection.getOrThrow("environmentConnection")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.openai.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = requiredAction.accept(new RequiredAction.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitMcpApprovalRequest(McpApprovalRequest mcpApprovalRequest) {
         *         return Optional.of(mcpApprovalRequest.toString());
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                mcpApprovalRequest != null -> visitor.visitMcpApprovalRequest(mcpApprovalRequest)
                computerUseApprovalRequest != null ->
                    visitor.visitComputerUseApprovalRequest(computerUseApprovalRequest)
                functionCall != null -> visitor.visitFunctionCall(functionCall)
                environmentConnection != null ->
                    visitor.visitEnvironmentConnection(environmentConnection)
                else -> visitor.unknown(_json)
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
        fun validate(): RequiredAction = apply {
            if (validated) {
                return@apply
            }

            when {
                mcpApprovalRequest != null -> mcpApprovalRequest.validate()
                computerUseApprovalRequest != null -> computerUseApprovalRequest.validate()
                functionCall != null -> functionCall.validate()
                environmentConnection != null -> environmentConnection.validate()
                else -> throw OpenAIInvalidDataException("Unknown RequiredAction")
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                mcpApprovalRequest != null -> mcpApprovalRequest.validity()
                computerUseApprovalRequest != null -> computerUseApprovalRequest.validity()
                functionCall != null -> functionCall.validity()
                environmentConnection != null -> environmentConnection.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is RequiredAction &&
                mcpApprovalRequest == other.mcpApprovalRequest &&
                computerUseApprovalRequest == other.computerUseApprovalRequest &&
                functionCall == other.functionCall &&
                environmentConnection == other.environmentConnection &&
                (mcpApprovalRequest != null ||
                    computerUseApprovalRequest != null ||
                    functionCall != null ||
                    environmentConnection != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (
                mcpApprovalRequest == null &&
                    computerUseApprovalRequest == null &&
                    functionCall == null &&
                    environmentConnection == null
            )
                Objects.hash(_json)
            else
                Objects.hash(
                    mcpApprovalRequest,
                    computerUseApprovalRequest,
                    functionCall,
                    environmentConnection,
                )

        override fun toString(): String =
            when {
                mcpApprovalRequest != null ->
                    "RequiredAction{mcpApprovalRequest=$mcpApprovalRequest}"
                computerUseApprovalRequest != null ->
                    "RequiredAction{computerUseApprovalRequest=$computerUseApprovalRequest}"
                functionCall != null -> "RequiredAction{functionCall=$functionCall}"
                environmentConnection != null ->
                    "RequiredAction{environmentConnection=$environmentConnection}"
                _json != null -> "RequiredAction{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid RequiredAction")
            }

        companion object {

            /** Respond to an MCP tool-call approval request. */
            @JvmStatic
            fun ofMcpApprovalRequest(mcpApprovalRequest: McpApprovalRequest) =
                RequiredAction(mcpApprovalRequest = mcpApprovalRequest)

            /** Respond to a computer-use request. */
            @JvmStatic
            fun ofComputerUseApprovalRequest(
                computerUseApprovalRequest: ComputerUseApprovalRequest
            ) = RequiredAction(computerUseApprovalRequest = computerUseApprovalRequest)

            /** Run a function tool and submit its result. */
            @JvmStatic
            fun ofFunctionCall(functionCall: FunctionCall) =
                RequiredAction(functionCall = functionCall)

            /** Reconnect a session environment. */
            @JvmStatic
            fun ofEnvironmentConnection(environmentConnection: EnvironmentConnection) =
                RequiredAction(environmentConnection = environmentConnection)
        }

        /**
         * An interface that defines how to map each variant of [RequiredAction] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            /** Respond to an MCP tool-call approval request. */
            fun visitMcpApprovalRequest(mcpApprovalRequest: McpApprovalRequest): T =
                unknown(JsonValue.from(mcpApprovalRequest))

            /** Respond to a computer-use request. */
            fun visitComputerUseApprovalRequest(
                computerUseApprovalRequest: ComputerUseApprovalRequest
            ): T = unknown(JsonValue.from(computerUseApprovalRequest))

            /** Run a function tool and submit its result. */
            fun visitFunctionCall(functionCall: FunctionCall): T =
                unknown(JsonValue.from(functionCall))

            /** Reconnect a session environment. */
            fun visitEnvironmentConnection(environmentConnection: EnvironmentConnection): T =
                unknown(JsonValue.from(environmentConnection))

            /**
             * Maps an unknown variant of [RequiredAction] to a value of type [T].
             *
             * An instance of [RequiredAction] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown RequiredAction")
            }
        }

        internal class Deserializer : BaseDeserializer<RequiredAction>(RequiredAction::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): RequiredAction {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "mcp_approval_request" -> {
                        return tryDeserialize(node, McpApprovalRequest::class.javaObjectType)?.let {
                            RequiredAction(mcpApprovalRequest = it, _json = json)
                        } ?: RequiredAction(_json = json)
                    }
                    "computer_use_approval_request" -> {
                        return tryDeserialize(
                                node,
                                ComputerUseApprovalRequest::class.javaObjectType,
                            )
                            ?.let { RequiredAction(computerUseApprovalRequest = it, _json = json) }
                            ?: RequiredAction(_json = json)
                    }
                    "function_call" -> {
                        return tryDeserialize(node, FunctionCall::class.javaObjectType)?.let {
                            RequiredAction(functionCall = it, _json = json)
                        } ?: RequiredAction(_json = json)
                    }
                    "environment_connection" -> {
                        return tryDeserialize(node, EnvironmentConnection::class.javaObjectType)
                            ?.let { RequiredAction(environmentConnection = it, _json = json) }
                            ?: RequiredAction(_json = json)
                    }
                }

                return RequiredAction(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<RequiredAction>(RequiredAction::class) {

            override fun serialize(
                value: RequiredAction,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.mcpApprovalRequest != null ->
                        generator.writeObject(value.mcpApprovalRequest)
                    value.computerUseApprovalRequest != null ->
                        generator.writeObject(value.computerUseApprovalRequest)
                    value.functionCall != null -> generator.writeObject(value.functionCall)
                    value.environmentConnection != null ->
                        generator.writeObject(value.environmentConnection)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid RequiredAction")
                }
            }
        }

        /** Respond to an MCP tool-call approval request. */
        class McpApprovalRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val request: JsonField<Request>,
            private val requestId: JsonField<String>,
            private val turnId: JsonField<String>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("request")
                @ExcludeMissing
                request: JsonField<Request> = JsonMissing.of(),
                @JsonProperty("request_id")
                @ExcludeMissing
                requestId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("turn_id")
                @ExcludeMissing
                turnId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(request, requestId, turnId, type, mutableMapOf())

            /**
             * Information for presenting an MCP approval. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun request(): java.util.Optional<Request> = request.getOptional("request")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun requestOrThrow(): Request = request.getRequired("request")

            /**
             * The opaque approval ID to echo when responding. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun requestId(): java.util.Optional<String> = requestId.getOptional("request_id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun requestIdOrThrow(): String = requestId.getRequired("request_id")

            /**
             * The turn that requested approval. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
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
             * The type of the object. Always `mcp_approval_request`. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("mcp_approval_request")) ->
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
             * Returns the raw JSON value of [request].
             *
             * Unlike [request], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("request") @ExcludeMissing fun _request(): JsonField<Request> = request

            /**
             * Returns the raw JSON value of [requestId].
             *
             * Unlike [requestId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("request_id")
            @ExcludeMissing
            fun _requestId(): JsonField<String> = requestId

            /**
             * Returns the raw JSON value of [turnId].
             *
             * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "request" to this.request,
                    "request_id" to this.requestId,
                    "turn_id" to this.turnId,
                    "type" to this.type,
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
                 * Returns a mutable builder for constructing an instance of [McpApprovalRequest].
                 *
                 * The following fields are required:
                 * ```java
                 * .request()
                 * .requestId()
                 * .turnId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [McpApprovalRequest]. */
            class Builder internal constructor() {

                private var request: JsonField<Request>? = null
                private var requestId: JsonField<String>? = null
                private var turnId: JsonField<String>? = null
                private var type: JsonValue = JsonValue.from("mcp_approval_request")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(mcpApprovalRequest: McpApprovalRequest) = apply {
                    request = mcpApprovalRequest.request
                    requestId = mcpApprovalRequest.requestId
                    turnId = mcpApprovalRequest.turnId
                    type = mcpApprovalRequest.type
                    additionalProperties = mcpApprovalRequest.additionalProperties.toMutableMap()
                }

                /** Information for presenting an MCP approval. */
                fun request(request: Request) = request(JsonField.of(request))

                /**
                 * Sets [Builder.request] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.request] with a well-typed [Request] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun request(request: JsonField<Request>) = apply { this.request = request }

                /** The opaque approval ID to echo when responding. */
                fun requestId(requestId: String) = requestId(JsonField.of(requestId))

                /**
                 * Sets [Builder.requestId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.requestId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun requestId(requestId: JsonField<String>) = apply { this.requestId = requestId }

                /** The turn that requested approval. */
                fun turnId(turnId: String) = turnId(JsonField.of(turnId))

                /**
                 * Sets [Builder.turnId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.turnId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("mcp_approval_request")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [McpApprovalRequest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .request()
                 * .requestId()
                 * .turnId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): McpApprovalRequest =
                    McpApprovalRequest(
                        checkRequired("request", request),
                        checkRequired("requestId", requestId),
                        checkRequired("turnId", turnId),
                        type,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): McpApprovalRequest = apply {
                if (validated) {
                    return@apply
                }

                requestOrThrow().validate()
                requestIdOrThrow()
                turnIdOrThrow()
                typeOrThrow()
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
                (request.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (requestId.asKnown().isPresent) 1 else 0) +
                    (if (turnId.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("mcp_approval_request")) 1 else 0 }

            /** Information for presenting an MCP approval. */
            class Request
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val arguments: JsonValue,
                private val message: JsonField<String>,
                private val name: JsonField<String>,
                private val serverLabel: JsonField<String>,
                private val type: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("arguments")
                    @ExcludeMissing
                    arguments: JsonValue = JsonMissing.of(),
                    @JsonProperty("message")
                    @ExcludeMissing
                    message: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("server_label")
                    @ExcludeMissing
                    serverLabel: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                ) : this(arguments, message, name, serverLabel, type, mutableMapOf())

                /**
                 * The tool arguments as JSON, or null when CCA does not provide them. The schema
                 * requires this property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun arguments(): java.util.Optional<JsonValue> {
                    val raw = arguments
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun argumentsOrThrow(): JsonValue =
                    arguments().orElseGet { arguments.getRequired("arguments") }

                @JsonProperty("arguments")
                @ExcludeMissing
                fun _arguments(): JsonField<JsonValue> = arguments

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun message(): java.util.Optional<String> = message.getOptional("message")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun messageOrThrow(): String = message.getRequired("message")

                /**
                 * The tool name, or null when CCA does not provide it. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun name(): java.util.Optional<String> = name.getOptional("name")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun nameOrThrow(): String = name.getRequired("name")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun serverLabel(): java.util.Optional<String> =
                    serverLabel.getOptional("server_label")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun serverLabelOrThrow(): String = serverLabel.getRequired("server_label")

                /**
                 * The type of the object. Always `mcp_tool_call`. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = type
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("mcp_tool_call")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                /**
                 * Returns the raw JSON value of [message].
                 *
                 * Unlike [message], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [serverLabel].
                 *
                 * Unlike [serverLabel], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("server_label")
                @ExcludeMissing
                fun _serverLabel(): JsonField<String> = serverLabel

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "arguments" to this.arguments,
                        "message" to this.message,
                        "name" to this.name,
                        "server_label" to this.serverLabel,
                        "type" to this.type,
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
                     * Returns a mutable builder for constructing an instance of [Request].
                     *
                     * The following fields are required:
                     * ```java
                     * .arguments()
                     * .message()
                     * .serverLabel()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Request]. */
                class Builder internal constructor() {

                    private var arguments: JsonValue? = null
                    private var message: JsonField<String>? = null
                    private var name: JsonField<String>? = JsonNull.of()
                    private var serverLabel: JsonField<String>? = null
                    private var type: JsonValue = JsonValue.from("mcp_tool_call")
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(request: Request) = apply {
                        arguments = request.arguments
                        message = request.message
                        name = request.name
                        serverLabel = request.serverLabel
                        type = request.type
                        additionalProperties = request.additionalProperties.toMutableMap()
                    }

                    /** The tool arguments as JSON, or null when CCA does not provide them. */
                    fun arguments(arguments: JsonValue) = apply { this.arguments = arguments }

                    fun message(message: String) = message(JsonField.of(message))

                    /**
                     * Sets [Builder.message] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.message] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun message(message: JsonField<String>) = apply { this.message = message }

                    /** The tool name, or null when CCA does not provide it. */
                    fun name(name: String?) = name(JsonField.ofNullable(name))

                    /** Alias for calling [Builder.name] with `name.orElse(null)`. */
                    fun name(name: Optional<String>) = name(name.getOrNull())

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    fun serverLabel(serverLabel: String) = serverLabel(JsonField.of(serverLabel))

                    /**
                     * Sets [Builder.serverLabel] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.serverLabel] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun serverLabel(serverLabel: JsonField<String>) = apply {
                        this.serverLabel = serverLabel
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("mcp_tool_call")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun type(type: JsonValue) = apply { this.type = type }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Request].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .arguments()
                     * .message()
                     * .serverLabel()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Request =
                        Request(
                            checkRequired("arguments", arguments),
                            checkRequired("message", message),
                            checkRequired("name", name),
                            checkRequired("serverLabel", serverLabel),
                            type,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Request = apply {
                    if (validated) {
                        return@apply
                    }

                    messageOrThrow()
                    name()
                    serverLabelOrThrow()
                    typeOrThrow()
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
                    (if (message.asKnown().isPresent) 1 else 0) +
                        (if (name.asKnown().isPresent) 1 else 0) +
                        (if (serverLabel.asKnown().isPresent) 1 else 0) +
                        type.let { if (it == JsonValue.from("mcp_tool_call")) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Request &&
                        arguments == other.arguments &&
                        message == other.message &&
                        name == other.name &&
                        serverLabel == other.serverLabel &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(arguments, message, name, serverLabel, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Request{arguments=$arguments, message=$message, name=$name, serverLabel=$serverLabel, type=$type, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is McpApprovalRequest &&
                    request == other.request &&
                    requestId == other.requestId &&
                    turnId == other.turnId &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(request, requestId, turnId, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "McpApprovalRequest{request=$request, requestId=$requestId, turnId=$turnId, type=$type, additionalProperties=$additionalProperties}"
        }

        /** Respond to a computer-use request. */
        class ComputerUseApprovalRequest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val request: JsonField<Request>,
            private val requestId: JsonField<String>,
            private val turnId: JsonField<String>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("request")
                @ExcludeMissing
                request: JsonField<Request> = JsonMissing.of(),
                @JsonProperty("request_id")
                @ExcludeMissing
                requestId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("turn_id")
                @ExcludeMissing
                turnId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(request, requestId, turnId, type, mutableMapOf())

            /**
             * The information needed to render the request. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun request(): java.util.Optional<Request> = request.getOptional("request")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun requestOrThrow(): Request = request.getRequired("request")

            /**
             * The registered request ID to echo when responding. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun requestId(): java.util.Optional<String> = requestId.getOptional("request_id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun requestIdOrThrow(): String = requestId.getRequired("request_id")

            /**
             * The turn that requested approval. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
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
             * The type of the object. Always `computer_use_approval_request`. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("computer_use_approval_request")) ->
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
             * Returns the raw JSON value of [request].
             *
             * Unlike [request], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("request") @ExcludeMissing fun _request(): JsonField<Request> = request

            /**
             * Returns the raw JSON value of [requestId].
             *
             * Unlike [requestId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("request_id")
            @ExcludeMissing
            fun _requestId(): JsonField<String> = requestId

            /**
             * Returns the raw JSON value of [turnId].
             *
             * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "request" to this.request,
                    "request_id" to this.requestId,
                    "turn_id" to this.turnId,
                    "type" to this.type,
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
                 * [ComputerUseApprovalRequest].
                 *
                 * The following fields are required:
                 * ```java
                 * .request()
                 * .requestId()
                 * .turnId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ComputerUseApprovalRequest]. */
            class Builder internal constructor() {

                private var request: JsonField<Request>? = null
                private var requestId: JsonField<String>? = null
                private var turnId: JsonField<String>? = null
                private var type: JsonValue = JsonValue.from("computer_use_approval_request")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(computerUseApprovalRequest: ComputerUseApprovalRequest) = apply {
                    request = computerUseApprovalRequest.request
                    requestId = computerUseApprovalRequest.requestId
                    turnId = computerUseApprovalRequest.turnId
                    type = computerUseApprovalRequest.type
                    additionalProperties =
                        computerUseApprovalRequest.additionalProperties.toMutableMap()
                }

                /** The information needed to render the request. */
                fun request(request: Request) = request(JsonField.of(request))

                /**
                 * Sets [Builder.request] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.request] with a well-typed [Request] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun request(request: JsonField<Request>) = apply { this.request = request }

                /**
                 * Alias for calling [request] with
                 * `Request.ofBrowserAuthentication(browserAuthentication)`.
                 */
                fun request(browserAuthentication: Request.BrowserAuthentication) =
                    request(Request.ofBrowserAuthentication(browserAuthentication))

                /**
                 * Alias for calling [request] with
                 * `Request.ofBrowserOriginAccess(browserOriginAccess)`.
                 */
                fun request(browserOriginAccess: Request.BrowserOriginAccess) =
                    request(Request.ofBrowserOriginAccess(browserOriginAccess))

                /** The registered request ID to echo when responding. */
                fun requestId(requestId: String) = requestId(JsonField.of(requestId))

                /**
                 * Sets [Builder.requestId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.requestId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun requestId(requestId: JsonField<String>) = apply { this.requestId = requestId }

                /** The turn that requested approval. */
                fun turnId(turnId: String) = turnId(JsonField.of(turnId))

                /**
                 * Sets [Builder.turnId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.turnId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("computer_use_approval_request")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [ComputerUseApprovalRequest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .request()
                 * .requestId()
                 * .turnId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ComputerUseApprovalRequest =
                    ComputerUseApprovalRequest(
                        checkRequired("request", request),
                        checkRequired("requestId", requestId),
                        checkRequired("turnId", turnId),
                        type,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ComputerUseApprovalRequest = apply {
                if (validated) {
                    return@apply
                }

                requestOrThrow().validate()
                requestIdOrThrow()
                turnIdOrThrow()
                typeOrThrow()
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
                (request.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (requestId.asKnown().isPresent) 1 else 0) +
                    (if (turnId.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("computer_use_approval_request")) 1 else 0 }

            /** The information needed to render the request. */
            @JsonDeserialize(using = Request.Deserializer::class)
            @JsonSerialize(using = Request.Serializer::class)
            class Request
            private constructor(
                private val browserAuthentication: BrowserAuthentication? = null,
                private val browserOriginAccess: BrowserOriginAccess? = null,
                private val _json: JsonValue? = null,
            ) {

                /** A registered form awaiting the application's response. */
                fun browserAuthentication(): Optional<BrowserAuthentication> =
                    Optional.ofNullable(browserAuthentication)

                /** A browser origin awaiting the application's approval decision. */
                fun browserOriginAccess(): Optional<BrowserOriginAccess> =
                    Optional.ofNullable(browserOriginAccess)

                fun isBrowserAuthentication(): Boolean = browserAuthentication != null

                fun isBrowserOriginAccess(): Boolean = browserOriginAccess != null

                /** A registered form awaiting the application's response. */
                fun asBrowserAuthentication(): BrowserAuthentication =
                    browserAuthentication.getOrThrow("browserAuthentication")

                /** A browser origin awaiting the application's approval decision. */
                fun asBrowserOriginAccess(): BrowserOriginAccess =
                    browserOriginAccess.getOrThrow("browserOriginAccess")

                fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```java
                 * import com.openai.core.JsonValue;
                 * import java.util.Optional;
                 *
                 * Optional<String> result = request.accept(new Request.Visitor<Optional<String>>() {
                 *     @Override
                 *     public Optional<String> visitBrowserAuthentication(BrowserAuthentication browserAuthentication) {
                 *         return Optional.of(browserAuthentication.toString());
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
                 * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        browserAuthentication != null ->
                            visitor.visitBrowserAuthentication(browserAuthentication)
                        browserOriginAccess != null ->
                            visitor.visitBrowserOriginAccess(browserOriginAccess)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Request = apply {
                    if (validated) {
                        return@apply
                    }

                    when {
                        browserAuthentication != null -> browserAuthentication.validate()
                        browserOriginAccess != null -> browserOriginAccess.validate()
                        else -> throw OpenAIInvalidDataException("Unknown Request")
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    when {
                        browserAuthentication != null -> browserAuthentication.validity()
                        browserOriginAccess != null -> browserOriginAccess.validity()
                        else -> 0
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Request &&
                        browserAuthentication == other.browserAuthentication &&
                        browserOriginAccess == other.browserOriginAccess &&
                        (browserAuthentication != null ||
                            browserOriginAccess != null ||
                            _json == other._json)
                }

                override fun hashCode(): Int =
                    if (browserAuthentication == null && browserOriginAccess == null)
                        Objects.hash(_json)
                    else Objects.hash(browserAuthentication, browserOriginAccess)

                override fun toString(): String =
                    when {
                        browserAuthentication != null ->
                            "Request{browserAuthentication=$browserAuthentication}"
                        browserOriginAccess != null ->
                            "Request{browserOriginAccess=$browserOriginAccess}"
                        _json != null -> "Request{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Request")
                    }

                companion object {

                    /** A registered form awaiting the application's response. */
                    @JvmStatic
                    fun ofBrowserAuthentication(browserAuthentication: BrowserAuthentication) =
                        Request(browserAuthentication = browserAuthentication)

                    /** A browser origin awaiting the application's approval decision. */
                    @JvmStatic
                    fun ofBrowserOriginAccess(browserOriginAccess: BrowserOriginAccess) =
                        Request(browserOriginAccess = browserOriginAccess)
                }

                /**
                 * An interface that defines how to map each variant of [Request] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    /** A registered form awaiting the application's response. */
                    fun visitBrowserAuthentication(
                        browserAuthentication: BrowserAuthentication
                    ): T = unknown(JsonValue.from(browserAuthentication))

                    /** A browser origin awaiting the application's approval decision. */
                    fun visitBrowserOriginAccess(browserOriginAccess: BrowserOriginAccess): T =
                        unknown(JsonValue.from(browserOriginAccess))

                    /**
                     * Maps an unknown variant of [Request] to a value of type [T].
                     *
                     * An instance of [Request] can contain an unknown variant if it was
                     * deserialized from data that doesn't match any known variant. For example, if
                     * the SDK is on an older version than the API, then the API may respond with
                     * new variants that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Request")
                    }
                }

                internal class Deserializer : BaseDeserializer<Request>(Request::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Request {
                        val json = JsonValue.fromJsonNode(node)
                        val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                        when (type) {
                            "browser_authentication" -> {
                                return tryDeserialize(
                                        node,
                                        BrowserAuthentication::class.javaObjectType,
                                    )
                                    ?.let { Request(browserAuthentication = it, _json = json) }
                                    ?: Request(_json = json)
                            }
                            "browser_origin_access" -> {
                                return tryDeserialize(
                                        node,
                                        BrowserOriginAccess::class.javaObjectType,
                                    )
                                    ?.let { Request(browserOriginAccess = it, _json = json) }
                                    ?: Request(_json = json)
                            }
                        }

                        return Request(_json = json)
                    }
                }

                internal class Serializer : BaseSerializer<Request>(Request::class) {

                    override fun serialize(
                        value: Request,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.browserAuthentication != null ->
                                generator.writeObject(value.browserAuthentication)
                            value.browserOriginAccess != null ->
                                generator.writeObject(value.browserOriginAccess)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Request")
                        }
                    }
                }

                /** A registered form awaiting the application's response. */
                class BrowserAuthentication
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val credentialOrigin: JsonField<String>,
                    private val fields: JsonField<List<Field>>,
                    private val options: JsonField<List<Option>>,
                    private val reason: JsonField<String>,
                    private val type: JsonValue,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("credential_origin")
                        @ExcludeMissing
                        credentialOrigin: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("fields")
                        @ExcludeMissing
                        fields: JsonField<List<Field>> = JsonMissing.of(),
                        @JsonProperty("options")
                        @ExcludeMissing
                        options: JsonField<List<Option>> = JsonMissing.of(),
                        @JsonProperty("reason")
                        @ExcludeMissing
                        reason: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                    ) : this(
                        credentialOrigin,
                        fields.map { it.toImmutable() },
                        options.map { it.toImmutable() },
                        reason,
                        type,
                        mutableMapOf(),
                    )

                    /**
                     * The registered form or frame origin where values will be entered. The schema
                     * requires this property. Returns empty if the JSON property is missing or
                     * null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun credentialOrigin(): java.util.Optional<String> =
                        credentialOrigin.getOptional("credential_origin")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun credentialOriginOrThrow(): String =
                        credentialOrigin.getRequired("credential_origin")

                    /**
                     * Controls to render. All submitted values are sensitive. The schema requires
                     * this property. Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun fields(): java.util.Optional<List<Field>> = fields.getOptional("fields")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun fieldsOrThrow(): List<Field> = fields.getRequired("fields")

                    /**
                     * Sign-in methods. Empty for a plain form. The schema requires this property.
                     * Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun options(): java.util.Optional<List<Option>> = options.getOptional("options")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun optionsOrThrow(): List<Option> = options.getRequired("options")

                    /**
                     * Why the agent needs the user to sign in. The schema requires this property.
                     * Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun reason(): java.util.Optional<String> = reason.getOptional("reason")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun reasonOrThrow(): String = reason.getRequired("reason")

                    /**
                     * The type of the object. Always `browser_authentication`. The schema requires
                     * this property. Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun type(): java.util.Optional<JsonValue> {
                        val raw = type
                        return when {
                            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                            !(raw == JsonValue.from("browser_authentication")) ->
                                throw OpenAIInvalidDataException("`type` is invalid")
                            else -> java.util.Optional.of(raw)
                        }
                    }

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                    /**
                     * Returns the raw JSON value of [credentialOrigin].
                     *
                     * Unlike [credentialOrigin], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("credential_origin")
                    @ExcludeMissing
                    fun _credentialOrigin(): JsonField<String> = credentialOrigin

                    /**
                     * Returns the raw JSON value of [fields].
                     *
                     * Unlike [fields], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("fields")
                    @ExcludeMissing
                    fun _fields(): JsonField<List<Field>> = fields

                    /**
                     * Returns the raw JSON value of [options].
                     *
                     * Unlike [options], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("options")
                    @ExcludeMissing
                    fun _options(): JsonField<List<Option>> = options

                    /**
                     * Returns the raw JSON value of [reason].
                     *
                     * Unlike [reason], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("reason")
                    @ExcludeMissing
                    fun _reason(): JsonField<String> = reason

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(
                            additionalProperties,
                            "credential_origin" to this.credentialOrigin,
                            "fields" to this.fields,
                            "options" to this.options,
                            "reason" to this.reason,
                            "type" to this.type,
                        )

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [BrowserAuthentication].
                         *
                         * The following fields are required:
                         * ```java
                         * .fields()
                         * .options()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [BrowserAuthentication]. */
                    class Builder internal constructor() {

                        private var credentialOrigin: JsonField<String>? = JsonNull.of()
                        private var fields: JsonField<MutableList<Field>>? = null
                        private var options: JsonField<MutableList<Option>>? = null
                        private var reason: JsonField<String>? = JsonNull.of()
                        private var type: JsonValue = JsonValue.from("browser_authentication")
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(browserAuthentication: BrowserAuthentication) = apply {
                            credentialOrigin = browserAuthentication.credentialOrigin
                            fields = browserAuthentication.fields.map { it.toMutableList() }
                            options = browserAuthentication.options.map { it.toMutableList() }
                            reason = browserAuthentication.reason
                            type = browserAuthentication.type
                            additionalProperties =
                                browserAuthentication.additionalProperties.toMutableMap()
                        }

                        /** The registered form or frame origin where values will be entered. */
                        fun credentialOrigin(credentialOrigin: String?) =
                            credentialOrigin(JsonField.ofNullable(credentialOrigin))

                        /**
                         * Alias for calling [Builder.credentialOrigin] with
                         * `credentialOrigin.orElse(null)`.
                         */
                        fun credentialOrigin(credentialOrigin: Optional<String>) =
                            credentialOrigin(credentialOrigin.getOrNull())

                        /**
                         * Sets [Builder.credentialOrigin] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.credentialOrigin] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun credentialOrigin(credentialOrigin: JsonField<String>) = apply {
                            this.credentialOrigin = credentialOrigin
                        }

                        /** Controls to render. All submitted values are sensitive. */
                        fun fields(fields: List<Field>) = fields(JsonField.of(fields))

                        /**
                         * Sets [Builder.fields] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.fields] with a well-typed `List<Field>`
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun fields(fields: JsonField<List<Field>>) = apply {
                            this.fields = fields.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [Field] to [fields].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addField(field: Field) = apply {
                            fields =
                                (fields ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("fields", it).add(field)
                                }
                        }

                        /** Sign-in methods. Empty for a plain form. */
                        fun options(options: List<Option>) = options(JsonField.of(options))

                        /**
                         * Sets [Builder.options] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.options] with a well-typed
                         * `List<Option>` value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun options(options: JsonField<List<Option>>) = apply {
                            this.options = options.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [Option] to [options].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addOption(option: Option) = apply {
                            options =
                                (options ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("options", it).add(option)
                                }
                        }

                        /** Why the agent needs the user to sign in. */
                        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

                        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
                        fun reason(reason: Optional<String>) = reason(reason.getOrNull())

                        /**
                         * Sets [Builder.reason] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.reason] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                        /**
                         * Sets the field to an arbitrary JSON value.
                         *
                         * It is usually unnecessary to call this method because the field defaults
                         * to the following:
                         * ```java
                         * JsonValue.from("browser_authentication")
                         * ```
                         *
                         * This method is primarily for setting the field to an undocumented or not
                         * yet supported value.
                         */
                        fun type(type: JsonValue) = apply { this.type = type }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [BrowserAuthentication].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .fields()
                         * .options()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): BrowserAuthentication =
                            BrowserAuthentication(
                                checkRequired("credentialOrigin", credentialOrigin),
                                checkRequired("fields", fields).map { it.toImmutable() },
                                checkRequired("options", options).map { it.toImmutable() },
                                checkRequired("reason", reason),
                                type,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): BrowserAuthentication = apply {
                        if (validated) {
                            return@apply
                        }

                        credentialOrigin()
                        fieldsOrThrow().forEach { it.validate() }
                        optionsOrThrow().forEach { it.validate() }
                        reason()
                        typeOrThrow()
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
                        (if (credentialOrigin.asKnown().isPresent) 1 else 0) +
                            (fields.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                            (options.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                            (if (reason.asKnown().isPresent) 1 else 0) +
                            type.let {
                                if (it == JsonValue.from("browser_authentication")) 1 else 0
                            }

                    /** A control in a registered browser-login form. */
                    class Field
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val id: JsonField<String>,
                        private val label: JsonField<String>,
                        private val required: JsonField<Boolean>,
                        private val type: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("id")
                            @ExcludeMissing
                            id: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("label")
                            @ExcludeMissing
                            label: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("required")
                            @ExcludeMissing
                            required: JsonField<Boolean> = JsonMissing.of(),
                            @JsonProperty("type")
                            @ExcludeMissing
                            type: JsonField<String> = JsonMissing.of(),
                        ) : this(id, label, required, type, mutableMapOf())

                        /**
                         * The field ID to submit as field_id in a fields entry. The schema requires
                         * this property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun id(): java.util.Optional<String> = id.getOptional("id")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun idOrThrow(): String = id.getRequired("id")

                        /**
                         * The label to display beside the control. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun label(): java.util.Optional<String> = label.getOptional("label")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun labelOrThrow(): String = label.getRequired("label")

                        /**
                         * Whether this control requires a nonempty value. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun required(): java.util.Optional<Boolean> =
                            required.getOptional("required")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun requiredOrThrow(): Boolean = required.getRequired("required")

                        /**
                         * The rendering type, such as email, password, or text. The schema requires
                         * this property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun type(): java.util.Optional<String> = type.getOptional("type")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun typeOrThrow(): String = type.getRequired("type")

                        /**
                         * Returns the raw JSON value of [id].
                         *
                         * Unlike [id], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                        /**
                         * Returns the raw JSON value of [label].
                         *
                         * Unlike [label], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("label")
                        @ExcludeMissing
                        fun _label(): JsonField<String> = label

                        /**
                         * Returns the raw JSON value of [required].
                         *
                         * Unlike [required], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("required")
                        @ExcludeMissing
                        fun _required(): JsonField<Boolean> = required

                        /**
                         * Returns the raw JSON value of [type].
                         *
                         * Unlike [type], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

                        @JsonAnySetter
                        private fun putAdditionalProperty(key: String, value: JsonValue) {
                            additionalProperties.put(key, value)
                        }

                        /**
                         * Returns an immutable snapshot of all present JSON properties, including
                         * declared and additional properties.
                         *
                         * Keys use their JSON names. Declared properties take precedence over
                         * additional properties with the same name. Missing properties are omitted,
                         * while explicit nulls and unrecognized values are preserved.
                         */
                        fun _allProperties(): Map<String, JsonValue> =
                            collectAllProperties(
                                additionalProperties,
                                "id" to this.id,
                                "label" to this.label,
                                "required" to this.required,
                                "type" to this.type,
                            )

                        @JvmSynthetic
                        internal fun _additionalProperties(): Map<String, JsonValue> =
                            Collections.unmodifiableMap(additionalProperties)

                        @JsonAnyGetter
                        @ExcludeMissing
                        private fun additionalProperties(): Map<String, JsonValue> =
                            additionalProperties

                        fun toBuilder() = Builder().from(this)

                        companion object {

                            /**
                             * Returns a mutable builder for constructing an instance of [Field].
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .label()
                             * .required()
                             * .type()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Field]. */
                        class Builder internal constructor() {

                            private var id: JsonField<String>? = null
                            private var label: JsonField<String>? = null
                            private var required: JsonField<Boolean>? = null
                            private var type: JsonField<String>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(field: Field) = apply {
                                id = field.id
                                label = field.label
                                required = field.required
                                type = field.type
                                additionalProperties = field.additionalProperties.toMutableMap()
                            }

                            /** The field ID to submit as field_id in a fields entry. */
                            fun id(id: String) = id(JsonField.of(id))

                            /**
                             * Sets [Builder.id] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.id] with a well-typed [String] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun id(id: JsonField<String>) = apply { this.id = id }

                            /** The label to display beside the control. */
                            fun label(label: String) = label(JsonField.of(label))

                            /**
                             * Sets [Builder.label] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.label] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun label(label: JsonField<String>) = apply { this.label = label }

                            /** Whether this control requires a nonempty value. */
                            fun required(required: Boolean) = required(JsonField.of(required))

                            /**
                             * Sets [Builder.required] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.required] with a well-typed
                             * [Boolean] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun required(required: JsonField<Boolean>) = apply {
                                this.required = required
                            }

                            /** The rendering type, such as email, password, or text. */
                            fun type(type: String) = type(JsonField.of(type))

                            /**
                             * Sets [Builder.type] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.type] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun type(type: JsonField<String>) = apply { this.type = type }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Field].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .label()
                             * .required()
                             * .type()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Field =
                                Field(
                                    checkRequired("id", id),
                                    checkRequired("label", label),
                                    checkRequired("required", required),
                                    checkRequired("type", type),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws OpenAIInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Field = apply {
                            if (validated) {
                                return@apply
                            }

                            idOrThrow()
                            labelOrThrow()
                            requiredOrThrow()
                            typeOrThrow()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (id.asKnown().isPresent) 1 else 0) +
                                (if (label.asKnown().isPresent) 1 else 0) +
                                (if (required.asKnown().isPresent) 1 else 0) +
                                (if (type.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Field &&
                                id == other.id &&
                                label == other.label &&
                                required == other.required &&
                                type == other.type &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(id, label, required, type, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Field{id=$id, label=$label, required=$required, type=$type, additionalProperties=$additionalProperties}"
                    }

                    /** A sign-in method and the fields that belong to it. */
                    class Option
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val id: JsonField<String>,
                        private val fieldIds: JsonField<List<String>>,
                        private val label: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("id")
                            @ExcludeMissing
                            id: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("field_ids")
                            @ExcludeMissing
                            fieldIds: JsonField<List<String>> = JsonMissing.of(),
                            @JsonProperty("label")
                            @ExcludeMissing
                            label: JsonField<String> = JsonMissing.of(),
                        ) : this(id, fieldIds.map { it.toImmutable() }, label, mutableMapOf())

                        /**
                         * The option ID to submit as selected_option. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun id(): java.util.Optional<String> = id.getOptional("id")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun idOrThrow(): String = id.getRequired("id")

                        /**
                         * IDs from the registered fields that this method accepts. The schema
                         * requires this property. Returns empty if the JSON property is missing or
                         * null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun fieldIds(): java.util.Optional<List<String>> =
                            fieldIds.getOptional("field_ids")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun fieldIdsOrThrow(): List<String> = fieldIds.getRequired("field_ids")

                        /**
                         * The method label to display. The schema requires this property. Returns
                         * empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun label(): java.util.Optional<String> = label.getOptional("label")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun labelOrThrow(): String = label.getRequired("label")

                        /**
                         * Returns the raw JSON value of [id].
                         *
                         * Unlike [id], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                        /**
                         * Returns the raw JSON value of [fieldIds].
                         *
                         * Unlike [fieldIds], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("field_ids")
                        @ExcludeMissing
                        fun _fieldIds(): JsonField<List<String>> = fieldIds

                        /**
                         * Returns the raw JSON value of [label].
                         *
                         * Unlike [label], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("label")
                        @ExcludeMissing
                        fun _label(): JsonField<String> = label

                        @JsonAnySetter
                        private fun putAdditionalProperty(key: String, value: JsonValue) {
                            additionalProperties.put(key, value)
                        }

                        /**
                         * Returns an immutable snapshot of all present JSON properties, including
                         * declared and additional properties.
                         *
                         * Keys use their JSON names. Declared properties take precedence over
                         * additional properties with the same name. Missing properties are omitted,
                         * while explicit nulls and unrecognized values are preserved.
                         */
                        fun _allProperties(): Map<String, JsonValue> =
                            collectAllProperties(
                                additionalProperties,
                                "id" to this.id,
                                "field_ids" to this.fieldIds,
                                "label" to this.label,
                            )

                        @JvmSynthetic
                        internal fun _additionalProperties(): Map<String, JsonValue> =
                            Collections.unmodifiableMap(additionalProperties)

                        @JsonAnyGetter
                        @ExcludeMissing
                        private fun additionalProperties(): Map<String, JsonValue> =
                            additionalProperties

                        fun toBuilder() = Builder().from(this)

                        companion object {

                            /**
                             * Returns a mutable builder for constructing an instance of [Option].
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .fieldIds()
                             * .label()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Option]. */
                        class Builder internal constructor() {

                            private var id: JsonField<String>? = null
                            private var fieldIds: JsonField<MutableList<String>>? = null
                            private var label: JsonField<String>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(option: Option) = apply {
                                id = option.id
                                fieldIds = option.fieldIds.map { it.toMutableList() }
                                label = option.label
                                additionalProperties = option.additionalProperties.toMutableMap()
                            }

                            /** The option ID to submit as selected_option. */
                            fun id(id: String) = id(JsonField.of(id))

                            /**
                             * Sets [Builder.id] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.id] with a well-typed [String] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun id(id: JsonField<String>) = apply { this.id = id }

                            /** IDs from the registered fields that this method accepts. */
                            fun fieldIds(fieldIds: List<String>) = fieldIds(JsonField.of(fieldIds))

                            /**
                             * Sets [Builder.fieldIds] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.fieldIds] with a well-typed
                             * `List<String>` value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            fun fieldIds(fieldIds: JsonField<List<String>>) = apply {
                                this.fieldIds = fieldIds.map { it.toMutableList() }
                            }

                            /**
                             * Adds a single [String] to [fieldIds].
                             *
                             * @throws IllegalStateException if the field was previously set to a
                             *   non-list.
                             */
                            fun addFieldId(fieldId: String) = apply {
                                fieldIds =
                                    (fieldIds ?: JsonField.of(mutableListOf())).also {
                                        checkKnown("fieldIds", it).add(fieldId)
                                    }
                            }

                            /** The method label to display. */
                            fun label(label: String) = label(JsonField.of(label))

                            /**
                             * Sets [Builder.label] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.label] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun label(label: JsonField<String>) = apply { this.label = label }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Option].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .fieldIds()
                             * .label()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Option =
                                Option(
                                    checkRequired("id", id),
                                    checkRequired("fieldIds", fieldIds).map { it.toImmutable() },
                                    checkRequired("label", label),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws OpenAIInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Option = apply {
                            if (validated) {
                                return@apply
                            }

                            idOrThrow()
                            fieldIdsOrThrow()
                            labelOrThrow()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (id.asKnown().isPresent) 1 else 0) +
                                (fieldIds.asKnown().getOrNull()?.size ?: 0) +
                                (if (label.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Option &&
                                id == other.id &&
                                fieldIds == other.fieldIds &&
                                label == other.label &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(id, fieldIds, label, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Option{id=$id, fieldIds=$fieldIds, label=$label, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is BrowserAuthentication &&
                            credentialOrigin == other.credentialOrigin &&
                            fields == other.fields &&
                            options == other.options &&
                            reason == other.reason &&
                            type == other.type &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            credentialOrigin,
                            fields,
                            options,
                            reason,
                            type,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "BrowserAuthentication{credentialOrigin=$credentialOrigin, fields=$fields, options=$options, reason=$reason, type=$type, additionalProperties=$additionalProperties}"
                }

                /** A browser origin awaiting the application's approval decision. */
                class BrowserOriginAccess
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val origin: JsonField<String>,
                    private val reason: JsonField<String>,
                    private val type: JsonValue,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("origin")
                        @ExcludeMissing
                        origin: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("reason")
                        @ExcludeMissing
                        reason: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                    ) : this(origin, reason, type, mutableMapOf())

                    /**
                     * The origin the browser needs permission to access. The schema requires this
                     * property. Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun origin(): java.util.Optional<String> = origin.getOptional("origin")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun originOrThrow(): String = origin.getRequired("origin")

                    /**
                     * The browser's explanation for this request, or null when unavailable. The
                     * schema requires this property. Returns empty if the JSON property is missing
                     * or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun reason(): java.util.Optional<String> = reason.getOptional("reason")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun reasonOrThrow(): String = reason.getRequired("reason")

                    /**
                     * The type of the object. Always `browser_origin_access`. The schema requires
                     * this property. Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun type(): java.util.Optional<JsonValue> {
                        val raw = type
                        return when {
                            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                            !(raw == JsonValue.from("browser_origin_access")) ->
                                throw OpenAIInvalidDataException("`type` is invalid")
                            else -> java.util.Optional.of(raw)
                        }
                    }

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                    /**
                     * Returns the raw JSON value of [origin].
                     *
                     * Unlike [origin], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("origin")
                    @ExcludeMissing
                    fun _origin(): JsonField<String> = origin

                    /**
                     * Returns the raw JSON value of [reason].
                     *
                     * Unlike [reason], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("reason")
                    @ExcludeMissing
                    fun _reason(): JsonField<String> = reason

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(
                            additionalProperties,
                            "origin" to this.origin,
                            "reason" to this.reason,
                            "type" to this.type,
                        )

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [BrowserOriginAccess].
                         *
                         * The following fields are required:
                         * ```java
                         * .origin()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [BrowserOriginAccess]. */
                    class Builder internal constructor() {

                        private var origin: JsonField<String>? = null
                        private var reason: JsonField<String>? = JsonNull.of()
                        private var type: JsonValue = JsonValue.from("browser_origin_access")
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(browserOriginAccess: BrowserOriginAccess) = apply {
                            origin = browserOriginAccess.origin
                            reason = browserOriginAccess.reason
                            type = browserOriginAccess.type
                            additionalProperties =
                                browserOriginAccess.additionalProperties.toMutableMap()
                        }

                        /** The origin the browser needs permission to access. */
                        fun origin(origin: String) = origin(JsonField.of(origin))

                        /**
                         * Sets [Builder.origin] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.origin] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun origin(origin: JsonField<String>) = apply { this.origin = origin }

                        /** The browser's explanation for this request, or null when unavailable. */
                        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

                        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
                        fun reason(reason: Optional<String>) = reason(reason.getOrNull())

                        /**
                         * Sets [Builder.reason] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.reason] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                        /**
                         * Sets the field to an arbitrary JSON value.
                         *
                         * It is usually unnecessary to call this method because the field defaults
                         * to the following:
                         * ```java
                         * JsonValue.from("browser_origin_access")
                         * ```
                         *
                         * This method is primarily for setting the field to an undocumented or not
                         * yet supported value.
                         */
                        fun type(type: JsonValue) = apply { this.type = type }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [BrowserOriginAccess].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .origin()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): BrowserOriginAccess =
                            BrowserOriginAccess(
                                checkRequired("origin", origin),
                                checkRequired("reason", reason),
                                type,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): BrowserOriginAccess = apply {
                        if (validated) {
                            return@apply
                        }

                        originOrThrow()
                        reason()
                        typeOrThrow()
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
                        (if (origin.asKnown().isPresent) 1 else 0) +
                            (if (reason.asKnown().isPresent) 1 else 0) +
                            type.let { if (it == JsonValue.from("browser_origin_access")) 1 else 0 }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is BrowserOriginAccess &&
                            origin == other.origin &&
                            reason == other.reason &&
                            type == other.type &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(origin, reason, type, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "BrowserOriginAccess{origin=$origin, reason=$reason, type=$type, additionalProperties=$additionalProperties}"
                }
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ComputerUseApprovalRequest &&
                    request == other.request &&
                    requestId == other.requestId &&
                    turnId == other.turnId &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(request, requestId, turnId, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ComputerUseApprovalRequest{request=$request, requestId=$requestId, turnId=$turnId, type=$type, additionalProperties=$additionalProperties}"
        }

        /** Run a function tool and submit its result. */
        class FunctionCall
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val arguments: JsonValue,
            private val callId: JsonField<String>,
            private val name: JsonField<String>,
            private val turnId: JsonField<String>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("arguments") @ExcludeMissing arguments: JsonValue = JsonMissing.of(),
                @JsonProperty("call_id")
                @ExcludeMissing
                callId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("turn_id")
                @ExcludeMissing
                turnId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(arguments, callId, name, turnId, type, mutableMapOf())

            /**
             * The arguments supplied by the model. The schema requires this property. Returns empty
             * if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun arguments(): java.util.Optional<JsonValue> {
                val raw = arguments
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun argumentsOrThrow(): JsonValue =
                arguments().orElseGet { arguments.getRequired("arguments") }

            @JsonProperty("arguments")
            @ExcludeMissing
            fun _arguments(): JsonField<JsonValue> = arguments

            /**
             * The ID to include when submitting the function result. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun callId(): java.util.Optional<String> = callId.getOptional("call_id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun callIdOrThrow(): String = callId.getRequired("call_id")

            /**
             * The function name. The schema requires this property. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun name(): java.util.Optional<String> = name.getOptional("name")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun nameOrThrow(): String = name.getRequired("name")

            /**
             * The ID of the turn that requested the function call. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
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
             * The type of the object. Always `function_call`. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("function_call")) ->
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
             * Returns the raw JSON value of [callId].
             *
             * Unlike [callId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("call_id") @ExcludeMissing fun _callId(): JsonField<String> = callId

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [turnId].
             *
             * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "arguments" to this.arguments,
                    "call_id" to this.callId,
                    "name" to this.name,
                    "turn_id" to this.turnId,
                    "type" to this.type,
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
                 * Returns a mutable builder for constructing an instance of [FunctionCall].
                 *
                 * The following fields are required:
                 * ```java
                 * .arguments()
                 * .callId()
                 * .name()
                 * .turnId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [FunctionCall]. */
            class Builder internal constructor() {

                private var arguments: JsonValue? = null
                private var callId: JsonField<String>? = null
                private var name: JsonField<String>? = null
                private var turnId: JsonField<String>? = null
                private var type: JsonValue = JsonValue.from("function_call")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(functionCall: FunctionCall) = apply {
                    arguments = functionCall.arguments
                    callId = functionCall.callId
                    name = functionCall.name
                    turnId = functionCall.turnId
                    type = functionCall.type
                    additionalProperties = functionCall.additionalProperties.toMutableMap()
                }

                /** The arguments supplied by the model. */
                fun arguments(arguments: JsonValue) = apply { this.arguments = arguments }

                /** The ID to include when submitting the function result. */
                fun callId(callId: String) = callId(JsonField.of(callId))

                /**
                 * Sets [Builder.callId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.callId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun callId(callId: JsonField<String>) = apply { this.callId = callId }

                /** The function name. */
                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /** The ID of the turn that requested the function call. */
                fun turnId(turnId: String) = turnId(JsonField.of(turnId))

                /**
                 * Sets [Builder.turnId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.turnId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("function_call")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [FunctionCall].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .arguments()
                 * .callId()
                 * .name()
                 * .turnId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): FunctionCall =
                    FunctionCall(
                        checkRequired("arguments", arguments),
                        checkRequired("callId", callId),
                        checkRequired("name", name),
                        checkRequired("turnId", turnId),
                        type,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): FunctionCall = apply {
                if (validated) {
                    return@apply
                }

                callIdOrThrow()
                nameOrThrow()
                turnIdOrThrow()
                typeOrThrow()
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
                (if (callId.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (turnId.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("function_call")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is FunctionCall &&
                    arguments == other.arguments &&
                    callId == other.callId &&
                    name == other.name &&
                    turnId == other.turnId &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(arguments, callId, name, turnId, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "FunctionCall{arguments=$arguments, callId=$callId, name=$name, turnId=$turnId, type=$type, additionalProperties=$additionalProperties}"
        }

        /** Reconnect a session environment. */
        class EnvironmentConnection
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val environmentId: JsonField<String>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("environment_id")
                @ExcludeMissing
                environmentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(environmentId, type, mutableMapOf())

            /**
             * The ID of the environment to reconnect. The schema requires this property. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun environmentId(): java.util.Optional<String> =
                environmentId.getOptional("environment_id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun environmentIdOrThrow(): String = environmentId.getRequired("environment_id")

            /**
             * The type of the object. Always `environment_connection`. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("environment_connection")) ->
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
             * Returns the raw JSON value of [environmentId].
             *
             * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("environment_id")
            @ExcludeMissing
            fun _environmentId(): JsonField<String> = environmentId

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "environment_id" to this.environmentId,
                    "type" to this.type,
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
                 * [EnvironmentConnection].
                 *
                 * The following fields are required:
                 * ```java
                 * .environmentId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [EnvironmentConnection]. */
            class Builder internal constructor() {

                private var environmentId: JsonField<String>? = null
                private var type: JsonValue = JsonValue.from("environment_connection")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(environmentConnection: EnvironmentConnection) = apply {
                    environmentId = environmentConnection.environmentId
                    type = environmentConnection.type
                    additionalProperties = environmentConnection.additionalProperties.toMutableMap()
                }

                /** The ID of the environment to reconnect. */
                fun environmentId(environmentId: String) =
                    environmentId(JsonField.of(environmentId))

                /**
                 * Sets [Builder.environmentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.environmentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun environmentId(environmentId: JsonField<String>) = apply {
                    this.environmentId = environmentId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("environment_connection")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [EnvironmentConnection].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .environmentId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): EnvironmentConnection =
                    EnvironmentConnection(
                        checkRequired("environmentId", environmentId),
                        type,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): EnvironmentConnection = apply {
                if (validated) {
                    return@apply
                }

                environmentIdOrThrow()
                typeOrThrow()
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
                (if (environmentId.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("environment_connection")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EnvironmentConnection &&
                    environmentId == other.environmentId &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(environmentId, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "EnvironmentConnection{environmentId=$environmentId, type=$type, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Spending limit and best-effort consumption, in USD cents. The limit is null for an unlimited
     * session. Consumption is null when unavailable.
     */
    class SpendControl
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val consumed: JsonField<Long>,
        private val limit: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("consumed") @ExcludeMissing consumed: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of(),
        ) : this(consumed, limit, mutableMapOf())

        /**
         * Best-effort recorded spend for the session, including its subagents, floored to whole USD
         * cents. Null when unavailable. The schema requires this property. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun consumed(): java.util.Optional<Long> = consumed.getOptional("consumed")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun consumedOrThrow(): Long = consumed.getRequired("consumed")

        /**
         * The configured positive limit in USD cents, or null when unlimited. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun limit(): java.util.Optional<Long> = limit.getOptional("limit")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun limitOrThrow(): Long = limit.getRequired("limit")

        /**
         * Returns the raw JSON value of [consumed].
         *
         * Unlike [consumed], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("consumed") @ExcludeMissing fun _consumed(): JsonField<Long> = consumed

        /**
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<Long> = limit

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
                "consumed" to this.consumed,
                "limit" to this.limit,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [SpendControl]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SpendControl]. */
        class Builder internal constructor() {

            private var consumed: JsonField<Long>? = JsonNull.of()
            private var limit: JsonField<Long>? = JsonNull.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(spendControl: SpendControl) = apply {
                consumed = spendControl.consumed
                limit = spendControl.limit
                additionalProperties = spendControl.additionalProperties.toMutableMap()
            }

            /**
             * Best-effort recorded spend for the session, including its subagents, floored to whole
             * USD cents. Null when unavailable.
             */
            fun consumed(consumed: Long?) = consumed(JsonField.ofNullable(consumed))

            /**
             * Alias for [Builder.consumed].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun consumed(consumed: Long) = consumed(consumed as Long?)

            /** Alias for calling [Builder.consumed] with `consumed.orElse(null)`. */
            fun consumed(consumed: Optional<Long>) = consumed(consumed.getOrNull())

            /**
             * Sets [Builder.consumed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.consumed] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun consumed(consumed: JsonField<Long>) = apply { this.consumed = consumed }

            /** The configured positive limit in USD cents, or null when unlimited. */
            fun limit(limit: Long?) = limit(JsonField.ofNullable(limit))

            /**
             * Alias for [Builder.limit].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun limit(limit: Long) = limit(limit as Long?)

            /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
            fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

            /**
             * Sets [Builder.limit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limit] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun limit(limit: JsonField<Long>) = apply { this.limit = limit }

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
             * Returns an immutable instance of [SpendControl].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): SpendControl =
                SpendControl(
                    checkRequired("consumed", consumed),
                    checkRequired("limit", limit),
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
        fun validate(): SpendControl = apply {
            if (validated) {
                return@apply
            }

            if (consumed.isMissing()) {
                throw OpenAIInvalidDataException("`consumed` is not set")
            }
            consumed()
            if (limit.isMissing()) {
                throw OpenAIInvalidDataException("`limit` is not set")
            }
            limit()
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
            (if (consumed.asKnown().isPresent) 1 else 0) + (if (limit.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SpendControl &&
                consumed == other.consumed &&
                limit == other.limit &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(consumed, limit, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SpendControl{consumed=$consumed, limit=$limit, additionalProperties=$additionalProperties}"
    }

    /** The current status of the session. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /**
             * The session has no turn in progress and is ready for input. A hosted environment may
             * still be provisioning.
             */
            @JvmField val IDLE = of("idle")

            /** The session is processing a turn. */
            @JvmField val IN_PROGRESS = of("in_progress")

            /** The session is waiting for one or more required actions. */
            @JvmField val REQUIRES_ACTION = of("requires_action")

            /** The session failed. */
            @JvmField val FAILED = of("failed")

            /** The session is paused because its spending limit was reached. */
            @JvmField val BUDGET_REACHED = of("budget_reached")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            /**
             * The session has no turn in progress and is ready for input. A hosted environment may
             * still be provisioning.
             */
            IDLE,
            /** The session is processing a turn. */
            IN_PROGRESS,
            /** The session is waiting for one or more required actions. */
            REQUIRES_ACTION,
            /** The session failed. */
            FAILED,
            /** The session is paused because its spending limit was reached. */
            BUDGET_REACHED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /**
             * The session has no turn in progress and is ready for input. A hosted environment may
             * still be provisioning.
             */
            IDLE,
            /** The session is processing a turn. */
            IN_PROGRESS,
            /** The session is waiting for one or more required actions. */
            REQUIRES_ACTION,
            /** The session failed. */
            FAILED,
            /** The session is paused because its spending limit was reached. */
            BUDGET_REACHED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                IDLE -> Value.IDLE
                IN_PROGRESS -> Value.IN_PROGRESS
                REQUIRES_ACTION -> Value.REQUIRES_ACTION
                FAILED -> Value.FAILED
                BUDGET_REACHED -> Value.BUDGET_REACHED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                IDLE -> Known.IDLE
                IN_PROGRESS -> Known.IN_PROGRESS
                REQUIRES_ACTION -> Known.REQUIRES_ACTION
                FAILED -> Known.FAILED
                BUDGET_REACHED -> Known.BUDGET_REACHED
                else -> throw OpenAIInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Access programs explicitly selected for this session. Omitted when the session uses the model
     * default.
     */
    class AccessPrograms
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cyber: JsonField<Cyber>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cyber") @ExcludeMissing cyber: JsonField<Cyber> = JsonMissing.of()
        ) : this(cyber, mutableMapOf())

        /**
         * The cyber access program explicitly selected for this session. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun cyber(): java.util.Optional<Cyber> = cyber.getOptional("cyber")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun cyberOrThrow(): Cyber = cyber.getRequired("cyber")

        /**
         * Returns the raw JSON value of [cyber].
         *
         * Unlike [cyber], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cyber") @ExcludeMissing fun _cyber(): JsonField<Cyber> = cyber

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
            collectAllProperties(additionalProperties, "cyber" to this.cyber)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AccessPrograms].
             *
             * The following fields are required:
             * ```java
             * .cyber()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AccessPrograms]. */
        class Builder internal constructor() {

            private var cyber: JsonField<Cyber>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(accessPrograms: AccessPrograms) = apply {
                cyber = accessPrograms.cyber
                additionalProperties = accessPrograms.additionalProperties.toMutableMap()
            }

            /** The cyber access program explicitly selected for this session. */
            fun cyber(cyber: Cyber) = cyber(JsonField.of(cyber))

            /**
             * Sets [Builder.cyber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cyber] with a well-typed [Cyber] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun cyber(cyber: JsonField<Cyber>) = apply { this.cyber = cyber }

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
             * Returns an immutable instance of [AccessPrograms].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .cyber()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AccessPrograms =
                AccessPrograms(checkRequired("cyber", cyber), additionalProperties.toMutableMap())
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
        fun validate(): AccessPrograms = apply {
            if (validated) {
                return@apply
            }

            cyberOrThrow().validate()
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
        @JvmSynthetic internal fun validity(): Int = (cyber.asKnown().getOrNull()?.validity() ?: 0)

        /** The cyber access program explicitly selected for this session. */
        class Cyber @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val STANDARD = of("standard")

                @JvmField val DAYBREAK_BLUE = of("daybreak_blue")

                @JvmField val DAYBREAK_RED = of("daybreak_red")

                @JvmStatic fun of(value: String) = Cyber(JsonField.of(value))
            }

            /** An enum containing [Cyber]'s known values. */
            enum class Known {
                STANDARD,
                DAYBREAK_BLUE,
                DAYBREAK_RED,
            }

            /**
             * An enum containing [Cyber]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Cyber] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                STANDARD,
                DAYBREAK_BLUE,
                DAYBREAK_RED,
                /**
                 * An enum member indicating that [Cyber] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    STANDARD -> Value.STANDARD
                    DAYBREAK_BLUE -> Value.DAYBREAK_BLUE
                    DAYBREAK_RED -> Value.DAYBREAK_RED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    STANDARD -> Known.STANDARD
                    DAYBREAK_BLUE -> Known.DAYBREAK_BLUE
                    DAYBREAK_RED -> Known.DAYBREAK_RED
                    else -> throw OpenAIInvalidDataException("Unknown Cyber: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    OpenAIInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Cyber = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Cyber && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AccessPrograms &&
                cyber == other.cyber &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(cyber, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AccessPrograms{cyber=$cyber, additionalProperties=$additionalProperties}"
    }

    /** The outcome configured by input events, if any. */
    class Outcome
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val input: JsonField<Input>,
        private val maxIterations: JsonField<Long>,
        private val model: JsonField<String>,
        private val remainingIterations: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
            @JsonProperty("max_iterations")
            @ExcludeMissing
            maxIterations: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("remaining_iterations")
            @ExcludeMissing
            remainingIterations: JsonField<Long> = JsonMissing.of(),
        ) : this(id, input, maxIterations, model, remainingIterations, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun id(): java.util.Optional<String> = id.getOptional("id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun idOrThrow(): String = id.getRequired("id")

        /**
         * The evaluation criteria, optionally accompanied by reference images. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun input(): java.util.Optional<Input> = input.getOptional("input")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun inputOrThrow(): Input = input.getRequired("input")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun maxIterations(): java.util.Optional<Long> = maxIterations.getOptional("max_iterations")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun maxIterationsOrThrow(): Long = maxIterations.getRequired("max_iterations")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun model(): java.util.Optional<String> = model.getOptional("model")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelOrThrow(): String = model.getRequired("model")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun remainingIterations(): java.util.Optional<Long> =
            remainingIterations.getOptional("remaining_iterations")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun remainingIterationsOrThrow(): Long =
            remainingIterations.getRequired("remaining_iterations")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [input].
         *
         * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

        /**
         * Returns the raw JSON value of [maxIterations].
         *
         * Unlike [maxIterations], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("max_iterations")
        @ExcludeMissing
        fun _maxIterations(): JsonField<Long> = maxIterations

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [remainingIterations].
         *
         * Unlike [remainingIterations], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("remaining_iterations")
        @ExcludeMissing
        fun _remainingIterations(): JsonField<Long> = remainingIterations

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
                "id" to this.id,
                "input" to this.input,
                "max_iterations" to this.maxIterations,
                "model" to this.model,
                "remaining_iterations" to this.remainingIterations,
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
             * Returns a mutable builder for constructing an instance of [Outcome].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .input()
             * .maxIterations()
             * .model()
             * .remainingIterations()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Outcome]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var input: JsonField<Input>? = null
            private var maxIterations: JsonField<Long>? = null
            private var model: JsonField<String>? = null
            private var remainingIterations: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(outcome: Outcome) = apply {
                id = outcome.id
                input = outcome.input
                maxIterations = outcome.maxIterations
                model = outcome.model
                remainingIterations = outcome.remainingIterations
                additionalProperties = outcome.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** The evaluation criteria, optionally accompanied by reference images. */
            fun input(input: Input) = input(JsonField.of(input))

            /**
             * Sets [Builder.input] to an arbitrary JSON value.
             *
             * You should usually call [Builder.input] with a well-typed [Input] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun input(input: JsonField<Input>) = apply { this.input = input }

            /** Alias for calling [input] with `Input.ofString(string)`. */
            fun input(string: String) = input(Input.ofString(string))

            /** Alias for calling [input] with `Input.ofContents(contents)`. */
            fun inputOfContents(contents: List<InputContent>) = input(Input.ofContents(contents))

            fun maxIterations(maxIterations: Long) = maxIterations(JsonField.of(maxIterations))

            /**
             * Sets [Builder.maxIterations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxIterations] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxIterations(maxIterations: JsonField<Long>) = apply {
                this.maxIterations = maxIterations
            }

            fun model(model: String) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            fun remainingIterations(remainingIterations: Long) =
                remainingIterations(JsonField.of(remainingIterations))

            /**
             * Sets [Builder.remainingIterations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.remainingIterations] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun remainingIterations(remainingIterations: JsonField<Long>) = apply {
                this.remainingIterations = remainingIterations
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
             * Returns an immutable instance of [Outcome].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .input()
             * .maxIterations()
             * .model()
             * .remainingIterations()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Outcome =
                Outcome(
                    checkRequired("id", id),
                    checkRequired("input", input),
                    checkRequired("maxIterations", maxIterations),
                    checkRequired("model", model),
                    checkRequired("remainingIterations", remainingIterations),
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
        fun validate(): Outcome = apply {
            if (validated) {
                return@apply
            }

            idOrThrow()
            inputOrThrow().validate()
            maxIterationsOrThrow()
            modelOrThrow()
            remainingIterationsOrThrow()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                (if (maxIterations.asKnown().isPresent) 1 else 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (if (remainingIterations.asKnown().isPresent) 1 else 0)

        /** The evaluation criteria, optionally accompanied by reference images. */
        @JsonDeserialize(using = Input.Deserializer::class)
        @JsonSerialize(using = Input.Serializer::class)
        class Input
        private constructor(
            private val string: String? = null,
            private val contents: List<InputContent>? = null,
            private val _json: JsonValue? = null,
        ) {

            fun string(): Optional<String> = Optional.ofNullable(string)

            fun contents(): Optional<List<InputContent>> = Optional.ofNullable(contents)

            fun isString(): Boolean = string != null

            fun isContents(): Boolean = contents != null

            fun asString(): String = string.getOrThrow("string")

            fun asContents(): List<InputContent> = contents.getOrThrow("contents")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.openai.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = input.accept(new Input.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitString(String string) {
             *         return Optional.of(string.toString());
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
             * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    string != null -> visitor.visitString(string)
                    contents != null -> visitor.visitContents(contents)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Input = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitString(string: String) {}

                        override fun visitContents(contents: List<InputContent>) {
                            contents.forEach { it.validate() }
                        }
                    }
                )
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
                accept(
                    object : Visitor<Int> {
                        override fun visitString(string: String) = 1

                        override fun visitContents(contents: List<InputContent>) =
                            contents.sumOf { it.validity().toInt() }

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Input &&
                    string == other.string &&
                    contents == other.contents &&
                    (string != null || contents != null || _json == other._json)
            }

            override fun hashCode(): Int =
                if (string == null && contents == null) Objects.hash(_json)
                else Objects.hash(string, contents)

            override fun toString(): String =
                when {
                    string != null -> "Input{string=$string}"
                    contents != null -> "Input{contents=$contents}"
                    _json != null -> "Input{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Input")
                }

            companion object {

                @JvmStatic fun ofString(string: String) = Input(string = string)

                @JvmStatic
                fun ofContents(contents: List<InputContent>) =
                    Input(contents = contents.toImmutable())
            }

            /**
             * An interface that defines how to map each variant of [Input] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitString(string: String): T = unknown(JsonValue.from(string))

                fun visitContents(contents: List<InputContent>): T =
                    unknown(JsonValue.from(contents))

                /**
                 * Maps an unknown variant of [Input] to a value of type [T].
                 *
                 * An instance of [Input] can contain an unknown variant if it was deserialized from
                 * data that doesn't match any known variant. For example, if the SDK is on an older
                 * version than the API, then the API may respond with new variants that the SDK is
                 * unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown Input")
                }
            }

            internal class Deserializer : BaseDeserializer<Input>(Input::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Input {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, String::class.javaObjectType)?.let {
                                    Input(string = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<List<InputContent>>())?.let {
                                    Input(contents = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Input(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Input>(Input::class) {

                override fun serialize(
                    value: Input,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.string != null -> generator.writeObject(value.string)
                        value.contents != null -> generator.writeObject(value.contents)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Input")
                    }
                }
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Outcome &&
                id == other.id &&
                input == other.input &&
                maxIterations == other.maxIterations &&
                model == other.model &&
                remainingIterations == other.remainingIterations &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(id, input, maxIterations, model, remainingIterations, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Outcome{id=$id, input=$input, maxIterations=$maxIterations, model=$model, remainingIterations=$remainingIterations, additionalProperties=$additionalProperties}"
    }

    /** Default prompt cache lifetime for turns in this session, when configured. */
    class PromptCacheOptions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val ttl: JsonField<Ttl>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("ttl") @ExcludeMissing ttl: JsonField<Ttl> = JsonMissing.of()
        ) : this(ttl, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun ttl(): java.util.Optional<Ttl> = ttl.getOptional("ttl")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun ttlOrThrow(): Ttl = ttl.getRequired("ttl")

        /**
         * Returns the raw JSON value of [ttl].
         *
         * Unlike [ttl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ttl") @ExcludeMissing fun _ttl(): JsonField<Ttl> = ttl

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
            collectAllProperties(additionalProperties, "ttl" to this.ttl)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [PromptCacheOptions].
             *
             * The following fields are required:
             * ```java
             * .ttl()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PromptCacheOptions]. */
        class Builder internal constructor() {

            private var ttl: JsonField<Ttl>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheOptions: PromptCacheOptions) = apply {
                ttl = promptCacheOptions.ttl
                additionalProperties = promptCacheOptions.additionalProperties.toMutableMap()
            }

            fun ttl(ttl: Ttl) = ttl(JsonField.of(ttl))

            /**
             * Sets [Builder.ttl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ttl] with a well-typed [Ttl] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun ttl(ttl: JsonField<Ttl>) = apply { this.ttl = ttl }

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
             * Returns an immutable instance of [PromptCacheOptions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .ttl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): PromptCacheOptions =
                PromptCacheOptions(checkRequired("ttl", ttl), additionalProperties.toMutableMap())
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
        fun validate(): PromptCacheOptions = apply {
            if (validated) {
                return@apply
            }

            ttlOrThrow().validate()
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
        @JvmSynthetic internal fun validity(): Int = (ttl.asKnown().getOrNull()?.validity() ?: 0)

        class Ttl @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val _30M = of("30m")

                @JvmField val _12H = of("12h")

                @JvmStatic fun of(value: String) = Ttl(JsonField.of(value))
            }

            /** An enum containing [Ttl]'s known values. */
            enum class Known {
                _30M,
                _12H,
            }

            /**
             * An enum containing [Ttl]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Ttl] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                _30M,
                _12H,
                /** An enum member indicating that [Ttl] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    _30M -> Value._30M
                    _12H -> Value._12H
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    _30M -> Known._30M
                    _12H -> Known._12H
                    else -> throw OpenAIInvalidDataException("Unknown Ttl: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    OpenAIInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Ttl = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Ttl && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PromptCacheOptions &&
                ttl == other.ttl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(ttl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PromptCacheOptions{ttl=$ttl, additionalProperties=$additionalProperties}"
    }

    /** Review applied to eligible actions in this session. Omission means none. */
    class Review @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val NONE = of("none")

            @JvmField val AUTO_REVIEW = of("auto_review")

            @JvmStatic fun of(value: String) = Review(JsonField.of(value))
        }

        /** An enum containing [Review]'s known values. */
        enum class Known {
            NONE,
            AUTO_REVIEW,
        }

        /**
         * An enum containing [Review]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Review] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            NONE,
            AUTO_REVIEW,
            /** An enum member indicating that [Review] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                NONE -> Value.NONE
                AUTO_REVIEW -> Value.AUTO_REVIEW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                NONE -> Known.NONE
                AUTO_REVIEW -> Known.AUTO_REVIEW
                else -> throw OpenAIInvalidDataException("Unknown Review: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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
        fun validate(): Review = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Review && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentSession &&
            id == other.id &&
            agent == other.agent &&
            createdAt == other.createdAt &&
            environment == other.environment &&
            error == other.error &&
            lastActiveAt == other.lastActiveAt &&
            metadata == other.metadata &&
            object_ == other.object_ &&
            requiredActions == other.requiredActions &&
            spendControl == other.spendControl &&
            status == other.status &&
            usage == other.usage &&
            vaultIds == other.vaultIds &&
            accessPrograms == other.accessPrograms &&
            expiresAfter == other.expiresAfter &&
            outcome == other.outcome &&
            promptCacheOptions == other.promptCacheOptions &&
            review == other.review &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            agent,
            createdAt,
            environment,
            error,
            lastActiveAt,
            metadata,
            object_,
            requiredActions,
            spendControl,
            status,
            usage,
            vaultIds,
            accessPrograms,
            expiresAfter,
            outcome,
            promptCacheOptions,
            review,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AgentSession{id=$id, agent=$agent, createdAt=$createdAt, environment=$environment, error=$error, lastActiveAt=$lastActiveAt, metadata=$metadata, object_=$object_, requiredActions=$requiredActions, spendControl=$spendControl, status=$status, usage=$usage, vaultIds=$vaultIds, accessPrograms=$accessPrograms, expiresAfter=$expiresAfter, outcome=$outcome, promptCacheOptions=$promptCacheOptions, review=$review, additionalProperties=$additionalProperties}"
}
