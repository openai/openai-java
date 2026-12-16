// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions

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
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.allMaxBy
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.agents.AgentReasoningParam
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentSessionInputMessageParam
import com.openai.models.beta.agents.AgentSessionInputParam
import com.openai.models.beta.agents.AgentTextParam
import com.openai.models.beta.agents.AgentToolParam
import com.openai.models.beta.agents.EnvironmentParam
import com.openai.models.beta.agents.MultiAgentConfigParam
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a managed agent session, optionally submits initial input, and returns the session or
 * streams its events when stream is true. See
 * [running sessions](https://developers.openai.com/api/docs/guides/agents-api/sessions).
 */
class SessionCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** @see Body.environment */
    fun environment(): java.util.Optional<EnvironmentParam> = body.environment()

    /** @see Body.environmentOrThrow */
    fun environmentOrThrow(): EnvironmentParam = body.environmentOrThrow()

    /** @see Body.accessPrograms */
    fun accessPrograms(): java.util.Optional<AccessPrograms> = body.accessPrograms()

    /** @see Body.accessProgramsOrThrow */
    fun accessProgramsOrThrow(): AccessPrograms = body.accessProgramsOrThrow()

    /** @see Body.agent */
    fun agent(): java.util.Optional<Agent> = body.agent()

    /** @see Body.agentOrThrow */
    fun agentOrThrow(): Agent = body.agentOrThrow()

    /** @see Body.agentId */
    fun agentId(): java.util.Optional<String> = body.agentId()

    /** @see Body.agentIdOrThrow */
    fun agentIdOrThrow(): String = body.agentIdOrThrow()

    /** @see Body.events */
    fun events(): java.util.Optional<List<AgentSessionInputParam>> = body.events()

    /** @see Body.eventsOrThrow */
    fun eventsOrThrow(): List<AgentSessionInputParam> = body.eventsOrThrow()

    /** @see Body.expiresAfter */
    fun expiresAfter(): java.util.Optional<AgentSessionExpirationParam> = body.expiresAfter()

    /** @see Body.expiresAfterOrThrow */
    fun expiresAfterOrThrow(): AgentSessionExpirationParam = body.expiresAfterOrThrow()

    /** @see Body.input */
    fun input(): java.util.Optional<Input> = body.input()

    /** @see Body.inputOrThrow */
    fun inputOrThrow(): Input = body.inputOrThrow()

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

    /** @see Body.streamOptions */
    fun streamOptions(): java.util.Optional<StreamOptions> = body.streamOptions()

    /** @see Body.streamOptionsOrThrow */
    fun streamOptionsOrThrow(): StreamOptions = body.streamOptionsOrThrow()

    /** @see Body.vaultIds */
    fun vaultIds(): java.util.Optional<List<String>> = body.vaultIds()

    /** @see Body.vaultIdsOrThrow */
    fun vaultIdsOrThrow(): List<String> = body.vaultIdsOrThrow()

    /**
     * Returns the raw JSON value of [environment].
     *
     * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _environment(): JsonField<EnvironmentParam> = body._environment()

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
     * Returns the raw JSON value of [agentId].
     *
     * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _agentId(): JsonField<String> = body._agentId()

    /**
     * Returns the raw JSON value of [events].
     *
     * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _events(): JsonField<List<AgentSessionInputParam>> = body._events()

    /**
     * Returns the raw JSON value of [expiresAfter].
     *
     * Unlike [expiresAfter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _expiresAfter(): JsonField<AgentSessionExpirationParam> = body._expiresAfter()

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _input(): JsonField<Input> = body._input()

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
     * Returns the raw JSON value of [streamOptions].
     *
     * Unlike [streamOptions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _streamOptions(): JsonField<StreamOptions> = body._streamOptions()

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

        /**
         * Returns a mutable builder for constructing an instance of [SessionCreateParams].
         *
         * The following fields are required:
         * ```java
         * .environment()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sessionCreateParams: SessionCreateParams) = apply {
            body = sessionCreateParams.body.toBuilder()
            additionalHeaders = sessionCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sessionCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [environment]
         * - [accessPrograms]
         * - [agent]
         * - [agentId]
         * - [events]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** An inline execution environment or a reference to an environment template. */
        fun environment(environment: EnvironmentParam) = apply { body.environment(environment) }

        /**
         * Sets [Builder.environment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environment] with a well-typed [EnvironmentParam] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun environment(environment: JsonField<EnvironmentParam>) = apply {
            body.environment(environment)
        }

        /** Alias for calling [environment] with `EnvironmentParam.ofNone()`. */
        fun environmentNone() = apply { body.environmentNone() }

        /** Alias for calling [environment] with `EnvironmentParam.ofOpenAIHosted(openaiHosted)`. */
        fun environment(openaiHosted: EnvironmentParam.OpenAIHosted) = apply {
            body.environment(openaiHosted)
        }

        /** Alias for calling [environment] with `EnvironmentParam.ofSelfHosted(selfHosted)`. */
        fun environment(selfHosted: EnvironmentParam.SelfHosted) = apply {
            body.environment(selfHosted)
        }

        /**
         * Alias for calling [environment] with the following:
         * ```java
         * EnvironmentParam.SelfHosted.builder()
         *     .workspaceDirectory(workspaceDirectory)
         *     .build()
         * ```
         */
        fun selfHostedEnvironment(workspaceDirectory: String) = apply {
            body.selfHostedEnvironment(workspaceDirectory)
        }

        /** Cyber access program for all turns in this session. Omit to use the model default. */
        fun accessPrograms(accessPrograms: AccessPrograms) = apply {
            body.accessPrograms(accessPrograms)
        }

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

        /**
         * Agent configuration. With `agent_id`, supplied fields override the saved agent for this
         * session. Without `agent_id`, `model` is required.
         */
        fun agent(agent: Agent) = apply { body.agent(agent) }

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { body.agent(agent) }

        /** The ID of a saved reusable agent. Omit `agent` to use its configuration unchanged. */
        fun agentId(agentId: String) = apply { body.agentId(agentId) }

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agentId(agentId: JsonField<String>) = apply { body.agentId(agentId) }

        /**
         * Initial events may contain a set_outcome command, a message, or both in that order.
         * Supply a message in either input or events, never both.
         */
        fun events(events: List<AgentSessionInputParam>?) = apply { body.events(events) }

        /** Alias for calling [Builder.events] with `events.orElse(null)`. */
        fun events(events: Optional<List<AgentSessionInputParam>>) = events(events.getOrNull())

        /**
         * Sets [Builder.events] to an arbitrary JSON value.
         *
         * You should usually call [Builder.events] with a well-typed `List<AgentSessionInputParam>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun events(events: JsonField<List<AgentSessionInputParam>>) = apply { body.events(events) }

        /**
         * Adds a single [AgentSessionInputParam] to [events].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEvent(event: AgentSessionInputParam) = apply { body.addEvent(event) }

        /**
         * Alias for calling [addEvent] with
         * `AgentSessionInputParam.ofAgentSessionInputSetOutcome(agentSessionInputSetOutcome)`.
         */
        fun addEvent(
            agentSessionInputSetOutcome: AgentSessionInputParam.AgentSessionInputSetOutcome
        ) = apply { body.addEvent(agentSessionInputSetOutcome) }

        /**
         * Alias for calling [addEvent] with the following:
         * ```java
         * AgentSessionInputParam.AgentSessionInputSetOutcome.builder()
         *     .outcome(outcome)
         *     .build()
         * ```
         */
        fun addAgentSessionInputSetOutcomeEvent(
            outcome: AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome
        ) = apply { body.addAgentSessionInputSetOutcomeEvent(outcome) }

        /** Alias for calling [addEvent] with `AgentSessionInputParam.ofClearOutcome()`. */
        fun addEventClearOutcome() = apply { body.addEventClearOutcome() }

        /**
         * Alias for calling [addEvent] with
         * `AgentSessionInputParam.ofAgentSessionInputMcpApprovalRequestResult(agentSessionInputMcpApprovalRequestResult)`.
         */
        fun addEvent(
            agentSessionInputMcpApprovalRequestResult:
                AgentSessionInputParam.AgentSessionInputMcpApprovalRequestResult
        ) = apply { body.addEvent(agentSessionInputMcpApprovalRequestResult) }

        /**
         * Alias for calling [addEvent] with
         * `AgentSessionInputParam.ofAgentSessionInputComputerUseApprovalRequestResult(agentSessionInputComputerUseApprovalRequestResult)`.
         */
        fun addEvent(
            agentSessionInputComputerUseApprovalRequestResult:
                AgentSessionInputParam.AgentSessionInputComputerUseApprovalRequestResult
        ) = apply { body.addEvent(agentSessionInputComputerUseApprovalRequestResult) }

        /**
         * Alias for calling [addEvent] with
         * `AgentSessionInputParam.ofAgentSessionInputMessage(agentSessionInputMessage)`.
         */
        fun addEvent(agentSessionInputMessage: AgentSessionInputParam.AgentSessionInputMessage) =
            apply {
                body.addEvent(agentSessionInputMessage)
            }

        /**
         * Alias for calling [addEvent] with the following:
         * ```java
         * AgentSessionInputParam.AgentSessionInputMessage.builder()
         *     .input(input)
         *     .build()
         * ```
         */
        fun addAgentSessionInputMessageEvent(input: List<AgentSessionInputMessageParam>) = apply {
            body.addAgentSessionInputMessageEvent(input)
        }

        /**
         * Alias for calling [addEvent] with `AgentSessionInputParam.ofAgentSessionInputCancel()`.
         */
        fun addEventAgentSessionInputCancel() = apply { body.addEventAgentSessionInputCancel() }

        /**
         * Alias for calling [addEvent] with
         * `AgentSessionInputParam.ofAgentSessionInputToolResult(agentSessionInputToolResult)`.
         */
        fun addEvent(
            agentSessionInputToolResult: AgentSessionInputParam.AgentSessionInputToolResult
        ) = apply { body.addEvent(agentSessionInputToolResult) }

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
         * Initial input to submit when the session is created. A string is shorthand for a single
         * user message. Required when `environment.type` is `none`, or when `stream` is `true` for
         * an environment that is not `self_hosted`; optional for self-hosted and non-streaming
         * execution environments.
         */
        fun input(input: Input?) = apply { body.input(input) }

        /** Alias for calling [Builder.input] with `input.orElse(null)`. */
        fun input(input: Optional<Input>) = input(input.getOrNull())

        /**
         * Sets [Builder.input] to an arbitrary JSON value.
         *
         * You should usually call [Builder.input] with a well-typed [Input] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun input(input: JsonField<Input>) = apply { body.input(input) }

        /** Alias for calling [input] with `Input.ofString(string)`. */
        fun input(string: String) = apply { body.input(string) }

        /**
         * Alias for calling [input] with
         * `Input.ofAgentSessionInputMessageParams(agentSessionInputMessageParams)`.
         */
        fun inputOfAgentSessionInputMessageParams(
            agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
        ) = apply { body.inputOfAgentSessionInputMessageParams(agentSessionInputMessageParams) }

        /**
         * Up to 16 string key-value pairs, with keys up to 64 and values up to 512 characters.
         * Omission or null defaults to an empty map.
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
         * Default prompt cache lifetime for turns in this session. Omit to use the model default.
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

        /** Action review mode. Omit to use none. */
        fun review(review: Review) = apply { body.review(review) }

        /**
         * Sets [Builder.review] to an arbitrary JSON value.
         *
         * You should usually call [Builder.review] with a well-typed [Review] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun review(review: JsonField<Review>) = apply { body.review(review) }

        /** Optional spending limit in USD cents. Omission or null creates an unlimited session. */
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

        /** Options for the event stream. Only allowed when `stream` is `true`. */
        fun streamOptions(streamOptions: StreamOptions) = apply {
            body.streamOptions(streamOptions)
        }

        /**
         * Sets [Builder.streamOptions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.streamOptions] with a well-typed [StreamOptions] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun streamOptions(streamOptions: JsonField<StreamOptions>) = apply {
            body.streamOptions(streamOptions)
        }

        /** The IDs of vaults made available to the session. */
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
         * Returns an immutable instance of [SessionCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .environment()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SessionCreateParams =
            SessionCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Parameters for creating a Managed Agents session. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val environment: JsonField<EnvironmentParam>,
        private val accessPrograms: JsonField<AccessPrograms>,
        private val agent: JsonField<Agent>,
        private val agentId: JsonField<String>,
        private val events: JsonField<List<AgentSessionInputParam>>,
        private val expiresAfter: JsonField<AgentSessionExpirationParam>,
        private val input: JsonField<Input>,
        private val metadata: JsonField<Metadata>,
        private val promptCacheOptions: JsonField<PromptCacheOptions>,
        private val review: JsonField<Review>,
        private val spendControl: JsonField<SpendControl>,
        private val streamOptions: JsonField<StreamOptions>,
        private val vaultIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("environment")
            @ExcludeMissing
            environment: JsonField<EnvironmentParam> = JsonMissing.of(),
            @JsonProperty("access_programs")
            @ExcludeMissing
            accessPrograms: JsonField<AccessPrograms> = JsonMissing.of(),
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("events")
            @ExcludeMissing
            events: JsonField<List<AgentSessionInputParam>> = JsonMissing.of(),
            @JsonProperty("expires_after")
            @ExcludeMissing
            expiresAfter: JsonField<AgentSessionExpirationParam> = JsonMissing.of(),
            @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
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
            @JsonProperty("stream_options")
            @ExcludeMissing
            streamOptions: JsonField<StreamOptions> = JsonMissing.of(),
            @JsonProperty("vault_ids")
            @ExcludeMissing
            vaultIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            environment,
            accessPrograms,
            agent,
            agentId,
            events,
            expiresAfter,
            input,
            metadata,
            promptCacheOptions,
            review,
            spendControl,
            streamOptions,
            vaultIds,
            mutableMapOf(),
        )

        /**
         * An inline execution environment or a reference to an environment template. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun environment(): java.util.Optional<EnvironmentParam> =
            environment.getOptional("environment")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun environmentOrThrow(): EnvironmentParam = environment.getRequired("environment")

        /**
         * Cyber access program for all turns in this session. Omit to use the model default.
         * Returns empty if the JSON property is missing or null.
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
         * Agent configuration. With `agent_id`, supplied fields override the saved agent for this
         * session. Without `agent_id`, `model` is required. Returns empty if the JSON property is
         * missing or null.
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
         * The ID of a saved reusable agent. Omit `agent` to use its configuration unchanged.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun agentId(): java.util.Optional<String> = agentId.getOptional("agent_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun agentIdOrThrow(): String = agentId.getRequired("agent_id")

        /**
         * Initial events may contain a set_outcome command, a message, or both in that order.
         * Supply a message in either input or events, never both. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun events(): java.util.Optional<List<AgentSessionInputParam>> =
            events.getOptional("events")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventsOrThrow(): List<AgentSessionInputParam> = events.getRequired("events")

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
         * Initial input to submit when the session is created. A string is shorthand for a single
         * user message. Required when `environment.type` is `none`, or when `stream` is `true` for
         * an environment that is not `self_hosted`; optional for self-hosted and non-streaming
         * execution environments. Returns empty if the JSON property is missing or null.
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
         * Up to 16 string key-value pairs, with keys up to 64 and values up to 512 characters.
         * Omission or null defaults to an empty map. Returns empty if the JSON property is missing
         * or null.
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
         * Default prompt cache lifetime for turns in this session. Omit to use the model default.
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
         * Action review mode. Omit to use none. Returns empty if the JSON property is missing or
         * null.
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
         * Optional spending limit in USD cents. Omission or null creates an unlimited session.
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
         * Options for the event stream. Only allowed when `stream` is `true`. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun streamOptions(): java.util.Optional<StreamOptions> =
            streamOptions.getOptional("stream_options")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun streamOptionsOrThrow(): StreamOptions = streamOptions.getRequired("stream_options")

        /**
         * The IDs of vaults made available to the session. Returns empty if the JSON property is
         * missing or null.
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
         * Returns the raw JSON value of [environment].
         *
         * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("environment")
        @ExcludeMissing
        fun _environment(): JsonField<EnvironmentParam> = environment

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
         * Returns the raw JSON value of [agentId].
         *
         * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent_id") @ExcludeMissing fun _agentId(): JsonField<String> = agentId

        /**
         * Returns the raw JSON value of [events].
         *
         * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("events")
        @ExcludeMissing
        fun _events(): JsonField<List<AgentSessionInputParam>> = events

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
         * Returns the raw JSON value of [input].
         *
         * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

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
         * Returns the raw JSON value of [streamOptions].
         *
         * Unlike [streamOptions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("stream_options")
        @ExcludeMissing
        fun _streamOptions(): JsonField<StreamOptions> = streamOptions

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
                "environment" to this.environment,
                "access_programs" to this.accessPrograms,
                "agent" to this.agent,
                "agent_id" to this.agentId,
                "events" to this.events,
                "expires_after" to this.expiresAfter,
                "input" to this.input,
                "metadata" to this.metadata,
                "prompt_cache_options" to this.promptCacheOptions,
                "review" to this.review,
                "spend_control" to this.spendControl,
                "stream_options" to this.streamOptions,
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

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .environment()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var environment: JsonField<EnvironmentParam>? = null
            private var accessPrograms: JsonField<AccessPrograms> = JsonMissing.of()
            private var agent: JsonField<Agent> = JsonMissing.of()
            private var agentId: JsonField<String> = JsonMissing.of()
            private var events: JsonField<MutableList<AgentSessionInputParam>>? = null
            private var expiresAfter: JsonField<AgentSessionExpirationParam> = JsonMissing.of()
            private var input: JsonField<Input> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of()
            private var review: JsonField<Review> = JsonMissing.of()
            private var spendControl: JsonField<SpendControl> = JsonMissing.of()
            private var streamOptions: JsonField<StreamOptions> = JsonMissing.of()
            private var vaultIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                environment = body.environment
                accessPrograms = body.accessPrograms
                agent = body.agent
                agentId = body.agentId
                events = body.events.map { it.toMutableList() }
                expiresAfter = body.expiresAfter
                input = body.input
                metadata = body.metadata
                promptCacheOptions = body.promptCacheOptions
                review = body.review
                spendControl = body.spendControl
                streamOptions = body.streamOptions
                vaultIds = body.vaultIds.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** An inline execution environment or a reference to an environment template. */
            fun environment(environment: EnvironmentParam) = environment(JsonField.of(environment))

            /**
             * Sets [Builder.environment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environment] with a well-typed [EnvironmentParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun environment(environment: JsonField<EnvironmentParam>) = apply {
                this.environment = environment
            }

            /** Alias for calling [environment] with `EnvironmentParam.ofNone()`. */
            fun environmentNone() = environment(EnvironmentParam.ofNone())

            /**
             * Alias for calling [environment] with `EnvironmentParam.ofOpenAIHosted(openaiHosted)`.
             */
            fun environment(openaiHosted: EnvironmentParam.OpenAIHosted) =
                environment(EnvironmentParam.ofOpenAIHosted(openaiHosted))

            /** Alias for calling [environment] with `EnvironmentParam.ofSelfHosted(selfHosted)`. */
            fun environment(selfHosted: EnvironmentParam.SelfHosted) =
                environment(EnvironmentParam.ofSelfHosted(selfHosted))

            /**
             * Alias for calling [environment] with the following:
             * ```java
             * EnvironmentParam.SelfHosted.builder()
             *     .workspaceDirectory(workspaceDirectory)
             *     .build()
             * ```
             */
            fun selfHostedEnvironment(workspaceDirectory: String) =
                environment(
                    EnvironmentParam.SelfHosted.builder()
                        .workspaceDirectory(workspaceDirectory)
                        .build()
                )

            /**
             * Cyber access program for all turns in this session. Omit to use the model default.
             */
            fun accessPrograms(accessPrograms: AccessPrograms) =
                accessPrograms(JsonField.of(accessPrograms))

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

            /**
             * Agent configuration. With `agent_id`, supplied fields override the saved agent for
             * this session. Without `agent_id`, `model` is required.
             */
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
             * The ID of a saved reusable agent. Omit `agent` to use its configuration unchanged.
             */
            fun agentId(agentId: String) = agentId(JsonField.of(agentId))

            /**
             * Sets [Builder.agentId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agentId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun agentId(agentId: JsonField<String>) = apply { this.agentId = agentId }

            /**
             * Initial events may contain a set_outcome command, a message, or both in that order.
             * Supply a message in either input or events, never both.
             */
            fun events(events: List<AgentSessionInputParam>?) = events(JsonField.ofNullable(events))

            /** Alias for calling [Builder.events] with `events.orElse(null)`. */
            fun events(events: Optional<List<AgentSessionInputParam>>) = events(events.getOrNull())

            /**
             * Sets [Builder.events] to an arbitrary JSON value.
             *
             * You should usually call [Builder.events] with a well-typed
             * `List<AgentSessionInputParam>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun events(events: JsonField<List<AgentSessionInputParam>>) = apply {
                this.events = events.map { it.toMutableList() }
            }

            /**
             * Adds a single [AgentSessionInputParam] to [events].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvent(event: AgentSessionInputParam) = apply {
                events =
                    (events?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("events", it).add(event)
                    }
            }

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputSetOutcome(agentSessionInputSetOutcome)`.
             */
            fun addEvent(
                agentSessionInputSetOutcome: AgentSessionInputParam.AgentSessionInputSetOutcome
            ) =
                addEvent(
                    AgentSessionInputParam.ofAgentSessionInputSetOutcome(
                        agentSessionInputSetOutcome
                    )
                )

            /**
             * Alias for calling [addEvent] with the following:
             * ```java
             * AgentSessionInputParam.AgentSessionInputSetOutcome.builder()
             *     .outcome(outcome)
             *     .build()
             * ```
             */
            fun addAgentSessionInputSetOutcomeEvent(
                outcome: AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome
            ) =
                addEvent(
                    AgentSessionInputParam.AgentSessionInputSetOutcome.builder()
                        .outcome(outcome)
                        .build()
                )

            /** Alias for calling [addEvent] with `AgentSessionInputParam.ofClearOutcome()`. */
            fun addEventClearOutcome() = addEvent(AgentSessionInputParam.ofClearOutcome())

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputMcpApprovalRequestResult(agentSessionInputMcpApprovalRequestResult)`.
             */
            fun addEvent(
                agentSessionInputMcpApprovalRequestResult:
                    AgentSessionInputParam.AgentSessionInputMcpApprovalRequestResult
            ) =
                addEvent(
                    AgentSessionInputParam.ofAgentSessionInputMcpApprovalRequestResult(
                        agentSessionInputMcpApprovalRequestResult
                    )
                )

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputComputerUseApprovalRequestResult(agentSessionInputComputerUseApprovalRequestResult)`.
             */
            fun addEvent(
                agentSessionInputComputerUseApprovalRequestResult:
                    AgentSessionInputParam.AgentSessionInputComputerUseApprovalRequestResult
            ) =
                addEvent(
                    AgentSessionInputParam.ofAgentSessionInputComputerUseApprovalRequestResult(
                        agentSessionInputComputerUseApprovalRequestResult
                    )
                )

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputMessage(agentSessionInputMessage)`.
             */
            fun addEvent(
                agentSessionInputMessage: AgentSessionInputParam.AgentSessionInputMessage
            ) =
                addEvent(
                    AgentSessionInputParam.ofAgentSessionInputMessage(agentSessionInputMessage)
                )

            /**
             * Alias for calling [addEvent] with the following:
             * ```java
             * AgentSessionInputParam.AgentSessionInputMessage.builder()
             *     .input(input)
             *     .build()
             * ```
             */
            fun addAgentSessionInputMessageEvent(input: List<AgentSessionInputMessageParam>) =
                addEvent(
                    AgentSessionInputParam.AgentSessionInputMessage.builder().input(input).build()
                )

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputCancel()`.
             */
            fun addEventAgentSessionInputCancel() =
                addEvent(AgentSessionInputParam.ofAgentSessionInputCancel())

            /**
             * Alias for calling [addEvent] with
             * `AgentSessionInputParam.ofAgentSessionInputToolResult(agentSessionInputToolResult)`.
             */
            fun addEvent(
                agentSessionInputToolResult: AgentSessionInputParam.AgentSessionInputToolResult
            ) =
                addEvent(
                    AgentSessionInputParam.ofAgentSessionInputToolResult(
                        agentSessionInputToolResult
                    )
                )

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
             * Initial input to submit when the session is created. A string is shorthand for a
             * single user message. Required when `environment.type` is `none`, or when `stream` is
             * `true` for an environment that is not `self_hosted`; optional for self-hosted and
             * non-streaming execution environments.
             */
            fun input(input: Input?) = input(JsonField.ofNullable(input))

            /** Alias for calling [Builder.input] with `input.orElse(null)`. */
            fun input(input: Optional<Input>) = input(input.getOrNull())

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

            /**
             * Alias for calling [input] with
             * `Input.ofAgentSessionInputMessageParams(agentSessionInputMessageParams)`.
             */
            fun inputOfAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ) = input(Input.ofAgentSessionInputMessageParams(agentSessionInputMessageParams))

            /**
             * Up to 16 string key-value pairs, with keys up to 64 and values up to 512 characters.
             * Omission or null defaults to an empty map.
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
             * Default prompt cache lifetime for turns in this session. Omit to use the model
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

            /** Action review mode. Omit to use none. */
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
             * Optional spending limit in USD cents. Omission or null creates an unlimited session.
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

            /** Options for the event stream. Only allowed when `stream` is `true`. */
            fun streamOptions(streamOptions: StreamOptions) =
                streamOptions(JsonField.of(streamOptions))

            /**
             * Sets [Builder.streamOptions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.streamOptions] with a well-typed [StreamOptions]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun streamOptions(streamOptions: JsonField<StreamOptions>) = apply {
                this.streamOptions = streamOptions
            }

            /** The IDs of vaults made available to the session. */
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
             *
             * The following fields are required:
             * ```java
             * .environment()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("environment", environment),
                    accessPrograms,
                    agent,
                    agentId,
                    (events ?: JsonMissing.of()).map { it.toImmutable() },
                    expiresAfter,
                    input,
                    metadata,
                    promptCacheOptions,
                    review,
                    spendControl,
                    streamOptions,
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

            environmentOrThrow().validate()
            accessPrograms().ifPresent { it.validate() }
            agent().ifPresent { it.validate() }
            agentId()
            events().ifPresent { it.forEach { it.validate() } }
            expiresAfter().ifPresent { it.validate() }
            input().ifPresent { it.validate() }
            metadata().ifPresent { it.validate() }
            promptCacheOptions().ifPresent { it.validate() }
            review().ifPresent { it.validate() }
            spendControl().ifPresent { it.validate() }
            streamOptions().ifPresent { it.validate() }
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
            (environment.asKnown().getOrNull()?.validity() ?: 0) +
                (accessPrograms.asKnown().getOrNull()?.validity() ?: 0) +
                (agent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (agentId.asKnown().isPresent) 1 else 0) +
                (events.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (expiresAfter.asKnown().getOrNull()?.validity() ?: 0) +
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (promptCacheOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (review.asKnown().getOrNull()?.validity() ?: 0) +
                (spendControl.asKnown().getOrNull()?.validity() ?: 0) +
                (streamOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (vaultIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                environment == other.environment &&
                accessPrograms == other.accessPrograms &&
                agent == other.agent &&
                agentId == other.agentId &&
                events == other.events &&
                expiresAfter == other.expiresAfter &&
                input == other.input &&
                metadata == other.metadata &&
                promptCacheOptions == other.promptCacheOptions &&
                review == other.review &&
                spendControl == other.spendControl &&
                streamOptions == other.streamOptions &&
                vaultIds == other.vaultIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                environment,
                accessPrograms,
                agent,
                agentId,
                events,
                expiresAfter,
                input,
                metadata,
                promptCacheOptions,
                review,
                spendControl,
                streamOptions,
                vaultIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{environment=$environment, accessPrograms=$accessPrograms, agent=$agent, agentId=$agentId, events=$events, expiresAfter=$expiresAfter, input=$input, metadata=$metadata, promptCacheOptions=$promptCacheOptions, review=$review, spendControl=$spendControl, streamOptions=$streamOptions, vaultIds=$vaultIds, additionalProperties=$additionalProperties}"
    }

    /** Cyber access program for all turns in this session. Omit to use the model default. */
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
         * Selects a cyber access program compatible with the model. Daybreak requires access to the
         * selected tier. Omit to use the model default. Returns empty if the JSON property is
         * missing or null.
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
             * Selects a cyber access program compatible with the model. Daybreak requires access to
             * the selected tier. Omit to use the model default.
             */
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
         * Selects a cyber access program compatible with the model. Daybreak requires access to the
         * selected tier. Omit to use the model default.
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

    /**
     * Agent configuration. With `agent_id`, supplied fields override the saved agent for this
     * session. Without `agent_id`, `model` is required.
     */
    class Agent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val compaction: JsonField<Compaction>,
        private val experimental: JsonField<Experimental>,
        private val instructions: JsonField<String>,
        private val model: JsonField<String>,
        private val multiAgent: JsonField<MultiAgentConfigParam>,
        private val reasoning: JsonField<AgentReasoningParam>,
        private val serviceTier: JsonField<ServiceTier>,
        private val text: JsonField<AgentTextParam>,
        private val tools: JsonField<List<AgentToolParam>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("compaction")
            @ExcludeMissing
            compaction: JsonField<Compaction> = JsonMissing.of(),
            @JsonProperty("experimental")
            @ExcludeMissing
            experimental: JsonField<Experimental> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("multi_agent")
            @ExcludeMissing
            multiAgent: JsonField<MultiAgentConfigParam> = JsonMissing.of(),
            @JsonProperty("reasoning")
            @ExcludeMissing
            reasoning: JsonField<AgentReasoningParam> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
            @JsonProperty("text")
            @ExcludeMissing
            text: JsonField<AgentTextParam> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<AgentToolParam>> = JsonMissing.of(),
        ) : this(
            compaction,
            experimental,
            instructions,
            model,
            multiAgent,
            reasoning,
            serviceTier,
            text,
            tools.map { it.toImmutable() },
            mutableMapOf(),
        )

        /**
         * Context compaction settings. Returns empty if the JSON property is missing or null.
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
         * Experimental settings to merge by key. Omitted settings keep their current values.
         * Returns empty if the JSON property is missing or null.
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
         * Additional instructions appended to the agent's default base instructions. Omit to leave
         * unchanged. Returns empty if the JSON property is missing or null.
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
         * The model to use for the agent. The requested model name is preserved. Returns empty if
         * the JSON property is missing or null.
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
         * Configuration for creating and coordinating subagents. Returns empty if the JSON property
         * is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun multiAgent(): java.util.Optional<MultiAgentConfigParam> =
            multiAgent.getOptional("multi_agent")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun multiAgentOrThrow(): MultiAgentConfigParam = multiAgent.getRequired("multi_agent")

        /**
         * Configuration for model reasoning. Omit to keep the current settings; pass `null` to
         * reset to the model's default effort. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun reasoning(): java.util.Optional<AgentReasoningParam> =
            reasoning.getOptional("reasoning")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun reasoningOrThrow(): AgentReasoningParam = reasoning.getRequired("reasoning")

        /**
         * The service tier used for model requests. Returns empty if the JSON property is missing
         * or null.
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
         * Configuration for text generated by the agent. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun text(): java.util.Optional<AgentTextParam> = text.getOptional("text")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun textOrThrow(): AgentTextParam = text.getRequired("text")

        /**
         * Tools available to the agent. Omit to inherit, or pass null to clear them. The resolved
         * tool list must fit within 8 MiB (8,388,608 bytes) of compact UTF-8 JSON. Returns empty if
         * the JSON property is missing or null.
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
        fun _multiAgent(): JsonField<MultiAgentConfigParam> = multiAgent

        /**
         * Returns the raw JSON value of [reasoning].
         *
         * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reasoning")
        @ExcludeMissing
        fun _reasoning(): JsonField<AgentReasoningParam> = reasoning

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
        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<AgentTextParam> = text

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
                "compaction" to this.compaction,
                "experimental" to this.experimental,
                "instructions" to this.instructions,
                "model" to this.model,
                "multi_agent" to this.multiAgent,
                "reasoning" to this.reasoning,
                "service_tier" to this.serviceTier,
                "text" to this.text,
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

            private var compaction: JsonField<Compaction> = JsonMissing.of()
            private var experimental: JsonField<Experimental> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var model: JsonField<String> = JsonMissing.of()
            private var multiAgent: JsonField<MultiAgentConfigParam> = JsonMissing.of()
            private var reasoning: JsonField<AgentReasoningParam> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var text: JsonField<AgentTextParam> = JsonMissing.of()
            private var tools: JsonField<MutableList<AgentToolParam>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agent: Agent) = apply {
                compaction = agent.compaction
                experimental = agent.experimental
                instructions = agent.instructions
                model = agent.model
                multiAgent = agent.multiAgent
                reasoning = agent.reasoning
                serviceTier = agent.serviceTier
                text = agent.text
                tools = agent.tools.map { it.toMutableList() }
                additionalProperties = agent.additionalProperties.toMutableMap()
            }

            /** Context compaction settings. */
            fun compaction(compaction: Compaction?) = compaction(JsonField.ofNullable(compaction))

            /** Alias for calling [Builder.compaction] with `compaction.orElse(null)`. */
            fun compaction(compaction: Optional<Compaction>) = compaction(compaction.getOrNull())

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

            /**
             * Experimental settings to merge by key. Omitted settings keep their current values.
             */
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

            /**
             * Additional instructions appended to the agent's default base instructions. Omit to
             * leave unchanged.
             */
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

            /** The model to use for the agent. The requested model name is preserved. */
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
            fun multiAgent(multiAgent: MultiAgentConfigParam?) =
                multiAgent(JsonField.ofNullable(multiAgent))

            /** Alias for calling [Builder.multiAgent] with `multiAgent.orElse(null)`. */
            fun multiAgent(multiAgent: Optional<MultiAgentConfigParam>) =
                multiAgent(multiAgent.getOrNull())

            /**
             * Sets [Builder.multiAgent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.multiAgent] with a well-typed
             * [MultiAgentConfigParam] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun multiAgent(multiAgent: JsonField<MultiAgentConfigParam>) = apply {
                this.multiAgent = multiAgent
            }

            /**
             * Configuration for model reasoning. Omit to keep the current settings; pass `null` to
             * reset to the model's default effort.
             */
            fun reasoning(reasoning: AgentReasoningParam?) =
                reasoning(JsonField.ofNullable(reasoning))

            /** Alias for calling [Builder.reasoning] with `reasoning.orElse(null)`. */
            fun reasoning(reasoning: Optional<AgentReasoningParam>) =
                reasoning(reasoning.getOrNull())

            /**
             * Sets [Builder.reasoning] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reasoning] with a well-typed [AgentReasoningParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun reasoning(reasoning: JsonField<AgentReasoningParam>) = apply {
                this.reasoning = reasoning
            }

            /** The service tier used for model requests. */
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

            /** Configuration for text generated by the agent. */
            fun text(text: AgentTextParam?) = text(JsonField.ofNullable(text))

            /** Alias for calling [Builder.text] with `text.orElse(null)`. */
            fun text(text: Optional<AgentTextParam>) = text(text.getOrNull())

            /**
             * Sets [Builder.text] to an arbitrary JSON value.
             *
             * You should usually call [Builder.text] with a well-typed [AgentTextParam] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun text(text: JsonField<AgentTextParam>) = apply { this.text = text }

            /**
             * Tools available to the agent. Omit to inherit, or pass null to clear them. The
             * resolved tool list must fit within 8 MiB (8,388,608 bytes) of compact UTF-8 JSON.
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
                    compaction,
                    experimental,
                    instructions,
                    model,
                    multiAgent,
                    reasoning,
                    serviceTier,
                    text,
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

            compaction().ifPresent { it.validate() }
            experimental().ifPresent { it.validate() }
            instructions()
            model()
            multiAgent().ifPresent { it.validate() }
            reasoning().ifPresent { it.validate() }
            serviceTier().ifPresent { it.validate() }
            text().ifPresent { it.validate() }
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
            (compaction.asKnown().getOrNull()?.validity() ?: 0) +
                (experimental.asKnown().getOrNull()?.validity() ?: 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (multiAgent.asKnown().getOrNull()?.validity() ?: 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (text.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /** Context compaction settings. */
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
             * Accepted for compatibility and ignored. Context compaction is always blocking.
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

                /** Returns a mutable builder for constructing an instance of [Compaction]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Compaction]. */
            class Builder internal constructor() {

                private var async: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(compaction: Compaction) = apply {
                    async = compaction.async
                    additionalProperties = compaction.additionalProperties.toMutableMap()
                }

                /**
                 * Accepted for compatibility and ignored. Context compaction is always blocking.
                 */
                fun async(async: Boolean?) = async(JsonField.ofNullable(async))

                /**
                 * Alias for [Builder.async].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun async(async: Boolean) = async(async as Boolean?)

                /** Alias for calling [Builder.async] with `async.orElse(null)`. */
                fun async(async: Optional<Boolean>) = async(async.getOrNull())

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
                 */
                fun build(): Compaction = Compaction(async, additionalProperties.toMutableMap())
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

                async()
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

        /** Experimental settings to merge by key. Omitted settings keep their current values. */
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
             * Whether to give the model periodic current-time reminders. Omit to keep the current
             * setting. Returns empty if the JSON property is missing or null.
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

                /** Returns a mutable builder for constructing an instance of [Experimental]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Experimental]. */
            class Builder internal constructor() {

                private var timeAwareness: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(experimental: Experimental) = apply {
                    timeAwareness = experimental.timeAwareness
                    additionalProperties = experimental.additionalProperties.toMutableMap()
                }

                /**
                 * Whether to give the model periodic current-time reminders. Omit to keep the
                 * current setting.
                 */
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
                 */
                fun build(): Experimental =
                    Experimental(timeAwareness, additionalProperties.toMutableMap())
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

                timeAwareness()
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

        /** The service tier used for model requests. */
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
                compaction == other.compaction &&
                experimental == other.experimental &&
                instructions == other.instructions &&
                model == other.model &&
                multiAgent == other.multiAgent &&
                reasoning == other.reasoning &&
                serviceTier == other.serviceTier &&
                text == other.text &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                compaction,
                experimental,
                instructions,
                model,
                multiAgent,
                reasoning,
                serviceTier,
                text,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Agent{compaction=$compaction, experimental=$experimental, instructions=$instructions, model=$model, multiAgent=$multiAgent, reasoning=$reasoning, serviceTier=$serviceTier, text=$text, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /**
     * Initial input to submit when the session is created. A string is shorthand for a single user
     * message. Required when `environment.type` is `none`, or when `stream` is `true` for an
     * environment that is not `self_hosted`; optional for self-hosted and non-streaming execution
     * environments.
     */
    @JsonDeserialize(using = Input.Deserializer::class)
    @JsonSerialize(using = Input.Serializer::class)
    class Input
    private constructor(
        private val string: String? = null,
        private val agentSessionInputMessageParams: List<AgentSessionInputMessageParam>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        /** A user message submitted to a session. */
        fun agentSessionInputMessageParams(): Optional<List<AgentSessionInputMessageParam>> =
            Optional.ofNullable(agentSessionInputMessageParams)

        fun isString(): Boolean = string != null

        fun isAgentSessionInputMessageParams(): Boolean = agentSessionInputMessageParams != null

        fun asString(): String = string.getOrThrow("string")

        /** A user message submitted to a session. */
        fun asAgentSessionInputMessageParams(): List<AgentSessionInputMessageParam> =
            agentSessionInputMessageParams.getOrThrow("agentSessionInputMessageParams")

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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                agentSessionInputMessageParams != null ->
                    visitor.visitAgentSessionInputMessageParams(agentSessionInputMessageParams)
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
        fun validate(): Input = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitString(string: String) {}

                    override fun visitAgentSessionInputMessageParams(
                        agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
                    ) {
                        agentSessionInputMessageParams.forEach { it.validate() }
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

                    override fun visitAgentSessionInputMessageParams(
                        agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
                    ) = agentSessionInputMessageParams.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Input &&
                string == other.string &&
                agentSessionInputMessageParams == other.agentSessionInputMessageParams &&
                (string != null || agentSessionInputMessageParams != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (string == null && agentSessionInputMessageParams == null) Objects.hash(_json)
            else Objects.hash(string, agentSessionInputMessageParams)

        override fun toString(): String =
            when {
                string != null -> "Input{string=$string}"
                agentSessionInputMessageParams != null ->
                    "Input{agentSessionInputMessageParams=$agentSessionInputMessageParams}"
                _json != null -> "Input{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Input")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Input(string = string)

            /** A user message submitted to a session. */
            @JvmStatic
            fun ofAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ) = Input(agentSessionInputMessageParams = agentSessionInputMessageParams.toImmutable())
        }

        /** An interface that defines how to map each variant of [Input] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T = unknown(JsonValue.from(string))

            /** A user message submitted to a session. */
            fun visitAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ): T = unknown(JsonValue.from(agentSessionInputMessageParams))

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
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<List<AgentSessionInputMessageParam>>(),
                                )
                                ?.let { Input(agentSessionInputMessageParams = it, _json = json) },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Input(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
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
                    value.agentSessionInputMessageParams != null ->
                        generator.writeObject(value.agentSessionInputMessageParams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Input")
                }
            }
        }
    }

    /**
     * Up to 16 string key-value pairs, with keys up to 64 and values up to 512 characters. Omission
     * or null defaults to an empty map.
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

    /** Default prompt cache lifetime for turns in this session. Omit to use the model default. */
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

    /** Action review mode. Omit to use none. */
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

    /** Optional spending limit in USD cents. Omission or null creates an unlimited session. */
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

    /** Options for the event stream. Only allowed when `stream` is `true`. */
    class StreamOptions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val includeObfuscation: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("include_obfuscation")
            @ExcludeMissing
            includeObfuscation: JsonField<Boolean> = JsonMissing.of()
        ) : this(includeObfuscation, mutableMapOf())

        /**
         * Whether to include obfuscation padding in events on this connection. Defaults to `true`.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun includeObfuscation(): java.util.Optional<Boolean> =
            includeObfuscation.getOptional("include_obfuscation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun includeObfuscationOrThrow(): Boolean =
            includeObfuscation.getRequired("include_obfuscation")

        /**
         * Returns the raw JSON value of [includeObfuscation].
         *
         * Unlike [includeObfuscation], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_obfuscation")
        @ExcludeMissing
        fun _includeObfuscation(): JsonField<Boolean> = includeObfuscation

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
                "include_obfuscation" to this.includeObfuscation,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [StreamOptions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [StreamOptions]. */
        class Builder internal constructor() {

            private var includeObfuscation: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(streamOptions: StreamOptions) = apply {
                includeObfuscation = streamOptions.includeObfuscation
                additionalProperties = streamOptions.additionalProperties.toMutableMap()
            }

            /**
             * Whether to include obfuscation padding in events on this connection. Defaults to
             * `true`.
             */
            fun includeObfuscation(includeObfuscation: Boolean) =
                includeObfuscation(JsonField.of(includeObfuscation))

            /**
             * Sets [Builder.includeObfuscation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeObfuscation] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeObfuscation(includeObfuscation: JsonField<Boolean>) = apply {
                this.includeObfuscation = includeObfuscation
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
             * Returns an immutable instance of [StreamOptions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): StreamOptions =
                StreamOptions(includeObfuscation, additionalProperties.toMutableMap())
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
        fun validate(): StreamOptions = apply {
            if (validated) {
                return@apply
            }

            includeObfuscation()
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
        internal fun validity(): Int = (if (includeObfuscation.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is StreamOptions &&
                includeObfuscation == other.includeObfuscation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(includeObfuscation, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "StreamOptions{includeObfuscation=$includeObfuscation, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SessionCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
