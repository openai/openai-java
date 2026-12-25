// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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
import com.openai.core.JsonSchemaLocalValidation
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.allMaxBy
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.responseFunctionToolFromClass
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.ChatModel
import com.openai.models.Reasoning
import com.openai.models.ResponsesModel
import java.util.Collections
import java.util.Objects
import java.util.Optional
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a model response. Provide [text](https://developers.openai.com/api/docs/guides/text) or
 * [image](https://developers.openai.com/api/docs/guides/images-vision) inputs to generate
 * [text](https://developers.openai.com/api/docs/guides/text) or
 * [JSON](https://developers.openai.com/api/docs/guides/structured-outputs) outputs. Have the model
 * call your own [custom code](https://developers.openai.com/api/docs/guides/function-calling) or
 * use built-in [tools](https://developers.openai.com/api/docs/guides/tools) like
 * [web search](https://developers.openai.com/api/docs/guides/tools-web-search) or
 * [file search](https://developers.openai.com/api/docs/guides/tools-file-search) to use your own
 * data as input for the model's response.
 */
class ResponseCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** @see Body.accessPrograms */
    fun accessPrograms(): java.util.Optional<AccessPrograms> = body.accessPrograms()

    /** @see Body.accessProgramsOrThrow */
    fun accessProgramsOrThrow(): AccessPrograms = body.accessProgramsOrThrow()

    /** @see Body.background */
    fun background(): java.util.Optional<Boolean> = body.background()

    /** @see Body.backgroundOrThrow */
    fun backgroundOrThrow(): Boolean = body.backgroundOrThrow()

    /** @see Body.backgroundOptions */
    fun backgroundOptions(): java.util.Optional<BackgroundOptions> = body.backgroundOptions()

    /** @see Body.backgroundOptionsOrThrow */
    fun backgroundOptionsOrThrow(): BackgroundOptions = body.backgroundOptionsOrThrow()

    /** @see Body.contextManagement */
    fun contextManagement(): java.util.Optional<List<ContextManagement>> = body.contextManagement()

    /** @see Body.contextManagementOrThrow */
    fun contextManagementOrThrow(): List<ContextManagement> = body.contextManagementOrThrow()

    /** @see Body.conversation */
    fun conversation(): java.util.Optional<Conversation> = body.conversation()

    /** @see Body.conversationOrThrow */
    fun conversationOrThrow(): Conversation = body.conversationOrThrow()

    /** @see Body.image */
    fun image(): java.util.Optional<Image> = body.image()

    /** @see Body.imageOrThrow */
    fun imageOrThrow(): Image = body.imageOrThrow()

    /** @see Body.include */
    fun include(): java.util.Optional<List<ResponseIncludable>> = body.include()

    /** @see Body.includeOrThrow */
    fun includeOrThrow(): List<ResponseIncludable> = body.includeOrThrow()

    /** @see Body.input */
    fun input(): java.util.Optional<Input> = body.input()

    /** @see Body.inputOrThrow */
    fun inputOrThrow(): Input = body.inputOrThrow()

    /** @see Body.instructions */
    fun instructions(): java.util.Optional<String> = body.instructions()

    /** @see Body.instructionsOrThrow */
    fun instructionsOrThrow(): String = body.instructionsOrThrow()

    /** @see Body.maxOutputTokens */
    fun maxOutputTokens(): java.util.Optional<Long> = body.maxOutputTokens()

    /** @see Body.maxOutputTokensOrThrow */
    fun maxOutputTokensOrThrow(): Long = body.maxOutputTokensOrThrow()

    /** @see Body.maxToolCalls */
    fun maxToolCalls(): java.util.Optional<Long> = body.maxToolCalls()

    /** @see Body.maxToolCallsOrThrow */
    fun maxToolCallsOrThrow(): Long = body.maxToolCallsOrThrow()

    /** @see Body.metadata */
    fun metadata(): java.util.Optional<Metadata> = body.metadata()

    /** @see Body.metadataOrThrow */
    fun metadataOrThrow(): Metadata = body.metadataOrThrow()

    /** @see Body.model */
    fun model(): java.util.Optional<ResponsesModel> = body.model()

    /** @see Body.modelOrThrow */
    fun modelOrThrow(): ResponsesModel = body.modelOrThrow()

    /** @see Body.moderation */
    fun moderation(): java.util.Optional<Moderation> = body.moderation()

    /** @see Body.moderationOrThrow */
    fun moderationOrThrow(): Moderation = body.moderationOrThrow()

    /** @see Body.parallelToolCalls */
    fun parallelToolCalls(): java.util.Optional<Boolean> = body.parallelToolCalls()

    /** @see Body.parallelToolCallsOrThrow */
    fun parallelToolCallsOrThrow(): Boolean = body.parallelToolCallsOrThrow()

    /** @see Body.previousResponseId */
    fun previousResponseId(): java.util.Optional<String> = body.previousResponseId()

    /** @see Body.previousResponseIdOrThrow */
    fun previousResponseIdOrThrow(): String = body.previousResponseIdOrThrow()

    /** @see Body.prompt */
    @Deprecated("deprecated") fun prompt(): java.util.Optional<ResponsePrompt> = body.prompt()

    /** @see Body.promptOrThrow */
    @Deprecated("deprecated") fun promptOrThrow(): ResponsePrompt = body.promptOrThrow()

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

    /** @see Body.storageRouting */
    fun storageRouting(): java.util.Optional<StorageRouting> = body.storageRouting()

    /** @see Body.storageRoutingOrThrow */
    fun storageRoutingOrThrow(): StorageRouting = body.storageRoutingOrThrow()

    /** @see Body.store */
    fun store(): java.util.Optional<Boolean> = body.store()

    /** @see Body.storeOrThrow */
    fun storeOrThrow(): Boolean = body.storeOrThrow()

    /** @see Body.streamOptions */
    fun streamOptions(): java.util.Optional<StreamOptions> = body.streamOptions()

    /** @see Body.streamOptionsOrThrow */
    fun streamOptionsOrThrow(): StreamOptions = body.streamOptionsOrThrow()

    /** @see Body.temperature */
    fun temperature(): java.util.Optional<Double> = body.temperature()

    /** @see Body.temperatureOrThrow */
    fun temperatureOrThrow(): Double = body.temperatureOrThrow()

    /** @see Body.text */
    fun text(): java.util.Optional<ResponseTextConfig> = body.text()

    /** @see Body.textOrThrow */
    fun textOrThrow(): ResponseTextConfig = body.textOrThrow()

    /** @see Body.toolChoice */
    fun toolChoice(): java.util.Optional<ToolChoice> = body.toolChoice()

    /** @see Body.toolChoiceOrThrow */
    fun toolChoiceOrThrow(): ToolChoice = body.toolChoiceOrThrow()

    /** @see Body.tools */
    fun tools(): java.util.Optional<List<Tool>> = body.tools()

    /** @see Body.toolsOrThrow */
    fun toolsOrThrow(): List<Tool> = body.toolsOrThrow()

    /** @see Body.topLogprobs */
    fun topLogprobs(): java.util.Optional<Long> = body.topLogprobs()

    /** @see Body.topLogprobsOrThrow */
    fun topLogprobsOrThrow(): Long = body.topLogprobsOrThrow()

    /** @see Body.topP */
    fun topP(): java.util.Optional<Double> = body.topP()

    /** @see Body.topPOrThrow */
    fun topPOrThrow(): Double = body.topPOrThrow()

    /** @see Body.truncation */
    @Deprecated("deprecated") fun truncation(): java.util.Optional<Truncation> = body.truncation()

    /** @see Body.truncationOrThrow */
    @Deprecated("deprecated") fun truncationOrThrow(): Truncation = body.truncationOrThrow()

    /** @see Body.user */
    @Deprecated("deprecated") fun user(): java.util.Optional<String> = body.user()

    /** @see Body.userOrThrow */
    @Deprecated("deprecated") fun userOrThrow(): String = body.userOrThrow()

    /**
     * Returns the raw JSON value of [accessPrograms].
     *
     * Unlike [accessPrograms], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _accessPrograms(): JsonField<AccessPrograms> = body._accessPrograms()

    /**
     * Returns the raw JSON value of [background].
     *
     * Unlike [background], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _background(): JsonField<Boolean> = body._background()

    /**
     * Returns the raw JSON value of [backgroundOptions].
     *
     * Unlike [backgroundOptions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _backgroundOptions(): JsonField<BackgroundOptions> = body._backgroundOptions()

    /**
     * Returns the raw JSON value of [contextManagement].
     *
     * Unlike [contextManagement], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _contextManagement(): JsonField<List<ContextManagement>> = body._contextManagement()

    /**
     * Returns the raw JSON value of [conversation].
     *
     * Unlike [conversation], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _conversation(): JsonField<Conversation> = body._conversation()

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _image(): JsonField<Image> = body._image()

    /**
     * Returns the raw JSON value of [include].
     *
     * Unlike [include], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _include(): JsonField<List<ResponseIncludable>> = body._include()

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
    fun _instructions(): JsonField<String> = body._instructions()

    /**
     * Returns the raw JSON value of [maxOutputTokens].
     *
     * Unlike [maxOutputTokens], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxOutputTokens(): JsonField<Long> = body._maxOutputTokens()

    /**
     * Returns the raw JSON value of [maxToolCalls].
     *
     * Unlike [maxToolCalls], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxToolCalls(): JsonField<Long> = body._maxToolCalls()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<ResponsesModel> = body._model()

    /**
     * Returns the raw JSON value of [moderation].
     *
     * Unlike [moderation], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _moderation(): JsonField<Moderation> = body._moderation()

    /**
     * Returns the raw JSON value of [parallelToolCalls].
     *
     * Unlike [parallelToolCalls], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _parallelToolCalls(): JsonField<Boolean> = body._parallelToolCalls()

    /**
     * Returns the raw JSON value of [previousResponseId].
     *
     * Unlike [previousResponseId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _previousResponseId(): JsonField<String> = body._previousResponseId()

    /**
     * Returns the raw JSON value of [prompt].
     *
     * Unlike [prompt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated") fun _prompt(): JsonField<ResponsePrompt> = body._prompt()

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
     * Returns the raw JSON value of [storageRouting].
     *
     * Unlike [storageRouting], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _storageRouting(): JsonField<StorageRouting> = body._storageRouting()

    /**
     * Returns the raw JSON value of [store].
     *
     * Unlike [store], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _store(): JsonField<Boolean> = body._store()

    /**
     * Returns the raw JSON value of [streamOptions].
     *
     * Unlike [streamOptions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _streamOptions(): JsonField<StreamOptions> = body._streamOptions()

    /**
     * Returns the raw JSON value of [temperature].
     *
     * Unlike [temperature], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _temperature(): JsonField<Double> = body._temperature()

    /**
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _text(): JsonField<ResponseTextConfig> = body._text()

    /**
     * Returns the raw JSON value of [toolChoice].
     *
     * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _toolChoice(): JsonField<ToolChoice> = body._toolChoice()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<Tool>> = body._tools()

    /**
     * Returns the raw JSON value of [topLogprobs].
     *
     * Unlike [topLogprobs], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _topLogprobs(): JsonField<Long> = body._topLogprobs()

    /**
     * Returns the raw JSON value of [topP].
     *
     * Unlike [topP], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _topP(): JsonField<Double> = body._topP()

    /**
     * Returns the raw JSON value of [truncation].
     *
     * Unlike [truncation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated") fun _truncation(): JsonField<Truncation> = body._truncation()

    /**
     * Returns the raw JSON value of [user].
     *
     * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated") fun _user(): JsonField<String> = body._user()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ResponseCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ResponseCreateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResponseCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(responseCreateParams: ResponseCreateParams) = apply {
            body = responseCreateParams.body.toBuilder()
            additionalHeaders = responseCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = responseCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [accessPrograms]
         * - [background]
         * - [backgroundOptions]
         * - [contextManagement]
         * - [conversation]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Domain-specific access programs to use for this request. */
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
         * Whether to run the model response in the background.
         * [Learn more](https://developers.openai.com/api/docs/guides/background).
         */
        fun background(background: Boolean?) = apply { body.background(background) }

        /**
         * Alias for [Builder.background].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun background(background: Boolean) = background(background as Boolean?)

        /** Alias for calling [Builder.background] with `background.orElse(null)`. */
        fun background(background: Optional<Boolean>) = background(background.getOrNull())

        /**
         * Sets [Builder.background] to an arbitrary JSON value.
         *
         * You should usually call [Builder.background] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun background(background: JsonField<Boolean>) = apply { body.background(background) }

        /**
         * Options for background execution on HTTP requests. The `2h` and `8h` completion windows
         * require `background: true`, Standard processing, and `stream: false` or omitted.
         */
        fun backgroundOptions(backgroundOptions: BackgroundOptions) = apply {
            body.backgroundOptions(backgroundOptions)
        }

        /**
         * Sets [Builder.backgroundOptions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backgroundOptions] with a well-typed [BackgroundOptions]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun backgroundOptions(backgroundOptions: JsonField<BackgroundOptions>) = apply {
            body.backgroundOptions(backgroundOptions)
        }

        /** Context management configuration for this request. */
        fun contextManagement(contextManagement: List<ContextManagement>?) = apply {
            body.contextManagement(contextManagement)
        }

        /** Alias for calling [Builder.contextManagement] with `contextManagement.orElse(null)`. */
        fun contextManagement(contextManagement: Optional<List<ContextManagement>>) =
            contextManagement(contextManagement.getOrNull())

        /**
         * Sets [Builder.contextManagement] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contextManagement] with a well-typed
         * `List<ContextManagement>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun contextManagement(contextManagement: JsonField<List<ContextManagement>>) = apply {
            body.contextManagement(contextManagement)
        }

        /**
         * Adds a single [ContextManagement] to [Builder.contextManagement].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addContextManagement(contextManagement: ContextManagement) = apply {
            body.addContextManagement(contextManagement)
        }

        /**
         * The conversation that this response belongs to. Items from this conversation are
         * prepended to `input_items` for this response request. Input items and output items from
         * this response are automatically added to this conversation after this response completes.
         */
        fun conversation(conversation: Conversation?) = apply { body.conversation(conversation) }

        /** Alias for calling [Builder.conversation] with `conversation.orElse(null)`. */
        fun conversation(conversation: Optional<Conversation>) =
            conversation(conversation.getOrNull())

        /**
         * Sets [Builder.conversation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.conversation] with a well-typed [Conversation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun conversation(conversation: JsonField<Conversation>) = apply {
            body.conversation(conversation)
        }

        /** Alias for calling [conversation] with `Conversation.ofId(id)`. */
        fun conversation(id: String) = apply { body.conversation(id) }

        /**
         * Alias for calling [conversation] with
         * `Conversation.ofResponseConversationParam(responseConversationParam)`.
         */
        fun conversation(responseConversationParam: ResponseConversationParam) = apply {
            body.conversation(responseConversationParam)
        }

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
         * Specify additional output data to include in the model response. Currently supported
         * values are:
         * - `web_search_call.action.sources`: Include the sources of the web search tool call.
         * - `code_interpreter_call.outputs`: Includes the outputs of python code execution in code
         *   interpreter tool call items.
         * - `computer_call_output.output.image_url`: Include image urls from the computer call
         *   output.
         * - `file_search_call.results`: Include the search results of the file search tool call.
         * - `message.input_image.image_url`: Include image urls from the input message.
         * - `message.output_text.logprobs`: Include logprobs with assistant messages.
         * - `reasoning.encrypted_content`: Includes an encrypted version of reasoning tokens in
         *   reasoning item outputs. This enables reasoning items to be used in multi-turn
         *   conversations when using the Responses API statelessly (like when the `store` parameter
         *   is set to `false`, or when an organization is enrolled in the zero data retention
         *   program).
         */
        fun include(include: List<ResponseIncludable>?) = apply { body.include(include) }

        /** Alias for calling [Builder.include] with `include.orElse(null)`. */
        fun include(include: Optional<List<ResponseIncludable>>) = include(include.getOrNull())

        /**
         * Sets [Builder.include] to an arbitrary JSON value.
         *
         * You should usually call [Builder.include] with a well-typed `List<ResponseIncludable>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun include(include: JsonField<List<ResponseIncludable>>) = apply { body.include(include) }

        /**
         * Adds a single [ResponseIncludable] to [Builder.include].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInclude(include: ResponseIncludable) = apply { body.addInclude(include) }

        /**
         * Text, image, file, audio, or video inputs used to generate a response. You can include
         * audio in user messages and in function and custom tool outputs. For each `input_audio`
         * part, supply exactly one of `audio_url` (a base64 data URL) or `file_id` (an uploaded
         * audio file). Remote audio URLs are not supported. For video, set the same `execution` on
         * `video_read` and each new `input_video_reference`. Use `file_id` for server execution or
         * `video_id` for client execution.
         */
        fun input(input: Input) = apply { body.input(input) }

        /**
         * Sets [Builder.input] to an arbitrary JSON value.
         *
         * You should usually call [Builder.input] with a well-typed [Input] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun input(input: JsonField<Input>) = apply { body.input(input) }

        /** Alias for calling [input] with `Input.ofText(text)`. */
        fun input(text: String) = apply { body.input(text) }

        /** Alias for calling [input] with `Input.ofResponse(response)`. */
        fun inputOfResponse(response: List<ResponseInputItem>) = apply {
            body.inputOfResponse(response)
        }

        /** Alias for calling [input] with `Input.ofMediaInputItemList(mediaInputItemList)`. */
        fun inputOfMediaInputItemList(mediaInputItemList: List<ResponseMediaInputItem>) = apply {
            body.inputOfMediaInputItemList(mediaInputItemList)
        }

        /**
         * A system (or developer) message inserted into the model's context.
         *
         * When using along with `previous_response_id`, the instructions from a previous response
         * will not be carried over to the next response. This makes it simple to swap out system
         * (or developer) messages in new responses.
         */
        fun instructions(instructions: String?) = apply { body.instructions(instructions) }

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            body.instructions(instructions)
        }

        /**
         * An upper bound for the number of tokens that can be generated for a response, including
         * visible output tokens and
         * [reasoning tokens](https://developers.openai.com/api/docs/guides/reasoning).
         */
        fun maxOutputTokens(maxOutputTokens: Long?) = apply {
            body.maxOutputTokens(maxOutputTokens)
        }

        /**
         * Alias for [Builder.maxOutputTokens].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxOutputTokens(maxOutputTokens: Long) = maxOutputTokens(maxOutputTokens as Long?)

        /** Alias for calling [Builder.maxOutputTokens] with `maxOutputTokens.orElse(null)`. */
        fun maxOutputTokens(maxOutputTokens: Optional<Long>) =
            maxOutputTokens(maxOutputTokens.getOrNull())

        /**
         * Sets [Builder.maxOutputTokens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxOutputTokens] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxOutputTokens(maxOutputTokens: JsonField<Long>) = apply {
            body.maxOutputTokens(maxOutputTokens)
        }

        /**
         * The maximum number of total calls to built-in tools that can be processed in a response.
         * This maximum number applies across all built-in tool calls, not per individual tool. Any
         * further attempts to call a tool by the model will be ignored.
         */
        fun maxToolCalls(maxToolCalls: Long?) = apply { body.maxToolCalls(maxToolCalls) }

        /**
         * Alias for [Builder.maxToolCalls].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxToolCalls(maxToolCalls: Long) = maxToolCalls(maxToolCalls as Long?)

        /** Alias for calling [Builder.maxToolCalls] with `maxToolCalls.orElse(null)`. */
        fun maxToolCalls(maxToolCalls: Optional<Long>) = maxToolCalls(maxToolCalls.getOrNull())

        /**
         * Sets [Builder.maxToolCalls] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxToolCalls] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxToolCalls(maxToolCalls: JsonField<Long>) = apply { body.maxToolCalls(maxToolCalls) }

        /**
         * Set of 16 key-value pairs that can be attached to an object. This can be useful for
         * storing additional information about the object in a structured format.
         *
         * Keys are strings with a maximum length of 64 characters. Values are strings with a
         * maximum length of 512 characters.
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
         * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range
         * of models with different capabilities, performance characteristics, and price points.
         * Refer to the [model guide](https://developers.openai.com/api/docs/models) to browse and
         * compare available models.
         *
         * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit
         * model ID approved for your project. Set `access_programs.cyber` to match your approved
         * access.
         */
        fun model(model: ResponsesModel) = apply { body.model(model) }

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [ResponsesModel] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun model(model: JsonField<ResponsesModel>) = apply { body.model(model) }

        /** Alias for calling [model] with `ResponsesModel.ofString(string)`. */
        fun model(string: String) = apply { body.model(string) }

        /** Alias for calling [model] with `ResponsesModel.ofChat(chat)`. */
        fun model(chat: ChatModel) = apply { body.model(chat) }

        /**
         * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range
         * of models with different capabilities, performance characteristics, and price points.
         * Refer to the [model guide](https://developers.openai.com/api/docs/models) to browse and
         * compare available models.
         *
         * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit
         * model ID approved for your project. Set `access_programs.cyber` to match your approved
         * access.
         *
         * Alias for calling [model] with `ResponsesModel.ofOnly(only)`.
         */
        fun model(only: ResponsesModel.ResponsesOnlyModel) = apply { body.model(only) }

        /** Configuration for running moderation on the input and output of this response. */
        fun moderation(moderation: Moderation?) = apply { body.moderation(moderation) }

        /** Alias for calling [Builder.moderation] with `moderation.orElse(null)`. */
        fun moderation(moderation: Optional<Moderation>) = moderation(moderation.getOrNull())

        /**
         * Sets [Builder.moderation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.moderation] with a well-typed [Moderation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun moderation(moderation: JsonField<Moderation>) = apply { body.moderation(moderation) }

        /** Whether to allow the model to run tool calls in parallel. */
        fun parallelToolCalls(parallelToolCalls: Boolean?) = apply {
            body.parallelToolCalls(parallelToolCalls)
        }

        /**
         * Alias for [Builder.parallelToolCalls].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun parallelToolCalls(parallelToolCalls: Boolean) =
            parallelToolCalls(parallelToolCalls as Boolean?)

        /** Alias for calling [Builder.parallelToolCalls] with `parallelToolCalls.orElse(null)`. */
        fun parallelToolCalls(parallelToolCalls: Optional<Boolean>) =
            parallelToolCalls(parallelToolCalls.getOrNull())

        /**
         * Sets [Builder.parallelToolCalls] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parallelToolCalls] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parallelToolCalls(parallelToolCalls: JsonField<Boolean>) = apply {
            body.parallelToolCalls(parallelToolCalls)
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

        /**
         * You can no longer use a saved prompt to create a response. If the API returns HTTP 400
         * with `error.code` set to `saved_prompts_deprecated` and `error.param` set to `prompt`,
         * [move the prompt into your application](https://developers.openai.com/api/docs/guides/prompting/migrate-from-prompt-object).
         * Remove `prompt`, fill in the template variables, and send `model` and `input` explicitly.
         * Preserve the message roles, instructions, tools, and other settings.
         */
        @Deprecated("deprecated")
        fun prompt(prompt: ResponsePrompt?) = apply { body.prompt(prompt) }

        /** Alias for calling [Builder.prompt] with `prompt.orElse(null)`. */
        @Deprecated("deprecated")
        fun prompt(prompt: Optional<ResponsePrompt>) = prompt(prompt.getOrNull())

        /**
         * Sets [Builder.prompt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prompt] with a well-typed [ResponsePrompt] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun prompt(prompt: JsonField<ResponsePrompt>) = apply { body.prompt(prompt) }

        /**
         * Used by OpenAI to cache responses for similar requests to optimize your cache hit rates.
         * Replaces the `user` field.
         * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching).
         */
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
        fun promptCacheOptions(promptCacheOptions: PromptCacheOptions) = apply {
            body.promptCacheOptions(promptCacheOptions)
        }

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
         * Deprecated. Use `prompt_cache_options.ttl` instead.
         *
         * The retention policy for the prompt cache. Set to `24h` to enable extended prompt
         * caching, which keeps cached prefixes active for longer, up to a maximum of 24 hours.
         * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching#prompt-cache-retention).
         * This field expresses a maximum retention policy, while `prompt_cache_options.ttl`
         * expresses a minimum cache lifetime. The two fields are independent and do not interact.
         * For `gpt-5.5`, `gpt-5.5-pro`, and future models, only `24h` is supported.
         *
         * For older models that support both `in_memory` and `24h`, the default depends on your
         * organization's data retention policy:
         * - Organizations without ZDR enabled default to `24h`.
         * - Organizations with ZDR enabled default to `in_memory` when `prompt_cache_retention` is
         *   not specified.
         */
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

        /**
         * Configuration options for
         * [reasoning models](https://developers.openai.com/api/docs/guides/reasoning).
         */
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

        /**
         * A stable identifier used to help detect users of your application that may be violating
         * OpenAI's usage policies. The IDs should be a string that uniquely identifies each user,
         * with a maximum length of 128 characters. We recommend hashing their username or email
         * address, in order to avoid sending us any identifying information.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         */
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
         * Specifies the processing type used for serving the request.
         * - If set to 'auto', then the request will be processed with the service tier configured
         *   in the Project settings. Unless otherwise configured, the Project will use 'default'.
         * - If set to 'default', then the request will be processed with the standard pricing and
         *   performance for the selected model.
         * - If set to '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then
         *   the request will be processed with the Flex Processing service tier.
         * - To opt-in to [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at
         *   the request level, include the `service_tier=fast` or `service_tier=priority` parameter
         *   for Responses or Chat Completions. The response will show `service_tier=priority`
         *   regardless of if you specify `service_tier=fast` or `priority` in your request.
         * - If set to 'ultrafast', then the request will be processed with the access-controlled
         *   Ultrafast Processing service tier. Check
         *   [Ultrafast mode](https://developers.openai.com/api/docs/guides/ultrafast-mode) for
         *   eligible models and access requirements. A response served through this tier shows
         *   `service_tier=ultrafast`.
         * - When not set, the default behavior is 'auto'.
         *
         *   When the `service_tier` parameter is set, the response body will include the
         *   `service_tier` value based on the processing mode actually used to serve the request.
         *   This response value may be different from the value set in the parameter.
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

        /** Routing for customer-hosted PSP storage. */
        fun storageRouting(storageRouting: StorageRouting?) = apply {
            body.storageRouting(storageRouting)
        }

        /** Alias for calling [Builder.storageRouting] with `storageRouting.orElse(null)`. */
        fun storageRouting(storageRouting: Optional<StorageRouting>) =
            storageRouting(storageRouting.getOrNull())

        /**
         * Sets [Builder.storageRouting] to an arbitrary JSON value.
         *
         * You should usually call [Builder.storageRouting] with a well-typed [StorageRouting] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun storageRouting(storageRouting: JsonField<StorageRouting>) = apply {
            body.storageRouting(storageRouting)
        }

        /**
         * Whether to store the generated model response for later retrieval via API. Defaults to
         * true when omitted. If set to true, response data will be stored for at least 30 days,
         * subject to the
         * [data retention exceptions](https://developers.openai.com/api/docs/guides/your-data#v1responses).
         */
        fun store(store: Boolean?) = apply { body.store(store) }

        /**
         * Alias for [Builder.store].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun store(store: Boolean) = store(store as Boolean?)

        /** Alias for calling [Builder.store] with `store.orElse(null)`. */
        fun store(store: Optional<Boolean>) = store(store.getOrNull())

        /**
         * Sets [Builder.store] to an arbitrary JSON value.
         *
         * You should usually call [Builder.store] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun store(store: JsonField<Boolean>) = apply { body.store(store) }

        /** Options for streaming responses. Only set this when you set `stream: true`. */
        fun streamOptions(streamOptions: StreamOptions?) = apply {
            body.streamOptions(streamOptions)
        }

        /** Alias for calling [Builder.streamOptions] with `streamOptions.orElse(null)`. */
        fun streamOptions(streamOptions: Optional<StreamOptions>) =
            streamOptions(streamOptions.getOrNull())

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

        /**
         * What sampling temperature to use, between 0 and 2. Higher values like 0.8 will make the
         * output more random, while lower values like 0.2 will make it more focused and
         * deterministic. We generally recommend altering this or `top_p` but not both. When
         * creating a response or chat completion, omit `temperature` if your model and reasoning
         * effort require the default of `1`.
         */
        fun temperature(temperature: Double?) = apply { body.temperature(temperature) }

        /**
         * Alias for [Builder.temperature].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun temperature(temperature: Double) = temperature(temperature as Double?)

        /** Alias for calling [Builder.temperature] with `temperature.orElse(null)`. */
        fun temperature(temperature: Optional<Double>) = temperature(temperature.getOrNull())

        /**
         * Sets [Builder.temperature] to an arbitrary JSON value.
         *
         * You should usually call [Builder.temperature] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun temperature(temperature: JsonField<Double>) = apply { body.temperature(temperature) }

        /**
         * Configuration options for a text response from the model. Can be plain text or structured
         * JSON data. Learn more:
         * - [Text inputs and outputs](https://developers.openai.com/api/docs/guides/text)
         * - [Structured Outputs](https://developers.openai.com/api/docs/guides/structured-outputs)
         */
        fun text(text: ResponseTextConfig) = apply { body.text(text) }

        /**
         * Sets [Builder.text] to an arbitrary JSON value.
         *
         * You should usually call [Builder.text] with a well-typed [ResponseTextConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun text(text: JsonField<ResponseTextConfig>) = apply { body.text(text) }

        /**
         * Sets the text configuration's format to a JSON schema derived from the structure of the
         * given class. This changes the builder to a type-safe
         * [StructuredResponseCreateParams.Builder] that will build a
         * [StructuredResponseCreateParams] instance when `build()` is called.
         *
         * Use this method or the `text(StructuredResponseTextConfig<T>)` method, but not both.
         *
         * @param responseType A class from which a JSON schema will be derived to define the text
         *   configuration's format.
         * @param localValidation [JsonSchemaLocalValidation.YES] (the default) to validate the JSON
         *   schema locally when it is generated by this method to confirm that it adheres to the
         *   requirements and restrictions on JSON schemas imposed by the OpenAI specification; or
         *   [JsonSchemaLocalValidation.NO] to skip local validation and rely only on remote
         *   validation. See the SDK documentation for more details.
         * @throws IllegalArgumentException If local validation is enabled, but it fails because a
         *   valid JSON schema cannot be derived from the given class.
         */
        @JvmOverloads
        fun <T : Any> text(
            responseType: Class<T>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ) = StructuredResponseCreateParams.builder<T>().wrap(responseType, this, localValidation)

        /**
         * Sets the text configuration to a [StructuredResponseTextConfig] where the format was set
         * to a JSON schema derived from the structure of a class. This changes the builder to a
         * type-safe [StructuredResponseCreateParams.Builder] that will build a
         * [StructuredResponseCreateParams] instance when `build()` is called.
         *
         * Use this method or the `text(Class<T>)` method, but not both.
         *
         * @param text A text configuration in which the JSON schema defining the format was derived
         *   from the structure of a class. The `verbosity` parameter can also be set on the text
         *   configuration, if required.
         */
        fun <T : Any> text(text: StructuredResponseTextConfig<T>) =
            StructuredResponseCreateParams.builder<T>().wrap(text, this)

        /**
         * How the model should select which tool (or tools) to use when generating a response. See
         * the `tools` parameter to see how to specify which tools the model can call.
         */
        fun toolChoice(toolChoice: ToolChoice) = apply { body.toolChoice(toolChoice) }

        /**
         * Sets [Builder.toolChoice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolChoice] with a well-typed [ToolChoice] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun toolChoice(toolChoice: JsonField<ToolChoice>) = apply { body.toolChoice(toolChoice) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofOptions(options)`. */
        fun toolChoice(options: ToolChoiceOptions) = apply { body.toolChoice(options) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofAllowed(allowed)`. */
        fun toolChoice(allowed: ToolChoiceAllowed) = apply { body.toolChoice(allowed) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofTypes(types)`. */
        fun toolChoice(types: ToolChoiceTypes) = apply { body.toolChoice(types) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofFunction(function)`. */
        fun toolChoice(function: ToolChoiceFunction) = apply { body.toolChoice(function) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofMcp(mcp)`. */
        fun toolChoice(mcp: ToolChoiceMcp) = apply { body.toolChoice(mcp) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofCustom(custom)`. */
        fun toolChoice(custom: ToolChoiceCustom) = apply { body.toolChoice(custom) }

        /**
         * Alias for calling [toolChoice] with
         * `ToolChoice.ofSpecificProgrammaticToolCallingParam()`.
         */
        fun toolChoiceSpecificProgrammaticToolCallingParam() = apply {
            body.toolChoiceSpecificProgrammaticToolCallingParam()
        }

        /** Alias for calling [toolChoice] with `ToolChoice.ofApplyPatch(applyPatch)`. */
        fun toolChoice(applyPatch: ToolChoiceApplyPatch) = apply { body.toolChoice(applyPatch) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofShell(shell)`. */
        fun toolChoice(shell: ToolChoiceShell) = apply { body.toolChoice(shell) }

        /**
         * An array of tools the model may call while generating a response. You can specify which
         * tool to use by setting the `tool_choice` parameter.
         *
         * We support the following categories of tools:
         * - **Built-in tools**: Tools that are provided by OpenAI that extend the model's
         *   capabilities, like
         *   [web search](https://developers.openai.com/api/docs/guides/tools-web-search) or
         *   [file search](https://developers.openai.com/api/docs/guides/tools-file-search). Learn
         *   more about [built-in tools](https://developers.openai.com/api/docs/guides/tools).
         * - **MCP Tools**: Integrations with third-party systems via custom MCP servers or
         *   predefined connectors such as Google Drive and SharePoint. Learn more about
         *   [MCP Tools](https://developers.openai.com/api/docs/guides/tools-connectors-mcp).
         * - **Function calls (custom tools)**: Functions that are defined by you, enabling the
         *   model to call your own code with strongly typed arguments and outputs. Learn more about
         *   [function calling](https://developers.openai.com/api/docs/guides/function-calling). You
         *   can also use custom tools to call your own code.
         */
        fun tools(tools: List<Tool>) = apply { body.tools(tools) }

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<Tool>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tools(tools: JsonField<List<Tool>>) = apply { body.tools(tools) }

        /**
         * Adds a single [Tool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: Tool) = apply { body.addTool(tool) }

        /** Alias for calling [addTool] with `Tool.ofFunction(function)`. */
        fun addTool(function: FunctionTool) = apply { body.addTool(function) }

        /**
         * Adds a single [FunctionTool] where the JSON schema describing the function parameters is
         * derived from the fields of a given class. Local validation of that JSON schema can be
         * performed to check if the schema is likely to pass remote validation by the AI model. By
         * default, local validation is enabled; disable it by setting [localValidation] to
         * [JsonSchemaLocalValidation.NO].
         *
         * @see addTool
         */
        @JvmOverloads
        fun addTool(
            functionParametersType: Class<*>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ) = apply {
            body.addTool(responseFunctionToolFromClass(functionParametersType, localValidation))
        }

        /**
         * Derives a function schema from [functionParametersType], then customizes its definition.
         * Use this to set options such as `deferLoading` without rebuilding the generated schema.
         * Schema generation and [localValidation] behave as in the class-only overload.
         */
        @JvmOverloads
        fun addTool(
            functionParametersType: Class<*>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
            customize: Consumer<FunctionTool.Builder>,
        ) = apply {
            val tool =
                responseFunctionToolFromClass(functionParametersType, localValidation).toBuilder()
            customize.accept(tool)
            body.addTool(tool.build())
        }

        /** Alias for calling [addTool] with `Tool.ofFileSearch(fileSearch)`. */
        fun addTool(fileSearch: FileSearchTool) = apply { body.addTool(fileSearch) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * FileSearchTool.builder()
         *     .vectorStoreIds(vectorStoreIds)
         *     .build()
         * ```
         */
        fun addFileSearchTool(vectorStoreIds: List<String>) = apply {
            body.addFileSearchTool(vectorStoreIds)
        }

        /** Alias for calling [addTool] with `Tool.ofComputer(computer)`. */
        fun addTool(computer: ComputerTool) = apply { body.addTool(computer) }

        /** Alias for calling [addTool] with `Tool.ofComputerUsePreview(computerUsePreview)`. */
        fun addTool(computerUsePreview: ComputerUsePreviewTool) = apply {
            body.addTool(computerUsePreview)
        }

        /** Alias for calling [addTool] with `Tool.ofWebSearch(webSearch)`. */
        fun addTool(webSearch: WebSearchTool) = apply { body.addTool(webSearch) }

        /** Alias for calling [addTool] with `Tool.ofMcp(mcp)`. */
        fun addTool(mcp: Tool.Mcp) = apply { body.addTool(mcp) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * Tool.Mcp.builder()
         *     .serverLabel(serverLabel)
         *     .build()
         * ```
         */
        fun addMcpTool(serverLabel: String) = apply { body.addMcpTool(serverLabel) }

        /** Alias for calling [addTool] with `Tool.ofCodeInterpreter(codeInterpreter)`. */
        fun addTool(codeInterpreter: Tool.CodeInterpreter) = apply { body.addTool(codeInterpreter) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * Tool.CodeInterpreter.builder()
         *     .container(container)
         *     .build()
         * ```
         */
        fun addCodeInterpreterTool(container: Tool.CodeInterpreter.Container) = apply {
            body.addCodeInterpreterTool(container)
        }

        /**
         * Alias for calling [addCodeInterpreterTool] with
         * `Tool.CodeInterpreter.Container.ofString(string)`.
         */
        fun addCodeInterpreterTool(string: String) = apply { body.addCodeInterpreterTool(string) }

        /**
         * Alias for calling [addCodeInterpreterTool] with
         * `Tool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
         */
        fun addCodeInterpreterTool(
            codeInterpreterToolAuto: Tool.CodeInterpreter.Container.CodeInterpreterToolAuto
        ) = apply { body.addCodeInterpreterTool(codeInterpreterToolAuto) }

        /** Alias for calling [addTool] with `Tool.ofClock(clock)`. */
        fun addTool(clock: ClockTool) = apply { body.addTool(clock) }

        /** Alias for calling [addTool] with `Tool.ofProgrammaticToolCalling()`. */
        fun addToolProgrammaticToolCalling() = apply { body.addToolProgrammaticToolCalling() }

        /** Alias for calling [addTool] with `Tool.ofImageGeneration(imageGeneration)`. */
        fun addTool(imageGeneration: Tool.ImageGeneration) = apply { body.addTool(imageGeneration) }

        /** Alias for calling [addTool] with `Tool.ofLocalShell()`. */
        fun addToolLocalShell() = apply { body.addToolLocalShell() }

        /** Alias for calling [addTool] with `Tool.ofShell(shell)`. */
        fun addTool(shell: FunctionShellTool) = apply { body.addTool(shell) }

        /** Alias for calling [addTool] with `Tool.ofCustom(custom)`. */
        fun addTool(custom: CustomTool) = apply { body.addTool(custom) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * CustomTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun addCustomTool(name: String) = apply { body.addCustomTool(name) }

        /** Alias for calling [addTool] with `Tool.ofNamespace(namespace)`. */
        fun addTool(namespace: NamespaceTool) = apply { body.addTool(namespace) }

        /** Alias for calling [addTool] with `Tool.ofSearch(search)`. */
        fun addTool(search: ToolSearchTool) = apply { body.addTool(search) }

        /** Alias for calling [addTool] with `Tool.ofWebSearchPreview(webSearchPreview)`. */
        fun addTool(webSearchPreview: WebSearchPreviewTool) = apply {
            body.addTool(webSearchPreview)
        }

        /** Alias for calling [addTool] with `Tool.ofApplyPatch(applyPatch)`. */
        fun addTool(applyPatch: ApplyPatchTool) = apply { body.addTool(applyPatch) }

        /** Alias for calling [addTool] with `Tool.ofVideoRead(videoRead)`. */
        fun addTool(videoRead: ResponseVideoReadTool) = apply { body.addTool(videoRead) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * ResponseVideoReadTool.builder()
         *     .execution(execution)
         *     .build()
         * ```
         */
        fun addVideoReadTool(execution: ResponseVideoReadTool.Execution) = apply {
            body.addVideoReadTool(execution)
        }

        /**
         * An integer between 0 and 20 specifying the maximum number of most likely tokens to return
         * at each token position, each with an associated log probability. In some cases, the
         * number of returned tokens may be fewer than requested.
         */
        fun topLogprobs(topLogprobs: Long?) = apply { body.topLogprobs(topLogprobs) }

        /**
         * Alias for [Builder.topLogprobs].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun topLogprobs(topLogprobs: Long) = topLogprobs(topLogprobs as Long?)

        /** Alias for calling [Builder.topLogprobs] with `topLogprobs.orElse(null)`. */
        fun topLogprobs(topLogprobs: Optional<Long>) = topLogprobs(topLogprobs.getOrNull())

        /**
         * Sets [Builder.topLogprobs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.topLogprobs] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun topLogprobs(topLogprobs: JsonField<Long>) = apply { body.topLogprobs(topLogprobs) }

        /**
         * An alternative to sampling with temperature, called nucleus sampling, where the model
         * considers the results of the tokens with top_p probability mass. So 0.1 means only the
         * tokens comprising the top 10% probability mass are considered.
         *
         * We generally recommend altering this or `temperature` but not both. The schema lists `1`
         * as the default. When creating a response or chat completion, omit `top_p` to use the
         * default for your model and API. Responses can reject an explicit `1` with reasoning
         * enabled. Chat Completions can reject `0` even with reasoning disabled. See the
         * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
         */
        fun topP(topP: Double?) = apply { body.topP(topP) }

        /**
         * Alias for [Builder.topP].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun topP(topP: Double) = topP(topP as Double?)

        /** Alias for calling [Builder.topP] with `topP.orElse(null)`. */
        fun topP(topP: Optional<Double>) = topP(topP.getOrNull())

        /**
         * Sets [Builder.topP] to an arbitrary JSON value.
         *
         * You should usually call [Builder.topP] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun topP(topP: JsonField<Double>) = apply { body.topP(topP) }

        /**
         * The truncation strategy to use for the model response.
         * - `auto`: If the input to this Response exceeds the model's context window size, the
         *   model will truncate the response to fit the context window by dropping items from the
         *   beginning of the conversation. On some models, trimming can begin earlier because the
         *   API subtracts the model's maximum output allowance from its input limit, even if you
         *   set a lower `max_output_tokens`.
         * - `disabled` (default): If the input size will exceed the context window size for a
         *   model, the request will fail with a 400 error.
         */
        @Deprecated("deprecated")
        fun truncation(truncation: Truncation?) = apply { body.truncation(truncation) }

        /** Alias for calling [Builder.truncation] with `truncation.orElse(null)`. */
        @Deprecated("deprecated")
        fun truncation(truncation: Optional<Truncation>) = truncation(truncation.getOrNull())

        /**
         * Sets [Builder.truncation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.truncation] with a well-typed [Truncation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun truncation(truncation: JsonField<Truncation>) = apply { body.truncation(truncation) }

        /**
         * This field is being replaced by `safety_identifier` and `prompt_cache_key`. Use
         * `prompt_cache_key` instead to maintain caching optimizations. A stable identifier for
         * your end-users. Used to boost cache hit rates by better bucketing similar requests and to
         * help OpenAI detect and prevent abuse.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         */
        @Deprecated("deprecated") fun user(user: String) = apply { body.user(user) }

        /**
         * Sets [Builder.user] to an arbitrary JSON value.
         *
         * You should usually call [Builder.user] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("deprecated") fun user(user: JsonField<String>) = apply { body.user(user) }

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
         * Returns an immutable instance of [ResponseCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ResponseCreateParams =
            ResponseCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val accessPrograms: JsonField<AccessPrograms>,
        private val background: JsonField<Boolean>,
        private val backgroundOptions: JsonField<BackgroundOptions>,
        private val contextManagement: JsonField<List<ContextManagement>>,
        private val conversation: JsonField<Conversation>,
        private val image: JsonField<Image>,
        private val include: JsonField<List<ResponseIncludable>>,
        private val input: JsonField<Input>,
        private val instructions: JsonField<String>,
        private val maxOutputTokens: JsonField<Long>,
        private val maxToolCalls: JsonField<Long>,
        private val metadata: JsonField<Metadata>,
        private val model: JsonField<ResponsesModel>,
        private val moderation: JsonField<Moderation>,
        private val parallelToolCalls: JsonField<Boolean>,
        private val previousResponseId: JsonField<String>,
        private val prompt: JsonField<ResponsePrompt>,
        private val promptCacheKey: JsonField<String>,
        private val promptCacheOptions: JsonField<PromptCacheOptions>,
        private val promptCacheRetention: JsonField<PromptCacheRetention>,
        private val reasoning: JsonField<Reasoning>,
        private val safetyIdentifier: JsonField<String>,
        private val serviceTier: JsonField<ServiceTier>,
        private val storageRouting: JsonField<StorageRouting>,
        private val store: JsonField<Boolean>,
        private val streamOptions: JsonField<StreamOptions>,
        private val temperature: JsonField<Double>,
        private val text: JsonField<ResponseTextConfig>,
        private val toolChoice: JsonField<ToolChoice>,
        private val tools: JsonField<List<Tool>>,
        private val topLogprobs: JsonField<Long>,
        private val topP: JsonField<Double>,
        private val truncation: JsonField<Truncation>,
        private val user: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("access_programs")
            @ExcludeMissing
            accessPrograms: JsonField<AccessPrograms> = JsonMissing.of(),
            @JsonProperty("background")
            @ExcludeMissing
            background: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("background_options")
            @ExcludeMissing
            backgroundOptions: JsonField<BackgroundOptions> = JsonMissing.of(),
            @JsonProperty("context_management")
            @ExcludeMissing
            contextManagement: JsonField<List<ContextManagement>> = JsonMissing.of(),
            @JsonProperty("conversation")
            @ExcludeMissing
            conversation: JsonField<Conversation> = JsonMissing.of(),
            @JsonProperty("image") @ExcludeMissing image: JsonField<Image> = JsonMissing.of(),
            @JsonProperty("include")
            @ExcludeMissing
            include: JsonField<List<ResponseIncludable>> = JsonMissing.of(),
            @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("max_output_tokens")
            @ExcludeMissing
            maxOutputTokens: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("max_tool_calls")
            @ExcludeMissing
            maxToolCalls: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("model")
            @ExcludeMissing
            model: JsonField<ResponsesModel> = JsonMissing.of(),
            @JsonProperty("moderation")
            @ExcludeMissing
            moderation: JsonField<Moderation> = JsonMissing.of(),
            @JsonProperty("parallel_tool_calls")
            @ExcludeMissing
            parallelToolCalls: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("previous_response_id")
            @ExcludeMissing
            previousResponseId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prompt")
            @ExcludeMissing
            prompt: JsonField<ResponsePrompt> = JsonMissing.of(),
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
            @JsonProperty("storage_routing")
            @ExcludeMissing
            storageRouting: JsonField<StorageRouting> = JsonMissing.of(),
            @JsonProperty("store") @ExcludeMissing store: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("stream_options")
            @ExcludeMissing
            streamOptions: JsonField<StreamOptions> = JsonMissing.of(),
            @JsonProperty("temperature")
            @ExcludeMissing
            temperature: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("text")
            @ExcludeMissing
            text: JsonField<ResponseTextConfig> = JsonMissing.of(),
            @JsonProperty("tool_choice")
            @ExcludeMissing
            toolChoice: JsonField<ToolChoice> = JsonMissing.of(),
            @JsonProperty("tools") @ExcludeMissing tools: JsonField<List<Tool>> = JsonMissing.of(),
            @JsonProperty("top_logprobs")
            @ExcludeMissing
            topLogprobs: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("top_p") @ExcludeMissing topP: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("truncation")
            @ExcludeMissing
            truncation: JsonField<Truncation> = JsonMissing.of(),
            @JsonProperty("user") @ExcludeMissing user: JsonField<String> = JsonMissing.of(),
        ) : this(
            accessPrograms,
            background,
            backgroundOptions,
            contextManagement,
            conversation,
            image,
            include,
            input,
            instructions,
            maxOutputTokens,
            maxToolCalls,
            metadata,
            model,
            moderation,
            parallelToolCalls,
            previousResponseId,
            prompt,
            promptCacheKey,
            promptCacheOptions,
            promptCacheRetention,
            reasoning,
            safetyIdentifier,
            serviceTier,
            storageRouting,
            store,
            streamOptions,
            temperature,
            text,
            toolChoice,
            tools,
            topLogprobs,
            topP,
            truncation,
            user,
            mutableMapOf(),
        )

        /**
         * Domain-specific access programs to use for this request. Returns empty if the JSON
         * property is missing or null.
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
         * Whether to run the model response in the background.
         * [Learn more](https://developers.openai.com/api/docs/guides/background). Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun background(): java.util.Optional<Boolean> = background.getOptional("background")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun backgroundOrThrow(): Boolean = background.getRequired("background")

        /**
         * Options for background execution on HTTP requests. The `2h` and `8h` completion windows
         * require `background: true`, Standard processing, and `stream: false` or omitted. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun backgroundOptions(): java.util.Optional<BackgroundOptions> =
            backgroundOptions.getOptional("background_options")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun backgroundOptionsOrThrow(): BackgroundOptions =
            backgroundOptions.getRequired("background_options")

        /**
         * Context management configuration for this request. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun contextManagement(): java.util.Optional<List<ContextManagement>> =
            contextManagement.getOptional("context_management")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun contextManagementOrThrow(): List<ContextManagement> =
            contextManagement.getRequired("context_management")

        /**
         * The conversation that this response belongs to. Items from this conversation are
         * prepended to `input_items` for this response request. Input items and output items from
         * this response are automatically added to this conversation after this response completes.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun conversation(): java.util.Optional<Conversation> =
            conversation.getOptional("conversation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun conversationOrThrow(): Conversation = conversation.getRequired("conversation")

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
         * Specify additional output data to include in the model response. Currently supported
         * values are:
         * - `web_search_call.action.sources`: Include the sources of the web search tool call.
         * - `code_interpreter_call.outputs`: Includes the outputs of python code execution in code
         *   interpreter tool call items.
         * - `computer_call_output.output.image_url`: Include image urls from the computer call
         *   output.
         * - `file_search_call.results`: Include the search results of the file search tool call.
         * - `message.input_image.image_url`: Include image urls from the input message.
         * - `message.output_text.logprobs`: Include logprobs with assistant messages.
         * - `reasoning.encrypted_content`: Includes an encrypted version of reasoning tokens in
         *   reasoning item outputs. This enables reasoning items to be used in multi-turn
         *   conversations when using the Responses API statelessly (like when the `store` parameter
         *   is set to `false`, or when an organization is enrolled in the zero data retention
         *   program). Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun include(): java.util.Optional<List<ResponseIncludable>> = include.getOptional("include")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun includeOrThrow(): List<ResponseIncludable> = include.getRequired("include")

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
         * A system (or developer) message inserted into the model's context.
         *
         * When using along with `previous_response_id`, the instructions from a previous response
         * will not be carried over to the next response. This makes it simple to swap out system
         * (or developer) messages in new responses. Returns empty if the JSON property is missing
         * or null.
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
         * An upper bound for the number of tokens that can be generated for a response, including
         * visible output tokens and
         * [reasoning tokens](https://developers.openai.com/api/docs/guides/reasoning). Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun maxOutputTokens(): java.util.Optional<Long> =
            maxOutputTokens.getOptional("max_output_tokens")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun maxOutputTokensOrThrow(): Long = maxOutputTokens.getRequired("max_output_tokens")

        /**
         * The maximum number of total calls to built-in tools that can be processed in a response.
         * This maximum number applies across all built-in tool calls, not per individual tool. Any
         * further attempts to call a tool by the model will be ignored. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun maxToolCalls(): java.util.Optional<Long> = maxToolCalls.getOptional("max_tool_calls")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun maxToolCallsOrThrow(): Long = maxToolCalls.getRequired("max_tool_calls")

        /**
         * Set of 16 key-value pairs that can be attached to an object. This can be useful for
         * storing additional information about the object in a structured format.
         *
         * Keys are strings with a maximum length of 64 characters. Values are strings with a
         * maximum length of 512 characters. Returns empty if the JSON property is missing or null.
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
         * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide range
         * of models with different capabilities, performance characteristics, and price points.
         * Refer to the [model guide](https://developers.openai.com/api/docs/models) to browse and
         * compare available models.
         *
         * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an explicit
         * model ID approved for your project. Set `access_programs.cyber` to match your approved
         * access. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun model(): java.util.Optional<ResponsesModel> = model.getOptional("model")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelOrThrow(): ResponsesModel = model.getRequired("model")

        /**
         * Configuration for running moderation on the input and output of this response. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun moderation(): java.util.Optional<Moderation> = moderation.getOptional("moderation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun moderationOrThrow(): Moderation = moderation.getRequired("moderation")

        /**
         * Whether to allow the model to run tool calls in parallel. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun parallelToolCalls(): java.util.Optional<Boolean> =
            parallelToolCalls.getOptional("parallel_tool_calls")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun parallelToolCallsOrThrow(): Boolean =
            parallelToolCalls.getRequired("parallel_tool_calls")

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
         * You can no longer use a saved prompt to create a response. If the API returns HTTP 400
         * with `error.code` set to `saved_prompts_deprecated` and `error.param` set to `prompt`,
         * [move the prompt into your application](https://developers.openai.com/api/docs/guides/prompting/migrate-from-prompt-object).
         * Remove `prompt`, fill in the template variables, and send `model` and `input` explicitly.
         * Preserve the message roles, instructions, tools, and other settings. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun prompt(): java.util.Optional<ResponsePrompt> = prompt.getOptional("prompt")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated") fun promptOrThrow(): ResponsePrompt = prompt.getRequired("prompt")

        /**
         * Used by OpenAI to cache responses for similar requests to optimize your cache hit rates.
         * Replaces the `user` field.
         * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching). Returns empty
         * if the JSON property is missing or null.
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
         * Deprecated. Use `prompt_cache_options.ttl` instead.
         *
         * The retention policy for the prompt cache. Set to `24h` to enable extended prompt
         * caching, which keeps cached prefixes active for longer, up to a maximum of 24 hours.
         * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching#prompt-cache-retention).
         * This field expresses a maximum retention policy, while `prompt_cache_options.ttl`
         * expresses a minimum cache lifetime. The two fields are independent and do not interact.
         * For `gpt-5.5`, `gpt-5.5-pro`, and future models, only `24h` is supported.
         *
         * For older models that support both `in_memory` and `24h`, the default depends on your
         * organization's data retention policy:
         * - Organizations without ZDR enabled default to `24h`.
         * - Organizations with ZDR enabled default to `in_memory` when `prompt_cache_retention` is
         *   not specified. Returns empty if the JSON property is missing or null.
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
         * Configuration options for
         * [reasoning models](https://developers.openai.com/api/docs/guides/reasoning). Returns
         * empty if the JSON property is missing or null.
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
         * A stable identifier used to help detect users of your application that may be violating
         * OpenAI's usage policies. The IDs should be a string that uniquely identifies each user,
         * with a maximum length of 128 characters. We recommend hashing their username or email
         * address, in order to avoid sending us any identifying information.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         * Returns empty if the JSON property is missing or null.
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
         * Specifies the processing type used for serving the request.
         * - If set to 'auto', then the request will be processed with the service tier configured
         *   in the Project settings. Unless otherwise configured, the Project will use 'default'.
         * - If set to 'default', then the request will be processed with the standard pricing and
         *   performance for the selected model.
         * - If set to '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then
         *   the request will be processed with the Flex Processing service tier.
         * - To opt-in to [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at
         *   the request level, include the `service_tier=fast` or `service_tier=priority` parameter
         *   for Responses or Chat Completions. The response will show `service_tier=priority`
         *   regardless of if you specify `service_tier=fast` or `priority` in your request.
         * - If set to 'ultrafast', then the request will be processed with the access-controlled
         *   Ultrafast Processing service tier. Check
         *   [Ultrafast mode](https://developers.openai.com/api/docs/guides/ultrafast-mode) for
         *   eligible models and access requirements. A response served through this tier shows
         *   `service_tier=ultrafast`.
         * - When not set, the default behavior is 'auto'.
         *
         *   When the `service_tier` parameter is set, the response body will include the
         *   `service_tier` value based on the processing mode actually used to serve the request.
         *   This response value may be different from the value set in the parameter. Returns empty
         *   if the JSON property is missing or null.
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
         * Routing for customer-hosted PSP storage. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun storageRouting(): java.util.Optional<StorageRouting> =
            storageRouting.getOptional("storage_routing")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun storageRoutingOrThrow(): StorageRouting = storageRouting.getRequired("storage_routing")

        /**
         * Whether to store the generated model response for later retrieval via API. Defaults to
         * true when omitted. If set to true, response data will be stored for at least 30 days,
         * subject to the
         * [data retention exceptions](https://developers.openai.com/api/docs/guides/your-data#v1responses).
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun store(): java.util.Optional<Boolean> = store.getOptional("store")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun storeOrThrow(): Boolean = store.getRequired("store")

        /**
         * Options for streaming responses. Only set this when you set `stream: true`. Returns empty
         * if the JSON property is missing or null.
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
         * What sampling temperature to use, between 0 and 2. Higher values like 0.8 will make the
         * output more random, while lower values like 0.2 will make it more focused and
         * deterministic. We generally recommend altering this or `top_p` but not both. When
         * creating a response or chat completion, omit `temperature` if your model and reasoning
         * effort require the default of `1`. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun temperature(): java.util.Optional<Double> = temperature.getOptional("temperature")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun temperatureOrThrow(): Double = temperature.getRequired("temperature")

        /**
         * Configuration options for a text response from the model. Can be plain text or structured
         * JSON data. Learn more:
         * - [Text inputs and outputs](https://developers.openai.com/api/docs/guides/text)
         * - [Structured Outputs](https://developers.openai.com/api/docs/guides/structured-outputs)
         *   Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun text(): java.util.Optional<ResponseTextConfig> = text.getOptional("text")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun textOrThrow(): ResponseTextConfig = text.getRequired("text")

        /**
         * How the model should select which tool (or tools) to use when generating a response. See
         * the `tools` parameter to see how to specify which tools the model can call. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun toolChoice(): java.util.Optional<ToolChoice> = toolChoice.getOptional("tool_choice")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun toolChoiceOrThrow(): ToolChoice = toolChoice.getRequired("tool_choice")

        /**
         * An array of tools the model may call while generating a response. You can specify which
         * tool to use by setting the `tool_choice` parameter.
         *
         * We support the following categories of tools:
         * - **Built-in tools**: Tools that are provided by OpenAI that extend the model's
         *   capabilities, like
         *   [web search](https://developers.openai.com/api/docs/guides/tools-web-search) or
         *   [file search](https://developers.openai.com/api/docs/guides/tools-file-search). Learn
         *   more about [built-in tools](https://developers.openai.com/api/docs/guides/tools).
         * - **MCP Tools**: Integrations with third-party systems via custom MCP servers or
         *   predefined connectors such as Google Drive and SharePoint. Learn more about
         *   [MCP Tools](https://developers.openai.com/api/docs/guides/tools-connectors-mcp).
         * - **Function calls (custom tools)**: Functions that are defined by you, enabling the
         *   model to call your own code with strongly typed arguments and outputs. Learn more about
         *   [function calling](https://developers.openai.com/api/docs/guides/function-calling). You
         *   can also use custom tools to call your own code. Returns empty if the JSON property is
         *   missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun tools(): java.util.Optional<List<Tool>> = tools.getOptional("tools")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun toolsOrThrow(): List<Tool> = tools.getRequired("tools")

        /**
         * An integer between 0 and 20 specifying the maximum number of most likely tokens to return
         * at each token position, each with an associated log probability. In some cases, the
         * number of returned tokens may be fewer than requested. Returns empty if the JSON property
         * is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun topLogprobs(): java.util.Optional<Long> = topLogprobs.getOptional("top_logprobs")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun topLogprobsOrThrow(): Long = topLogprobs.getRequired("top_logprobs")

        /**
         * An alternative to sampling with temperature, called nucleus sampling, where the model
         * considers the results of the tokens with top_p probability mass. So 0.1 means only the
         * tokens comprising the top 10% probability mass are considered.
         *
         * We generally recommend altering this or `temperature` but not both. The schema lists `1`
         * as the default. When creating a response or chat completion, omit `top_p` to use the
         * default for your model and API. Responses can reject an explicit `1` with reasoning
         * enabled. Chat Completions can reject `0` even with reasoning disabled. See the
         * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun topP(): java.util.Optional<Double> = topP.getOptional("top_p")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun topPOrThrow(): Double = topP.getRequired("top_p")

        /**
         * The truncation strategy to use for the model response.
         * - `auto`: If the input to this Response exceeds the model's context window size, the
         *   model will truncate the response to fit the context window by dropping items from the
         *   beginning of the conversation. On some models, trimming can begin earlier because the
         *   API subtracts the model's maximum output allowance from its input limit, even if you
         *   set a lower `max_output_tokens`.
         * - `disabled` (default): If the input size will exceed the context window size for a
         *   model, the request will fail with a 400 error. Returns empty if the JSON property is
         *   missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun truncation(): java.util.Optional<Truncation> = truncation.getOptional("truncation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated")
        fun truncationOrThrow(): Truncation = truncation.getRequired("truncation")

        /**
         * This field is being replaced by `safety_identifier` and `prompt_cache_key`. Use
         * `prompt_cache_key` instead to maintain caching optimizations. A stable identifier for
         * your end-users. Used to boost cache hit rates by better bucketing similar requests and to
         * help OpenAI detect and prevent abuse.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated") fun user(): java.util.Optional<String> = user.getOptional("user")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated") fun userOrThrow(): String = user.getRequired("user")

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
         * Returns the raw JSON value of [background].
         *
         * Unlike [background], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("background")
        @ExcludeMissing
        fun _background(): JsonField<Boolean> = background

        /**
         * Returns the raw JSON value of [backgroundOptions].
         *
         * Unlike [backgroundOptions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("background_options")
        @ExcludeMissing
        fun _backgroundOptions(): JsonField<BackgroundOptions> = backgroundOptions

        /**
         * Returns the raw JSON value of [contextManagement].
         *
         * Unlike [contextManagement], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("context_management")
        @ExcludeMissing
        fun _contextManagement(): JsonField<List<ContextManagement>> = contextManagement

        /**
         * Returns the raw JSON value of [conversation].
         *
         * Unlike [conversation], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("conversation")
        @ExcludeMissing
        fun _conversation(): JsonField<Conversation> = conversation

        /**
         * Returns the raw JSON value of [image].
         *
         * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<Image> = image

        /**
         * Returns the raw JSON value of [include].
         *
         * Unlike [include], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("include")
        @ExcludeMissing
        fun _include(): JsonField<List<ResponseIncludable>> = include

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
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [maxOutputTokens].
         *
         * Unlike [maxOutputTokens], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("max_output_tokens")
        @ExcludeMissing
        fun _maxOutputTokens(): JsonField<Long> = maxOutputTokens

        /**
         * Returns the raw JSON value of [maxToolCalls].
         *
         * Unlike [maxToolCalls], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("max_tool_calls")
        @ExcludeMissing
        fun _maxToolCalls(): JsonField<Long> = maxToolCalls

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
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<ResponsesModel> = model

        /**
         * Returns the raw JSON value of [moderation].
         *
         * Unlike [moderation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("moderation")
        @ExcludeMissing
        fun _moderation(): JsonField<Moderation> = moderation

        /**
         * Returns the raw JSON value of [parallelToolCalls].
         *
         * Unlike [parallelToolCalls], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("parallel_tool_calls")
        @ExcludeMissing
        fun _parallelToolCalls(): JsonField<Boolean> = parallelToolCalls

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
         * Returns the raw JSON value of [prompt].
         *
         * Unlike [prompt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("prompt")
        @ExcludeMissing
        fun _prompt(): JsonField<ResponsePrompt> = prompt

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
         * Returns the raw JSON value of [storageRouting].
         *
         * Unlike [storageRouting], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("storage_routing")
        @ExcludeMissing
        fun _storageRouting(): JsonField<StorageRouting> = storageRouting

        /**
         * Returns the raw JSON value of [store].
         *
         * Unlike [store], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("store") @ExcludeMissing fun _store(): JsonField<Boolean> = store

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
         * Returns the raw JSON value of [temperature].
         *
         * Unlike [temperature], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("temperature")
        @ExcludeMissing
        fun _temperature(): JsonField<Double> = temperature

        /**
         * Returns the raw JSON value of [text].
         *
         * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<ResponseTextConfig> = text

        /**
         * Returns the raw JSON value of [toolChoice].
         *
         * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tool_choice")
        @ExcludeMissing
        fun _toolChoice(): JsonField<ToolChoice> = toolChoice

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<Tool>> = tools

        /**
         * Returns the raw JSON value of [topLogprobs].
         *
         * Unlike [topLogprobs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("top_logprobs")
        @ExcludeMissing
        fun _topLogprobs(): JsonField<Long> = topLogprobs

        /**
         * Returns the raw JSON value of [topP].
         *
         * Unlike [topP], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("top_p") @ExcludeMissing fun _topP(): JsonField<Double> = topP

        /**
         * Returns the raw JSON value of [truncation].
         *
         * Unlike [truncation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("truncation")
        @ExcludeMissing
        fun _truncation(): JsonField<Truncation> = truncation

        /**
         * Returns the raw JSON value of [user].
         *
         * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("user")
        @ExcludeMissing
        fun _user(): JsonField<String> = user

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
                "background" to this.background,
                "background_options" to this.backgroundOptions,
                "context_management" to this.contextManagement,
                "conversation" to this.conversation,
                "image" to this.image,
                "include" to this.include,
                "input" to this.input,
                "instructions" to this.instructions,
                "max_output_tokens" to this.maxOutputTokens,
                "max_tool_calls" to this.maxToolCalls,
                "metadata" to this.metadata,
                "model" to this.model,
                "moderation" to this.moderation,
                "parallel_tool_calls" to this.parallelToolCalls,
                "previous_response_id" to this.previousResponseId,
                "prompt" to this.prompt,
                "prompt_cache_key" to this.promptCacheKey,
                "prompt_cache_options" to this.promptCacheOptions,
                "prompt_cache_retention" to this.promptCacheRetention,
                "reasoning" to this.reasoning,
                "safety_identifier" to this.safetyIdentifier,
                "service_tier" to this.serviceTier,
                "storage_routing" to this.storageRouting,
                "store" to this.store,
                "stream_options" to this.streamOptions,
                "temperature" to this.temperature,
                "text" to this.text,
                "tool_choice" to this.toolChoice,
                "tools" to this.tools,
                "top_logprobs" to this.topLogprobs,
                "top_p" to this.topP,
                "truncation" to this.truncation,
                "user" to this.user,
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
            private var background: JsonField<Boolean> = JsonMissing.of()
            private var backgroundOptions: JsonField<BackgroundOptions> = JsonMissing.of()
            private var contextManagement: JsonField<MutableList<ContextManagement>>? = null
            private var conversation: JsonField<Conversation> = JsonMissing.of()
            private var image: JsonField<Image> = JsonMissing.of()
            private var include: JsonField<MutableList<ResponseIncludable>>? = null
            private var input: JsonField<Input> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var maxOutputTokens: JsonField<Long> = JsonMissing.of()
            private var maxToolCalls: JsonField<Long> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var model: JsonField<ResponsesModel> = JsonMissing.of()
            private var moderation: JsonField<Moderation> = JsonMissing.of()
            private var parallelToolCalls: JsonField<Boolean> = JsonMissing.of()
            private var previousResponseId: JsonField<String> = JsonMissing.of()
            private var prompt: JsonField<ResponsePrompt> = JsonMissing.of()
            private var promptCacheKey: JsonField<String> = JsonMissing.of()
            private var promptCacheOptions: JsonField<PromptCacheOptions> = JsonMissing.of()
            private var promptCacheRetention: JsonField<PromptCacheRetention> = JsonMissing.of()
            private var reasoning: JsonField<Reasoning> = JsonMissing.of()
            private var safetyIdentifier: JsonField<String> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var storageRouting: JsonField<StorageRouting> = JsonMissing.of()
            private var store: JsonField<Boolean> = JsonMissing.of()
            private var streamOptions: JsonField<StreamOptions> = JsonMissing.of()
            private var temperature: JsonField<Double> = JsonMissing.of()
            private var text: JsonField<ResponseTextConfig> = JsonMissing.of()
            private var toolChoice: JsonField<ToolChoice> = JsonMissing.of()
            private var tools: JsonField<MutableList<Tool>>? = null
            private var topLogprobs: JsonField<Long> = JsonMissing.of()
            private var topP: JsonField<Double> = JsonMissing.of()
            private var truncation: JsonField<Truncation> = JsonMissing.of()
            private var user: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                accessPrograms = body.accessPrograms
                background = body.background
                backgroundOptions = body.backgroundOptions
                contextManagement = body.contextManagement.map { it.toMutableList() }
                conversation = body.conversation
                image = body.image
                include = body.include.map { it.toMutableList() }
                input = body.input
                instructions = body.instructions
                maxOutputTokens = body.maxOutputTokens
                maxToolCalls = body.maxToolCalls
                metadata = body.metadata
                model = body.model
                moderation = body.moderation
                parallelToolCalls = body.parallelToolCalls
                previousResponseId = body.previousResponseId
                prompt = body.prompt
                promptCacheKey = body.promptCacheKey
                promptCacheOptions = body.promptCacheOptions
                promptCacheRetention = body.promptCacheRetention
                reasoning = body.reasoning
                safetyIdentifier = body.safetyIdentifier
                serviceTier = body.serviceTier
                storageRouting = body.storageRouting
                store = body.store
                streamOptions = body.streamOptions
                temperature = body.temperature
                text = body.text
                toolChoice = body.toolChoice
                tools = body.tools.map { it.toMutableList() }
                topLogprobs = body.topLogprobs
                topP = body.topP
                truncation = body.truncation
                user = body.user
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Domain-specific access programs to use for this request. */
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
             * Whether to run the model response in the background.
             * [Learn more](https://developers.openai.com/api/docs/guides/background).
             */
            fun background(background: Boolean?) = background(JsonField.ofNullable(background))

            /**
             * Alias for [Builder.background].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun background(background: Boolean) = background(background as Boolean?)

            /** Alias for calling [Builder.background] with `background.orElse(null)`. */
            fun background(background: Optional<Boolean>) = background(background.getOrNull())

            /**
             * Sets [Builder.background] to an arbitrary JSON value.
             *
             * You should usually call [Builder.background] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun background(background: JsonField<Boolean>) = apply { this.background = background }

            /**
             * Options for background execution on HTTP requests. The `2h` and `8h` completion
             * windows require `background: true`, Standard processing, and `stream: false` or
             * omitted.
             */
            fun backgroundOptions(backgroundOptions: BackgroundOptions) =
                backgroundOptions(JsonField.of(backgroundOptions))

            /**
             * Sets [Builder.backgroundOptions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.backgroundOptions] with a well-typed
             * [BackgroundOptions] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun backgroundOptions(backgroundOptions: JsonField<BackgroundOptions>) = apply {
                this.backgroundOptions = backgroundOptions
            }

            /** Context management configuration for this request. */
            fun contextManagement(contextManagement: List<ContextManagement>?) =
                contextManagement(JsonField.ofNullable(contextManagement))

            /**
             * Alias for calling [Builder.contextManagement] with `contextManagement.orElse(null)`.
             */
            fun contextManagement(contextManagement: Optional<List<ContextManagement>>) =
                contextManagement(contextManagement.getOrNull())

            /**
             * Sets [Builder.contextManagement] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contextManagement] with a well-typed
             * `List<ContextManagement>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun contextManagement(contextManagement: JsonField<List<ContextManagement>>) = apply {
                this.contextManagement = contextManagement.map { it.toMutableList() }
            }

            /**
             * Adds a single [ContextManagement] to [Builder.contextManagement].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addContextManagement(contextManagement: ContextManagement) = apply {
                this.contextManagement =
                    (this.contextManagement?.takeUnless { it.isMissing() }
                            ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("contextManagement", it).add(contextManagement) }
            }

            /**
             * The conversation that this response belongs to. Items from this conversation are
             * prepended to `input_items` for this response request. Input items and output items
             * from this response are automatically added to this conversation after this response
             * completes.
             */
            fun conversation(conversation: Conversation?) =
                conversation(JsonField.ofNullable(conversation))

            /** Alias for calling [Builder.conversation] with `conversation.orElse(null)`. */
            fun conversation(conversation: Optional<Conversation>) =
                conversation(conversation.getOrNull())

            /**
             * Sets [Builder.conversation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.conversation] with a well-typed [Conversation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun conversation(conversation: JsonField<Conversation>) = apply {
                this.conversation = conversation
            }

            /** Alias for calling [conversation] with `Conversation.ofId(id)`. */
            fun conversation(id: String) = conversation(Conversation.ofId(id))

            /**
             * Alias for calling [conversation] with
             * `Conversation.ofResponseConversationParam(responseConversationParam)`.
             */
            fun conversation(responseConversationParam: ResponseConversationParam) =
                conversation(Conversation.ofResponseConversationParam(responseConversationParam))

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
             * Specify additional output data to include in the model response. Currently supported
             * values are:
             * - `web_search_call.action.sources`: Include the sources of the web search tool call.
             * - `code_interpreter_call.outputs`: Includes the outputs of python code execution in
             *   code interpreter tool call items.
             * - `computer_call_output.output.image_url`: Include image urls from the computer call
             *   output.
             * - `file_search_call.results`: Include the search results of the file search tool
             *   call.
             * - `message.input_image.image_url`: Include image urls from the input message.
             * - `message.output_text.logprobs`: Include logprobs with assistant messages.
             * - `reasoning.encrypted_content`: Includes an encrypted version of reasoning tokens in
             *   reasoning item outputs. This enables reasoning items to be used in multi-turn
             *   conversations when using the Responses API statelessly (like when the `store`
             *   parameter is set to `false`, or when an organization is enrolled in the zero data
             *   retention program).
             */
            fun include(include: List<ResponseIncludable>?) = include(JsonField.ofNullable(include))

            /** Alias for calling [Builder.include] with `include.orElse(null)`. */
            fun include(include: Optional<List<ResponseIncludable>>) = include(include.getOrNull())

            /**
             * Sets [Builder.include] to an arbitrary JSON value.
             *
             * You should usually call [Builder.include] with a well-typed
             * `List<ResponseIncludable>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun include(include: JsonField<List<ResponseIncludable>>) = apply {
                this.include = include.map { it.toMutableList() }
            }

            /**
             * Adds a single [ResponseIncludable] to [Builder.include].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInclude(include: ResponseIncludable) = apply {
                this.include =
                    (this.include?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("include", it).add(include) }
            }

            /**
             * Text, image, file, audio, or video inputs used to generate a response. You can
             * include audio in user messages and in function and custom tool outputs. For each
             * `input_audio` part, supply exactly one of `audio_url` (a base64 data URL) or
             * `file_id` (an uploaded audio file). Remote audio URLs are not supported. For video,
             * set the same `execution` on `video_read` and each new `input_video_reference`. Use
             * `file_id` for server execution or `video_id` for client execution.
             */
            fun input(input: Input) = input(JsonField.of(input))

            /**
             * Sets [Builder.input] to an arbitrary JSON value.
             *
             * You should usually call [Builder.input] with a well-typed [Input] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun input(input: JsonField<Input>) = apply { this.input = input }

            /** Alias for calling [input] with `Input.ofText(text)`. */
            fun input(text: String) = input(Input.ofText(text))

            /** Alias for calling [input] with `Input.ofResponse(response)`. */
            fun inputOfResponse(response: List<ResponseInputItem>) =
                input(Input.ofResponse(response))

            /** Alias for calling [input] with `Input.ofMediaInputItemList(mediaInputItemList)`. */
            fun inputOfMediaInputItemList(mediaInputItemList: List<ResponseMediaInputItem>) =
                input(Input.ofMediaInputItemList(mediaInputItemList))

            /**
             * A system (or developer) message inserted into the model's context.
             *
             * When using along with `previous_response_id`, the instructions from a previous
             * response will not be carried over to the next response. This makes it simple to swap
             * out system (or developer) messages in new responses.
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

            /**
             * An upper bound for the number of tokens that can be generated for a response,
             * including visible output tokens and
             * [reasoning tokens](https://developers.openai.com/api/docs/guides/reasoning).
             */
            fun maxOutputTokens(maxOutputTokens: Long?) =
                maxOutputTokens(JsonField.ofNullable(maxOutputTokens))

            /**
             * Alias for [Builder.maxOutputTokens].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun maxOutputTokens(maxOutputTokens: Long) = maxOutputTokens(maxOutputTokens as Long?)

            /** Alias for calling [Builder.maxOutputTokens] with `maxOutputTokens.orElse(null)`. */
            fun maxOutputTokens(maxOutputTokens: Optional<Long>) =
                maxOutputTokens(maxOutputTokens.getOrNull())

            /**
             * Sets [Builder.maxOutputTokens] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxOutputTokens] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxOutputTokens(maxOutputTokens: JsonField<Long>) = apply {
                this.maxOutputTokens = maxOutputTokens
            }

            /**
             * The maximum number of total calls to built-in tools that can be processed in a
             * response. This maximum number applies across all built-in tool calls, not per
             * individual tool. Any further attempts to call a tool by the model will be ignored.
             */
            fun maxToolCalls(maxToolCalls: Long?) = maxToolCalls(JsonField.ofNullable(maxToolCalls))

            /**
             * Alias for [Builder.maxToolCalls].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun maxToolCalls(maxToolCalls: Long) = maxToolCalls(maxToolCalls as Long?)

            /** Alias for calling [Builder.maxToolCalls] with `maxToolCalls.orElse(null)`. */
            fun maxToolCalls(maxToolCalls: Optional<Long>) = maxToolCalls(maxToolCalls.getOrNull())

            /**
             * Sets [Builder.maxToolCalls] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxToolCalls] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxToolCalls(maxToolCalls: JsonField<Long>) = apply {
                this.maxToolCalls = maxToolCalls
            }

            /**
             * Set of 16 key-value pairs that can be attached to an object. This can be useful for
             * storing additional information about the object in a structured format.
             *
             * Keys are strings with a maximum length of 64 characters. Values are strings with a
             * maximum length of 512 characters.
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
             * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide
             * range of models with different capabilities, performance characteristics, and price
             * points. Refer to the [model guide](https://developers.openai.com/api/docs/models) to
             * browse and compare available models.
             *
             * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an
             * explicit model ID approved for your project. Set `access_programs.cyber` to match
             * your approved access.
             */
            fun model(model: ResponsesModel) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [ResponsesModel] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<ResponsesModel>) = apply { this.model = model }

            /** Alias for calling [model] with `ResponsesModel.ofString(string)`. */
            fun model(string: String) = model(ResponsesModel.ofString(string))

            /** Alias for calling [model] with `ResponsesModel.ofChat(chat)`. */
            fun model(chat: ChatModel) = model(ResponsesModel.ofChat(chat))

            /**
             * Model ID used to generate the response, like `gpt-6.3-astra`. OpenAI offers a wide
             * range of models with different capabilities, performance characteristics, and price
             * points. Refer to the [model guide](https://developers.openai.com/api/docs/models) to
             * browse and compare available models.
             *
             * For [Daybreak](https://developers.openai.com/api/docs/guides/daybreak), use an
             * explicit model ID approved for your project. Set `access_programs.cyber` to match
             * your approved access.
             *
             * Alias for calling [model] with `ResponsesModel.ofOnly(only)`.
             */
            fun model(only: ResponsesModel.ResponsesOnlyModel) = model(ResponsesModel.ofOnly(only))

            /** Configuration for running moderation on the input and output of this response. */
            fun moderation(moderation: Moderation?) = moderation(JsonField.ofNullable(moderation))

            /** Alias for calling [Builder.moderation] with `moderation.orElse(null)`. */
            fun moderation(moderation: Optional<Moderation>) = moderation(moderation.getOrNull())

            /**
             * Sets [Builder.moderation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.moderation] with a well-typed [Moderation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun moderation(moderation: JsonField<Moderation>) = apply {
                this.moderation = moderation
            }

            /** Whether to allow the model to run tool calls in parallel. */
            fun parallelToolCalls(parallelToolCalls: Boolean?) =
                parallelToolCalls(JsonField.ofNullable(parallelToolCalls))

            /**
             * Alias for [Builder.parallelToolCalls].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun parallelToolCalls(parallelToolCalls: Boolean) =
                parallelToolCalls(parallelToolCalls as Boolean?)

            /**
             * Alias for calling [Builder.parallelToolCalls] with `parallelToolCalls.orElse(null)`.
             */
            fun parallelToolCalls(parallelToolCalls: Optional<Boolean>) =
                parallelToolCalls(parallelToolCalls.getOrNull())

            /**
             * Sets [Builder.parallelToolCalls] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parallelToolCalls] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parallelToolCalls(parallelToolCalls: JsonField<Boolean>) = apply {
                this.parallelToolCalls = parallelToolCalls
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

            /**
             * You can no longer use a saved prompt to create a response. If the API returns HTTP
             * 400 with `error.code` set to `saved_prompts_deprecated` and `error.param` set to
             * `prompt`,
             * [move the prompt into your application](https://developers.openai.com/api/docs/guides/prompting/migrate-from-prompt-object).
             * Remove `prompt`, fill in the template variables, and send `model` and `input`
             * explicitly. Preserve the message roles, instructions, tools, and other settings.
             */
            @Deprecated("deprecated")
            fun prompt(prompt: ResponsePrompt?) = prompt(JsonField.ofNullable(prompt))

            /** Alias for calling [Builder.prompt] with `prompt.orElse(null)`. */
            @Deprecated("deprecated")
            fun prompt(prompt: Optional<ResponsePrompt>) = prompt(prompt.getOrNull())

            /**
             * Sets [Builder.prompt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prompt] with a well-typed [ResponsePrompt] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun prompt(prompt: JsonField<ResponsePrompt>) = apply { this.prompt = prompt }

            /**
             * Used by OpenAI to cache responses for similar requests to optimize your cache hit
             * rates. Replaces the `user` field.
             * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching).
             */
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
            fun promptCacheOptions(promptCacheOptions: PromptCacheOptions) =
                promptCacheOptions(JsonField.of(promptCacheOptions))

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
             * Deprecated. Use `prompt_cache_options.ttl` instead.
             *
             * The retention policy for the prompt cache. Set to `24h` to enable extended prompt
             * caching, which keeps cached prefixes active for longer, up to a maximum of 24 hours.
             * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching#prompt-cache-retention).
             * This field expresses a maximum retention policy, while `prompt_cache_options.ttl`
             * expresses a minimum cache lifetime. The two fields are independent and do not
             * interact. For `gpt-5.5`, `gpt-5.5-pro`, and future models, only `24h` is supported.
             *
             * For older models that support both `in_memory` and `24h`, the default depends on your
             * organization's data retention policy:
             * - Organizations without ZDR enabled default to `24h`.
             * - Organizations with ZDR enabled default to `in_memory` when `prompt_cache_retention`
             *   is not specified.
             */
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

            /**
             * Configuration options for
             * [reasoning models](https://developers.openai.com/api/docs/guides/reasoning).
             */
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

            /**
             * A stable identifier used to help detect users of your application that may be
             * violating OpenAI's usage policies. The IDs should be a string that uniquely
             * identifies each user, with a maximum length of 128 characters. We recommend hashing
             * their username or email address, in order to avoid sending us any identifying
             * information.
             * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
             */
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
             * Specifies the processing type used for serving the request.
             * - If set to 'auto', then the request will be processed with the service tier
             *   configured in the Project settings. Unless otherwise configured, the Project will
             *   use 'default'.
             * - If set to 'default', then the request will be processed with the standard pricing
             *   and performance for the selected model.
             * - If set to '[flex](https://developers.openai.com/api/docs/guides/flex-processing)',
             *   then the request will be processed with the Flex Processing service tier.
             * - To opt-in to [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode)
             *   at the request level, include the `service_tier=fast` or `service_tier=priority`
             *   parameter for Responses or Chat Completions. The response will show
             *   `service_tier=priority` regardless of if you specify `service_tier=fast` or
             *   `priority` in your request.
             * - If set to 'ultrafast', then the request will be processed with the
             *   access-controlled Ultrafast Processing service tier. Check
             *   [Ultrafast mode](https://developers.openai.com/api/docs/guides/ultrafast-mode) for
             *   eligible models and access requirements. A response served through this tier shows
             *   `service_tier=ultrafast`.
             * - When not set, the default behavior is 'auto'.
             *
             *   When the `service_tier` parameter is set, the response body will include the
             *   `service_tier` value based on the processing mode actually used to serve the
             *   request. This response value may be different from the value set in the parameter.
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

            /** Routing for customer-hosted PSP storage. */
            fun storageRouting(storageRouting: StorageRouting?) =
                storageRouting(JsonField.ofNullable(storageRouting))

            /** Alias for calling [Builder.storageRouting] with `storageRouting.orElse(null)`. */
            fun storageRouting(storageRouting: Optional<StorageRouting>) =
                storageRouting(storageRouting.getOrNull())

            /**
             * Sets [Builder.storageRouting] to an arbitrary JSON value.
             *
             * You should usually call [Builder.storageRouting] with a well-typed [StorageRouting]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun storageRouting(storageRouting: JsonField<StorageRouting>) = apply {
                this.storageRouting = storageRouting
            }

            /**
             * Whether to store the generated model response for later retrieval via API. Defaults
             * to true when omitted. If set to true, response data will be stored for at least 30
             * days, subject to the
             * [data retention exceptions](https://developers.openai.com/api/docs/guides/your-data#v1responses).
             */
            fun store(store: Boolean?) = store(JsonField.ofNullable(store))

            /**
             * Alias for [Builder.store].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun store(store: Boolean) = store(store as Boolean?)

            /** Alias for calling [Builder.store] with `store.orElse(null)`. */
            fun store(store: Optional<Boolean>) = store(store.getOrNull())

            /**
             * Sets [Builder.store] to an arbitrary JSON value.
             *
             * You should usually call [Builder.store] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun store(store: JsonField<Boolean>) = apply { this.store = store }

            /** Options for streaming responses. Only set this when you set `stream: true`. */
            fun streamOptions(streamOptions: StreamOptions?) =
                streamOptions(JsonField.ofNullable(streamOptions))

            /** Alias for calling [Builder.streamOptions] with `streamOptions.orElse(null)`. */
            fun streamOptions(streamOptions: Optional<StreamOptions>) =
                streamOptions(streamOptions.getOrNull())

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

            /**
             * What sampling temperature to use, between 0 and 2. Higher values like 0.8 will make
             * the output more random, while lower values like 0.2 will make it more focused and
             * deterministic. We generally recommend altering this or `top_p` but not both. When
             * creating a response or chat completion, omit `temperature` if your model and
             * reasoning effort require the default of `1`.
             */
            fun temperature(temperature: Double?) = temperature(JsonField.ofNullable(temperature))

            /**
             * Alias for [Builder.temperature].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun temperature(temperature: Double) = temperature(temperature as Double?)

            /** Alias for calling [Builder.temperature] with `temperature.orElse(null)`. */
            fun temperature(temperature: Optional<Double>) = temperature(temperature.getOrNull())

            /**
             * Sets [Builder.temperature] to an arbitrary JSON value.
             *
             * You should usually call [Builder.temperature] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun temperature(temperature: JsonField<Double>) = apply {
                this.temperature = temperature
            }

            /**
             * Configuration options for a text response from the model. Can be plain text or
             * structured JSON data. Learn more:
             * - [Text inputs and outputs](https://developers.openai.com/api/docs/guides/text)
             * - [Structured
             *   Outputs](https://developers.openai.com/api/docs/guides/structured-outputs)
             */
            fun text(text: ResponseTextConfig) = text(JsonField.of(text))

            /**
             * Sets [Builder.text] to an arbitrary JSON value.
             *
             * You should usually call [Builder.text] with a well-typed [ResponseTextConfig] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun text(text: JsonField<ResponseTextConfig>) = apply { this.text = text }

            /**
             * How the model should select which tool (or tools) to use when generating a response.
             * See the `tools` parameter to see how to specify which tools the model can call.
             */
            fun toolChoice(toolChoice: ToolChoice) = toolChoice(JsonField.of(toolChoice))

            /**
             * Sets [Builder.toolChoice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.toolChoice] with a well-typed [ToolChoice] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun toolChoice(toolChoice: JsonField<ToolChoice>) = apply {
                this.toolChoice = toolChoice
            }

            /** Alias for calling [toolChoice] with `ToolChoice.ofOptions(options)`. */
            fun toolChoice(options: ToolChoiceOptions) = toolChoice(ToolChoice.ofOptions(options))

            /** Alias for calling [toolChoice] with `ToolChoice.ofAllowed(allowed)`. */
            fun toolChoice(allowed: ToolChoiceAllowed) = toolChoice(ToolChoice.ofAllowed(allowed))

            /** Alias for calling [toolChoice] with `ToolChoice.ofTypes(types)`. */
            fun toolChoice(types: ToolChoiceTypes) = toolChoice(ToolChoice.ofTypes(types))

            /** Alias for calling [toolChoice] with `ToolChoice.ofFunction(function)`. */
            fun toolChoice(function: ToolChoiceFunction) =
                toolChoice(ToolChoice.ofFunction(function))

            /** Alias for calling [toolChoice] with `ToolChoice.ofMcp(mcp)`. */
            fun toolChoice(mcp: ToolChoiceMcp) = toolChoice(ToolChoice.ofMcp(mcp))

            /** Alias for calling [toolChoice] with `ToolChoice.ofCustom(custom)`. */
            fun toolChoice(custom: ToolChoiceCustom) = toolChoice(ToolChoice.ofCustom(custom))

            /**
             * Alias for calling [toolChoice] with
             * `ToolChoice.ofSpecificProgrammaticToolCallingParam()`.
             */
            fun toolChoiceSpecificProgrammaticToolCallingParam() =
                toolChoice(ToolChoice.ofSpecificProgrammaticToolCallingParam())

            /** Alias for calling [toolChoice] with `ToolChoice.ofApplyPatch(applyPatch)`. */
            fun toolChoice(applyPatch: ToolChoiceApplyPatch) =
                toolChoice(ToolChoice.ofApplyPatch(applyPatch))

            /** Alias for calling [toolChoice] with `ToolChoice.ofShell(shell)`. */
            fun toolChoice(shell: ToolChoiceShell) = toolChoice(ToolChoice.ofShell(shell))

            /**
             * An array of tools the model may call while generating a response. You can specify
             * which tool to use by setting the `tool_choice` parameter.
             *
             * We support the following categories of tools:
             * - **Built-in tools**: Tools that are provided by OpenAI that extend the model's
             *   capabilities, like
             *   [web search](https://developers.openai.com/api/docs/guides/tools-web-search) or
             *   [file search](https://developers.openai.com/api/docs/guides/tools-file-search).
             *   Learn more about
             *   [built-in tools](https://developers.openai.com/api/docs/guides/tools).
             * - **MCP Tools**: Integrations with third-party systems via custom MCP servers or
             *   predefined connectors such as Google Drive and SharePoint. Learn more about
             *   [MCP Tools](https://developers.openai.com/api/docs/guides/tools-connectors-mcp).
             * - **Function calls (custom tools)**: Functions that are defined by you, enabling the
             *   model to call your own code with strongly typed arguments and outputs. Learn more
             *   about
             *   [function calling](https://developers.openai.com/api/docs/guides/function-calling).
             *   You can also use custom tools to call your own code.
             */
            fun tools(tools: List<Tool>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<Tool>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<Tool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [Tool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: Tool) = apply {
                tools =
                    (tools?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `Tool.ofFunction(function)`. */
            fun addTool(function: FunctionTool) = addTool(Tool.ofFunction(function))

            /** Alias for calling [addTool] with `Tool.ofFileSearch(fileSearch)`. */
            fun addTool(fileSearch: FileSearchTool) = addTool(Tool.ofFileSearch(fileSearch))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * FileSearchTool.builder()
             *     .vectorStoreIds(vectorStoreIds)
             *     .build()
             * ```
             */
            fun addFileSearchTool(vectorStoreIds: List<String>) =
                addTool(FileSearchTool.builder().vectorStoreIds(vectorStoreIds).build())

            /** Alias for calling [addTool] with `Tool.ofComputer(computer)`. */
            fun addTool(computer: ComputerTool) = addTool(Tool.ofComputer(computer))

            /** Alias for calling [addTool] with `Tool.ofComputerUsePreview(computerUsePreview)`. */
            fun addTool(computerUsePreview: ComputerUsePreviewTool) =
                addTool(Tool.ofComputerUsePreview(computerUsePreview))

            /** Alias for calling [addTool] with `Tool.ofWebSearch(webSearch)`. */
            fun addTool(webSearch: WebSearchTool) = addTool(Tool.ofWebSearch(webSearch))

            /** Alias for calling [addTool] with `Tool.ofMcp(mcp)`. */
            fun addTool(mcp: Tool.Mcp) = addTool(Tool.ofMcp(mcp))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * Tool.Mcp.builder()
             *     .serverLabel(serverLabel)
             *     .build()
             * ```
             */
            fun addMcpTool(serverLabel: String) =
                addTool(Tool.Mcp.builder().serverLabel(serverLabel).build())

            /** Alias for calling [addTool] with `Tool.ofCodeInterpreter(codeInterpreter)`. */
            fun addTool(codeInterpreter: Tool.CodeInterpreter) =
                addTool(Tool.ofCodeInterpreter(codeInterpreter))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * Tool.CodeInterpreter.builder()
             *     .container(container)
             *     .build()
             * ```
             */
            fun addCodeInterpreterTool(container: Tool.CodeInterpreter.Container) =
                addTool(Tool.CodeInterpreter.builder().container(container).build())

            /**
             * Alias for calling [addCodeInterpreterTool] with
             * `Tool.CodeInterpreter.Container.ofString(string)`.
             */
            fun addCodeInterpreterTool(string: String) =
                addCodeInterpreterTool(Tool.CodeInterpreter.Container.ofString(string))

            /**
             * Alias for calling [addCodeInterpreterTool] with
             * `Tool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
             */
            fun addCodeInterpreterTool(
                codeInterpreterToolAuto: Tool.CodeInterpreter.Container.CodeInterpreterToolAuto
            ) =
                addCodeInterpreterTool(
                    Tool.CodeInterpreter.Container.ofCodeInterpreterToolAuto(
                        codeInterpreterToolAuto
                    )
                )

            /** Alias for calling [addTool] with `Tool.ofClock(clock)`. */
            fun addTool(clock: ClockTool) = addTool(Tool.ofClock(clock))

            /** Alias for calling [addTool] with `Tool.ofProgrammaticToolCalling()`. */
            fun addToolProgrammaticToolCalling() = addTool(Tool.ofProgrammaticToolCalling())

            /** Alias for calling [addTool] with `Tool.ofImageGeneration(imageGeneration)`. */
            fun addTool(imageGeneration: Tool.ImageGeneration) =
                addTool(Tool.ofImageGeneration(imageGeneration))

            /** Alias for calling [addTool] with `Tool.ofLocalShell()`. */
            fun addToolLocalShell() = addTool(Tool.ofLocalShell())

            /** Alias for calling [addTool] with `Tool.ofShell(shell)`. */
            fun addTool(shell: FunctionShellTool) = addTool(Tool.ofShell(shell))

            /** Alias for calling [addTool] with `Tool.ofCustom(custom)`. */
            fun addTool(custom: CustomTool) = addTool(Tool.ofCustom(custom))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * CustomTool.builder()
             *     .name(name)
             *     .build()
             * ```
             */
            fun addCustomTool(name: String) = addTool(CustomTool.builder().name(name).build())

            /** Alias for calling [addTool] with `Tool.ofNamespace(namespace)`. */
            fun addTool(namespace: NamespaceTool) = addTool(Tool.ofNamespace(namespace))

            /** Alias for calling [addTool] with `Tool.ofSearch(search)`. */
            fun addTool(search: ToolSearchTool) = addTool(Tool.ofSearch(search))

            /** Alias for calling [addTool] with `Tool.ofWebSearchPreview(webSearchPreview)`. */
            fun addTool(webSearchPreview: WebSearchPreviewTool) =
                addTool(Tool.ofWebSearchPreview(webSearchPreview))

            /** Alias for calling [addTool] with `Tool.ofApplyPatch(applyPatch)`. */
            fun addTool(applyPatch: ApplyPatchTool) = addTool(Tool.ofApplyPatch(applyPatch))

            /** Alias for calling [addTool] with `Tool.ofVideoRead(videoRead)`. */
            fun addTool(videoRead: ResponseVideoReadTool) = addTool(Tool.ofVideoRead(videoRead))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * ResponseVideoReadTool.builder()
             *     .execution(execution)
             *     .build()
             * ```
             */
            fun addVideoReadTool(execution: ResponseVideoReadTool.Execution) =
                addTool(ResponseVideoReadTool.builder().execution(execution).build())

            /**
             * An integer between 0 and 20 specifying the maximum number of most likely tokens to
             * return at each token position, each with an associated log probability. In some
             * cases, the number of returned tokens may be fewer than requested.
             */
            fun topLogprobs(topLogprobs: Long?) = topLogprobs(JsonField.ofNullable(topLogprobs))

            /**
             * Alias for [Builder.topLogprobs].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun topLogprobs(topLogprobs: Long) = topLogprobs(topLogprobs as Long?)

            /** Alias for calling [Builder.topLogprobs] with `topLogprobs.orElse(null)`. */
            fun topLogprobs(topLogprobs: Optional<Long>) = topLogprobs(topLogprobs.getOrNull())

            /**
             * Sets [Builder.topLogprobs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.topLogprobs] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun topLogprobs(topLogprobs: JsonField<Long>) = apply { this.topLogprobs = topLogprobs }

            /**
             * An alternative to sampling with temperature, called nucleus sampling, where the model
             * considers the results of the tokens with top_p probability mass. So 0.1 means only
             * the tokens comprising the top 10% probability mass are considered.
             *
             * We generally recommend altering this or `temperature` but not both. The schema lists
             * `1` as the default. When creating a response or chat completion, omit `top_p` to use
             * the default for your model and API. Responses can reject an explicit `1` with
             * reasoning enabled. Chat Completions can reject `0` even with reasoning disabled. See
             * the
             * [reasoning effort examples](https://developers.openai.com/api/docs/guides/reasoning#reasoning-effort).
             */
            fun topP(topP: Double?) = topP(JsonField.ofNullable(topP))

            /**
             * Alias for [Builder.topP].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun topP(topP: Double) = topP(topP as Double?)

            /** Alias for calling [Builder.topP] with `topP.orElse(null)`. */
            fun topP(topP: Optional<Double>) = topP(topP.getOrNull())

            /**
             * Sets [Builder.topP] to an arbitrary JSON value.
             *
             * You should usually call [Builder.topP] with a well-typed [Double] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun topP(topP: JsonField<Double>) = apply { this.topP = topP }

            /**
             * The truncation strategy to use for the model response.
             * - `auto`: If the input to this Response exceeds the model's context window size, the
             *   model will truncate the response to fit the context window by dropping items from
             *   the beginning of the conversation. On some models, trimming can begin earlier
             *   because the API subtracts the model's maximum output allowance from its input
             *   limit, even if you set a lower `max_output_tokens`.
             * - `disabled` (default): If the input size will exceed the context window size for a
             *   model, the request will fail with a 400 error.
             */
            @Deprecated("deprecated")
            fun truncation(truncation: Truncation?) = truncation(JsonField.ofNullable(truncation))

            /** Alias for calling [Builder.truncation] with `truncation.orElse(null)`. */
            @Deprecated("deprecated")
            fun truncation(truncation: Optional<Truncation>) = truncation(truncation.getOrNull())

            /**
             * Sets [Builder.truncation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.truncation] with a well-typed [Truncation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun truncation(truncation: JsonField<Truncation>) = apply {
                this.truncation = truncation
            }

            /**
             * This field is being replaced by `safety_identifier` and `prompt_cache_key`. Use
             * `prompt_cache_key` instead to maintain caching optimizations. A stable identifier for
             * your end-users. Used to boost cache hit rates by better bucketing similar requests
             * and to help OpenAI detect and prevent abuse.
             * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
             */
            @Deprecated("deprecated") fun user(user: String) = user(JsonField.of(user))

            /**
             * Sets [Builder.user] to an arbitrary JSON value.
             *
             * You should usually call [Builder.user] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            @Deprecated("deprecated") fun user(user: JsonField<String>) = apply { this.user = user }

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
                    background,
                    backgroundOptions,
                    (contextManagement ?: JsonMissing.of()).map { it.toImmutable() },
                    conversation,
                    image,
                    (include ?: JsonMissing.of()).map { it.toImmutable() },
                    input,
                    instructions,
                    maxOutputTokens,
                    maxToolCalls,
                    metadata,
                    model,
                    moderation,
                    parallelToolCalls,
                    previousResponseId,
                    prompt,
                    promptCacheKey,
                    promptCacheOptions,
                    promptCacheRetention,
                    reasoning,
                    safetyIdentifier,
                    serviceTier,
                    storageRouting,
                    store,
                    streamOptions,
                    temperature,
                    text,
                    toolChoice,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    topLogprobs,
                    topP,
                    truncation,
                    user,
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
            background()
            backgroundOptions().ifPresent { it.validate() }
            contextManagement().ifPresent { it.forEach { it.validate() } }
            conversation().ifPresent { it.validate() }
            image().ifPresent { it.validate() }
            include().ifPresent { it.forEach { it.validate() } }
            input().ifPresent { it.validate() }
            instructions()
            maxOutputTokens()
            maxToolCalls()
            metadata().ifPresent { it.validate() }
            model().ifPresent { it.validate() }
            moderation().ifPresent { it.validate() }
            parallelToolCalls()
            previousResponseId()
            prompt().ifPresent { it.validate() }
            promptCacheKey()
            promptCacheOptions().ifPresent { it.validate() }
            promptCacheRetention().ifPresent { it.validate() }
            reasoning().ifPresent { it.validate() }
            safetyIdentifier()
            serviceTier().ifPresent { it.validate() }
            storageRouting().ifPresent { it.validate() }
            store()
            streamOptions().ifPresent { it.validate() }
            temperature()
            text().ifPresent { it.validate() }
            toolChoice().ifPresent { it.validate() }
            tools().ifPresent { it.forEach { it.validate() } }
            topLogprobs()
            topP()
            truncation().ifPresent { it.validate() }
            user()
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
                (if (background.asKnown().isPresent) 1 else 0) +
                (backgroundOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (contextManagement.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (conversation.asKnown().getOrNull()?.validity() ?: 0) +
                (image.asKnown().getOrNull()?.validity() ?: 0) +
                (include.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (if (maxOutputTokens.asKnown().isPresent) 1 else 0) +
                (if (maxToolCalls.asKnown().isPresent) 1 else 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (model.asKnown().getOrNull()?.validity() ?: 0) +
                (moderation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (parallelToolCalls.asKnown().isPresent) 1 else 0) +
                (if (previousResponseId.asKnown().isPresent) 1 else 0) +
                (prompt.asKnown().getOrNull()?.validity() ?: 0) +
                (if (promptCacheKey.asKnown().isPresent) 1 else 0) +
                (promptCacheOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (promptCacheRetention.asKnown().getOrNull()?.validity() ?: 0) +
                (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
                (if (safetyIdentifier.asKnown().isPresent) 1 else 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (storageRouting.asKnown().getOrNull()?.validity() ?: 0) +
                (if (store.asKnown().isPresent) 1 else 0) +
                (streamOptions.asKnown().getOrNull()?.validity() ?: 0) +
                (if (temperature.asKnown().isPresent) 1 else 0) +
                (text.asKnown().getOrNull()?.validity() ?: 0) +
                (toolChoice.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (topLogprobs.asKnown().isPresent) 1 else 0) +
                (if (topP.asKnown().isPresent) 1 else 0) +
                (truncation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (user.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                accessPrograms == other.accessPrograms &&
                background == other.background &&
                backgroundOptions == other.backgroundOptions &&
                contextManagement == other.contextManagement &&
                conversation == other.conversation &&
                image == other.image &&
                include == other.include &&
                input == other.input &&
                instructions == other.instructions &&
                maxOutputTokens == other.maxOutputTokens &&
                maxToolCalls == other.maxToolCalls &&
                metadata == other.metadata &&
                model == other.model &&
                moderation == other.moderation &&
                parallelToolCalls == other.parallelToolCalls &&
                previousResponseId == other.previousResponseId &&
                prompt == other.prompt &&
                promptCacheKey == other.promptCacheKey &&
                promptCacheOptions == other.promptCacheOptions &&
                promptCacheRetention == other.promptCacheRetention &&
                reasoning == other.reasoning &&
                safetyIdentifier == other.safetyIdentifier &&
                serviceTier == other.serviceTier &&
                storageRouting == other.storageRouting &&
                store == other.store &&
                streamOptions == other.streamOptions &&
                temperature == other.temperature &&
                text == other.text &&
                toolChoice == other.toolChoice &&
                tools == other.tools &&
                topLogprobs == other.topLogprobs &&
                topP == other.topP &&
                truncation == other.truncation &&
                user == other.user &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                accessPrograms,
                background,
                backgroundOptions,
                contextManagement,
                conversation,
                image,
                include,
                input,
                instructions,
                maxOutputTokens,
                maxToolCalls,
                metadata,
                model,
                moderation,
                parallelToolCalls,
                previousResponseId,
                prompt,
                promptCacheKey,
                promptCacheOptions,
                promptCacheRetention,
                reasoning,
                safetyIdentifier,
                serviceTier,
                storageRouting,
                store,
                streamOptions,
                temperature,
                text,
                toolChoice,
                tools,
                topLogprobs,
                topP,
                truncation,
                user,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{accessPrograms=$accessPrograms, background=$background, backgroundOptions=$backgroundOptions, contextManagement=$contextManagement, conversation=$conversation, image=$image, include=$include, input=$input, instructions=$instructions, maxOutputTokens=$maxOutputTokens, maxToolCalls=$maxToolCalls, metadata=$metadata, model=$model, moderation=$moderation, parallelToolCalls=$parallelToolCalls, previousResponseId=$previousResponseId, prompt=$prompt, promptCacheKey=$promptCacheKey, promptCacheOptions=$promptCacheOptions, promptCacheRetention=$promptCacheRetention, reasoning=$reasoning, safetyIdentifier=$safetyIdentifier, serviceTier=$serviceTier, storageRouting=$storageRouting, store=$store, streamOptions=$streamOptions, temperature=$temperature, text=$text, toolChoice=$toolChoice, tools=$tools, topLogprobs=$topLogprobs, topP=$topP, truncation=$truncation, user=$user, additionalProperties=$additionalProperties}"
    }

    /** Domain-specific access programs to use for this request. */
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
         * The Cyber access program to use for this request. Supported values are `standard`,
         * `daybreak_blue`, and `daybreak_red`. If omitted, the API resolves the program from the
         * model's Cyber tier and your organization and project access, subject to model-specific
         * eligibility restrictions. By default, models without a Cyber tier use Standard. Blue-tier
         * models use Daybreak Blue when authorized; otherwise they fall back to Standard unless the
         * model requires Daybreak access. Red-tier models use Daybreak Red and require
         * authorization. Requests that require unavailable Daybreak access return 403. An implicit
         * Standard fallback is represented by null in the response's access_programs field, rather
         * than an explicit Standard selection. Returns empty if the JSON property is missing or
         * null.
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
             * The Cyber access program to use for this request. Supported values are `standard`,
             * `daybreak_blue`, and `daybreak_red`. If omitted, the API resolves the program from
             * the model's Cyber tier and your organization and project access, subject to
             * model-specific eligibility restrictions. By default, models without a Cyber tier use
             * Standard. Blue-tier models use Daybreak Blue when authorized; otherwise they fall
             * back to Standard unless the model requires Daybreak access. Red-tier models use
             * Daybreak Red and require authorization. Requests that require unavailable Daybreak
             * access return 403. An implicit Standard fallback is represented by null in the
             * response's access_programs field, rather than an explicit Standard selection.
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
         * The Cyber access program to use for this request. Supported values are `standard`,
         * `daybreak_blue`, and `daybreak_red`. If omitted, the API resolves the program from the
         * model's Cyber tier and your organization and project access, subject to model-specific
         * eligibility restrictions. By default, models without a Cyber tier use Standard. Blue-tier
         * models use Daybreak Blue when authorized; otherwise they fall back to Standard unless the
         * model requires Daybreak access. Red-tier models use Daybreak Red and require
         * authorization. Requests that require unavailable Daybreak access return 403. An implicit
         * Standard fallback is represented by null in the response's access_programs field, rather
         * than an explicit Standard selection.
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
     * Options for background execution on HTTP requests. The `2h` and `8h` completion windows
     * require `background: true`, Standard processing, and `stream: false` or omitted.
     */
    class BackgroundOptions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val completionWindow: JsonField<CompletionWindow>,
        private val continuationId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("completion_window")
            @ExcludeMissing
            completionWindow: JsonField<CompletionWindow> = JsonMissing.of(),
            @JsonProperty("continuation_id")
            @ExcludeMissing
            continuationId: JsonField<String> = JsonMissing.of(),
        ) : this(completionWindow, continuationId, mutableMapOf())

        /**
         * The completion window for background execution. Defaults to `soonest`; `2h` and `8h`
         * select discounted background execution. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun completionWindow(): java.util.Optional<CompletionWindow> =
            completionWindow.getOptional("completion_window")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun completionWindowOrThrow(): CompletionWindow =
            completionWindow.getRequired("completion_window")

        /**
         * A customer-provided opaque identifier used to prioritize related background requests. It
         * does not add prior history to the input. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun continuationId(): java.util.Optional<String> =
            continuationId.getOptional("continuation_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun continuationIdOrThrow(): String = continuationId.getRequired("continuation_id")

        /**
         * Returns the raw JSON value of [completionWindow].
         *
         * Unlike [completionWindow], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("completion_window")
        @ExcludeMissing
        fun _completionWindow(): JsonField<CompletionWindow> = completionWindow

        /**
         * Returns the raw JSON value of [continuationId].
         *
         * Unlike [continuationId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("continuation_id")
        @ExcludeMissing
        fun _continuationId(): JsonField<String> = continuationId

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
                "completion_window" to this.completionWindow,
                "continuation_id" to this.continuationId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [BackgroundOptions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [BackgroundOptions]. */
        class Builder internal constructor() {

            private var completionWindow: JsonField<CompletionWindow> = JsonMissing.of()
            private var continuationId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(backgroundOptions: BackgroundOptions) = apply {
                completionWindow = backgroundOptions.completionWindow
                continuationId = backgroundOptions.continuationId
                additionalProperties = backgroundOptions.additionalProperties.toMutableMap()
            }

            /**
             * The completion window for background execution. Defaults to `soonest`; `2h` and `8h`
             * select discounted background execution.
             */
            fun completionWindow(completionWindow: CompletionWindow) =
                completionWindow(JsonField.of(completionWindow))

            /**
             * Sets [Builder.completionWindow] to an arbitrary JSON value.
             *
             * You should usually call [Builder.completionWindow] with a well-typed
             * [CompletionWindow] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun completionWindow(completionWindow: JsonField<CompletionWindow>) = apply {
                this.completionWindow = completionWindow
            }

            /**
             * A customer-provided opaque identifier used to prioritize related background requests.
             * It does not add prior history to the input.
             */
            fun continuationId(continuationId: String) =
                continuationId(JsonField.of(continuationId))

            /**
             * Sets [Builder.continuationId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.continuationId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun continuationId(continuationId: JsonField<String>) = apply {
                this.continuationId = continuationId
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
             * Returns an immutable instance of [BackgroundOptions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): BackgroundOptions =
                BackgroundOptions(
                    completionWindow,
                    continuationId,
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
        fun validate(): BackgroundOptions = apply {
            if (validated) {
                return@apply
            }

            completionWindow().ifPresent { it.validate() }
            continuationId()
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
            (completionWindow.asKnown().getOrNull()?.validity() ?: 0) +
                (if (continuationId.asKnown().isPresent) 1 else 0)

        /**
         * The completion window for background execution. Defaults to `soonest`; `2h` and `8h`
         * select discounted background execution.
         */
        class CompletionWindow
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

                @JvmField val SOONEST = of("soonest")

                @JvmField val _2H = of("2h")

                @JvmField val _8H = of("8h")

                @JvmStatic fun of(value: String) = CompletionWindow(JsonField.of(value))
            }

            /** An enum containing [CompletionWindow]'s known values. */
            enum class Known {
                SOONEST,
                _2H,
                _8H,
            }

            /**
             * An enum containing [CompletionWindow]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [CompletionWindow] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SOONEST,
                _2H,
                _8H,
                /**
                 * An enum member indicating that [CompletionWindow] was instantiated with an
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
                    SOONEST -> Value.SOONEST
                    _2H -> Value._2H
                    _8H -> Value._8H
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
                    SOONEST -> Known.SOONEST
                    _2H -> Known._2H
                    _8H -> Known._8H
                    else -> throw OpenAIInvalidDataException("Unknown CompletionWindow: $value")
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
            fun validate(): CompletionWindow = apply {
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

                return other is CompletionWindow && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BackgroundOptions &&
                completionWindow == other.completionWindow &&
                continuationId == other.continuationId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(completionWindow, continuationId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "BackgroundOptions{completionWindow=$completionWindow, continuationId=$continuationId, additionalProperties=$additionalProperties}"
    }

    class ContextManagement
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val type: JsonField<String>,
        private val compactThreshold: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("compact_threshold")
            @ExcludeMissing
            compactThreshold: JsonField<Long> = JsonMissing.of(),
        ) : this(type, compactThreshold, mutableMapOf())

        /**
         * The context management entry type. Currently only 'compaction' is supported. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<String> = type.getOptional("type")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): String = type.getRequired("type")

        /**
         * Token threshold at which compaction should be triggered for this entry. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun compactThreshold(): java.util.Optional<Long> =
            compactThreshold.getOptional("compact_threshold")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun compactThresholdOrThrow(): Long = compactThreshold.getRequired("compact_threshold")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

        /**
         * Returns the raw JSON value of [compactThreshold].
         *
         * Unlike [compactThreshold], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("compact_threshold")
        @ExcludeMissing
        fun _compactThreshold(): JsonField<Long> = compactThreshold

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
                "type" to this.type,
                "compact_threshold" to this.compactThreshold,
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
             * Returns a mutable builder for constructing an instance of [ContextManagement].
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ContextManagement]. */
        class Builder internal constructor() {

            private var type: JsonField<String>? = null
            private var compactThreshold: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(contextManagement: ContextManagement) = apply {
                type = contextManagement.type
                compactThreshold = contextManagement.compactThreshold
                additionalProperties = contextManagement.additionalProperties.toMutableMap()
            }

            /** The context management entry type. Currently only 'compaction' is supported. */
            fun type(type: String) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<String>) = apply { this.type = type }

            /** Token threshold at which compaction should be triggered for this entry. */
            fun compactThreshold(compactThreshold: Long?) =
                compactThreshold(JsonField.ofNullable(compactThreshold))

            /**
             * Alias for [Builder.compactThreshold].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun compactThreshold(compactThreshold: Long) =
                compactThreshold(compactThreshold as Long?)

            /**
             * Alias for calling [Builder.compactThreshold] with `compactThreshold.orElse(null)`.
             */
            fun compactThreshold(compactThreshold: Optional<Long>) =
                compactThreshold(compactThreshold.getOrNull())

            /**
             * Sets [Builder.compactThreshold] to an arbitrary JSON value.
             *
             * You should usually call [Builder.compactThreshold] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun compactThreshold(compactThreshold: JsonField<Long>) = apply {
                this.compactThreshold = compactThreshold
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
             * Returns an immutable instance of [ContextManagement].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ContextManagement =
                ContextManagement(
                    checkRequired("type", type),
                    compactThreshold,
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
        fun validate(): ContextManagement = apply {
            if (validated) {
                return@apply
            }

            typeOrThrow()
            compactThreshold()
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
            (if (type.asKnown().isPresent) 1 else 0) +
                (if (compactThreshold.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ContextManagement &&
                type == other.type &&
                compactThreshold == other.compactThreshold &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(type, compactThreshold, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ContextManagement{type=$type, compactThreshold=$compactThreshold, additionalProperties=$additionalProperties}"
    }

    /**
     * The conversation that this response belongs to. Items from this conversation are prepended to
     * `input_items` for this response request. Input items and output items from this response are
     * automatically added to this conversation after this response completes.
     */
    @JsonDeserialize(using = Conversation.Deserializer::class)
    @JsonSerialize(using = Conversation.Serializer::class)
    class Conversation
    private constructor(
        private val id: String? = null,
        private val responseConversationParam: ResponseConversationParam? = null,
        private val _json: JsonValue? = null,
    ) {

        /** The unique ID of the conversation. */
        fun id(): Optional<String> = Optional.ofNullable(id)

        /** The conversation that this response belongs to. */
        fun responseConversationParam(): Optional<ResponseConversationParam> =
            Optional.ofNullable(responseConversationParam)

        fun isId(): Boolean = id != null

        fun isResponseConversationParam(): Boolean = responseConversationParam != null

        /** The unique ID of the conversation. */
        fun asId(): String = id.getOrThrow("id")

        /** The conversation that this response belongs to. */
        fun asResponseConversationParam(): ResponseConversationParam =
            responseConversationParam.getOrThrow("responseConversationParam")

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
         * Optional<String> result = conversation.accept(new Conversation.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitId(String id) {
         *         return Optional.of(id.toString());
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
                id != null -> visitor.visitId(id)
                responseConversationParam != null ->
                    visitor.visitResponseConversationParam(responseConversationParam)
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
        fun validate(): Conversation = apply {
            if (validated) {
                return@apply
            }

            when {
                id != null -> {}
                responseConversationParam != null -> responseConversationParam.validate()
                else -> throw OpenAIInvalidDataException("Unknown Conversation")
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
                id != null -> 1
                responseConversationParam != null -> responseConversationParam.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Conversation &&
                id == other.id &&
                responseConversationParam == other.responseConversationParam &&
                (id != null || responseConversationParam != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (id == null && responseConversationParam == null) Objects.hash(_json)
            else Objects.hash(id, responseConversationParam)

        override fun toString(): String =
            when {
                id != null -> "Conversation{id=$id}"
                responseConversationParam != null ->
                    "Conversation{responseConversationParam=$responseConversationParam}"
                _json != null -> "Conversation{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Conversation")
            }

        companion object {

            /** The unique ID of the conversation. */
            @JvmStatic fun ofId(id: String) = Conversation(id = id)

            /** The conversation that this response belongs to. */
            @JvmStatic
            fun ofResponseConversationParam(responseConversationParam: ResponseConversationParam) =
                Conversation(responseConversationParam = responseConversationParam)
        }

        /**
         * An interface that defines how to map each variant of [Conversation] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            /** The unique ID of the conversation. */
            fun visitId(id: String): T = unknown(JsonValue.from(id))

            /** The conversation that this response belongs to. */
            fun visitResponseConversationParam(
                responseConversationParam: ResponseConversationParam
            ): T = unknown(JsonValue.from(responseConversationParam))

            /**
             * Maps an unknown variant of [Conversation] to a value of type [T].
             *
             * An instance of [Conversation] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Conversation")
            }
        }

        internal class Deserializer : BaseDeserializer<Conversation>(Conversation::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Conversation {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, ResponseConversationParam::class.javaObjectType)
                                ?.let {
                                    Conversation(responseConversationParam = it, _json = json)
                                },
                            tryDeserialize(node, String::class.javaObjectType)?.let {
                                Conversation(id = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Conversation(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Conversation>(Conversation::class) {

            override fun serialize(
                value: Conversation,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.id != null -> generator.writeObject(value.id)
                    value.responseConversationParam != null ->
                        generator.writeObject(value.responseConversationParam)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Conversation")
                }
            }
        }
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
        private val text: String? = null,
        private val response: List<ResponseInputItem>? = null,
        private val mediaInputItemList: List<ResponseMediaInputItem>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun text(): Optional<String> = Optional.ofNullable(text)

        /**
         * A message input to the model with a role indicating instruction following hierarchy.
         * Instructions given with the `developer` or `system` role take precedence over
         * instructions given with the `user` role. Messages with the `assistant` role are presumed
         * to have been generated by the model in previous interactions.
         */
        fun response(): Optional<List<ResponseInputItem>> = Optional.ofNullable(response)

        /**
         * An input item for response creation or compaction, including user media, tool audio, and
         * replay of client or hosted video reads.
         */
        fun mediaInputItemList(): Optional<List<ResponseMediaInputItem>> =
            Optional.ofNullable(mediaInputItemList)

        fun isText(): Boolean = text != null

        fun isResponse(): Boolean = response != null

        fun isMediaInputItemList(): Boolean = mediaInputItemList != null

        fun asText(): String = text.getOrThrow("text")

        /**
         * A message input to the model with a role indicating instruction following hierarchy.
         * Instructions given with the `developer` or `system` role take precedence over
         * instructions given with the `user` role. Messages with the `assistant` role are presumed
         * to have been generated by the model in previous interactions.
         */
        fun asResponse(): List<ResponseInputItem> = response.getOrThrow("response")

        /**
         * An input item for response creation or compaction, including user media, tool audio, and
         * replay of client or hosted video reads.
         */
        fun asMediaInputItemList(): List<ResponseMediaInputItem> =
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
         *     public Optional<String> visitText(String text) {
         *         return Optional.of(text.toString());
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
                text != null -> visitor.visitText(text)
                response != null -> visitor.visitResponse(response)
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
                    override fun visitText(text: String) {}

                    override fun visitResponse(response: List<ResponseInputItem>) {
                        response.forEach { it.validate() }
                    }

                    override fun visitMediaInputItemList(
                        mediaInputItemList: List<ResponseMediaInputItem>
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
                    override fun visitText(text: String) = 1

                    override fun visitResponse(response: List<ResponseInputItem>) =
                        response.sumOf { it.validity().toInt() }

                    override fun visitMediaInputItemList(
                        mediaInputItemList: List<ResponseMediaInputItem>
                    ) = mediaInputItemList.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Input &&
                text == other.text &&
                response == other.response &&
                mediaInputItemList == other.mediaInputItemList &&
                (text != null ||
                    response != null ||
                    mediaInputItemList != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (text == null && response == null && mediaInputItemList == null) Objects.hash(_json)
            else Objects.hash(text, response, mediaInputItemList)

        override fun toString(): String =
            when {
                text != null -> "Input{text=$text}"
                response != null -> "Input{response=$response}"
                mediaInputItemList != null -> "Input{mediaInputItemList=$mediaInputItemList}"
                _json != null -> "Input{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Input")
            }

        companion object {

            @JvmStatic fun ofText(text: String) = Input(text = text)

            /**
             * A message input to the model with a role indicating instruction following hierarchy.
             * Instructions given with the `developer` or `system` role take precedence over
             * instructions given with the `user` role. Messages with the `assistant` role are
             * presumed to have been generated by the model in previous interactions.
             */
            @JvmStatic
            fun ofResponse(response: List<ResponseInputItem>) =
                Input(response = response.toImmutable())

            /**
             * An input item for response creation or compaction, including user media, tool audio,
             * and replay of client or hosted video reads.
             */
            @JvmStatic
            fun ofMediaInputItemList(mediaInputItemList: List<ResponseMediaInputItem>) =
                Input(mediaInputItemList = mediaInputItemList.toImmutable())
        }

        /** An interface that defines how to map each variant of [Input] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitText(text: String): T = unknown(JsonValue.from(text))

            /**
             * A message input to the model with a role indicating instruction following hierarchy.
             * Instructions given with the `developer` or `system` role take precedence over
             * instructions given with the `user` role. Messages with the `assistant` role are
             * presumed to have been generated by the model in previous interactions.
             */
            fun visitResponse(response: List<ResponseInputItem>): T =
                unknown(JsonValue.from(response))

            /**
             * An input item for response creation or compaction, including user media, tool audio,
             * and replay of client or hosted video reads.
             */
            fun visitMediaInputItemList(mediaInputItemList: List<ResponseMediaInputItem>): T =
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

                    val items = ResponseMediaInputItem.Deserializer().deserializeList(this, node)
                    if (items.all { it.isValid() }) {

                        return if (items.all { it.isInput() }) {
                            Input(response = items.map { it.asInput() }, _json = json)
                        } else {
                            Input(mediaInputItemList = items, _json = json)
                        }
                    }
                }

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, String::class.javaObjectType)?.let {
                                Input(text = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<ResponseInputItem>>())?.let {
                                Input(response = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<ResponseMediaInputItem>>())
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
                    value.text != null -> generator.writeObject(value.text)
                    value.response != null -> generator.writeObject(value.response)
                    value.mediaInputItemList != null ->
                        generator.writeObject(value.mediaInputItemList)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Input")
                }
            }
        }
    }

    /**
     * Set of 16 key-value pairs that can be attached to an object. This can be useful for storing
     * additional information about the object in a structured format.
     *
     * Keys are strings with a maximum length of 64 characters. Values are strings with a maximum
     * length of 512 characters.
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

    /** Configuration for running moderation on the input and output of this response. */
    class Moderation
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val model: JsonField<String>,
        private val policy: JsonField<Policy>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("policy") @ExcludeMissing policy: JsonField<Policy> = JsonMissing.of(),
        ) : this(model, policy, mutableMapOf())

        /**
         * The moderation model to use for moderated completions, e.g. 'omni-moderation-latest'. The
         * schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The policy to apply to moderated response input and output. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun policy(): java.util.Optional<Policy> = policy.getOptional("policy")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun policyOrThrow(): Policy = policy.getRequired("policy")

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [policy].
         *
         * Unlike [policy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("policy") @ExcludeMissing fun _policy(): JsonField<Policy> = policy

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
                "policy" to this.policy,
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
             * Returns a mutable builder for constructing an instance of [Moderation].
             *
             * The following fields are required:
             * ```java
             * .model()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Moderation]. */
        class Builder internal constructor() {

            private var model: JsonField<String>? = null
            private var policy: JsonField<Policy> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(moderation: Moderation) = apply {
                model = moderation.model
                policy = moderation.policy
                additionalProperties = moderation.additionalProperties.toMutableMap()
            }

            /**
             * The moderation model to use for moderated completions, e.g. 'omni-moderation-latest'.
             */
            fun model(model: String) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            /** The policy to apply to moderated response input and output. */
            fun policy(policy: Policy?) = policy(JsonField.ofNullable(policy))

            /** Alias for calling [Builder.policy] with `policy.orElse(null)`. */
            fun policy(policy: Optional<Policy>) = policy(policy.getOrNull())

            /**
             * Sets [Builder.policy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.policy] with a well-typed [Policy] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun policy(policy: JsonField<Policy>) = apply { this.policy = policy }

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
             * Returns an immutable instance of [Moderation].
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
            fun build(): Moderation =
                Moderation(
                    checkRequired("model", model),
                    policy,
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
        fun validate(): Moderation = apply {
            if (validated) {
                return@apply
            }

            modelOrThrow()
            policy().ifPresent { it.validate() }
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
                (policy.asKnown().getOrNull()?.validity() ?: 0)

        /** The policy to apply to moderated response input and output. */
        class Policy
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val input: JsonField<Input>,
            private val output: JsonField<Output>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
                @JsonProperty("output") @ExcludeMissing output: JsonField<Output> = JsonMissing.of(),
            ) : this(input, output, mutableMapOf())

            /**
             * The moderation policy for the response input. Returns empty if the JSON property is
             * missing or null.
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
             * The moderation policy for the response output. Returns empty if the JSON property is
             * missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun output(): java.util.Optional<Output> = output.getOptional("output")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun outputOrThrow(): Output = output.getRequired("output")

            /**
             * Returns the raw JSON value of [input].
             *
             * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

            /**
             * Returns the raw JSON value of [output].
             *
             * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("output") @ExcludeMissing fun _output(): JsonField<Output> = output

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
                    "input" to this.input,
                    "output" to this.output,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Policy]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Policy]. */
            class Builder internal constructor() {

                private var input: JsonField<Input> = JsonMissing.of()
                private var output: JsonField<Output> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(policy: Policy) = apply {
                    input = policy.input
                    output = policy.output
                    additionalProperties = policy.additionalProperties.toMutableMap()
                }

                /** The moderation policy for the response input. */
                fun input(input: Input?) = input(JsonField.ofNullable(input))

                /** Alias for calling [Builder.input] with `input.orElse(null)`. */
                fun input(input: Optional<Input>) = input(input.getOrNull())

                /**
                 * Sets [Builder.input] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.input] with a well-typed [Input] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun input(input: JsonField<Input>) = apply { this.input = input }

                /** The moderation policy for the response output. */
                fun output(output: Output?) = output(JsonField.ofNullable(output))

                /** Alias for calling [Builder.output] with `output.orElse(null)`. */
                fun output(output: Optional<Output>) = output(output.getOrNull())

                /**
                 * Sets [Builder.output] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.output] with a well-typed [Output] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun output(output: JsonField<Output>) = apply { this.output = output }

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
                 * Returns an immutable instance of [Policy].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Policy = Policy(input, output, additionalProperties.toMutableMap())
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
            fun validate(): Policy = apply {
                if (validated) {
                    return@apply
                }

                input().ifPresent { it.validate() }
                output().ifPresent { it.validate() }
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
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                    (output.asKnown().getOrNull()?.validity() ?: 0)

            /** The moderation policy for the response input. */
            class Input
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val mode: JsonField<Mode>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of()
                ) : this(mode, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun mode(): java.util.Optional<Mode> = mode.getOptional("mode")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modeOrThrow(): Mode = mode.getRequired("mode")

                /**
                 * Returns the raw JSON value of [mode].
                 *
                 * Unlike [mode], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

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
                    collectAllProperties(additionalProperties, "mode" to this.mode)

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Input].
                     *
                     * The following fields are required:
                     * ```java
                     * .mode()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Input]. */
                class Builder internal constructor() {

                    private var mode: JsonField<Mode>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(input: Input) = apply {
                        mode = input.mode
                        additionalProperties = input.additionalProperties.toMutableMap()
                    }

                    fun mode(mode: Mode) = mode(JsonField.of(mode))

                    /**
                     * Sets [Builder.mode] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.mode] with a well-typed [Mode] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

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
                     * Returns an immutable instance of [Input].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .mode()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Input =
                        Input(checkRequired("mode", mode), additionalProperties.toMutableMap())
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
                fun validate(): Input = apply {
                    if (validated) {
                        return@apply
                    }

                    modeOrThrow().validate()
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
                internal fun validity(): Int = (mode.asKnown().getOrNull()?.validity() ?: 0)

                class Mode @JsonCreator private constructor(private val value: JsonField<String>) :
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

                        @JvmField val SCORE = of("score")

                        @JvmField val BLOCK = of("block")

                        @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
                    }

                    /** An enum containing [Mode]'s known values. */
                    enum class Known {
                        SCORE,
                        BLOCK,
                    }

                    /**
                     * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Mode] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        SCORE,
                        BLOCK,
                        /**
                         * An enum member indicating that [Mode] was instantiated with an unknown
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
                            SCORE -> Value.SCORE
                            BLOCK -> Value.BLOCK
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
                            SCORE -> Known.SCORE
                            BLOCK -> Known.BLOCK
                            else -> throw OpenAIInvalidDataException("Unknown Mode: $value")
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Mode && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Input &&
                        mode == other.mode &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(mode, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Input{mode=$mode, additionalProperties=$additionalProperties}"
            }

            /** The moderation policy for the response output. */
            class Output
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val mode: JsonField<Mode>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of()
                ) : this(mode, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun mode(): java.util.Optional<Mode> = mode.getOptional("mode")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modeOrThrow(): Mode = mode.getRequired("mode")

                /**
                 * Returns the raw JSON value of [mode].
                 *
                 * Unlike [mode], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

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
                    collectAllProperties(additionalProperties, "mode" to this.mode)

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Output].
                     *
                     * The following fields are required:
                     * ```java
                     * .mode()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Output]. */
                class Builder internal constructor() {

                    private var mode: JsonField<Mode>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(output: Output) = apply {
                        mode = output.mode
                        additionalProperties = output.additionalProperties.toMutableMap()
                    }

                    fun mode(mode: Mode) = mode(JsonField.of(mode))

                    /**
                     * Sets [Builder.mode] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.mode] with a well-typed [Mode] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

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
                     * Returns an immutable instance of [Output].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .mode()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Output =
                        Output(checkRequired("mode", mode), additionalProperties.toMutableMap())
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
                fun validate(): Output = apply {
                    if (validated) {
                        return@apply
                    }

                    modeOrThrow().validate()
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
                internal fun validity(): Int = (mode.asKnown().getOrNull()?.validity() ?: 0)

                class Mode @JsonCreator private constructor(private val value: JsonField<String>) :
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

                        @JvmField val SCORE = of("score")

                        @JvmField val BLOCK = of("block")

                        @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
                    }

                    /** An enum containing [Mode]'s known values. */
                    enum class Known {
                        SCORE,
                        BLOCK,
                    }

                    /**
                     * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Mode] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        SCORE,
                        BLOCK,
                        /**
                         * An enum member indicating that [Mode] was instantiated with an unknown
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
                            SCORE -> Value.SCORE
                            BLOCK -> Value.BLOCK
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
                            SCORE -> Known.SCORE
                            BLOCK -> Known.BLOCK
                            else -> throw OpenAIInvalidDataException("Unknown Mode: $value")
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Mode && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Output &&
                        mode == other.mode &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(mode, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Output{mode=$mode, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Policy &&
                    input == other.input &&
                    output == other.output &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(input, output, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Policy{input=$input, output=$output, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Moderation &&
                model == other.model &&
                policy == other.policy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(model, policy, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Moderation{model=$model, policy=$policy, additionalProperties=$additionalProperties}"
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
        private val comparisonResponseId: JsonField<String>,
        private val mode: JsonField<Mode>,
        private val prewarm: JsonField<Boolean>,
        private val ttl: JsonField<Ttl>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("comparison_response_id")
            @ExcludeMissing
            comparisonResponseId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("prewarm") @ExcludeMissing prewarm: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("ttl") @ExcludeMissing ttl: JsonField<Ttl> = JsonMissing.of(),
        ) : this(comparisonResponseId, mode, prewarm, ttl, mutableMapOf())

        /**
         * The ID of a response to compare when diagnosing prompt cache reuse. Supplying this field
         * requests prompt cache diagnostics when the feature is enabled. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun comparisonResponseId(): java.util.Optional<String> =
            comparisonResponseId.getOptional("comparison_response_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun comparisonResponseIdOrThrow(): String =
            comparisonResponseId.getRequired("comparison_response_id")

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
         * Prepares the prompt cache without generating output. Defaults to `false`. When set to
         * `true`, overrides the `generate` field to `false`. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun prewarm(): java.util.Optional<Boolean> = prewarm.getOptional("prewarm")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun prewarmOrThrow(): Boolean = prewarm.getRequired("prewarm")

        /**
         * The minimum lifetime applied to every implicit and explicit cache breakpoint written by
         * the request. Supported values are `30m` (the default) and `12h`. The backend may retain
         * cache entries for longer. Returns empty if the JSON property is missing or null.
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
         * Returns the raw JSON value of [comparisonResponseId].
         *
         * Unlike [comparisonResponseId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("comparison_response_id")
        @ExcludeMissing
        fun _comparisonResponseId(): JsonField<String> = comparisonResponseId

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

        /**
         * Returns the raw JSON value of [prewarm].
         *
         * Unlike [prewarm], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("prewarm") @ExcludeMissing fun _prewarm(): JsonField<Boolean> = prewarm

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
            collectAllProperties(
                additionalProperties,
                "comparison_response_id" to this.comparisonResponseId,
                "mode" to this.mode,
                "prewarm" to this.prewarm,
                "ttl" to this.ttl,
            )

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

            private var comparisonResponseId: JsonField<String> = JsonMissing.of()
            private var mode: JsonField<Mode> = JsonMissing.of()
            private var prewarm: JsonField<Boolean> = JsonMissing.of()
            private var ttl: JsonField<Ttl> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheOptions: PromptCacheOptions) = apply {
                comparisonResponseId = promptCacheOptions.comparisonResponseId
                mode = promptCacheOptions.mode
                prewarm = promptCacheOptions.prewarm
                ttl = promptCacheOptions.ttl
                additionalProperties = promptCacheOptions.additionalProperties.toMutableMap()
            }

            /**
             * The ID of a response to compare when diagnosing prompt cache reuse. Supplying this
             * field requests prompt cache diagnostics when the feature is enabled.
             */
            fun comparisonResponseId(comparisonResponseId: String?) =
                comparisonResponseId(JsonField.ofNullable(comparisonResponseId))

            /**
             * Alias for calling [Builder.comparisonResponseId] with
             * `comparisonResponseId.orElse(null)`.
             */
            fun comparisonResponseId(comparisonResponseId: Optional<String>) =
                comparisonResponseId(comparisonResponseId.getOrNull())

            /**
             * Sets [Builder.comparisonResponseId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.comparisonResponseId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun comparisonResponseId(comparisonResponseId: JsonField<String>) = apply {
                this.comparisonResponseId = comparisonResponseId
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
             * Prepares the prompt cache without generating output. Defaults to `false`. When set to
             * `true`, overrides the `generate` field to `false`.
             */
            fun prewarm(prewarm: Boolean) = prewarm(JsonField.of(prewarm))

            /**
             * Sets [Builder.prewarm] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prewarm] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun prewarm(prewarm: JsonField<Boolean>) = apply { this.prewarm = prewarm }

            /**
             * The minimum lifetime applied to every implicit and explicit cache breakpoint written
             * by the request. Supported values are `30m` (the default) and `12h`. The backend may
             * retain cache entries for longer.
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
                PromptCacheOptions(
                    comparisonResponseId,
                    mode,
                    prewarm,
                    ttl,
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
        fun validate(): PromptCacheOptions = apply {
            if (validated) {
                return@apply
            }

            comparisonResponseId()
            mode().ifPresent { it.validate() }
            prewarm()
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
            (if (comparisonResponseId.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (prewarm.asKnown().isPresent) 1 else 0) +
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
         * the request. Supported values are `30m` (the default) and `12h`. The backend may retain
         * cache entries for longer.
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
                comparisonResponseId == other.comparisonResponseId &&
                mode == other.mode &&
                prewarm == other.prewarm &&
                ttl == other.ttl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(comparisonResponseId, mode, prewarm, ttl, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PromptCacheOptions{comparisonResponseId=$comparisonResponseId, mode=$mode, prewarm=$prewarm, ttl=$ttl, additionalProperties=$additionalProperties}"
    }

    /**
     * Deprecated. Use `prompt_cache_options.ttl` instead.
     *
     * The retention policy for the prompt cache. Set to `24h` to enable extended prompt caching,
     * which keeps cached prefixes active for longer, up to a maximum of 24 hours.
     * [Learn more](https://developers.openai.com/api/docs/guides/prompt-caching#prompt-cache-retention).
     * This field expresses a maximum retention policy, while `prompt_cache_options.ttl` expresses a
     * minimum cache lifetime. The two fields are independent and do not interact. For `gpt-5.5`,
     * `gpt-5.5-pro`, and future models, only `24h` is supported.
     *
     * For older models that support both `in_memory` and `24h`, the default depends on your
     * organization's data retention policy:
     * - Organizations without ZDR enabled default to `24h`.
     * - Organizations with ZDR enabled default to `in_memory` when `prompt_cache_retention` is not
     *   specified.
     */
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

    /**
     * Specifies the processing type used for serving the request.
     * - If set to 'auto', then the request will be processed with the service tier configured in
     *   the Project settings. Unless otherwise configured, the Project will use 'default'.
     * - If set to 'default', then the request will be processed with the standard pricing and
     *   performance for the selected model.
     * - If set to '[flex](https://developers.openai.com/api/docs/guides/flex-processing)', then the
     *   request will be processed with the Flex Processing service tier.
     * - To opt-in to [Fast mode](https://developers.openai.com/api/docs/guides/fast-mode) at the
     *   request level, include the `service_tier=fast` or `service_tier=priority` parameter for
     *   Responses or Chat Completions. The response will show `service_tier=priority` regardless of
     *   if you specify `service_tier=fast` or `priority` in your request.
     * - If set to 'ultrafast', then the request will be processed with the access-controlled
     *   Ultrafast Processing service tier. Check
     *   [Ultrafast mode](https://developers.openai.com/api/docs/guides/ultrafast-mode) for eligible
     *   models and access requirements. A response served through this tier shows
     *   `service_tier=ultrafast`.
     * - When not set, the default behavior is 'auto'.
     *
     *   When the `service_tier` parameter is set, the response body will include the `service_tier`
     *   value based on the processing mode actually used to serve the request. This response value
     *   may be different from the value set in the parameter.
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

            @JvmField val FLEX = of("flex")

            @JvmField val SCALE = of("scale")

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
            SCALE,
            PRIORITY,
            FAST,
            ULTRAFAST,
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
            FLEX,
            SCALE,
            PRIORITY,
            FAST,
            ULTRAFAST,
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
                FLEX -> Value.FLEX
                SCALE -> Value.SCALE
                PRIORITY -> Value.PRIORITY
                FAST -> Value.FAST
                ULTRAFAST -> Value.ULTRAFAST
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
                FLEX -> Known.FLEX
                SCALE -> Known.SCALE
                PRIORITY -> Known.PRIORITY
                FAST -> Known.FAST
                ULTRAFAST -> Known.ULTRAFAST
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

    /** Routing for customer-hosted PSP storage. */
    class StorageRouting
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val routingKey: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("routing_key")
            @ExcludeMissing
            routingKey: JsonField<String> = JsonMissing.of()
        ) : this(routingKey, mutableMapOf())

        /**
         * Customer-provided routing key for PSP storage. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun routingKey(): java.util.Optional<String> = routingKey.getOptional("routing_key")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun routingKeyOrThrow(): String = routingKey.getRequired("routing_key")

        /**
         * Returns the raw JSON value of [routingKey].
         *
         * Unlike [routingKey], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("routing_key")
        @ExcludeMissing
        fun _routingKey(): JsonField<String> = routingKey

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
            collectAllProperties(additionalProperties, "routing_key" to this.routingKey)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [StorageRouting]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [StorageRouting]. */
        class Builder internal constructor() {

            private var routingKey: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(storageRouting: StorageRouting) = apply {
                routingKey = storageRouting.routingKey
                additionalProperties = storageRouting.additionalProperties.toMutableMap()
            }

            /** Customer-provided routing key for PSP storage. */
            fun routingKey(routingKey: String?) = routingKey(JsonField.ofNullable(routingKey))

            /** Alias for calling [Builder.routingKey] with `routingKey.orElse(null)`. */
            fun routingKey(routingKey: Optional<String>) = routingKey(routingKey.getOrNull())

            /**
             * Sets [Builder.routingKey] to an arbitrary JSON value.
             *
             * You should usually call [Builder.routingKey] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun routingKey(routingKey: JsonField<String>) = apply { this.routingKey = routingKey }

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
             * Returns an immutable instance of [StorageRouting].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): StorageRouting =
                StorageRouting(routingKey, additionalProperties.toMutableMap())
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
        fun validate(): StorageRouting = apply {
            if (validated) {
                return@apply
            }

            routingKey()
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
        @JvmSynthetic internal fun validity(): Int = (if (routingKey.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is StorageRouting &&
                routingKey == other.routingKey &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(routingKey, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "StorageRouting{routingKey=$routingKey, additionalProperties=$additionalProperties}"
    }

    /** Options for streaming responses. Only set this when you set `stream: true`. */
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
         * When true, stream obfuscation will be enabled. Stream obfuscation adds random characters
         * to an `obfuscation` field on streaming delta events to normalize payload sizes as a
         * mitigation to certain side-channel attacks. These obfuscation fields are included by
         * default, but add a small amount of overhead to the data stream. You can set
         * `include_obfuscation` to false to optimize for bandwidth if you trust the network links
         * between your application and the OpenAI API. Returns empty if the JSON property is
         * missing or null.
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
             * When true, stream obfuscation will be enabled. Stream obfuscation adds random
             * characters to an `obfuscation` field on streaming delta events to normalize payload
             * sizes as a mitigation to certain side-channel attacks. These obfuscation fields are
             * included by default, but add a small amount of overhead to the data stream. You can
             * set `include_obfuscation` to false to optimize for bandwidth if you trust the network
             * links between your application and the OpenAI API.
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

    /**
     * How the model should select which tool (or tools) to use when generating a response. See the
     * `tools` parameter to see how to specify which tools the model can call.
     */
    @JsonDeserialize(using = ToolChoice.Deserializer::class)
    @JsonSerialize(using = ToolChoice.Serializer::class)
    class ToolChoice
    private constructor(
        private val options: ToolChoiceOptions? = null,
        private val allowed: ToolChoiceAllowed? = null,
        private val types: ToolChoiceTypes? = null,
        private val function: ToolChoiceFunction? = null,
        private val mcp: ToolChoiceMcp? = null,
        private val custom: ToolChoiceCustom? = null,
        private val specificProgrammaticToolCallingParam: JsonValue? = null,
        private val applyPatch: ToolChoiceApplyPatch? = null,
        private val shell: ToolChoiceShell? = null,
        private val _json: JsonValue? = null,
    ) {

        /**
         * Controls which (if any) tool is called by the model.
         *
         * `none` means the model will not call any tool and instead generates a message.
         *
         * `auto` means the model can pick between generating a message or calling one or more
         * tools.
         *
         * `required` means the model must call one or more tools.
         */
        fun options(): Optional<ToolChoiceOptions> = Optional.ofNullable(options)

        /** Constrains the tools available to the model to a pre-defined set. */
        fun allowed(): Optional<ToolChoiceAllowed> = Optional.ofNullable(allowed)

        /**
         * Indicates that the model should use a built-in tool to generate a response.
         * [Learn more about built-in tools](https://developers.openai.com/api/docs/guides/tools).
         */
        fun types(): Optional<ToolChoiceTypes> = Optional.ofNullable(types)

        /** Use this option to force the model to call a specific function. */
        fun function(): Optional<ToolChoiceFunction> = Optional.ofNullable(function)

        /** Use this option to force the model to call a specific tool on a remote MCP server. */
        fun mcp(): Optional<ToolChoiceMcp> = Optional.ofNullable(mcp)

        /** Use this option to force the model to call a specific custom tool. */
        fun custom(): Optional<ToolChoiceCustom> = Optional.ofNullable(custom)

        fun specificProgrammaticToolCallingParam(): Optional<JsonValue> =
            Optional.ofNullable(specificProgrammaticToolCallingParam)

        /** Forces the model to call the apply_patch tool when executing a tool call. */
        fun applyPatch(): Optional<ToolChoiceApplyPatch> = Optional.ofNullable(applyPatch)

        /** Forces the model to call the shell tool when a tool call is required. */
        fun shell(): Optional<ToolChoiceShell> = Optional.ofNullable(shell)

        fun isOptions(): Boolean = options != null

        fun isAllowed(): Boolean = allowed != null

        fun isTypes(): Boolean = types != null

        fun isFunction(): Boolean = function != null

        fun isMcp(): Boolean = mcp != null

        fun isCustom(): Boolean = custom != null

        fun isSpecificProgrammaticToolCallingParam(): Boolean =
            specificProgrammaticToolCallingParam != null

        fun isApplyPatch(): Boolean = applyPatch != null

        fun isShell(): Boolean = shell != null

        /**
         * Controls which (if any) tool is called by the model.
         *
         * `none` means the model will not call any tool and instead generates a message.
         *
         * `auto` means the model can pick between generating a message or calling one or more
         * tools.
         *
         * `required` means the model must call one or more tools.
         */
        fun asOptions(): ToolChoiceOptions = options.getOrThrow("options")

        /** Constrains the tools available to the model to a pre-defined set. */
        fun asAllowed(): ToolChoiceAllowed = allowed.getOrThrow("allowed")

        /**
         * Indicates that the model should use a built-in tool to generate a response.
         * [Learn more about built-in tools](https://developers.openai.com/api/docs/guides/tools).
         */
        fun asTypes(): ToolChoiceTypes = types.getOrThrow("types")

        /** Use this option to force the model to call a specific function. */
        fun asFunction(): ToolChoiceFunction = function.getOrThrow("function")

        /** Use this option to force the model to call a specific tool on a remote MCP server. */
        fun asMcp(): ToolChoiceMcp = mcp.getOrThrow("mcp")

        /** Use this option to force the model to call a specific custom tool. */
        fun asCustom(): ToolChoiceCustom = custom.getOrThrow("custom")

        fun asSpecificProgrammaticToolCallingParam(): JsonValue =
            specificProgrammaticToolCallingParam.getOrThrow("specificProgrammaticToolCallingParam")

        /** Forces the model to call the apply_patch tool when executing a tool call. */
        fun asApplyPatch(): ToolChoiceApplyPatch = applyPatch.getOrThrow("applyPatch")

        /** Forces the model to call the shell tool when a tool call is required. */
        fun asShell(): ToolChoiceShell = shell.getOrThrow("shell")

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
         * Optional<String> result = toolChoice.accept(new ToolChoice.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitOptions(ToolChoiceOptions options) {
         *         return Optional.of(options.toString());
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
                options != null -> visitor.visitOptions(options)
                allowed != null -> visitor.visitAllowed(allowed)
                types != null -> visitor.visitTypes(types)
                function != null -> visitor.visitFunction(function)
                mcp != null -> visitor.visitMcp(mcp)
                custom != null -> visitor.visitCustom(custom)
                specificProgrammaticToolCallingParam != null ->
                    visitor.visitSpecificProgrammaticToolCallingParam(
                        specificProgrammaticToolCallingParam
                    )
                applyPatch != null -> visitor.visitApplyPatch(applyPatch)
                shell != null -> visitor.visitShell(shell)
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
        fun validate(): ToolChoice = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitOptions(options: ToolChoiceOptions) {
                        options.validate()
                    }

                    override fun visitAllowed(allowed: ToolChoiceAllowed) {
                        allowed.validate()
                    }

                    override fun visitTypes(types: ToolChoiceTypes) {
                        types.validate()
                    }

                    override fun visitFunction(function: ToolChoiceFunction) {
                        function.validate()
                    }

                    override fun visitMcp(mcp: ToolChoiceMcp) {
                        mcp.validate()
                    }

                    override fun visitCustom(custom: ToolChoiceCustom) {
                        custom.validate()
                    }

                    override fun visitSpecificProgrammaticToolCallingParam(
                        specificProgrammaticToolCallingParam: JsonValue
                    ) {
                        specificProgrammaticToolCallingParam.let {
                            if (
                                it != JsonValue.from(mapOf("type" to "programmatic_tool_calling"))
                            ) {
                                throw OpenAIInvalidDataException(
                                    "'specificProgrammaticToolCallingParam' is invalid, received $it"
                                )
                            }
                        }
                    }

                    override fun visitApplyPatch(applyPatch: ToolChoiceApplyPatch) {
                        applyPatch.validate()
                    }

                    override fun visitShell(shell: ToolChoiceShell) {
                        shell.validate()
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
                    override fun visitOptions(options: ToolChoiceOptions) = options.validity()

                    override fun visitAllowed(allowed: ToolChoiceAllowed) = allowed.validity()

                    override fun visitTypes(types: ToolChoiceTypes) = types.validity()

                    override fun visitFunction(function: ToolChoiceFunction) = function.validity()

                    override fun visitMcp(mcp: ToolChoiceMcp) = mcp.validity()

                    override fun visitCustom(custom: ToolChoiceCustom) = custom.validity()

                    override fun visitSpecificProgrammaticToolCallingParam(
                        specificProgrammaticToolCallingParam: JsonValue
                    ) =
                        specificProgrammaticToolCallingParam.let {
                            if (it == JsonValue.from(mapOf("type" to "programmatic_tool_calling")))
                                1
                            else 0
                        }

                    override fun visitApplyPatch(applyPatch: ToolChoiceApplyPatch) =
                        applyPatch.validity()

                    override fun visitShell(shell: ToolChoiceShell) = shell.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ToolChoice &&
                options == other.options &&
                allowed == other.allowed &&
                types == other.types &&
                function == other.function &&
                mcp == other.mcp &&
                custom == other.custom &&
                specificProgrammaticToolCallingParam ==
                    other.specificProgrammaticToolCallingParam &&
                applyPatch == other.applyPatch &&
                shell == other.shell &&
                (options != null ||
                    allowed != null ||
                    types != null ||
                    function != null ||
                    mcp != null ||
                    custom != null ||
                    specificProgrammaticToolCallingParam != null ||
                    applyPatch != null ||
                    shell != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (
                options == null &&
                    allowed == null &&
                    types == null &&
                    function == null &&
                    mcp == null &&
                    custom == null &&
                    specificProgrammaticToolCallingParam == null &&
                    applyPatch == null &&
                    shell == null
            )
                Objects.hash(_json)
            else
                Objects.hash(
                    options,
                    allowed,
                    types,
                    function,
                    mcp,
                    custom,
                    specificProgrammaticToolCallingParam,
                    applyPatch,
                    shell,
                )

        override fun toString(): String =
            when {
                options != null -> "ToolChoice{options=$options}"
                allowed != null -> "ToolChoice{allowed=$allowed}"
                types != null -> "ToolChoice{types=$types}"
                function != null -> "ToolChoice{function=$function}"
                mcp != null -> "ToolChoice{mcp=$mcp}"
                custom != null -> "ToolChoice{custom=$custom}"
                specificProgrammaticToolCallingParam != null ->
                    "ToolChoice{specificProgrammaticToolCallingParam=$specificProgrammaticToolCallingParam}"
                applyPatch != null -> "ToolChoice{applyPatch=$applyPatch}"
                shell != null -> "ToolChoice{shell=$shell}"
                _json != null -> "ToolChoice{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid ToolChoice")
            }

        companion object {

            /**
             * Controls which (if any) tool is called by the model.
             *
             * `none` means the model will not call any tool and instead generates a message.
             *
             * `auto` means the model can pick between generating a message or calling one or more
             * tools.
             *
             * `required` means the model must call one or more tools.
             */
            @JvmStatic fun ofOptions(options: ToolChoiceOptions) = ToolChoice(options = options)

            /** Constrains the tools available to the model to a pre-defined set. */
            @JvmStatic fun ofAllowed(allowed: ToolChoiceAllowed) = ToolChoice(allowed = allowed)

            /**
             * Indicates that the model should use a built-in tool to generate a response.
             * [Learn more about built-in tools](https://developers.openai.com/api/docs/guides/tools).
             */
            @JvmStatic fun ofTypes(types: ToolChoiceTypes) = ToolChoice(types = types)

            /** Use this option to force the model to call a specific function. */
            @JvmStatic
            fun ofFunction(function: ToolChoiceFunction) = ToolChoice(function = function)

            /**
             * Use this option to force the model to call a specific tool on a remote MCP server.
             */
            @JvmStatic fun ofMcp(mcp: ToolChoiceMcp) = ToolChoice(mcp = mcp)

            /** Use this option to force the model to call a specific custom tool. */
            @JvmStatic fun ofCustom(custom: ToolChoiceCustom) = ToolChoice(custom = custom)

            @JvmStatic
            fun ofSpecificProgrammaticToolCallingParam() =
                ToolChoice(
                    specificProgrammaticToolCallingParam =
                        JsonValue.from(mapOf("type" to "programmatic_tool_calling"))
                )

            /** Forces the model to call the apply_patch tool when executing a tool call. */
            @JvmStatic
            fun ofApplyPatch(applyPatch: ToolChoiceApplyPatch) = ToolChoice(applyPatch = applyPatch)

            /** Forces the model to call the shell tool when a tool call is required. */
            @JvmStatic fun ofShell(shell: ToolChoiceShell) = ToolChoice(shell = shell)
        }

        /**
         * An interface that defines how to map each variant of [ToolChoice] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * Controls which (if any) tool is called by the model.
             *
             * `none` means the model will not call any tool and instead generates a message.
             *
             * `auto` means the model can pick between generating a message or calling one or more
             * tools.
             *
             * `required` means the model must call one or more tools.
             */
            fun visitOptions(options: ToolChoiceOptions): T = unknown(JsonValue.from(options))

            /** Constrains the tools available to the model to a pre-defined set. */
            fun visitAllowed(allowed: ToolChoiceAllowed): T = unknown(JsonValue.from(allowed))

            /**
             * Indicates that the model should use a built-in tool to generate a response.
             * [Learn more about built-in tools](https://developers.openai.com/api/docs/guides/tools).
             */
            fun visitTypes(types: ToolChoiceTypes): T = unknown(JsonValue.from(types))

            /** Use this option to force the model to call a specific function. */
            fun visitFunction(function: ToolChoiceFunction): T = unknown(JsonValue.from(function))

            /**
             * Use this option to force the model to call a specific tool on a remote MCP server.
             */
            fun visitMcp(mcp: ToolChoiceMcp): T = unknown(JsonValue.from(mcp))

            /** Use this option to force the model to call a specific custom tool. */
            fun visitCustom(custom: ToolChoiceCustom): T = unknown(JsonValue.from(custom))

            fun visitSpecificProgrammaticToolCallingParam(
                specificProgrammaticToolCallingParam: JsonValue
            ): T = unknown(JsonValue.from(specificProgrammaticToolCallingParam))

            /** Forces the model to call the apply_patch tool when executing a tool call. */
            fun visitApplyPatch(applyPatch: ToolChoiceApplyPatch): T =
                unknown(JsonValue.from(applyPatch))

            /** Forces the model to call the shell tool when a tool call is required. */
            fun visitShell(shell: ToolChoiceShell): T = unknown(JsonValue.from(shell))

            /**
             * Maps an unknown variant of [ToolChoice] to a value of type [T].
             *
             * An instance of [ToolChoice] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown ToolChoice")
            }
        }

        internal class Deserializer : BaseDeserializer<ToolChoice>(ToolChoice::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): ToolChoice {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, JsonValue::class.javaObjectType)
                                ?.let {
                                    ToolChoice(
                                        specificProgrammaticToolCallingParam = it,
                                        _json = json,
                                    )
                                }
                                ?.takeIf { it.isValid() },
                            tryDeserialize(node, ToolChoiceOptions::class.javaObjectType)?.let {
                                ToolChoice(options = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceAllowed::class.javaObjectType)?.let {
                                ToolChoice(allowed = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceTypes::class.javaObjectType)?.let {
                                ToolChoice(types = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceFunction::class.javaObjectType)?.let {
                                ToolChoice(function = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceMcp::class.javaObjectType)?.let {
                                ToolChoice(mcp = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceCustom::class.javaObjectType)?.let {
                                ToolChoice(custom = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceApplyPatch::class.javaObjectType)?.let {
                                ToolChoice(applyPatch = it, _json = json)
                            },
                            tryDeserialize(node, ToolChoiceShell::class.javaObjectType)?.let {
                                ToolChoice(shell = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> ToolChoice(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<ToolChoice>(ToolChoice::class) {

            override fun serialize(
                value: ToolChoice,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.options != null -> generator.writeObject(value.options)
                    value.allowed != null -> generator.writeObject(value.allowed)
                    value.types != null -> generator.writeObject(value.types)
                    value.function != null -> generator.writeObject(value.function)
                    value.mcp != null -> generator.writeObject(value.mcp)
                    value.custom != null -> generator.writeObject(value.custom)
                    value.specificProgrammaticToolCallingParam != null ->
                        generator.writeObject(value.specificProgrammaticToolCallingParam)
                    value.applyPatch != null -> generator.writeObject(value.applyPatch)
                    value.shell != null -> generator.writeObject(value.shell)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid ToolChoice")
                }
            }
        }
    }

    /**
     * The truncation strategy to use for the model response.
     * - `auto`: If the input to this Response exceeds the model's context window size, the model
     *   will truncate the response to fit the context window by dropping items from the beginning
     *   of the conversation. On some models, trimming can begin earlier because the API subtracts
     *   the model's maximum output allowance from its input limit, even if you set a lower
     *   `max_output_tokens`.
     * - `disabled` (default): If the input size will exceed the context window size for a model,
     *   the request will fail with a 400 error.
     */
    @Deprecated("deprecated")
    class Truncation @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DISABLED = of("disabled")

            @JvmStatic fun of(value: String) = Truncation(JsonField.of(value))
        }

        /** An enum containing [Truncation]'s known values. */
        enum class Known {
            AUTO,
            DISABLED,
        }

        /**
         * An enum containing [Truncation]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Truncation] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            DISABLED,
            /**
             * An enum member indicating that [Truncation] was instantiated with an unknown value.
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
                DISABLED -> Value.DISABLED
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
                DISABLED -> Known.DISABLED
                else -> throw OpenAIInvalidDataException("Unknown Truncation: $value")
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
        fun validate(): Truncation = apply {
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

            return other is Truncation && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ResponseCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
