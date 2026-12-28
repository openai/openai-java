// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentToolParam
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates session tools, vaults, metadata, model, reasoning effort, service tier, or the default
 * prompt cache lifetime. Model settings apply to subsequent turns. Omitted fields are unchanged.
 * See
 * [managing sessions](https://developers.openai.com/api/docs/guides/agents-api/sessions/manage).
 */
class SessionUpdateParams
private constructor(
    private val sessionId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sessionId(): Optional<String> = Optional.ofNullable(sessionId)

    /** @see Body.accessPrograms */
    fun accessPrograms(): java.util.Optional<AccessPrograms> = body.accessPrograms()

    /** @see Body.accessProgramsOrThrow */
    fun accessProgramsOrThrow(): AccessPrograms = body.accessProgramsOrThrow()

    /** @see Body.agent */
    fun agent(): java.util.Optional<Agent> = body.agent()

    /** @see Body.agentOrThrow */
    fun agentOrThrow(): Agent = body.agentOrThrow()

    /** @see Body.expiresAfter */
    fun expiresAfter(): java.util.Optional<AgentSessionExpirationParam> = body.expiresAfter()

    /** @see Body.expiresAfterOrThrow */
    fun expiresAfterOrThrow(): AgentSessionExpirationParam = body.expiresAfterOrThrow()

    /** @see Body.metadata */
    fun metadata(): java.util.Optional<Metadata> = body.metadata()

    /** @see Body.metadataOrThrow */
    fun metadataOrThrow(): Metadata = body.metadataOrThrow()

    /** @see Body.promptCacheOptions */
    fun promptCacheOptions(): java.util.Optional<PromptCacheOptions> = body.promptCacheOptions()

    /** @see Body.promptCacheOptionsOrThrow */
    fun promptCacheOptionsOrThrow(): PromptCacheOptions = body.promptCacheOptionsOrThrow()

    /** @see Body.review */
    fun review(): java.util.Optional<Review> = body.review()

    /** @see Body.reviewOrThrow */
    fun reviewOrThrow(): Review = body.reviewOrThrow()

    /** @see Body.spendControl */
    fun spendControl(): java.util.Optional<SpendControl> = body.spendControl()

    /** @see Body.spendControlOrThrow */
    fun spendControlOrThrow(): SpendControl = body.spendControlOrThrow()

    /** @see Body.vaultIds */
    fun vaultIds(): java.util.Optional<List<String>> = body.vaultIds()

    /** @see Body.vaultIdsOrThrow */
    fun vaultIdsOrThrow(): List<String> = body.vaultIdsOrThrow()

    /**
     * Returns the raw JSON value of [accessPrograms].
     *
     * Unlike [accessPrograms], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _accessPrograms(): JsonField<AccessPrograms> = body._accessPrograms()

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _agent(): JsonField<Agent> = body._agent()

    /**
     * Returns the raw JSON value of [expiresAfter].
     *
     * Unlike [expiresAfter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _expiresAfter(): JsonField<AgentSessionExpirationParam> = body._expiresAfter()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [promptCacheOptions].
     *
     * Unlike [promptCacheOptions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _promptCacheOptions(): JsonField<PromptCacheOptions> = body._promptCacheOptions()

    /**
     * Returns the raw JSON value of [review].
     *
     * Unlike [review], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _review(): JsonField<Review> = body._review()

    /**
     * Returns the raw JSON value of [spendControl].
     *
     * Unlike [spendControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _spendControl(): JsonField<SpendControl> = body._spendControl()

    /**
     * Returns the raw JSON value of [vaultIds].
     *
     * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _vaultIds(): JsonField<List<String>> = body._vaultIds()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SessionUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SessionUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionUpdateParams]. */
    class Builder internal constructor() {

        private var sessionId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sessionUpdateParams: SessionUpdateParams) = apply {
            sessionId = sessionUpdateParams.sessionId
            body = sessionUpdateParams.body.toBuilder()
            additionalHeaders = sessionUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sessionUpdateParams.additionalQueryParams.toBuilder()
        }

        fun sessionId(sessionId: String?) = apply { this.sessionId = sessionId }

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [accessPrograms]
         * - [agent]
         * - [expiresAfter]
         * - [metadata]
         * - [promptCacheOptions]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Cyber program for subsequent turns. Send null to restore the model default. */
        fun accessPrograms(accessPrograms: AccessPrograms?) = apply {
            body.accessPrograms(accessPrograms)
        }

        /** Alias for calling [Builder.accessPrograms] with `accessPrograms.orElse(null)`. */
        fun accessPrograms(accessPrograms: Optional<AccessPrograms>) =
            accessPrograms(accessPrograms.getOrNull())

        /**
         * Sets [Builder.accessPrograms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accessPrograms] with a well-typed [AccessPrograms] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun accessPrograms(accessPrograms: JsonField<AccessPrograms>) = apply {
            body.accessPrograms(accessPrograms)
        }

        /** Agent settings to update on this session. Omitted fields stay unchanged. */
        fun agent(agent: Agent) = apply { body.agent(agent) }

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { body.agent(agent) }

        /**
         * Inactivity timeout. Send null to disable expiration. If session expiration is
         * unavailable, omit this field. Even null is rejected.
         */
        fun expiresAfter(expiresAfter: AgentSessionExpirationParam?) = apply {
            body.expiresAfter(expiresAfter)
        }

        /** Alias for calling [Builder.expiresAfter] with `expiresAfter.orElse(null)`. */
        fun expiresAfter(expiresAfter: Optional<AgentSessionExpirationParam>) =
            expiresAfter(expiresAfter.getOrNull())

        /**
         * Sets [Builder.expiresAfter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAfter] with a well-typed
         * [AgentSessionExpirationParam] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun expiresAfter(expiresAfter: JsonField<AgentSessionExpirationParam>) = apply {
            body.expiresAfter(expiresAfter)
        }

        /**
         * Replaces all metadata. Omit to leave unchanged, or pass null or {} to clear it. Up to 16
         * string key-value pairs, with keys up to 64 and values up to 512 characters.
         */
        fun metadata(metadata: Metadata?) = apply { body.metadata(metadata) }

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /**
         * Default prompt cache lifetime for future turns. Send null to clear the session default.
         */
        fun promptCacheOptions(promptCacheOptions: PromptCacheOptions?) = apply {
            body.promptCacheOptions(promptCacheOptions)
        }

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
            body.promptCacheOptions(promptCacheOptions)
        }

        /**
         * Default action review for new root turns. Existing turns and their subagents keep their
         * review mode.
         */
        fun review(review: Review) = apply { body.review(review) }

        /**
         * Sets [Builder.review] to an arbitrary JSON value.
         *
         * You should usually call [Builder.review] with a well-typed [Review] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun review(review: JsonField<Review>) = apply { body.review(review) }

        /** Omit to retain the limit; null or a null limit removes it without resetting spend. */
        fun spendControl(spendControl: SpendControl?) = apply { body.spendControl(spendControl) }

        /** Alias for calling [Builder.spendControl] with `spendControl.orElse(null)`. */
        fun spendControl(spendControl: Optional<SpendControl>) =
            spendControl(spendControl.getOrNull())

        /**
         * Sets [Builder.spendControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendControl] with a well-typed [SpendControl] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spendControl(spendControl: JsonField<SpendControl>) = apply {
            body.spendControl(spendControl)
        }

        /**
         * Replaces the session's referenced vaults. Omit to retain them; null or [] clears them.
         */
        fun vaultIds(vaultIds: List<String>?) = apply { body.vaultIds(vaultIds) }

        /** Alias for calling [Builder.vaultIds] with `vaultIds.orElse(null)`. */
        fun vaultIds(vaultIds: Optional<List<String>>) = vaultIds(vaultIds.getOrNull())

        /**
         * Sets [Builder.vaultIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vaultIds(vaultIds: JsonField<List<String>>) = apply { body.vaultIds(vaultIds) }

        /**
         * Adds a single [String] to [vaultIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVaultId(vaultId: String) = apply { body.addVaultId(vaultId) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SessionUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SessionUpdateParams =
            SessionUpdateParams(
                sessionId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sessionId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Fields to update on an existing session. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val accessPrograms: JsonField<AccessPrograms>,
        private val agent: JsonField<Agent>,
        private val expiresAfter: JsonField<AgentSessionExpirationParam>,
        private val metadata: JsonField<Metadata>,
        private val promptCacheOptions: JsonField<PromptCacheOptions>,
        private val review: JsonField<Review>,
        private val spendControl: JsonField<SpendControl>,
        private val vaultIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("access_programs")
            @ExcludeMissing
            accessPrograms: JsonField<AccessPrograms> = JsonMissing.of(),
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("expires_after")
            @ExcludeMissing
            expiresAfter: JsonField<AgentSessionExpirationParam> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("prompt_cache_options")
            @ExcludeMissing
            promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of(),
            @JsonProperty("review") @ExcludeMissing review: JsonField<Review> = JsonMissing.of(),
            @JsonProperty("spend_control")
            @ExcludeMissing
            spendControl: JsonField<SpendControl> = JsonMissing.of(),
            @JsonProperty("vault_ids")
            @ExcludeMissing
            vaultIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            accessPrograms,
            agent,
            expiresAfter,
            metadata,
            promptCacheOptions,
            review,
            spendControl,
            vaultIds,
            mutableMapOf(),
        )

        /**
         * Cyber program for subsequent turns. Send null to restore the model default. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun accessPrograms(): java.util.Optional<AccessPrograms> =
            accessPrograms.getOptional("access_programs")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun accessProgramsOrThrow(): AccessPrograms = accessPrograms.getRequired("access_programs")

        /**
         * Agent settings to update on this session. Omitted fields stay unchanged. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun agent(): java.util.Optional<Agent> = agent.getOptional("agent")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun agentOrThrow(): Agent = agent.getRequired("agent")

        /**
         * Inactivity timeout. Send null to disable expiration. If session expiration is
         * unavailable, omit this field. Even null is rejected. Returns empty if the JSON property
         * is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun expiresAfter(): java.util.Optional<AgentSessionExpirationParam> =
            expiresAfter.getOptional("expires_after")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun expiresAfterOrThrow(): AgentSessionExpirationParam =
            expiresAfter.getRequired("expires_after")

        /**
         * Replaces all metadata. Omit to leave unchanged, or pass null or {} to clear it. Up to 16
         * string key-value pairs, with keys up to 64 and values up to 512 characters. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun metadata(): java.util.Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun metadataOrThrow(): Metadata = metadata.getRequired("metadata")

        /**
         * Default prompt cache lifetime for future turns. Send null to clear the session default.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun promptCacheOptions(): java.util.Optional<PromptCacheOptions> =
            promptCacheOptions.getOptional("prompt_cache_options")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun promptCacheOptionsOrThrow(): PromptCacheOptions =
            promptCacheOptions.getRequired("prompt_cache_options")

        /**
         * Default action review for new root turns. Existing turns and their subagents keep their
         * review mode. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun review(): java.util.Optional<Review> = review.getOptional("review")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun reviewOrThrow(): Review = review.getRequired("review")

        /**
         * Omit to retain the limit; null or a null limit removes it without resetting spend.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun spendControl(): java.util.Optional<SpendControl> =
            spendControl.getOptional("spend_control")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun spendControlOrThrow(): SpendControl = spendControl.getRequired("spend_control")

        /**
         * Replaces the session's referenced vaults. Omit to retain them; null or [] clears them.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun vaultIds(): java.util.Optional<List<String>> = vaultIds.getOptional("vault_ids")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun vaultIdsOrThrow(): List<String> = vaultIds.getRequired("vault_ids")

        /**
         * Returns the raw JSON value of [accessPrograms].
         *
         * Unlike [accessPrograms], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("access_programs")
        @ExcludeMissing
        fun _accessPrograms(): JsonField<AccessPrograms> = accessPrograms

        /**
         * Returns the raw JSON value of [agent].
         *
         * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

        /**
         * Returns the raw JSON value of [expiresAfter].
         *
         * Unlike [expiresAfter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expires_after")
        @ExcludeMissing
        fun _expiresAfter(): JsonField<AgentSessionExpirationParam> = expiresAfter

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [promptCacheOptions].
         *
         * Unlike [promptCacheOptions], this method doesn't throw if the JSON field has an
         * unexpected type.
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

        /**
         * Returns the raw JSON value of [spendControl].
         *
         * Unlike [spendControl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("spend_control")
        @ExcludeMissing
        fun _spendControl(): JsonField<SpendControl> = spendControl

        /**
         * Returns the raw JSON value of [vaultIds].
         *
         * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("vault_ids")
        @ExcludeMissing
        fun _vaultIds(): JsonField<List<String>> = vaultIds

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
                "access_programs" to this.accessPrograms,
                "agent" to this.agent,
                "expires_after" to this.expiresAfter,
                "metadata" to this.metadata,
                "prompt_cache_options" to this.promptCacheOptions,
                "review" to this.review,
                "spend_control" to this.spendControl,
                "vault_ids" to this.vaultIds,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var accessPrograms: JsonField<AccessPrograms> = JsonMissing.of()
            private var agent: JsonField<Agent> = JsonMissing.of()
            private var expiresAfter: JsonField<AgentSessionExpirationParam> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of()
            private var review: JsonField<Review> = JsonMissing.of()
            private var spendControl: JsonField<SpendControl> = JsonMissing.of()
            private var vaultIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                accessPrograms = body.accessPrograms
                agent = body.agent
                expiresAfter = body.expiresAfter
                metadata = body.metadata
                promptCacheOptions = body.promptCacheOptions
                review = body.review
                spendControl = body.spendControl
                vaultIds = body.vaultIds.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Cyber program for subsequent turns. Send null to restore the model default. */
            fun accessPrograms(accessPrograms: AccessPrograms?) =
                accessPrograms(JsonField.ofNullable(accessPrograms))

            /** Alias for calling [Builder.accessPrograms] with `accessPrograms.orElse(null)`. */
            fun accessPrograms(accessPrograms: Optional<AccessPrograms>) =
                accessPrograms(accessPrograms.getOrNull())

            /**
             * Sets [Builder.accessPrograms] to an arbitrary JSON value.
             *
             * You should usually call [Builder.accessPrograms] with a well-typed [AccessPrograms]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun accessPrograms(accessPrograms: JsonField<AccessPrograms>) = apply {
                this.accessPrograms = accessPrograms
            }

            /** Agent settings to update on this session. Omitted fields stay unchanged. */
            fun agent(agent: Agent) = agent(JsonField.of(agent))

            /**
             * Sets [Builder.agent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

            /**
             * Inactivity timeout. Send null to disable expiration. If session expiration is
             * unavailable, omit this field. Even null is rejected.
             */
            fun expiresAfter(expiresAfter: AgentSessionExpirationParam?) =
                expiresAfter(JsonField.ofNullable(expiresAfter))

            /** Alias for calling [Builder.expiresAfter] with `expiresAfter.orElse(null)`. */
            fun expiresAfter(expiresAfter: Optional<AgentSessionExpirationParam>) =
                expiresAfter(expiresAfter.getOrNull())

            /**
             * Sets [Builder.expiresAfter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expiresAfter] with a well-typed
             * [AgentSessionExpirationParam] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun expiresAfter(expiresAfter: JsonField<AgentSessionExpirationParam>) = apply {
                this.expiresAfter = expiresAfter
            }

            /**
             * Replaces all metadata. Omit to leave unchanged, or pass null or {} to clear it. Up to
             * 16 string key-value pairs, with keys up to 64 and values up to 512 characters.
             */
            fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

            /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
            fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * Default prompt cache lifetime for future turns. Send null to clear the session
             * default.
             */
            fun promptCacheOptions(promptCacheOptions: PromptCacheOptions?) =
                promptCacheOptions(JsonField.ofNullable(promptCacheOptions))

            /**
             * Alias for calling [Builder.promptCacheOptions] with
             * `promptCacheOptions.orElse(null)`.
             */
            fun promptCacheOptions(promptCacheOptions: Optional<PromptCacheOptions>) =
                promptCacheOptions(promptCacheOptions.getOrNull())

            /**
             * Sets [Builder.promptCacheOptions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promptCacheOptions] with a well-typed
             * [PromptCacheOptions] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun promptCacheOptions(promptCacheOptions: JsonField<PromptCacheOptions>) = apply {
                this.promptCacheOptions = promptCacheOptions
            }

            /**
             * Default action review for new root turns. Existing turns and their subagents keep
             * their review mode.
             */
            fun review(review: Review) = review(JsonField.of(review))

            /**
             * Sets [Builder.review] to an arbitrary JSON value.
             *
             * You should usually call [Builder.review] with a well-typed [Review] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun review(review: JsonField<Review>) = apply { this.review = review }

            /**
             * Omit to retain the limit; null or a null limit removes it without resetting spend.
             */
            fun spendControl(spendControl: SpendControl?) =
                spendControl(JsonField.ofNullable(spendControl))

            /** Alias for calling [Builder.spendControl] with `spendControl.orElse(null)`. */
            fun spendControl(spendControl: Optional<SpendControl>) =
                spendControl(spendControl.getOrNull())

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

            /**
             * Replaces the session's referenced vaults. Omit to retain them; null or [] clears
             * them.
             */
            fun vaultIds(vaultIds: List<String>?) = vaultIds(JsonField.ofNullable(vaultIds))

            /** Alias for calling [Builder.vaultIds] with `vaultIds.orElse(null)`. */
            fun vaultIds(vaultIds: Optional<List<String>>) = vaultIds(vaultIds.getOrNull())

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
                    (vaultIds?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("vaultIds", it).add(vaultId) }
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    accessPrograms,
                    agent,
                    expiresAfter,
                    metadata,
                    promptCacheOptions,
                    review,
                    spendControl,
                    (vaultIds ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            accessPrograms().ifPresent { it.validate() }
            agent().ifPresent { it.validate() }
            expiresAfter().ifPresent { it.validate() }
            metadata().ifPresent { it.validate() }
            promptCacheOptions().ifPresent { it.validate() }
            review().ifPresent { it.validate() }
            spendControl().ifPresent { it.validate() }
            vaultIds()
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
            (accessPrograms.asKnown().getOrNull()?.validity() ?: 0) +
                (agent.asKnown().getOrNull()?.validity() ?: 0) +
                (expiresAfter.asKnown().getOrNull()?.validity() ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (promptCacheOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (review.asKnown().getOrNull()?.validity() ?: 0) +
                (spendControl.asKnown().getOrNull()?.validity() ?: 0) +
                (vaultIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                accessPrograms == other.accessPrograms &&
                agent == other.agent &&
                expiresAfter == other.expiresAfter &&
                metadata == other.metadata &&
                promptCacheOptions == other.promptCacheOptions &&
                review == other.review &&
                spendControl == other.spendControl &&
                vaultIds == other.vaultIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                accessPrograms,
                agent,
                expiresAfter,
                metadata,
                promptCacheOptions,
                review,
                spendControl,
                vaultIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{accessPrograms=$accessPrograms, agent=$agent, expiresAfter=$expiresAfter, metadata=$metadata, promptCacheOptions=$promptCacheOptions, review=$review, spendControl=$spendControl, vaultIds=$vaultIds, additionalProperties=$additionalProperties}"
    }

    /** Cyber program for subsequent turns. Send null to restore the model default. */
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
         * Cyber access program for subsequent turns. Omit to keep the current selection or send
         * null to restore the model default. Returns empty if the JSON property is missing or null.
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

            /** Returns a mutable builder for constructing an instance of [AccessPrograms]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AccessPrograms]. */
        class Builder internal constructor() {

            private var cyber: JsonField<Cyber> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(accessPrograms: AccessPrograms) = apply {
                cyber = accessPrograms.cyber
                additionalProperties = accessPrograms.additionalProperties.toMutableMap()
            }

            /**
             * Cyber access program for subsequent turns. Omit to keep the current selection or send
             * null to restore the model default.
             */
            fun cyber(cyber: Cyber?) = cyber(JsonField.ofNullable(cyber))

            /** Alias for calling [Builder.cyber] with `cyber.orElse(null)`. */
            fun cyber(cyber: Optional<Cyber>) = cyber(cyber.getOrNull())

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
             */
            fun build(): AccessPrograms = AccessPrograms(cyber, additionalProperties.toMutableMap())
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

            cyber().ifPresent { it.validate() }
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

        /**
         * Cyber access program for subsequent turns. Omit to keep the current selection or send
         * null to restore the model default.
         */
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

    /** Agent settings to update on this session. Omitted fields stay unchanged. */
    class Agent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val model: JsonField<String>,
        private val reasoning: JsonField<Reasoning>,
        private val serviceTier: JsonField<ServiceTier>,
        private val tools: JsonField<List<AgentToolParam>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reasoning")
            @ExcludeMissing
            reasoning: JsonField<Reasoning> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<AgentToolParam>> = JsonMissing.of(),
        ) : this(model, reasoning, serviceTier, tools.map { it.toImmutable() }, mutableMapOf())

        /**
         * The model for subsequent turns. Omit to keep the current model. Returns empty if the JSON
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
         * Reasoning settings to update. Omit to keep the current effort. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun reasoning(): java.util.Optional<Reasoning> = reasoning.getOptional("reasoning")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun reasoningOrThrow(): Reasoning = reasoning.getRequired("reasoning")

        /**
         * Omit to keep the current tier. Null resets it to auto. Returns empty if the JSON property
         * is missing or null.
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
         * Replaces the session tools. Functions and MCP servers change on the next model call.
         * Built-in tools change by the next turn. Omit to keep the current tools, or pass null or
         * an empty array to clear them. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun tools(): java.util.Optional<List<AgentToolParam>> = tools.getOptional("tools")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun toolsOrThrow(): List<AgentToolParam> = tools.getRequired("tools")

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [reasoning].
         *
         * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reasoning")
        @ExcludeMissing
        fun _reasoning(): JsonField<Reasoning> = reasoning

        /**
         * Returns the raw JSON value of [serviceTier].
         *
         * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("service_tier")
        @ExcludeMissing
        fun _serviceTier(): JsonField<ServiceTier> = serviceTier

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<AgentToolParam>> = tools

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
                "model" to this.model,
                "reasoning" to this.reasoning,
                "service_tier" to this.serviceTier,
                "tools" to this.tools,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Agent]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Agent]. */
        class Builder internal constructor() {

            private var model: JsonField<String> = JsonMissing.of()
            private var reasoning: JsonField<Reasoning> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var tools: JsonField<MutableList<AgentToolParam>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agent: Agent) = apply {
                model = agent.model
                reasoning = agent.reasoning
                serviceTier = agent.serviceTier
                tools = agent.tools.map { it.toMutableList() }
                additionalProperties = agent.additionalProperties.toMutableMap()
            }

            /** The model for subsequent turns. Omit to keep the current model. */
            fun model(model: String) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            /** Reasoning settings to update. Omit to keep the current effort. */
            fun reasoning(reasoning: Reasoning) = reasoning(JsonField.of(reasoning))

            /**
             * Sets [Builder.reasoning] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reasoning] with a well-typed [Reasoning] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reasoning(reasoning: JsonField<Reasoning>) = apply { this.reasoning = reasoning }

            /** Omit to keep the current tier. Null resets it to auto. */
            fun serviceTier(serviceTier: ServiceTier?) =
                serviceTier(JsonField.ofNullable(serviceTier))

            /** Alias for calling [Builder.serviceTier] with `serviceTier.orElse(null)`. */
            fun serviceTier(serviceTier: Optional<ServiceTier>) =
                serviceTier(serviceTier.getOrNull())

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

            /**
             * Replaces the session tools. Functions and MCP servers change on the next model call.
             * Built-in tools change by the next turn. Omit to keep the current tools, or pass null
             * or an empty array to clear them.
             */
            fun tools(tools: List<AgentToolParam>?) = tools(JsonField.ofNullable(tools))

            /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
            fun tools(tools: Optional<List<AgentToolParam>>) = tools(tools.getOrNull())

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<AgentToolParam>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun tools(tools: JsonField<List<AgentToolParam>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [AgentToolParam] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: AgentToolParam) = apply {
                tools =
                    (tools?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `AgentToolParam.ofFunction(function)`. */
            fun addTool(function: AgentToolParam.Function) =
                addTool(AgentToolParam.ofFunction(function))

            /** Alias for calling [addTool] with `AgentToolParam.ofToolSearch()`. */
            fun addToolToolSearch() = addTool(AgentToolParam.ofToolSearch())

            /**
             * Alias for calling [addTool] with
             * `AgentToolParam.ofProgrammaticToolCalling(programmaticToolCalling)`.
             */
            fun addTool(programmaticToolCalling: AgentToolParam.ProgrammaticToolCalling) =
                addTool(AgentToolParam.ofProgrammaticToolCalling(programmaticToolCalling))

            /** Alias for calling [addTool] with `AgentToolParam.ofMcp(mcp)`. */
            fun addTool(mcp: AgentToolParam.Mcp) = addTool(AgentToolParam.ofMcp(mcp))

            /** Alias for calling [addTool] with `AgentToolParam.ofWebSearch(webSearch)`. */
            fun addTool(webSearch: AgentToolParam.WebSearch) =
                addTool(AgentToolParam.ofWebSearch(webSearch))

            /** Alias for calling [addTool] with `AgentToolParam.ofComputerUse(computerUse)`. */
            fun addTool(computerUse: AgentToolParam.ComputerUse) =
                addTool(AgentToolParam.ofComputerUse(computerUse))

            /** Alias for calling [addTool] with `AgentToolParam.ofAutomations()`. */
            fun addToolAutomations() = addTool(AgentToolParam.ofAutomations())

            /** Alias for calling [addTool] with `AgentToolParam.ofMemory(memory)`. */
            fun addTool(memory: AgentToolParam.Memory) = addTool(AgentToolParam.ofMemory(memory))

            /** Alias for calling [addTool] with `AgentToolParam.ofHistory(history)`. */
            fun addTool(history: AgentToolParam.History) =
                addTool(AgentToolParam.ofHistory(history))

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
             */
            fun build(): Agent =
                Agent(
                    model,
                    reasoning,
                    serviceTier,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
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

            model()
            reasoning().ifPresent { it.validate() }
            serviceTier().ifPresent { it.validate() }
            tools().ifPresent { it.forEach { it.validate() } }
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
            (if (model.asKnown().isPresent) 1 else 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /** Reasoning settings to update. Omit to keep the current effort. */
        class Reasoning
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val effort: JsonField<Effort>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("effort") @ExcludeMissing effort: JsonField<Effort> = JsonMissing.of()
            ) : this(effort, mutableMapOf())

            /**
             * Omit to keep the current effort. Null selects the model's default effort. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun effort(): java.util.Optional<Effort> = effort.getOptional("effort")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun effortOrThrow(): Effort = effort.getRequired("effort")

            /**
             * Returns the raw JSON value of [effort].
             *
             * Unlike [effort], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("effort") @ExcludeMissing fun _effort(): JsonField<Effort> = effort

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
                collectAllProperties(additionalProperties, "effort" to this.effort)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Reasoning]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Reasoning]. */
            class Builder internal constructor() {

                private var effort: JsonField<Effort> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(reasoning: Reasoning) = apply {
                    effort = reasoning.effort
                    additionalProperties = reasoning.additionalProperties.toMutableMap()
                }

                /** Omit to keep the current effort. Null selects the model's default effort. */
                fun effort(effort: Effort?) = effort(JsonField.ofNullable(effort))

                /** Alias for calling [Builder.effort] with `effort.orElse(null)`. */
                fun effort(effort: Optional<Effort>) = effort(effort.getOrNull())

                /**
                 * Sets [Builder.effort] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.effort] with a well-typed [Effort] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun effort(effort: JsonField<Effort>) = apply { this.effort = effort }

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
                 * Returns an immutable instance of [Reasoning].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Reasoning = Reasoning(effort, additionalProperties.toMutableMap())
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
            fun validate(): Reasoning = apply {
                if (validated) {
                    return@apply
                }

                effort().ifPresent { it.validate() }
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
            internal fun validity(): Int = (effort.asKnown().getOrNull()?.validity() ?: 0)

            /** Omit to keep the current effort. Null selects the model's default effort. */
            class Effort @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val NONE = of("none")

                    @JvmField val MINIMAL = of("minimal")

                    @JvmField val LOW = of("low")

                    @JvmField val MEDIUM = of("medium")

                    @JvmField val HIGH = of("high")

                    @JvmField val XHIGH = of("xhigh")

                    @JvmField val MAX = of("max")

                    @JvmField val PERSISTENT = of("persistent")

                    @JvmStatic fun of(value: String) = Effort(JsonField.of(value))
                }

                /** An enum containing [Effort]'s known values. */
                enum class Known {
                    NONE,
                    MINIMAL,
                    LOW,
                    MEDIUM,
                    HIGH,
                    XHIGH,
                    MAX,
                    PERSISTENT,
                }

                /**
                 * An enum containing [Effort]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Effort] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    NONE,
                    MINIMAL,
                    LOW,
                    MEDIUM,
                    HIGH,
                    XHIGH,
                    MAX,
                    PERSISTENT,
                    /**
                     * An enum member indicating that [Effort] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        NONE -> Value.NONE
                        MINIMAL -> Value.MINIMAL
                        LOW -> Value.LOW
                        MEDIUM -> Value.MEDIUM
                        HIGH -> Value.HIGH
                        XHIGH -> Value.XHIGH
                        MAX -> Value.MAX
                        PERSISTENT -> Value.PERSISTENT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        NONE -> Known.NONE
                        MINIMAL -> Known.MINIMAL
                        LOW -> Known.LOW
                        MEDIUM -> Known.MEDIUM
                        HIGH -> Known.HIGH
                        XHIGH -> Known.XHIGH
                        MAX -> Known.MAX
                        PERSISTENT -> Known.PERSISTENT
                        else -> throw OpenAIInvalidDataException("Unknown Effort: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Effort = apply {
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

                    return other is Effort && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Reasoning &&
                    effort == other.effort &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(effort, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Reasoning{effort=$effort, additionalProperties=$additionalProperties}"
        }

        /** Omit to keep the current tier. Null resets it to auto. */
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

                /** Selects the service tier automatically. */
                @JvmField val AUTO = of("auto")

                /** Uses the default service tier. */
                @JvmField val DEFAULT = of("default")

                /** Uses the flex service tier. */
                @JvmField val FLEX = of("flex")

                /** Uses the priority service tier. */
                @JvmField val PRIORITY = of("priority")

                /** Uses the fast service tier. */
                @JvmField val FAST = of("fast")

                /** Uses the ultrafast service tier. */
                @JvmField val ULTRAFAST = of("ultrafast")

                @JvmStatic fun of(value: String) = ServiceTier(JsonField.of(value))
            }

            /** An enum containing [ServiceTier]'s known values. */
            enum class Known {
                /** Selects the service tier automatically. */
                AUTO,
                /** Uses the default service tier. */
                DEFAULT,
                /** Uses the flex service tier. */
                FLEX,
                /** Uses the priority service tier. */
                PRIORITY,
                /** Uses the fast service tier. */
                FAST,
                /** Uses the ultrafast service tier. */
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
                /** Selects the service tier automatically. */
                AUTO,
                /** Uses the default service tier. */
                DEFAULT,
                /** Uses the flex service tier. */
                FLEX,
                /** Uses the priority service tier. */
                PRIORITY,
                /** Uses the fast service tier. */
                FAST,
                /** Uses the ultrafast service tier. */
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Agent &&
                model == other.model &&
                reasoning == other.reasoning &&
                serviceTier == other.serviceTier &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(model, reasoning, serviceTier, tools, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Agent{model=$model, reasoning=$reasoning, serviceTier=$serviceTier, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /**
     * Replaces all metadata. Omit to leave unchanged, or pass null or {} to clear it. Up to 16
     * string key-value pairs, with keys up to 64 and values up to 512 characters.
     */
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

    /** Default prompt cache lifetime for future turns. Send null to clear the session default. */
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
         * Minimum lifetime for new prompt cache entries. Defaults to 30 minutes. Returns empty if
         * the JSON property is missing or null.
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

            /** Returns a mutable builder for constructing an instance of [PromptCacheOptions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PromptCacheOptions]. */
        class Builder internal constructor() {

            private var ttl: JsonField<Ttl> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheOptions: PromptCacheOptions) = apply {
                ttl = promptCacheOptions.ttl
                additionalProperties = promptCacheOptions.additionalProperties.toMutableMap()
            }

            /** Minimum lifetime for new prompt cache entries. Defaults to 30 minutes. */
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
             */
            fun build(): PromptCacheOptions =
                PromptCacheOptions(ttl, additionalProperties.toMutableMap())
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

            ttl().ifPresent { it.validate() }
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

        /** Minimum lifetime for new prompt cache entries. Defaults to 30 minutes. */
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

    /**
     * Default action review for new root turns. Existing turns and their subagents keep their
     * review mode.
     */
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

            /** Keep the existing execution behavior without automatic action review. */
            @JvmField val NONE = of("none")

            /** Review eligible actions automatically. Deny manual approval fallbacks. */
            @JvmField val AUTO_REVIEW = of("auto_review")

            @JvmStatic fun of(value: String) = Review(JsonField.of(value))
        }

        /** An enum containing [Review]'s known values. */
        enum class Known {
            /** Keep the existing execution behavior without automatic action review. */
            NONE,
            /** Review eligible actions automatically. Deny manual approval fallbacks. */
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
            /** Keep the existing execution behavior without automatic action review. */
            NONE,
            /** Review eligible actions automatically. Deny manual approval fallbacks. */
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

    /** Omit to retain the limit; null or a null limit removes it without resetting spend. */
    class SpendControl
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val limit: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of()
        ) : this(limit, mutableMapOf())

        /**
         * Positive USD cents, or null to remove the limit. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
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
            collectAllProperties(additionalProperties, "limit" to this.limit)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SpendControl].
             *
             * The following fields are required:
             * ```java
             * .limit()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SpendControl]. */
        class Builder internal constructor() {

            private var limit: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(spendControl: SpendControl) = apply {
                limit = spendControl.limit
                additionalProperties = spendControl.additionalProperties.toMutableMap()
            }

            /** Positive USD cents, or null to remove the limit. */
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
             *
             * The following fields are required:
             * ```java
             * .limit()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SpendControl =
                SpendControl(checkRequired("limit", limit), additionalProperties.toMutableMap())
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
        @JvmSynthetic internal fun validity(): Int = (if (limit.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SpendControl &&
                limit == other.limit &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(limit, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SpendControl{limit=$limit, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionUpdateParams &&
            sessionId == other.sessionId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sessionId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SessionUpdateParams{sessionId=$sessionId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
