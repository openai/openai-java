// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Compact a conversation. Returns a compacted response object.
 *
 * Learn when and how to compact long-running conversations in the
 * [conversation state guide](https://developers.openai.com/api/docs/guides/conversation-state#managing-the-context-window).
 * For ZDR-compatible compaction details, see
 * [Compaction (advanced)](https://developers.openai.com/api/docs/guides/conversation-state#compaction-advanced).
 */
class ResponseCompactParams
private constructor(
    private val betas: List<Beta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun betas(): Optional<List<Beta>> = Optional.ofNullable(betas)

    /** @see Body.model */
    fun model(): java.util.Optional<Model> = body.model()

    /** @see Body.modelOrThrow */
    fun modelOrThrow(): Model = body.modelOrThrow()

    /** @see Body.image */
    fun image(): java.util.Optional<Image> = body.image()

    /** @see Body.imageOrThrow */
    fun imageOrThrow(): Image = body.imageOrThrow()

    /** @see Body.input */
    fun input(): java.util.Optional<Input> = body.input()

    /** @see Body.inputOrThrow */
    fun inputOrThrow(): Input = body.inputOrThrow()

    /** @see Body.instructions */
    @Deprecated("deprecated") fun instructions(): java.util.Optional<String> = body.instructions()

    /** @see Body.instructionsOrThrow */
    @Deprecated("deprecated") fun instructionsOrThrow(): String = body.instructionsOrThrow()

    /** @see Body.previousResponseId */
    fun previousResponseId(): java.util.Optional<String> = body.previousResponseId()

    /** @see Body.previousResponseIdOrThrow */
    fun previousResponseIdOrThrow(): String = body.previousResponseIdOrThrow()

    /** @see Body.promptCacheKey */
    fun promptCacheKey(): java.util.Optional<String> = body.promptCacheKey()

    /** @see Body.promptCacheKeyOrThrow */
    fun promptCacheKeyOrThrow(): String = body.promptCacheKeyOrThrow()

    /** @see Body.promptCacheOptions */
    fun promptCacheOptions(): java.util.Optional<PromptCacheOptions> = body.promptCacheOptions()

    /** @see Body.promptCacheOptionsOrThrow */
    fun promptCacheOptionsOrThrow(): PromptCacheOptions = body.promptCacheOptionsOrThrow()

    /** @see Body.promptCacheRetention */
    @Deprecated("deprecated")
    fun promptCacheRetention(): java.util.Optional<PromptCacheRetention> =
        body.promptCacheRetention()

    /** @see Body.promptCacheRetentionOrThrow */
    @Deprecated("deprecated")
    fun promptCacheRetentionOrThrow(): PromptCacheRetention = body.promptCacheRetentionOrThrow()

    /** @see Body.reasoning */
    fun reasoning(): java.util.Optional<Reasoning> = body.reasoning()

    /** @see Body.reasoningOrThrow */
    fun reasoningOrThrow(): Reasoning = body.reasoningOrThrow()

    /** @see Body.safetyIdentifier */
    fun safetyIdentifier(): java.util.Optional<String> = body.safetyIdentifier()

    /** @see Body.safetyIdentifierOrThrow */
    fun safetyIdentifierOrThrow(): String = body.safetyIdentifierOrThrow()

    /** @see Body.serviceTier */
    fun serviceTier(): java.util.Optional<ServiceTier> = body.serviceTier()

    /** @see Body.serviceTierOrThrow */
    fun serviceTierOrThrow(): ServiceTier = body.serviceTierOrThrow()

    /** @see Body.tools */
    fun tools(): java.util.Optional<List<BetaTool>> = body.tools()

    /** @see Body.toolsOrThrow */
    fun toolsOrThrow(): List<BetaTool> = body.toolsOrThrow()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = body._model()

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _image(): JsonField<Image> = body._image()

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _input(): JsonField<Input> = body._input()

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated") fun _instructions(): JsonField<String> = body._instructions()

    /**
     * Returns the raw JSON value of [previousResponseId].
     *
     * Unlike [previousResponseId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _previousResponseId(): JsonField<String> = body._previousResponseId()

    /**
     * Returns the raw JSON value of [promptCacheKey].
     *
     * Unlike [promptCacheKey], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _promptCacheKey(): JsonField<String> = body._promptCacheKey()

    /**
     * Returns the raw JSON value of [promptCacheOptions].
     *
     * Unlike [promptCacheOptions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _promptCacheOptions(): JsonField<PromptCacheOptions> = body._promptCacheOptions()

    /**
     * Returns the raw JSON value of [promptCacheRetention].
     *
     * Unlike [promptCacheRetention], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @Deprecated("deprecated")
    fun _promptCacheRetention(): JsonField<PromptCacheRetention> = body._promptCacheRetention()

    /**
     * Returns the raw JSON value of [reasoning].
     *
     * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _reasoning(): JsonField<Reasoning> = body._reasoning()

    /**
     * Returns the raw JSON value of [safetyIdentifier].
     *
     * Unlike [safetyIdentifier], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _safetyIdentifier(): JsonField<String> = body._safetyIdentifier()

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _serviceTier(): JsonField<ServiceTier> = body._serviceTier()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<BetaTool>> = body._tools()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ResponseCompactParams].
         *
         * The following fields are required:
         * ```java
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResponseCompactParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<Beta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(responseCompactParams: ResponseCompactParams) = apply {
            betas = responseCompactParams.betas?.toMutableList()
            body = responseCompactParams.body.toBuilder()
            additionalHeaders = responseCompactParams.additionalHeaders.toBuilder()
            additionalQueryParams = responseCompactParams.additionalQueryParams.toBuilder()
        }

        fun betas(betas: List<Beta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<Beta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [Beta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: Beta) = apply { betas = (betas ?: mutableListOf()).apply { add(beta) } }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [model]
         * - [image]
         * - [input]
         * - [instructions]
         * - [previousResponseId]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range
         * of models with different capabilities, performance characteristics, and price points.
         * Refer to the [model guide](https://developers.openai.com/api/docs/models) to browse and
         * compare available models.
         *
         * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit
         * model ID approved for your project.
         */
        fun model(model: Model?) = apply { body.model(model) }

        /** Alias for calling [Builder.model] with `model.orElse(null)`. */
        fun model(model: Optional<Model>) = model(model.getOrNull())

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { body.model(model) }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = apply { body.model(value) }

        /** Request level image options. */
        fun image(image: Image) = apply { body.image(image) }

        /**
         * Sets [Builder.image] to an arbitrary JSON value.
         *
         * You should usually call [Builder.image] with a well-typed [Image] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: JsonField<Image>) = apply { body.image(image) }

        /**
         * Text, image, file, audio, or video inputs used to generate a response. You can include
         * audio in user messages and in function and custom tool outputs. For each `input_audio`
         * part, supply exactly one of `audio_url` (a base64 data URL) or `file_id` (an uploaded
         * audio file). Remote audio URLs are not supported. For video, set the same `execution` on
         * `video_read` and each new `input_video_reference`. Use `file_id` for server execution or
         * `video_id` for client execution.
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
         * Alias for calling [input] with `Input.ofBetaResponseInputItems(betaResponseInputItems)`.
         */
        fun inputOfBetaResponseInputItems(betaResponseInputItems: List<BetaResponseInputItem>) =
            apply {
                body.inputOfBetaResponseInputItems(betaResponseInputItems)
            }

        /** Alias for calling [input] with `Input.ofMediaInputItemList(mediaInputItemList)`. */
        fun inputOfMediaInputItemList(mediaInputItemList: List<BetaResponseMediaInputItem>) =
            apply {
                body.inputOfMediaInputItemList(mediaInputItemList)
            }

        /**
         * A system (or developer) message inserted into the model's context. When used along with
         * `previous_response_id`, the instructions from a previous response will not be carried
         * over to the next response. This makes it simple to swap out system (or developer)
         * messages in new responses.
         */
        @Deprecated("deprecated")
        fun instructions(instructions: String?) = apply { body.instructions(instructions) }

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        @Deprecated("deprecated")
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        @Deprecated("deprecated")
        fun instructions(instructions: JsonField<String>) = apply {
            body.instructions(instructions)
        }

        /**
         * The unique ID of the previous response to the model. Use this to create multi-turn
         * conversations. Learn more about
         * [conversation state](https://developers.openai.com/api/docs/guides/conversation-state).
         * Cannot be used in conjunction with `conversation`.
         */
        fun previousResponseId(previousResponseId: String?) = apply {
            body.previousResponseId(previousResponseId)
        }

        /**
         * Alias for calling [Builder.previousResponseId] with `previousResponseId.orElse(null)`.
         */
        fun previousResponseId(previousResponseId: Optional<String>) =
            previousResponseId(previousResponseId.getOrNull())

        /**
         * Sets [Builder.previousResponseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.previousResponseId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun previousResponseId(previousResponseId: JsonField<String>) = apply {
            body.previousResponseId(previousResponseId)
        }

        /** A key to use when reading from or writing to the prompt cache. */
        fun promptCacheKey(promptCacheKey: String?) = apply { body.promptCacheKey(promptCacheKey) }

        /** Alias for calling [Builder.promptCacheKey] with `promptCacheKey.orElse(null)`. */
        fun promptCacheKey(promptCacheKey: Optional<String>) =
            promptCacheKey(promptCacheKey.getOrNull())

        /**
         * Sets [Builder.promptCacheKey] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCacheKey] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun promptCacheKey(promptCacheKey: JsonField<String>) = apply {
            body.promptCacheKey(promptCacheKey)
        }

        /**
         * Options for prompt caching. Supported for `gpt-5.6` and later models. By default, OpenAI
         * automatically chooses one implicit cache breakpoint. You can add explicit breakpoints to
         * content blocks with `prompt_cache_breakpoint`. Each request can write up to four
         * breakpoints. For cache matching, OpenAI considers up to the latest 80 breakpoints in the
         * conversation, without a content-block lookback limit. Set `mode` to `explicit` to disable
         * the implicit breakpoint. The `ttl` defaults to `30m`. Supported lifetimes depend on the
         * API. See the
         * [prompt caching guide](https://developers.openai.com/api/docs/guides/prompt-caching) for
         * current details.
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

        /** How long to retain a prompt cache entry created by this request. */
        @Deprecated("deprecated")
        fun promptCacheRetention(promptCacheRetention: PromptCacheRetention?) = apply {
            body.promptCacheRetention(promptCacheRetention)
        }

        /**
         * Alias for calling [Builder.promptCacheRetention] with
         * `promptCacheRetention.orElse(null)`.
         */
        @Deprecated("deprecated")
        fun promptCacheRetention(promptCacheRetention: Optional<PromptCacheRetention>) =
            promptCacheRetention(promptCacheRetention.getOrNull())

        /**
         * Sets [Builder.promptCacheRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCacheRetention] with a well-typed
         * [PromptCacheRetention] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        @Deprecated("deprecated")
        fun promptCacheRetention(promptCacheRetention: JsonField<PromptCacheRetention>) = apply {
            body.promptCacheRetention(promptCacheRetention)
        }

        /** Configuration options for reasoning behavior. */
        fun reasoning(reasoning: Reasoning?) = apply { body.reasoning(reasoning) }

        /** Alias for calling [Builder.reasoning] with `reasoning.orElse(null)`. */
        fun reasoning(reasoning: Optional<Reasoning>) = reasoning(reasoning.getOrNull())

        /**
         * Sets [Builder.reasoning] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasoning] with a well-typed [Reasoning] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reasoning(reasoning: JsonField<Reasoning>) = apply { body.reasoning(reasoning) }

        /** A stable identifier used for safety monitoring and abuse detection. */
        fun safetyIdentifier(safetyIdentifier: String?) = apply {
            body.safetyIdentifier(safetyIdentifier)
        }

        /** Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`. */
        fun safetyIdentifier(safetyIdentifier: Optional<String>) =
            safetyIdentifier(safetyIdentifier.getOrNull())

        /**
         * Sets [Builder.safetyIdentifier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safetyIdentifier(safetyIdentifier: JsonField<String>) = apply {
            body.safetyIdentifier(safetyIdentifier)
        }

        /**
         * Specifies the processing type used for serving the request. - If set to 'auto', then the
         * request will be processed with the service tier configured in the Project settings.
         * Unless otherwise configured, the Project will use 'default'. - If set to 'default', then
         * the request will be processed with the standard pricing and performance for the selected
         * model. - If set to
         * '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then the request
         * will be processed with the Flex Processing service tier. - To opt-in to
         * [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at the request
         * level, include the `service_tier=fast` or `service_tier=priority` parameter for Responses
         * or Chat Completions. For models with a dedicated Fast tier, either value resolves to
         * `service_tier=fast`; for other models, either value resolves to
         * `service_tier=priority`. - When not set, the default behavior is 'auto'. When the
         * `service_tier` parameter is set, the response body will include the `service_tier` value
         * based on the processing mode actually used to serve the request. This response value may
         * be different from the value set in the parameter.
         */
        fun serviceTier(serviceTier: ServiceTier?) = apply { body.serviceTier(serviceTier) }

        /** Alias for calling [Builder.serviceTier] with `serviceTier.orElse(null)`. */
        fun serviceTier(serviceTier: Optional<ServiceTier>) = serviceTier(serviceTier.getOrNull())

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed [ServiceTier] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun serviceTier(serviceTier: JsonField<ServiceTier>) = apply {
            body.serviceTier(serviceTier)
        }

        /** A list of tools that the model may call while generating the response. */
        fun tools(tools: List<BetaTool>?) = apply { body.tools(tools) }

        /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
        fun tools(tools: Optional<List<BetaTool>>) = tools(tools.getOrNull())

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<BetaTool>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tools(tools: JsonField<List<BetaTool>>) = apply { body.tools(tools) }

        /**
         * Adds a single [BetaTool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaTool) = apply { body.addTool(tool) }

        /** Alias for calling [addTool] with `BetaTool.ofFunction(function)`. */
        fun addTool(function: BetaFunctionTool) = apply { body.addTool(function) }

        /** Alias for calling [addTool] with `BetaTool.ofFileSearch(fileSearch)`. */
        fun addTool(fileSearch: BetaFileSearchTool) = apply { body.addTool(fileSearch) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaFileSearchTool.builder()
         *     .vectorStoreIds(vectorStoreIds)
         *     .build()
         * ```
         */
        fun addFileSearchTool(vectorStoreIds: List<String>) = apply {
            body.addFileSearchTool(vectorStoreIds)
        }

        /** Alias for calling [addTool] with `BetaTool.ofComputer(computer)`. */
        fun addTool(computer: BetaComputerTool) = apply { body.addTool(computer) }

        /** Alias for calling [addTool] with `BetaTool.ofComputerUsePreview(computerUsePreview)`. */
        fun addTool(computerUsePreview: BetaComputerUsePreviewTool) = apply {
            body.addTool(computerUsePreview)
        }

        /** Alias for calling [addTool] with `BetaTool.ofWebSearch(webSearch)`. */
        fun addTool(webSearch: BetaWebSearchTool) = apply { body.addTool(webSearch) }

        /** Alias for calling [addTool] with `BetaTool.ofMcp(mcp)`. */
        fun addTool(mcp: BetaTool.Mcp) = apply { body.addTool(mcp) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaTool.Mcp.builder()
         *     .serverLabel(serverLabel)
         *     .build()
         * ```
         */
        fun addMcpTool(serverLabel: String) = apply { body.addMcpTool(serverLabel) }

        /** Alias for calling [addTool] with `BetaTool.ofCodeInterpreter(codeInterpreter)`. */
        fun addTool(codeInterpreter: BetaTool.CodeInterpreter) = apply {
            body.addTool(codeInterpreter)
        }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaTool.CodeInterpreter.builder()
         *     .container(container)
         *     .build()
         * ```
         */
        fun addCodeInterpreterTool(container: BetaTool.CodeInterpreter.Container) = apply {
            body.addCodeInterpreterTool(container)
        }

        /**
         * Alias for calling [addCodeInterpreterTool] with
         * `BetaTool.CodeInterpreter.Container.ofString(string)`.
         */
        fun addCodeInterpreterTool(string: String) = apply { body.addCodeInterpreterTool(string) }

        /**
         * Alias for calling [addCodeInterpreterTool] with
         * `BetaTool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
         */
        fun addCodeInterpreterTool(
            codeInterpreterToolAuto: BetaTool.CodeInterpreter.Container.CodeInterpreterToolAuto
        ) = apply { body.addCodeInterpreterTool(codeInterpreterToolAuto) }

        /** Alias for calling [addTool] with `BetaTool.ofClock(clock)`. */
        fun addTool(clock: BetaClockTool) = apply { body.addTool(clock) }

        /** Alias for calling [addTool] with `BetaTool.ofProgrammaticToolCalling()`. */
        fun addToolProgrammaticToolCalling() = apply { body.addToolProgrammaticToolCalling() }

        /** Alias for calling [addTool] with `BetaTool.ofImageGeneration(imageGeneration)`. */
        fun addTool(imageGeneration: BetaTool.ImageGeneration) = apply {
            body.addTool(imageGeneration)
        }

        /** Alias for calling [addTool] with `BetaTool.ofLocalShell()`. */
        fun addToolLocalShell() = apply { body.addToolLocalShell() }

        /** Alias for calling [addTool] with `BetaTool.ofShell(shell)`. */
        fun addTool(shell: BetaFunctionShellTool) = apply { body.addTool(shell) }

        /** Alias for calling [addTool] with `BetaTool.ofCustom(custom)`. */
        fun addTool(custom: BetaCustomTool) = apply { body.addTool(custom) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaCustomTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun addCustomTool(name: String) = apply { body.addCustomTool(name) }

        /** Alias for calling [addTool] with `BetaTool.ofNamespace(namespace)`. */
        fun addTool(namespace: BetaNamespaceTool) = apply { body.addTool(namespace) }

        /** Alias for calling [addTool] with `BetaTool.ofToolSearch(toolSearch)`. */
        fun addTool(toolSearch: BetaToolSearchTool) = apply { body.addTool(toolSearch) }

        /** Alias for calling [addTool] with `BetaTool.ofWebSearchPreview(webSearchPreview)`. */
        fun addTool(webSearchPreview: BetaWebSearchPreviewTool) = apply {
            body.addTool(webSearchPreview)
        }

        /** Alias for calling [addTool] with `BetaTool.ofApplyPatch(applyPatch)`. */
        fun addTool(applyPatch: BetaApplyPatchTool) = apply { body.addTool(applyPatch) }

        /** Alias for calling [addTool] with `BetaTool.ofVideoRead(videoRead)`. */
        fun addTool(videoRead: BetaResponseVideoReadTool) = apply { body.addTool(videoRead) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaResponseVideoReadTool.builder()
         *     .execution(execution)
         *     .build()
         * ```
         */
        fun addVideoReadTool(execution: BetaResponseVideoReadTool.Execution) = apply {
            body.addVideoReadTool(execution)
        }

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
         * Returns an immutable instance of [ResponseCompactParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ResponseCompactParams =
            ResponseCompactParams(
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.forEach { put("openai-beta", it.toString()) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val model: JsonField<Model>,
        private val image: JsonField<Image>,
        private val input: JsonField<Input>,
        private val instructions: JsonField<String>,
        private val previousResponseId: JsonField<String>,
        private val promptCacheKey: JsonField<String>,
        private val promptCacheOptions: JsonField<PromptCacheOptions>,
        private val promptCacheRetention: JsonField<PromptCacheRetention>,
        private val reasoning: JsonField<Reasoning>,
        private val safetyIdentifier: JsonField<String>,
        private val serviceTier: JsonField<ServiceTier>,
        private val tools: JsonField<List<BetaTool>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("image") @ExcludeMissing image: JsonField<Image> = JsonMissing.of(),
            @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("previous_response_id")
            @ExcludeMissing
            previousResponseId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prompt_cache_key")
            @ExcludeMissing
            promptCacheKey: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prompt_cache_options")
            @ExcludeMissing
            promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of(),
            @JsonProperty("prompt_cache_retention")
            @ExcludeMissing
            promptCacheRetention: JsonField<PromptCacheRetention> = JsonMissing.of(),
            @JsonProperty("reasoning")
            @ExcludeMissing
            reasoning: JsonField<Reasoning> = JsonMissing.of(),
            @JsonProperty("safety_identifier")
            @ExcludeMissing
            safetyIdentifier: JsonField<String> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<BetaTool>> = JsonMissing.of(),
        ) : this(
            model,
            image,
            input,
            instructions,
            previousResponseId,
            promptCacheKey,
            promptCacheOptions,
            promptCacheRetention,
            reasoning,
            safetyIdentifier,
            serviceTier,
            tools,
            mutableMapOf(),
        )

        /**
         * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range
         * of models with different capabilities, performance characteristics, and price points.
         * Refer to the [model guide](https://developers.openai.com/api/docs/models) to browse and
         * compare available models.
         *
         * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit
         * model ID approved for your project. The schema requires this property. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun model(): java.util.Optional<Model> = model.getOptional("model")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelOrThrow(): Model = model.getRequired("model")

        /**
         * Request level image options. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun image(): java.util.Optional<Image> = image.getOptional("image")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun imageOrThrow(): Image = image.getRequired("image")

        /**
         * Text, image, file, audio, or video inputs used to generate a response. You can include
         * audio in user messages and in function and custom tool outputs. For each `input_audio`
         * part, supply exactly one of `audio_url` (a base64 data URL) or `file_id` (an uploaded
         * audio file). Remote audio URLs are not supported. For video, set the same `execution` on
         * `video_read` and each new `input_video_reference`. Use `file_id` for server execution or
         * `video_id` for client execution. Returns empty if the JSON property is missing or null.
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
         * A system (or developer) message inserted into the model's context. When used along with
         * `previous_response_id`, the instructions from a previous response will not be carried
         * over to the next response. This makes it simple to swap out system (or developer)
         * messages in new responses. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun instructions(): java.util.Optional<String> = instructions.getOptional("instructions")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated")
        fun instructionsOrThrow(): String = instructions.getRequired("instructions")

        /**
         * The unique ID of the previous response to the model. Use this to create multi-turn
         * conversations. Learn more about
         * [conversation state](https://developers.openai.com/api/docs/guides/conversation-state).
         * Cannot be used in conjunction with `conversation`. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun previousResponseId(): java.util.Optional<String> =
            previousResponseId.getOptional("previous_response_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun previousResponseIdOrThrow(): String =
            previousResponseId.getRequired("previous_response_id")

        /**
         * A key to use when reading from or writing to the prompt cache. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun promptCacheKey(): java.util.Optional<String> =
            promptCacheKey.getOptional("prompt_cache_key")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun promptCacheKeyOrThrow(): String = promptCacheKey.getRequired("prompt_cache_key")

        /**
         * Options for prompt caching. Supported for `gpt-5.6` and later models. By default, OpenAI
         * automatically chooses one implicit cache breakpoint. You can add explicit breakpoints to
         * content blocks with `prompt_cache_breakpoint`. Each request can write up to four
         * breakpoints. For cache matching, OpenAI considers up to the latest 80 breakpoints in the
         * conversation, without a content-block lookback limit. Set `mode` to `explicit` to disable
         * the implicit breakpoint. The `ttl` defaults to `30m`. Supported lifetimes depend on the
         * API. See the
         * [prompt caching guide](https://developers.openai.com/api/docs/guides/prompt-caching) for
         * current details. Returns empty if the JSON property is missing or null.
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
         * How long to retain a prompt cache entry created by this request. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun promptCacheRetention(): java.util.Optional<PromptCacheRetention> =
            promptCacheRetention.getOptional("prompt_cache_retention")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated")
        fun promptCacheRetentionOrThrow(): PromptCacheRetention =
            promptCacheRetention.getRequired("prompt_cache_retention")

        /**
         * Configuration options for reasoning behavior. Returns empty if the JSON property is
         * missing or null.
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
         * A stable identifier used for safety monitoring and abuse detection. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun safetyIdentifier(): java.util.Optional<String> =
            safetyIdentifier.getOptional("safety_identifier")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun safetyIdentifierOrThrow(): String = safetyIdentifier.getRequired("safety_identifier")

        /**
         * Specifies the processing type used for serving the request. - If set to 'auto', then the
         * request will be processed with the service tier configured in the Project settings.
         * Unless otherwise configured, the Project will use 'default'. - If set to 'default', then
         * the request will be processed with the standard pricing and performance for the selected
         * model. - If set to
         * '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then the request
         * will be processed with the Flex Processing service tier. - To opt-in to
         * [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at the request
         * level, include the `service_tier=fast` or `service_tier=priority` parameter for Responses
         * or Chat Completions. For models with a dedicated Fast tier, either value resolves to
         * `service_tier=fast`; for other models, either value resolves to
         * `service_tier=priority`. - When not set, the default behavior is 'auto'. When the
         * `service_tier` parameter is set, the response body will include the `service_tier` value
         * based on the processing mode actually used to serve the request. This response value may
         * be different from the value set in the parameter. Returns empty if the JSON property is
         * missing or null.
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
         * A list of tools that the model may call while generating the response. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun tools(): java.util.Optional<List<BetaTool>> = tools.getOptional("tools")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun toolsOrThrow(): List<BetaTool> = tools.getRequired("tools")

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [image].
         *
         * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<Image> = image

        /**
         * Returns the raw JSON value of [input].
         *
         * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

        /**
         * Returns the raw JSON value of [instructions].
         *
         * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @Deprecated("deprecated")
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [previousResponseId].
         *
         * Unlike [previousResponseId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("previous_response_id")
        @ExcludeMissing
        fun _previousResponseId(): JsonField<String> = previousResponseId

        /**
         * Returns the raw JSON value of [promptCacheKey].
         *
         * Unlike [promptCacheKey], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prompt_cache_key")
        @ExcludeMissing
        fun _promptCacheKey(): JsonField<String> = promptCacheKey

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
         * Returns the raw JSON value of [promptCacheRetention].
         *
         * Unlike [promptCacheRetention], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("prompt_cache_retention")
        @ExcludeMissing
        fun _promptCacheRetention(): JsonField<PromptCacheRetention> = promptCacheRetention

        /**
         * Returns the raw JSON value of [reasoning].
         *
         * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reasoning")
        @ExcludeMissing
        fun _reasoning(): JsonField<Reasoning> = reasoning

        /**
         * Returns the raw JSON value of [safetyIdentifier].
         *
         * Unlike [safetyIdentifier], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("safety_identifier")
        @ExcludeMissing
        fun _safetyIdentifier(): JsonField<String> = safetyIdentifier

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
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<BetaTool>> = tools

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
                "image" to this.image,
                "input" to this.input,
                "instructions" to this.instructions,
                "previous_response_id" to this.previousResponseId,
                "prompt_cache_key" to this.promptCacheKey,
                "prompt_cache_options" to this.promptCacheOptions,
                "prompt_cache_retention" to this.promptCacheRetention,
                "reasoning" to this.reasoning,
                "safety_identifier" to this.safetyIdentifier,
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

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .model()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var model: JsonField<Model>? = null
            private var image: JsonField<Image> = JsonMissing.of()
            private var input: JsonField<Input> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var previousResponseId: JsonField<String> = JsonMissing.of()
            private var promptCacheKey: JsonField<String> = JsonMissing.of()
            private var promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of()
            private var promptCacheRetention: JsonField<PromptCacheRetention> = JsonMissing.of()
            private var reasoning: JsonField<Reasoning> = JsonMissing.of()
            private var safetyIdentifier: JsonField<String> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var tools: JsonField<MutableList<BetaTool>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                model = body.model
                image = body.image
                input = body.input
                instructions = body.instructions
                previousResponseId = body.previousResponseId
                promptCacheKey = body.promptCacheKey
                promptCacheOptions = body.promptCacheOptions
                promptCacheRetention = body.promptCacheRetention
                reasoning = body.reasoning
                safetyIdentifier = body.safetyIdentifier
                serviceTier = body.serviceTier
                tools = body.tools.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide
             * range of models with different capabilities, performance characteristics, and price
             * points. Refer to the [model guide](https://developers.openai.com/api/docs/models) to
             * browse and compare available models.
             *
             * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an
             * explicit model ID approved for your project.
             */
            fun model(model: Model?) = model(JsonField.ofNullable(model))

            /** Alias for calling [Builder.model] with `model.orElse(null)`. */
            fun model(model: Optional<Model>) = model(model.getOrNull())

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [Model] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(model: JsonField<Model>) = apply { this.model = model }

            /**
             * Sets [model] to an arbitrary [String].
             *
             * You should usually call [model] with a well-typed [Model] constant instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(value: String) = model(Model.of(value))

            /** Request level image options. */
            fun image(image: Image) = image(JsonField.of(image))

            /**
             * Sets [Builder.image] to an arbitrary JSON value.
             *
             * You should usually call [Builder.image] with a well-typed [Image] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun image(image: JsonField<Image>) = apply { this.image = image }

            /**
             * Text, image, file, audio, or video inputs used to generate a response. You can
             * include audio in user messages and in function and custom tool outputs. For each
             * `input_audio` part, supply exactly one of `audio_url` (a base64 data URL) or
             * `file_id` (an uploaded audio file). Remote audio URLs are not supported. For video,
             * set the same `execution` on `video_read` and each new `input_video_reference`. Use
             * `file_id` for server execution or `video_id` for client execution.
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
             * `Input.ofBetaResponseInputItems(betaResponseInputItems)`.
             */
            fun inputOfBetaResponseInputItems(betaResponseInputItems: List<BetaResponseInputItem>) =
                input(Input.ofBetaResponseInputItems(betaResponseInputItems))

            /** Alias for calling [input] with `Input.ofMediaInputItemList(mediaInputItemList)`. */
            fun inputOfMediaInputItemList(mediaInputItemList: List<BetaResponseMediaInputItem>) =
                input(Input.ofMediaInputItemList(mediaInputItemList))

            /**
             * A system (or developer) message inserted into the model's context. When used along
             * with `previous_response_id`, the instructions from a previous response will not be
             * carried over to the next response. This makes it simple to swap out system (or
             * developer) messages in new responses.
             */
            @Deprecated("deprecated")
            fun instructions(instructions: String?) =
                instructions(JsonField.ofNullable(instructions))

            /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
            @Deprecated("deprecated")
            fun instructions(instructions: Optional<String>) =
                instructions(instructions.getOrNull())

            /**
             * Sets [Builder.instructions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.instructions] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun instructions(instructions: JsonField<String>) = apply {
                this.instructions = instructions
            }

            /**
             * The unique ID of the previous response to the model. Use this to create multi-turn
             * conversations. Learn more about
             * [conversation state](https://developers.openai.com/api/docs/guides/conversation-state).
             * Cannot be used in conjunction with `conversation`.
             */
            fun previousResponseId(previousResponseId: String?) =
                previousResponseId(JsonField.ofNullable(previousResponseId))

            /**
             * Alias for calling [Builder.previousResponseId] with
             * `previousResponseId.orElse(null)`.
             */
            fun previousResponseId(previousResponseId: Optional<String>) =
                previousResponseId(previousResponseId.getOrNull())

            /**
             * Sets [Builder.previousResponseId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.previousResponseId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun previousResponseId(previousResponseId: JsonField<String>) = apply {
                this.previousResponseId = previousResponseId
            }

            /** A key to use when reading from or writing to the prompt cache. */
            fun promptCacheKey(promptCacheKey: String?) =
                promptCacheKey(JsonField.ofNullable(promptCacheKey))

            /** Alias for calling [Builder.promptCacheKey] with `promptCacheKey.orElse(null)`. */
            fun promptCacheKey(promptCacheKey: Optional<String>) =
                promptCacheKey(promptCacheKey.getOrNull())

            /**
             * Sets [Builder.promptCacheKey] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promptCacheKey] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun promptCacheKey(promptCacheKey: JsonField<String>) = apply {
                this.promptCacheKey = promptCacheKey
            }

            /**
             * Options for prompt caching. Supported for `gpt-5.6` and later models. By default,
             * OpenAI automatically chooses one implicit cache breakpoint. You can add explicit
             * breakpoints to content blocks with `prompt_cache_breakpoint`. Each request can write
             * up to four breakpoints. For cache matching, OpenAI considers up to the latest 80
             * breakpoints in the conversation, without a content-block lookback limit. Set `mode`
             * to `explicit` to disable the implicit breakpoint. The `ttl` defaults to `30m`.
             * Supported lifetimes depend on the API. See the
             * [prompt caching guide](https://developers.openai.com/api/docs/guides/prompt-caching)
             * for current details.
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

            /** How long to retain a prompt cache entry created by this request. */
            @Deprecated("deprecated")
            fun promptCacheRetention(promptCacheRetention: PromptCacheRetention?) =
                promptCacheRetention(JsonField.ofNullable(promptCacheRetention))

            /**
             * Alias for calling [Builder.promptCacheRetention] with
             * `promptCacheRetention.orElse(null)`.
             */
            @Deprecated("deprecated")
            fun promptCacheRetention(promptCacheRetention: Optional<PromptCacheRetention>) =
                promptCacheRetention(promptCacheRetention.getOrNull())

            /**
             * Sets [Builder.promptCacheRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promptCacheRetention] with a well-typed
             * [PromptCacheRetention] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            @Deprecated("deprecated")
            fun promptCacheRetention(promptCacheRetention: JsonField<PromptCacheRetention>) =
                apply {
                    this.promptCacheRetention = promptCacheRetention
                }

            /** Configuration options for reasoning behavior. */
            fun reasoning(reasoning: Reasoning?) = reasoning(JsonField.ofNullable(reasoning))

            /** Alias for calling [Builder.reasoning] with `reasoning.orElse(null)`. */
            fun reasoning(reasoning: Optional<Reasoning>) = reasoning(reasoning.getOrNull())

            /**
             * Sets [Builder.reasoning] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reasoning] with a well-typed [Reasoning] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reasoning(reasoning: JsonField<Reasoning>) = apply { this.reasoning = reasoning }

            /** A stable identifier used for safety monitoring and abuse detection. */
            fun safetyIdentifier(safetyIdentifier: String?) =
                safetyIdentifier(JsonField.ofNullable(safetyIdentifier))

            /**
             * Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`.
             */
            fun safetyIdentifier(safetyIdentifier: Optional<String>) =
                safetyIdentifier(safetyIdentifier.getOrNull())

            /**
             * Sets [Builder.safetyIdentifier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun safetyIdentifier(safetyIdentifier: JsonField<String>) = apply {
                this.safetyIdentifier = safetyIdentifier
            }

            /**
             * Specifies the processing type used for serving the request. - If set to 'auto', then
             * the request will be processed with the service tier configured in the Project
             * settings. Unless otherwise configured, the Project will use 'default'. - If set to
             * 'default', then the request will be processed with the standard pricing and
             * performance for the selected model. - If set to
             * '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then the
             * request will be processed with the Flex Processing service tier. - To opt-in to
             * [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at the request
             * level, include the `service_tier=fast` or `service_tier=priority` parameter for
             * Responses or Chat Completions. For models with a dedicated Fast tier, either value
             * resolves to `service_tier=fast`; for other models, either value resolves to
             * `service_tier=priority`. - When not set, the default behavior is 'auto'. When the
             * `service_tier` parameter is set, the response body will include the `service_tier`
             * value based on the processing mode actually used to serve the request. This response
             * value may be different from the value set in the parameter.
             */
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

            /** A list of tools that the model may call while generating the response. */
            fun tools(tools: List<BetaTool>?) = tools(JsonField.ofNullable(tools))

            /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
            fun tools(tools: Optional<List<BetaTool>>) = tools(tools.getOrNull())

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<BetaTool>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<BetaTool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [BetaTool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: BetaTool) = apply {
                tools =
                    (tools?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `BetaTool.ofFunction(function)`. */
            fun addTool(function: BetaFunctionTool) = addTool(BetaTool.ofFunction(function))

            /** Alias for calling [addTool] with `BetaTool.ofFileSearch(fileSearch)`. */
            fun addTool(fileSearch: BetaFileSearchTool) = addTool(BetaTool.ofFileSearch(fileSearch))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * BetaFileSearchTool.builder()
             *     .vectorStoreIds(vectorStoreIds)
             *     .build()
             * ```
             */
            fun addFileSearchTool(vectorStoreIds: List<String>) =
                addTool(BetaFileSearchTool.builder().vectorStoreIds(vectorStoreIds).build())

            /** Alias for calling [addTool] with `BetaTool.ofComputer(computer)`. */
            fun addTool(computer: BetaComputerTool) = addTool(BetaTool.ofComputer(computer))

            /**
             * Alias for calling [addTool] with `BetaTool.ofComputerUsePreview(computerUsePreview)`.
             */
            fun addTool(computerUsePreview: BetaComputerUsePreviewTool) =
                addTool(BetaTool.ofComputerUsePreview(computerUsePreview))

            /** Alias for calling [addTool] with `BetaTool.ofWebSearch(webSearch)`. */
            fun addTool(webSearch: BetaWebSearchTool) = addTool(BetaTool.ofWebSearch(webSearch))

            /** Alias for calling [addTool] with `BetaTool.ofMcp(mcp)`. */
            fun addTool(mcp: BetaTool.Mcp) = addTool(BetaTool.ofMcp(mcp))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * BetaTool.Mcp.builder()
             *     .serverLabel(serverLabel)
             *     .build()
             * ```
             */
            fun addMcpTool(serverLabel: String) =
                addTool(BetaTool.Mcp.builder().serverLabel(serverLabel).build())

            /** Alias for calling [addTool] with `BetaTool.ofCodeInterpreter(codeInterpreter)`. */
            fun addTool(codeInterpreter: BetaTool.CodeInterpreter) =
                addTool(BetaTool.ofCodeInterpreter(codeInterpreter))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * BetaTool.CodeInterpreter.builder()
             *     .container(container)
             *     .build()
             * ```
             */
            fun addCodeInterpreterTool(container: BetaTool.CodeInterpreter.Container) =
                addTool(BetaTool.CodeInterpreter.builder().container(container).build())

            /**
             * Alias for calling [addCodeInterpreterTool] with
             * `BetaTool.CodeInterpreter.Container.ofString(string)`.
             */
            fun addCodeInterpreterTool(string: String) =
                addCodeInterpreterTool(BetaTool.CodeInterpreter.Container.ofString(string))

            /**
             * Alias for calling [addCodeInterpreterTool] with
             * `BetaTool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
             */
            fun addCodeInterpreterTool(
                codeInterpreterToolAuto: BetaTool.CodeInterpreter.Container.CodeInterpreterToolAuto
            ) =
                addCodeInterpreterTool(
                    BetaTool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(
                        codeInterpreterToolAuto
                    )
                )

            /** Alias for calling [addTool] with `BetaTool.ofClock(clock)`. */
            fun addTool(clock: BetaClockTool) = addTool(BetaTool.ofClock(clock))

            /** Alias for calling [addTool] with `BetaTool.ofProgrammaticToolCalling()`. */
            fun addToolProgrammaticToolCalling() = addTool(BetaTool.ofProgrammaticToolCalling())

            /** Alias for calling [addTool] with `BetaTool.ofImageGeneration(imageGeneration)`. */
            fun addTool(imageGeneration: BetaTool.ImageGeneration) =
                addTool(BetaTool.ofImageGeneration(imageGeneration))

            /** Alias for calling [addTool] with `BetaTool.ofLocalShell()`. */
            fun addToolLocalShell() = addTool(BetaTool.ofLocalShell())

            /** Alias for calling [addTool] with `BetaTool.ofShell(shell)`. */
            fun addTool(shell: BetaFunctionShellTool) = addTool(BetaTool.ofShell(shell))

            /** Alias for calling [addTool] with `BetaTool.ofCustom(custom)`. */
            fun addTool(custom: BetaCustomTool) = addTool(BetaTool.ofCustom(custom))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * BetaCustomTool.builder()
             *     .name(name)
             *     .build()
             * ```
             */
            fun addCustomTool(name: String) = addTool(BetaCustomTool.builder().name(name).build())

            /** Alias for calling [addTool] with `BetaTool.ofNamespace(namespace)`. */
            fun addTool(namespace: BetaNamespaceTool) = addTool(BetaTool.ofNamespace(namespace))

            /** Alias for calling [addTool] with `BetaTool.ofToolSearch(toolSearch)`. */
            fun addTool(toolSearch: BetaToolSearchTool) = addTool(BetaTool.ofToolSearch(toolSearch))

            /** Alias for calling [addTool] with `BetaTool.ofWebSearchPreview(webSearchPreview)`. */
            fun addTool(webSearchPreview: BetaWebSearchPreviewTool) =
                addTool(BetaTool.ofWebSearchPreview(webSearchPreview))

            /** Alias for calling [addTool] with `BetaTool.ofApplyPatch(applyPatch)`. */
            fun addTool(applyPatch: BetaApplyPatchTool) = addTool(BetaTool.ofApplyPatch(applyPatch))

            /** Alias for calling [addTool] with `BetaTool.ofVideoRead(videoRead)`. */
            fun addTool(videoRead: BetaResponseVideoReadTool) =
                addTool(BetaTool.ofVideoRead(videoRead))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * BetaResponseVideoReadTool.builder()
             *     .execution(execution)
             *     .build()
             * ```
             */
            fun addVideoReadTool(execution: BetaResponseVideoReadTool.Execution) =
                addTool(BetaResponseVideoReadTool.builder().execution(execution).build())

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
             * .model()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("model", model),
                    image,
                    input,
                    instructions,
                    previousResponseId,
                    promptCacheKey,
                    promptCacheOptions,
                    promptCacheRetention,
                    reasoning,
                    safetyIdentifier,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            model()
            image().ifPresent { it.validate() }
            input().ifPresent { it.validate() }
            instructions()
            previousResponseId()
            promptCacheKey()
            promptCacheOptions().ifPresent { it.validate() }
            promptCacheRetention().ifPresent { it.validate() }
            reasoning().ifPresent { it.validate() }
            safetyIdentifier()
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
                (image.asKnown().getOrNull()?.validity() ?: 0) +
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (if (previousResponseId.asKnown().isPresent) 1 else 0) +
                (if (promptCacheKey.asKnown().isPresent) 1 else 0) +
                (promptCacheOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (promptCacheRetention.asKnown().getOrNull()?.validity() ?: 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (if (safetyIdentifier.asKnown().isPresent) 1 else 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                model == other.model &&
                image == other.image &&
                input == other.input &&
                instructions == other.instructions &&
                previousResponseId == other.previousResponseId &&
                promptCacheKey == other.promptCacheKey &&
                promptCacheOptions == other.promptCacheOptions &&
                promptCacheRetention == other.promptCacheRetention &&
                reasoning == other.reasoning &&
                safetyIdentifier == other.safetyIdentifier &&
                serviceTier == other.serviceTier &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                model,
                image,
                input,
                instructions,
                previousResponseId,
                promptCacheKey,
                promptCacheOptions,
                promptCacheRetention,
                reasoning,
                safetyIdentifier,
                serviceTier,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{model=$model, image=$image, input=$input, instructions=$instructions, previousResponseId=$previousResponseId, promptCacheKey=$promptCacheKey, promptCacheOptions=$promptCacheOptions, promptCacheRetention=$promptCacheRetention, reasoning=$reasoning, safetyIdentifier=$safetyIdentifier, serviceTier=$serviceTier, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /**
     * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range of
     * models with different capabilities, performance characteristics, and price points. Refer to
     * the [model guide](https://developers.openai.com/api/docs/models) to browse and compare
     * available models.
     *
     * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit model
     * ID approved for your project.
     */
    class Model @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val GPT_6_ASTRA = of("gpt-6-astra")

            @JvmField val GPT_6_2_ASTRA = of("gpt-6.2-astra")

            @JvmField val GPT_6_3_ASTRA = of("gpt-6.3-astra")

            @JvmField val GPT_6_1_SOL = of("gpt-6.1-sol")

            @JvmField val GPT_6_2_SOL = of("gpt-6.2-sol")

            @JvmField val GPT_6_1_TERRA = of("gpt-6.1-terra")

            @JvmField val GPT_6_SOL = of("gpt-6-sol")

            @JvmField val GPT_6_LUNA = of("gpt-6-luna")

            @JvmField val GPT_5_6_SOL = of("gpt-5.6-sol")

            @JvmField val GPT_5_6_TERRA = of("gpt-5.6-terra")

            @JvmField val GPT_5_6_LUNA = of("gpt-5.6-luna")

            @JvmField val GPT_5_5 = of("gpt-5.5")

            @JvmField val GPT_5_5_2026_04_23 = of("gpt-5.5-2026-04-23")

            @JvmField val GPT_5_4 = of("gpt-5.4")

            @JvmField val GPT_5_4_MINI = of("gpt-5.4-mini")

            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_4_NANO = of("gpt-5.4-nano")

            @JvmField val GPT_5_4_MINI_2026_03_17 = of("gpt-5.4-mini-2026-03-17")

            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_4_NANO_2026_03_17 = of("gpt-5.4-nano-2026-03-17")

            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_3_CHAT_LATEST = of("gpt-5.3-chat-latest")

            @JvmField val GPT_5_2 = of("gpt-5.2")

            @JvmField val GPT_5_2_2025_12_11 = of("gpt-5.2-2025-12-11")

            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_2_CHAT_LATEST = of("gpt-5.2-chat-latest")

            @JvmField val GPT_5_2_PRO = of("gpt-5.2-pro")

            @JvmField val GPT_5_2_PRO_2025_12_11 = of("gpt-5.2-pro-2025-12-11")

            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1 = of("gpt-5.1")

            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1_2025_11_13 = of("gpt-5.1-2025-11-13")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1_CODEX = of("gpt-5.1-codex")

            @Deprecated("Not a supported model ID. Retained for SDK compatibility.")
            @JvmField
            val GPT_5_1_MINI = of("gpt-5.1-mini")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1_CHAT_LATEST = of("gpt-5.1-chat-latest")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5 = of("gpt-5")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_MINI = of("gpt-5-mini")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_NANO = of("gpt-5-nano")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_2025_08_07 = of("gpt-5-2025-08-07")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_MINI_2025_08_07 = of("gpt-5-mini-2025-08-07")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_NANO_2025_08_07 = of("gpt-5-nano-2025-08-07")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_CHAT_LATEST = of("gpt-5-chat-latest")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1 = of("gpt-4.1")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1_MINI = of("gpt-4.1-mini")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1_NANO = of("gpt-4.1-nano")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1_2025_04_14 = of("gpt-4.1-2025-04-14")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1_MINI_2025_04_14 = of("gpt-4.1-mini-2025-04-14")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1_NANO_2025_04_14 = of("gpt-4.1-nano-2025-04-14")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI = of("o4-mini")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI_2025_04_16 = of("o4-mini-2025-04-16")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3 = of("o3")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_2025_04_16 = of("o3-2025-04-16")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_MINI = of("o3-mini")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_MINI_2025_01_31 = of("o3-mini-2025-01-31")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1 = of("o1")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_2024_12_17 = of("o1-2024-12-17")

            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PREVIEW = of("o1-preview")

            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PREVIEW_2024_09_12 = of("o1-preview-2024-09-12")

            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_MINI = of("o1-mini")

            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_MINI_2024_09_12 = of("o1-mini-2024-09-12")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O = of("gpt-4o")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_2024_11_20 = of("gpt-4o-2024-11-20")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_2024_08_06 = of("gpt-4o-2024-08-06")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_2024_05_13 = of("gpt-4o-2024-05-13")

            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_AUDIO_MINI = of("gpt-audio-mini")

            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_AUDIO_MINI_2025_12_15 = of("gpt-audio-mini-2025-12-15")

            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_AUDIO_PREVIEW = of("gpt-4o-audio-preview")

            @Deprecated(
                "Announced shutdown date: 2025-10-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_AUDIO_PREVIEW_2024_10_01 = of("gpt-4o-audio-preview-2024-10-01")

            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_AUDIO_PREVIEW_2024_12_17 = of("gpt-4o-audio-preview-2024-12-17")

            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_AUDIO_PREVIEW_2025_06_03 = of("gpt-4o-audio-preview-2025-06-03")

            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_AUDIO_PREVIEW = of("gpt-4o-mini-audio-preview")

            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17 = of("gpt-4o-mini-audio-preview-2024-12-17")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_SEARCH_PREVIEW = of("gpt-4o-search-preview")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_SEARCH_PREVIEW = of("gpt-4o-mini-search-preview")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_SEARCH_PREVIEW_2025_03_11 = of("gpt-4o-search-preview-2025-03-11")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11 = of("gpt-4o-mini-search-preview-2025-03-11")

            @Deprecated(
                "Announced shutdown date: 2026-02-17. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val CHATGPT_4O_LATEST = of("chatgpt-4o-latest")

            @Deprecated(
                "Announced shutdown date: 2026-02-12. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val CODEX_MINI_LATEST = of("codex-mini-latest")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI = of("gpt-4o-mini")

            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_2024_07_18 = of("gpt-4o-mini-2024-07-18")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_TURBO = of("gpt-4-turbo")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_TURBO_2024_04_09 = of("gpt-4-turbo-2024-04-09")

            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_0125_PREVIEW = of("gpt-4-0125-preview")

            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_TURBO_PREVIEW = of("gpt-4-turbo-preview")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_1106_PREVIEW = of("gpt-4-1106-preview")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4 = of("gpt-4")

            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_0314 = of("gpt-4-0314")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_0613 = of("gpt-4-0613")

            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_32K = of("gpt-4-32k")

            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_32K_0314 = of("gpt-4-32k-0314")

            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4_32K_0613 = of("gpt-4-32k-0613")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_3_5_TURBO = of("gpt-3.5-turbo")

            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_3_5_TURBO_16K = of("gpt-3.5-turbo-16k")

            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_3_5_TURBO_0301 = of("gpt-3.5-turbo-0301")

            @Deprecated(
                "Announced shutdown date: 2026-09-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_3_5_TURBO_1106 = of("gpt-3.5-turbo-1106")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_3_5_TURBO_0125 = of("gpt-3.5-turbo-0125")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PRO = of("o1-pro")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PRO_2025_03_19 = of("o1-pro-2025-03-19")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_PRO = of("o3-pro")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_PRO_2025_06_10 = of("o3-pro-2025-06-10")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_DEEP_RESEARCH = of("o3-deep-research")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_DEEP_RESEARCH_2025_06_26 = of("o3-deep-research-2025-06-26")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI_DEEP_RESEARCH = of("o4-mini-deep-research")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI_DEEP_RESEARCH_2025_06_26 = of("o4-mini-deep-research-2025-06-26")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val COMPUTER_USE_PREVIEW = of("computer-use-preview")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val COMPUTER_USE_PREVIEW_2025_03_11 = of("computer-use-preview-2025-03-11")

            @JvmField val GPT_5_5_PRO = of("gpt-5.5-pro")

            @JvmField val GPT_5_5_PRO_2026_04_23 = of("gpt-5.5-pro-2026-04-23")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_CODEX = of("gpt-5-codex")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_PRO = of("gpt-5-pro")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_PRO_2025_10_06 = of("gpt-5-pro-2025-10-06")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1_CODEX_MAX = of("gpt-5.1-codex-max")

            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            @JvmField
            val GPT_DAYBREAK_BLUE_LATEST = of("gpt-daybreak-blue-latest")

            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            @JvmField
            val GPT_DAYBREAK_RED_LATEST = of("gpt-daybreak-red-latest")

            @JvmField val GPT_5_6_CYBER = of("gpt-5.6-cyber")

            @JvmField val GPT_6_CYBER = of("gpt-6-cyber")

            @JvmField val GPT_6_2_CYBER = of("gpt-6.2-cyber")

            @JvmField val GPT_ROSALIND_RESEARCH = of("gpt-rosalind-research")

            @JvmField val GPT_6_ROSALIND = of("gpt-6-rosalind")

            @JvmField val GPT_6_2_ASTRA_LAW = of("gpt-6.2-astra-law")

            @JvmField val GPT_6_3_ASTRA_LAW = of("gpt-6.3-astra-law")

            @JvmField val GPT_6_ASTRA_HEALTHCARE = of("gpt-6-astra-healthcare")

            @JvmField val GPT_6_1_SOL_HEALTHCARE = of("gpt-6.1-sol-healthcare")

            @JvmField val GPT_6_2_ASTRA_HEALTHCARE = of("gpt-6.2-astra-healthcare")

            @JvmField val GPT_6_2_SOL_HEALTHCARE = of("gpt-6.2-sol-healthcare")

            @JvmField val GPT_6_3_ASTRA_HEALTHCARE = of("gpt-6.3-astra-healthcare")

            @JvmField val GPT_6_1_TERRA_HEALTHCARE = of("gpt-6.1-terra-healthcare")

            @JvmField val GPT_6_LUNA_HEALTHCARE = of("gpt-6-luna-healthcare")

            @JvmStatic fun of(value: String) = Model(JsonField.of(value))
        }

        /** An enum containing [Model]'s known values. */
        enum class Known {
            GPT_6_ASTRA,
            GPT_6_2_ASTRA,
            GPT_6_3_ASTRA,
            GPT_6_1_SOL,
            GPT_6_2_SOL,
            GPT_6_1_TERRA,
            GPT_6_SOL,
            GPT_6_LUNA,
            GPT_5_6_SOL,
            GPT_5_6_TERRA,
            GPT_5_6_LUNA,
            GPT_5_5,
            GPT_5_5_2026_04_23,
            GPT_5_4,
            GPT_5_4_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_4_NANO,
            GPT_5_4_MINI_2026_03_17,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_4_NANO_2026_03_17,
            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_3_CHAT_LATEST,
            GPT_5_2,
            GPT_5_2_2025_12_11,
            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_2_CHAT_LATEST,
            GPT_5_2_PRO,
            GPT_5_2_PRO_2025_12_11,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_2025_11_13,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX,
            @Deprecated("Not a supported model ID. Retained for SDK compatibility.") GPT_5_1_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CHAT_LATEST,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_NANO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_MINI_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_NANO_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CHAT_LATEST,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_NANO,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_MINI_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_NANO_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_2025_04_16,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_2025_04_16,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_MINI_2025_01_31,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PREVIEW_2024_09_12,
            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_MINI,
            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_MINI_2024_09_12,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_11_20,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_08_06,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_05_13,
            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_AUDIO_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_AUDIO_MINI_2025_12_15,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2025-10-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2024_10_01,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2025_06_03,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_AUDIO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_SEARCH_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_SEARCH_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_SEARCH_PREVIEW_2025_03_11,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11,
            @Deprecated(
                "Announced shutdown date: 2026-02-17. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            CHATGPT_4O_LATEST,
            @Deprecated(
                "Announced shutdown date: 2026-02-12. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            CODEX_MINI_LATEST,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_2024_07_18,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO_2024_04_09,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0125_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1106_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0314,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0613,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K_0314,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K_0613,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO,
            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_16K,
            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_0301,
            @Deprecated(
                "Announced shutdown date: 2026-09-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_1106,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_0125,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO_2025_03_19,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO_2025_06_10,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW_2025_03_11,
            GPT_5_5_PRO,
            GPT_5_5_PRO_2026_04_23,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CODEX,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO_2025_10_06,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX_MAX,
            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_BLUE_LATEST,
            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_RED_LATEST,
            GPT_5_6_CYBER,
            GPT_6_CYBER,
            GPT_6_2_CYBER,
            GPT_ROSALIND_RESEARCH,
            GPT_6_ROSALIND,
            GPT_6_2_ASTRA_LAW,
            GPT_6_3_ASTRA_LAW,
            GPT_6_ASTRA_HEALTHCARE,
            GPT_6_1_SOL_HEALTHCARE,
            GPT_6_2_ASTRA_HEALTHCARE,
            GPT_6_2_SOL_HEALTHCARE,
            GPT_6_3_ASTRA_HEALTHCARE,
            GPT_6_1_TERRA_HEALTHCARE,
            GPT_6_LUNA_HEALTHCARE,
        }

        /**
         * An enum containing [Model]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Model] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            GPT_6_ASTRA,
            GPT_6_2_ASTRA,
            GPT_6_3_ASTRA,
            GPT_6_1_SOL,
            GPT_6_2_SOL,
            GPT_6_1_TERRA,
            GPT_6_SOL,
            GPT_6_LUNA,
            GPT_5_6_SOL,
            GPT_5_6_TERRA,
            GPT_5_6_LUNA,
            GPT_5_5,
            GPT_5_5_2026_04_23,
            GPT_5_4,
            GPT_5_4_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_4_NANO,
            GPT_5_4_MINI_2026_03_17,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_4_NANO_2026_03_17,
            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_3_CHAT_LATEST,
            GPT_5_2,
            GPT_5_2_2025_12_11,
            @Deprecated(
                "Announced shutdown date: 2026-08-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_2_CHAT_LATEST,
            GPT_5_2_PRO,
            GPT_5_2_PRO_2025_12_11,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1,
            @Deprecated(
                "Announced shutdown date: 2027-04-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_2025_11_13,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX,
            @Deprecated("Not a supported model ID. Retained for SDK compatibility.") GPT_5_1_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CHAT_LATEST,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_NANO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_MINI_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_NANO_2025_08_07,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CHAT_LATEST,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_NANO,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_MINI_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1_NANO_2025_04_14,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_2025_04_16,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_2025_04_16,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_MINI,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_MINI_2025_01_31,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2025-07-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PREVIEW_2024_09_12,
            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_MINI,
            @Deprecated(
                "Announced shutdown date: 2025-10-27. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_MINI_2024_09_12,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_11_20,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_08_06,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_2024_05_13,
            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_AUDIO_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-01-20. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_AUDIO_MINI_2025_12_15,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2025-10-10. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2024_10_01,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_AUDIO_PREVIEW_2025_06_03,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_AUDIO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-05-07. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_SEARCH_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_SEARCH_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_SEARCH_PREVIEW_2025_03_11,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11,
            @Deprecated(
                "Announced shutdown date: 2026-02-17. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            CHATGPT_4O_LATEST,
            @Deprecated(
                "Announced shutdown date: 2026-02-12. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            CODEX_MINI_LATEST,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI,
            @Deprecated(
                "Announced shutdown date: 2027-01-14. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_2024_07_18,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO_2024_04_09,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0125_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_TURBO_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_1106_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4,
            @Deprecated(
                "Announced shutdown date: 2026-03-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0314,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_0613,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K_0314,
            @Deprecated(
                "Announced shutdown date: 2025-06-06. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4_32K_0613,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO,
            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_16K,
            @Deprecated(
                "Announced shutdown date: 2024-09-13. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_0301,
            @Deprecated(
                "Announced shutdown date: 2026-09-28. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_1106,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_3_5_TURBO_0125,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO_2025_03_19,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO_2025_06_10,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW_2025_03_11,
            GPT_5_5_PRO,
            GPT_5_5_PRO_2026_04_23,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CODEX,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO_2025_10_06,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX_MAX,
            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_BLUE_LATEST,
            @Deprecated(
                "This alias retired on December 14, 2026 for organizations with an approved exception. Use an explicit model ID approved for your project. For response creation requests, choose an `access_programs.cyber` value compatible with the model and your access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_RED_LATEST,
            GPT_5_6_CYBER,
            GPT_6_CYBER,
            GPT_6_2_CYBER,
            GPT_ROSALIND_RESEARCH,
            GPT_6_ROSALIND,
            GPT_6_2_ASTRA_LAW,
            GPT_6_3_ASTRA_LAW,
            GPT_6_ASTRA_HEALTHCARE,
            GPT_6_1_SOL_HEALTHCARE,
            GPT_6_2_ASTRA_HEALTHCARE,
            GPT_6_2_SOL_HEALTHCARE,
            GPT_6_3_ASTRA_HEALTHCARE,
            GPT_6_1_TERRA_HEALTHCARE,
            GPT_6_LUNA_HEALTHCARE,
            /** An enum member indicating that [Model] was instantiated with an unknown value. */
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
                GPT_6_ASTRA -> Value.GPT_6_ASTRA
                GPT_6_2_ASTRA -> Value.GPT_6_2_ASTRA
                GPT_6_3_ASTRA -> Value.GPT_6_3_ASTRA
                GPT_6_1_SOL -> Value.GPT_6_1_SOL
                GPT_6_2_SOL -> Value.GPT_6_2_SOL
                GPT_6_1_TERRA -> Value.GPT_6_1_TERRA
                GPT_6_SOL -> Value.GPT_6_SOL
                GPT_6_LUNA -> Value.GPT_6_LUNA
                GPT_5_6_SOL -> Value.GPT_5_6_SOL
                GPT_5_6_TERRA -> Value.GPT_5_6_TERRA
                GPT_5_6_LUNA -> Value.GPT_5_6_LUNA
                GPT_5_5 -> Value.GPT_5_5
                GPT_5_5_2026_04_23 -> Value.GPT_5_5_2026_04_23
                GPT_5_4 -> Value.GPT_5_4
                GPT_5_4_MINI -> Value.GPT_5_4_MINI
                GPT_5_4_NANO -> Value.GPT_5_4_NANO
                GPT_5_4_MINI_2026_03_17 -> Value.GPT_5_4_MINI_2026_03_17
                GPT_5_4_NANO_2026_03_17 -> Value.GPT_5_4_NANO_2026_03_17
                GPT_5_3_CHAT_LATEST -> Value.GPT_5_3_CHAT_LATEST
                GPT_5_2 -> Value.GPT_5_2
                GPT_5_2_2025_12_11 -> Value.GPT_5_2_2025_12_11
                GPT_5_2_CHAT_LATEST -> Value.GPT_5_2_CHAT_LATEST
                GPT_5_2_PRO -> Value.GPT_5_2_PRO
                GPT_5_2_PRO_2025_12_11 -> Value.GPT_5_2_PRO_2025_12_11
                GPT_5_1 -> Value.GPT_5_1
                GPT_5_1_2025_11_13 -> Value.GPT_5_1_2025_11_13
                GPT_5_1_CODEX -> Value.GPT_5_1_CODEX
                GPT_5_1_MINI -> Value.GPT_5_1_MINI
                GPT_5_1_CHAT_LATEST -> Value.GPT_5_1_CHAT_LATEST
                GPT_5 -> Value.GPT_5
                GPT_5_MINI -> Value.GPT_5_MINI
                GPT_5_NANO -> Value.GPT_5_NANO
                GPT_5_2025_08_07 -> Value.GPT_5_2025_08_07
                GPT_5_MINI_2025_08_07 -> Value.GPT_5_MINI_2025_08_07
                GPT_5_NANO_2025_08_07 -> Value.GPT_5_NANO_2025_08_07
                GPT_5_CHAT_LATEST -> Value.GPT_5_CHAT_LATEST
                GPT_4_1 -> Value.GPT_4_1
                GPT_4_1_MINI -> Value.GPT_4_1_MINI
                GPT_4_1_NANO -> Value.GPT_4_1_NANO
                GPT_4_1_2025_04_14 -> Value.GPT_4_1_2025_04_14
                GPT_4_1_MINI_2025_04_14 -> Value.GPT_4_1_MINI_2025_04_14
                GPT_4_1_NANO_2025_04_14 -> Value.GPT_4_1_NANO_2025_04_14
                O4_MINI -> Value.O4_MINI
                O4_MINI_2025_04_16 -> Value.O4_MINI_2025_04_16
                O3 -> Value.O3
                O3_2025_04_16 -> Value.O3_2025_04_16
                O3_MINI -> Value.O3_MINI
                O3_MINI_2025_01_31 -> Value.O3_MINI_2025_01_31
                O1 -> Value.O1
                O1_2024_12_17 -> Value.O1_2024_12_17
                O1_PREVIEW -> Value.O1_PREVIEW
                O1_PREVIEW_2024_09_12 -> Value.O1_PREVIEW_2024_09_12
                O1_MINI -> Value.O1_MINI
                O1_MINI_2024_09_12 -> Value.O1_MINI_2024_09_12
                GPT_4O -> Value.GPT_4O
                GPT_4O_2024_11_20 -> Value.GPT_4O_2024_11_20
                GPT_4O_2024_08_06 -> Value.GPT_4O_2024_08_06
                GPT_4O_2024_05_13 -> Value.GPT_4O_2024_05_13
                GPT_AUDIO_MINI -> Value.GPT_AUDIO_MINI
                GPT_AUDIO_MINI_2025_12_15 -> Value.GPT_AUDIO_MINI_2025_12_15
                GPT_4O_AUDIO_PREVIEW -> Value.GPT_4O_AUDIO_PREVIEW
                GPT_4O_AUDIO_PREVIEW_2024_10_01 -> Value.GPT_4O_AUDIO_PREVIEW_2024_10_01
                GPT_4O_AUDIO_PREVIEW_2024_12_17 -> Value.GPT_4O_AUDIO_PREVIEW_2024_12_17
                GPT_4O_AUDIO_PREVIEW_2025_06_03 -> Value.GPT_4O_AUDIO_PREVIEW_2025_06_03
                GPT_4O_MINI_AUDIO_PREVIEW -> Value.GPT_4O_MINI_AUDIO_PREVIEW
                GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17 -> Value.GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17
                GPT_4O_SEARCH_PREVIEW -> Value.GPT_4O_SEARCH_PREVIEW
                GPT_4O_MINI_SEARCH_PREVIEW -> Value.GPT_4O_MINI_SEARCH_PREVIEW
                GPT_4O_SEARCH_PREVIEW_2025_03_11 -> Value.GPT_4O_SEARCH_PREVIEW_2025_03_11
                GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11 -> Value.GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11
                CHATGPT_4O_LATEST -> Value.CHATGPT_4O_LATEST
                CODEX_MINI_LATEST -> Value.CODEX_MINI_LATEST
                GPT_4O_MINI -> Value.GPT_4O_MINI
                GPT_4O_MINI_2024_07_18 -> Value.GPT_4O_MINI_2024_07_18
                GPT_4_TURBO -> Value.GPT_4_TURBO
                GPT_4_TURBO_2024_04_09 -> Value.GPT_4_TURBO_2024_04_09
                GPT_4_0125_PREVIEW -> Value.GPT_4_0125_PREVIEW
                GPT_4_TURBO_PREVIEW -> Value.GPT_4_TURBO_PREVIEW
                GPT_4_1106_PREVIEW -> Value.GPT_4_1106_PREVIEW
                GPT_4 -> Value.GPT_4
                GPT_4_0314 -> Value.GPT_4_0314
                GPT_4_0613 -> Value.GPT_4_0613
                GPT_4_32K -> Value.GPT_4_32K
                GPT_4_32K_0314 -> Value.GPT_4_32K_0314
                GPT_4_32K_0613 -> Value.GPT_4_32K_0613
                GPT_3_5_TURBO -> Value.GPT_3_5_TURBO
                GPT_3_5_TURBO_16K -> Value.GPT_3_5_TURBO_16K
                GPT_3_5_TURBO_0301 -> Value.GPT_3_5_TURBO_0301
                GPT_3_5_TURBO_1106 -> Value.GPT_3_5_TURBO_1106
                GPT_3_5_TURBO_0125 -> Value.GPT_3_5_TURBO_0125
                O1_PRO -> Value.O1_PRO
                O1_PRO_2025_03_19 -> Value.O1_PRO_2025_03_19
                O3_PRO -> Value.O3_PRO
                O3_PRO_2025_06_10 -> Value.O3_PRO_2025_06_10
                O3_DEEP_RESEARCH -> Value.O3_DEEP_RESEARCH
                O3_DEEP_RESEARCH_2025_06_26 -> Value.O3_DEEP_RESEARCH_2025_06_26
                O4_MINI_DEEP_RESEARCH -> Value.O4_MINI_DEEP_RESEARCH
                O4_MINI_DEEP_RESEARCH_2025_06_26 -> Value.O4_MINI_DEEP_RESEARCH_2025_06_26
                COMPUTER_USE_PREVIEW -> Value.COMPUTER_USE_PREVIEW
                COMPUTER_USE_PREVIEW_2025_03_11 -> Value.COMPUTER_USE_PREVIEW_2025_03_11
                GPT_5_5_PRO -> Value.GPT_5_5_PRO
                GPT_5_5_PRO_2026_04_23 -> Value.GPT_5_5_PRO_2026_04_23
                GPT_5_CODEX -> Value.GPT_5_CODEX
                GPT_5_PRO -> Value.GPT_5_PRO
                GPT_5_PRO_2025_10_06 -> Value.GPT_5_PRO_2025_10_06
                GPT_5_1_CODEX_MAX -> Value.GPT_5_1_CODEX_MAX
                GPT_DAYBREAK_BLUE_LATEST -> Value.GPT_DAYBREAK_BLUE_LATEST
                GPT_DAYBREAK_RED_LATEST -> Value.GPT_DAYBREAK_RED_LATEST
                GPT_5_6_CYBER -> Value.GPT_5_6_CYBER
                GPT_6_CYBER -> Value.GPT_6_CYBER
                GPT_6_2_CYBER -> Value.GPT_6_2_CYBER
                GPT_ROSALIND_RESEARCH -> Value.GPT_ROSALIND_RESEARCH
                GPT_6_ROSALIND -> Value.GPT_6_ROSALIND
                GPT_6_2_ASTRA_LAW -> Value.GPT_6_2_ASTRA_LAW
                GPT_6_3_ASTRA_LAW -> Value.GPT_6_3_ASTRA_LAW
                GPT_6_ASTRA_HEALTHCARE -> Value.GPT_6_ASTRA_HEALTHCARE
                GPT_6_1_SOL_HEALTHCARE -> Value.GPT_6_1_SOL_HEALTHCARE
                GPT_6_2_ASTRA_HEALTHCARE -> Value.GPT_6_2_ASTRA_HEALTHCARE
                GPT_6_2_SOL_HEALTHCARE -> Value.GPT_6_2_SOL_HEALTHCARE
                GPT_6_3_ASTRA_HEALTHCARE -> Value.GPT_6_3_ASTRA_HEALTHCARE
                GPT_6_1_TERRA_HEALTHCARE -> Value.GPT_6_1_TERRA_HEALTHCARE
                GPT_6_LUNA_HEALTHCARE -> Value.GPT_6_LUNA_HEALTHCARE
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
                GPT_6_ASTRA -> Known.GPT_6_ASTRA
                GPT_6_2_ASTRA -> Known.GPT_6_2_ASTRA
                GPT_6_3_ASTRA -> Known.GPT_6_3_ASTRA
                GPT_6_1_SOL -> Known.GPT_6_1_SOL
                GPT_6_2_SOL -> Known.GPT_6_2_SOL
                GPT_6_1_TERRA -> Known.GPT_6_1_TERRA
                GPT_6_SOL -> Known.GPT_6_SOL
                GPT_6_LUNA -> Known.GPT_6_LUNA
                GPT_5_6_SOL -> Known.GPT_5_6_SOL
                GPT_5_6_TERRA -> Known.GPT_5_6_TERRA
                GPT_5_6_LUNA -> Known.GPT_5_6_LUNA
                GPT_5_5 -> Known.GPT_5_5
                GPT_5_5_2026_04_23 -> Known.GPT_5_5_2026_04_23
                GPT_5_4 -> Known.GPT_5_4
                GPT_5_4_MINI -> Known.GPT_5_4_MINI
                GPT_5_4_NANO -> Known.GPT_5_4_NANO
                GPT_5_4_MINI_2026_03_17 -> Known.GPT_5_4_MINI_2026_03_17
                GPT_5_4_NANO_2026_03_17 -> Known.GPT_5_4_NANO_2026_03_17
                GPT_5_3_CHAT_LATEST -> Known.GPT_5_3_CHAT_LATEST
                GPT_5_2 -> Known.GPT_5_2
                GPT_5_2_2025_12_11 -> Known.GPT_5_2_2025_12_11
                GPT_5_2_CHAT_LATEST -> Known.GPT_5_2_CHAT_LATEST
                GPT_5_2_PRO -> Known.GPT_5_2_PRO
                GPT_5_2_PRO_2025_12_11 -> Known.GPT_5_2_PRO_2025_12_11
                GPT_5_1 -> Known.GPT_5_1
                GPT_5_1_2025_11_13 -> Known.GPT_5_1_2025_11_13
                GPT_5_1_CODEX -> Known.GPT_5_1_CODEX
                GPT_5_1_MINI -> Known.GPT_5_1_MINI
                GPT_5_1_CHAT_LATEST -> Known.GPT_5_1_CHAT_LATEST
                GPT_5 -> Known.GPT_5
                GPT_5_MINI -> Known.GPT_5_MINI
                GPT_5_NANO -> Known.GPT_5_NANO
                GPT_5_2025_08_07 -> Known.GPT_5_2025_08_07
                GPT_5_MINI_2025_08_07 -> Known.GPT_5_MINI_2025_08_07
                GPT_5_NANO_2025_08_07 -> Known.GPT_5_NANO_2025_08_07
                GPT_5_CHAT_LATEST -> Known.GPT_5_CHAT_LATEST
                GPT_4_1 -> Known.GPT_4_1
                GPT_4_1_MINI -> Known.GPT_4_1_MINI
                GPT_4_1_NANO -> Known.GPT_4_1_NANO
                GPT_4_1_2025_04_14 -> Known.GPT_4_1_2025_04_14
                GPT_4_1_MINI_2025_04_14 -> Known.GPT_4_1_MINI_2025_04_14
                GPT_4_1_NANO_2025_04_14 -> Known.GPT_4_1_NANO_2025_04_14
                O4_MINI -> Known.O4_MINI
                O4_MINI_2025_04_16 -> Known.O4_MINI_2025_04_16
                O3 -> Known.O3
                O3_2025_04_16 -> Known.O3_2025_04_16
                O3_MINI -> Known.O3_MINI
                O3_MINI_2025_01_31 -> Known.O3_MINI_2025_01_31
                O1 -> Known.O1
                O1_2024_12_17 -> Known.O1_2024_12_17
                O1_PREVIEW -> Known.O1_PREVIEW
                O1_PREVIEW_2024_09_12 -> Known.O1_PREVIEW_2024_09_12
                O1_MINI -> Known.O1_MINI
                O1_MINI_2024_09_12 -> Known.O1_MINI_2024_09_12
                GPT_4O -> Known.GPT_4O
                GPT_4O_2024_11_20 -> Known.GPT_4O_2024_11_20
                GPT_4O_2024_08_06 -> Known.GPT_4O_2024_08_06
                GPT_4O_2024_05_13 -> Known.GPT_4O_2024_05_13
                GPT_AUDIO_MINI -> Known.GPT_AUDIO_MINI
                GPT_AUDIO_MINI_2025_12_15 -> Known.GPT_AUDIO_MINI_2025_12_15
                GPT_4O_AUDIO_PREVIEW -> Known.GPT_4O_AUDIO_PREVIEW
                GPT_4O_AUDIO_PREVIEW_2024_10_01 -> Known.GPT_4O_AUDIO_PREVIEW_2024_10_01
                GPT_4O_AUDIO_PREVIEW_2024_12_17 -> Known.GPT_4O_AUDIO_PREVIEW_2024_12_17
                GPT_4O_AUDIO_PREVIEW_2025_06_03 -> Known.GPT_4O_AUDIO_PREVIEW_2025_06_03
                GPT_4O_MINI_AUDIO_PREVIEW -> Known.GPT_4O_MINI_AUDIO_PREVIEW
                GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17 -> Known.GPT_4O_MINI_AUDIO_PREVIEW_2024_12_17
                GPT_4O_SEARCH_PREVIEW -> Known.GPT_4O_SEARCH_PREVIEW
                GPT_4O_MINI_SEARCH_PREVIEW -> Known.GPT_4O_MINI_SEARCH_PREVIEW
                GPT_4O_SEARCH_PREVIEW_2025_03_11 -> Known.GPT_4O_SEARCH_PREVIEW_2025_03_11
                GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11 -> Known.GPT_4O_MINI_SEARCH_PREVIEW_2025_03_11
                CHATGPT_4O_LATEST -> Known.CHATGPT_4O_LATEST
                CODEX_MINI_LATEST -> Known.CODEX_MINI_LATEST
                GPT_4O_MINI -> Known.GPT_4O_MINI
                GPT_4O_MINI_2024_07_18 -> Known.GPT_4O_MINI_2024_07_18
                GPT_4_TURBO -> Known.GPT_4_TURBO
                GPT_4_TURBO_2024_04_09 -> Known.GPT_4_TURBO_2024_04_09
                GPT_4_0125_PREVIEW -> Known.GPT_4_0125_PREVIEW
                GPT_4_TURBO_PREVIEW -> Known.GPT_4_TURBO_PREVIEW
                GPT_4_1106_PREVIEW -> Known.GPT_4_1106_PREVIEW
                GPT_4 -> Known.GPT_4
                GPT_4_0314 -> Known.GPT_4_0314
                GPT_4_0613 -> Known.GPT_4_0613
                GPT_4_32K -> Known.GPT_4_32K
                GPT_4_32K_0314 -> Known.GPT_4_32K_0314
                GPT_4_32K_0613 -> Known.GPT_4_32K_0613
                GPT_3_5_TURBO -> Known.GPT_3_5_TURBO
                GPT_3_5_TURBO_16K -> Known.GPT_3_5_TURBO_16K
                GPT_3_5_TURBO_0301 -> Known.GPT_3_5_TURBO_0301
                GPT_3_5_TURBO_1106 -> Known.GPT_3_5_TURBO_1106
                GPT_3_5_TURBO_0125 -> Known.GPT_3_5_TURBO_0125
                O1_PRO -> Known.O1_PRO
                O1_PRO_2025_03_19 -> Known.O1_PRO_2025_03_19
                O3_PRO -> Known.O3_PRO
                O3_PRO_2025_06_10 -> Known.O3_PRO_2025_06_10
                O3_DEEP_RESEARCH -> Known.O3_DEEP_RESEARCH
                O3_DEEP_RESEARCH_2025_06_26 -> Known.O3_DEEP_RESEARCH_2025_06_26
                O4_MINI_DEEP_RESEARCH -> Known.O4_MINI_DEEP_RESEARCH
                O4_MINI_DEEP_RESEARCH_2025_06_26 -> Known.O4_MINI_DEEP_RESEARCH_2025_06_26
                COMPUTER_USE_PREVIEW -> Known.COMPUTER_USE_PREVIEW
                COMPUTER_USE_PREVIEW_2025_03_11 -> Known.COMPUTER_USE_PREVIEW_2025_03_11
                GPT_5_5_PRO -> Known.GPT_5_5_PRO
                GPT_5_5_PRO_2026_04_23 -> Known.GPT_5_5_PRO_2026_04_23
                GPT_5_CODEX -> Known.GPT_5_CODEX
                GPT_5_PRO -> Known.GPT_5_PRO
                GPT_5_PRO_2025_10_06 -> Known.GPT_5_PRO_2025_10_06
                GPT_5_1_CODEX_MAX -> Known.GPT_5_1_CODEX_MAX
                GPT_DAYBREAK_BLUE_LATEST -> Known.GPT_DAYBREAK_BLUE_LATEST
                GPT_DAYBREAK_RED_LATEST -> Known.GPT_DAYBREAK_RED_LATEST
                GPT_5_6_CYBER -> Known.GPT_5_6_CYBER
                GPT_6_CYBER -> Known.GPT_6_CYBER
                GPT_6_2_CYBER -> Known.GPT_6_2_CYBER
                GPT_ROSALIND_RESEARCH -> Known.GPT_ROSALIND_RESEARCH
                GPT_6_ROSALIND -> Known.GPT_6_ROSALIND
                GPT_6_2_ASTRA_LAW -> Known.GPT_6_2_ASTRA_LAW
                GPT_6_3_ASTRA_LAW -> Known.GPT_6_3_ASTRA_LAW
                GPT_6_ASTRA_HEALTHCARE -> Known.GPT_6_ASTRA_HEALTHCARE
                GPT_6_1_SOL_HEALTHCARE -> Known.GPT_6_1_SOL_HEALTHCARE
                GPT_6_2_ASTRA_HEALTHCARE -> Known.GPT_6_2_ASTRA_HEALTHCARE
                GPT_6_2_SOL_HEALTHCARE -> Known.GPT_6_2_SOL_HEALTHCARE
                GPT_6_3_ASTRA_HEALTHCARE -> Known.GPT_6_3_ASTRA_HEALTHCARE
                GPT_6_1_TERRA_HEALTHCARE -> Known.GPT_6_1_TERRA_HEALTHCARE
                GPT_6_LUNA_HEALTHCARE -> Known.GPT_6_LUNA_HEALTHCARE
                else -> throw OpenAIInvalidDataException("Unknown Model: $value")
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
        fun validate(): Model = apply {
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

            return other is Model && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Request level image options. */
    class Image
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val contextCompression: JsonField<ContextCompression>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("context_compression")
            @ExcludeMissing
            contextCompression: JsonField<ContextCompression> = JsonMissing.of()
        ) : this(contextCompression, mutableMapOf())

        /**
         * Controls image context compression. The default, `auto`, depends on the model, transport,
         * and input. WebSocket and HTTP requests can represent the same tool images differently,
         * reducing prompt cache reuse. When replaying history with the same model, pass the
         * `enabled` or `disabled` value from the earlier response's `image.context_compression`
         * field, if present. Models that don't support compression reject `enabled`. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun contextCompression(): java.util.Optional<ContextCompression> =
            contextCompression.getOptional("context_compression")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun contextCompressionOrThrow(): ContextCompression =
            contextCompression.getRequired("context_compression")

        /**
         * Returns the raw JSON value of [contextCompression].
         *
         * Unlike [contextCompression], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("context_compression")
        @ExcludeMissing
        fun _contextCompression(): JsonField<ContextCompression> = contextCompression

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
                "context_compression" to this.contextCompression,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Image]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Image]. */
        class Builder internal constructor() {

            private var contextCompression: JsonField<ContextCompression> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(image: Image) = apply {
                contextCompression = image.contextCompression
                additionalProperties = image.additionalProperties.toMutableMap()
            }

            /**
             * Controls image context compression. The default, `auto`, depends on the model,
             * transport, and input. WebSocket and HTTP requests can represent the same tool images
             * differently, reducing prompt cache reuse. When replaying history with the same model,
             * pass the `enabled` or `disabled` value from the earlier response's
             * `image.context_compression` field, if present. Models that don't support compression
             * reject `enabled`.
             */
            fun contextCompression(contextCompression: ContextCompression) =
                contextCompression(JsonField.of(contextCompression))

            /**
             * Sets [Builder.contextCompression] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contextCompression] with a well-typed
             * [ContextCompression] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun contextCompression(contextCompression: JsonField<ContextCompression>) = apply {
                this.contextCompression = contextCompression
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
             * Returns an immutable instance of [Image].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Image = Image(contextCompression, additionalProperties.toMutableMap())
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
        fun validate(): Image = apply {
            if (validated) {
                return@apply
            }

            contextCompression().ifPresent { it.validate() }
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
        internal fun validity(): Int = (contextCompression.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Controls image context compression. The default, `auto`, depends on the model, transport,
         * and input. WebSocket and HTTP requests can represent the same tool images differently,
         * reducing prompt cache reuse. When replaying history with the same model, pass the
         * `enabled` or `disabled` value from the earlier response's `image.context_compression`
         * field, if present. Models that don't support compression reject `enabled`.
         */
        class ContextCompression
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val ENABLED = of("enabled")

                @JvmField val DISABLED = of("disabled")

                @JvmStatic fun of(value: String) = ContextCompression(JsonField.of(value))
            }

            /** An enum containing [ContextCompression]'s known values. */
            enum class Known {
                AUTO,
                ENABLED,
                DISABLED,
            }

            /**
             * An enum containing [ContextCompression]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [ContextCompression] can contain an unknown value in a couple of
             * cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                ENABLED,
                DISABLED,
                /**
                 * An enum member indicating that [ContextCompression] was instantiated with an
                 * unknown value.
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
                    ENABLED -> Value.ENABLED
                    DISABLED -> Value.DISABLED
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
                    ENABLED -> Known.ENABLED
                    DISABLED -> Known.DISABLED
                    else -> throw OpenAIInvalidDataException("Unknown ContextCompression: $value")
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
            fun validate(): ContextCompression = apply {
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

                return other is ContextCompression && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Image &&
                contextCompression == other.contextCompression &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(contextCompression, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Image{contextCompression=$contextCompression, additionalProperties=$additionalProperties}"
    }

    /**
     * Text, image, file, audio, or video inputs used to generate a response. You can include audio
     * in user messages and in function and custom tool outputs. For each `input_audio` part, supply
     * exactly one of `audio_url` (a base64 data URL) or `file_id` (an uploaded audio file). Remote
     * audio URLs are not supported. For video, set the same `execution` on `video_read` and each
     * new `input_video_reference`. Use `file_id` for server execution or `video_id` for client
     * execution.
     */
    @JsonDeserialize(using = Input.Deserializer::class)
    @JsonSerialize(using = Input.Serializer::class)
    class Input
    private constructor(
        private val string: String? = null,
        private val betaResponseInputItems: List<BetaResponseInputItem>? = null,
        private val mediaInputItemList: List<BetaResponseMediaInputItem>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun betaResponseInputItems(): Optional<List<BetaResponseInputItem>> =
            Optional.ofNullable(betaResponseInputItems)

        /**
         * An input item for response creation or compaction, including user media, tool audio, and
         * replay of client or hosted video reads.
         */
        fun mediaInputItemList(): Optional<List<BetaResponseMediaInputItem>> =
            Optional.ofNullable(mediaInputItemList)

        fun isString(): Boolean = string != null

        fun isBetaResponseInputItems(): Boolean = betaResponseInputItems != null

        fun isMediaInputItemList(): Boolean = mediaInputItemList != null

        fun asString(): String = string.getOrThrow("string")

        fun asBetaResponseInputItems(): List<BetaResponseInputItem> =
            betaResponseInputItems.getOrThrow("betaResponseInputItems")

        /**
         * An input item for response creation or compaction, including user media, tool audio, and
         * replay of client or hosted video reads.
         */
        fun asMediaInputItemList(): List<BetaResponseMediaInputItem> =
            mediaInputItemList.getOrThrow("mediaInputItemList")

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
                betaResponseInputItems != null ->
                    visitor.visitBetaResponseInputItems(betaResponseInputItems)
                mediaInputItemList != null -> visitor.visitMediaInputItemList(mediaInputItemList)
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

                    override fun visitBetaResponseInputItems(
                        betaResponseInputItems: List<BetaResponseInputItem>
                    ) {
                        betaResponseInputItems.forEach { it.validate() }
                    }

                    override fun visitMediaInputItemList(
                        mediaInputItemList: List<BetaResponseMediaInputItem>
                    ) {
                        mediaInputItemList.forEach { it.validate() }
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

                    override fun visitBetaResponseInputItems(
                        betaResponseInputItems: List<BetaResponseInputItem>
                    ) = betaResponseInputItems.sumOf { it.validity().toInt() }

                    override fun visitMediaInputItemList(
                        mediaInputItemList: List<BetaResponseMediaInputItem>
                    ) = mediaInputItemList.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Input &&
                string == other.string &&
                betaResponseInputItems == other.betaResponseInputItems &&
                mediaInputItemList == other.mediaInputItemList &&
                (string != null ||
                    betaResponseInputItems != null ||
                    mediaInputItemList != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (string == null && betaResponseInputItems == null && mediaInputItemList == null)
                Objects.hash(_json)
            else Objects.hash(string, betaResponseInputItems, mediaInputItemList)

        override fun toString(): String =
            when {
                string != null -> "Input{string=$string}"
                betaResponseInputItems != null ->
                    "Input{betaResponseInputItems=$betaResponseInputItems}"
                mediaInputItemList != null -> "Input{mediaInputItemList=$mediaInputItemList}"
                _json != null -> "Input{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Input")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Input(string = string)

            @JvmStatic
            fun ofBetaResponseInputItems(betaResponseInputItems: List<BetaResponseInputItem>) =
                Input(betaResponseInputItems = betaResponseInputItems.toImmutable())

            /**
             * An input item for response creation or compaction, including user media, tool audio,
             * and replay of client or hosted video reads.
             */
            @JvmStatic
            fun ofMediaInputItemList(mediaInputItemList: List<BetaResponseMediaInputItem>) =
                Input(mediaInputItemList = mediaInputItemList.toImmutable())
        }

        /** An interface that defines how to map each variant of [Input] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T = unknown(JsonValue.from(string))

            fun visitBetaResponseInputItems(
                betaResponseInputItems: List<BetaResponseInputItem>
            ): T = unknown(JsonValue.from(betaResponseInputItems))

            /**
             * An input item for response creation or compaction, including user media, tool audio,
             * and replay of client or hosted video reads.
             */
            fun visitMediaInputItemList(mediaInputItemList: List<BetaResponseMediaInputItem>): T =
                unknown(JsonValue.from(mediaInputItemList))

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

                if (node.isArray) {

                    val items =
                        BetaResponseMediaInputItem.Deserializer().deserializeList(this, node)
                    if (items.all { it.isValid() }) {

                        return if (items.all { it.isResponseInput() }) {
                            Input(
                                betaResponseInputItems = items.map { it.asResponseInput() },
                                _json = json,
                            )
                        } else {
                            Input(mediaInputItemList = items, _json = json)
                        }
                    }
                }

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, String::class.javaObjectType)?.let {
                                Input(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<BetaResponseInputItem>>())
                                ?.let { Input(betaResponseInputItems = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<List<BetaResponseMediaInputItem>>())
                                ?.let { Input(mediaInputItemList = it, _json = json) },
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
                    value.betaResponseInputItems != null ->
                        generator.writeObject(value.betaResponseInputItems)
                    value.mediaInputItemList != null ->
                        generator.writeObject(value.mediaInputItemList)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Input")
                }
            }
        }
    }

    /**
     * Options for prompt caching. Supported for `gpt-5.6` and later models. By default, OpenAI
     * automatically chooses one implicit cache breakpoint. You can add explicit breakpoints to
     * content blocks with `prompt_cache_breakpoint`. Each request can write up to four breakpoints.
     * For cache matching, OpenAI considers up to the latest 80 breakpoints in the conversation,
     * without a content-block lookback limit. Set `mode` to `explicit` to disable the implicit
     * breakpoint. The `ttl` defaults to `30m`. Supported lifetimes depend on the API. See the
     * [prompt caching guide](https://developers.openai.com/api/docs/guides/prompt-caching) for
     * current details.
     */
    class PromptCacheOptions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val mode: JsonField<Mode>,
        private val ttl: JsonField<Ttl>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("ttl") @ExcludeMissing ttl: JsonField<Ttl> = JsonMissing.of(),
        ) : this(mode, ttl, mutableMapOf())

        /**
         * Controls whether OpenAI automatically creates an implicit cache breakpoint. Defaults to
         * `implicit`. With `implicit`, OpenAI creates one implicit breakpoint and writes up to the
         * latest three explicit breakpoints in the request. With `explicit`, OpenAI does not create
         * an implicit breakpoint and writes up to the latest four explicit breakpoints. If there
         * are no explicit breakpoints, the request does not use prompt caching. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun mode(): java.util.Optional<Mode> = mode.getOptional("mode")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modeOrThrow(): Mode = mode.getRequired("mode")

        /**
         * The minimum lifetime applied to every implicit and explicit cache breakpoint written by
         * the request. Defaults to `30m`, which is currently the only supported value. The backend
         * may retain cache entries for longer. Returns empty if the JSON property is missing or
         * null.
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
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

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
            collectAllProperties(additionalProperties, "mode" to this.mode, "ttl" to this.ttl)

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

            private var mode: JsonField<Mode> = JsonMissing.of()
            private var ttl: JsonField<Ttl> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheOptions: PromptCacheOptions) = apply {
                mode = promptCacheOptions.mode
                ttl = promptCacheOptions.ttl
                additionalProperties = promptCacheOptions.additionalProperties.toMutableMap()
            }

            /**
             * Controls whether OpenAI automatically creates an implicit cache breakpoint. Defaults
             * to `implicit`. With `implicit`, OpenAI creates one implicit breakpoint and writes up
             * to the latest three explicit breakpoints in the request. With `explicit`, OpenAI does
             * not create an implicit breakpoint and writes up to the latest four explicit
             * breakpoints. If there are no explicit breakpoints, the request does not use prompt
             * caching.
             */
            fun mode(mode: Mode) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [Mode] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

            /**
             * The minimum lifetime applied to every implicit and explicit cache breakpoint written
             * by the request. Defaults to `30m`, which is currently the only supported value. The
             * backend may retain cache entries for longer.
             */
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
                PromptCacheOptions(mode, ttl, additionalProperties.toMutableMap())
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

            mode().ifPresent { it.validate() }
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
        @JvmSynthetic
        internal fun validity(): Int =
            (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (ttl.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Controls whether OpenAI automatically creates an implicit cache breakpoint. Defaults to
         * `implicit`. With `implicit`, OpenAI creates one implicit breakpoint and writes up to the
         * latest three explicit breakpoints in the request. With `explicit`, OpenAI does not create
         * an implicit breakpoint and writes up to the latest four explicit breakpoints. If there
         * are no explicit breakpoints, the request does not use prompt caching.
         */
        class Mode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val IMPLICIT = of("implicit")

                @JvmField val EXPLICIT = of("explicit")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                IMPLICIT,
                EXPLICIT,
            }

            /**
             * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Mode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                IMPLICIT,
                EXPLICIT,
                /** An enum member indicating that [Mode] was instantiated with an unknown value. */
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
                    IMPLICIT -> Value.IMPLICIT
                    EXPLICIT -> Value.EXPLICIT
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
                    IMPLICIT -> Known.IMPLICIT
                    EXPLICIT -> Known.EXPLICIT
                    else -> throw OpenAIInvalidDataException("Unknown Mode: $value")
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
            fun validate(): Mode = apply {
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

                return other is Mode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * The minimum lifetime applied to every implicit and explicit cache breakpoint written by
         * the request. Defaults to `30m`, which is currently the only supported value. The backend
         * may retain cache entries for longer.
         */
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

                @JvmStatic fun of(value: String) = Ttl(JsonField.of(value))
            }

            /** An enum containing [Ttl]'s known values. */
            enum class Known {
                _30M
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
                mode == other.mode &&
                ttl == other.ttl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(mode, ttl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PromptCacheOptions{mode=$mode, ttl=$ttl, additionalProperties=$additionalProperties}"
    }

    /** How long to retain a prompt cache entry created by this request. */
    @Deprecated("deprecated")
    class PromptCacheRetention
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val IN_MEMORY = of("in_memory")

            @JvmField val _24H = of("24h")

            @JvmStatic fun of(value: String) = PromptCacheRetention(JsonField.of(value))
        }

        /** An enum containing [PromptCacheRetention]'s known values. */
        enum class Known {
            IN_MEMORY,
            _24H,
        }

        /**
         * An enum containing [PromptCacheRetention]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [PromptCacheRetention] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IN_MEMORY,
            _24H,
            /**
             * An enum member indicating that [PromptCacheRetention] was instantiated with an
             * unknown value.
             */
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
                IN_MEMORY -> Value.IN_MEMORY
                _24H -> Value._24H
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
                IN_MEMORY -> Known.IN_MEMORY
                _24H -> Known._24H
                else -> throw OpenAIInvalidDataException("Unknown PromptCacheRetention: $value")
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
        fun validate(): PromptCacheRetention = apply {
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

            return other is PromptCacheRetention && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Configuration options for reasoning behavior. */
    class Reasoning
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val context: JsonField<Context>,
        private val effort: JsonField<Effort>,
        private val experimental: JsonField<Experimental>,
        private val generateSummary: JsonField<GenerateSummary>,
        private val mode: JsonField<Mode>,
        private val summary: JsonField<Summary>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("context") @ExcludeMissing context: JsonField<Context> = JsonMissing.of(),
            @JsonProperty("effort") @ExcludeMissing effort: JsonField<Effort> = JsonMissing.of(),
            @JsonProperty("experimental")
            @ExcludeMissing
            experimental: JsonField<Experimental> = JsonMissing.of(),
            @JsonProperty("generate_summary")
            @ExcludeMissing
            generateSummary: JsonField<GenerateSummary> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("summary") @ExcludeMissing summary: JsonField<Summary> = JsonMissing.of(),
        ) : this(context, effort, experimental, generateSummary, mode, summary, mutableMapOf())

        /**
         * Controls which reasoning items are rendered back to the model on later turns. If omitted
         * or set to `auto`, the model determines the context mode. The `gpt-5.6` model family
         * defaults to `all_turns`; earlier models default to `current_turn`.
         *
         * When returned on a response, this is the effective reasoning context mode used for the
         * response. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun context(): java.util.Optional<Context> = context.getOptional("context")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun contextOrThrow(): Context = context.getRequired("context")

        /**
         * Controls how much the model reasons. Lower effort can reduce latency and reasoning token
         * use. Supported values and defaults depend on the model and API. Values can include
         * `none`, `minimal`, `low`, `medium`, `high`, `xhigh`, and `max`.
         *
         * The schema lists `medium` as the default. If you omit this field, the model's default can
         * be `none`. If you need `medium`, set it explicitly when supported. A client that inserts
         * `medium` can enable reasoning and cause the API to reject a custom `temperature` or
         * `top_p`.
         *
         * When creating a response, use `reasoning.effort`. In Chat Completions, use
         * `reasoning_effort`. The same model can accept `max` on Responses and reject it on Chat
         * Completions. Chat Completions can reject an explicit `null`. See the
         * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
         * Returns empty if the JSON property is missing or null.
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
         * Experimental reasoning capabilities. Returns empty if the JSON property is missing or
         * null.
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
         * **Deprecated:** use `summary` instead.
         *
         * A summary of the reasoning performed by the model. This can be useful for debugging and
         * understanding the model's reasoning process. One of `auto`, `concise`, or `detailed`.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun generateSummary(): java.util.Optional<GenerateSummary> =
            generateSummary.getOptional("generate_summary")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated")
        fun generateSummaryOrThrow(): GenerateSummary =
            generateSummary.getRequired("generate_summary")

        /**
         * Controls the reasoning execution mode for the request. Some models support only
         * `standard`. With those models, omit `reasoning.mode` to use the default. See
         * [reasoning modes](https://developers.openai.com/api/docs/guides/reasoning#reasoning-mode).
         *
         * When returned on a response, this is the effective execution mode. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun mode(): java.util.Optional<Mode> = mode.getOptional("mode")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modeOrThrow(): Mode = mode.getRequired("mode")

        /**
         * A summary of the reasoning performed by the model. This can be useful for debugging and
         * understanding the model's reasoning process. One of `auto`, `concise`, or `detailed`.
         *
         * Summary formats vary by model. Use `auto` to select the most detailed supported summary.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun summary(): java.util.Optional<Summary> = summary.getOptional("summary")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun summaryOrThrow(): Summary = summary.getRequired("summary")

        /**
         * Returns the raw JSON value of [context].
         *
         * Unlike [context], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("context") @ExcludeMissing fun _context(): JsonField<Context> = context

        /**
         * Returns the raw JSON value of [effort].
         *
         * Unlike [effort], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("effort") @ExcludeMissing fun _effort(): JsonField<Effort> = effort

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
         * Returns the raw JSON value of [generateSummary].
         *
         * Unlike [generateSummary], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @Deprecated("deprecated")
        @JsonProperty("generate_summary")
        @ExcludeMissing
        fun _generateSummary(): JsonField<GenerateSummary> = generateSummary

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

        /**
         * Returns the raw JSON value of [summary].
         *
         * Unlike [summary], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("summary") @ExcludeMissing fun _summary(): JsonField<Summary> = summary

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
                "context" to this.context,
                "effort" to this.effort,
                "experimental" to this.experimental,
                "generate_summary" to this.generateSummary,
                "mode" to this.mode,
                "summary" to this.summary,
            )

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

            private var context: JsonField<Context> = JsonMissing.of()
            private var effort: JsonField<Effort> = JsonMissing.of()
            private var experimental: JsonField<Experimental> = JsonMissing.of()
            private var generateSummary: JsonField<GenerateSummary> = JsonMissing.of()
            private var mode: JsonField<Mode> = JsonMissing.of()
            private var summary: JsonField<Summary> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(reasoning: Reasoning) = apply {
                context = reasoning.context
                effort = reasoning.effort
                experimental = reasoning.experimental
                generateSummary = reasoning.generateSummary
                mode = reasoning.mode
                summary = reasoning.summary
                additionalProperties = reasoning.additionalProperties.toMutableMap()
            }

            /**
             * Controls which reasoning items are rendered back to the model on later turns. If
             * omitted or set to `auto`, the model determines the context mode. The `gpt-5.6` model
             * family defaults to `all_turns`; earlier models default to `current_turn`.
             *
             * When returned on a response, this is the effective reasoning context mode used for
             * the response.
             */
            fun context(context: Context?) = context(JsonField.ofNullable(context))

            /** Alias for calling [Builder.context] with `context.orElse(null)`. */
            fun context(context: Optional<Context>) = context(context.getOrNull())

            /**
             * Sets [Builder.context] to an arbitrary JSON value.
             *
             * You should usually call [Builder.context] with a well-typed [Context] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun context(context: JsonField<Context>) = apply { this.context = context }

            /**
             * Controls how much the model reasons. Lower effort can reduce latency and reasoning
             * token use. Supported values and defaults depend on the model and API. Values can
             * include `none`, `minimal`, `low`, `medium`, `high`, `xhigh`, and `max`.
             *
             * The schema lists `medium` as the default. If you omit this field, the model's default
             * can be `none`. If you need `medium`, set it explicitly when supported. A client that
             * inserts `medium` can enable reasoning and cause the API to reject a custom
             * `temperature` or `top_p`.
             *
             * When creating a response, use `reasoning.effort`. In Chat Completions, use
             * `reasoning_effort`. The same model can accept `max` on Responses and reject it on
             * Chat Completions. Chat Completions can reject an explicit `null`. See the
             * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
             */
            fun effort(effort: Effort?) = effort(JsonField.ofNullable(effort))

            /** Alias for calling [Builder.effort] with `effort.orElse(null)`. */
            fun effort(effort: Optional<Effort>) = effort(effort.getOrNull())

            /**
             * Sets [Builder.effort] to an arbitrary JSON value.
             *
             * You should usually call [Builder.effort] with a well-typed [Effort] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun effort(effort: JsonField<Effort>) = apply { this.effort = effort }

            /** Experimental reasoning capabilities. */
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
             * **Deprecated:** use `summary` instead.
             *
             * A summary of the reasoning performed by the model. This can be useful for debugging
             * and understanding the model's reasoning process. One of `auto`, `concise`, or
             * `detailed`.
             */
            @Deprecated("deprecated")
            fun generateSummary(generateSummary: GenerateSummary?) =
                generateSummary(JsonField.ofNullable(generateSummary))

            /** Alias for calling [Builder.generateSummary] with `generateSummary.orElse(null)`. */
            @Deprecated("deprecated")
            fun generateSummary(generateSummary: Optional<GenerateSummary>) =
                generateSummary(generateSummary.getOrNull())

            /**
             * Sets [Builder.generateSummary] to an arbitrary JSON value.
             *
             * You should usually call [Builder.generateSummary] with a well-typed [GenerateSummary]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            @Deprecated("deprecated")
            fun generateSummary(generateSummary: JsonField<GenerateSummary>) = apply {
                this.generateSummary = generateSummary
            }

            /**
             * Controls the reasoning execution mode for the request. Some models support only
             * `standard`. With those models, omit `reasoning.mode` to use the default. See
             * [reasoning modes](https://developers.openai.com/api/docs/guides/reasoning#reasoning-mode).
             *
             * When returned on a response, this is the effective execution mode.
             */
            fun mode(mode: Mode) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [Mode] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

            /**
             * Sets [mode] to an arbitrary [String].
             *
             * You should usually call [mode] with a well-typed [Mode] constant instead. This method
             * is primarily for setting the field to an undocumented or not yet supported value.
             */
            fun mode(value: String) = mode(Mode.of(value))

            /**
             * A summary of the reasoning performed by the model. This can be useful for debugging
             * and understanding the model's reasoning process. One of `auto`, `concise`, or
             * `detailed`.
             *
             * Summary formats vary by model. Use `auto` to select the most detailed supported
             * summary.
             */
            fun summary(summary: Summary?) = summary(JsonField.ofNullable(summary))

            /** Alias for calling [Builder.summary] with `summary.orElse(null)`. */
            fun summary(summary: Optional<Summary>) = summary(summary.getOrNull())

            /**
             * Sets [Builder.summary] to an arbitrary JSON value.
             *
             * You should usually call [Builder.summary] with a well-typed [Summary] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun summary(summary: JsonField<Summary>) = apply { this.summary = summary }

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
             * Returns an immutable instance of [Reasoning].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Reasoning =
                Reasoning(
                    context,
                    effort,
                    experimental,
                    generateSummary,
                    mode,
                    summary,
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
        fun validate(): Reasoning = apply {
            if (validated) {
                return@apply
            }

            context().ifPresent { it.validate() }
            effort().ifPresent { it.validate() }
            experimental().ifPresent { it.validate() }
            generateSummary().ifPresent { it.validate() }
            mode()
            summary().ifPresent { it.validate() }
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
            (context.asKnown().getOrNull()?.validity() ?: 0) +
                (effort.asKnown().getOrNull()?.validity() ?: 0) +
                (experimental.asKnown().getOrNull()?.validity() ?: 0) +
                (generateSummary.asKnown().getOrNull()?.validity() ?: 0) +
                (if (mode.asKnown().isPresent) 1 else 0) +
                (summary.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Controls which reasoning items are rendered back to the model on later turns. If omitted
         * or set to `auto`, the model determines the context mode. The `gpt-5.6` model family
         * defaults to `all_turns`; earlier models default to `current_turn`.
         *
         * When returned on a response, this is the effective reasoning context mode used for the
         * response.
         */
        class Context @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val CURRENT_TURN = of("current_turn")

                @JvmField val ALL_TURNS = of("all_turns")

                @JvmStatic fun of(value: String) = Context(JsonField.of(value))
            }

            /** An enum containing [Context]'s known values. */
            enum class Known {
                AUTO,
                CURRENT_TURN,
                ALL_TURNS,
            }

            /**
             * An enum containing [Context]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Context] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                CURRENT_TURN,
                ALL_TURNS,
                /**
                 * An enum member indicating that [Context] was instantiated with an unknown value.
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
                    CURRENT_TURN -> Value.CURRENT_TURN
                    ALL_TURNS -> Value.ALL_TURNS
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
                    CURRENT_TURN -> Known.CURRENT_TURN
                    ALL_TURNS -> Known.ALL_TURNS
                    else -> throw OpenAIInvalidDataException("Unknown Context: $value")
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
            fun validate(): Context = apply {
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

                return other is Context && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Controls how much the model reasons. Lower effort can reduce latency and reasoning token
         * use. Supported values and defaults depend on the model and API. Values can include
         * `none`, `minimal`, `low`, `medium`, `high`, `xhigh`, and `max`.
         *
         * The schema lists `medium` as the default. If you omit this field, the model's default can
         * be `none`. If you need `medium`, set it explicitly when supported. A client that inserts
         * `medium` can enable reasoning and cause the API to reject a custom `temperature` or
         * `top_p`.
         *
         * When creating a response, use `reasoning.effort`. In Chat Completions, use
         * `reasoning_effort`. The same model can accept `max` on Responses and reject it on Chat
         * Completions. Chat Completions can reject an explicit `null`. See the
         * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
         */
        class Effort @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val NONE = of("none")

                @JvmField val MINIMAL = of("minimal")

                @JvmField val LOW = of("low")

                @JvmField val MEDIUM = of("medium")

                @JvmField val HIGH = of("high")

                @JvmField val XHIGH = of("xhigh")

                @JvmField val MAX = of("max")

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
            }

            /**
             * An enum containing [Effort]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Effort] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
                /**
                 * An enum member indicating that [Effort] was instantiated with an unknown value.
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
                    NONE -> Value.NONE
                    MINIMAL -> Value.MINIMAL
                    LOW -> Value.LOW
                    MEDIUM -> Value.MEDIUM
                    HIGH -> Value.HIGH
                    XHIGH -> Value.XHIGH
                    MAX -> Value.MAX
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
                    NONE -> Known.NONE
                    MINIMAL -> Known.MINIMAL
                    LOW -> Known.LOW
                    MEDIUM -> Known.MEDIUM
                    HIGH -> Known.HIGH
                    XHIGH -> Known.XHIGH
                    MAX -> Known.MAX
                    else -> throw OpenAIInvalidDataException("Unknown Effort: $value")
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

        /** Experimental reasoning capabilities. */
        class Experimental
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val persistent: JsonField<Persistent>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("persistent")
                @ExcludeMissing
                persistent: JsonField<Persistent> = JsonMissing.of()
            ) : this(persistent, mutableMapOf())

            /**
             * To enable persistent reasoning, set `deadline` to `"24h"`, enable the `clock` tool,
             * and omit `reasoning.effort` or set it to null. Tool results and mid-turn instructions
             * keep the existing deadline. A new user turn after a final answer starts another 24
             * hours. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun persistent(): java.util.Optional<Persistent> = persistent.getOptional("persistent")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun persistentOrThrow(): Persistent = persistent.getRequired("persistent")

            /**
             * Returns the raw JSON value of [persistent].
             *
             * Unlike [persistent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("persistent")
            @ExcludeMissing
            fun _persistent(): JsonField<Persistent> = persistent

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
                collectAllProperties(additionalProperties, "persistent" to this.persistent)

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

                private var persistent: JsonField<Persistent> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(experimental: Experimental) = apply {
                    persistent = experimental.persistent
                    additionalProperties = experimental.additionalProperties.toMutableMap()
                }

                /**
                 * To enable persistent reasoning, set `deadline` to `"24h"`, enable the `clock`
                 * tool, and omit `reasoning.effort` or set it to null. Tool results and mid-turn
                 * instructions keep the existing deadline. A new user turn after a final answer
                 * starts another 24 hours.
                 */
                fun persistent(persistent: Persistent) = persistent(JsonField.of(persistent))

                /**
                 * Sets [Builder.persistent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.persistent] with a well-typed [Persistent] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun persistent(persistent: JsonField<Persistent>) = apply {
                    this.persistent = persistent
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
                    Experimental(persistent, additionalProperties.toMutableMap())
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

                persistent().ifPresent { it.validate() }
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
            internal fun validity(): Int = (persistent.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * To enable persistent reasoning, set `deadline` to `"24h"`, enable the `clock` tool,
             * and omit `reasoning.effort` or set it to null. Tool results and mid-turn instructions
             * keep the existing deadline. A new user turn after a final answer starts another 24
             * hours.
             */
            class Persistent
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val deadline: JsonField<Deadline>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("deadline")
                    @ExcludeMissing
                    deadline: JsonField<Deadline> = JsonMissing.of()
                ) : this(deadline, mutableMapOf())

                /**
                 * Allow up to 24 hours for the turn, including time spent waiting for tools. The
                 * `reasoning_deadline` item records the exact UTC cutoff. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun deadline(): java.util.Optional<Deadline> = deadline.getOptional("deadline")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun deadlineOrThrow(): Deadline = deadline.getRequired("deadline")

                /**
                 * Returns the raw JSON value of [deadline].
                 *
                 * Unlike [deadline], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("deadline")
                @ExcludeMissing
                fun _deadline(): JsonField<Deadline> = deadline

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
                    collectAllProperties(additionalProperties, "deadline" to this.deadline)

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Persistent].
                     *
                     * The following fields are required:
                     * ```java
                     * .deadline()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Persistent]. */
                class Builder internal constructor() {

                    private var deadline: JsonField<Deadline>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(persistent: Persistent) = apply {
                        deadline = persistent.deadline
                        additionalProperties = persistent.additionalProperties.toMutableMap()
                    }

                    /**
                     * Allow up to 24 hours for the turn, including time spent waiting for tools.
                     * The `reasoning_deadline` item records the exact UTC cutoff.
                     */
                    fun deadline(deadline: Deadline) = deadline(JsonField.of(deadline))

                    /**
                     * Sets [Builder.deadline] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.deadline] with a well-typed [Deadline] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun deadline(deadline: JsonField<Deadline>) = apply { this.deadline = deadline }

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
                     * Returns an immutable instance of [Persistent].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .deadline()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Persistent =
                        Persistent(
                            checkRequired("deadline", deadline),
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
                fun validate(): Persistent = apply {
                    if (validated) {
                        return@apply
                    }

                    deadlineOrThrow().validate()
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
                internal fun validity(): Int = (deadline.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * Allow up to 24 hours for the turn, including time spent waiting for tools. The
                 * `reasoning_deadline` item records the exact UTC cutoff.
                 */
                class Deadline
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

                        @JvmField val _24H = of("24h")

                        @JvmStatic fun of(value: String) = Deadline(JsonField.of(value))
                    }

                    /** An enum containing [Deadline]'s known values. */
                    enum class Known {
                        _24H
                    }

                    /**
                     * An enum containing [Deadline]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Deadline] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        _24H,
                        /**
                         * An enum member indicating that [Deadline] was instantiated with an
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
                            _24H -> Value._24H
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
                            _24H -> Known._24H
                            else -> throw OpenAIInvalidDataException("Unknown Deadline: $value")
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
                    fun validate(): Deadline = apply {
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

                        return other is Deadline && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Persistent &&
                        deadline == other.deadline &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(deadline, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Persistent{deadline=$deadline, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Experimental &&
                    persistent == other.persistent &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(persistent, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Experimental{persistent=$persistent, additionalProperties=$additionalProperties}"
        }

        /**
         * **Deprecated:** use `summary` instead.
         *
         * A summary of the reasoning performed by the model. This can be useful for debugging and
         * understanding the model's reasoning process. One of `auto`, `concise`, or `detailed`.
         */
        @Deprecated("deprecated")
        class GenerateSummary
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val CONCISE = of("concise")

                @JvmField val DETAILED = of("detailed")

                @JvmStatic fun of(value: String) = GenerateSummary(JsonField.of(value))
            }

            /** An enum containing [GenerateSummary]'s known values. */
            enum class Known {
                AUTO,
                CONCISE,
                DETAILED,
            }

            /**
             * An enum containing [GenerateSummary]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [GenerateSummary] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                CONCISE,
                DETAILED,
                /**
                 * An enum member indicating that [GenerateSummary] was instantiated with an unknown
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
                    CONCISE -> Value.CONCISE
                    DETAILED -> Value.DETAILED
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
                    CONCISE -> Known.CONCISE
                    DETAILED -> Known.DETAILED
                    else -> throw OpenAIInvalidDataException("Unknown GenerateSummary: $value")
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
            fun validate(): GenerateSummary = apply {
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

                return other is GenerateSummary && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Controls the reasoning execution mode for the request. Some models support only
         * `standard`. With those models, omit `reasoning.mode` to use the default. See
         * [reasoning modes](https://developers.openai.com/api/docs/guides/reasoning#reasoning-mode).
         *
         * When returned on a response, this is the effective execution mode.
         */
        class Mode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val PRO = of("pro")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                STANDARD,
                PRO,
            }

            /**
             * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Mode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                STANDARD,
                PRO,
                /** An enum member indicating that [Mode] was instantiated with an unknown value. */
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
                    PRO -> Value.PRO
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
                    PRO -> Known.PRO
                    else -> throw OpenAIInvalidDataException("Unknown Mode: $value")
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
            fun validate(): Mode = apply {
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

                return other is Mode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * A summary of the reasoning performed by the model. This can be useful for debugging and
         * understanding the model's reasoning process. One of `auto`, `concise`, or `detailed`.
         *
         * Summary formats vary by model. Use `auto` to select the most detailed supported summary.
         */
        class Summary @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val CONCISE = of("concise")

                @JvmField val DETAILED = of("detailed")

                @JvmStatic fun of(value: String) = Summary(JsonField.of(value))
            }

            /** An enum containing [Summary]'s known values. */
            enum class Known {
                AUTO,
                CONCISE,
                DETAILED,
            }

            /**
             * An enum containing [Summary]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Summary] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                CONCISE,
                DETAILED,
                /**
                 * An enum member indicating that [Summary] was instantiated with an unknown value.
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
                    CONCISE -> Value.CONCISE
                    DETAILED -> Value.DETAILED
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
                    CONCISE -> Known.CONCISE
                    DETAILED -> Known.DETAILED
                    else -> throw OpenAIInvalidDataException("Unknown Summary: $value")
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
            fun validate(): Summary = apply {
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

                return other is Summary && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Reasoning &&
                context == other.context &&
                effort == other.effort &&
                experimental == other.experimental &&
                generateSummary == other.generateSummary &&
                mode == other.mode &&
                summary == other.summary &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                context,
                effort,
                experimental,
                generateSummary,
                mode,
                summary,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Reasoning{context=$context, effort=$effort, experimental=$experimental, generateSummary=$generateSummary, mode=$mode, summary=$summary, additionalProperties=$additionalProperties}"
    }

    /**
     * Specifies the processing type used for serving the request. - If set to 'auto', then the
     * request will be processed with the service tier configured in the Project settings. Unless
     * otherwise configured, the Project will use 'default'. - If set to 'default', then the request
     * will be processed with the standard pricing and performance for the selected model. - If set
     * to '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then the request
     * will be processed with the Flex Processing service tier. - To opt-in to
     * [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at the request level,
     * include the `service_tier=fast` or `service_tier=priority` parameter for Responses or Chat
     * Completions. For models with a dedicated Fast tier, either value resolves to
     * `service_tier=fast`; for other models, either value resolves to `service_tier=priority`. -
     * When not set, the default behavior is 'auto'. When the `service_tier` parameter is set, the
     * response body will include the `service_tier` value based on the processing mode actually
     * used to serve the request. This response value may be different from the value set in the
     * parameter.
     */
    class ServiceTier @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val AUTO = of("auto")

            @JvmField val DEFAULT = of("default")

            @JvmField val FAST = of("fast")

            @JvmField val FLEX = of("flex")

            @JvmField val PRIORITY = of("priority")

            @JvmStatic fun of(value: String) = ServiceTier(JsonField.of(value))
        }

        /** An enum containing [ServiceTier]'s known values. */
        enum class Known {
            AUTO,
            DEFAULT,
            FAST,
            FLEX,
            PRIORITY,
        }

        /**
         * An enum containing [ServiceTier]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ServiceTier] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            DEFAULT,
            FAST,
            FLEX,
            PRIORITY,
            /**
             * An enum member indicating that [ServiceTier] was instantiated with an unknown value.
             */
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
                AUTO -> Value.AUTO
                DEFAULT -> Value.DEFAULT
                FAST -> Value.FAST
                FLEX -> Value.FLEX
                PRIORITY -> Value.PRIORITY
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
                AUTO -> Known.AUTO
                DEFAULT -> Known.DEFAULT
                FAST -> Known.FAST
                FLEX -> Known.FLEX
                PRIORITY -> Known.PRIORITY
                else -> throw OpenAIInvalidDataException("Unknown ServiceTier: $value")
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

    class Beta @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val RESPONSES_MULTI_AGENT_V1 = of("responses_multi_agent=v1")

            @JvmStatic fun of(value: String) = Beta(JsonField.of(value))
        }

        /** An enum containing [Beta]'s known values. */
        enum class Known {
            RESPONSES_MULTI_AGENT_V1
        }

        /**
         * An enum containing [Beta]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Beta] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RESPONSES_MULTI_AGENT_V1,
            /** An enum member indicating that [Beta] was instantiated with an unknown value. */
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
                RESPONSES_MULTI_AGENT_V1 -> Value.RESPONSES_MULTI_AGENT_V1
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
                RESPONSES_MULTI_AGENT_V1 -> Known.RESPONSES_MULTI_AGENT_V1
                else -> throw OpenAIInvalidDataException("Unknown Beta: $value")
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
        fun validate(): Beta = apply {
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

            return other is Beta && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseCompactParams &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ResponseCompactParams{betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
