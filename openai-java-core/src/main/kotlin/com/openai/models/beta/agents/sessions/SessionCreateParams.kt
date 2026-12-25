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
import com.openai.models.beta.agents.HostedEnvironmentFileParam
import com.openai.models.beta.agents.HostedPluginParam
import com.openai.models.beta.agents.HostedSkillParam
import com.openai.models.beta.agents.InputContentParam
import com.openai.models.beta.agents.MultiAgentConfigParam
import com.openai.models.beta.agents.SetupCommandParam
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

    /** @see Body.environment */
    fun environment(): java.util.Optional<EnvironmentParam> = body.environment()

    /** @see Body.environmentOrThrow */
    fun environmentOrThrow(): EnvironmentParam = body.environmentOrThrow()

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
     * Returns the raw JSON value of [environment].
     *
     * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _environment(): JsonField<EnvironmentParam> = body._environment()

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

        @JvmStatic fun none(): SessionCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SessionCreateParams]. */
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
         * - [accessPrograms]
         * - [agent]
         * - [agentId]
         * - [environment]
         * - [events]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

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
         * Pass an inline agent with a model, overrides alongside `agent_id`, or an edited agent
         * returned by GET. Changes apply only to this session.
         */
        fun agent(agent: Agent) = apply { body.agent(agent) }

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { body.agent(agent) }

        /**
         * The ID of an agent saved in your project or published by OpenAI. Omit `agent` to use its
         * settings unchanged.
         */
        fun agentId(agentId: String) = apply { body.agentId(agentId) }

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agentId(agentId: JsonField<String>) = apply { body.agentId(agentId) }

        /**
         * An execution environment or template for this session. Omit to use the agent's default
         * environment. When overriding that default inline with the same type, omitted or null
         * fields keep their saved values. Each supplied value replaces the whole field. Supply at
         * most one of `environment` and `agent.default_environment`.
         */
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
         * `Input.ofCreateSessionItemParams(createSessionItemParams)`.
         */
        fun inputOfCreateSessionItemParams(
            createSessionItemParams: List<Input.CreateSessionItemParam>
        ) = apply { body.inputOfCreateSessionItemParams(createSessionItemParams) }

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
        private val accessPrograms: JsonField<AccessPrograms>,
        private val agent: JsonField<Agent>,
        private val agentId: JsonField<String>,
        private val environment: JsonField<EnvironmentParam>,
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
            @JsonProperty("access_programs")
            @ExcludeMissing
            accessPrograms: JsonField<AccessPrograms> = JsonMissing.of(),
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("environment")
            @ExcludeMissing
            environment: JsonField<EnvironmentParam> = JsonMissing.of(),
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
            accessPrograms,
            agent,
            agentId,
            environment,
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
         * Pass an inline agent with a model, overrides alongside `agent_id`, or an edited agent
         * returned by GET. Changes apply only to this session. Returns empty if the JSON property
         * is missing or null.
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
         * The ID of an agent saved in your project or published by OpenAI. Omit `agent` to use its
         * settings unchanged. Returns empty if the JSON property is missing or null.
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
         * An execution environment or template for this session. Omit to use the agent's default
         * environment. When overriding that default inline with the same type, omitted or null
         * fields keep their saved values. Each supplied value replaces the whole field. Supply at
         * most one of `environment` and `agent.default_environment`. Returns empty if the JSON
         * property is missing or null.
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
         * Returns the raw JSON value of [environment].
         *
         * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("environment")
        @ExcludeMissing
        fun _environment(): JsonField<EnvironmentParam> = environment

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
                "access_programs" to this.accessPrograms,
                "agent" to this.agent,
                "agent_id" to this.agentId,
                "environment" to this.environment,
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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var accessPrograms: JsonField<AccessPrograms> = JsonMissing.of()
            private var agent: JsonField<Agent> = JsonMissing.of()
            private var agentId: JsonField<String> = JsonMissing.of()
            private var environment: JsonField<EnvironmentParam> = JsonMissing.of()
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
                accessPrograms = body.accessPrograms
                agent = body.agent
                agentId = body.agentId
                environment = body.environment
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
             * Pass an inline agent with a model, overrides alongside `agent_id`, or an edited agent
             * returned by GET. Changes apply only to this session.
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
             * The ID of an agent saved in your project or published by OpenAI. Omit `agent` to use
             * its settings unchanged.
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
             * An execution environment or template for this session. Omit to use the agent's
             * default environment. When overriding that default inline with the same type, omitted
             * or null fields keep their saved values. Each supplied value replaces the whole field.
             * Supply at most one of `environment` and `agent.default_environment`.
             */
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
             * `Input.ofCreateSessionItemParams(createSessionItemParams)`.
             */
            fun inputOfCreateSessionItemParams(
                createSessionItemParams: List<Input.CreateSessionItemParam>
            ) = input(Input.ofCreateSessionItemParams(createSessionItemParams))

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
             */
            fun build(): Body =
                Body(
                    accessPrograms,
                    agent,
                    agentId,
                    environment,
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

            accessPrograms().ifPresent { it.validate() }
            agent().ifPresent { it.validate() }
            agentId()
            environment().ifPresent { it.validate() }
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
            (accessPrograms.asKnown().getOrNull()?.validity() ?: 0) +
                (agent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (agentId.asKnown().isPresent) 1 else 0) +
                (environment.asKnown().getOrNull()?.validity() ?: 0) +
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
                accessPrograms == other.accessPrograms &&
                agent == other.agent &&
                agentId == other.agentId &&
                environment == other.environment &&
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
                accessPrograms,
                agent,
                agentId,
                environment,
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
            "Body{accessPrograms=$accessPrograms, agent=$agent, agentId=$agentId, environment=$environment, events=$events, expiresAfter=$expiresAfter, input=$input, metadata=$metadata, promptCacheOptions=$promptCacheOptions, review=$review, spendControl=$spendControl, streamOptions=$streamOptions, vaultIds=$vaultIds, additionalProperties=$additionalProperties}"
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
     * Pass an inline agent with a model, overrides alongside `agent_id`, or an edited agent
     * returned by GET. Changes apply only to this session.
     */
    class Agent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val compaction: JsonField<Compaction>,
        private val createdAt: JsonField<Long>,
        private val defaultEnvironment: JsonField<DefaultEnvironment>,
        private val experimental: JsonField<Experimental>,
        private val instructions: JsonField<String>,
        private val metadata: JsonField<Metadata>,
        private val model: JsonField<String>,
        private val multiAgent: JsonField<MultiAgentConfigParam>,
        private val name: JsonField<String>,
        private val object_: JsonField<Object>,
        private val reasoning: JsonField<AgentReasoningParam>,
        private val serviceTier: JsonField<ServiceTier>,
        private val text: JsonField<AgentTextParam>,
        private val tools: JsonField<List<AgentToolParam>>,
        private val updatedAt: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("compaction")
            @ExcludeMissing
            compaction: JsonField<Compaction> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("default_environment")
            @ExcludeMissing
            defaultEnvironment: JsonField<DefaultEnvironment> = JsonMissing.of(),
            @JsonProperty("experimental")
            @ExcludeMissing
            experimental: JsonField<Experimental> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("multi_agent")
            @ExcludeMissing
            multiAgent: JsonField<MultiAgentConfigParam> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonField<Object> = JsonMissing.of(),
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
            @JsonProperty("updated_at")
            @ExcludeMissing
            updatedAt: JsonField<Long> = JsonMissing.of(),
        ) : this(
            id,
            compaction,
            createdAt,
            defaultEnvironment,
            experimental,
            instructions,
            metadata,
            model,
            multiAgent,
            name,
            object_,
            reasoning,
            serviceTier,
            text,
            tools.map { it.toImmutable() },
            updatedAt,
            mutableMapOf(),
        )

        /**
         * The ID returned by GET. Include `object` and omit `agent_id` when using this form.
         * Returns empty if the JSON property is missing or null.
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
         * Ignored when passing an agent returned by GET. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

        /**
         * Settings for this session. Omit or pass null to use the agent's defaults. With the same
         * environment type, omitted or null fields keep their saved values. Each supplied value
         * replaces the whole field, including all packages or all environment variables. Changing
         * the type replaces the whole environment. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun defaultEnvironment(): java.util.Optional<DefaultEnvironment> =
            defaultEnvironment.getOptional("default_environment")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun defaultEnvironmentOrThrow(): DefaultEnvironment =
            defaultEnvironment.getRequired("default_environment")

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
         * Agent metadata is ignored. Pass session metadata at the top level. Returns empty if the
         * JSON property is missing or null.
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
         * Ignored when passing an agent returned by GET. Returns empty if the JSON property is
         * missing or null.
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
         * Always `agent` when passing an agent returned by GET. Returns empty if the JSON property
         * is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun object_(): java.util.Optional<JsonValue> {
            val raw = JsonValue.from(object_)
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent")) ->
                    throw OpenAIInvalidDataException("`object` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun object_OrThrow(): JsonValue =
            object_().orElseGet { JsonValue.from(object_).getRequired("object") }

        @JsonProperty("object")
        @ExcludeMissing
        fun _object_(): JsonField<JsonValue> = JsonValue.from(object_)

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
         * Ignored when passing an agent returned by GET. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun updatedAt(): java.util.Optional<Long> = updatedAt.getOptional("updated_at")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun updatedAtOrThrow(): Long = updatedAt.getRequired("updated_at")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [compaction].
         *
         * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("compaction")
        @ExcludeMissing
        fun _compaction(): JsonField<Compaction> = compaction

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

        /**
         * Returns the raw JSON value of [defaultEnvironment].
         *
         * Unlike [defaultEnvironment], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("default_environment")
        @ExcludeMissing
        fun _defaultEnvironment(): JsonField<DefaultEnvironment> = defaultEnvironment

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
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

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

        /**
         * Returns the raw JSON value of [updatedAt].
         *
         * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<Long> = updatedAt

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
                "compaction" to this.compaction,
                "created_at" to this.createdAt,
                "default_environment" to this.defaultEnvironment,
                "experimental" to this.experimental,
                "instructions" to this.instructions,
                "metadata" to this.metadata,
                "model" to this.model,
                "multi_agent" to this.multiAgent,
                "name" to this.name,
                "object" to this.object_,
                "reasoning" to this.reasoning,
                "service_tier" to this.serviceTier,
                "text" to this.text,
                "tools" to this.tools,
                "updated_at" to this.updatedAt,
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

            private var id: JsonField<String> = JsonMissing.of()
            private var compaction: JsonField<Compaction> = JsonMissing.of()
            private var createdAt: JsonField<Long> = JsonMissing.of()
            private var defaultEnvironment: JsonField<DefaultEnvironment> = JsonMissing.of()
            private var experimental: JsonField<Experimental> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var model: JsonField<String> = JsonMissing.of()
            private var multiAgent: JsonField<MultiAgentConfigParam> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var object_: JsonField<Object> = JsonMissing.of()
            private var reasoning: JsonField<AgentReasoningParam> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var text: JsonField<AgentTextParam> = JsonMissing.of()
            private var tools: JsonField<MutableList<AgentToolParam>>? = null
            private var updatedAt: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agent: Agent) = apply {
                id = agent.id
                compaction = agent.compaction
                createdAt = agent.createdAt
                defaultEnvironment = agent.defaultEnvironment
                experimental = agent.experimental
                instructions = agent.instructions
                metadata = agent.metadata
                model = agent.model
                multiAgent = agent.multiAgent
                name = agent.name
                object_ = agent.object_
                reasoning = agent.reasoning
                serviceTier = agent.serviceTier
                text = agent.text
                tools = agent.tools.map { it.toMutableList() }
                updatedAt = agent.updatedAt
                additionalProperties = agent.additionalProperties.toMutableMap()
            }

            /**
             * The ID returned by GET. Include `object` and omit `agent_id` when using this form.
             */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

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

            /** Ignored when passing an agent returned by GET. */
            fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

            /**
             * Settings for this session. Omit or pass null to use the agent's defaults. With the
             * same environment type, omitted or null fields keep their saved values. Each supplied
             * value replaces the whole field, including all packages or all environment variables.
             * Changing the type replaces the whole environment.
             */
            fun defaultEnvironment(defaultEnvironment: DefaultEnvironment?) =
                defaultEnvironment(JsonField.ofNullable(defaultEnvironment))

            /**
             * Alias for calling [Builder.defaultEnvironment] with
             * `defaultEnvironment.orElse(null)`.
             */
            fun defaultEnvironment(defaultEnvironment: Optional<DefaultEnvironment>) =
                defaultEnvironment(defaultEnvironment.getOrNull())

            /**
             * Sets [Builder.defaultEnvironment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultEnvironment] with a well-typed
             * [DefaultEnvironment] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun defaultEnvironment(defaultEnvironment: JsonField<DefaultEnvironment>) = apply {
                this.defaultEnvironment = defaultEnvironment
            }

            /** Alias for calling [defaultEnvironment] with `DefaultEnvironment.ofNone()`. */
            fun defaultEnvironmentNone() = defaultEnvironment(DefaultEnvironment.ofNone())

            /**
             * Alias for calling [defaultEnvironment] with
             * `DefaultEnvironment.ofOpenAIHosted(openaiHosted)`.
             */
            fun defaultEnvironment(openaiHosted: DefaultEnvironment.OpenAIHosted) =
                defaultEnvironment(DefaultEnvironment.ofOpenAIHosted(openaiHosted))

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

            /** Agent metadata is ignored. Pass session metadata at the top level. */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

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

            /** Ignored when passing an agent returned by GET. */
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

            /** Always `agent` when passing an agent returned by GET. */
            fun object_(object_: Object) = object_(JsonField.of(object_))

            /**
             * Sets [Builder.object_] to an arbitrary JSON value.
             *
             * You should usually call [Builder.object_] with a well-typed [Object] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun object_(object_: JsonField<Object>) = apply { this.object_ = object_ }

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

            /** Ignored when passing an agent returned by GET. */
            fun updatedAt(updatedAt: Long) = updatedAt(JsonField.of(updatedAt))

            /**
             * Sets [Builder.updatedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.updatedAt] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun updatedAt(updatedAt: JsonField<Long>) = apply { this.updatedAt = updatedAt }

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
                    id,
                    compaction,
                    createdAt,
                    defaultEnvironment,
                    experimental,
                    instructions,
                    metadata,
                    model,
                    multiAgent,
                    name,
                    object_,
                    reasoning,
                    serviceTier,
                    text,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    updatedAt,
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

            id()
            compaction().ifPresent { it.validate() }
            createdAt()
            defaultEnvironment().ifPresent { it.validate() }
            experimental().ifPresent { it.validate() }
            instructions()
            metadata().ifPresent { it.validate() }
            model()
            multiAgent().ifPresent { it.validate() }
            name()
            object_()
            reasoning().ifPresent { it.validate() }
            serviceTier().ifPresent { it.validate() }
            text().ifPresent { it.validate() }
            tools().ifPresent { it.forEach { it.validate() } }
            updatedAt()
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
                (compaction.asKnown().getOrNull()?.validity() ?: 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (defaultEnvironment.asKnown().getOrNull()?.validity() ?: 0) +
                (experimental.asKnown().getOrNull()?.validity() ?: 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (multiAgent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (object_.asKnown().getOrNull()?.validity() ?: 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (text.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (updatedAt.asKnown().isPresent) 1 else 0)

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

        /**
         * Settings for this session. Omit or pass null to use the agent's defaults. With the same
         * environment type, omitted or null fields keep their saved values. Each supplied value
         * replaces the whole field, including all packages or all environment variables. Changing
         * the type replaces the whole environment.
         */
        @JsonDeserialize(using = DefaultEnvironment.Deserializer::class)
        @JsonSerialize(using = DefaultEnvironment.Serializer::class)
        class DefaultEnvironment
        private constructor(
            private val none: JsonValue? = null,
            private val openaiHosted: OpenAIHosted? = null,
            private val _json: JsonValue? = null,
        ) {

            /** Run without a sandbox. */
            fun none(): Optional<JsonValue> = Optional.ofNullable(none)

            /** Provision a new OpenAI-hosted sandbox for each session. */
            fun openaiHosted(): Optional<OpenAIHosted> = Optional.ofNullable(openaiHosted)

            fun isNone(): Boolean = none != null

            fun isOpenAIHosted(): Boolean = openaiHosted != null

            /** Run without a sandbox. */
            fun asNone(): JsonValue = none.getOrThrow("none")

            /** Provision a new OpenAI-hosted sandbox for each session. */
            fun asOpenAIHosted(): OpenAIHosted = openaiHosted.getOrThrow("openaiHosted")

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
             * Optional<String> result = defaultEnvironment.accept(new DefaultEnvironment.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitNone(JsonValue none) {
             *         return Optional.of(none.toString());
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
                    none != null -> visitor.visitNone(none)
                    openaiHosted != null -> visitor.visitOpenAIHosted(openaiHosted)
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
            fun validate(): DefaultEnvironment = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitNone(none: JsonValue) {
                            none.let {
                                if (it != JsonValue.from(mapOf("type" to "none"))) {
                                    throw OpenAIInvalidDataException(
                                        "'none' is invalid, received $it"
                                    )
                                }
                            }
                        }

                        override fun visitOpenAIHosted(openaiHosted: OpenAIHosted) {
                            openaiHosted.validate()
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
                        override fun visitNone(none: JsonValue) =
                            none.let { if (it == JsonValue.from(mapOf("type" to "none"))) 1 else 0 }

                        override fun visitOpenAIHosted(openaiHosted: OpenAIHosted) =
                            openaiHosted.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DefaultEnvironment &&
                    none == other.none &&
                    openaiHosted == other.openaiHosted &&
                    (none != null || openaiHosted != null || _json == other._json)
            }

            override fun hashCode(): Int =
                if (none == null && openaiHosted == null) Objects.hash(_json)
                else Objects.hash(none, openaiHosted)

            override fun toString(): String =
                when {
                    none != null -> "DefaultEnvironment{none=$none}"
                    openaiHosted != null -> "DefaultEnvironment{openaiHosted=$openaiHosted}"
                    _json != null -> "DefaultEnvironment{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid DefaultEnvironment")
                }

            companion object {

                /** Run without a sandbox. */
                @JvmStatic
                fun ofNone() = DefaultEnvironment(none = JsonValue.from(mapOf("type" to "none")))

                /** Provision a new OpenAI-hosted sandbox for each session. */
                @JvmStatic
                fun ofOpenAIHosted(openaiHosted: OpenAIHosted) =
                    DefaultEnvironment(openaiHosted = openaiHosted)
            }

            /**
             * An interface that defines how to map each variant of [DefaultEnvironment] to a value
             * of type [T].
             */
            interface Visitor<out T> {

                /** Run without a sandbox. */
                fun visitNone(none: JsonValue): T = unknown(JsonValue.from(none))

                /** Provision a new OpenAI-hosted sandbox for each session. */
                fun visitOpenAIHosted(openaiHosted: OpenAIHosted): T =
                    unknown(JsonValue.from(openaiHosted))

                /**
                 * Maps an unknown variant of [DefaultEnvironment] to a value of type [T].
                 *
                 * An instance of [DefaultEnvironment] can contain an unknown variant if it was
                 * deserialized from data that doesn't match any known variant. For example, if the
                 * SDK is on an older version than the API, then the API may respond with new
                 * variants that the SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown DefaultEnvironment")
                }
            }

            internal class Deserializer :
                BaseDeserializer<DefaultEnvironment>(DefaultEnvironment::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): DefaultEnvironment {
                    val json = JsonValue.fromJsonNode(node)
                    val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                    when (type) {
                        "none" -> {
                            return tryDeserialize(node, JsonValue::class.javaObjectType)
                                ?.let { DefaultEnvironment(none = it, _json = json) }
                                ?.takeIf { it.isValid() } ?: DefaultEnvironment(_json = json)
                        }
                        "openai_hosted" -> {
                            return tryDeserialize(node, OpenAIHosted::class.javaObjectType)?.let {
                                DefaultEnvironment(openaiHosted = it, _json = json)
                            } ?: DefaultEnvironment(_json = json)
                        }
                    }

                    return DefaultEnvironment(_json = json)
                }
            }

            internal class Serializer :
                BaseSerializer<DefaultEnvironment>(DefaultEnvironment::class) {

                override fun serialize(
                    value: DefaultEnvironment,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.none != null -> generator.writeObject(value.none)
                        value.openaiHosted != null -> generator.writeObject(value.openaiHosted)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid DefaultEnvironment")
                    }
                }
            }

            /** Provision a new OpenAI-hosted sandbox for each session. */
            class OpenAIHosted
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonValue,
                private val capabilityDirectories: JsonField<List<String>>,
                private val containerSize: JsonField<ContainerSize>,
                private val desktop: JsonField<Desktop>,
                private val env: JsonField<Env>,
                private val files: JsonField<List<HostedEnvironmentFileParam>>,
                private val network: JsonField<Network>,
                private val packages: JsonField<Packages>,
                private val plugins: JsonField<List<HostedPluginParam>>,
                private val setupCommands: JsonField<List<SetupCommandParam>>,
                private val skills: JsonField<List<HostedSkillParam>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                    @JsonProperty("capability_directories")
                    @ExcludeMissing
                    capabilityDirectories: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("container_size")
                    @ExcludeMissing
                    containerSize: JsonField<ContainerSize> = JsonMissing.of(),
                    @JsonProperty("desktop")
                    @ExcludeMissing
                    desktop: JsonField<Desktop> = JsonMissing.of(),
                    @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
                    @JsonProperty("files")
                    @ExcludeMissing
                    files: JsonField<List<HostedEnvironmentFileParam>> = JsonMissing.of(),
                    @JsonProperty("network")
                    @ExcludeMissing
                    network: JsonField<Network> = JsonMissing.of(),
                    @JsonProperty("packages")
                    @ExcludeMissing
                    packages: JsonField<Packages> = JsonMissing.of(),
                    @JsonProperty("plugins")
                    @ExcludeMissing
                    plugins: JsonField<List<HostedPluginParam>> = JsonMissing.of(),
                    @JsonProperty("setup_commands")
                    @ExcludeMissing
                    setupCommands: JsonField<List<SetupCommandParam>> = JsonMissing.of(),
                    @JsonProperty("skills")
                    @ExcludeMissing
                    skills: JsonField<List<HostedSkillParam>> = JsonMissing.of(),
                ) : this(
                    type,
                    capabilityDirectories.map { it.toImmutable() },
                    containerSize,
                    desktop,
                    env,
                    files.map { it.toImmutable() },
                    network,
                    packages,
                    plugins.map { it.toImmutable() },
                    setupCommands.map { it.toImmutable() },
                    skills.map { it.toImmutable() },
                    mutableMapOf(),
                )

                /**
                 * The type of the object. Always `openai_hosted`. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = type
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("openai_hosted")) ->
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
                 * Directories that contain capabilities exposed to the agent. Defaults to an empty
                 * list. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun capabilityDirectories(): java.util.Optional<List<String>> =
                    capabilityDirectories.getOptional("capability_directories")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun capabilityDirectoriesOrThrow(): List<String> =
                    capabilityDirectories.getRequired("capability_directories")

                /**
                 * The container size. Omit or pass null to inherit the saved size or use the
                 * project default. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun containerSize(): java.util.Optional<ContainerSize> =
                    containerSize.getOptional("container_size")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun containerSizeOrThrow(): ContainerSize =
                    containerSize.getRequired("container_size")

                /**
                 * Desktop provisioning. Omission or null inherits the template setting, or defaults
                 * to disabled. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun desktop(): java.util.Optional<Desktop> = desktop.getOptional("desktop")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun desktopOrThrow(): Desktop = desktop.getRequired("desktop")

                /**
                 * Environment variables made available to the agent. Returns empty if the JSON
                 * property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun env(): java.util.Optional<Env> = env.getOptional("env")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun envOrThrow(): Env = env.getRequired("env")

                /**
                 * Files available before the agent starts. Defaults to an empty list. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun files(): java.util.Optional<List<HostedEnvironmentFileParam>> =
                    files.getOptional("files")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun filesOrThrow(): List<HostedEnvironmentFileParam> = files.getRequired("files")

                /**
                 * Network access policy for the environment. If omitted, the API version determines
                 * whether network access is enabled or disabled. Returns empty if the JSON property
                 * is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun network(): java.util.Optional<Network> = network.getOptional("network")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun networkOrThrow(): Network = network.getRequired("network")

                /**
                 * Packages to install in the environment. Defaults to empty package lists. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun packages(): java.util.Optional<Packages> = packages.getOptional("packages")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun packagesOrThrow(): Packages = packages.getRequired("packages")

                /**
                 * Plugins provided as inline ZIP archives. Defaults to an empty list. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun plugins(): java.util.Optional<List<HostedPluginParam>> =
                    plugins.getOptional("plugins")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun pluginsOrThrow(): List<HostedPluginParam> = plugins.getRequired("plugins")

                /**
                 * Ordered, confidential setup commands. Command bodies are never returned. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun setupCommands(): java.util.Optional<List<SetupCommandParam>> =
                    setupCommands.getOptional("setup_commands")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun setupCommandsOrThrow(): List<SetupCommandParam> =
                    setupCommands.getRequired("setup_commands")

                /**
                 * Skills referenced by ID or provided as inline ZIP archives. Defaults to an empty
                 * list. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun skills(): java.util.Optional<List<HostedSkillParam>> =
                    skills.getOptional("skills")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun skillsOrThrow(): List<HostedSkillParam> = skills.getRequired("skills")

                /**
                 * Returns the raw JSON value of [capabilityDirectories].
                 *
                 * Unlike [capabilityDirectories], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("capability_directories")
                @ExcludeMissing
                fun _capabilityDirectories(): JsonField<List<String>> = capabilityDirectories

                /**
                 * Returns the raw JSON value of [containerSize].
                 *
                 * Unlike [containerSize], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("container_size")
                @ExcludeMissing
                fun _containerSize(): JsonField<ContainerSize> = containerSize

                /**
                 * Returns the raw JSON value of [desktop].
                 *
                 * Unlike [desktop], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("desktop")
                @ExcludeMissing
                fun _desktop(): JsonField<Desktop> = desktop

                /**
                 * Returns the raw JSON value of [env].
                 *
                 * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("env") @ExcludeMissing fun _env(): JsonField<Env> = env

                /**
                 * Returns the raw JSON value of [files].
                 *
                 * Unlike [files], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("files")
                @ExcludeMissing
                fun _files(): JsonField<List<HostedEnvironmentFileParam>> = files

                /**
                 * Returns the raw JSON value of [network].
                 *
                 * Unlike [network], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("network")
                @ExcludeMissing
                fun _network(): JsonField<Network> = network

                /**
                 * Returns the raw JSON value of [packages].
                 *
                 * Unlike [packages], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("packages")
                @ExcludeMissing
                fun _packages(): JsonField<Packages> = packages

                /**
                 * Returns the raw JSON value of [plugins].
                 *
                 * Unlike [plugins], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("plugins")
                @ExcludeMissing
                fun _plugins(): JsonField<List<HostedPluginParam>> = plugins

                /**
                 * Returns the raw JSON value of [setupCommands].
                 *
                 * Unlike [setupCommands], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("setup_commands")
                @ExcludeMissing
                fun _setupCommands(): JsonField<List<SetupCommandParam>> = setupCommands

                /**
                 * Returns the raw JSON value of [skills].
                 *
                 * Unlike [skills], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("skills")
                @ExcludeMissing
                fun _skills(): JsonField<List<HostedSkillParam>> = skills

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
                        "type" to this.type,
                        "capability_directories" to this.capabilityDirectories,
                        "container_size" to this.containerSize,
                        "desktop" to this.desktop,
                        "env" to this.env,
                        "files" to this.files,
                        "network" to this.network,
                        "packages" to this.packages,
                        "plugins" to this.plugins,
                        "setup_commands" to this.setupCommands,
                        "skills" to this.skills,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [OpenAIHosted]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OpenAIHosted]. */
                class Builder internal constructor() {

                    private var type: JsonValue = JsonValue.from("openai_hosted")
                    private var capabilityDirectories: JsonField<MutableList<String>>? = null
                    private var containerSize: JsonField<ContainerSize> = JsonMissing.of()
                    private var desktop: JsonField<Desktop> = JsonMissing.of()
                    private var env: JsonField<Env> = JsonMissing.of()
                    private var files: JsonField<MutableList<HostedEnvironmentFileParam>>? = null
                    private var network: JsonField<Network> = JsonMissing.of()
                    private var packages: JsonField<Packages> = JsonMissing.of()
                    private var plugins: JsonField<MutableList<HostedPluginParam>>? = null
                    private var setupCommands: JsonField<MutableList<SetupCommandParam>>? = null
                    private var skills: JsonField<MutableList<HostedSkillParam>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(openaiHosted: OpenAIHosted) = apply {
                        type = openaiHosted.type
                        capabilityDirectories =
                            openaiHosted.capabilityDirectories.map { it.toMutableList() }
                        containerSize = openaiHosted.containerSize
                        desktop = openaiHosted.desktop
                        env = openaiHosted.env
                        files = openaiHosted.files.map { it.toMutableList() }
                        network = openaiHosted.network
                        packages = openaiHosted.packages
                        plugins = openaiHosted.plugins.map { it.toMutableList() }
                        setupCommands = openaiHosted.setupCommands.map { it.toMutableList() }
                        skills = openaiHosted.skills.map { it.toMutableList() }
                        additionalProperties = openaiHosted.additionalProperties.toMutableMap()
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("openai_hosted")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun type(type: JsonValue) = apply { this.type = type }

                    /**
                     * Directories that contain capabilities exposed to the agent. Defaults to an
                     * empty list.
                     */
                    fun capabilityDirectories(capabilityDirectories: List<String>?) =
                        capabilityDirectories(JsonField.ofNullable(capabilityDirectories))

                    /**
                     * Alias for calling [Builder.capabilityDirectories] with
                     * `capabilityDirectories.orElse(null)`.
                     */
                    fun capabilityDirectories(capabilityDirectories: Optional<List<String>>) =
                        capabilityDirectories(capabilityDirectories.getOrNull())

                    /**
                     * Sets [Builder.capabilityDirectories] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.capabilityDirectories] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun capabilityDirectories(capabilityDirectories: JsonField<List<String>>) =
                        apply {
                            this.capabilityDirectories =
                                capabilityDirectories.map { it.toMutableList() }
                        }

                    /**
                     * Adds a single [String] to [capabilityDirectories].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addCapabilityDirectory(capabilityDirectory: String) = apply {
                        capabilityDirectories =
                            (capabilityDirectories?.takeUnless { it.isMissing() }
                                    ?: JsonField.of(mutableListOf()))
                                .also {
                                    checkKnown("capabilityDirectories", it).add(capabilityDirectory)
                                }
                    }

                    /**
                     * The container size. Omit or pass null to inherit the saved size or use the
                     * project default.
                     */
                    fun containerSize(containerSize: ContainerSize?) =
                        containerSize(JsonField.ofNullable(containerSize))

                    /**
                     * Alias for calling [Builder.containerSize] with `containerSize.orElse(null)`.
                     */
                    fun containerSize(containerSize: Optional<ContainerSize>) =
                        containerSize(containerSize.getOrNull())

                    /**
                     * Sets [Builder.containerSize] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.containerSize] with a well-typed
                     * [ContainerSize] value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun containerSize(containerSize: JsonField<ContainerSize>) = apply {
                        this.containerSize = containerSize
                    }

                    /**
                     * Desktop provisioning. Omission or null inherits the template setting, or
                     * defaults to disabled.
                     */
                    fun desktop(desktop: Desktop?) = desktop(JsonField.ofNullable(desktop))

                    /** Alias for calling [Builder.desktop] with `desktop.orElse(null)`. */
                    fun desktop(desktop: Optional<Desktop>) = desktop(desktop.getOrNull())

                    /**
                     * Sets [Builder.desktop] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.desktop] with a well-typed [Desktop] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun desktop(desktop: JsonField<Desktop>) = apply { this.desktop = desktop }

                    /** Environment variables made available to the agent. */
                    fun env(env: Env?) = env(JsonField.ofNullable(env))

                    /** Alias for calling [Builder.env] with `env.orElse(null)`. */
                    fun env(env: Optional<Env>) = env(env.getOrNull())

                    /**
                     * Sets [Builder.env] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.env] with a well-typed [Env] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun env(env: JsonField<Env>) = apply { this.env = env }

                    /** Files available before the agent starts. Defaults to an empty list. */
                    fun files(files: List<HostedEnvironmentFileParam>?) =
                        files(JsonField.ofNullable(files))

                    /** Alias for calling [Builder.files] with `files.orElse(null)`. */
                    fun files(files: Optional<List<HostedEnvironmentFileParam>>) =
                        files(files.getOrNull())

                    /**
                     * Sets [Builder.files] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.files] with a well-typed
                     * `List<HostedEnvironmentFileParam>` value instead. This method is primarily
                     * for setting the field to an undocumented or not yet supported value.
                     */
                    fun files(files: JsonField<List<HostedEnvironmentFileParam>>) = apply {
                        this.files = files.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [HostedEnvironmentFileParam] to [files].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addFile(file: HostedEnvironmentFileParam) = apply {
                        files =
                            (files?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                                .also { checkKnown("files", it).add(file) }
                    }

                    /**
                     * Alias for calling [addFile] with
                     * `HostedEnvironmentFileParam.ofFileId(fileId)`.
                     */
                    fun addFile(fileId: HostedEnvironmentFileParam.FileId) =
                        addFile(HostedEnvironmentFileParam.ofFileId(fileId))

                    /**
                     * Alias for calling [addFile] with
                     * `HostedEnvironmentFileParam.ofInline(inline)`.
                     */
                    fun addFile(inline: HostedEnvironmentFileParam.Inline) =
                        addFile(HostedEnvironmentFileParam.ofInline(inline))

                    /**
                     * Network access policy for the environment. If omitted, the API version
                     * determines whether network access is enabled or disabled.
                     */
                    fun network(network: Network?) = network(JsonField.ofNullable(network))

                    /** Alias for calling [Builder.network] with `network.orElse(null)`. */
                    fun network(network: Optional<Network>) = network(network.getOrNull())

                    /**
                     * Sets [Builder.network] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.network] with a well-typed [Network] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun network(network: JsonField<Network>) = apply { this.network = network }

                    /** Packages to install in the environment. Defaults to empty package lists. */
                    fun packages(packages: Packages?) = packages(JsonField.ofNullable(packages))

                    /** Alias for calling [Builder.packages] with `packages.orElse(null)`. */
                    fun packages(packages: Optional<Packages>) = packages(packages.getOrNull())

                    /**
                     * Sets [Builder.packages] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.packages] with a well-typed [Packages] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun packages(packages: JsonField<Packages>) = apply { this.packages = packages }

                    /** Plugins provided as inline ZIP archives. Defaults to an empty list. */
                    fun plugins(plugins: List<HostedPluginParam>?) =
                        plugins(JsonField.ofNullable(plugins))

                    /** Alias for calling [Builder.plugins] with `plugins.orElse(null)`. */
                    fun plugins(plugins: Optional<List<HostedPluginParam>>) =
                        plugins(plugins.getOrNull())

                    /**
                     * Sets [Builder.plugins] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.plugins] with a well-typed
                     * `List<HostedPluginParam>` value instead. This method is primarily for setting
                     * the field to an undocumented or not yet supported value.
                     */
                    fun plugins(plugins: JsonField<List<HostedPluginParam>>) = apply {
                        this.plugins = plugins.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [HostedPluginParam] to [plugins].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addPlugin(plugin: HostedPluginParam) = apply {
                        plugins =
                            (plugins?.takeUnless { it.isMissing() }
                                    ?: JsonField.of(mutableListOf()))
                                .also { checkKnown("plugins", it).add(plugin) }
                    }

                    /** Ordered, confidential setup commands. Command bodies are never returned. */
                    fun setupCommands(setupCommands: List<SetupCommandParam>?) =
                        setupCommands(JsonField.ofNullable(setupCommands))

                    /**
                     * Alias for calling [Builder.setupCommands] with `setupCommands.orElse(null)`.
                     */
                    fun setupCommands(setupCommands: Optional<List<SetupCommandParam>>) =
                        setupCommands(setupCommands.getOrNull())

                    /**
                     * Sets [Builder.setupCommands] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.setupCommands] with a well-typed
                     * `List<SetupCommandParam>` value instead. This method is primarily for setting
                     * the field to an undocumented or not yet supported value.
                     */
                    fun setupCommands(setupCommands: JsonField<List<SetupCommandParam>>) = apply {
                        this.setupCommands = setupCommands.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [SetupCommandParam] to [setupCommands].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSetupCommand(setupCommand: SetupCommandParam) = apply {
                        setupCommands =
                            (setupCommands?.takeUnless { it.isMissing() }
                                    ?: JsonField.of(mutableListOf()))
                                .also { checkKnown("setupCommands", it).add(setupCommand) }
                    }

                    /**
                     * Skills referenced by ID or provided as inline ZIP archives. Defaults to an
                     * empty list.
                     */
                    fun skills(skills: List<HostedSkillParam>?) =
                        skills(JsonField.ofNullable(skills))

                    /** Alias for calling [Builder.skills] with `skills.orElse(null)`. */
                    fun skills(skills: Optional<List<HostedSkillParam>>) =
                        skills(skills.getOrNull())

                    /**
                     * Sets [Builder.skills] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.skills] with a well-typed
                     * `List<HostedSkillParam>` value instead. This method is primarily for setting
                     * the field to an undocumented or not yet supported value.
                     */
                    fun skills(skills: JsonField<List<HostedSkillParam>>) = apply {
                        this.skills = skills.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [HostedSkillParam] to [skills].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSkill(skill: HostedSkillParam) = apply {
                        skills =
                            (skills?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                                .also { checkKnown("skills", it).add(skill) }
                    }

                    /**
                     * Alias for calling [addSkill] with
                     * `HostedSkillParam.ofSkillReference(skillReference)`.
                     */
                    fun addSkill(skillReference: HostedSkillParam.SkillReference) =
                        addSkill(HostedSkillParam.ofSkillReference(skillReference))

                    /**
                     * Alias for calling [addSkill] with the following:
                     * ```java
                     * HostedSkillParam.SkillReference.builder()
                     *     .skillId(skillId)
                     *     .build()
                     * ```
                     */
                    fun addSkillReferenceSkill(skillId: String) =
                        addSkill(HostedSkillParam.SkillReference.builder().skillId(skillId).build())

                    /** Alias for calling [addSkill] with `HostedSkillParam.ofInline(inline)`. */
                    fun addSkill(inline: HostedSkillParam.Inline) =
                        addSkill(HostedSkillParam.ofInline(inline))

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
                     * Returns an immutable instance of [OpenAIHosted].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): OpenAIHosted =
                        OpenAIHosted(
                            type,
                            (capabilityDirectories ?: JsonMissing.of()).map { it.toImmutable() },
                            containerSize,
                            desktop,
                            env,
                            (files ?: JsonMissing.of()).map { it.toImmutable() },
                            network,
                            packages,
                            (plugins ?: JsonMissing.of()).map { it.toImmutable() },
                            (setupCommands ?: JsonMissing.of()).map { it.toImmutable() },
                            (skills ?: JsonMissing.of()).map { it.toImmutable() },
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
                fun validate(): OpenAIHosted = apply {
                    if (validated) {
                        return@apply
                    }

                    typeOrThrow()
                    capabilityDirectories()
                    containerSize().ifPresent { it.validate() }
                    desktop().ifPresent { it.validate() }
                    env().ifPresent { it.validate() }
                    files().ifPresent { it.forEach { it.validate() } }
                    network().ifPresent { it.validate() }
                    packages().ifPresent { it.validate() }
                    plugins().ifPresent { it.forEach { it.validate() } }
                    setupCommands().ifPresent { it.forEach { it.validate() } }
                    skills().ifPresent { it.forEach { it.validate() } }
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
                    type.let { if (it == JsonValue.from("openai_hosted")) 1 else 0 } +
                        (capabilityDirectories.asKnown().getOrNull()?.size ?: 0) +
                        (containerSize.asKnown().getOrNull()?.validity() ?: 0) +
                        (desktop.asKnown().getOrNull()?.validity() ?: 0) +
                        (env.asKnown().getOrNull()?.validity() ?: 0) +
                        (files.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (network.asKnown().getOrNull()?.validity() ?: 0) +
                        (packages.asKnown().getOrNull()?.validity() ?: 0) +
                        (plugins.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (setupCommands.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                            ?: 0) +
                        (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

                /**
                 * The container size. Omit or pass null to inherit the saved size or use the
                 * project default.
                 */
                class ContainerSize
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val SMALL = of("small")

                        @JvmField val MEDIUM = of("medium")

                        @JvmField val LARGE = of("large")

                        @JvmStatic fun of(value: String) = ContainerSize(JsonField.of(value))
                    }

                    /** An enum containing [ContainerSize]'s known values. */
                    enum class Known {
                        SMALL,
                        MEDIUM,
                        LARGE,
                    }

                    /**
                     * An enum containing [ContainerSize]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ContainerSize] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        SMALL,
                        MEDIUM,
                        LARGE,
                        /**
                         * An enum member indicating that [ContainerSize] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            SMALL -> Value.SMALL
                            MEDIUM -> Value.MEDIUM
                            LARGE -> Value.LARGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            SMALL -> Known.SMALL
                            MEDIUM -> Known.MEDIUM
                            LARGE -> Known.LARGE
                            else ->
                                throw OpenAIInvalidDataException("Unknown ContainerSize: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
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
                    fun validate(): ContainerSize = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ContainerSize && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Desktop provisioning. Omission or null inherits the template setting, or defaults
                 * to disabled.
                 */
                class Desktop
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val enabled: JsonField<Boolean>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("enabled")
                        @ExcludeMissing
                        enabled: JsonField<Boolean> = JsonMissing.of()
                    ) : this(enabled, mutableMapOf())

                    /**
                     * Whether to provision the desktop and its browser proxy. The schema requires
                     * this property. Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

                    /**
                     * Returns the raw JSON value of [enabled].
                     *
                     * Unlike [enabled], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("enabled")
                    @ExcludeMissing
                    fun _enabled(): JsonField<Boolean> = enabled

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
                        collectAllProperties(additionalProperties, "enabled" to this.enabled)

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
                         * Returns a mutable builder for constructing an instance of [Desktop].
                         *
                         * The following fields are required:
                         * ```java
                         * .enabled()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Desktop]. */
                    class Builder internal constructor() {

                        private var enabled: JsonField<Boolean>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(desktop: Desktop) = apply {
                            enabled = desktop.enabled
                            additionalProperties = desktop.additionalProperties.toMutableMap()
                        }

                        /** Whether to provision the desktop and its browser proxy. */
                        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

                        /**
                         * Sets [Builder.enabled] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.enabled] with a well-typed [Boolean]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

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
                         * Returns an immutable instance of [Desktop].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .enabled()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Desktop =
                            Desktop(
                                checkRequired("enabled", enabled),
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
                    fun validate(): Desktop = apply {
                        if (validated) {
                            return@apply
                        }

                        enabledOrThrow()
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
                    internal fun validity(): Int = (if (enabled.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Desktop &&
                            enabled == other.enabled &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(enabled, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Desktop{enabled=$enabled, additionalProperties=$additionalProperties}"
                }

                /** Environment variables made available to the agent. */
                class Env
                @JsonCreator
                private constructor(
                    @com.fasterxml.jackson.annotation.JsonValue
                    private val additionalProperties: Map<String, JsonValue>
                ) {

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(additionalProperties)

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /** Returns a mutable builder for constructing an instance of [Env]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Env]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(env: Env) = apply {
                            additionalProperties = env.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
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
                         * Returns an immutable instance of [Env].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Env = Env(additionalProperties.toImmutable())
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
                    fun validate(): Env = apply {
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
                        additionalProperties.count { (_, value) ->
                            !value.isNull() && !value.isMissing()
                        }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Env && additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() = "Env{additionalProperties=$additionalProperties}"
                }

                /**
                 * Network access policy for the environment. If omitted, the API version determines
                 * whether network access is enabled or disabled.
                 */
                class Network
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val access: JsonField<Access>,
                    private val allowedDomains: JsonField<List<String>>,
                    private val blockedDomains: JsonField<List<String>>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("access")
                        @ExcludeMissing
                        access: JsonField<Access> = JsonMissing.of(),
                        @JsonProperty("allowed_domains")
                        @ExcludeMissing
                        allowedDomains: JsonField<List<String>> = JsonMissing.of(),
                        @JsonProperty("blocked_domains")
                        @ExcludeMissing
                        blockedDomains: JsonField<List<String>> = JsonMissing.of(),
                    ) : this(
                        access,
                        allowedDomains.map { it.toImmutable() },
                        blockedDomains.map { it.toImmutable() },
                        mutableMapOf(),
                    )

                    /**
                     * The environment's network access mode. The schema requires this property.
                     * Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun access(): java.util.Optional<Access> = access.getOptional("access")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun accessOrThrow(): Access = access.getRequired("access")

                    /**
                     * Domains the environment may access when network access is restricted. Returns
                     * empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun allowedDomains(): java.util.Optional<List<String>> =
                        allowedDomains.getOptional("allowed_domains")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun allowedDomainsOrThrow(): List<String> =
                        allowedDomains.getRequired("allowed_domains")

                    /**
                     * Domains blocked for both executor and browser when access is restricted. A
                     * nonempty list requires `access: restricted` and cannot be combined with
                     * nonempty `allowed_domains`. Wildcard domains are not supported. Returns empty
                     * if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun blockedDomains(): java.util.Optional<List<String>> =
                        blockedDomains.getOptional("blocked_domains")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun blockedDomainsOrThrow(): List<String> =
                        blockedDomains.getRequired("blocked_domains")

                    /**
                     * Returns the raw JSON value of [access].
                     *
                     * Unlike [access], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("access")
                    @ExcludeMissing
                    fun _access(): JsonField<Access> = access

                    /**
                     * Returns the raw JSON value of [allowedDomains].
                     *
                     * Unlike [allowedDomains], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("allowed_domains")
                    @ExcludeMissing
                    fun _allowedDomains(): JsonField<List<String>> = allowedDomains

                    /**
                     * Returns the raw JSON value of [blockedDomains].
                     *
                     * Unlike [blockedDomains], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("blocked_domains")
                    @ExcludeMissing
                    fun _blockedDomains(): JsonField<List<String>> = blockedDomains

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
                            "access" to this.access,
                            "allowed_domains" to this.allowedDomains,
                            "blocked_domains" to this.blockedDomains,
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
                         * Returns a mutable builder for constructing an instance of [Network].
                         *
                         * The following fields are required:
                         * ```java
                         * .access()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Network]. */
                    class Builder internal constructor() {

                        private var access: JsonField<Access>? = null
                        private var allowedDomains: JsonField<MutableList<String>>? = null
                        private var blockedDomains: JsonField<MutableList<String>>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(network: Network) = apply {
                            access = network.access
                            allowedDomains = network.allowedDomains.map { it.toMutableList() }
                            blockedDomains = network.blockedDomains.map { it.toMutableList() }
                            additionalProperties = network.additionalProperties.toMutableMap()
                        }

                        /** The environment's network access mode. */
                        fun access(access: Access) = access(JsonField.of(access))

                        /**
                         * Sets [Builder.access] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.access] with a well-typed [Access] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun access(access: JsonField<Access>) = apply { this.access = access }

                        /** Domains the environment may access when network access is restricted. */
                        fun allowedDomains(allowedDomains: List<String>?) =
                            allowedDomains(JsonField.ofNullable(allowedDomains))

                        /**
                         * Alias for calling [Builder.allowedDomains] with
                         * `allowedDomains.orElse(null)`.
                         */
                        fun allowedDomains(allowedDomains: Optional<List<String>>) =
                            allowedDomains(allowedDomains.getOrNull())

                        /**
                         * Sets [Builder.allowedDomains] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.allowedDomains] with a well-typed
                         * `List<String>` value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun allowedDomains(allowedDomains: JsonField<List<String>>) = apply {
                            this.allowedDomains = allowedDomains.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [allowedDomains].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addAllowedDomain(allowedDomain: String) = apply {
                            allowedDomains =
                                (allowedDomains?.takeUnless { it.isMissing() }
                                        ?: JsonField.of(mutableListOf()))
                                    .also { checkKnown("allowedDomains", it).add(allowedDomain) }
                        }

                        /**
                         * Domains blocked for both executor and browser when access is restricted.
                         * A nonempty list requires `access: restricted` and cannot be combined with
                         * nonempty `allowed_domains`. Wildcard domains are not supported.
                         */
                        fun blockedDomains(blockedDomains: List<String>?) =
                            blockedDomains(JsonField.ofNullable(blockedDomains))

                        /**
                         * Alias for calling [Builder.blockedDomains] with
                         * `blockedDomains.orElse(null)`.
                         */
                        fun blockedDomains(blockedDomains: Optional<List<String>>) =
                            blockedDomains(blockedDomains.getOrNull())

                        /**
                         * Sets [Builder.blockedDomains] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.blockedDomains] with a well-typed
                         * `List<String>` value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun blockedDomains(blockedDomains: JsonField<List<String>>) = apply {
                            this.blockedDomains = blockedDomains.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [blockedDomains].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addBlockedDomain(blockedDomain: String) = apply {
                            blockedDomains =
                                (blockedDomains?.takeUnless { it.isMissing() }
                                        ?: JsonField.of(mutableListOf()))
                                    .also { checkKnown("blockedDomains", it).add(blockedDomain) }
                        }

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
                         * Returns an immutable instance of [Network].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .access()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Network =
                            Network(
                                checkRequired("access", access),
                                (allowedDomains ?: JsonMissing.of()).map { it.toImmutable() },
                                (blockedDomains ?: JsonMissing.of()).map { it.toImmutable() },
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
                    fun validate(): Network = apply {
                        if (validated) {
                            return@apply
                        }

                        accessOrThrow().validate()
                        allowedDomains()
                        blockedDomains()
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
                        (access.asKnown().getOrNull()?.validity() ?: 0) +
                            (allowedDomains.asKnown().getOrNull()?.size ?: 0) +
                            (blockedDomains.asKnown().getOrNull()?.size ?: 0)

                    /** The environment's network access mode. */
                    class Access
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            /** Allows unrestricted network access. */
                            @JvmField val ENABLED = of("enabled")

                            /** Disables network access. */
                            @JvmField val DISABLED = of("disabled")

                            /** Applies the configured domain restrictions. */
                            @JvmField val RESTRICTED = of("restricted")

                            @JvmStatic fun of(value: String) = Access(JsonField.of(value))
                        }

                        /** An enum containing [Access]'s known values. */
                        enum class Known {
                            /** Allows unrestricted network access. */
                            ENABLED,
                            /** Disables network access. */
                            DISABLED,
                            /** Applies the configured domain restrictions. */
                            RESTRICTED,
                        }

                        /**
                         * An enum containing [Access]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Access] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            /** Allows unrestricted network access. */
                            ENABLED,
                            /** Disables network access. */
                            DISABLED,
                            /** Applies the configured domain restrictions. */
                            RESTRICTED,
                            /**
                             * An enum member indicating that [Access] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                ENABLED -> Value.ENABLED
                                DISABLED -> Value.DISABLED
                                RESTRICTED -> Value.RESTRICTED
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws OpenAIInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                ENABLED -> Known.ENABLED
                                DISABLED -> Known.DISABLED
                                RESTRICTED -> Known.RESTRICTED
                                else -> throw OpenAIInvalidDataException("Unknown Access: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws OpenAIInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                OpenAIInvalidDataException("Value is not a String")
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
                        fun validate(): Access = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Access && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Network &&
                            access == other.access &&
                            allowedDomains == other.allowedDomains &&
                            blockedDomains == other.blockedDomains &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(access, allowedDomains, blockedDomains, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Network{access=$access, allowedDomains=$allowedDomains, blockedDomains=$blockedDomains, additionalProperties=$additionalProperties}"
                }

                /** Packages to install in the environment. Defaults to empty package lists. */
                class Packages
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val npm: JsonField<List<String>>,
                    private val python: JsonField<List<String>>,
                    private val system: JsonField<List<String>>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("npm")
                        @ExcludeMissing
                        npm: JsonField<List<String>> = JsonMissing.of(),
                        @JsonProperty("python")
                        @ExcludeMissing
                        python: JsonField<List<String>> = JsonMissing.of(),
                        @JsonProperty("system")
                        @ExcludeMissing
                        system: JsonField<List<String>> = JsonMissing.of(),
                    ) : this(
                        npm.map { it.toImmutable() },
                        python.map { it.toImmutable() },
                        system.map { it.toImmutable() },
                        mutableMapOf(),
                    )

                    /**
                     * npm packages to install globally. Defaults to an empty list. Returns empty if
                     * the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun npm(): java.util.Optional<List<String>> = npm.getOptional("npm")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun npmOrThrow(): List<String> = npm.getRequired("npm")

                    /**
                     * Python packages to install. Defaults to an empty list. Returns empty if the
                     * JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun python(): java.util.Optional<List<String>> = python.getOptional("python")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun pythonOrThrow(): List<String> = python.getRequired("python")

                    /**
                     * System packages to install. Defaults to an empty list. Returns empty if the
                     * JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun system(): java.util.Optional<List<String>> = system.getOptional("system")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun systemOrThrow(): List<String> = system.getRequired("system")

                    /**
                     * Returns the raw JSON value of [npm].
                     *
                     * Unlike [npm], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("npm") @ExcludeMissing fun _npm(): JsonField<List<String>> = npm

                    /**
                     * Returns the raw JSON value of [python].
                     *
                     * Unlike [python], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("python")
                    @ExcludeMissing
                    fun _python(): JsonField<List<String>> = python

                    /**
                     * Returns the raw JSON value of [system].
                     *
                     * Unlike [system], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("system")
                    @ExcludeMissing
                    fun _system(): JsonField<List<String>> = system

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
                            "npm" to this.npm,
                            "python" to this.python,
                            "system" to this.system,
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

                        /** Returns a mutable builder for constructing an instance of [Packages]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Packages]. */
                    class Builder internal constructor() {

                        private var npm: JsonField<MutableList<String>>? = null
                        private var python: JsonField<MutableList<String>>? = null
                        private var system: JsonField<MutableList<String>>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(packages: Packages) = apply {
                            npm = packages.npm.map { it.toMutableList() }
                            python = packages.python.map { it.toMutableList() }
                            system = packages.system.map { it.toMutableList() }
                            additionalProperties = packages.additionalProperties.toMutableMap()
                        }

                        /** npm packages to install globally. Defaults to an empty list. */
                        fun npm(npm: List<String>?) = npm(JsonField.ofNullable(npm))

                        /** Alias for calling [Builder.npm] with `npm.orElse(null)`. */
                        fun npm(npm: Optional<List<String>>) = npm(npm.getOrNull())

                        /**
                         * Sets [Builder.npm] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.npm] with a well-typed `List<String>`
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun npm(npm: JsonField<List<String>>) = apply {
                            this.npm = npm.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [Builder.npm].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addNpm(npm: String) = apply {
                            this.npm =
                                (this.npm?.takeUnless { it.isMissing() }
                                        ?: JsonField.of(mutableListOf()))
                                    .also { checkKnown("npm", it).add(npm) }
                        }

                        /** Python packages to install. Defaults to an empty list. */
                        fun python(python: List<String>?) = python(JsonField.ofNullable(python))

                        /** Alias for calling [Builder.python] with `python.orElse(null)`. */
                        fun python(python: Optional<List<String>>) = python(python.getOrNull())

                        /**
                         * Sets [Builder.python] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.python] with a well-typed `List<String>`
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun python(python: JsonField<List<String>>) = apply {
                            this.python = python.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [Builder.python].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addPython(python: String) = apply {
                            this.python =
                                (this.python?.takeUnless { it.isMissing() }
                                        ?: JsonField.of(mutableListOf()))
                                    .also { checkKnown("python", it).add(python) }
                        }

                        /** System packages to install. Defaults to an empty list. */
                        fun system(system: List<String>?) = system(JsonField.ofNullable(system))

                        /** Alias for calling [Builder.system] with `system.orElse(null)`. */
                        fun system(system: Optional<List<String>>) = system(system.getOrNull())

                        /**
                         * Sets [Builder.system] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.system] with a well-typed `List<String>`
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun system(system: JsonField<List<String>>) = apply {
                            this.system = system.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [Builder.system].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addSystem(system: String) = apply {
                            this.system =
                                (this.system?.takeUnless { it.isMissing() }
                                        ?: JsonField.of(mutableListOf()))
                                    .also { checkKnown("system", it).add(system) }
                        }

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
                         * Returns an immutable instance of [Packages].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Packages =
                            Packages(
                                (npm ?: JsonMissing.of()).map { it.toImmutable() },
                                (python ?: JsonMissing.of()).map { it.toImmutable() },
                                (system ?: JsonMissing.of()).map { it.toImmutable() },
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
                    fun validate(): Packages = apply {
                        if (validated) {
                            return@apply
                        }

                        npm()
                        python()
                        system()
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
                        (npm.asKnown().getOrNull()?.size ?: 0) +
                            (python.asKnown().getOrNull()?.size ?: 0) +
                            (system.asKnown().getOrNull()?.size ?: 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Packages &&
                            npm == other.npm &&
                            python == other.python &&
                            system == other.system &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(npm, python, system, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Packages{npm=$npm, python=$python, system=$system, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OpenAIHosted &&
                        type == other.type &&
                        capabilityDirectories == other.capabilityDirectories &&
                        containerSize == other.containerSize &&
                        desktop == other.desktop &&
                        env == other.env &&
                        files == other.files &&
                        network == other.network &&
                        packages == other.packages &&
                        plugins == other.plugins &&
                        setupCommands == other.setupCommands &&
                        skills == other.skills &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        type,
                        capabilityDirectories,
                        containerSize,
                        desktop,
                        env,
                        files,
                        network,
                        packages,
                        plugins,
                        setupCommands,
                        skills,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OpenAIHosted{type=$type, capabilityDirectories=$capabilityDirectories, containerSize=$containerSize, desktop=$desktop, env=$env, files=$files, network=$network, packages=$packages, plugins=$plugins, setupCommands=$setupCommands, skills=$skills, additionalProperties=$additionalProperties}"
            }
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

        /** Agent metadata is ignored. Pass session metadata at the top level. */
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
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(additionalProperties)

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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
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

        /** Always `agent` when passing an agent returned by GET. */
        class Object @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val AGENT = of("agent")

                @JvmStatic fun of(value: String) = Object(JsonField.of(value))
            }

            /** An enum containing [Object]'s known values. */
            enum class Known {
                AGENT
            }

            /**
             * An enum containing [Object]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Object] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AGENT,
                /**
                 * An enum member indicating that [Object] was instantiated with an unknown value.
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
                    AGENT -> Value.AGENT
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
                    AGENT -> Known.AGENT
                    else -> throw OpenAIInvalidDataException("Unknown Object: $value")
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
            fun validate(): Object = apply {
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

                return other is Object && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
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
                id == other.id &&
                compaction == other.compaction &&
                createdAt == other.createdAt &&
                defaultEnvironment == other.defaultEnvironment &&
                experimental == other.experimental &&
                instructions == other.instructions &&
                metadata == other.metadata &&
                model == other.model &&
                multiAgent == other.multiAgent &&
                name == other.name &&
                object_ == other.object_ &&
                reasoning == other.reasoning &&
                serviceTier == other.serviceTier &&
                text == other.text &&
                tools == other.tools &&
                updatedAt == other.updatedAt &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                compaction,
                createdAt,
                defaultEnvironment,
                experimental,
                instructions,
                metadata,
                model,
                multiAgent,
                name,
                object_,
                reasoning,
                serviceTier,
                text,
                tools,
                updatedAt,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Agent{id=$id, compaction=$compaction, createdAt=$createdAt, defaultEnvironment=$defaultEnvironment, experimental=$experimental, instructions=$instructions, metadata=$metadata, model=$model, multiAgent=$multiAgent, name=$name, object_=$object_, reasoning=$reasoning, serviceTier=$serviceTier, text=$text, tools=$tools, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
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
        private val createSessionItemParams: List<CreateSessionItemParam>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun agentSessionInputMessageParams(): Optional<List<AgentSessionInputMessageParam>> =
            Optional.ofNullable(createSessionItemParams?.let { releasedMessages(it) })

        fun isAgentSessionInputMessageParams(): Boolean = agentSessionInputMessageParams().isPresent

        fun asAgentSessionInputMessageParams(): List<AgentSessionInputMessageParam> =
            agentSessionInputMessageParams()
                .orElse(null)
                .getOrThrow("agentSessionInputMessageParams")

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun createSessionItemParams(): Optional<List<CreateSessionItemParam>> =
            Optional.ofNullable(createSessionItemParams)

        fun isString(): Boolean = string != null

        fun isCreateSessionItemParams(): Boolean = createSessionItemParams != null

        fun asString(): String = string.getOrThrow("string")

        fun asCreateSessionItemParams(): List<CreateSessionItemParam> =
            createSessionItemParams.getOrThrow("createSessionItemParams")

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
                createSessionItemParams != null ->
                    visitor.visitCreateSessionItemParams(createSessionItemParams)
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

                    override fun visitCreateSessionItemParams(
                        createSessionItemParams: List<CreateSessionItemParam>
                    ) {
                        createSessionItemParams.forEach { it.validate() }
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

                    override fun visitCreateSessionItemParams(
                        createSessionItemParams: List<CreateSessionItemParam>
                    ) = createSessionItemParams.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Input &&
                string == other.string &&
                createSessionItemParams == other.createSessionItemParams &&
                (string != null || createSessionItemParams != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (string == null && createSessionItemParams == null) Objects.hash(_json)
            else Objects.hash(string, createSessionItemParams)

        override fun toString(): String =
            when {
                string != null -> "Input{string=$string}"
                createSessionItemParams != null ->
                    "Input{createSessionItemParams=$createSessionItemParams}"
                _json != null -> "Input{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Input")
            }

        companion object {

            @JvmStatic
            fun ofAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ) =
                ofCreateSessionItemParams(
                    agentSessionInputMessageParams.map {
                        CreateSessionItemParam.ofSessionMessageParamUser(
                            checkNotNull(
                                JsonValue.from(it)
                                    .convert(
                                        CreateSessionItemParam.SessionMessageParamUser::class.java
                                    )
                            )
                        )
                    }
                )

            // Never project just the user messages out of a mixed history.
            private fun releasedMessages(
                items: List<CreateSessionItemParam>
            ): List<AgentSessionInputMessageParam>? =
                items
                    .map { item ->
                        val user = item.sessionMessageParamUser().orElse(null) ?: return null
                        if (user._content().asKnown().orElse(null)?.isUserContentParts() != true)
                            return null
                        checkNotNull(
                            JsonValue.from(user).convert(AgentSessionInputMessageParam::class.java)
                        )
                    }
                    .toImmutable()

            @JvmStatic fun ofString(string: String) = Input(string = string)

            @JvmStatic
            fun ofCreateSessionItemParams(createSessionItemParams: List<CreateSessionItemParam>) =
                Input(createSessionItemParams = createSessionItemParams.toImmutable())
        }

        /** An interface that defines how to map each variant of [Input] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T = unknown(JsonValue.from(string))

            fun visitAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ): T = unknown(JsonValue.from(agentSessionInputMessageParams))

            fun visitCreateSessionItemParams(
                createSessionItemParams: List<CreateSessionItemParam>
            ): T {
                val messages =
                    releasedMessages(createSessionItemParams)
                        ?: return unknown(JsonValue.from(createSessionItemParams))
                return visitAgentSessionInputMessageParams(messages)
            }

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
                            tryDeserialize(node, jacksonTypeRef<List<CreateSessionItemParam>>())
                                ?.let { Input(createSessionItemParams = it, _json = json) },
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
                    value.createSessionItemParams != null ->
                        generator.writeObject(value.createSessionItemParams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Input")
                }
            }
        }

        /** A user message with text or structured content. */
        @JsonDeserialize(using = CreateSessionItemParam.Deserializer::class)
        @JsonSerialize(using = CreateSessionItemParam.Serializer::class)
        class CreateSessionItemParam
        private constructor(
            private val sessionMessageParamUser: SessionMessageParamUser? = null,
            private val sessionMessageParamDeveloper: SessionMessageParamDeveloper? = null,
            private val sessionMessageParamAssistant: SessionMessageParamAssistant? = null,
            private val functionCall: FunctionCall? = null,
            private val functionCallOutput: FunctionCallOutput? = null,
            private val _json: JsonValue? = null,
        ) {

            /** A user message with text or structured content. */
            fun sessionMessageParamUser(): Optional<SessionMessageParamUser> =
                Optional.ofNullable(sessionMessageParamUser)

            fun sessionMessageParamDeveloper(): Optional<SessionMessageParamDeveloper> =
                Optional.ofNullable(sessionMessageParamDeveloper)

            fun sessionMessageParamAssistant(): Optional<SessionMessageParamAssistant> =
                Optional.ofNullable(sessionMessageParamAssistant)

            /**
             * A historical call. If a result is supplied, it must follow the call and use its ID.
             */
            fun functionCall(): Optional<FunctionCall> = Optional.ofNullable(functionCall)

            fun functionCallOutput(): Optional<FunctionCallOutput> =
                Optional.ofNullable(functionCallOutput)

            fun isSessionMessageParamUser(): Boolean = sessionMessageParamUser != null

            fun isSessionMessageParamDeveloper(): Boolean = sessionMessageParamDeveloper != null

            fun isSessionMessageParamAssistant(): Boolean = sessionMessageParamAssistant != null

            fun isFunctionCall(): Boolean = functionCall != null

            fun isFunctionCallOutput(): Boolean = functionCallOutput != null

            /** A user message with text or structured content. */
            fun asSessionMessageParamUser(): SessionMessageParamUser =
                sessionMessageParamUser.getOrThrow("sessionMessageParamUser")

            fun asSessionMessageParamDeveloper(): SessionMessageParamDeveloper =
                sessionMessageParamDeveloper.getOrThrow("sessionMessageParamDeveloper")

            fun asSessionMessageParamAssistant(): SessionMessageParamAssistant =
                sessionMessageParamAssistant.getOrThrow("sessionMessageParamAssistant")

            /**
             * A historical call. If a result is supplied, it must follow the call and use its ID.
             */
            fun asFunctionCall(): FunctionCall = functionCall.getOrThrow("functionCall")

            fun asFunctionCallOutput(): FunctionCallOutput =
                functionCallOutput.getOrThrow("functionCallOutput")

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
             * Optional<String> result = createSessionItemParam.accept(new CreateSessionItemParam.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitSessionMessageParamUser(SessionMessageParamUser sessionMessageParamUser) {
             *         return Optional.of(sessionMessageParamUser.toString());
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
                    sessionMessageParamUser != null ->
                        visitor.visitSessionMessageParamUser(sessionMessageParamUser)
                    sessionMessageParamDeveloper != null ->
                        visitor.visitSessionMessageParamDeveloper(sessionMessageParamDeveloper)
                    sessionMessageParamAssistant != null ->
                        visitor.visitSessionMessageParamAssistant(sessionMessageParamAssistant)
                    functionCall != null -> visitor.visitFunctionCall(functionCall)
                    functionCallOutput != null ->
                        visitor.visitFunctionCallOutput(functionCallOutput)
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
            fun validate(): CreateSessionItemParam = apply {
                if (validated) {
                    return@apply
                }

                when {
                    sessionMessageParamUser != null -> sessionMessageParamUser.validate()
                    sessionMessageParamDeveloper != null -> sessionMessageParamDeveloper.validate()
                    sessionMessageParamAssistant != null -> sessionMessageParamAssistant.validate()
                    functionCall != null -> functionCall.validate()
                    functionCallOutput != null -> functionCallOutput.validate()
                    else -> throw OpenAIInvalidDataException("Unknown CreateSessionItemParam")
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
                    sessionMessageParamUser != null -> sessionMessageParamUser.validity()
                    sessionMessageParamDeveloper != null -> sessionMessageParamDeveloper.validity()
                    sessionMessageParamAssistant != null -> sessionMessageParamAssistant.validity()
                    functionCall != null -> functionCall.validity()
                    functionCallOutput != null -> functionCallOutput.validity()
                    else -> 0
                }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CreateSessionItemParam &&
                    sessionMessageParamUser == other.sessionMessageParamUser &&
                    sessionMessageParamDeveloper == other.sessionMessageParamDeveloper &&
                    sessionMessageParamAssistant == other.sessionMessageParamAssistant &&
                    functionCall == other.functionCall &&
                    functionCallOutput == other.functionCallOutput &&
                    (sessionMessageParamUser != null ||
                        sessionMessageParamDeveloper != null ||
                        sessionMessageParamAssistant != null ||
                        functionCall != null ||
                        functionCallOutput != null ||
                        _json == other._json)
            }

            override fun hashCode(): Int =
                if (
                    sessionMessageParamUser == null &&
                        sessionMessageParamDeveloper == null &&
                        sessionMessageParamAssistant == null &&
                        functionCall == null &&
                        functionCallOutput == null
                )
                    Objects.hash(_json)
                else
                    Objects.hash(
                        sessionMessageParamUser,
                        sessionMessageParamDeveloper,
                        sessionMessageParamAssistant,
                        functionCall,
                        functionCallOutput,
                    )

            override fun toString(): String =
                when {
                    sessionMessageParamUser != null ->
                        "CreateSessionItemParam{sessionMessageParamUser=$sessionMessageParamUser}"
                    sessionMessageParamDeveloper != null ->
                        "CreateSessionItemParam{sessionMessageParamDeveloper=$sessionMessageParamDeveloper}"
                    sessionMessageParamAssistant != null ->
                        "CreateSessionItemParam{sessionMessageParamAssistant=$sessionMessageParamAssistant}"
                    functionCall != null -> "CreateSessionItemParam{functionCall=$functionCall}"
                    functionCallOutput != null ->
                        "CreateSessionItemParam{functionCallOutput=$functionCallOutput}"
                    _json != null -> "CreateSessionItemParam{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid CreateSessionItemParam")
                }

            companion object {

                /** A user message with text or structured content. */
                @JvmStatic
                fun ofSessionMessageParamUser(sessionMessageParamUser: SessionMessageParamUser) =
                    CreateSessionItemParam(sessionMessageParamUser = sessionMessageParamUser)

                @JvmStatic
                fun ofSessionMessageParamDeveloper(
                    sessionMessageParamDeveloper: SessionMessageParamDeveloper
                ) =
                    CreateSessionItemParam(
                        sessionMessageParamDeveloper = sessionMessageParamDeveloper
                    )

                @JvmStatic
                fun ofSessionMessageParamAssistant(
                    sessionMessageParamAssistant: SessionMessageParamAssistant
                ) =
                    CreateSessionItemParam(
                        sessionMessageParamAssistant = sessionMessageParamAssistant
                    )

                /**
                 * A historical call. If a result is supplied, it must follow the call and use its
                 * ID.
                 */
                @JvmStatic
                fun ofFunctionCall(functionCall: FunctionCall) =
                    CreateSessionItemParam(functionCall = functionCall)

                @JvmStatic
                fun ofFunctionCallOutput(functionCallOutput: FunctionCallOutput) =
                    CreateSessionItemParam(functionCallOutput = functionCallOutput)
            }

            /**
             * An interface that defines how to map each variant of [CreateSessionItemParam] to a
             * value of type [T].
             */
            interface Visitor<out T> {

                /** A user message with text or structured content. */
                fun visitSessionMessageParamUser(
                    sessionMessageParamUser: SessionMessageParamUser
                ): T = unknown(JsonValue.from(sessionMessageParamUser))

                fun visitSessionMessageParamDeveloper(
                    sessionMessageParamDeveloper: SessionMessageParamDeveloper
                ): T = unknown(JsonValue.from(sessionMessageParamDeveloper))

                fun visitSessionMessageParamAssistant(
                    sessionMessageParamAssistant: SessionMessageParamAssistant
                ): T = unknown(JsonValue.from(sessionMessageParamAssistant))

                /**
                 * A historical call. If a result is supplied, it must follow the call and use its
                 * ID.
                 */
                fun visitFunctionCall(functionCall: FunctionCall): T =
                    unknown(JsonValue.from(functionCall))

                fun visitFunctionCallOutput(functionCallOutput: FunctionCallOutput): T =
                    unknown(JsonValue.from(functionCallOutput))

                /**
                 * Maps an unknown variant of [CreateSessionItemParam] to a value of type [T].
                 *
                 * An instance of [CreateSessionItemParam] can contain an unknown variant if it was
                 * deserialized from data that doesn't match any known variant. For example, if the
                 * SDK is on an older version than the API, then the API may respond with new
                 * variants that the SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown CreateSessionItemParam")
                }
            }

            internal class Deserializer :
                BaseDeserializer<CreateSessionItemParam>(CreateSessionItemParam::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): CreateSessionItemParam {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, SessionMessageParamUser::class.javaObjectType)
                                    ?.let {
                                        CreateSessionItemParam(
                                            sessionMessageParamUser = it,
                                            _json = json,
                                        )
                                    },
                                tryDeserialize(
                                        node,
                                        SessionMessageParamDeveloper::class.javaObjectType,
                                    )
                                    ?.let {
                                        CreateSessionItemParam(
                                            sessionMessageParamDeveloper = it,
                                            _json = json,
                                        )
                                    },
                                tryDeserialize(
                                        node,
                                        SessionMessageParamAssistant::class.javaObjectType,
                                    )
                                    ?.let {
                                        CreateSessionItemParam(
                                            sessionMessageParamAssistant = it,
                                            _json = json,
                                        )
                                    },
                                tryDeserialize(node, FunctionCall::class.javaObjectType)?.let {
                                    CreateSessionItemParam(functionCall = it, _json = json)
                                },
                                tryDeserialize(node, FunctionCallOutput::class.javaObjectType)
                                    ?.let {
                                        CreateSessionItemParam(
                                            functionCallOutput = it,
                                            _json = json,
                                        )
                                    },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> CreateSessionItemParam(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer :
                BaseSerializer<CreateSessionItemParam>(CreateSessionItemParam::class) {

                override fun serialize(
                    value: CreateSessionItemParam,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.sessionMessageParamUser != null ->
                            generator.writeObject(value.sessionMessageParamUser)
                        value.sessionMessageParamDeveloper != null ->
                            generator.writeObject(value.sessionMessageParamDeveloper)
                        value.sessionMessageParamAssistant != null ->
                            generator.writeObject(value.sessionMessageParamAssistant)
                        value.functionCall != null -> generator.writeObject(value.functionCall)
                        value.functionCallOutput != null ->
                            generator.writeObject(value.functionCallOutput)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid CreateSessionItemParam")
                    }
                }
            }

            /** A user message with text or structured content. */
            class SessionMessageParamUser
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val content: JsonField<Content>,
                private val role: JsonValue,
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("content")
                    @ExcludeMissing
                    content: JsonField<Content> = JsonMissing.of(),
                    @JsonProperty("role") @ExcludeMissing role: JsonValue = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                ) : this(content, role, type, mutableMapOf())

                /**
                 * The content of the message. The schema requires this property. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun content(): java.util.Optional<Content> = content.getOptional("content")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun contentOrThrow(): Content = content.getRequired("content")

                /**
                 * The type of the object. Always `user`. The schema requires this property. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun role(): java.util.Optional<JsonValue> {
                    val raw = role
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("user")) ->
                            throw OpenAIInvalidDataException("`role` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun roleOrThrow(): JsonValue = role().orElseGet { role.getRequired("role") }

                @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<JsonValue> = role

                /**
                 * The type of a message item. Returns empty if the JSON property is missing or
                 * null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = JsonValue.from(type)
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("message")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue =
                    type().orElseGet { JsonValue.from(type).getRequired("type") }

                @JsonProperty("type")
                @ExcludeMissing
                fun _type(): JsonField<JsonValue> = JsonValue.from(type)

                /**
                 * Returns the raw JSON value of [content].
                 *
                 * Unlike [content], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("content")
                @ExcludeMissing
                fun _content(): JsonField<Content> = content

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
                        "content" to this.content,
                        "role" to this.role,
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
                     * [SessionMessageParamUser].
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [SessionMessageParamUser]. */
                class Builder internal constructor() {

                    private var content: JsonField<Content>? = null
                    private var role: JsonValue = JsonValue.from("user")
                    private var type: JsonField<Type> = JsonField.of(Type.MESSAGE)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(sessionMessageParamUser: SessionMessageParamUser) = apply {
                        content = sessionMessageParamUser.content
                        role = sessionMessageParamUser.role
                        type = sessionMessageParamUser.type
                        additionalProperties =
                            sessionMessageParamUser.additionalProperties.toMutableMap()
                    }

                    /** The content of the message. */
                    fun content(content: Content) = content(JsonField.of(content))

                    /**
                     * Sets [Builder.content] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.content] with a well-typed [Content] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun content(content: JsonField<Content>) = apply { this.content = content }

                    /** Alias for calling [content] with `Content.ofString(string)`. */
                    fun content(string: String) = content(Content.ofString(string))

                    /**
                     * Alias for calling [content] with
                     * `Content.ofUserContentParts(userContentParts)`.
                     */
                    fun contentOfUserContentParts(userContentParts: List<InputContentParam>) =
                        content(Content.ofUserContentParts(userContentParts))

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("user")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun role(role: JsonValue) = apply { this.role = role }

                    /** The type of a message item. */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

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
                     * Returns an immutable instance of [SessionMessageParamUser].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): SessionMessageParamUser =
                        SessionMessageParamUser(
                            checkRequired("content", content),
                            role,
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
                fun validate(): SessionMessageParamUser = apply {
                    if (validated) {
                        return@apply
                    }

                    contentOrThrow().validate()
                    roleOrThrow()
                    type()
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
                    (content.asKnown().getOrNull()?.validity() ?: 0) +
                        role.let { if (it == JsonValue.from("user")) 1 else 0 } +
                        (type.asKnown().getOrNull()?.validity() ?: 0)

                /** The content of the message. */
                @JsonDeserialize(using = Content.Deserializer::class)
                @JsonSerialize(using = Content.Serializer::class)
                class Content
                private constructor(
                    private val string: String? = null,
                    private val userContentParts: List<InputContentParam>? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun string(): Optional<String> = Optional.ofNullable(string)

                    /** The content of the message. */
                    fun userContentParts(): Optional<List<InputContentParam>> =
                        Optional.ofNullable(userContentParts)

                    fun isString(): Boolean = string != null

                    fun isUserContentParts(): Boolean = userContentParts != null

                    fun asString(): String = string.getOrThrow("string")

                    /** The content of the message. */
                    fun asUserContentParts(): List<InputContentParam> =
                        userContentParts.getOrThrow("userContentParts")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import com.openai.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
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
                            userContentParts != null ->
                                visitor.visitUserContentParts(userContentParts)
                            else -> visitor.unknown(_json)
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
                    fun validate(): Content = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitString(string: String) {}

                                override fun visitUserContentParts(
                                    userContentParts: List<InputContentParam>
                                ) {
                                    userContentParts.forEach { it.validate() }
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

                                override fun visitUserContentParts(
                                    userContentParts: List<InputContentParam>
                                ) = userContentParts.sumOf { it.validity().toInt() }

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Content &&
                            string == other.string &&
                            userContentParts == other.userContentParts &&
                            (string != null || userContentParts != null || _json == other._json)
                    }

                    override fun hashCode(): Int =
                        if (string == null && userContentParts == null) Objects.hash(_json)
                        else Objects.hash(string, userContentParts)

                    override fun toString(): String =
                        when {
                            string != null -> "Content{string=$string}"
                            userContentParts != null ->
                                "Content{userContentParts=$userContentParts}"
                            _json != null -> "Content{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Content")
                        }

                    companion object {

                        @JvmStatic fun ofString(string: String) = Content(string = string)

                        /** The content of the message. */
                        @JvmStatic
                        fun ofUserContentParts(userContentParts: List<InputContentParam>) =
                            Content(userContentParts = userContentParts.toImmutable())
                    }

                    /**
                     * An interface that defines how to map each variant of [Content] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitString(string: String): T = unknown(JsonValue.from(string))

                        /** The content of the message. */
                        fun visitUserContentParts(userContentParts: List<InputContentParam>): T =
                            unknown(JsonValue.from(userContentParts))

                        /**
                         * Maps an unknown variant of [Content] to a value of type [T].
                         *
                         * An instance of [Content] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * Unhandled known JSON variants reach this method as JSON values.
                         *
                         * @throws OpenAIInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OpenAIInvalidDataException("Unknown Content")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Content>(Content::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Content {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, String::class.javaObjectType)?.let {
                                            Content(string = it, _json = json)
                                        },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<List<InputContentParam>>(),
                                            )
                                            ?.let { Content(userContentParts = it, _json = json) },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Content(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Content>(Content::class) {

                        override fun serialize(
                            value: Content,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.string != null -> generator.writeObject(value.string)
                                value.userContentParts != null ->
                                    generator.writeObject(value.userContentParts)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Content")
                            }
                        }
                    }
                }

                /** The type of a message item. */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val MESSAGE = of("message")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        MESSAGE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        MESSAGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            MESSAGE -> Value.MESSAGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            MESSAGE -> Known.MESSAGE
                            else -> throw OpenAIInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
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
                    fun validate(): Type = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SessionMessageParamUser &&
                        content == other.content &&
                        role == other.role &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(content, role, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "SessionMessageParamUser{content=$content, role=$role, type=$type, additionalProperties=$additionalProperties}"
            }

            class SessionMessageParamDeveloper
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val content: JsonField<Content>,
                private val role: JsonValue,
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("content")
                    @ExcludeMissing
                    content: JsonField<Content> = JsonMissing.of(),
                    @JsonProperty("role") @ExcludeMissing role: JsonValue = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                ) : this(content, role, type, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun content(): java.util.Optional<Content> = content.getOptional("content")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun contentOrThrow(): Content = content.getRequired("content")

                /**
                 * The type of the object. Always `developer`. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun role(): java.util.Optional<JsonValue> {
                    val raw = role
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("developer")) ->
                            throw OpenAIInvalidDataException("`role` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun roleOrThrow(): JsonValue = role().orElseGet { role.getRequired("role") }

                @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<JsonValue> = role

                /**
                 * The type of a message item. Returns empty if the JSON property is missing or
                 * null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = JsonValue.from(type)
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("message")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue =
                    type().orElseGet { JsonValue.from(type).getRequired("type") }

                @JsonProperty("type")
                @ExcludeMissing
                fun _type(): JsonField<JsonValue> = JsonValue.from(type)

                /**
                 * Returns the raw JSON value of [content].
                 *
                 * Unlike [content], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("content")
                @ExcludeMissing
                fun _content(): JsonField<Content> = content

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
                        "content" to this.content,
                        "role" to this.role,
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
                     * [SessionMessageParamDeveloper].
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [SessionMessageParamDeveloper]. */
                class Builder internal constructor() {

                    private var content: JsonField<Content>? = null
                    private var role: JsonValue = JsonValue.from("developer")
                    private var type: JsonField<Type> = JsonField.of(Type.MESSAGE)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(sessionMessageParamDeveloper: SessionMessageParamDeveloper) =
                        apply {
                            content = sessionMessageParamDeveloper.content
                            role = sessionMessageParamDeveloper.role
                            type = sessionMessageParamDeveloper.type
                            additionalProperties =
                                sessionMessageParamDeveloper.additionalProperties.toMutableMap()
                        }

                    fun content(content: Content) = content(JsonField.of(content))

                    /**
                     * Sets [Builder.content] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.content] with a well-typed [Content] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun content(content: JsonField<Content>) = apply { this.content = content }

                    /** Alias for calling [content] with `Content.ofString(string)`. */
                    fun content(string: String) = content(Content.ofString(string))

                    /**
                     * Alias for calling [content] with `Content.ofInputTextParts(inputTextParts)`.
                     */
                    fun contentOfInputTextParts(
                        inputTextParts: List<Content.SessionInputTextParam>
                    ) = content(Content.ofInputTextParts(inputTextParts))

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("developer")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun role(role: JsonValue) = apply { this.role = role }

                    /** The type of a message item. */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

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
                     * Returns an immutable instance of [SessionMessageParamDeveloper].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): SessionMessageParamDeveloper =
                        SessionMessageParamDeveloper(
                            checkRequired("content", content),
                            role,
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
                fun validate(): SessionMessageParamDeveloper = apply {
                    if (validated) {
                        return@apply
                    }

                    contentOrThrow().validate()
                    roleOrThrow()
                    type()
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
                    (content.asKnown().getOrNull()?.validity() ?: 0) +
                        role.let { if (it == JsonValue.from("developer")) 1 else 0 } +
                        (type.asKnown().getOrNull()?.validity() ?: 0)

                @JsonDeserialize(using = Content.Deserializer::class)
                @JsonSerialize(using = Content.Serializer::class)
                class Content
                private constructor(
                    private val string: String? = null,
                    private val inputTextParts: List<SessionInputTextParam>? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun inputTextParts(): Optional<List<SessionInputTextParam>> =
                        Optional.ofNullable(inputTextParts)

                    fun isString(): Boolean = string != null

                    fun isInputTextParts(): Boolean = inputTextParts != null

                    fun asString(): String = string.getOrThrow("string")

                    fun asInputTextParts(): List<SessionInputTextParam> =
                        inputTextParts.getOrThrow("inputTextParts")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import com.openai.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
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
                            inputTextParts != null -> visitor.visitInputTextParts(inputTextParts)
                            else -> visitor.unknown(_json)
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
                    fun validate(): Content = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitString(string: String) {}

                                override fun visitInputTextParts(
                                    inputTextParts: List<SessionInputTextParam>
                                ) {
                                    inputTextParts.forEach { it.validate() }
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

                                override fun visitInputTextParts(
                                    inputTextParts: List<SessionInputTextParam>
                                ) = inputTextParts.sumOf { it.validity().toInt() }

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Content &&
                            string == other.string &&
                            inputTextParts == other.inputTextParts &&
                            (string != null || inputTextParts != null || _json == other._json)
                    }

                    override fun hashCode(): Int =
                        if (string == null && inputTextParts == null) Objects.hash(_json)
                        else Objects.hash(string, inputTextParts)

                    override fun toString(): String =
                        when {
                            string != null -> "Content{string=$string}"
                            inputTextParts != null -> "Content{inputTextParts=$inputTextParts}"
                            _json != null -> "Content{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Content")
                        }

                    companion object {

                        @JvmStatic fun ofString(string: String) = Content(string = string)

                        @JvmStatic
                        fun ofInputTextParts(inputTextParts: List<SessionInputTextParam>) =
                            Content(inputTextParts = inputTextParts.toImmutable())
                    }

                    /**
                     * An interface that defines how to map each variant of [Content] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitString(string: String): T = unknown(JsonValue.from(string))

                        fun visitInputTextParts(inputTextParts: List<SessionInputTextParam>): T =
                            unknown(JsonValue.from(inputTextParts))

                        /**
                         * Maps an unknown variant of [Content] to a value of type [T].
                         *
                         * An instance of [Content] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * Unhandled known JSON variants reach this method as JSON values.
                         *
                         * @throws OpenAIInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OpenAIInvalidDataException("Unknown Content")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Content>(Content::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Content {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, String::class.javaObjectType)?.let {
                                            Content(string = it, _json = json)
                                        },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<List<SessionInputTextParam>>(),
                                            )
                                            ?.let { Content(inputTextParts = it, _json = json) },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Content(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Content>(Content::class) {

                        override fun serialize(
                            value: Content,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.string != null -> generator.writeObject(value.string)
                                value.inputTextParts != null ->
                                    generator.writeObject(value.inputTextParts)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Content")
                            }
                        }
                    }

                    class SessionInputTextParam
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val text: JsonField<String>,
                        private val type: JsonValue,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("text")
                            @ExcludeMissing
                            text: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                        ) : this(text, type, mutableMapOf())

                        /**
                         * The schema requires this property. Returns empty if the JSON property is
                         * missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun text(): java.util.Optional<String> = text.getOptional("text")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun textOrThrow(): String = text.getRequired("text")

                        /**
                         * The type of the object. Always `input_text`. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun type(): java.util.Optional<JsonValue> {
                            val raw = type
                            return when {
                                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                                !(raw == JsonValue.from("input_text")) ->
                                    throw OpenAIInvalidDataException("`type` is invalid")
                                else -> java.util.Optional.of(raw)
                            }
                        }

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                        @JsonProperty("type")
                        @ExcludeMissing
                        fun _type(): JsonField<JsonValue> = type

                        /**
                         * Returns the raw JSON value of [text].
                         *
                         * Unlike [text], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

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
                                "text" to this.text,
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
                             * [SessionInputTextParam].
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [SessionInputTextParam]. */
                        class Builder internal constructor() {

                            private var text: JsonField<String>? = null
                            private var type: JsonValue = JsonValue.from("input_text")
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(sessionInputTextParam: SessionInputTextParam) =
                                apply {
                                    text = sessionInputTextParam.text
                                    type = sessionInputTextParam.type
                                    additionalProperties =
                                        sessionInputTextParam.additionalProperties.toMutableMap()
                                }

                            fun text(text: String) = text(JsonField.of(text))

                            /**
                             * Sets [Builder.text] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.text] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun text(text: JsonField<String>) = apply { this.text = text }

                            /**
                             * Sets the field to an arbitrary JSON value.
                             *
                             * It is usually unnecessary to call this method because the field
                             * defaults to the following:
                             * ```java
                             * JsonValue.from("input_text")
                             * ```
                             *
                             * This method is primarily for setting the field to an undocumented or
                             * not yet supported value.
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
                             * Returns an immutable instance of [SessionInputTextParam].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): SessionInputTextParam =
                                SessionInputTextParam(
                                    checkRequired("text", text),
                                    type,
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
                        fun validate(): SessionInputTextParam = apply {
                            if (validated) {
                                return@apply
                            }

                            textOrThrow()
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
                            (if (text.asKnown().isPresent) 1 else 0) +
                                type.let { if (it == JsonValue.from("input_text")) 1 else 0 }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is SessionInputTextParam &&
                                text == other.text &&
                                type == other.type &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(text, type, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "SessionInputTextParam{text=$text, type=$type, additionalProperties=$additionalProperties}"
                    }
                }

                /** The type of a message item. */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val MESSAGE = of("message")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        MESSAGE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        MESSAGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            MESSAGE -> Value.MESSAGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            MESSAGE -> Known.MESSAGE
                            else -> throw OpenAIInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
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
                    fun validate(): Type = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SessionMessageParamDeveloper &&
                        content == other.content &&
                        role == other.role &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(content, role, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "SessionMessageParamDeveloper{content=$content, role=$role, type=$type, additionalProperties=$additionalProperties}"
            }

            class SessionMessageParamAssistant
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val content: JsonField<Content>,
                private val role: JsonValue,
                private val phase: JsonField<Phase>,
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("content")
                    @ExcludeMissing
                    content: JsonField<Content> = JsonMissing.of(),
                    @JsonProperty("role") @ExcludeMissing role: JsonValue = JsonMissing.of(),
                    @JsonProperty("phase")
                    @ExcludeMissing
                    phase: JsonField<Phase> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                ) : this(content, role, phase, type, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun content(): java.util.Optional<Content> = content.getOptional("content")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun contentOrThrow(): Content = content.getRequired("content")

                /**
                 * The type of the object. Always `assistant`. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun role(): java.util.Optional<JsonValue> {
                    val raw = role
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("assistant")) ->
                            throw OpenAIInvalidDataException("`role` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun roleOrThrow(): JsonValue = role().orElseGet { role.getRequired("role") }

                @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<JsonValue> = role

                /**
                 * The phase of an assistant message. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun phase(): java.util.Optional<Phase> = phase.getOptional("phase")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun phaseOrThrow(): Phase = phase.getRequired("phase")

                /**
                 * The type of a message item. Returns empty if the JSON property is missing or
                 * null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = JsonValue.from(type)
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("message")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue =
                    type().orElseGet { JsonValue.from(type).getRequired("type") }

                @JsonProperty("type")
                @ExcludeMissing
                fun _type(): JsonField<JsonValue> = JsonValue.from(type)

                /**
                 * Returns the raw JSON value of [content].
                 *
                 * Unlike [content], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("content")
                @ExcludeMissing
                fun _content(): JsonField<Content> = content

                /**
                 * Returns the raw JSON value of [phase].
                 *
                 * Unlike [phase], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("phase") @ExcludeMissing fun _phase(): JsonField<Phase> = phase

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
                        "content" to this.content,
                        "role" to this.role,
                        "phase" to this.phase,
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
                     * [SessionMessageParamAssistant].
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [SessionMessageParamAssistant]. */
                class Builder internal constructor() {

                    private var content: JsonField<Content>? = null
                    private var role: JsonValue = JsonValue.from("assistant")
                    private var phase: JsonField<Phase> = JsonMissing.of()
                    private var type: JsonField<Type> = JsonField.of(Type.MESSAGE)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(sessionMessageParamAssistant: SessionMessageParamAssistant) =
                        apply {
                            content = sessionMessageParamAssistant.content
                            role = sessionMessageParamAssistant.role
                            phase = sessionMessageParamAssistant.phase
                            type = sessionMessageParamAssistant.type
                            additionalProperties =
                                sessionMessageParamAssistant.additionalProperties.toMutableMap()
                        }

                    fun content(content: Content) = content(JsonField.of(content))

                    /**
                     * Sets [Builder.content] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.content] with a well-typed [Content] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun content(content: JsonField<Content>) = apply { this.content = content }

                    /** Alias for calling [content] with `Content.ofString(string)`. */
                    fun content(string: String) = content(Content.ofString(string))

                    /**
                     * Alias for calling [content] with `Content.ofInputTextParts(inputTextParts)`.
                     */
                    fun contentOfInputTextParts(
                        inputTextParts: List<Content.SessionInputTextParam>
                    ) = content(Content.ofInputTextParts(inputTextParts))

                    /**
                     * Alias for calling [content] with
                     * `Content.ofOutputTextParts(outputTextParts)`.
                     */
                    fun contentOfOutputTextParts(
                        outputTextParts: List<Content.SessionOutputTextParam>
                    ) = content(Content.ofOutputTextParts(outputTextParts))

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("assistant")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun role(role: JsonValue) = apply { this.role = role }

                    /** The phase of an assistant message. */
                    fun phase(phase: Phase?) = phase(JsonField.ofNullable(phase))

                    /** Alias for calling [Builder.phase] with `phase.orElse(null)`. */
                    fun phase(phase: Optional<Phase>) = phase(phase.getOrNull())

                    /**
                     * Sets [Builder.phase] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.phase] with a well-typed [Phase] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun phase(phase: JsonField<Phase>) = apply { this.phase = phase }

                    /** The type of a message item. */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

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
                     * Returns an immutable instance of [SessionMessageParamAssistant].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .content()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): SessionMessageParamAssistant =
                        SessionMessageParamAssistant(
                            checkRequired("content", content),
                            role,
                            phase,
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
                fun validate(): SessionMessageParamAssistant = apply {
                    if (validated) {
                        return@apply
                    }

                    contentOrThrow().validate()
                    roleOrThrow()
                    phase().ifPresent { it.validate() }
                    type()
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
                    (content.asKnown().getOrNull()?.validity() ?: 0) +
                        role.let { if (it == JsonValue.from("assistant")) 1 else 0 } +
                        (phase.asKnown().getOrNull()?.validity() ?: 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0)

                @JsonDeserialize(using = Content.Deserializer::class)
                @JsonSerialize(using = Content.Serializer::class)
                class Content
                private constructor(
                    private val string: String? = null,
                    private val inputTextParts: List<SessionInputTextParam>? = null,
                    private val outputTextParts: List<SessionOutputTextParam>? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun inputTextParts(): Optional<List<SessionInputTextParam>> =
                        Optional.ofNullable(inputTextParts)

                    fun outputTextParts(): Optional<List<SessionOutputTextParam>> =
                        Optional.ofNullable(outputTextParts)

                    fun isString(): Boolean = string != null

                    fun isInputTextParts(): Boolean = inputTextParts != null

                    fun isOutputTextParts(): Boolean = outputTextParts != null

                    fun asString(): String = string.getOrThrow("string")

                    fun asInputTextParts(): List<SessionInputTextParam> =
                        inputTextParts.getOrThrow("inputTextParts")

                    fun asOutputTextParts(): List<SessionOutputTextParam> =
                        outputTextParts.getOrThrow("outputTextParts")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import com.openai.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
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
                            inputTextParts != null -> visitor.visitInputTextParts(inputTextParts)
                            outputTextParts != null -> visitor.visitOutputTextParts(outputTextParts)
                            else -> visitor.unknown(_json)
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
                    fun validate(): Content = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitString(string: String) {}

                                override fun visitInputTextParts(
                                    inputTextParts: List<SessionInputTextParam>
                                ) {
                                    inputTextParts.forEach { it.validate() }
                                }

                                override fun visitOutputTextParts(
                                    outputTextParts: List<SessionOutputTextParam>
                                ) {
                                    outputTextParts.forEach { it.validate() }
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

                                override fun visitInputTextParts(
                                    inputTextParts: List<SessionInputTextParam>
                                ) = inputTextParts.sumOf { it.validity().toInt() }

                                override fun visitOutputTextParts(
                                    outputTextParts: List<SessionOutputTextParam>
                                ) = outputTextParts.sumOf { it.validity().toInt() }

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Content &&
                            string == other.string &&
                            inputTextParts == other.inputTextParts &&
                            outputTextParts == other.outputTextParts &&
                            (string != null ||
                                inputTextParts != null ||
                                outputTextParts != null ||
                                _json == other._json)
                    }

                    override fun hashCode(): Int =
                        if (string == null && inputTextParts == null && outputTextParts == null)
                            Objects.hash(_json)
                        else Objects.hash(string, inputTextParts, outputTextParts)

                    override fun toString(): String =
                        when {
                            string != null -> "Content{string=$string}"
                            inputTextParts != null -> "Content{inputTextParts=$inputTextParts}"
                            outputTextParts != null -> "Content{outputTextParts=$outputTextParts}"
                            _json != null -> "Content{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Content")
                        }

                    companion object {

                        @JvmStatic fun ofString(string: String) = Content(string = string)

                        @JvmStatic
                        fun ofInputTextParts(inputTextParts: List<SessionInputTextParam>) =
                            Content(inputTextParts = inputTextParts.toImmutable())

                        @JvmStatic
                        fun ofOutputTextParts(outputTextParts: List<SessionOutputTextParam>) =
                            Content(outputTextParts = outputTextParts.toImmutable())
                    }

                    /**
                     * An interface that defines how to map each variant of [Content] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitString(string: String): T = unknown(JsonValue.from(string))

                        fun visitInputTextParts(inputTextParts: List<SessionInputTextParam>): T =
                            unknown(JsonValue.from(inputTextParts))

                        fun visitOutputTextParts(outputTextParts: List<SessionOutputTextParam>): T =
                            unknown(JsonValue.from(outputTextParts))

                        /**
                         * Maps an unknown variant of [Content] to a value of type [T].
                         *
                         * An instance of [Content] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * Unhandled known JSON variants reach this method as JSON values.
                         *
                         * @throws OpenAIInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OpenAIInvalidDataException("Unknown Content")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Content>(Content::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Content {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, String::class.javaObjectType)?.let {
                                            Content(string = it, _json = json)
                                        },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<List<SessionInputTextParam>>(),
                                            )
                                            ?.let { Content(inputTextParts = it, _json = json) },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<List<SessionOutputTextParam>>(),
                                            )
                                            ?.let { Content(outputTextParts = it, _json = json) },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Content(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Content>(Content::class) {

                        override fun serialize(
                            value: Content,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.string != null -> generator.writeObject(value.string)
                                value.inputTextParts != null ->
                                    generator.writeObject(value.inputTextParts)
                                value.outputTextParts != null ->
                                    generator.writeObject(value.outputTextParts)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Content")
                            }
                        }
                    }

                    class SessionInputTextParam
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val text: JsonField<String>,
                        private val type: JsonValue,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("text")
                            @ExcludeMissing
                            text: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                        ) : this(text, type, mutableMapOf())

                        /**
                         * The schema requires this property. Returns empty if the JSON property is
                         * missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun text(): java.util.Optional<String> = text.getOptional("text")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun textOrThrow(): String = text.getRequired("text")

                        /**
                         * The type of the object. Always `input_text`. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun type(): java.util.Optional<JsonValue> {
                            val raw = type
                            return when {
                                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                                !(raw == JsonValue.from("input_text")) ->
                                    throw OpenAIInvalidDataException("`type` is invalid")
                                else -> java.util.Optional.of(raw)
                            }
                        }

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                        @JsonProperty("type")
                        @ExcludeMissing
                        fun _type(): JsonField<JsonValue> = type

                        /**
                         * Returns the raw JSON value of [text].
                         *
                         * Unlike [text], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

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
                                "text" to this.text,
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
                             * [SessionInputTextParam].
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [SessionInputTextParam]. */
                        class Builder internal constructor() {

                            private var text: JsonField<String>? = null
                            private var type: JsonValue = JsonValue.from("input_text")
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(sessionInputTextParam: SessionInputTextParam) =
                                apply {
                                    text = sessionInputTextParam.text
                                    type = sessionInputTextParam.type
                                    additionalProperties =
                                        sessionInputTextParam.additionalProperties.toMutableMap()
                                }

                            fun text(text: String) = text(JsonField.of(text))

                            /**
                             * Sets [Builder.text] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.text] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun text(text: JsonField<String>) = apply { this.text = text }

                            /**
                             * Sets the field to an arbitrary JSON value.
                             *
                             * It is usually unnecessary to call this method because the field
                             * defaults to the following:
                             * ```java
                             * JsonValue.from("input_text")
                             * ```
                             *
                             * This method is primarily for setting the field to an undocumented or
                             * not yet supported value.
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
                             * Returns an immutable instance of [SessionInputTextParam].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): SessionInputTextParam =
                                SessionInputTextParam(
                                    checkRequired("text", text),
                                    type,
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
                        fun validate(): SessionInputTextParam = apply {
                            if (validated) {
                                return@apply
                            }

                            textOrThrow()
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
                            (if (text.asKnown().isPresent) 1 else 0) +
                                type.let { if (it == JsonValue.from("input_text")) 1 else 0 }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is SessionInputTextParam &&
                                text == other.text &&
                                type == other.type &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(text, type, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "SessionInputTextParam{text=$text, type=$type, additionalProperties=$additionalProperties}"
                    }

                    class SessionOutputTextParam
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val text: JsonField<String>,
                        private val type: JsonValue,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("text")
                            @ExcludeMissing
                            text: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                        ) : this(text, type, mutableMapOf())

                        /**
                         * The schema requires this property. Returns empty if the JSON property is
                         * missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun text(): java.util.Optional<String> = text.getOptional("text")

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun textOrThrow(): String = text.getRequired("text")

                        /**
                         * The type of the object. Always `output_text`. The schema requires this
                         * property. Returns empty if the JSON property is missing or null.
                         *
                         * @throws OpenAIInvalidDataException if the value has an unexpected type.
                         */
                        fun type(): java.util.Optional<JsonValue> {
                            val raw = type
                            return when {
                                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                                !(raw == JsonValue.from("output_text")) ->
                                    throw OpenAIInvalidDataException("`type` is invalid")
                                else -> java.util.Optional.of(raw)
                            }
                        }

                        /**
                         * Returns the value or throws [OpenAIInvalidDataException] if it is
                         * missing, null, or invalid.
                         */
                        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                        @JsonProperty("type")
                        @ExcludeMissing
                        fun _type(): JsonField<JsonValue> = type

                        /**
                         * Returns the raw JSON value of [text].
                         *
                         * Unlike [text], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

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
                                "text" to this.text,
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
                             * [SessionOutputTextParam].
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [SessionOutputTextParam]. */
                        class Builder internal constructor() {

                            private var text: JsonField<String>? = null
                            private var type: JsonValue = JsonValue.from("output_text")
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(sessionOutputTextParam: SessionOutputTextParam) =
                                apply {
                                    text = sessionOutputTextParam.text
                                    type = sessionOutputTextParam.type
                                    additionalProperties =
                                        sessionOutputTextParam.additionalProperties.toMutableMap()
                                }

                            fun text(text: String) = text(JsonField.of(text))

                            /**
                             * Sets [Builder.text] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.text] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun text(text: JsonField<String>) = apply { this.text = text }

                            /**
                             * Sets the field to an arbitrary JSON value.
                             *
                             * It is usually unnecessary to call this method because the field
                             * defaults to the following:
                             * ```java
                             * JsonValue.from("output_text")
                             * ```
                             *
                             * This method is primarily for setting the field to an undocumented or
                             * not yet supported value.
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
                             * Returns an immutable instance of [SessionOutputTextParam].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .text()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): SessionOutputTextParam =
                                SessionOutputTextParam(
                                    checkRequired("text", text),
                                    type,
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
                        fun validate(): SessionOutputTextParam = apply {
                            if (validated) {
                                return@apply
                            }

                            textOrThrow()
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
                            (if (text.asKnown().isPresent) 1 else 0) +
                                type.let { if (it == JsonValue.from("output_text")) 1 else 0 }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is SessionOutputTextParam &&
                                text == other.text &&
                                type == other.type &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(text, type, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "SessionOutputTextParam{text=$text, type=$type, additionalProperties=$additionalProperties}"
                    }
                }

                /** The phase of an assistant message. */
                class Phase @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        /** Commentary produced while the agent works. */
                        @JvmField val COMMENTARY = of("commentary")

                        /** The agent's final answer. */
                        @JvmField val FINAL_ANSWER = of("final_answer")

                        @JvmStatic fun of(value: String) = Phase(JsonField.of(value))
                    }

                    /** An enum containing [Phase]'s known values. */
                    enum class Known {
                        /** Commentary produced while the agent works. */
                        COMMENTARY,
                        /** The agent's final answer. */
                        FINAL_ANSWER,
                    }

                    /**
                     * An enum containing [Phase]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Phase] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        /** Commentary produced while the agent works. */
                        COMMENTARY,
                        /** The agent's final answer. */
                        FINAL_ANSWER,
                        /**
                         * An enum member indicating that [Phase] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            COMMENTARY -> Value.COMMENTARY
                            FINAL_ANSWER -> Value.FINAL_ANSWER
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            COMMENTARY -> Known.COMMENTARY
                            FINAL_ANSWER -> Known.FINAL_ANSWER
                            else -> throw OpenAIInvalidDataException("Unknown Phase: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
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
                    fun validate(): Phase = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Phase && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** The type of a message item. */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val MESSAGE = of("message")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        MESSAGE
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        MESSAGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            MESSAGE -> Value.MESSAGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            MESSAGE -> Known.MESSAGE
                            else -> throw OpenAIInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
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
                    fun validate(): Type = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SessionMessageParamAssistant &&
                        content == other.content &&
                        role == other.role &&
                        phase == other.phase &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(content, role, phase, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "SessionMessageParamAssistant{content=$content, role=$role, phase=$phase, type=$type, additionalProperties=$additionalProperties}"
            }

            /**
             * A historical call. If a result is supplied, it must follow the call and use its ID.
             */
            class FunctionCall
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val arguments: JsonField<String>,
                private val callId: JsonField<String>,
                private val name: JsonField<String>,
                private val type: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("arguments")
                    @ExcludeMissing
                    arguments: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("call_id")
                    @ExcludeMissing
                    callId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                ) : this(arguments, callId, name, type, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun arguments(): java.util.Optional<String> = arguments.getOptional("arguments")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun argumentsOrThrow(): String = arguments.getRequired("arguments")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun callId(): java.util.Optional<String> = callId.getOptional("call_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun callIdOrThrow(): String = callId.getRequired("call_id")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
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
                 * The type of the object. Always `function_call`. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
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
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                /**
                 * Returns the raw JSON value of [arguments].
                 *
                 * Unlike [arguments], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("arguments")
                @ExcludeMissing
                fun _arguments(): JsonField<String> = arguments

                /**
                 * Returns the raw JSON value of [callId].
                 *
                 * Unlike [callId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("call_id") @ExcludeMissing fun _callId(): JsonField<String> = callId

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
                        "call_id" to this.callId,
                        "name" to this.name,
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
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FunctionCall]. */
                class Builder internal constructor() {

                    private var arguments: JsonField<String>? = null
                    private var callId: JsonField<String>? = null
                    private var name: JsonField<String>? = null
                    private var type: JsonValue = JsonValue.from("function_call")
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(functionCall: FunctionCall) = apply {
                        arguments = functionCall.arguments
                        callId = functionCall.callId
                        name = functionCall.name
                        type = functionCall.type
                        additionalProperties = functionCall.additionalProperties.toMutableMap()
                    }

                    fun arguments(arguments: String) = arguments(JsonField.of(arguments))

                    /**
                     * Sets [Builder.arguments] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.arguments] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun arguments(arguments: JsonField<String>) = apply {
                        this.arguments = arguments
                    }

                    fun callId(callId: String) = callId(JsonField.of(callId))

                    /**
                     * Sets [Builder.callId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.callId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun callId(callId: JsonField<String>) = apply { this.callId = callId }

                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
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
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FunctionCall =
                        FunctionCall(
                            checkRequired("arguments", arguments),
                            checkRequired("callId", callId),
                            checkRequired("name", name),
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
                fun validate(): FunctionCall = apply {
                    if (validated) {
                        return@apply
                    }

                    argumentsOrThrow()
                    callIdOrThrow()
                    nameOrThrow()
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
                    (if (arguments.asKnown().isPresent) 1 else 0) +
                        (if (callId.asKnown().isPresent) 1 else 0) +
                        (if (name.asKnown().isPresent) 1 else 0) +
                        type.let { if (it == JsonValue.from("function_call")) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FunctionCall &&
                        arguments == other.arguments &&
                        callId == other.callId &&
                        name == other.name &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(arguments, callId, name, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FunctionCall{arguments=$arguments, callId=$callId, name=$name, type=$type, additionalProperties=$additionalProperties}"
            }

            class FunctionCallOutput
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val callId: JsonField<String>,
                private val output: JsonField<String>,
                private val type: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("call_id")
                    @ExcludeMissing
                    callId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("output")
                    @ExcludeMissing
                    output: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                ) : this(callId, output, type, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun callId(): java.util.Optional<String> = callId.getOptional("call_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun callIdOrThrow(): String = callId.getRequired("call_id")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun output(): java.util.Optional<String> = output.getOptional("output")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun outputOrThrow(): String = output.getRequired("output")

                /**
                 * The type of the object. Always `function_call_output`. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = type
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("function_call_output")) ->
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
                 * Returns the raw JSON value of [callId].
                 *
                 * Unlike [callId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("call_id") @ExcludeMissing fun _callId(): JsonField<String> = callId

                /**
                 * Returns the raw JSON value of [output].
                 *
                 * Unlike [output], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("output") @ExcludeMissing fun _output(): JsonField<String> = output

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
                        "call_id" to this.callId,
                        "output" to this.output,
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
                     * [FunctionCallOutput].
                     *
                     * The following fields are required:
                     * ```java
                     * .callId()
                     * .output()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FunctionCallOutput]. */
                class Builder internal constructor() {

                    private var callId: JsonField<String>? = null
                    private var output: JsonField<String>? = null
                    private var type: JsonValue = JsonValue.from("function_call_output")
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(functionCallOutput: FunctionCallOutput) = apply {
                        callId = functionCallOutput.callId
                        output = functionCallOutput.output
                        type = functionCallOutput.type
                        additionalProperties =
                            functionCallOutput.additionalProperties.toMutableMap()
                    }

                    fun callId(callId: String) = callId(JsonField.of(callId))

                    /**
                     * Sets [Builder.callId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.callId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun callId(callId: JsonField<String>) = apply { this.callId = callId }

                    fun output(output: String) = output(JsonField.of(output))

                    /**
                     * Sets [Builder.output] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.output] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun output(output: JsonField<String>) = apply { this.output = output }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("function_call_output")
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
                     * Returns an immutable instance of [FunctionCallOutput].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .callId()
                     * .output()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FunctionCallOutput =
                        FunctionCallOutput(
                            checkRequired("callId", callId),
                            checkRequired("output", output),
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
                fun validate(): FunctionCallOutput = apply {
                    if (validated) {
                        return@apply
                    }

                    callIdOrThrow()
                    outputOrThrow()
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
                        (if (output.asKnown().isPresent) 1 else 0) +
                        type.let { if (it == JsonValue.from("function_call_output")) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FunctionCallOutput &&
                        callId == other.callId &&
                        output == other.output &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(callId, output, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FunctionCallOutput{callId=$callId, output=$output, type=$type, additionalProperties=$additionalProperties}"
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
