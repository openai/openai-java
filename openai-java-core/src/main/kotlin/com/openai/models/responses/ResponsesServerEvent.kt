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
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Server events emitted by the Responses WebSocket server. */
@JsonDeserialize(using = ResponsesServerEvent.Deserializer::class)
@JsonSerialize(using = ResponsesServerEvent.Serializer::class)
class ResponsesServerEvent
private constructor(
    private val responseAudioDelta: ResponseAudioDeltaEvent? = null,
    private val responseAudioDone: ResponseAudioDoneEvent? = null,
    private val responseAudioTranscriptDelta: ResponseAudioTranscriptDeltaEvent? = null,
    private val responseAudioTranscriptDone: ResponseAudioTranscriptDoneEvent? = null,
    private val responseCodeInterpreterCallCodeDelta: ResponseCodeInterpreterCallCodeDeltaEvent? =
        null,
    private val responseCodeInterpreterCallCodeDone: ResponseCodeInterpreterCallCodeDoneEvent? =
        null,
    private val responseCodeInterpreterCallCompleted: ResponseCodeInterpreterCallCompletedEvent? =
        null,
    private val responseCodeInterpreterCallInProgress: ResponseCodeInterpreterCallInProgressEvent? =
        null,
    private val responseCodeInterpreterCallInterpreting:
        ResponseCodeInterpreterCallInterpretingEvent? =
        null,
    private val responseCompactionCompacting: ResponseCompactionCompactingEvent? = null,
    private val responseCompleted: ResponseCompletedEvent? = null,
    private val responseContentPartAdded: ResponseContentPartAddedEvent? = null,
    private val responseContentPartDone: ResponseContentPartDoneEvent? = null,
    private val responseCreated: ResponseCreatedEvent? = null,
    private val responseFileSearchCallCompleted: ResponseFileSearchCallCompletedEvent? = null,
    private val responseFileSearchCallInProgress: ResponseFileSearchCallInProgressEvent? = null,
    private val responseFileSearchCallSearching: ResponseFileSearchCallSearchingEvent? = null,
    private val responseFunctionCallArgumentsDelta: ResponseFunctionCallArgumentsDeltaEvent? = null,
    private val responseFunctionCallArgumentsDone: ResponseFunctionCallArgumentsDoneEvent? = null,
    private val responseShellCallCommandAdded: ResponseShellCallCommandAddedEvent? = null,
    private val responseShellCallCommandDelta: ResponseShellCallCommandDeltaEvent? = null,
    private val responseShellCallCommandDone: ResponseShellCallCommandDoneEvent? = null,
    private val responseShellCallOutputContentDelta: ResponseShellCallOutputContentDeltaEvent? =
        null,
    private val responseShellCallOutputContentDone: ResponseShellCallOutputContentDoneEvent? = null,
    private val responseInProgress: ResponseInProgressEvent? = null,
    private val responseFailed: ResponseFailedEvent? = null,
    private val responseIncomplete: ResponseIncompleteEvent? = null,
    private val responseOutputItemAdded: ResponseOutputItemAddedEvent? = null,
    private val responseOutputItemDone: ResponseOutputItemDoneEvent? = null,
    private val responseReasoningSummaryPartAdded: ResponseReasoningSummaryPartAddedEvent? = null,
    private val responseReasoningSummaryPartDone: ResponseReasoningSummaryPartDoneEvent? = null,
    private val responseReasoningSummaryTextDelta: ResponseReasoningSummaryTextDeltaEvent? = null,
    private val responseReasoningSummaryTextDone: ResponseReasoningSummaryTextDoneEvent? = null,
    private val responseReasoningTextDelta: ResponseReasoningTextDeltaEvent? = null,
    private val responseReasoningTextDone: ResponseReasoningTextDoneEvent? = null,
    private val responseRefusalDelta: ResponseRefusalDeltaEvent? = null,
    private val responseRefusalDone: ResponseRefusalDoneEvent? = null,
    private val responseOutputTextDelta: ResponseTextDeltaEvent? = null,
    private val responseOutputTextDone: ResponseTextDoneEvent? = null,
    private val responseWebSearchCallCompleted: ResponseWebSearchCallCompletedEvent? = null,
    private val responseWebSearchCallInProgress: ResponseWebSearchCallInProgressEvent? = null,
    private val responseWebSearchCallSearching: ResponseWebSearchCallSearchingEvent? = null,
    private val responseImageGenerationCallCompleted: ResponseImageGenCallCompletedEvent? = null,
    private val responseImageGenerationCallGenerating: ResponseImageGenCallGeneratingEvent? = null,
    private val responseImageGenerationCallInProgress: ResponseImageGenCallInProgressEvent? = null,
    private val responseImageGenerationCallPartialImage: ResponseImageGenCallPartialImageEvent? =
        null,
    private val responseMcpCallArgumentsDelta: ResponseMcpCallArgumentsDeltaEvent? = null,
    private val responseMcpCallArgumentsDone: ResponseMcpCallArgumentsDoneEvent? = null,
    private val responseMcpCallCompleted: ResponseMcpCallCompletedEvent? = null,
    private val responseMcpCallFailed: ResponseMcpCallFailedEvent? = null,
    private val responseMcpCallInProgress: ResponseMcpCallInProgressEvent? = null,
    private val responseMcpListToolsCompleted: ResponseMcpListToolsCompletedEvent? = null,
    private val responseMcpListToolsFailed: ResponseMcpListToolsFailedEvent? = null,
    private val responseMcpListToolsInProgress: ResponseMcpListToolsInProgressEvent? = null,
    private val responseOutputTextAnnotationAdded: ResponseOutputTextAnnotationAddedEvent? = null,
    private val responseQueued: ResponseQueuedEvent? = null,
    private val responseCustomToolCallInputDelta: ResponseCustomToolCallInputDeltaEvent? = null,
    private val responseCustomToolCallInputDone: ResponseCustomToolCallInputDoneEvent? = null,
    private val error: ResponseWsError? = null,
    private val responseSteerAccepted: ResponseSteerAcceptedEvent? = null,
    private val responseSteerPending: ResponseSteerPendingEvent? = null,
    private val responseSteerFailed: ResponseSteerFailedEvent? = null,
    private val contentPartBufferCreated: ResponseContentPartBufferCreatedEvent? = null,
    private val contentPartBufferAppended: ResponseContentPartBufferAppendedEvent? = null,
    private val contentPartBufferDeleted: ResponseContentPartBufferDeletedEvent? = null,
    private val _json: JsonValue? = null,
) {

    /** Emitted when there is a partial audio response. */
    fun responseAudioDelta(): Optional<ResponseAudioDeltaEvent> =
        Optional.ofNullable(responseAudioDelta)

    /** Emitted when the audio response is complete. */
    fun responseAudioDone(): Optional<ResponseAudioDoneEvent> =
        Optional.ofNullable(responseAudioDone)

    /** Emitted when there is a partial transcript of audio. */
    fun responseAudioTranscriptDelta(): Optional<ResponseAudioTranscriptDeltaEvent> =
        Optional.ofNullable(responseAudioTranscriptDelta)

    /** Emitted when the full audio transcript is completed. */
    fun responseAudioTranscriptDone(): Optional<ResponseAudioTranscriptDoneEvent> =
        Optional.ofNullable(responseAudioTranscriptDone)

    /** Emitted when a partial code snippet is streamed by the code interpreter. */
    fun responseCodeInterpreterCallCodeDelta():
        Optional<ResponseCodeInterpreterCallCodeDeltaEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCodeDelta)

    /** Emitted when the code snippet is finalized by the code interpreter. */
    fun responseCodeInterpreterCallCodeDone(): Optional<ResponseCodeInterpreterCallCodeDoneEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCodeDone)

    /** Emitted when the code interpreter call is completed. */
    fun responseCodeInterpreterCallCompleted():
        Optional<ResponseCodeInterpreterCallCompletedEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCompleted)

    /** Emitted when a code interpreter call is in progress. */
    fun responseCodeInterpreterCallInProgress():
        Optional<ResponseCodeInterpreterCallInProgressEvent> =
        Optional.ofNullable(responseCodeInterpreterCallInProgress)

    /** Emitted when the code interpreter is actively interpreting the code snippet. */
    fun responseCodeInterpreterCallInterpreting():
        Optional<ResponseCodeInterpreterCallInterpretingEvent> =
        Optional.ofNullable(responseCodeInterpreterCallInterpreting)

    /**
     * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
     * content.
     */
    fun responseCompactionCompacting(): Optional<ResponseCompactionCompactingEvent> =
        Optional.ofNullable(responseCompactionCompacting)

    /** Emitted when the model response is complete. */
    fun responseCompleted(): Optional<ResponseCompletedEvent> =
        Optional.ofNullable(responseCompleted)

    /** Emitted when a new content part is added. */
    fun responseContentPartAdded(): Optional<ResponseContentPartAddedEvent> =
        Optional.ofNullable(responseContentPartAdded)

    /** Emitted when a content part is done. */
    fun responseContentPartDone(): Optional<ResponseContentPartDoneEvent> =
        Optional.ofNullable(responseContentPartDone)

    /** An event that is emitted when a response is created. */
    fun responseCreated(): Optional<ResponseCreatedEvent> = Optional.ofNullable(responseCreated)

    /** Emitted when a file search call is completed (results found). */
    fun responseFileSearchCallCompleted(): Optional<ResponseFileSearchCallCompletedEvent> =
        Optional.ofNullable(responseFileSearchCallCompleted)

    /** Emitted when a file search call is initiated. */
    fun responseFileSearchCallInProgress(): Optional<ResponseFileSearchCallInProgressEvent> =
        Optional.ofNullable(responseFileSearchCallInProgress)

    /** Emitted when a file search is currently searching. */
    fun responseFileSearchCallSearching(): Optional<ResponseFileSearchCallSearchingEvent> =
        Optional.ofNullable(responseFileSearchCallSearching)

    /** Emitted when there is a partial function-call arguments delta. */
    fun responseFunctionCallArgumentsDelta(): Optional<ResponseFunctionCallArgumentsDeltaEvent> =
        Optional.ofNullable(responseFunctionCallArgumentsDelta)

    /** Emitted when function-call arguments are finalized. */
    fun responseFunctionCallArgumentsDone(): Optional<ResponseFunctionCallArgumentsDoneEvent> =
        Optional.ofNullable(responseFunctionCallArgumentsDone)

    /** A streaming event that indicated a shell command was added to a tool call. */
    fun responseShellCallCommandAdded(): Optional<ResponseShellCallCommandAddedEvent> =
        Optional.ofNullable(responseShellCallCommandAdded)

    /** A streaming event that indicated a shell command was incrementally updated. */
    fun responseShellCallCommandDelta(): Optional<ResponseShellCallCommandDeltaEvent> =
        Optional.ofNullable(responseShellCallCommandDelta)

    /** A streaming event that indicated a shell command was completed. */
    fun responseShellCallCommandDone(): Optional<ResponseShellCallCommandDoneEvent> =
        Optional.ofNullable(responseShellCallCommandDone)

    /** A streaming event that indicated shell call output was incrementally added. */
    fun responseShellCallOutputContentDelta(): Optional<ResponseShellCallOutputContentDeltaEvent> =
        Optional.ofNullable(responseShellCallOutputContentDelta)

    /** A streaming event that indicated shell call output was completed. */
    fun responseShellCallOutputContentDone(): Optional<ResponseShellCallOutputContentDoneEvent> =
        Optional.ofNullable(responseShellCallOutputContentDone)

    /** Emitted when the response is in progress. */
    fun responseInProgress(): Optional<ResponseInProgressEvent> =
        Optional.ofNullable(responseInProgress)

    /** An event that is emitted when a response fails. */
    fun responseFailed(): Optional<ResponseFailedEvent> = Optional.ofNullable(responseFailed)

    /**
     * An event that is emitted when a response finishes as incomplete.
     *
     * Over WebSocket, steering can finish a response with `response.incomplete_details.reason` set
     * to `steered`, followed automatically by a successor `response.created` that commits the
     * queued steering input.
     */
    fun responseIncomplete(): Optional<ResponseIncompleteEvent> =
        Optional.ofNullable(responseIncomplete)

    /** Emitted when a new output item is added. */
    fun responseOutputItemAdded(): Optional<ResponseOutputItemAddedEvent> =
        Optional.ofNullable(responseOutputItemAdded)

    /** Emitted when an output item is marked done. */
    fun responseOutputItemDone(): Optional<ResponseOutputItemDoneEvent> =
        Optional.ofNullable(responseOutputItemDone)

    /** Emitted when a new reasoning summary part is added. */
    fun responseReasoningSummaryPartAdded(): Optional<ResponseReasoningSummaryPartAddedEvent> =
        Optional.ofNullable(responseReasoningSummaryPartAdded)

    /** Emitted when a reasoning summary part is completed. */
    fun responseReasoningSummaryPartDone(): Optional<ResponseReasoningSummaryPartDoneEvent> =
        Optional.ofNullable(responseReasoningSummaryPartDone)

    /** Emitted when a delta is added to a reasoning summary text. */
    fun responseReasoningSummaryTextDelta(): Optional<ResponseReasoningSummaryTextDeltaEvent> =
        Optional.ofNullable(responseReasoningSummaryTextDelta)

    /** Emitted when a reasoning summary text is completed. */
    fun responseReasoningSummaryTextDone(): Optional<ResponseReasoningSummaryTextDoneEvent> =
        Optional.ofNullable(responseReasoningSummaryTextDone)

    /** Emitted when a delta is added to a reasoning text. */
    fun responseReasoningTextDelta(): Optional<ResponseReasoningTextDeltaEvent> =
        Optional.ofNullable(responseReasoningTextDelta)

    /** Emitted when a reasoning text is completed. */
    fun responseReasoningTextDone(): Optional<ResponseReasoningTextDoneEvent> =
        Optional.ofNullable(responseReasoningTextDone)

    /** Emitted when there is a partial refusal text. */
    fun responseRefusalDelta(): Optional<ResponseRefusalDeltaEvent> =
        Optional.ofNullable(responseRefusalDelta)

    /** Emitted when refusal text is finalized. */
    fun responseRefusalDone(): Optional<ResponseRefusalDoneEvent> =
        Optional.ofNullable(responseRefusalDone)

    /** Emitted when there is an additional text delta. */
    fun responseOutputTextDelta(): Optional<ResponseTextDeltaEvent> =
        Optional.ofNullable(responseOutputTextDelta)

    /** Emitted when text content is finalized. */
    fun responseOutputTextDone(): Optional<ResponseTextDoneEvent> =
        Optional.ofNullable(responseOutputTextDone)

    /** Emitted when a web search call is completed. */
    fun responseWebSearchCallCompleted(): Optional<ResponseWebSearchCallCompletedEvent> =
        Optional.ofNullable(responseWebSearchCallCompleted)

    /** Emitted when a web search call is initiated. */
    fun responseWebSearchCallInProgress(): Optional<ResponseWebSearchCallInProgressEvent> =
        Optional.ofNullable(responseWebSearchCallInProgress)

    /** Emitted when a web search call is executing. */
    fun responseWebSearchCallSearching(): Optional<ResponseWebSearchCallSearchingEvent> =
        Optional.ofNullable(responseWebSearchCallSearching)

    /**
     * Emitted when an image generation tool call has completed and the final image is available.
     */
    fun responseImageGenerationCallCompleted(): Optional<ResponseImageGenCallCompletedEvent> =
        Optional.ofNullable(responseImageGenerationCallCompleted)

    /**
     * Emitted when an image generation tool call is actively generating an image (intermediate
     * state).
     */
    fun responseImageGenerationCallGenerating(): Optional<ResponseImageGenCallGeneratingEvent> =
        Optional.ofNullable(responseImageGenerationCallGenerating)

    /** Emitted when an image generation tool call is in progress. */
    fun responseImageGenerationCallInProgress(): Optional<ResponseImageGenCallInProgressEvent> =
        Optional.ofNullable(responseImageGenerationCallInProgress)

    /** Emitted when a partial image is available during image generation streaming. */
    fun responseImageGenerationCallPartialImage(): Optional<ResponseImageGenCallPartialImageEvent> =
        Optional.ofNullable(responseImageGenerationCallPartialImage)

    /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
    fun responseMcpCallArgumentsDelta(): Optional<ResponseMcpCallArgumentsDeltaEvent> =
        Optional.ofNullable(responseMcpCallArgumentsDelta)

    /** Emitted when the arguments for an MCP tool call are finalized. */
    fun responseMcpCallArgumentsDone(): Optional<ResponseMcpCallArgumentsDoneEvent> =
        Optional.ofNullable(responseMcpCallArgumentsDone)

    /** Emitted when an MCP tool call has completed successfully. */
    fun responseMcpCallCompleted(): Optional<ResponseMcpCallCompletedEvent> =
        Optional.ofNullable(responseMcpCallCompleted)

    /** Emitted when an MCP tool call has failed. */
    fun responseMcpCallFailed(): Optional<ResponseMcpCallFailedEvent> =
        Optional.ofNullable(responseMcpCallFailed)

    /** Emitted when an MCP tool call is in progress. */
    fun responseMcpCallInProgress(): Optional<ResponseMcpCallInProgressEvent> =
        Optional.ofNullable(responseMcpCallInProgress)

    /** Emitted when the list of available MCP tools has been successfully retrieved. */
    fun responseMcpListToolsCompleted(): Optional<ResponseMcpListToolsCompletedEvent> =
        Optional.ofNullable(responseMcpListToolsCompleted)

    /** Emitted when the attempt to list available MCP tools has failed. */
    fun responseMcpListToolsFailed(): Optional<ResponseMcpListToolsFailedEvent> =
        Optional.ofNullable(responseMcpListToolsFailed)

    /** Emitted when the system is in the process of retrieving the list of available MCP tools. */
    fun responseMcpListToolsInProgress(): Optional<ResponseMcpListToolsInProgressEvent> =
        Optional.ofNullable(responseMcpListToolsInProgress)

    /** Emitted when an annotation is added to output text content. */
    fun responseOutputTextAnnotationAdded(): Optional<ResponseOutputTextAnnotationAddedEvent> =
        Optional.ofNullable(responseOutputTextAnnotationAdded)

    /** Emitted when a response is queued and waiting to be processed. */
    fun responseQueued(): Optional<ResponseQueuedEvent> = Optional.ofNullable(responseQueued)

    /** Event representing a delta (partial update) to the input of a custom tool call. */
    fun responseCustomToolCallInputDelta(): Optional<ResponseCustomToolCallInputDeltaEvent> =
        Optional.ofNullable(responseCustomToolCallInputDelta)

    /** Event indicating that input for a custom tool call is complete. */
    fun responseCustomToolCallInputDone(): Optional<ResponseCustomToolCallInputDoneEvent> =
        Optional.ofNullable(responseCustomToolCallInputDone)

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    fun error(): Optional<ResponseWsError> = Optional.ofNullable(error)

    /**
     * Emitted when steering input has been validated and queued. Acceptance means the server owns
     * the input, not that it has been applied. The successor's `response.created` event is the
     * commit point. If accepted input cannot be committed, `response.steer.failed` returns it with
     * the same steering ID.
     *
     * When the response stops for client-owned tool output or approval, the input remains queued
     * and `response.steer.pending` is emitted after `response.completed`. Fill the pending event's
     * `required_input` stubs with saved results and send one matching explicit `response.create`
     * per parent. Do not resend accepted input while it is still queued.
     */
    fun responseSteerAccepted(): Optional<ResponseSteerAcceptedEvent> =
        Optional.ofNullable(responseSteerAccepted)

    /**
     * Emitted when accepted steering input remains queued after the target response completes. The
     * server still owns the input. Do not resend it. The successor's `response.created` event is
     * the commit point.
     *
     * When `reason` is `waiting_for_required_input`, this event follows `response.completed` while
     * the response waits for the tool results or approval decisions identified by `required_input`.
     * Copy those stubs, fill their result fields using the ordinary `response.create` input
     * schemas, and submit one continuation per parent with the same `previous_response_id` and
     * WebSocket lane. Use saved results without rerunning tools. The queued steering input is
     * prepended in submission order to the continuation's input. That explicit request retains its
     * own settings.
     *
     * This notification is emitted at most once per steering submission. Multiple submissions for
     * the same parent can report the same required inputs; they do not each require a separate
     * continuation.
     */
    fun responseSteerPending(): Optional<ResponseSteerPendingEvent> =
        Optional.ofNullable(responseSteerPending)

    /**
     * Emitted when steering input is rejected or cannot be committed to a successor response.
     * Returns the original, uncommitted input so the client can carry it into `response.create`
     * when appropriate. Invalid input must be corrected before retrying.
     *
     * Failures after acceptance include the same steering ID. Failures before an ID is allocated
     * omit `steer.id`. A lost connection or missing acknowledgement leaves the outcome unknown; it
     * is not proof that the input was rejected.
     */
    fun responseSteerFailed(): Optional<ResponseSteerFailedEvent> =
        Optional.ofNullable(responseSteerFailed)

    /** Acknowledges buffer creation and reports its expiration time. */
    fun contentPartBufferCreated(): Optional<ResponseContentPartBufferCreatedEvent> =
        Optional.ofNullable(contentPartBufferCreated)

    /** Acknowledges an append and reports the refreshed expiration time. */
    fun contentPartBufferAppended(): Optional<ResponseContentPartBufferAppendedEvent> =
        Optional.ofNullable(contentPartBufferAppended)

    /** Acknowledges deletion of an unused audio buffer. */
    fun contentPartBufferDeleted(): Optional<ResponseContentPartBufferDeletedEvent> =
        Optional.ofNullable(contentPartBufferDeleted)

    /**
     * The WebSocket lane that emitted this event. This field is present when the originating
     * `response.create` event supplied a `stream_id`.
     */
    fun streamId(): Optional<String> {
        val value = _streamId()
        return if (value.isMissing() || value.isNull()) Optional.empty()
        else Optional.of(value.asStringOrThrow())
    }

    fun streamIdOrThrow(): String =
        streamId().orElseThrow { OpenAIInvalidDataException("`stream_id` is missing or null") }

    fun _streamId(): JsonField<String> =
        _json?.asObject()?.getOrNull()?.get("stream_id")
            ?: when {
                responseAudioDelta != null ->
                    responseAudioDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseAudioDone != null ->
                    responseAudioDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseAudioTranscriptDelta != null ->
                    responseAudioTranscriptDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseAudioTranscriptDone != null ->
                    responseAudioTranscriptDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseCodeInterpreterCallCodeDelta != null ->
                    responseCodeInterpreterCallCodeDelta._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCodeInterpreterCallCodeDone != null ->
                    responseCodeInterpreterCallCodeDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCodeInterpreterCallCompleted != null ->
                    responseCodeInterpreterCallCompleted._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCodeInterpreterCallInProgress != null ->
                    responseCodeInterpreterCallInProgress._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCodeInterpreterCallInterpreting != null ->
                    responseCodeInterpreterCallInterpreting._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCompactionCompacting != null ->
                    responseCompactionCompacting._allProperties()["stream_id"] ?: JsonMissing.of()

                responseCompleted != null ->
                    responseCompleted._allProperties()["stream_id"] ?: JsonMissing.of()

                responseContentPartAdded != null ->
                    responseContentPartAdded._allProperties()["stream_id"] ?: JsonMissing.of()

                responseContentPartDone != null ->
                    responseContentPartDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseCreated != null ->
                    responseCreated._allProperties()["stream_id"] ?: JsonMissing.of()

                responseFileSearchCallCompleted != null ->
                    responseFileSearchCallCompleted._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseFileSearchCallInProgress != null ->
                    responseFileSearchCallInProgress._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseFileSearchCallSearching != null ->
                    responseFileSearchCallSearching._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseFunctionCallArgumentsDelta != null ->
                    responseFunctionCallArgumentsDelta._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseFunctionCallArgumentsDone != null ->
                    responseFunctionCallArgumentsDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseShellCallCommandAdded != null ->
                    responseShellCallCommandAdded._allProperties()["stream_id"] ?: JsonMissing.of()

                responseShellCallCommandDelta != null ->
                    responseShellCallCommandDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseShellCallCommandDone != null ->
                    responseShellCallCommandDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseShellCallOutputContentDelta != null ->
                    responseShellCallOutputContentDelta._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseShellCallOutputContentDone != null ->
                    responseShellCallOutputContentDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseInProgress != null ->
                    responseInProgress._allProperties()["stream_id"] ?: JsonMissing.of()

                responseFailed != null ->
                    responseFailed._allProperties()["stream_id"] ?: JsonMissing.of()

                responseIncomplete != null ->
                    responseIncomplete._allProperties()["stream_id"] ?: JsonMissing.of()

                responseOutputItemAdded != null ->
                    responseOutputItemAdded._allProperties()["stream_id"] ?: JsonMissing.of()

                responseOutputItemDone != null ->
                    responseOutputItemDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseReasoningSummaryPartAdded != null ->
                    responseReasoningSummaryPartAdded._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseReasoningSummaryPartDone != null ->
                    responseReasoningSummaryPartDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseReasoningSummaryTextDelta != null ->
                    responseReasoningSummaryTextDelta._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseReasoningSummaryTextDone != null ->
                    responseReasoningSummaryTextDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseReasoningTextDelta != null ->
                    responseReasoningTextDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseReasoningTextDone != null ->
                    responseReasoningTextDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseRefusalDelta != null ->
                    responseRefusalDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseRefusalDone != null ->
                    responseRefusalDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseOutputTextDelta != null ->
                    responseOutputTextDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseOutputTextDone != null ->
                    responseOutputTextDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseWebSearchCallCompleted != null ->
                    responseWebSearchCallCompleted._allProperties()["stream_id"] ?: JsonMissing.of()

                responseWebSearchCallInProgress != null ->
                    responseWebSearchCallInProgress._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseWebSearchCallSearching != null ->
                    responseWebSearchCallSearching._allProperties()["stream_id"] ?: JsonMissing.of()

                responseImageGenerationCallCompleted != null ->
                    responseImageGenerationCallCompleted._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseImageGenerationCallGenerating != null ->
                    responseImageGenerationCallGenerating._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseImageGenerationCallInProgress != null ->
                    responseImageGenerationCallInProgress._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseImageGenerationCallPartialImage != null ->
                    responseImageGenerationCallPartialImage._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseMcpCallArgumentsDelta != null ->
                    responseMcpCallArgumentsDelta._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpCallArgumentsDone != null ->
                    responseMcpCallArgumentsDone._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpCallCompleted != null ->
                    responseMcpCallCompleted._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpCallFailed != null ->
                    responseMcpCallFailed._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpCallInProgress != null ->
                    responseMcpCallInProgress._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpListToolsCompleted != null ->
                    responseMcpListToolsCompleted._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpListToolsFailed != null ->
                    responseMcpListToolsFailed._allProperties()["stream_id"] ?: JsonMissing.of()

                responseMcpListToolsInProgress != null ->
                    responseMcpListToolsInProgress._allProperties()["stream_id"] ?: JsonMissing.of()

                responseOutputTextAnnotationAdded != null ->
                    responseOutputTextAnnotationAdded._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseQueued != null ->
                    responseQueued._allProperties()["stream_id"] ?: JsonMissing.of()

                responseCustomToolCallInputDelta != null ->
                    responseCustomToolCallInputDelta._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                responseCustomToolCallInputDone != null ->
                    responseCustomToolCallInputDone._allProperties()["stream_id"]
                        ?: JsonMissing.of()

                error != null -> error._streamId()

                responseSteerAccepted != null -> responseSteerAccepted._streamId()

                responseSteerPending != null -> responseSteerPending._streamId()

                responseSteerFailed != null -> responseSteerFailed._streamId()

                contentPartBufferCreated != null -> contentPartBufferCreated._streamId()

                contentPartBufferAppended != null -> contentPartBufferAppended._streamId()

                contentPartBufferDeleted != null -> contentPartBufferDeleted._streamId()

                else -> JsonMissing.of()
            }

    fun isResponseAudioDelta(): Boolean = responseAudioDelta != null

    fun isResponseAudioDone(): Boolean = responseAudioDone != null

    fun isResponseAudioTranscriptDelta(): Boolean = responseAudioTranscriptDelta != null

    fun isResponseAudioTranscriptDone(): Boolean = responseAudioTranscriptDone != null

    fun isResponseCodeInterpreterCallCodeDelta(): Boolean =
        responseCodeInterpreterCallCodeDelta != null

    fun isResponseCodeInterpreterCallCodeDone(): Boolean =
        responseCodeInterpreterCallCodeDone != null

    fun isResponseCodeInterpreterCallCompleted(): Boolean =
        responseCodeInterpreterCallCompleted != null

    fun isResponseCodeInterpreterCallInProgress(): Boolean =
        responseCodeInterpreterCallInProgress != null

    fun isResponseCodeInterpreterCallInterpreting(): Boolean =
        responseCodeInterpreterCallInterpreting != null

    fun isResponseCompactionCompacting(): Boolean = responseCompactionCompacting != null

    fun isResponseCompleted(): Boolean = responseCompleted != null

    fun isResponseContentPartAdded(): Boolean = responseContentPartAdded != null

    fun isResponseContentPartDone(): Boolean = responseContentPartDone != null

    fun isResponseCreated(): Boolean = responseCreated != null

    fun isResponseFileSearchCallCompleted(): Boolean = responseFileSearchCallCompleted != null

    fun isResponseFileSearchCallInProgress(): Boolean = responseFileSearchCallInProgress != null

    fun isResponseFileSearchCallSearching(): Boolean = responseFileSearchCallSearching != null

    fun isResponseFunctionCallArgumentsDelta(): Boolean = responseFunctionCallArgumentsDelta != null

    fun isResponseFunctionCallArgumentsDone(): Boolean = responseFunctionCallArgumentsDone != null

    fun isResponseShellCallCommandAdded(): Boolean = responseShellCallCommandAdded != null

    fun isResponseShellCallCommandDelta(): Boolean = responseShellCallCommandDelta != null

    fun isResponseShellCallCommandDone(): Boolean = responseShellCallCommandDone != null

    fun isResponseShellCallOutputContentDelta(): Boolean =
        responseShellCallOutputContentDelta != null

    fun isResponseShellCallOutputContentDone(): Boolean = responseShellCallOutputContentDone != null

    fun isResponseInProgress(): Boolean = responseInProgress != null

    fun isResponseFailed(): Boolean = responseFailed != null

    fun isResponseIncomplete(): Boolean = responseIncomplete != null

    fun isResponseOutputItemAdded(): Boolean = responseOutputItemAdded != null

    fun isResponseOutputItemDone(): Boolean = responseOutputItemDone != null

    fun isResponseReasoningSummaryPartAdded(): Boolean = responseReasoningSummaryPartAdded != null

    fun isResponseReasoningSummaryPartDone(): Boolean = responseReasoningSummaryPartDone != null

    fun isResponseReasoningSummaryTextDelta(): Boolean = responseReasoningSummaryTextDelta != null

    fun isResponseReasoningSummaryTextDone(): Boolean = responseReasoningSummaryTextDone != null

    fun isResponseReasoningTextDelta(): Boolean = responseReasoningTextDelta != null

    fun isResponseReasoningTextDone(): Boolean = responseReasoningTextDone != null

    fun isResponseRefusalDelta(): Boolean = responseRefusalDelta != null

    fun isResponseRefusalDone(): Boolean = responseRefusalDone != null

    fun isResponseOutputTextDelta(): Boolean = responseOutputTextDelta != null

    fun isResponseOutputTextDone(): Boolean = responseOutputTextDone != null

    fun isResponseWebSearchCallCompleted(): Boolean = responseWebSearchCallCompleted != null

    fun isResponseWebSearchCallInProgress(): Boolean = responseWebSearchCallInProgress != null

    fun isResponseWebSearchCallSearching(): Boolean = responseWebSearchCallSearching != null

    fun isResponseImageGenerationCallCompleted(): Boolean =
        responseImageGenerationCallCompleted != null

    fun isResponseImageGenerationCallGenerating(): Boolean =
        responseImageGenerationCallGenerating != null

    fun isResponseImageGenerationCallInProgress(): Boolean =
        responseImageGenerationCallInProgress != null

    fun isResponseImageGenerationCallPartialImage(): Boolean =
        responseImageGenerationCallPartialImage != null

    fun isResponseMcpCallArgumentsDelta(): Boolean = responseMcpCallArgumentsDelta != null

    fun isResponseMcpCallArgumentsDone(): Boolean = responseMcpCallArgumentsDone != null

    fun isResponseMcpCallCompleted(): Boolean = responseMcpCallCompleted != null

    fun isResponseMcpCallFailed(): Boolean = responseMcpCallFailed != null

    fun isResponseMcpCallInProgress(): Boolean = responseMcpCallInProgress != null

    fun isResponseMcpListToolsCompleted(): Boolean = responseMcpListToolsCompleted != null

    fun isResponseMcpListToolsFailed(): Boolean = responseMcpListToolsFailed != null

    fun isResponseMcpListToolsInProgress(): Boolean = responseMcpListToolsInProgress != null

    fun isResponseOutputTextAnnotationAdded(): Boolean = responseOutputTextAnnotationAdded != null

    fun isResponseQueued(): Boolean = responseQueued != null

    fun isResponseCustomToolCallInputDelta(): Boolean = responseCustomToolCallInputDelta != null

    fun isResponseCustomToolCallInputDone(): Boolean = responseCustomToolCallInputDone != null

    fun isError(): Boolean = error != null

    fun isResponseSteerAccepted(): Boolean = responseSteerAccepted != null

    fun isResponseSteerPending(): Boolean = responseSteerPending != null

    fun isResponseSteerFailed(): Boolean = responseSteerFailed != null

    fun isContentPartBufferCreated(): Boolean = contentPartBufferCreated != null

    fun isContentPartBufferAppended(): Boolean = contentPartBufferAppended != null

    fun isContentPartBufferDeleted(): Boolean = contentPartBufferDeleted != null

    /** Emitted when there is a partial audio response. */
    fun asResponseAudioDelta(): ResponseAudioDeltaEvent =
        responseAudioDelta.getOrThrow("responseAudioDelta")

    /** Emitted when the audio response is complete. */
    fun asResponseAudioDone(): ResponseAudioDoneEvent =
        responseAudioDone.getOrThrow("responseAudioDone")

    /** Emitted when there is a partial transcript of audio. */
    fun asResponseAudioTranscriptDelta(): ResponseAudioTranscriptDeltaEvent =
        responseAudioTranscriptDelta.getOrThrow("responseAudioTranscriptDelta")

    /** Emitted when the full audio transcript is completed. */
    fun asResponseAudioTranscriptDone(): ResponseAudioTranscriptDoneEvent =
        responseAudioTranscriptDone.getOrThrow("responseAudioTranscriptDone")

    /** Emitted when a partial code snippet is streamed by the code interpreter. */
    fun asResponseCodeInterpreterCallCodeDelta(): ResponseCodeInterpreterCallCodeDeltaEvent =
        responseCodeInterpreterCallCodeDelta.getOrThrow("responseCodeInterpreterCallCodeDelta")

    /** Emitted when the code snippet is finalized by the code interpreter. */
    fun asResponseCodeInterpreterCallCodeDone(): ResponseCodeInterpreterCallCodeDoneEvent =
        responseCodeInterpreterCallCodeDone.getOrThrow("responseCodeInterpreterCallCodeDone")

    /** Emitted when the code interpreter call is completed. */
    fun asResponseCodeInterpreterCallCompleted(): ResponseCodeInterpreterCallCompletedEvent =
        responseCodeInterpreterCallCompleted.getOrThrow("responseCodeInterpreterCallCompleted")

    /** Emitted when a code interpreter call is in progress. */
    fun asResponseCodeInterpreterCallInProgress(): ResponseCodeInterpreterCallInProgressEvent =
        responseCodeInterpreterCallInProgress.getOrThrow("responseCodeInterpreterCallInProgress")

    /** Emitted when the code interpreter is actively interpreting the code snippet. */
    fun asResponseCodeInterpreterCallInterpreting(): ResponseCodeInterpreterCallInterpretingEvent =
        responseCodeInterpreterCallInterpreting.getOrThrow(
            "responseCodeInterpreterCallInterpreting"
        )

    /**
     * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
     * content.
     */
    fun asResponseCompactionCompacting(): ResponseCompactionCompactingEvent =
        responseCompactionCompacting.getOrThrow("responseCompactionCompacting")

    /** Emitted when the model response is complete. */
    fun asResponseCompleted(): ResponseCompletedEvent =
        responseCompleted.getOrThrow("responseCompleted")

    /** Emitted when a new content part is added. */
    fun asResponseContentPartAdded(): ResponseContentPartAddedEvent =
        responseContentPartAdded.getOrThrow("responseContentPartAdded")

    /** Emitted when a content part is done. */
    fun asResponseContentPartDone(): ResponseContentPartDoneEvent =
        responseContentPartDone.getOrThrow("responseContentPartDone")

    /** An event that is emitted when a response is created. */
    fun asResponseCreated(): ResponseCreatedEvent = responseCreated.getOrThrow("responseCreated")

    /** Emitted when a file search call is completed (results found). */
    fun asResponseFileSearchCallCompleted(): ResponseFileSearchCallCompletedEvent =
        responseFileSearchCallCompleted.getOrThrow("responseFileSearchCallCompleted")

    /** Emitted when a file search call is initiated. */
    fun asResponseFileSearchCallInProgress(): ResponseFileSearchCallInProgressEvent =
        responseFileSearchCallInProgress.getOrThrow("responseFileSearchCallInProgress")

    /** Emitted when a file search is currently searching. */
    fun asResponseFileSearchCallSearching(): ResponseFileSearchCallSearchingEvent =
        responseFileSearchCallSearching.getOrThrow("responseFileSearchCallSearching")

    /** Emitted when there is a partial function-call arguments delta. */
    fun asResponseFunctionCallArgumentsDelta(): ResponseFunctionCallArgumentsDeltaEvent =
        responseFunctionCallArgumentsDelta.getOrThrow("responseFunctionCallArgumentsDelta")

    /** Emitted when function-call arguments are finalized. */
    fun asResponseFunctionCallArgumentsDone(): ResponseFunctionCallArgumentsDoneEvent =
        responseFunctionCallArgumentsDone.getOrThrow("responseFunctionCallArgumentsDone")

    /** A streaming event that indicated a shell command was added to a tool call. */
    fun asResponseShellCallCommandAdded(): ResponseShellCallCommandAddedEvent =
        responseShellCallCommandAdded.getOrThrow("responseShellCallCommandAdded")

    /** A streaming event that indicated a shell command was incrementally updated. */
    fun asResponseShellCallCommandDelta(): ResponseShellCallCommandDeltaEvent =
        responseShellCallCommandDelta.getOrThrow("responseShellCallCommandDelta")

    /** A streaming event that indicated a shell command was completed. */
    fun asResponseShellCallCommandDone(): ResponseShellCallCommandDoneEvent =
        responseShellCallCommandDone.getOrThrow("responseShellCallCommandDone")

    /** A streaming event that indicated shell call output was incrementally added. */
    fun asResponseShellCallOutputContentDelta(): ResponseShellCallOutputContentDeltaEvent =
        responseShellCallOutputContentDelta.getOrThrow("responseShellCallOutputContentDelta")

    /** A streaming event that indicated shell call output was completed. */
    fun asResponseShellCallOutputContentDone(): ResponseShellCallOutputContentDoneEvent =
        responseShellCallOutputContentDone.getOrThrow("responseShellCallOutputContentDone")

    /** Emitted when the response is in progress. */
    fun asResponseInProgress(): ResponseInProgressEvent =
        responseInProgress.getOrThrow("responseInProgress")

    /** An event that is emitted when a response fails. */
    fun asResponseFailed(): ResponseFailedEvent = responseFailed.getOrThrow("responseFailed")

    /**
     * An event that is emitted when a response finishes as incomplete.
     *
     * Over WebSocket, steering can finish a response with `response.incomplete_details.reason` set
     * to `steered`, followed automatically by a successor `response.created` that commits the
     * queued steering input.
     */
    fun asResponseIncomplete(): ResponseIncompleteEvent =
        responseIncomplete.getOrThrow("responseIncomplete")

    /** Emitted when a new output item is added. */
    fun asResponseOutputItemAdded(): ResponseOutputItemAddedEvent =
        responseOutputItemAdded.getOrThrow("responseOutputItemAdded")

    /** Emitted when an output item is marked done. */
    fun asResponseOutputItemDone(): ResponseOutputItemDoneEvent =
        responseOutputItemDone.getOrThrow("responseOutputItemDone")

    /** Emitted when a new reasoning summary part is added. */
    fun asResponseReasoningSummaryPartAdded(): ResponseReasoningSummaryPartAddedEvent =
        responseReasoningSummaryPartAdded.getOrThrow("responseReasoningSummaryPartAdded")

    /** Emitted when a reasoning summary part is completed. */
    fun asResponseReasoningSummaryPartDone(): ResponseReasoningSummaryPartDoneEvent =
        responseReasoningSummaryPartDone.getOrThrow("responseReasoningSummaryPartDone")

    /** Emitted when a delta is added to a reasoning summary text. */
    fun asResponseReasoningSummaryTextDelta(): ResponseReasoningSummaryTextDeltaEvent =
        responseReasoningSummaryTextDelta.getOrThrow("responseReasoningSummaryTextDelta")

    /** Emitted when a reasoning summary text is completed. */
    fun asResponseReasoningSummaryTextDone(): ResponseReasoningSummaryTextDoneEvent =
        responseReasoningSummaryTextDone.getOrThrow("responseReasoningSummaryTextDone")

    /** Emitted when a delta is added to a reasoning text. */
    fun asResponseReasoningTextDelta(): ResponseReasoningTextDeltaEvent =
        responseReasoningTextDelta.getOrThrow("responseReasoningTextDelta")

    /** Emitted when a reasoning text is completed. */
    fun asResponseReasoningTextDone(): ResponseReasoningTextDoneEvent =
        responseReasoningTextDone.getOrThrow("responseReasoningTextDone")

    /** Emitted when there is a partial refusal text. */
    fun asResponseRefusalDelta(): ResponseRefusalDeltaEvent =
        responseRefusalDelta.getOrThrow("responseRefusalDelta")

    /** Emitted when refusal text is finalized. */
    fun asResponseRefusalDone(): ResponseRefusalDoneEvent =
        responseRefusalDone.getOrThrow("responseRefusalDone")

    /** Emitted when there is an additional text delta. */
    fun asResponseOutputTextDelta(): ResponseTextDeltaEvent =
        responseOutputTextDelta.getOrThrow("responseOutputTextDelta")

    /** Emitted when text content is finalized. */
    fun asResponseOutputTextDone(): ResponseTextDoneEvent =
        responseOutputTextDone.getOrThrow("responseOutputTextDone")

    /** Emitted when a web search call is completed. */
    fun asResponseWebSearchCallCompleted(): ResponseWebSearchCallCompletedEvent =
        responseWebSearchCallCompleted.getOrThrow("responseWebSearchCallCompleted")

    /** Emitted when a web search call is initiated. */
    fun asResponseWebSearchCallInProgress(): ResponseWebSearchCallInProgressEvent =
        responseWebSearchCallInProgress.getOrThrow("responseWebSearchCallInProgress")

    /** Emitted when a web search call is executing. */
    fun asResponseWebSearchCallSearching(): ResponseWebSearchCallSearchingEvent =
        responseWebSearchCallSearching.getOrThrow("responseWebSearchCallSearching")

    /**
     * Emitted when an image generation tool call has completed and the final image is available.
     */
    fun asResponseImageGenerationCallCompleted(): ResponseImageGenCallCompletedEvent =
        responseImageGenerationCallCompleted.getOrThrow("responseImageGenerationCallCompleted")

    /**
     * Emitted when an image generation tool call is actively generating an image (intermediate
     * state).
     */
    fun asResponseImageGenerationCallGenerating(): ResponseImageGenCallGeneratingEvent =
        responseImageGenerationCallGenerating.getOrThrow("responseImageGenerationCallGenerating")

    /** Emitted when an image generation tool call is in progress. */
    fun asResponseImageGenerationCallInProgress(): ResponseImageGenCallInProgressEvent =
        responseImageGenerationCallInProgress.getOrThrow("responseImageGenerationCallInProgress")

    /** Emitted when a partial image is available during image generation streaming. */
    fun asResponseImageGenerationCallPartialImage(): ResponseImageGenCallPartialImageEvent =
        responseImageGenerationCallPartialImage.getOrThrow(
            "responseImageGenerationCallPartialImage"
        )

    /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
    fun asResponseMcpCallArgumentsDelta(): ResponseMcpCallArgumentsDeltaEvent =
        responseMcpCallArgumentsDelta.getOrThrow("responseMcpCallArgumentsDelta")

    /** Emitted when the arguments for an MCP tool call are finalized. */
    fun asResponseMcpCallArgumentsDone(): ResponseMcpCallArgumentsDoneEvent =
        responseMcpCallArgumentsDone.getOrThrow("responseMcpCallArgumentsDone")

    /** Emitted when an MCP tool call has completed successfully. */
    fun asResponseMcpCallCompleted(): ResponseMcpCallCompletedEvent =
        responseMcpCallCompleted.getOrThrow("responseMcpCallCompleted")

    /** Emitted when an MCP tool call has failed. */
    fun asResponseMcpCallFailed(): ResponseMcpCallFailedEvent =
        responseMcpCallFailed.getOrThrow("responseMcpCallFailed")

    /** Emitted when an MCP tool call is in progress. */
    fun asResponseMcpCallInProgress(): ResponseMcpCallInProgressEvent =
        responseMcpCallInProgress.getOrThrow("responseMcpCallInProgress")

    /** Emitted when the list of available MCP tools has been successfully retrieved. */
    fun asResponseMcpListToolsCompleted(): ResponseMcpListToolsCompletedEvent =
        responseMcpListToolsCompleted.getOrThrow("responseMcpListToolsCompleted")

    /** Emitted when the attempt to list available MCP tools has failed. */
    fun asResponseMcpListToolsFailed(): ResponseMcpListToolsFailedEvent =
        responseMcpListToolsFailed.getOrThrow("responseMcpListToolsFailed")

    /** Emitted when the system is in the process of retrieving the list of available MCP tools. */
    fun asResponseMcpListToolsInProgress(): ResponseMcpListToolsInProgressEvent =
        responseMcpListToolsInProgress.getOrThrow("responseMcpListToolsInProgress")

    /** Emitted when an annotation is added to output text content. */
    fun asResponseOutputTextAnnotationAdded(): ResponseOutputTextAnnotationAddedEvent =
        responseOutputTextAnnotationAdded.getOrThrow("responseOutputTextAnnotationAdded")

    /** Emitted when a response is queued and waiting to be processed. */
    fun asResponseQueued(): ResponseQueuedEvent = responseQueued.getOrThrow("responseQueued")

    /** Event representing a delta (partial update) to the input of a custom tool call. */
    fun asResponseCustomToolCallInputDelta(): ResponseCustomToolCallInputDeltaEvent =
        responseCustomToolCallInputDelta.getOrThrow("responseCustomToolCallInputDelta")

    /** Event indicating that input for a custom tool call is complete. */
    fun asResponseCustomToolCallInputDone(): ResponseCustomToolCallInputDoneEvent =
        responseCustomToolCallInputDone.getOrThrow("responseCustomToolCallInputDone")

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    fun asError(): ResponseWsError = error.getOrThrow("error")

    /**
     * Emitted when steering input has been validated and queued. Acceptance means the server owns
     * the input, not that it has been applied. The successor's `response.created` event is the
     * commit point. If accepted input cannot be committed, `response.steer.failed` returns it with
     * the same steering ID.
     *
     * When the response stops for client-owned tool output or approval, the input remains queued
     * and `response.steer.pending` is emitted after `response.completed`. Fill the pending event's
     * `required_input` stubs with saved results and send one matching explicit `response.create`
     * per parent. Do not resend accepted input while it is still queued.
     */
    fun asResponseSteerAccepted(): ResponseSteerAcceptedEvent =
        responseSteerAccepted.getOrThrow("responseSteerAccepted")

    /**
     * Emitted when accepted steering input remains queued after the target response completes. The
     * server still owns the input. Do not resend it. The successor's `response.created` event is
     * the commit point.
     *
     * When `reason` is `waiting_for_required_input`, this event follows `response.completed` while
     * the response waits for the tool results or approval decisions identified by `required_input`.
     * Copy those stubs, fill their result fields using the ordinary `response.create` input
     * schemas, and submit one continuation per parent with the same `previous_response_id` and
     * WebSocket lane. Use saved results without rerunning tools. The queued steering input is
     * prepended in submission order to the continuation's input. That explicit request retains its
     * own settings.
     *
     * This notification is emitted at most once per steering submission. Multiple submissions for
     * the same parent can report the same required inputs; they do not each require a separate
     * continuation.
     */
    fun asResponseSteerPending(): ResponseSteerPendingEvent =
        responseSteerPending.getOrThrow("responseSteerPending")

    /**
     * Emitted when steering input is rejected or cannot be committed to a successor response.
     * Returns the original, uncommitted input so the client can carry it into `response.create`
     * when appropriate. Invalid input must be corrected before retrying.
     *
     * Failures after acceptance include the same steering ID. Failures before an ID is allocated
     * omit `steer.id`. A lost connection or missing acknowledgement leaves the outcome unknown; it
     * is not proof that the input was rejected.
     */
    fun asResponseSteerFailed(): ResponseSteerFailedEvent =
        responseSteerFailed.getOrThrow("responseSteerFailed")

    /** Acknowledges buffer creation and reports its expiration time. */
    fun asContentPartBufferCreated(): ResponseContentPartBufferCreatedEvent =
        contentPartBufferCreated.getOrThrow("contentPartBufferCreated")

    /** Acknowledges an append and reports the refreshed expiration time. */
    fun asContentPartBufferAppended(): ResponseContentPartBufferAppendedEvent =
        contentPartBufferAppended.getOrThrow("contentPartBufferAppended")

    /** Acknowledges deletion of an unused audio buffer. */
    fun asContentPartBufferDeleted(): ResponseContentPartBufferDeletedEvent =
        contentPartBufferDeleted.getOrThrow("contentPartBufferDeleted")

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
     * Optional<String> result = responsesServerEvent.accept(new ResponsesServerEvent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitResponseAudioDelta(ResponseAudioDeltaEvent responseAudioDelta) {
     *         return Optional.of(responseAudioDelta.toString());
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
            responseAudioDelta != null -> visitor.visitResponseAudioDelta(responseAudioDelta)
            responseAudioDone != null -> visitor.visitResponseAudioDone(responseAudioDone)
            responseAudioTranscriptDelta != null ->
                visitor.visitResponseAudioTranscriptDelta(responseAudioTranscriptDelta)
            responseAudioTranscriptDone != null ->
                visitor.visitResponseAudioTranscriptDone(responseAudioTranscriptDone)
            responseCodeInterpreterCallCodeDelta != null ->
                visitor.visitResponseCodeInterpreterCallCodeDelta(
                    responseCodeInterpreterCallCodeDelta
                )
            responseCodeInterpreterCallCodeDone != null ->
                visitor.visitResponseCodeInterpreterCallCodeDone(
                    responseCodeInterpreterCallCodeDone
                )
            responseCodeInterpreterCallCompleted != null ->
                visitor.visitResponseCodeInterpreterCallCompleted(
                    responseCodeInterpreterCallCompleted
                )
            responseCodeInterpreterCallInProgress != null ->
                visitor.visitResponseCodeInterpreterCallInProgress(
                    responseCodeInterpreterCallInProgress
                )
            responseCodeInterpreterCallInterpreting != null ->
                visitor.visitResponseCodeInterpreterCallInterpreting(
                    responseCodeInterpreterCallInterpreting
                )
            responseCompactionCompacting != null ->
                visitor.visitResponseCompactionCompacting(responseCompactionCompacting)
            responseCompleted != null -> visitor.visitResponseCompleted(responseCompleted)
            responseContentPartAdded != null ->
                visitor.visitResponseContentPartAdded(responseContentPartAdded)
            responseContentPartDone != null ->
                visitor.visitResponseContentPartDone(responseContentPartDone)
            responseCreated != null -> visitor.visitResponseCreated(responseCreated)
            responseFileSearchCallCompleted != null ->
                visitor.visitResponseFileSearchCallCompleted(responseFileSearchCallCompleted)
            responseFileSearchCallInProgress != null ->
                visitor.visitResponseFileSearchCallInProgress(responseFileSearchCallInProgress)
            responseFileSearchCallSearching != null ->
                visitor.visitResponseFileSearchCallSearching(responseFileSearchCallSearching)
            responseFunctionCallArgumentsDelta != null ->
                visitor.visitResponseFunctionCallArgumentsDelta(responseFunctionCallArgumentsDelta)
            responseFunctionCallArgumentsDone != null ->
                visitor.visitResponseFunctionCallArgumentsDone(responseFunctionCallArgumentsDone)
            responseShellCallCommandAdded != null ->
                visitor.visitResponseShellCallCommandAdded(responseShellCallCommandAdded)
            responseShellCallCommandDelta != null ->
                visitor.visitResponseShellCallCommandDelta(responseShellCallCommandDelta)
            responseShellCallCommandDone != null ->
                visitor.visitResponseShellCallCommandDone(responseShellCallCommandDone)
            responseShellCallOutputContentDelta != null ->
                visitor.visitResponseShellCallOutputContentDelta(
                    responseShellCallOutputContentDelta
                )
            responseShellCallOutputContentDone != null ->
                visitor.visitResponseShellCallOutputContentDone(responseShellCallOutputContentDone)
            responseInProgress != null -> visitor.visitResponseInProgress(responseInProgress)
            responseFailed != null -> visitor.visitResponseFailed(responseFailed)
            responseIncomplete != null -> visitor.visitResponseIncomplete(responseIncomplete)
            responseOutputItemAdded != null ->
                visitor.visitResponseOutputItemAdded(responseOutputItemAdded)
            responseOutputItemDone != null ->
                visitor.visitResponseOutputItemDone(responseOutputItemDone)
            responseReasoningSummaryPartAdded != null ->
                visitor.visitResponseReasoningSummaryPartAdded(responseReasoningSummaryPartAdded)
            responseReasoningSummaryPartDone != null ->
                visitor.visitResponseReasoningSummaryPartDone(responseReasoningSummaryPartDone)
            responseReasoningSummaryTextDelta != null ->
                visitor.visitResponseReasoningSummaryTextDelta(responseReasoningSummaryTextDelta)
            responseReasoningSummaryTextDone != null ->
                visitor.visitResponseReasoningSummaryTextDone(responseReasoningSummaryTextDone)
            responseReasoningTextDelta != null ->
                visitor.visitResponseReasoningTextDelta(responseReasoningTextDelta)
            responseReasoningTextDone != null ->
                visitor.visitResponseReasoningTextDone(responseReasoningTextDone)
            responseRefusalDelta != null -> visitor.visitResponseRefusalDelta(responseRefusalDelta)
            responseRefusalDone != null -> visitor.visitResponseRefusalDone(responseRefusalDone)
            responseOutputTextDelta != null ->
                visitor.visitResponseOutputTextDelta(responseOutputTextDelta)
            responseOutputTextDone != null ->
                visitor.visitResponseOutputTextDone(responseOutputTextDone)
            responseWebSearchCallCompleted != null ->
                visitor.visitResponseWebSearchCallCompleted(responseWebSearchCallCompleted)
            responseWebSearchCallInProgress != null ->
                visitor.visitResponseWebSearchCallInProgress(responseWebSearchCallInProgress)
            responseWebSearchCallSearching != null ->
                visitor.visitResponseWebSearchCallSearching(responseWebSearchCallSearching)
            responseImageGenerationCallCompleted != null ->
                visitor.visitResponseImageGenerationCallCompleted(
                    responseImageGenerationCallCompleted
                )
            responseImageGenerationCallGenerating != null ->
                visitor.visitResponseImageGenerationCallGenerating(
                    responseImageGenerationCallGenerating
                )
            responseImageGenerationCallInProgress != null ->
                visitor.visitResponseImageGenerationCallInProgress(
                    responseImageGenerationCallInProgress
                )
            responseImageGenerationCallPartialImage != null ->
                visitor.visitResponseImageGenerationCallPartialImage(
                    responseImageGenerationCallPartialImage
                )
            responseMcpCallArgumentsDelta != null ->
                visitor.visitResponseMcpCallArgumentsDelta(responseMcpCallArgumentsDelta)
            responseMcpCallArgumentsDone != null ->
                visitor.visitResponseMcpCallArgumentsDone(responseMcpCallArgumentsDone)
            responseMcpCallCompleted != null ->
                visitor.visitResponseMcpCallCompleted(responseMcpCallCompleted)
            responseMcpCallFailed != null ->
                visitor.visitResponseMcpCallFailed(responseMcpCallFailed)
            responseMcpCallInProgress != null ->
                visitor.visitResponseMcpCallInProgress(responseMcpCallInProgress)
            responseMcpListToolsCompleted != null ->
                visitor.visitResponseMcpListToolsCompleted(responseMcpListToolsCompleted)
            responseMcpListToolsFailed != null ->
                visitor.visitResponseMcpListToolsFailed(responseMcpListToolsFailed)
            responseMcpListToolsInProgress != null ->
                visitor.visitResponseMcpListToolsInProgress(responseMcpListToolsInProgress)
            responseOutputTextAnnotationAdded != null ->
                visitor.visitResponseOutputTextAnnotationAdded(responseOutputTextAnnotationAdded)
            responseQueued != null -> visitor.visitResponseQueued(responseQueued)
            responseCustomToolCallInputDelta != null ->
                visitor.visitResponseCustomToolCallInputDelta(responseCustomToolCallInputDelta)
            responseCustomToolCallInputDone != null ->
                visitor.visitResponseCustomToolCallInputDone(responseCustomToolCallInputDone)
            error != null -> visitor.visitError(error)
            responseSteerAccepted != null ->
                visitor.visitResponseSteerAccepted(responseSteerAccepted)
            responseSteerPending != null -> visitor.visitResponseSteerPending(responseSteerPending)
            responseSteerFailed != null -> visitor.visitResponseSteerFailed(responseSteerFailed)
            contentPartBufferCreated != null ->
                visitor.visitContentPartBufferCreated(contentPartBufferCreated)
            contentPartBufferAppended != null ->
                visitor.visitContentPartBufferAppended(contentPartBufferAppended)
            contentPartBufferDeleted != null ->
                visitor.visitContentPartBufferDeleted(contentPartBufferDeleted)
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
    fun validate(): ResponsesServerEvent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitResponseAudioDelta(responseAudioDelta: ResponseAudioDeltaEvent) {
                    responseAudioDelta.validate()
                }

                override fun visitResponseAudioDone(responseAudioDone: ResponseAudioDoneEvent) {
                    responseAudioDone.validate()
                }

                override fun visitResponseAudioTranscriptDelta(
                    responseAudioTranscriptDelta: ResponseAudioTranscriptDeltaEvent
                ) {
                    responseAudioTranscriptDelta.validate()
                }

                override fun visitResponseAudioTranscriptDone(
                    responseAudioTranscriptDone: ResponseAudioTranscriptDoneEvent
                ) {
                    responseAudioTranscriptDone.validate()
                }

                override fun visitResponseCodeInterpreterCallCodeDelta(
                    responseCodeInterpreterCallCodeDelta: ResponseCodeInterpreterCallCodeDeltaEvent
                ) {
                    responseCodeInterpreterCallCodeDelta.validate()
                }

                override fun visitResponseCodeInterpreterCallCodeDone(
                    responseCodeInterpreterCallCodeDone: ResponseCodeInterpreterCallCodeDoneEvent
                ) {
                    responseCodeInterpreterCallCodeDone.validate()
                }

                override fun visitResponseCodeInterpreterCallCompleted(
                    responseCodeInterpreterCallCompleted: ResponseCodeInterpreterCallCompletedEvent
                ) {
                    responseCodeInterpreterCallCompleted.validate()
                }

                override fun visitResponseCodeInterpreterCallInProgress(
                    responseCodeInterpreterCallInProgress:
                        ResponseCodeInterpreterCallInProgressEvent
                ) {
                    responseCodeInterpreterCallInProgress.validate()
                }

                override fun visitResponseCodeInterpreterCallInterpreting(
                    responseCodeInterpreterCallInterpreting:
                        ResponseCodeInterpreterCallInterpretingEvent
                ) {
                    responseCodeInterpreterCallInterpreting.validate()
                }

                override fun visitResponseCompactionCompacting(
                    responseCompactionCompacting: ResponseCompactionCompactingEvent
                ) {
                    responseCompactionCompacting.validate()
                }

                override fun visitResponseCompleted(responseCompleted: ResponseCompletedEvent) {
                    responseCompleted.validate()
                }

                override fun visitResponseContentPartAdded(
                    responseContentPartAdded: ResponseContentPartAddedEvent
                ) {
                    responseContentPartAdded.validate()
                }

                override fun visitResponseContentPartDone(
                    responseContentPartDone: ResponseContentPartDoneEvent
                ) {
                    responseContentPartDone.validate()
                }

                override fun visitResponseCreated(responseCreated: ResponseCreatedEvent) {
                    responseCreated.validate()
                }

                override fun visitResponseFileSearchCallCompleted(
                    responseFileSearchCallCompleted: ResponseFileSearchCallCompletedEvent
                ) {
                    responseFileSearchCallCompleted.validate()
                }

                override fun visitResponseFileSearchCallInProgress(
                    responseFileSearchCallInProgress: ResponseFileSearchCallInProgressEvent
                ) {
                    responseFileSearchCallInProgress.validate()
                }

                override fun visitResponseFileSearchCallSearching(
                    responseFileSearchCallSearching: ResponseFileSearchCallSearchingEvent
                ) {
                    responseFileSearchCallSearching.validate()
                }

                override fun visitResponseFunctionCallArgumentsDelta(
                    responseFunctionCallArgumentsDelta: ResponseFunctionCallArgumentsDeltaEvent
                ) {
                    responseFunctionCallArgumentsDelta.validate()
                }

                override fun visitResponseFunctionCallArgumentsDone(
                    responseFunctionCallArgumentsDone: ResponseFunctionCallArgumentsDoneEvent
                ) {
                    responseFunctionCallArgumentsDone.validate()
                }

                override fun visitResponseShellCallCommandAdded(
                    responseShellCallCommandAdded: ResponseShellCallCommandAddedEvent
                ) {
                    responseShellCallCommandAdded.validate()
                }

                override fun visitResponseShellCallCommandDelta(
                    responseShellCallCommandDelta: ResponseShellCallCommandDeltaEvent
                ) {
                    responseShellCallCommandDelta.validate()
                }

                override fun visitResponseShellCallCommandDone(
                    responseShellCallCommandDone: ResponseShellCallCommandDoneEvent
                ) {
                    responseShellCallCommandDone.validate()
                }

                override fun visitResponseShellCallOutputContentDelta(
                    responseShellCallOutputContentDelta: ResponseShellCallOutputContentDeltaEvent
                ) {
                    responseShellCallOutputContentDelta.validate()
                }

                override fun visitResponseShellCallOutputContentDone(
                    responseShellCallOutputContentDone: ResponseShellCallOutputContentDoneEvent
                ) {
                    responseShellCallOutputContentDone.validate()
                }

                override fun visitResponseInProgress(responseInProgress: ResponseInProgressEvent) {
                    responseInProgress.validate()
                }

                override fun visitResponseFailed(responseFailed: ResponseFailedEvent) {
                    responseFailed.validate()
                }

                override fun visitResponseIncomplete(responseIncomplete: ResponseIncompleteEvent) {
                    responseIncomplete.validate()
                }

                override fun visitResponseOutputItemAdded(
                    responseOutputItemAdded: ResponseOutputItemAddedEvent
                ) {
                    responseOutputItemAdded.validate()
                }

                override fun visitResponseOutputItemDone(
                    responseOutputItemDone: ResponseOutputItemDoneEvent
                ) {
                    responseOutputItemDone.validate()
                }

                override fun visitResponseReasoningSummaryPartAdded(
                    responseReasoningSummaryPartAdded: ResponseReasoningSummaryPartAddedEvent
                ) {
                    responseReasoningSummaryPartAdded.validate()
                }

                override fun visitResponseReasoningSummaryPartDone(
                    responseReasoningSummaryPartDone: ResponseReasoningSummaryPartDoneEvent
                ) {
                    responseReasoningSummaryPartDone.validate()
                }

                override fun visitResponseReasoningSummaryTextDelta(
                    responseReasoningSummaryTextDelta: ResponseReasoningSummaryTextDeltaEvent
                ) {
                    responseReasoningSummaryTextDelta.validate()
                }

                override fun visitResponseReasoningSummaryTextDone(
                    responseReasoningSummaryTextDone: ResponseReasoningSummaryTextDoneEvent
                ) {
                    responseReasoningSummaryTextDone.validate()
                }

                override fun visitResponseReasoningTextDelta(
                    responseReasoningTextDelta: ResponseReasoningTextDeltaEvent
                ) {
                    responseReasoningTextDelta.validate()
                }

                override fun visitResponseReasoningTextDone(
                    responseReasoningTextDone: ResponseReasoningTextDoneEvent
                ) {
                    responseReasoningTextDone.validate()
                }

                override fun visitResponseRefusalDelta(
                    responseRefusalDelta: ResponseRefusalDeltaEvent
                ) {
                    responseRefusalDelta.validate()
                }

                override fun visitResponseRefusalDone(
                    responseRefusalDone: ResponseRefusalDoneEvent
                ) {
                    responseRefusalDone.validate()
                }

                override fun visitResponseOutputTextDelta(
                    responseOutputTextDelta: ResponseTextDeltaEvent
                ) {
                    responseOutputTextDelta.validate()
                }

                override fun visitResponseOutputTextDone(
                    responseOutputTextDone: ResponseTextDoneEvent
                ) {
                    responseOutputTextDone.validate()
                }

                override fun visitResponseWebSearchCallCompleted(
                    responseWebSearchCallCompleted: ResponseWebSearchCallCompletedEvent
                ) {
                    responseWebSearchCallCompleted.validate()
                }

                override fun visitResponseWebSearchCallInProgress(
                    responseWebSearchCallInProgress: ResponseWebSearchCallInProgressEvent
                ) {
                    responseWebSearchCallInProgress.validate()
                }

                override fun visitResponseWebSearchCallSearching(
                    responseWebSearchCallSearching: ResponseWebSearchCallSearchingEvent
                ) {
                    responseWebSearchCallSearching.validate()
                }

                override fun visitResponseImageGenerationCallCompleted(
                    responseImageGenerationCallCompleted: ResponseImageGenCallCompletedEvent
                ) {
                    responseImageGenerationCallCompleted.validate()
                }

                override fun visitResponseImageGenerationCallGenerating(
                    responseImageGenerationCallGenerating: ResponseImageGenCallGeneratingEvent
                ) {
                    responseImageGenerationCallGenerating.validate()
                }

                override fun visitResponseImageGenerationCallInProgress(
                    responseImageGenerationCallInProgress: ResponseImageGenCallInProgressEvent
                ) {
                    responseImageGenerationCallInProgress.validate()
                }

                override fun visitResponseImageGenerationCallPartialImage(
                    responseImageGenerationCallPartialImage: ResponseImageGenCallPartialImageEvent
                ) {
                    responseImageGenerationCallPartialImage.validate()
                }

                override fun visitResponseMcpCallArgumentsDelta(
                    responseMcpCallArgumentsDelta: ResponseMcpCallArgumentsDeltaEvent
                ) {
                    responseMcpCallArgumentsDelta.validate()
                }

                override fun visitResponseMcpCallArgumentsDone(
                    responseMcpCallArgumentsDone: ResponseMcpCallArgumentsDoneEvent
                ) {
                    responseMcpCallArgumentsDone.validate()
                }

                override fun visitResponseMcpCallCompleted(
                    responseMcpCallCompleted: ResponseMcpCallCompletedEvent
                ) {
                    responseMcpCallCompleted.validate()
                }

                override fun visitResponseMcpCallFailed(
                    responseMcpCallFailed: ResponseMcpCallFailedEvent
                ) {
                    responseMcpCallFailed.validate()
                }

                override fun visitResponseMcpCallInProgress(
                    responseMcpCallInProgress: ResponseMcpCallInProgressEvent
                ) {
                    responseMcpCallInProgress.validate()
                }

                override fun visitResponseMcpListToolsCompleted(
                    responseMcpListToolsCompleted: ResponseMcpListToolsCompletedEvent
                ) {
                    responseMcpListToolsCompleted.validate()
                }

                override fun visitResponseMcpListToolsFailed(
                    responseMcpListToolsFailed: ResponseMcpListToolsFailedEvent
                ) {
                    responseMcpListToolsFailed.validate()
                }

                override fun visitResponseMcpListToolsInProgress(
                    responseMcpListToolsInProgress: ResponseMcpListToolsInProgressEvent
                ) {
                    responseMcpListToolsInProgress.validate()
                }

                override fun visitResponseOutputTextAnnotationAdded(
                    responseOutputTextAnnotationAdded: ResponseOutputTextAnnotationAddedEvent
                ) {
                    responseOutputTextAnnotationAdded.validate()
                }

                override fun visitResponseQueued(responseQueued: ResponseQueuedEvent) {
                    responseQueued.validate()
                }

                override fun visitResponseCustomToolCallInputDelta(
                    responseCustomToolCallInputDelta: ResponseCustomToolCallInputDeltaEvent
                ) {
                    responseCustomToolCallInputDelta.validate()
                }

                override fun visitResponseCustomToolCallInputDone(
                    responseCustomToolCallInputDone: ResponseCustomToolCallInputDoneEvent
                ) {
                    responseCustomToolCallInputDone.validate()
                }

                override fun visitError(error: ResponseWsError) {
                    error.validate()
                }

                override fun visitResponseSteerAccepted(
                    responseSteerAccepted: ResponseSteerAcceptedEvent
                ) {
                    responseSteerAccepted.validate()
                }

                override fun visitResponseSteerPending(
                    responseSteerPending: ResponseSteerPendingEvent
                ) {
                    responseSteerPending.validate()
                }

                override fun visitResponseSteerFailed(
                    responseSteerFailed: ResponseSteerFailedEvent
                ) {
                    responseSteerFailed.validate()
                }

                override fun visitContentPartBufferCreated(
                    contentPartBufferCreated: ResponseContentPartBufferCreatedEvent
                ) {
                    contentPartBufferCreated.validate()
                }

                override fun visitContentPartBufferAppended(
                    contentPartBufferAppended: ResponseContentPartBufferAppendedEvent
                ) {
                    contentPartBufferAppended.validate()
                }

                override fun visitContentPartBufferDeleted(
                    contentPartBufferDeleted: ResponseContentPartBufferDeletedEvent
                ) {
                    contentPartBufferDeleted.validate()
                }
            }
        )
        streamId()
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
        accept(
            object : Visitor<Int> {
                override fun visitResponseAudioDelta(responseAudioDelta: ResponseAudioDeltaEvent) =
                    responseAudioDelta.validity()

                override fun visitResponseAudioDone(responseAudioDone: ResponseAudioDoneEvent) =
                    responseAudioDone.validity()

                override fun visitResponseAudioTranscriptDelta(
                    responseAudioTranscriptDelta: ResponseAudioTranscriptDeltaEvent
                ) = responseAudioTranscriptDelta.validity()

                override fun visitResponseAudioTranscriptDone(
                    responseAudioTranscriptDone: ResponseAudioTranscriptDoneEvent
                ) = responseAudioTranscriptDone.validity()

                override fun visitResponseCodeInterpreterCallCodeDelta(
                    responseCodeInterpreterCallCodeDelta: ResponseCodeInterpreterCallCodeDeltaEvent
                ) = responseCodeInterpreterCallCodeDelta.validity()

                override fun visitResponseCodeInterpreterCallCodeDone(
                    responseCodeInterpreterCallCodeDone: ResponseCodeInterpreterCallCodeDoneEvent
                ) = responseCodeInterpreterCallCodeDone.validity()

                override fun visitResponseCodeInterpreterCallCompleted(
                    responseCodeInterpreterCallCompleted: ResponseCodeInterpreterCallCompletedEvent
                ) = responseCodeInterpreterCallCompleted.validity()

                override fun visitResponseCodeInterpreterCallInProgress(
                    responseCodeInterpreterCallInProgress:
                        ResponseCodeInterpreterCallInProgressEvent
                ) = responseCodeInterpreterCallInProgress.validity()

                override fun visitResponseCodeInterpreterCallInterpreting(
                    responseCodeInterpreterCallInterpreting:
                        ResponseCodeInterpreterCallInterpretingEvent
                ) = responseCodeInterpreterCallInterpreting.validity()

                override fun visitResponseCompactionCompacting(
                    responseCompactionCompacting: ResponseCompactionCompactingEvent
                ) = responseCompactionCompacting.validity()

                override fun visitResponseCompleted(responseCompleted: ResponseCompletedEvent) =
                    responseCompleted.validity()

                override fun visitResponseContentPartAdded(
                    responseContentPartAdded: ResponseContentPartAddedEvent
                ) = responseContentPartAdded.validity()

                override fun visitResponseContentPartDone(
                    responseContentPartDone: ResponseContentPartDoneEvent
                ) = responseContentPartDone.validity()

                override fun visitResponseCreated(responseCreated: ResponseCreatedEvent) =
                    responseCreated.validity()

                override fun visitResponseFileSearchCallCompleted(
                    responseFileSearchCallCompleted: ResponseFileSearchCallCompletedEvent
                ) = responseFileSearchCallCompleted.validity()

                override fun visitResponseFileSearchCallInProgress(
                    responseFileSearchCallInProgress: ResponseFileSearchCallInProgressEvent
                ) = responseFileSearchCallInProgress.validity()

                override fun visitResponseFileSearchCallSearching(
                    responseFileSearchCallSearching: ResponseFileSearchCallSearchingEvent
                ) = responseFileSearchCallSearching.validity()

                override fun visitResponseFunctionCallArgumentsDelta(
                    responseFunctionCallArgumentsDelta: ResponseFunctionCallArgumentsDeltaEvent
                ) = responseFunctionCallArgumentsDelta.validity()

                override fun visitResponseFunctionCallArgumentsDone(
                    responseFunctionCallArgumentsDone: ResponseFunctionCallArgumentsDoneEvent
                ) = responseFunctionCallArgumentsDone.validity()

                override fun visitResponseShellCallCommandAdded(
                    responseShellCallCommandAdded: ResponseShellCallCommandAddedEvent
                ) = responseShellCallCommandAdded.validity()

                override fun visitResponseShellCallCommandDelta(
                    responseShellCallCommandDelta: ResponseShellCallCommandDeltaEvent
                ) = responseShellCallCommandDelta.validity()

                override fun visitResponseShellCallCommandDone(
                    responseShellCallCommandDone: ResponseShellCallCommandDoneEvent
                ) = responseShellCallCommandDone.validity()

                override fun visitResponseShellCallOutputContentDelta(
                    responseShellCallOutputContentDelta: ResponseShellCallOutputContentDeltaEvent
                ) = responseShellCallOutputContentDelta.validity()

                override fun visitResponseShellCallOutputContentDone(
                    responseShellCallOutputContentDone: ResponseShellCallOutputContentDoneEvent
                ) = responseShellCallOutputContentDone.validity()

                override fun visitResponseInProgress(responseInProgress: ResponseInProgressEvent) =
                    responseInProgress.validity()

                override fun visitResponseFailed(responseFailed: ResponseFailedEvent) =
                    responseFailed.validity()

                override fun visitResponseIncomplete(responseIncomplete: ResponseIncompleteEvent) =
                    responseIncomplete.validity()

                override fun visitResponseOutputItemAdded(
                    responseOutputItemAdded: ResponseOutputItemAddedEvent
                ) = responseOutputItemAdded.validity()

                override fun visitResponseOutputItemDone(
                    responseOutputItemDone: ResponseOutputItemDoneEvent
                ) = responseOutputItemDone.validity()

                override fun visitResponseReasoningSummaryPartAdded(
                    responseReasoningSummaryPartAdded: ResponseReasoningSummaryPartAddedEvent
                ) = responseReasoningSummaryPartAdded.validity()

                override fun visitResponseReasoningSummaryPartDone(
                    responseReasoningSummaryPartDone: ResponseReasoningSummaryPartDoneEvent
                ) = responseReasoningSummaryPartDone.validity()

                override fun visitResponseReasoningSummaryTextDelta(
                    responseReasoningSummaryTextDelta: ResponseReasoningSummaryTextDeltaEvent
                ) = responseReasoningSummaryTextDelta.validity()

                override fun visitResponseReasoningSummaryTextDone(
                    responseReasoningSummaryTextDone: ResponseReasoningSummaryTextDoneEvent
                ) = responseReasoningSummaryTextDone.validity()

                override fun visitResponseReasoningTextDelta(
                    responseReasoningTextDelta: ResponseReasoningTextDeltaEvent
                ) = responseReasoningTextDelta.validity()

                override fun visitResponseReasoningTextDone(
                    responseReasoningTextDone: ResponseReasoningTextDoneEvent
                ) = responseReasoningTextDone.validity()

                override fun visitResponseRefusalDelta(
                    responseRefusalDelta: ResponseRefusalDeltaEvent
                ) = responseRefusalDelta.validity()

                override fun visitResponseRefusalDone(
                    responseRefusalDone: ResponseRefusalDoneEvent
                ) = responseRefusalDone.validity()

                override fun visitResponseOutputTextDelta(
                    responseOutputTextDelta: ResponseTextDeltaEvent
                ) = responseOutputTextDelta.validity()

                override fun visitResponseOutputTextDone(
                    responseOutputTextDone: ResponseTextDoneEvent
                ) = responseOutputTextDone.validity()

                override fun visitResponseWebSearchCallCompleted(
                    responseWebSearchCallCompleted: ResponseWebSearchCallCompletedEvent
                ) = responseWebSearchCallCompleted.validity()

                override fun visitResponseWebSearchCallInProgress(
                    responseWebSearchCallInProgress: ResponseWebSearchCallInProgressEvent
                ) = responseWebSearchCallInProgress.validity()

                override fun visitResponseWebSearchCallSearching(
                    responseWebSearchCallSearching: ResponseWebSearchCallSearchingEvent
                ) = responseWebSearchCallSearching.validity()

                override fun visitResponseImageGenerationCallCompleted(
                    responseImageGenerationCallCompleted: ResponseImageGenCallCompletedEvent
                ) = responseImageGenerationCallCompleted.validity()

                override fun visitResponseImageGenerationCallGenerating(
                    responseImageGenerationCallGenerating: ResponseImageGenCallGeneratingEvent
                ) = responseImageGenerationCallGenerating.validity()

                override fun visitResponseImageGenerationCallInProgress(
                    responseImageGenerationCallInProgress: ResponseImageGenCallInProgressEvent
                ) = responseImageGenerationCallInProgress.validity()

                override fun visitResponseImageGenerationCallPartialImage(
                    responseImageGenerationCallPartialImage: ResponseImageGenCallPartialImageEvent
                ) = responseImageGenerationCallPartialImage.validity()

                override fun visitResponseMcpCallArgumentsDelta(
                    responseMcpCallArgumentsDelta: ResponseMcpCallArgumentsDeltaEvent
                ) = responseMcpCallArgumentsDelta.validity()

                override fun visitResponseMcpCallArgumentsDone(
                    responseMcpCallArgumentsDone: ResponseMcpCallArgumentsDoneEvent
                ) = responseMcpCallArgumentsDone.validity()

                override fun visitResponseMcpCallCompleted(
                    responseMcpCallCompleted: ResponseMcpCallCompletedEvent
                ) = responseMcpCallCompleted.validity()

                override fun visitResponseMcpCallFailed(
                    responseMcpCallFailed: ResponseMcpCallFailedEvent
                ) = responseMcpCallFailed.validity()

                override fun visitResponseMcpCallInProgress(
                    responseMcpCallInProgress: ResponseMcpCallInProgressEvent
                ) = responseMcpCallInProgress.validity()

                override fun visitResponseMcpListToolsCompleted(
                    responseMcpListToolsCompleted: ResponseMcpListToolsCompletedEvent
                ) = responseMcpListToolsCompleted.validity()

                override fun visitResponseMcpListToolsFailed(
                    responseMcpListToolsFailed: ResponseMcpListToolsFailedEvent
                ) = responseMcpListToolsFailed.validity()

                override fun visitResponseMcpListToolsInProgress(
                    responseMcpListToolsInProgress: ResponseMcpListToolsInProgressEvent
                ) = responseMcpListToolsInProgress.validity()

                override fun visitResponseOutputTextAnnotationAdded(
                    responseOutputTextAnnotationAdded: ResponseOutputTextAnnotationAddedEvent
                ) = responseOutputTextAnnotationAdded.validity()

                override fun visitResponseQueued(responseQueued: ResponseQueuedEvent) =
                    responseQueued.validity()

                override fun visitResponseCustomToolCallInputDelta(
                    responseCustomToolCallInputDelta: ResponseCustomToolCallInputDeltaEvent
                ) = responseCustomToolCallInputDelta.validity()

                override fun visitResponseCustomToolCallInputDone(
                    responseCustomToolCallInputDone: ResponseCustomToolCallInputDoneEvent
                ) = responseCustomToolCallInputDone.validity()

                override fun visitError(error: ResponseWsError) = error.validity()

                override fun visitResponseSteerAccepted(
                    responseSteerAccepted: ResponseSteerAcceptedEvent
                ) = responseSteerAccepted.validity()

                override fun visitResponseSteerPending(
                    responseSteerPending: ResponseSteerPendingEvent
                ) = responseSteerPending.validity()

                override fun visitResponseSteerFailed(
                    responseSteerFailed: ResponseSteerFailedEvent
                ) = responseSteerFailed.validity()

                override fun visitContentPartBufferCreated(
                    contentPartBufferCreated: ResponseContentPartBufferCreatedEvent
                ) = contentPartBufferCreated.validity()

                override fun visitContentPartBufferAppended(
                    contentPartBufferAppended: ResponseContentPartBufferAppendedEvent
                ) = contentPartBufferAppended.validity()

                override fun visitContentPartBufferDeleted(
                    contentPartBufferDeleted: ResponseContentPartBufferDeletedEvent
                ) = contentPartBufferDeleted.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponsesServerEvent &&
            responseAudioDelta == other.responseAudioDelta &&
            responseAudioDone == other.responseAudioDone &&
            responseAudioTranscriptDelta == other.responseAudioTranscriptDelta &&
            responseAudioTranscriptDone == other.responseAudioTranscriptDone &&
            responseCodeInterpreterCallCodeDelta == other.responseCodeInterpreterCallCodeDelta &&
            responseCodeInterpreterCallCodeDone == other.responseCodeInterpreterCallCodeDone &&
            responseCodeInterpreterCallCompleted == other.responseCodeInterpreterCallCompleted &&
            responseCodeInterpreterCallInProgress == other.responseCodeInterpreterCallInProgress &&
            responseCodeInterpreterCallInterpreting ==
                other.responseCodeInterpreterCallInterpreting &&
            responseCompactionCompacting == other.responseCompactionCompacting &&
            responseCompleted == other.responseCompleted &&
            responseContentPartAdded == other.responseContentPartAdded &&
            responseContentPartDone == other.responseContentPartDone &&
            responseCreated == other.responseCreated &&
            responseFileSearchCallCompleted == other.responseFileSearchCallCompleted &&
            responseFileSearchCallInProgress == other.responseFileSearchCallInProgress &&
            responseFileSearchCallSearching == other.responseFileSearchCallSearching &&
            responseFunctionCallArgumentsDelta == other.responseFunctionCallArgumentsDelta &&
            responseFunctionCallArgumentsDone == other.responseFunctionCallArgumentsDone &&
            responseShellCallCommandAdded == other.responseShellCallCommandAdded &&
            responseShellCallCommandDelta == other.responseShellCallCommandDelta &&
            responseShellCallCommandDone == other.responseShellCallCommandDone &&
            responseShellCallOutputContentDelta == other.responseShellCallOutputContentDelta &&
            responseShellCallOutputContentDone == other.responseShellCallOutputContentDone &&
            responseInProgress == other.responseInProgress &&
            responseFailed == other.responseFailed &&
            responseIncomplete == other.responseIncomplete &&
            responseOutputItemAdded == other.responseOutputItemAdded &&
            responseOutputItemDone == other.responseOutputItemDone &&
            responseReasoningSummaryPartAdded == other.responseReasoningSummaryPartAdded &&
            responseReasoningSummaryPartDone == other.responseReasoningSummaryPartDone &&
            responseReasoningSummaryTextDelta == other.responseReasoningSummaryTextDelta &&
            responseReasoningSummaryTextDone == other.responseReasoningSummaryTextDone &&
            responseReasoningTextDelta == other.responseReasoningTextDelta &&
            responseReasoningTextDone == other.responseReasoningTextDone &&
            responseRefusalDelta == other.responseRefusalDelta &&
            responseRefusalDone == other.responseRefusalDone &&
            responseOutputTextDelta == other.responseOutputTextDelta &&
            responseOutputTextDone == other.responseOutputTextDone &&
            responseWebSearchCallCompleted == other.responseWebSearchCallCompleted &&
            responseWebSearchCallInProgress == other.responseWebSearchCallInProgress &&
            responseWebSearchCallSearching == other.responseWebSearchCallSearching &&
            responseImageGenerationCallCompleted == other.responseImageGenerationCallCompleted &&
            responseImageGenerationCallGenerating == other.responseImageGenerationCallGenerating &&
            responseImageGenerationCallInProgress == other.responseImageGenerationCallInProgress &&
            responseImageGenerationCallPartialImage ==
                other.responseImageGenerationCallPartialImage &&
            responseMcpCallArgumentsDelta == other.responseMcpCallArgumentsDelta &&
            responseMcpCallArgumentsDone == other.responseMcpCallArgumentsDone &&
            responseMcpCallCompleted == other.responseMcpCallCompleted &&
            responseMcpCallFailed == other.responseMcpCallFailed &&
            responseMcpCallInProgress == other.responseMcpCallInProgress &&
            responseMcpListToolsCompleted == other.responseMcpListToolsCompleted &&
            responseMcpListToolsFailed == other.responseMcpListToolsFailed &&
            responseMcpListToolsInProgress == other.responseMcpListToolsInProgress &&
            responseOutputTextAnnotationAdded == other.responseOutputTextAnnotationAdded &&
            responseQueued == other.responseQueued &&
            responseCustomToolCallInputDelta == other.responseCustomToolCallInputDelta &&
            responseCustomToolCallInputDone == other.responseCustomToolCallInputDone &&
            error == other.error &&
            responseSteerAccepted == other.responseSteerAccepted &&
            responseSteerPending == other.responseSteerPending &&
            responseSteerFailed == other.responseSteerFailed &&
            contentPartBufferCreated == other.contentPartBufferCreated &&
            contentPartBufferAppended == other.contentPartBufferAppended &&
            contentPartBufferDeleted == other.contentPartBufferDeleted &&
            (responseAudioDelta != null ||
                responseAudioDone != null ||
                responseAudioTranscriptDelta != null ||
                responseAudioTranscriptDone != null ||
                responseCodeInterpreterCallCodeDelta != null ||
                responseCodeInterpreterCallCodeDone != null ||
                responseCodeInterpreterCallCompleted != null ||
                responseCodeInterpreterCallInProgress != null ||
                responseCodeInterpreterCallInterpreting != null ||
                responseCompactionCompacting != null ||
                responseCompleted != null ||
                responseContentPartAdded != null ||
                responseContentPartDone != null ||
                responseCreated != null ||
                responseFileSearchCallCompleted != null ||
                responseFileSearchCallInProgress != null ||
                responseFileSearchCallSearching != null ||
                responseFunctionCallArgumentsDelta != null ||
                responseFunctionCallArgumentsDone != null ||
                responseShellCallCommandAdded != null ||
                responseShellCallCommandDelta != null ||
                responseShellCallCommandDone != null ||
                responseShellCallOutputContentDelta != null ||
                responseShellCallOutputContentDone != null ||
                responseInProgress != null ||
                responseFailed != null ||
                responseIncomplete != null ||
                responseOutputItemAdded != null ||
                responseOutputItemDone != null ||
                responseReasoningSummaryPartAdded != null ||
                responseReasoningSummaryPartDone != null ||
                responseReasoningSummaryTextDelta != null ||
                responseReasoningSummaryTextDone != null ||
                responseReasoningTextDelta != null ||
                responseReasoningTextDone != null ||
                responseRefusalDelta != null ||
                responseRefusalDone != null ||
                responseOutputTextDelta != null ||
                responseOutputTextDone != null ||
                responseWebSearchCallCompleted != null ||
                responseWebSearchCallInProgress != null ||
                responseWebSearchCallSearching != null ||
                responseImageGenerationCallCompleted != null ||
                responseImageGenerationCallGenerating != null ||
                responseImageGenerationCallInProgress != null ||
                responseImageGenerationCallPartialImage != null ||
                responseMcpCallArgumentsDelta != null ||
                responseMcpCallArgumentsDone != null ||
                responseMcpCallCompleted != null ||
                responseMcpCallFailed != null ||
                responseMcpCallInProgress != null ||
                responseMcpListToolsCompleted != null ||
                responseMcpListToolsFailed != null ||
                responseMcpListToolsInProgress != null ||
                responseOutputTextAnnotationAdded != null ||
                responseQueued != null ||
                responseCustomToolCallInputDelta != null ||
                responseCustomToolCallInputDone != null ||
                error != null ||
                responseSteerAccepted != null ||
                responseSteerPending != null ||
                responseSteerFailed != null ||
                contentPartBufferCreated != null ||
                contentPartBufferAppended != null ||
                contentPartBufferDeleted != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            responseAudioDelta == null &&
                responseAudioDone == null &&
                responseAudioTranscriptDelta == null &&
                responseAudioTranscriptDone == null &&
                responseCodeInterpreterCallCodeDelta == null &&
                responseCodeInterpreterCallCodeDone == null &&
                responseCodeInterpreterCallCompleted == null &&
                responseCodeInterpreterCallInProgress == null &&
                responseCodeInterpreterCallInterpreting == null &&
                responseCompactionCompacting == null &&
                responseCompleted == null &&
                responseContentPartAdded == null &&
                responseContentPartDone == null &&
                responseCreated == null &&
                responseFileSearchCallCompleted == null &&
                responseFileSearchCallInProgress == null &&
                responseFileSearchCallSearching == null &&
                responseFunctionCallArgumentsDelta == null &&
                responseFunctionCallArgumentsDone == null &&
                responseShellCallCommandAdded == null &&
                responseShellCallCommandDelta == null &&
                responseShellCallCommandDone == null &&
                responseShellCallOutputContentDelta == null &&
                responseShellCallOutputContentDone == null &&
                responseInProgress == null &&
                responseFailed == null &&
                responseIncomplete == null &&
                responseOutputItemAdded == null &&
                responseOutputItemDone == null &&
                responseReasoningSummaryPartAdded == null &&
                responseReasoningSummaryPartDone == null &&
                responseReasoningSummaryTextDelta == null &&
                responseReasoningSummaryTextDone == null &&
                responseReasoningTextDelta == null &&
                responseReasoningTextDone == null &&
                responseRefusalDelta == null &&
                responseRefusalDone == null &&
                responseOutputTextDelta == null &&
                responseOutputTextDone == null &&
                responseWebSearchCallCompleted == null &&
                responseWebSearchCallInProgress == null &&
                responseWebSearchCallSearching == null &&
                responseImageGenerationCallCompleted == null &&
                responseImageGenerationCallGenerating == null &&
                responseImageGenerationCallInProgress == null &&
                responseImageGenerationCallPartialImage == null &&
                responseMcpCallArgumentsDelta == null &&
                responseMcpCallArgumentsDone == null &&
                responseMcpCallCompleted == null &&
                responseMcpCallFailed == null &&
                responseMcpCallInProgress == null &&
                responseMcpListToolsCompleted == null &&
                responseMcpListToolsFailed == null &&
                responseMcpListToolsInProgress == null &&
                responseOutputTextAnnotationAdded == null &&
                responseQueued == null &&
                responseCustomToolCallInputDelta == null &&
                responseCustomToolCallInputDone == null &&
                error == null &&
                responseSteerAccepted == null &&
                responseSteerPending == null &&
                responseSteerFailed == null &&
                contentPartBufferCreated == null &&
                contentPartBufferAppended == null &&
                contentPartBufferDeleted == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                responseAudioDelta,
                responseAudioDone,
                responseAudioTranscriptDelta,
                responseAudioTranscriptDone,
                responseCodeInterpreterCallCodeDelta,
                responseCodeInterpreterCallCodeDone,
                responseCodeInterpreterCallCompleted,
                responseCodeInterpreterCallInProgress,
                responseCodeInterpreterCallInterpreting,
                responseCompactionCompacting,
                responseCompleted,
                responseContentPartAdded,
                responseContentPartDone,
                responseCreated,
                responseFileSearchCallCompleted,
                responseFileSearchCallInProgress,
                responseFileSearchCallSearching,
                responseFunctionCallArgumentsDelta,
                responseFunctionCallArgumentsDone,
                responseShellCallCommandAdded,
                responseShellCallCommandDelta,
                responseShellCallCommandDone,
                responseShellCallOutputContentDelta,
                responseShellCallOutputContentDone,
                responseInProgress,
                responseFailed,
                responseIncomplete,
                responseOutputItemAdded,
                responseOutputItemDone,
                responseReasoningSummaryPartAdded,
                responseReasoningSummaryPartDone,
                responseReasoningSummaryTextDelta,
                responseReasoningSummaryTextDone,
                responseReasoningTextDelta,
                responseReasoningTextDone,
                responseRefusalDelta,
                responseRefusalDone,
                responseOutputTextDelta,
                responseOutputTextDone,
                responseWebSearchCallCompleted,
                responseWebSearchCallInProgress,
                responseWebSearchCallSearching,
                responseImageGenerationCallCompleted,
                responseImageGenerationCallGenerating,
                responseImageGenerationCallInProgress,
                responseImageGenerationCallPartialImage,
                responseMcpCallArgumentsDelta,
                responseMcpCallArgumentsDone,
                responseMcpCallCompleted,
                responseMcpCallFailed,
                responseMcpCallInProgress,
                responseMcpListToolsCompleted,
                responseMcpListToolsFailed,
                responseMcpListToolsInProgress,
                responseOutputTextAnnotationAdded,
                responseQueued,
                responseCustomToolCallInputDelta,
                responseCustomToolCallInputDone,
                error,
                responseSteerAccepted,
                responseSteerPending,
                responseSteerFailed,
                contentPartBufferCreated,
                contentPartBufferAppended,
                contentPartBufferDeleted,
            )

    override fun toString(): String =
        when {
            responseAudioDelta != null ->
                "ResponsesServerEvent{responseAudioDelta=$responseAudioDelta}"
            responseAudioDone != null ->
                "ResponsesServerEvent{responseAudioDone=$responseAudioDone}"
            responseAudioTranscriptDelta != null ->
                "ResponsesServerEvent{responseAudioTranscriptDelta=$responseAudioTranscriptDelta}"
            responseAudioTranscriptDone != null ->
                "ResponsesServerEvent{responseAudioTranscriptDone=$responseAudioTranscriptDone}"
            responseCodeInterpreterCallCodeDelta != null ->
                "ResponsesServerEvent{responseCodeInterpreterCallCodeDelta=$responseCodeInterpreterCallCodeDelta}"
            responseCodeInterpreterCallCodeDone != null ->
                "ResponsesServerEvent{responseCodeInterpreterCallCodeDone=$responseCodeInterpreterCallCodeDone}"
            responseCodeInterpreterCallCompleted != null ->
                "ResponsesServerEvent{responseCodeInterpreterCallCompleted=$responseCodeInterpreterCallCompleted}"
            responseCodeInterpreterCallInProgress != null ->
                "ResponsesServerEvent{responseCodeInterpreterCallInProgress=$responseCodeInterpreterCallInProgress}"
            responseCodeInterpreterCallInterpreting != null ->
                "ResponsesServerEvent{responseCodeInterpreterCallInterpreting=$responseCodeInterpreterCallInterpreting}"
            responseCompactionCompacting != null ->
                "ResponsesServerEvent{responseCompactionCompacting=$responseCompactionCompacting}"
            responseCompleted != null ->
                "ResponsesServerEvent{responseCompleted=$responseCompleted}"
            responseContentPartAdded != null ->
                "ResponsesServerEvent{responseContentPartAdded=$responseContentPartAdded}"
            responseContentPartDone != null ->
                "ResponsesServerEvent{responseContentPartDone=$responseContentPartDone}"
            responseCreated != null -> "ResponsesServerEvent{responseCreated=$responseCreated}"
            responseFileSearchCallCompleted != null ->
                "ResponsesServerEvent{responseFileSearchCallCompleted=$responseFileSearchCallCompleted}"
            responseFileSearchCallInProgress != null ->
                "ResponsesServerEvent{responseFileSearchCallInProgress=$responseFileSearchCallInProgress}"
            responseFileSearchCallSearching != null ->
                "ResponsesServerEvent{responseFileSearchCallSearching=$responseFileSearchCallSearching}"
            responseFunctionCallArgumentsDelta != null ->
                "ResponsesServerEvent{responseFunctionCallArgumentsDelta=$responseFunctionCallArgumentsDelta}"
            responseFunctionCallArgumentsDone != null ->
                "ResponsesServerEvent{responseFunctionCallArgumentsDone=$responseFunctionCallArgumentsDone}"
            responseShellCallCommandAdded != null ->
                "ResponsesServerEvent{responseShellCallCommandAdded=$responseShellCallCommandAdded}"
            responseShellCallCommandDelta != null ->
                "ResponsesServerEvent{responseShellCallCommandDelta=$responseShellCallCommandDelta}"
            responseShellCallCommandDone != null ->
                "ResponsesServerEvent{responseShellCallCommandDone=$responseShellCallCommandDone}"
            responseShellCallOutputContentDelta != null ->
                "ResponsesServerEvent{responseShellCallOutputContentDelta=$responseShellCallOutputContentDelta}"
            responseShellCallOutputContentDone != null ->
                "ResponsesServerEvent{responseShellCallOutputContentDone=$responseShellCallOutputContentDone}"
            responseInProgress != null ->
                "ResponsesServerEvent{responseInProgress=$responseInProgress}"
            responseFailed != null -> "ResponsesServerEvent{responseFailed=$responseFailed}"
            responseIncomplete != null ->
                "ResponsesServerEvent{responseIncomplete=$responseIncomplete}"
            responseOutputItemAdded != null ->
                "ResponsesServerEvent{responseOutputItemAdded=$responseOutputItemAdded}"
            responseOutputItemDone != null ->
                "ResponsesServerEvent{responseOutputItemDone=$responseOutputItemDone}"
            responseReasoningSummaryPartAdded != null ->
                "ResponsesServerEvent{responseReasoningSummaryPartAdded=$responseReasoningSummaryPartAdded}"
            responseReasoningSummaryPartDone != null ->
                "ResponsesServerEvent{responseReasoningSummaryPartDone=$responseReasoningSummaryPartDone}"
            responseReasoningSummaryTextDelta != null ->
                "ResponsesServerEvent{responseReasoningSummaryTextDelta=$responseReasoningSummaryTextDelta}"
            responseReasoningSummaryTextDone != null ->
                "ResponsesServerEvent{responseReasoningSummaryTextDone=$responseReasoningSummaryTextDone}"
            responseReasoningTextDelta != null ->
                "ResponsesServerEvent{responseReasoningTextDelta=$responseReasoningTextDelta}"
            responseReasoningTextDone != null ->
                "ResponsesServerEvent{responseReasoningTextDone=$responseReasoningTextDone}"
            responseRefusalDelta != null ->
                "ResponsesServerEvent{responseRefusalDelta=$responseRefusalDelta}"
            responseRefusalDone != null ->
                "ResponsesServerEvent{responseRefusalDone=$responseRefusalDone}"
            responseOutputTextDelta != null ->
                "ResponsesServerEvent{responseOutputTextDelta=$responseOutputTextDelta}"
            responseOutputTextDone != null ->
                "ResponsesServerEvent{responseOutputTextDone=$responseOutputTextDone}"
            responseWebSearchCallCompleted != null ->
                "ResponsesServerEvent{responseWebSearchCallCompleted=$responseWebSearchCallCompleted}"
            responseWebSearchCallInProgress != null ->
                "ResponsesServerEvent{responseWebSearchCallInProgress=$responseWebSearchCallInProgress}"
            responseWebSearchCallSearching != null ->
                "ResponsesServerEvent{responseWebSearchCallSearching=$responseWebSearchCallSearching}"
            responseImageGenerationCallCompleted != null ->
                "ResponsesServerEvent{responseImageGenerationCallCompleted=$responseImageGenerationCallCompleted}"
            responseImageGenerationCallGenerating != null ->
                "ResponsesServerEvent{responseImageGenerationCallGenerating=$responseImageGenerationCallGenerating}"
            responseImageGenerationCallInProgress != null ->
                "ResponsesServerEvent{responseImageGenerationCallInProgress=$responseImageGenerationCallInProgress}"
            responseImageGenerationCallPartialImage != null ->
                "ResponsesServerEvent{responseImageGenerationCallPartialImage=$responseImageGenerationCallPartialImage}"
            responseMcpCallArgumentsDelta != null ->
                "ResponsesServerEvent{responseMcpCallArgumentsDelta=$responseMcpCallArgumentsDelta}"
            responseMcpCallArgumentsDone != null ->
                "ResponsesServerEvent{responseMcpCallArgumentsDone=$responseMcpCallArgumentsDone}"
            responseMcpCallCompleted != null ->
                "ResponsesServerEvent{responseMcpCallCompleted=$responseMcpCallCompleted}"
            responseMcpCallFailed != null ->
                "ResponsesServerEvent{responseMcpCallFailed=$responseMcpCallFailed}"
            responseMcpCallInProgress != null ->
                "ResponsesServerEvent{responseMcpCallInProgress=$responseMcpCallInProgress}"
            responseMcpListToolsCompleted != null ->
                "ResponsesServerEvent{responseMcpListToolsCompleted=$responseMcpListToolsCompleted}"
            responseMcpListToolsFailed != null ->
                "ResponsesServerEvent{responseMcpListToolsFailed=$responseMcpListToolsFailed}"
            responseMcpListToolsInProgress != null ->
                "ResponsesServerEvent{responseMcpListToolsInProgress=$responseMcpListToolsInProgress}"
            responseOutputTextAnnotationAdded != null ->
                "ResponsesServerEvent{responseOutputTextAnnotationAdded=$responseOutputTextAnnotationAdded}"
            responseQueued != null -> "ResponsesServerEvent{responseQueued=$responseQueued}"
            responseCustomToolCallInputDelta != null ->
                "ResponsesServerEvent{responseCustomToolCallInputDelta=$responseCustomToolCallInputDelta}"
            responseCustomToolCallInputDone != null ->
                "ResponsesServerEvent{responseCustomToolCallInputDone=$responseCustomToolCallInputDone}"
            error != null -> "ResponsesServerEvent{error=$error}"
            responseSteerAccepted != null ->
                "ResponsesServerEvent{responseSteerAccepted=$responseSteerAccepted}"
            responseSteerPending != null ->
                "ResponsesServerEvent{responseSteerPending=$responseSteerPending}"
            responseSteerFailed != null ->
                "ResponsesServerEvent{responseSteerFailed=$responseSteerFailed}"
            contentPartBufferCreated != null ->
                "ResponsesServerEvent{contentPartBufferCreated=$contentPartBufferCreated}"
            contentPartBufferAppended != null ->
                "ResponsesServerEvent{contentPartBufferAppended=$contentPartBufferAppended}"
            contentPartBufferDeleted != null ->
                "ResponsesServerEvent{contentPartBufferDeleted=$contentPartBufferDeleted}"
            _json != null -> "ResponsesServerEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponsesServerEvent")
        }

    companion object {

        /** Emitted when there is a partial audio response. */
        @JvmStatic
        fun ofResponseAudioDelta(responseAudioDelta: ResponseAudioDeltaEvent) =
            ResponsesServerEvent(responseAudioDelta = responseAudioDelta)

        /** Emitted when the audio response is complete. */
        @JvmStatic
        fun ofResponseAudioDone(responseAudioDone: ResponseAudioDoneEvent) =
            ResponsesServerEvent(responseAudioDone = responseAudioDone)

        /** Emitted when there is a partial transcript of audio. */
        @JvmStatic
        fun ofResponseAudioTranscriptDelta(
            responseAudioTranscriptDelta: ResponseAudioTranscriptDeltaEvent
        ) = ResponsesServerEvent(responseAudioTranscriptDelta = responseAudioTranscriptDelta)

        /** Emitted when the full audio transcript is completed. */
        @JvmStatic
        fun ofResponseAudioTranscriptDone(
            responseAudioTranscriptDone: ResponseAudioTranscriptDoneEvent
        ) = ResponsesServerEvent(responseAudioTranscriptDone = responseAudioTranscriptDone)

        /** Emitted when a partial code snippet is streamed by the code interpreter. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCodeDelta(
            responseCodeInterpreterCallCodeDelta: ResponseCodeInterpreterCallCodeDeltaEvent
        ) =
            ResponsesServerEvent(
                responseCodeInterpreterCallCodeDelta = responseCodeInterpreterCallCodeDelta
            )

        /** Emitted when the code snippet is finalized by the code interpreter. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCodeDone(
            responseCodeInterpreterCallCodeDone: ResponseCodeInterpreterCallCodeDoneEvent
        ) =
            ResponsesServerEvent(
                responseCodeInterpreterCallCodeDone = responseCodeInterpreterCallCodeDone
            )

        /** Emitted when the code interpreter call is completed. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCompleted(
            responseCodeInterpreterCallCompleted: ResponseCodeInterpreterCallCompletedEvent
        ) =
            ResponsesServerEvent(
                responseCodeInterpreterCallCompleted = responseCodeInterpreterCallCompleted
            )

        /** Emitted when a code interpreter call is in progress. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallInProgress(
            responseCodeInterpreterCallInProgress: ResponseCodeInterpreterCallInProgressEvent
        ) =
            ResponsesServerEvent(
                responseCodeInterpreterCallInProgress = responseCodeInterpreterCallInProgress
            )

        /** Emitted when the code interpreter is actively interpreting the code snippet. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallInterpreting(
            responseCodeInterpreterCallInterpreting: ResponseCodeInterpreterCallInterpretingEvent
        ) =
            ResponsesServerEvent(
                responseCodeInterpreterCallInterpreting = responseCodeInterpreterCallInterpreting
            )

        /**
         * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
         * content.
         */
        @JvmStatic
        fun ofResponseCompactionCompacting(
            responseCompactionCompacting: ResponseCompactionCompactingEvent
        ) = ResponsesServerEvent(responseCompactionCompacting = responseCompactionCompacting)

        /** Emitted when the model response is complete. */
        @JvmStatic
        fun ofResponseCompleted(responseCompleted: ResponseCompletedEvent) =
            ResponsesServerEvent(responseCompleted = responseCompleted)

        /** Emitted when a new content part is added. */
        @JvmStatic
        fun ofResponseContentPartAdded(responseContentPartAdded: ResponseContentPartAddedEvent) =
            ResponsesServerEvent(responseContentPartAdded = responseContentPartAdded)

        /** Emitted when a content part is done. */
        @JvmStatic
        fun ofResponseContentPartDone(responseContentPartDone: ResponseContentPartDoneEvent) =
            ResponsesServerEvent(responseContentPartDone = responseContentPartDone)

        /** An event that is emitted when a response is created. */
        @JvmStatic
        fun ofResponseCreated(responseCreated: ResponseCreatedEvent) =
            ResponsesServerEvent(responseCreated = responseCreated)

        /** Emitted when a file search call is completed (results found). */
        @JvmStatic
        fun ofResponseFileSearchCallCompleted(
            responseFileSearchCallCompleted: ResponseFileSearchCallCompletedEvent
        ) = ResponsesServerEvent(responseFileSearchCallCompleted = responseFileSearchCallCompleted)

        /** Emitted when a file search call is initiated. */
        @JvmStatic
        fun ofResponseFileSearchCallInProgress(
            responseFileSearchCallInProgress: ResponseFileSearchCallInProgressEvent
        ) =
            ResponsesServerEvent(
                responseFileSearchCallInProgress = responseFileSearchCallInProgress
            )

        /** Emitted when a file search is currently searching. */
        @JvmStatic
        fun ofResponseFileSearchCallSearching(
            responseFileSearchCallSearching: ResponseFileSearchCallSearchingEvent
        ) = ResponsesServerEvent(responseFileSearchCallSearching = responseFileSearchCallSearching)

        /** Emitted when there is a partial function-call arguments delta. */
        @JvmStatic
        fun ofResponseFunctionCallArgumentsDelta(
            responseFunctionCallArgumentsDelta: ResponseFunctionCallArgumentsDeltaEvent
        ) =
            ResponsesServerEvent(
                responseFunctionCallArgumentsDelta = responseFunctionCallArgumentsDelta
            )

        /** Emitted when function-call arguments are finalized. */
        @JvmStatic
        fun ofResponseFunctionCallArgumentsDone(
            responseFunctionCallArgumentsDone: ResponseFunctionCallArgumentsDoneEvent
        ) =
            ResponsesServerEvent(
                responseFunctionCallArgumentsDone = responseFunctionCallArgumentsDone
            )

        /** A streaming event that indicated a shell command was added to a tool call. */
        @JvmStatic
        fun ofResponseShellCallCommandAdded(
            responseShellCallCommandAdded: ResponseShellCallCommandAddedEvent
        ) = ResponsesServerEvent(responseShellCallCommandAdded = responseShellCallCommandAdded)

        /** A streaming event that indicated a shell command was incrementally updated. */
        @JvmStatic
        fun ofResponseShellCallCommandDelta(
            responseShellCallCommandDelta: ResponseShellCallCommandDeltaEvent
        ) = ResponsesServerEvent(responseShellCallCommandDelta = responseShellCallCommandDelta)

        /** A streaming event that indicated a shell command was completed. */
        @JvmStatic
        fun ofResponseShellCallCommandDone(
            responseShellCallCommandDone: ResponseShellCallCommandDoneEvent
        ) = ResponsesServerEvent(responseShellCallCommandDone = responseShellCallCommandDone)

        /** A streaming event that indicated shell call output was incrementally added. */
        @JvmStatic
        fun ofResponseShellCallOutputContentDelta(
            responseShellCallOutputContentDelta: ResponseShellCallOutputContentDeltaEvent
        ) =
            ResponsesServerEvent(
                responseShellCallOutputContentDelta = responseShellCallOutputContentDelta
            )

        /** A streaming event that indicated shell call output was completed. */
        @JvmStatic
        fun ofResponseShellCallOutputContentDone(
            responseShellCallOutputContentDone: ResponseShellCallOutputContentDoneEvent
        ) =
            ResponsesServerEvent(
                responseShellCallOutputContentDone = responseShellCallOutputContentDone
            )

        /** Emitted when the response is in progress. */
        @JvmStatic
        fun ofResponseInProgress(responseInProgress: ResponseInProgressEvent) =
            ResponsesServerEvent(responseInProgress = responseInProgress)

        /** An event that is emitted when a response fails. */
        @JvmStatic
        fun ofResponseFailed(responseFailed: ResponseFailedEvent) =
            ResponsesServerEvent(responseFailed = responseFailed)

        /**
         * An event that is emitted when a response finishes as incomplete.
         *
         * Over WebSocket, steering can finish a response with `response.incomplete_details.reason`
         * set to `steered`, followed automatically by a successor `response.created` that commits
         * the queued steering input.
         */
        @JvmStatic
        fun ofResponseIncomplete(responseIncomplete: ResponseIncompleteEvent) =
            ResponsesServerEvent(responseIncomplete = responseIncomplete)

        /** Emitted when a new output item is added. */
        @JvmStatic
        fun ofResponseOutputItemAdded(responseOutputItemAdded: ResponseOutputItemAddedEvent) =
            ResponsesServerEvent(responseOutputItemAdded = responseOutputItemAdded)

        /** Emitted when an output item is marked done. */
        @JvmStatic
        fun ofResponseOutputItemDone(responseOutputItemDone: ResponseOutputItemDoneEvent) =
            ResponsesServerEvent(responseOutputItemDone = responseOutputItemDone)

        /** Emitted when a new reasoning summary part is added. */
        @JvmStatic
        fun ofResponseReasoningSummaryPartAdded(
            responseReasoningSummaryPartAdded: ResponseReasoningSummaryPartAddedEvent
        ) =
            ResponsesServerEvent(
                responseReasoningSummaryPartAdded = responseReasoningSummaryPartAdded
            )

        /** Emitted when a reasoning summary part is completed. */
        @JvmStatic
        fun ofResponseReasoningSummaryPartDone(
            responseReasoningSummaryPartDone: ResponseReasoningSummaryPartDoneEvent
        ) =
            ResponsesServerEvent(
                responseReasoningSummaryPartDone = responseReasoningSummaryPartDone
            )

        /** Emitted when a delta is added to a reasoning summary text. */
        @JvmStatic
        fun ofResponseReasoningSummaryTextDelta(
            responseReasoningSummaryTextDelta: ResponseReasoningSummaryTextDeltaEvent
        ) =
            ResponsesServerEvent(
                responseReasoningSummaryTextDelta = responseReasoningSummaryTextDelta
            )

        /** Emitted when a reasoning summary text is completed. */
        @JvmStatic
        fun ofResponseReasoningSummaryTextDone(
            responseReasoningSummaryTextDone: ResponseReasoningSummaryTextDoneEvent
        ) =
            ResponsesServerEvent(
                responseReasoningSummaryTextDone = responseReasoningSummaryTextDone
            )

        /** Emitted when a delta is added to a reasoning text. */
        @JvmStatic
        fun ofResponseReasoningTextDelta(
            responseReasoningTextDelta: ResponseReasoningTextDeltaEvent
        ) = ResponsesServerEvent(responseReasoningTextDelta = responseReasoningTextDelta)

        /** Emitted when a reasoning text is completed. */
        @JvmStatic
        fun ofResponseReasoningTextDone(responseReasoningTextDone: ResponseReasoningTextDoneEvent) =
            ResponsesServerEvent(responseReasoningTextDone = responseReasoningTextDone)

        /** Emitted when there is a partial refusal text. */
        @JvmStatic
        fun ofResponseRefusalDelta(responseRefusalDelta: ResponseRefusalDeltaEvent) =
            ResponsesServerEvent(responseRefusalDelta = responseRefusalDelta)

        /** Emitted when refusal text is finalized. */
        @JvmStatic
        fun ofResponseRefusalDone(responseRefusalDone: ResponseRefusalDoneEvent) =
            ResponsesServerEvent(responseRefusalDone = responseRefusalDone)

        /** Emitted when there is an additional text delta. */
        @JvmStatic
        fun ofResponseOutputTextDelta(responseOutputTextDelta: ResponseTextDeltaEvent) =
            ResponsesServerEvent(responseOutputTextDelta = responseOutputTextDelta)

        /** Emitted when text content is finalized. */
        @JvmStatic
        fun ofResponseOutputTextDone(responseOutputTextDone: ResponseTextDoneEvent) =
            ResponsesServerEvent(responseOutputTextDone = responseOutputTextDone)

        /** Emitted when a web search call is completed. */
        @JvmStatic
        fun ofResponseWebSearchCallCompleted(
            responseWebSearchCallCompleted: ResponseWebSearchCallCompletedEvent
        ) = ResponsesServerEvent(responseWebSearchCallCompleted = responseWebSearchCallCompleted)

        /** Emitted when a web search call is initiated. */
        @JvmStatic
        fun ofResponseWebSearchCallInProgress(
            responseWebSearchCallInProgress: ResponseWebSearchCallInProgressEvent
        ) = ResponsesServerEvent(responseWebSearchCallInProgress = responseWebSearchCallInProgress)

        /** Emitted when a web search call is executing. */
        @JvmStatic
        fun ofResponseWebSearchCallSearching(
            responseWebSearchCallSearching: ResponseWebSearchCallSearchingEvent
        ) = ResponsesServerEvent(responseWebSearchCallSearching = responseWebSearchCallSearching)

        /**
         * Emitted when an image generation tool call has completed and the final image is
         * available.
         */
        @JvmStatic
        fun ofResponseImageGenerationCallCompleted(
            responseImageGenerationCallCompleted: ResponseImageGenCallCompletedEvent
        ) =
            ResponsesServerEvent(
                responseImageGenerationCallCompleted = responseImageGenerationCallCompleted
            )

        /**
         * Emitted when an image generation tool call is actively generating an image (intermediate
         * state).
         */
        @JvmStatic
        fun ofResponseImageGenerationCallGenerating(
            responseImageGenerationCallGenerating: ResponseImageGenCallGeneratingEvent
        ) =
            ResponsesServerEvent(
                responseImageGenerationCallGenerating = responseImageGenerationCallGenerating
            )

        /** Emitted when an image generation tool call is in progress. */
        @JvmStatic
        fun ofResponseImageGenerationCallInProgress(
            responseImageGenerationCallInProgress: ResponseImageGenCallInProgressEvent
        ) =
            ResponsesServerEvent(
                responseImageGenerationCallInProgress = responseImageGenerationCallInProgress
            )

        /** Emitted when a partial image is available during image generation streaming. */
        @JvmStatic
        fun ofResponseImageGenerationCallPartialImage(
            responseImageGenerationCallPartialImage: ResponseImageGenCallPartialImageEvent
        ) =
            ResponsesServerEvent(
                responseImageGenerationCallPartialImage = responseImageGenerationCallPartialImage
            )

        /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
        @JvmStatic
        fun ofResponseMcpCallArgumentsDelta(
            responseMcpCallArgumentsDelta: ResponseMcpCallArgumentsDeltaEvent
        ) = ResponsesServerEvent(responseMcpCallArgumentsDelta = responseMcpCallArgumentsDelta)

        /** Emitted when the arguments for an MCP tool call are finalized. */
        @JvmStatic
        fun ofResponseMcpCallArgumentsDone(
            responseMcpCallArgumentsDone: ResponseMcpCallArgumentsDoneEvent
        ) = ResponsesServerEvent(responseMcpCallArgumentsDone = responseMcpCallArgumentsDone)

        /** Emitted when an MCP tool call has completed successfully. */
        @JvmStatic
        fun ofResponseMcpCallCompleted(responseMcpCallCompleted: ResponseMcpCallCompletedEvent) =
            ResponsesServerEvent(responseMcpCallCompleted = responseMcpCallCompleted)

        /** Emitted when an MCP tool call has failed. */
        @JvmStatic
        fun ofResponseMcpCallFailed(responseMcpCallFailed: ResponseMcpCallFailedEvent) =
            ResponsesServerEvent(responseMcpCallFailed = responseMcpCallFailed)

        /** Emitted when an MCP tool call is in progress. */
        @JvmStatic
        fun ofResponseMcpCallInProgress(responseMcpCallInProgress: ResponseMcpCallInProgressEvent) =
            ResponsesServerEvent(responseMcpCallInProgress = responseMcpCallInProgress)

        /** Emitted when the list of available MCP tools has been successfully retrieved. */
        @JvmStatic
        fun ofResponseMcpListToolsCompleted(
            responseMcpListToolsCompleted: ResponseMcpListToolsCompletedEvent
        ) = ResponsesServerEvent(responseMcpListToolsCompleted = responseMcpListToolsCompleted)

        /** Emitted when the attempt to list available MCP tools has failed. */
        @JvmStatic
        fun ofResponseMcpListToolsFailed(
            responseMcpListToolsFailed: ResponseMcpListToolsFailedEvent
        ) = ResponsesServerEvent(responseMcpListToolsFailed = responseMcpListToolsFailed)

        /**
         * Emitted when the system is in the process of retrieving the list of available MCP tools.
         */
        @JvmStatic
        fun ofResponseMcpListToolsInProgress(
            responseMcpListToolsInProgress: ResponseMcpListToolsInProgressEvent
        ) = ResponsesServerEvent(responseMcpListToolsInProgress = responseMcpListToolsInProgress)

        /** Emitted when an annotation is added to output text content. */
        @JvmStatic
        fun ofResponseOutputTextAnnotationAdded(
            responseOutputTextAnnotationAdded: ResponseOutputTextAnnotationAddedEvent
        ) =
            ResponsesServerEvent(
                responseOutputTextAnnotationAdded = responseOutputTextAnnotationAdded
            )

        /** Emitted when a response is queued and waiting to be processed. */
        @JvmStatic
        fun ofResponseQueued(responseQueued: ResponseQueuedEvent) =
            ResponsesServerEvent(responseQueued = responseQueued)

        /** Event representing a delta (partial update) to the input of a custom tool call. */
        @JvmStatic
        fun ofResponseCustomToolCallInputDelta(
            responseCustomToolCallInputDelta: ResponseCustomToolCallInputDeltaEvent
        ) =
            ResponsesServerEvent(
                responseCustomToolCallInputDelta = responseCustomToolCallInputDelta
            )

        /** Event indicating that input for a custom tool call is complete. */
        @JvmStatic
        fun ofResponseCustomToolCallInputDone(
            responseCustomToolCallInputDone: ResponseCustomToolCallInputDoneEvent
        ) = ResponsesServerEvent(responseCustomToolCallInputDone = responseCustomToolCallInputDone)

        /** Emitted when an error occurs while processing a Responses WebSocket request. */
        @JvmStatic fun ofError(error: ResponseWsError) = ResponsesServerEvent(error = error)

        /**
         * Emitted when steering input has been validated and queued. Acceptance means the server
         * owns the input, not that it has been applied. The successor's `response.created` event is
         * the commit point. If accepted input cannot be committed, `response.steer.failed` returns
         * it with the same steering ID.
         *
         * When the response stops for client-owned tool output or approval, the input remains
         * queued and `response.steer.pending` is emitted after `response.completed`. Fill the
         * pending event's `required_input` stubs with saved results and send one matching explicit
         * `response.create` per parent. Do not resend accepted input while it is still queued.
         */
        @JvmStatic
        fun ofResponseSteerAccepted(responseSteerAccepted: ResponseSteerAcceptedEvent) =
            ResponsesServerEvent(responseSteerAccepted = responseSteerAccepted)

        /**
         * Emitted when accepted steering input remains queued after the target response completes.
         * The server still owns the input. Do not resend it. The successor's `response.created`
         * event is the commit point.
         *
         * When `reason` is `waiting_for_required_input`, this event follows `response.completed`
         * while the response waits for the tool results or approval decisions identified by
         * `required_input`. Copy those stubs, fill their result fields using the ordinary
         * `response.create` input schemas, and submit one continuation per parent with the same
         * `previous_response_id` and WebSocket lane. Use saved results without rerunning tools. The
         * queued steering input is prepended in submission order to the continuation's input. That
         * explicit request retains its own settings.
         *
         * This notification is emitted at most once per steering submission. Multiple submissions
         * for the same parent can report the same required inputs; they do not each require a
         * separate continuation.
         */
        @JvmStatic
        fun ofResponseSteerPending(responseSteerPending: ResponseSteerPendingEvent) =
            ResponsesServerEvent(responseSteerPending = responseSteerPending)

        /**
         * Emitted when steering input is rejected or cannot be committed to a successor response.
         * Returns the original, uncommitted input so the client can carry it into `response.create`
         * when appropriate. Invalid input must be corrected before retrying.
         *
         * Failures after acceptance include the same steering ID. Failures before an ID is
         * allocated omit `steer.id`. A lost connection or missing acknowledgement leaves the
         * outcome unknown; it is not proof that the input was rejected.
         */
        @JvmStatic
        fun ofResponseSteerFailed(responseSteerFailed: ResponseSteerFailedEvent) =
            ResponsesServerEvent(responseSteerFailed = responseSteerFailed)

        /** Acknowledges buffer creation and reports its expiration time. */
        @JvmStatic
        fun ofContentPartBufferCreated(
            contentPartBufferCreated: ResponseContentPartBufferCreatedEvent
        ) = ResponsesServerEvent(contentPartBufferCreated = contentPartBufferCreated)

        /** Acknowledges an append and reports the refreshed expiration time. */
        @JvmStatic
        fun ofContentPartBufferAppended(
            contentPartBufferAppended: ResponseContentPartBufferAppendedEvent
        ) = ResponsesServerEvent(contentPartBufferAppended = contentPartBufferAppended)

        /** Acknowledges deletion of an unused audio buffer. */
        @JvmStatic
        fun ofContentPartBufferDeleted(
            contentPartBufferDeleted: ResponseContentPartBufferDeletedEvent
        ) = ResponsesServerEvent(contentPartBufferDeleted = contentPartBufferDeleted)
    }

    /**
     * An interface that defines how to map each variant of [ResponsesServerEvent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** Emitted when there is a partial audio response. */
        fun visitResponseAudioDelta(responseAudioDelta: ResponseAudioDeltaEvent): T =
            unknown(JsonValue.from(responseAudioDelta))

        /** Emitted when the audio response is complete. */
        fun visitResponseAudioDone(responseAudioDone: ResponseAudioDoneEvent): T =
            unknown(JsonValue.from(responseAudioDone))

        /** Emitted when there is a partial transcript of audio. */
        fun visitResponseAudioTranscriptDelta(
            responseAudioTranscriptDelta: ResponseAudioTranscriptDeltaEvent
        ): T = unknown(JsonValue.from(responseAudioTranscriptDelta))

        /** Emitted when the full audio transcript is completed. */
        fun visitResponseAudioTranscriptDone(
            responseAudioTranscriptDone: ResponseAudioTranscriptDoneEvent
        ): T = unknown(JsonValue.from(responseAudioTranscriptDone))

        /** Emitted when a partial code snippet is streamed by the code interpreter. */
        fun visitResponseCodeInterpreterCallCodeDelta(
            responseCodeInterpreterCallCodeDelta: ResponseCodeInterpreterCallCodeDeltaEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCodeDelta))

        /** Emitted when the code snippet is finalized by the code interpreter. */
        fun visitResponseCodeInterpreterCallCodeDone(
            responseCodeInterpreterCallCodeDone: ResponseCodeInterpreterCallCodeDoneEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCodeDone))

        /** Emitted when the code interpreter call is completed. */
        fun visitResponseCodeInterpreterCallCompleted(
            responseCodeInterpreterCallCompleted: ResponseCodeInterpreterCallCompletedEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCompleted))

        /** Emitted when a code interpreter call is in progress. */
        fun visitResponseCodeInterpreterCallInProgress(
            responseCodeInterpreterCallInProgress: ResponseCodeInterpreterCallInProgressEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallInProgress))

        /** Emitted when the code interpreter is actively interpreting the code snippet. */
        fun visitResponseCodeInterpreterCallInterpreting(
            responseCodeInterpreterCallInterpreting: ResponseCodeInterpreterCallInterpretingEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallInterpreting))

        /**
         * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
         * content.
         */
        fun visitResponseCompactionCompacting(
            responseCompactionCompacting: ResponseCompactionCompactingEvent
        ): T = unknown(JsonValue.from(responseCompactionCompacting))

        /** Emitted when the model response is complete. */
        fun visitResponseCompleted(responseCompleted: ResponseCompletedEvent): T =
            unknown(JsonValue.from(responseCompleted))

        /** Emitted when a new content part is added. */
        fun visitResponseContentPartAdded(
            responseContentPartAdded: ResponseContentPartAddedEvent
        ): T = unknown(JsonValue.from(responseContentPartAdded))

        /** Emitted when a content part is done. */
        fun visitResponseContentPartDone(responseContentPartDone: ResponseContentPartDoneEvent): T =
            unknown(JsonValue.from(responseContentPartDone))

        /** An event that is emitted when a response is created. */
        fun visitResponseCreated(responseCreated: ResponseCreatedEvent): T =
            unknown(JsonValue.from(responseCreated))

        /** Emitted when a file search call is completed (results found). */
        fun visitResponseFileSearchCallCompleted(
            responseFileSearchCallCompleted: ResponseFileSearchCallCompletedEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallCompleted))

        /** Emitted when a file search call is initiated. */
        fun visitResponseFileSearchCallInProgress(
            responseFileSearchCallInProgress: ResponseFileSearchCallInProgressEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallInProgress))

        /** Emitted when a file search is currently searching. */
        fun visitResponseFileSearchCallSearching(
            responseFileSearchCallSearching: ResponseFileSearchCallSearchingEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallSearching))

        /** Emitted when there is a partial function-call arguments delta. */
        fun visitResponseFunctionCallArgumentsDelta(
            responseFunctionCallArgumentsDelta: ResponseFunctionCallArgumentsDeltaEvent
        ): T = unknown(JsonValue.from(responseFunctionCallArgumentsDelta))

        /** Emitted when function-call arguments are finalized. */
        fun visitResponseFunctionCallArgumentsDone(
            responseFunctionCallArgumentsDone: ResponseFunctionCallArgumentsDoneEvent
        ): T = unknown(JsonValue.from(responseFunctionCallArgumentsDone))

        /** A streaming event that indicated a shell command was added to a tool call. */
        fun visitResponseShellCallCommandAdded(
            responseShellCallCommandAdded: ResponseShellCallCommandAddedEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandAdded))

        /** A streaming event that indicated a shell command was incrementally updated. */
        fun visitResponseShellCallCommandDelta(
            responseShellCallCommandDelta: ResponseShellCallCommandDeltaEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandDelta))

        /** A streaming event that indicated a shell command was completed. */
        fun visitResponseShellCallCommandDone(
            responseShellCallCommandDone: ResponseShellCallCommandDoneEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandDone))

        /** A streaming event that indicated shell call output was incrementally added. */
        fun visitResponseShellCallOutputContentDelta(
            responseShellCallOutputContentDelta: ResponseShellCallOutputContentDeltaEvent
        ): T = unknown(JsonValue.from(responseShellCallOutputContentDelta))

        /** A streaming event that indicated shell call output was completed. */
        fun visitResponseShellCallOutputContentDone(
            responseShellCallOutputContentDone: ResponseShellCallOutputContentDoneEvent
        ): T = unknown(JsonValue.from(responseShellCallOutputContentDone))

        /** Emitted when the response is in progress. */
        fun visitResponseInProgress(responseInProgress: ResponseInProgressEvent): T =
            unknown(JsonValue.from(responseInProgress))

        /** An event that is emitted when a response fails. */
        fun visitResponseFailed(responseFailed: ResponseFailedEvent): T =
            unknown(JsonValue.from(responseFailed))

        /**
         * An event that is emitted when a response finishes as incomplete.
         *
         * Over WebSocket, steering can finish a response with `response.incomplete_details.reason`
         * set to `steered`, followed automatically by a successor `response.created` that commits
         * the queued steering input.
         */
        fun visitResponseIncomplete(responseIncomplete: ResponseIncompleteEvent): T =
            unknown(JsonValue.from(responseIncomplete))

        /** Emitted when a new output item is added. */
        fun visitResponseOutputItemAdded(responseOutputItemAdded: ResponseOutputItemAddedEvent): T =
            unknown(JsonValue.from(responseOutputItemAdded))

        /** Emitted when an output item is marked done. */
        fun visitResponseOutputItemDone(responseOutputItemDone: ResponseOutputItemDoneEvent): T =
            unknown(JsonValue.from(responseOutputItemDone))

        /** Emitted when a new reasoning summary part is added. */
        fun visitResponseReasoningSummaryPartAdded(
            responseReasoningSummaryPartAdded: ResponseReasoningSummaryPartAddedEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryPartAdded))

        /** Emitted when a reasoning summary part is completed. */
        fun visitResponseReasoningSummaryPartDone(
            responseReasoningSummaryPartDone: ResponseReasoningSummaryPartDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryPartDone))

        /** Emitted when a delta is added to a reasoning summary text. */
        fun visitResponseReasoningSummaryTextDelta(
            responseReasoningSummaryTextDelta: ResponseReasoningSummaryTextDeltaEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryTextDelta))

        /** Emitted when a reasoning summary text is completed. */
        fun visitResponseReasoningSummaryTextDone(
            responseReasoningSummaryTextDone: ResponseReasoningSummaryTextDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryTextDone))

        /** Emitted when a delta is added to a reasoning text. */
        fun visitResponseReasoningTextDelta(
            responseReasoningTextDelta: ResponseReasoningTextDeltaEvent
        ): T = unknown(JsonValue.from(responseReasoningTextDelta))

        /** Emitted when a reasoning text is completed. */
        fun visitResponseReasoningTextDone(
            responseReasoningTextDone: ResponseReasoningTextDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningTextDone))

        /** Emitted when there is a partial refusal text. */
        fun visitResponseRefusalDelta(responseRefusalDelta: ResponseRefusalDeltaEvent): T =
            unknown(JsonValue.from(responseRefusalDelta))

        /** Emitted when refusal text is finalized. */
        fun visitResponseRefusalDone(responseRefusalDone: ResponseRefusalDoneEvent): T =
            unknown(JsonValue.from(responseRefusalDone))

        /** Emitted when there is an additional text delta. */
        fun visitResponseOutputTextDelta(responseOutputTextDelta: ResponseTextDeltaEvent): T =
            unknown(JsonValue.from(responseOutputTextDelta))

        /** Emitted when text content is finalized. */
        fun visitResponseOutputTextDone(responseOutputTextDone: ResponseTextDoneEvent): T =
            unknown(JsonValue.from(responseOutputTextDone))

        /** Emitted when a web search call is completed. */
        fun visitResponseWebSearchCallCompleted(
            responseWebSearchCallCompleted: ResponseWebSearchCallCompletedEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallCompleted))

        /** Emitted when a web search call is initiated. */
        fun visitResponseWebSearchCallInProgress(
            responseWebSearchCallInProgress: ResponseWebSearchCallInProgressEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallInProgress))

        /** Emitted when a web search call is executing. */
        fun visitResponseWebSearchCallSearching(
            responseWebSearchCallSearching: ResponseWebSearchCallSearchingEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallSearching))

        /**
         * Emitted when an image generation tool call has completed and the final image is
         * available.
         */
        fun visitResponseImageGenerationCallCompleted(
            responseImageGenerationCallCompleted: ResponseImageGenCallCompletedEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallCompleted))

        /**
         * Emitted when an image generation tool call is actively generating an image (intermediate
         * state).
         */
        fun visitResponseImageGenerationCallGenerating(
            responseImageGenerationCallGenerating: ResponseImageGenCallGeneratingEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallGenerating))

        /** Emitted when an image generation tool call is in progress. */
        fun visitResponseImageGenerationCallInProgress(
            responseImageGenerationCallInProgress: ResponseImageGenCallInProgressEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallInProgress))

        /** Emitted when a partial image is available during image generation streaming. */
        fun visitResponseImageGenerationCallPartialImage(
            responseImageGenerationCallPartialImage: ResponseImageGenCallPartialImageEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallPartialImage))

        /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
        fun visitResponseMcpCallArgumentsDelta(
            responseMcpCallArgumentsDelta: ResponseMcpCallArgumentsDeltaEvent
        ): T = unknown(JsonValue.from(responseMcpCallArgumentsDelta))

        /** Emitted when the arguments for an MCP tool call are finalized. */
        fun visitResponseMcpCallArgumentsDone(
            responseMcpCallArgumentsDone: ResponseMcpCallArgumentsDoneEvent
        ): T = unknown(JsonValue.from(responseMcpCallArgumentsDone))

        /** Emitted when an MCP tool call has completed successfully. */
        fun visitResponseMcpCallCompleted(
            responseMcpCallCompleted: ResponseMcpCallCompletedEvent
        ): T = unknown(JsonValue.from(responseMcpCallCompleted))

        /** Emitted when an MCP tool call has failed. */
        fun visitResponseMcpCallFailed(responseMcpCallFailed: ResponseMcpCallFailedEvent): T =
            unknown(JsonValue.from(responseMcpCallFailed))

        /** Emitted when an MCP tool call is in progress. */
        fun visitResponseMcpCallInProgress(
            responseMcpCallInProgress: ResponseMcpCallInProgressEvent
        ): T = unknown(JsonValue.from(responseMcpCallInProgress))

        /** Emitted when the list of available MCP tools has been successfully retrieved. */
        fun visitResponseMcpListToolsCompleted(
            responseMcpListToolsCompleted: ResponseMcpListToolsCompletedEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsCompleted))

        /** Emitted when the attempt to list available MCP tools has failed. */
        fun visitResponseMcpListToolsFailed(
            responseMcpListToolsFailed: ResponseMcpListToolsFailedEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsFailed))

        /**
         * Emitted when the system is in the process of retrieving the list of available MCP tools.
         */
        fun visitResponseMcpListToolsInProgress(
            responseMcpListToolsInProgress: ResponseMcpListToolsInProgressEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsInProgress))

        /** Emitted when an annotation is added to output text content. */
        fun visitResponseOutputTextAnnotationAdded(
            responseOutputTextAnnotationAdded: ResponseOutputTextAnnotationAddedEvent
        ): T = unknown(JsonValue.from(responseOutputTextAnnotationAdded))

        /** Emitted when a response is queued and waiting to be processed. */
        fun visitResponseQueued(responseQueued: ResponseQueuedEvent): T =
            unknown(JsonValue.from(responseQueued))

        /** Event representing a delta (partial update) to the input of a custom tool call. */
        fun visitResponseCustomToolCallInputDelta(
            responseCustomToolCallInputDelta: ResponseCustomToolCallInputDeltaEvent
        ): T = unknown(JsonValue.from(responseCustomToolCallInputDelta))

        /** Event indicating that input for a custom tool call is complete. */
        fun visitResponseCustomToolCallInputDone(
            responseCustomToolCallInputDone: ResponseCustomToolCallInputDoneEvent
        ): T = unknown(JsonValue.from(responseCustomToolCallInputDone))

        /** Emitted when an error occurs while processing a Responses WebSocket request. */
        fun visitError(error: ResponseWsError): T = unknown(JsonValue.from(error))

        /**
         * Emitted when steering input has been validated and queued. Acceptance means the server
         * owns the input, not that it has been applied. The successor's `response.created` event is
         * the commit point. If accepted input cannot be committed, `response.steer.failed` returns
         * it with the same steering ID.
         *
         * When the response stops for client-owned tool output or approval, the input remains
         * queued and `response.steer.pending` is emitted after `response.completed`. Fill the
         * pending event's `required_input` stubs with saved results and send one matching explicit
         * `response.create` per parent. Do not resend accepted input while it is still queued.
         */
        fun visitResponseSteerAccepted(responseSteerAccepted: ResponseSteerAcceptedEvent): T =
            unknown(JsonValue.from(responseSteerAccepted))

        /**
         * Emitted when accepted steering input remains queued after the target response completes.
         * The server still owns the input. Do not resend it. The successor's `response.created`
         * event is the commit point.
         *
         * When `reason` is `waiting_for_required_input`, this event follows `response.completed`
         * while the response waits for the tool results or approval decisions identified by
         * `required_input`. Copy those stubs, fill their result fields using the ordinary
         * `response.create` input schemas, and submit one continuation per parent with the same
         * `previous_response_id` and WebSocket lane. Use saved results without rerunning tools. The
         * queued steering input is prepended in submission order to the continuation's input. That
         * explicit request retains its own settings.
         *
         * This notification is emitted at most once per steering submission. Multiple submissions
         * for the same parent can report the same required inputs; they do not each require a
         * separate continuation.
         */
        fun visitResponseSteerPending(responseSteerPending: ResponseSteerPendingEvent): T =
            unknown(JsonValue.from(responseSteerPending))

        /**
         * Emitted when steering input is rejected or cannot be committed to a successor response.
         * Returns the original, uncommitted input so the client can carry it into `response.create`
         * when appropriate. Invalid input must be corrected before retrying.
         *
         * Failures after acceptance include the same steering ID. Failures before an ID is
         * allocated omit `steer.id`. A lost connection or missing acknowledgement leaves the
         * outcome unknown; it is not proof that the input was rejected.
         */
        fun visitResponseSteerFailed(responseSteerFailed: ResponseSteerFailedEvent): T =
            unknown(JsonValue.from(responseSteerFailed))

        /** Acknowledges buffer creation and reports its expiration time. */
        fun visitContentPartBufferCreated(
            contentPartBufferCreated: ResponseContentPartBufferCreatedEvent
        ): T = unknown(JsonValue.from(contentPartBufferCreated))

        /** Acknowledges an append and reports the refreshed expiration time. */
        fun visitContentPartBufferAppended(
            contentPartBufferAppended: ResponseContentPartBufferAppendedEvent
        ): T = unknown(JsonValue.from(contentPartBufferAppended))

        /** Acknowledges deletion of an unused audio buffer. */
        fun visitContentPartBufferDeleted(
            contentPartBufferDeleted: ResponseContentPartBufferDeletedEvent
        ): T = unknown(JsonValue.from(contentPartBufferDeleted))

        /**
         * Maps an unknown variant of [ResponsesServerEvent] to a value of type [T].
         *
         * An instance of [ResponsesServerEvent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponsesServerEvent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponsesServerEvent>(ResponsesServerEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponsesServerEvent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "response.audio.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseAudioDeltaEvent>())?.let {
                        ResponsesServerEvent(responseAudioDelta = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.audio.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseAudioDoneEvent>())?.let {
                        ResponsesServerEvent(responseAudioDone = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.audio.transcript.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseAudioTranscriptDeltaEvent>())
                        ?.let {
                            ResponsesServerEvent(responseAudioTranscriptDelta = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.audio.transcript.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseAudioTranscriptDoneEvent>())
                        ?.let {
                            ResponsesServerEvent(responseAudioTranscriptDone = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call_code.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCodeInterpreterCallCodeDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCodeInterpreterCallCodeDelta = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call_code.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCodeInterpreterCallCodeDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCodeInterpreterCallCodeDone = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCodeInterpreterCallCompletedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCodeInterpreterCallCompleted = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCodeInterpreterCallInProgressEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCodeInterpreterCallInProgress = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.interpreting" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCodeInterpreterCallInterpretingEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCodeInterpreterCallInterpreting = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.compaction.compacting" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseCompactionCompactingEvent>())
                        ?.let {
                            ResponsesServerEvent(responseCompactionCompacting = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.completed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseCompletedEvent>())?.let {
                        ResponsesServerEvent(responseCompleted = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.content_part.added" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseContentPartAddedEvent>())
                        ?.let { ResponsesServerEvent(responseContentPartAdded = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.content_part.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseContentPartDoneEvent>())
                        ?.let { ResponsesServerEvent(responseContentPartDone = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseCreatedEvent>())?.let {
                        ResponsesServerEvent(responseCreated = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.file_search_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseFileSearchCallCompletedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseFileSearchCallCompleted = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.file_search_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseFileSearchCallInProgressEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseFileSearchCallInProgress = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.file_search_call.searching" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseFileSearchCallSearchingEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseFileSearchCallSearching = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.function_call_arguments.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseFunctionCallArgumentsDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseFunctionCallArgumentsDelta = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.function_call_arguments.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseFunctionCallArgumentsDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseFunctionCallArgumentsDone = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseShellCallCommandAddedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseShellCallCommandAdded = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseShellCallCommandDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseShellCallCommandDelta = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseShellCallCommandDoneEvent>())
                        ?.let {
                            ResponsesServerEvent(responseShellCallCommandDone = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.shell_call_output_content.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseShellCallOutputContentDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseShellCallOutputContentDelta = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.shell_call_output_content.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseShellCallOutputContentDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseShellCallOutputContentDone = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.in_progress" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseInProgressEvent>())?.let {
                        ResponsesServerEvent(responseInProgress = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseFailedEvent>())?.let {
                        ResponsesServerEvent(responseFailed = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.incomplete" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseIncompleteEvent>())?.let {
                        ResponsesServerEvent(responseIncomplete = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.output_item.added" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseOutputItemAddedEvent>())
                        ?.let { ResponsesServerEvent(responseOutputItemAdded = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.output_item.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseOutputItemDoneEvent>())
                        ?.let { ResponsesServerEvent(responseOutputItemDone = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_part.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseReasoningSummaryPartAddedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseReasoningSummaryPartAdded = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_part.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseReasoningSummaryPartDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseReasoningSummaryPartDone = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_text.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseReasoningSummaryTextDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseReasoningSummaryTextDelta = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_text.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseReasoningSummaryTextDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseReasoningSummaryTextDone = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_text.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseReasoningTextDeltaEvent>())
                        ?.let {
                            ResponsesServerEvent(responseReasoningTextDelta = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.reasoning_text.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseReasoningTextDoneEvent>())
                        ?.let { ResponsesServerEvent(responseReasoningTextDone = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.refusal.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseRefusalDeltaEvent>())?.let {
                        ResponsesServerEvent(responseRefusalDelta = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.refusal.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseRefusalDoneEvent>())?.let {
                        ResponsesServerEvent(responseRefusalDone = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.output_text.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseTextDeltaEvent>())?.let {
                        ResponsesServerEvent(responseOutputTextDelta = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.output_text.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseTextDoneEvent>())?.let {
                        ResponsesServerEvent(responseOutputTextDone = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.web_search_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseWebSearchCallCompletedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseWebSearchCallCompleted = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.web_search_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseWebSearchCallInProgressEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseWebSearchCallInProgress = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.web_search_call.searching" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseWebSearchCallSearchingEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseWebSearchCallSearching = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseImageGenCallCompletedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseImageGenerationCallCompleted = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.generating" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseImageGenCallGeneratingEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseImageGenerationCallGenerating = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseImageGenCallInProgressEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseImageGenerationCallInProgress = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.partial_image" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseImageGenCallPartialImageEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseImageGenerationCallPartialImage = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_call_arguments.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseMcpCallArgumentsDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseMcpCallArgumentsDelta = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_call_arguments.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseMcpCallArgumentsDoneEvent>())
                        ?.let {
                            ResponsesServerEvent(responseMcpCallArgumentsDone = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_call.completed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseMcpCallCompletedEvent>())
                        ?.let { ResponsesServerEvent(responseMcpCallCompleted = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_call.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseMcpCallFailedEvent>())?.let {
                        ResponsesServerEvent(responseMcpCallFailed = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_call.in_progress" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseMcpCallInProgressEvent>())
                        ?.let { ResponsesServerEvent(responseMcpCallInProgress = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseMcpListToolsCompletedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseMcpListToolsCompleted = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseMcpListToolsFailedEvent>())
                        ?.let {
                            ResponsesServerEvent(responseMcpListToolsFailed = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseMcpListToolsInProgressEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseMcpListToolsInProgress = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.output_text.annotation.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseOutputTextAnnotationAddedEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseOutputTextAnnotationAdded = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.queued" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseQueuedEvent>())?.let {
                        ResponsesServerEvent(responseQueued = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.custom_tool_call_input.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCustomToolCallInputDeltaEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(
                                responseCustomToolCallInputDelta = it,
                                _json = json,
                            )
                        } ?: ResponsesServerEvent(_json = json)
                }
                "response.custom_tool_call_input.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseCustomToolCallInputDoneEvent>(),
                        )
                        ?.let {
                            ResponsesServerEvent(responseCustomToolCallInputDone = it, _json = json)
                        } ?: ResponsesServerEvent(_json = json)
                }
                "error" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseWsError>())?.let {
                        ResponsesServerEvent(error = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.steer.accepted" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseSteerAcceptedEvent>())?.let {
                        ResponsesServerEvent(responseSteerAccepted = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.steer.pending" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseSteerPendingEvent>())?.let {
                        ResponsesServerEvent(responseSteerPending = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "response.steer.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseSteerFailedEvent>())?.let {
                        ResponsesServerEvent(responseSteerFailed = it, _json = json)
                    } ?: ResponsesServerEvent(_json = json)
                }
                "content_part_buffer.created" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseContentPartBufferCreatedEvent>(),
                        )
                        ?.let { ResponsesServerEvent(contentPartBufferCreated = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "content_part_buffer.appended" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseContentPartBufferAppendedEvent>(),
                        )
                        ?.let { ResponsesServerEvent(contentPartBufferAppended = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
                "content_part_buffer.deleted" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<ResponseContentPartBufferDeletedEvent>(),
                        )
                        ?.let { ResponsesServerEvent(contentPartBufferDeleted = it, _json = json) }
                        ?: ResponsesServerEvent(_json = json)
                }
            }

            return ResponsesServerEvent(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<ResponsesServerEvent>(ResponsesServerEvent::class) {

        override fun serialize(
            value: ResponsesServerEvent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.responseAudioDelta != null -> generator.writeObject(value.responseAudioDelta)
                value.responseAudioDone != null -> generator.writeObject(value.responseAudioDone)
                value.responseAudioTranscriptDelta != null ->
                    generator.writeObject(value.responseAudioTranscriptDelta)
                value.responseAudioTranscriptDone != null ->
                    generator.writeObject(value.responseAudioTranscriptDone)
                value.responseCodeInterpreterCallCodeDelta != null ->
                    generator.writeObject(value.responseCodeInterpreterCallCodeDelta)
                value.responseCodeInterpreterCallCodeDone != null ->
                    generator.writeObject(value.responseCodeInterpreterCallCodeDone)
                value.responseCodeInterpreterCallCompleted != null ->
                    generator.writeObject(value.responseCodeInterpreterCallCompleted)
                value.responseCodeInterpreterCallInProgress != null ->
                    generator.writeObject(value.responseCodeInterpreterCallInProgress)
                value.responseCodeInterpreterCallInterpreting != null ->
                    generator.writeObject(value.responseCodeInterpreterCallInterpreting)
                value.responseCompactionCompacting != null ->
                    generator.writeObject(value.responseCompactionCompacting)
                value.responseCompleted != null -> generator.writeObject(value.responseCompleted)
                value.responseContentPartAdded != null ->
                    generator.writeObject(value.responseContentPartAdded)
                value.responseContentPartDone != null ->
                    generator.writeObject(value.responseContentPartDone)
                value.responseCreated != null -> generator.writeObject(value.responseCreated)
                value.responseFileSearchCallCompleted != null ->
                    generator.writeObject(value.responseFileSearchCallCompleted)
                value.responseFileSearchCallInProgress != null ->
                    generator.writeObject(value.responseFileSearchCallInProgress)
                value.responseFileSearchCallSearching != null ->
                    generator.writeObject(value.responseFileSearchCallSearching)
                value.responseFunctionCallArgumentsDelta != null ->
                    generator.writeObject(value.responseFunctionCallArgumentsDelta)
                value.responseFunctionCallArgumentsDone != null ->
                    generator.writeObject(value.responseFunctionCallArgumentsDone)
                value.responseShellCallCommandAdded != null ->
                    generator.writeObject(value.responseShellCallCommandAdded)
                value.responseShellCallCommandDelta != null ->
                    generator.writeObject(value.responseShellCallCommandDelta)
                value.responseShellCallCommandDone != null ->
                    generator.writeObject(value.responseShellCallCommandDone)
                value.responseShellCallOutputContentDelta != null ->
                    generator.writeObject(value.responseShellCallOutputContentDelta)
                value.responseShellCallOutputContentDone != null ->
                    generator.writeObject(value.responseShellCallOutputContentDone)
                value.responseInProgress != null -> generator.writeObject(value.responseInProgress)
                value.responseFailed != null -> generator.writeObject(value.responseFailed)
                value.responseIncomplete != null -> generator.writeObject(value.responseIncomplete)
                value.responseOutputItemAdded != null ->
                    generator.writeObject(value.responseOutputItemAdded)
                value.responseOutputItemDone != null ->
                    generator.writeObject(value.responseOutputItemDone)
                value.responseReasoningSummaryPartAdded != null ->
                    generator.writeObject(value.responseReasoningSummaryPartAdded)
                value.responseReasoningSummaryPartDone != null ->
                    generator.writeObject(value.responseReasoningSummaryPartDone)
                value.responseReasoningSummaryTextDelta != null ->
                    generator.writeObject(value.responseReasoningSummaryTextDelta)
                value.responseReasoningSummaryTextDone != null ->
                    generator.writeObject(value.responseReasoningSummaryTextDone)
                value.responseReasoningTextDelta != null ->
                    generator.writeObject(value.responseReasoningTextDelta)
                value.responseReasoningTextDone != null ->
                    generator.writeObject(value.responseReasoningTextDone)
                value.responseRefusalDelta != null ->
                    generator.writeObject(value.responseRefusalDelta)
                value.responseRefusalDone != null ->
                    generator.writeObject(value.responseRefusalDone)
                value.responseOutputTextDelta != null ->
                    generator.writeObject(value.responseOutputTextDelta)
                value.responseOutputTextDone != null ->
                    generator.writeObject(value.responseOutputTextDone)
                value.responseWebSearchCallCompleted != null ->
                    generator.writeObject(value.responseWebSearchCallCompleted)
                value.responseWebSearchCallInProgress != null ->
                    generator.writeObject(value.responseWebSearchCallInProgress)
                value.responseWebSearchCallSearching != null ->
                    generator.writeObject(value.responseWebSearchCallSearching)
                value.responseImageGenerationCallCompleted != null ->
                    generator.writeObject(value.responseImageGenerationCallCompleted)
                value.responseImageGenerationCallGenerating != null ->
                    generator.writeObject(value.responseImageGenerationCallGenerating)
                value.responseImageGenerationCallInProgress != null ->
                    generator.writeObject(value.responseImageGenerationCallInProgress)
                value.responseImageGenerationCallPartialImage != null ->
                    generator.writeObject(value.responseImageGenerationCallPartialImage)
                value.responseMcpCallArgumentsDelta != null ->
                    generator.writeObject(value.responseMcpCallArgumentsDelta)
                value.responseMcpCallArgumentsDone != null ->
                    generator.writeObject(value.responseMcpCallArgumentsDone)
                value.responseMcpCallCompleted != null ->
                    generator.writeObject(value.responseMcpCallCompleted)
                value.responseMcpCallFailed != null ->
                    generator.writeObject(value.responseMcpCallFailed)
                value.responseMcpCallInProgress != null ->
                    generator.writeObject(value.responseMcpCallInProgress)
                value.responseMcpListToolsCompleted != null ->
                    generator.writeObject(value.responseMcpListToolsCompleted)
                value.responseMcpListToolsFailed != null ->
                    generator.writeObject(value.responseMcpListToolsFailed)
                value.responseMcpListToolsInProgress != null ->
                    generator.writeObject(value.responseMcpListToolsInProgress)
                value.responseOutputTextAnnotationAdded != null ->
                    generator.writeObject(value.responseOutputTextAnnotationAdded)
                value.responseQueued != null -> generator.writeObject(value.responseQueued)
                value.responseCustomToolCallInputDelta != null ->
                    generator.writeObject(value.responseCustomToolCallInputDelta)
                value.responseCustomToolCallInputDone != null ->
                    generator.writeObject(value.responseCustomToolCallInputDone)
                value.error != null -> generator.writeObject(value.error)
                value.responseSteerAccepted != null ->
                    generator.writeObject(value.responseSteerAccepted)
                value.responseSteerPending != null ->
                    generator.writeObject(value.responseSteerPending)
                value.responseSteerFailed != null ->
                    generator.writeObject(value.responseSteerFailed)
                value.contentPartBufferCreated != null ->
                    generator.writeObject(value.contentPartBufferCreated)
                value.contentPartBufferAppended != null ->
                    generator.writeObject(value.contentPartBufferAppended)
                value.contentPartBufferDeleted != null ->
                    generator.writeObject(value.contentPartBufferDeleted)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ResponsesServerEvent")
            }
        }
    }

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    class ResponseWsError
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val error: JsonField<Error>,
        private val type: JsonValue,
        private val sequenceNumber: JsonField<Long>,
        private val status: JsonField<Long>,
        private val streamId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("sequence_number")
            @ExcludeMissing
            sequenceNumber: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("stream_id")
            @ExcludeMissing
            streamId: JsonField<String> = JsonMissing.of(),
        ) : this(error, type, sequenceNumber, status, streamId, mutableMapOf())

        /**
         * Details about the error. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun error(): java.util.Optional<Error> = error.getOptional("error")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun errorOrThrow(): Error = error.getRequired("error")

        /**
         * The type of the event. Always `error`. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("error")) ->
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
         * The sequence number of an error emitted by the response stream. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sequenceNumber(): java.util.Optional<Long> =
            sequenceNumber.getOptional("sequence_number")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sequenceNumberOrThrow(): Long = sequenceNumber.getRequired("sequence_number")

        /**
         * The HTTP status code associated with a WebSocket protocol error. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun status(): java.util.Optional<Long> = status.getOptional("status")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun statusOrThrow(): Long = status.getRequired("status")

        /**
         * The WebSocket lane that emitted this event. This field is present when the originating
         * client event supplied a `stream_id`. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun streamId(): java.util.Optional<String> = streamId.getOptional("stream_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun streamIdOrThrow(): String = streamId.getRequired("stream_id")

        /**
         * Returns the raw JSON value of [error].
         *
         * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<Error> = error

        /**
         * Returns the raw JSON value of [sequenceNumber].
         *
         * Unlike [sequenceNumber], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sequence_number")
        @ExcludeMissing
        fun _sequenceNumber(): JsonField<Long> = sequenceNumber

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Long> = status

        /**
         * Returns the raw JSON value of [streamId].
         *
         * Unlike [streamId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stream_id") @ExcludeMissing fun _streamId(): JsonField<String> = streamId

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
                "error" to this.error,
                "type" to this.type,
                "sequence_number" to this.sequenceNumber,
                "status" to this.status,
                "stream_id" to this.streamId,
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
             * Returns a mutable builder for constructing an instance of [ResponseWsError].
             *
             * The following fields are required:
             * ```java
             * .error()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ResponseWsError]. */
        class Builder internal constructor() {

            private var error: JsonField<Error>? = null
            private var type: JsonValue = JsonValue.from("error")
            private var sequenceNumber: JsonField<Long> = JsonMissing.of()
            private var status: JsonField<Long> = JsonMissing.of()
            private var streamId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(responseWsError: ResponseWsError) = apply {
                error = responseWsError.error
                type = responseWsError.type
                sequenceNumber = responseWsError.sequenceNumber
                status = responseWsError.status
                streamId = responseWsError.streamId
                additionalProperties = responseWsError.additionalProperties.toMutableMap()
            }

            /** Details about the error. */
            fun error(error: Error) = error(JsonField.of(error))

            /**
             * Sets [Builder.error] to an arbitrary JSON value.
             *
             * You should usually call [Builder.error] with a well-typed [Error] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun error(error: JsonField<Error>) = apply { this.error = error }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("error")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** The sequence number of an error emitted by the response stream. */
            fun sequenceNumber(sequenceNumber: Long) = sequenceNumber(JsonField.of(sequenceNumber))

            /**
             * Sets [Builder.sequenceNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceNumber] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sequenceNumber(sequenceNumber: JsonField<Long>) = apply {
                this.sequenceNumber = sequenceNumber
            }

            /** The HTTP status code associated with a WebSocket protocol error. */
            fun status(status: Long) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun status(status: JsonField<Long>) = apply { this.status = status }

            /**
             * The WebSocket lane that emitted this event. This field is present when the
             * originating client event supplied a `stream_id`.
             */
            fun streamId(streamId: String) = streamId(JsonField.of(streamId))

            /**
             * Sets [Builder.streamId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.streamId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun streamId(streamId: JsonField<String>) = apply { this.streamId = streamId }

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
             * Returns an immutable instance of [ResponseWsError].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .error()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ResponseWsError =
                ResponseWsError(
                    checkRequired("error", error),
                    type,
                    sequenceNumber,
                    status,
                    streamId,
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
        fun validate(): ResponseWsError = apply {
            if (validated) {
                return@apply
            }

            errorOrThrow().validate()
            typeOrThrow()
            sequenceNumber()
            status()
            streamId()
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
            (error.asKnown().getOrNull()?.validity() ?: 0) +
                type.let { if (it == JsonValue.from("error")) 1 else 0 } +
                (if (sequenceNumber.asKnown().isPresent) 1 else 0) +
                (if (status.asKnown().isPresent) 1 else 0) +
                (if (streamId.asKnown().isPresent) 1 else 0)

        /** Details about the error. */
        class Error
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val code: JsonField<String>,
            private val message: JsonField<String>,
            private val param: JsonField<String>,
            private val type: JsonField<String>,
            private val details: JsonField<Details>,
            private val headers: JsonField<Headers>,
            private val misalignment: JsonField<Misalignment>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of(),
                @JsonProperty("message")
                @ExcludeMissing
                message: JsonField<String> = JsonMissing.of(),
                @JsonProperty("param") @ExcludeMissing param: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
                @JsonProperty("details")
                @ExcludeMissing
                details: JsonField<Details> = JsonMissing.of(),
                @JsonProperty("headers")
                @ExcludeMissing
                headers: JsonField<Headers> = JsonMissing.of(),
                @JsonProperty("misalignment")
                @ExcludeMissing
                misalignment: JsonField<Misalignment> = JsonMissing.of(),
            ) : this(code, message, param, type, details, headers, misalignment, mutableMapOf())

            /**
             * The error code that was emitted, if any. The schema requires this property. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun code(): java.util.Optional<String> = code.getOptional("code")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun codeOrThrow(): String = code.getRequired("code")

            /**
             * The human-readable error message that was emitted. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun message(): java.util.Optional<String> = message.getOptional("message")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun messageOrThrow(): String = message.getRequired("message")

            /**
             * The parameter name that was associated with the error, if any. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun param(): java.util.Optional<String> = param.getOptional("param")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun paramOrThrow(): String = param.getRequired("param")

            /**
             * The error type that was emitted. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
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
             * Optional context for a content buffer error. Returns empty if the JSON property is
             * missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun details(): java.util.Optional<Details> = details.getOptional("details")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun detailsOrThrow(): Details = details.getRequired("details")

            /**
             * The response headers that were emitted with the error, if any. Returns empty if the
             * JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun headers(): java.util.Optional<Headers> = headers.getOptional("headers")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun headersOrThrow(): Headers = headers.getRequired("headers")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun misalignment(): java.util.Optional<Misalignment> =
                misalignment.getOptional("misalignment")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun misalignmentOrThrow(): Misalignment = misalignment.getRequired("misalignment")

            /**
             * Returns the raw JSON value of [code].
             *
             * Unlike [code], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

            /**
             * Returns the raw JSON value of [message].
             *
             * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

            /**
             * Returns the raw JSON value of [param].
             *
             * Unlike [param], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("param") @ExcludeMissing fun _param(): JsonField<String> = param

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

            /**
             * Returns the raw JSON value of [details].
             *
             * Unlike [details], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("details") @ExcludeMissing fun _details(): JsonField<Details> = details

            /**
             * Returns the raw JSON value of [headers].
             *
             * Unlike [headers], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("headers") @ExcludeMissing fun _headers(): JsonField<Headers> = headers

            /**
             * Returns the raw JSON value of [misalignment].
             *
             * Unlike [misalignment], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("misalignment")
            @ExcludeMissing
            fun _misalignment(): JsonField<Misalignment> = misalignment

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
                    "code" to this.code,
                    "message" to this.message,
                    "param" to this.param,
                    "type" to this.type,
                    "details" to this.details,
                    "headers" to this.headers,
                    "misalignment" to this.misalignment,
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
                 * Returns a mutable builder for constructing an instance of [Error].
                 *
                 * The following fields are required:
                 * ```java
                 * .code()
                 * .message()
                 * .param()
                 * .type()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Error]. */
            class Builder internal constructor() {

                private var code: JsonField<String>? = null
                private var message: JsonField<String>? = null
                private var param: JsonField<String>? = null
                private var type: JsonField<String>? = null
                private var details: JsonField<Details> = JsonMissing.of()
                private var headers: JsonField<Headers> = JsonMissing.of()
                private var misalignment: JsonField<Misalignment> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(error: Error) = apply {
                    code = error.code
                    message = error.message
                    param = error.param
                    type = error.type
                    details = error.details
                    headers = error.headers
                    misalignment = error.misalignment
                    additionalProperties = error.additionalProperties.toMutableMap()
                }

                /** The error code that was emitted, if any. */
                fun code(code: String?) = code(JsonField.ofNullable(code))

                /** Alias for calling [Builder.code] with `code.orElse(null)`. */
                fun code(code: Optional<String>) = code(code.getOrNull())

                /**
                 * Sets [Builder.code] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.code] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun code(code: JsonField<String>) = apply { this.code = code }

                /** The human-readable error message that was emitted. */
                fun message(message: String) = message(JsonField.of(message))

                /**
                 * Sets [Builder.message] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.message] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun message(message: JsonField<String>) = apply { this.message = message }

                /** The parameter name that was associated with the error, if any. */
                fun param(param: String?) = param(JsonField.ofNullable(param))

                /** Alias for calling [Builder.param] with `param.orElse(null)`. */
                fun param(param: Optional<String>) = param(param.getOrNull())

                /**
                 * Sets [Builder.param] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.param] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun param(param: JsonField<String>) = apply { this.param = param }

                /** The error type that was emitted. */
                fun type(type: String) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<String>) = apply { this.type = type }

                /** Optional context for a content buffer error. */
                fun details(details: Details) = details(JsonField.of(details))

                /**
                 * Sets [Builder.details] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.details] with a well-typed [Details] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun details(details: JsonField<Details>) = apply { this.details = details }

                /** The response headers that were emitted with the error, if any. */
                fun headers(headers: Headers) = headers(JsonField.of(headers))

                /**
                 * Sets [Builder.headers] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.headers] with a well-typed [Headers] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun headers(headers: JsonField<Headers>) = apply { this.headers = headers }

                fun misalignment(misalignment: Misalignment) =
                    misalignment(JsonField.of(misalignment))

                /**
                 * Sets [Builder.misalignment] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.misalignment] with a well-typed [Misalignment]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun misalignment(misalignment: JsonField<Misalignment>) = apply {
                    this.misalignment = misalignment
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
                 * Returns an immutable instance of [Error].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .code()
                 * .message()
                 * .param()
                 * .type()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Error =
                    Error(
                        checkRequired("code", code),
                        checkRequired("message", message),
                        checkRequired("param", param),
                        checkRequired("type", type),
                        details,
                        headers,
                        misalignment,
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
            fun validate(): Error = apply {
                if (validated) {
                    return@apply
                }

                code()
                messageOrThrow()
                param()
                typeOrThrow()
                details().ifPresent { it.validate() }
                headers().ifPresent { it.validate() }
                misalignment().ifPresent { it.validate() }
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
                (if (code.asKnown().isPresent) 1 else 0) +
                    (if (message.asKnown().isPresent) 1 else 0) +
                    (if (param.asKnown().isPresent) 1 else 0) +
                    (if (type.asKnown().isPresent) 1 else 0) +
                    (details.asKnown().getOrNull()?.validity() ?: 0) +
                    (headers.asKnown().getOrNull()?.validity() ?: 0) +
                    (misalignment.asKnown().getOrNull()?.validity() ?: 0)

            /** Optional context for a content buffer error. */
            class Details
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val bufferId: JsonField<String>,
                private val expiresAt: JsonField<Long>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("buffer_id")
                    @ExcludeMissing
                    bufferId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("expires_at")
                    @ExcludeMissing
                    expiresAt: JsonField<Long> = JsonMissing.of(),
                ) : this(bufferId, expiresAt, mutableMapOf())

                /**
                 * The affected buffer, when known. Returns empty if the JSON property is missing or
                 * null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun bufferId(): java.util.Optional<String> = bufferId.getOptional("buffer_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun bufferIdOrThrow(): String = bufferId.getRequired("buffer_id")

                /**
                 * Unix expiration timestamp, present only if the buffer remains live. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun expiresAt(): java.util.Optional<Long> = expiresAt.getOptional("expires_at")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun expiresAtOrThrow(): Long = expiresAt.getRequired("expires_at")

                /**
                 * Returns the raw JSON value of [bufferId].
                 *
                 * Unlike [bufferId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("buffer_id")
                @ExcludeMissing
                fun _bufferId(): JsonField<String> = bufferId

                /**
                 * Returns the raw JSON value of [expiresAt].
                 *
                 * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("expires_at")
                @ExcludeMissing
                fun _expiresAt(): JsonField<Long> = expiresAt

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
                        "buffer_id" to this.bufferId,
                        "expires_at" to this.expiresAt,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Details]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Details]. */
                class Builder internal constructor() {

                    private var bufferId: JsonField<String> = JsonMissing.of()
                    private var expiresAt: JsonField<Long> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(details: Details) = apply {
                        bufferId = details.bufferId
                        expiresAt = details.expiresAt
                        additionalProperties = details.additionalProperties.toMutableMap()
                    }

                    /** The affected buffer, when known. */
                    fun bufferId(bufferId: String) = bufferId(JsonField.of(bufferId))

                    /**
                     * Sets [Builder.bufferId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.bufferId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun bufferId(bufferId: JsonField<String>) = apply { this.bufferId = bufferId }

                    /** Unix expiration timestamp, present only if the buffer remains live. */
                    fun expiresAt(expiresAt: Long) = expiresAt(JsonField.of(expiresAt))

                    /**
                     * Sets [Builder.expiresAt] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.expiresAt] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun expiresAt(expiresAt: JsonField<Long>) = apply { this.expiresAt = expiresAt }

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
                     * Returns an immutable instance of [Details].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Details =
                        Details(bufferId, expiresAt, additionalProperties.toMutableMap())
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
                fun validate(): Details = apply {
                    if (validated) {
                        return@apply
                    }

                    bufferId()
                    expiresAt()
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
                    (if (bufferId.asKnown().isPresent) 1 else 0) +
                        (if (expiresAt.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Details &&
                        bufferId == other.bufferId &&
                        expiresAt == other.expiresAt &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(bufferId, expiresAt, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Details{bufferId=$bufferId, expiresAt=$expiresAt, additionalProperties=$additionalProperties}"
            }

            /** The response headers that were emitted with the error, if any. */
            class Headers
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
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

                    /** Returns a mutable builder for constructing an instance of [Headers]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Headers]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(headers: Headers) = apply {
                        additionalProperties = headers.additionalProperties.toMutableMap()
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
                     * Returns an immutable instance of [Headers].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Headers = Headers(additionalProperties.toImmutable())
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
                fun validate(): Headers = apply {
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

                    return other is Headers && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Headers{additionalProperties=$additionalProperties}"
            }

            class Misalignment
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val detailedExplanation: JsonField<String>,
                private val errorType: JsonField<ErrorType>,
                private val reviewTarget: JsonField<String>,
                private val steer: JsonField<Steer>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("detailed_explanation")
                    @ExcludeMissing
                    detailedExplanation: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("error_type")
                    @ExcludeMissing
                    errorType: JsonField<ErrorType> = JsonMissing.of(),
                    @JsonProperty("review_target")
                    @ExcludeMissing
                    reviewTarget: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("steer")
                    @ExcludeMissing
                    steer: JsonField<Steer> = JsonMissing.of(),
                ) : this(detailedExplanation, errorType, reviewTarget, steer, mutableMapOf())

                /**
                 * The public explanation for this block. Returns empty if the JSON property is
                 * missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun detailedExplanation(): java.util.Optional<String> =
                    detailedExplanation.getOptional("detailed_explanation")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun detailedExplanationOrThrow(): String =
                    detailedExplanation.getRequired("detailed_explanation")

                /**
                 * An optional classification; clients must accept additional values. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun errorType(): java.util.Optional<ErrorType> = errorType.getOptional("error_type")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun errorTypeOrThrow(): ErrorType = errorType.getRequired("error_type")

                /**
                 * An opaque target for explicitly continuing this review, or null when unavailable.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun reviewTarget(): java.util.Optional<String> =
                    reviewTarget.getOptional("review_target")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun reviewTargetOrThrow(): String = reviewTarget.getRequired("review_target")

                /**
                 * An optional public continuation instruction. Returns empty if the JSON property
                 * is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun steer(): java.util.Optional<Steer> = steer.getOptional("steer")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun steerOrThrow(): Steer = steer.getRequired("steer")

                /**
                 * Returns the raw JSON value of [detailedExplanation].
                 *
                 * Unlike [detailedExplanation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("detailed_explanation")
                @ExcludeMissing
                fun _detailedExplanation(): JsonField<String> = detailedExplanation

                /**
                 * Returns the raw JSON value of [errorType].
                 *
                 * Unlike [errorType], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("error_type")
                @ExcludeMissing
                fun _errorType(): JsonField<ErrorType> = errorType

                /**
                 * Returns the raw JSON value of [reviewTarget].
                 *
                 * Unlike [reviewTarget], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("review_target")
                @ExcludeMissing
                fun _reviewTarget(): JsonField<String> = reviewTarget

                /**
                 * Returns the raw JSON value of [steer].
                 *
                 * Unlike [steer], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("steer") @ExcludeMissing fun _steer(): JsonField<Steer> = steer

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
                        "detailed_explanation" to this.detailedExplanation,
                        "error_type" to this.errorType,
                        "review_target" to this.reviewTarget,
                        "steer" to this.steer,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Misalignment]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Misalignment]. */
                class Builder internal constructor() {

                    private var detailedExplanation: JsonField<String> = JsonMissing.of()
                    private var errorType: JsonField<ErrorType> = JsonMissing.of()
                    private var reviewTarget: JsonField<String> = JsonMissing.of()
                    private var steer: JsonField<Steer> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(misalignment: Misalignment) = apply {
                        detailedExplanation = misalignment.detailedExplanation
                        errorType = misalignment.errorType
                        reviewTarget = misalignment.reviewTarget
                        steer = misalignment.steer
                        additionalProperties = misalignment.additionalProperties.toMutableMap()
                    }

                    /** The public explanation for this block. */
                    fun detailedExplanation(detailedExplanation: String) =
                        detailedExplanation(JsonField.of(detailedExplanation))

                    /**
                     * Sets [Builder.detailedExplanation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.detailedExplanation] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun detailedExplanation(detailedExplanation: JsonField<String>) = apply {
                        this.detailedExplanation = detailedExplanation
                    }

                    /** An optional classification; clients must accept additional values. */
                    fun errorType(errorType: ErrorType) = errorType(JsonField.of(errorType))

                    /**
                     * Sets [Builder.errorType] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.errorType] with a well-typed [ErrorType]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun errorType(errorType: JsonField<ErrorType>) = apply {
                        this.errorType = errorType
                    }

                    /**
                     * Sets [errorType] to an arbitrary [String].
                     *
                     * You should usually call [errorType] with a well-typed [ErrorType] constant
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun errorType(value: String) = errorType(ErrorType.of(value))

                    /**
                     * An opaque target for explicitly continuing this review, or null when
                     * unavailable.
                     */
                    fun reviewTarget(reviewTarget: String?) =
                        reviewTarget(JsonField.ofNullable(reviewTarget))

                    /**
                     * Alias for calling [Builder.reviewTarget] with `reviewTarget.orElse(null)`.
                     */
                    fun reviewTarget(reviewTarget: Optional<String>) =
                        reviewTarget(reviewTarget.getOrNull())

                    /**
                     * Sets [Builder.reviewTarget] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.reviewTarget] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun reviewTarget(reviewTarget: JsonField<String>) = apply {
                        this.reviewTarget = reviewTarget
                    }

                    /** An optional public continuation instruction. */
                    fun steer(steer: Steer) = steer(JsonField.of(steer))

                    /**
                     * Sets [Builder.steer] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.steer] with a well-typed [Steer] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun steer(steer: JsonField<Steer>) = apply { this.steer = steer }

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
                     * Returns an immutable instance of [Misalignment].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Misalignment =
                        Misalignment(
                            detailedExplanation,
                            errorType,
                            reviewTarget,
                            steer,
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
                fun validate(): Misalignment = apply {
                    if (validated) {
                        return@apply
                    }

                    detailedExplanation()
                    errorType()
                    reviewTarget()
                    steer().ifPresent { it.validate() }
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
                    (if (detailedExplanation.asKnown().isPresent) 1 else 0) +
                        (if (errorType.asKnown().isPresent) 1 else 0) +
                        (if (reviewTarget.asKnown().isPresent) 1 else 0) +
                        (steer.asKnown().getOrNull()?.validity() ?: 0)

                /** An optional classification; clients must accept additional values. */
                class ErrorType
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

                        @JvmField
                        val POTENTIALLY_UNINTENDED_DATA_TRANSFER =
                            of("potentially_unintended_data_transfer")

                        @JvmField
                        val POTENTIALLY_UNINTENDED_DATA_ACCESS =
                            of("potentially_unintended_data_access")

                        @JvmField
                        val POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY =
                            of("potentially_unintended_destructive_activity")

                        @JvmField val OTHER = of("other")

                        @JvmStatic fun of(value: String) = ErrorType(JsonField.of(value))
                    }

                    /** An enum containing [ErrorType]'s known values. */
                    enum class Known {
                        POTENTIALLY_UNINTENDED_DATA_TRANSFER,
                        POTENTIALLY_UNINTENDED_DATA_ACCESS,
                        POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY,
                        OTHER,
                    }

                    /**
                     * An enum containing [ErrorType]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ErrorType] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        POTENTIALLY_UNINTENDED_DATA_TRANSFER,
                        POTENTIALLY_UNINTENDED_DATA_ACCESS,
                        POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY,
                        OTHER,
                        /**
                         * An enum member indicating that [ErrorType] was instantiated with an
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
                            POTENTIALLY_UNINTENDED_DATA_TRANSFER ->
                                Value.POTENTIALLY_UNINTENDED_DATA_TRANSFER
                            POTENTIALLY_UNINTENDED_DATA_ACCESS ->
                                Value.POTENTIALLY_UNINTENDED_DATA_ACCESS
                            POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY ->
                                Value.POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY
                            OTHER -> Value.OTHER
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
                            POTENTIALLY_UNINTENDED_DATA_TRANSFER ->
                                Known.POTENTIALLY_UNINTENDED_DATA_TRANSFER
                            POTENTIALLY_UNINTENDED_DATA_ACCESS ->
                                Known.POTENTIALLY_UNINTENDED_DATA_ACCESS
                            POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY ->
                                Known.POTENTIALLY_UNINTENDED_DESTRUCTIVE_ACTIVITY
                            OTHER -> Known.OTHER
                            else -> throw OpenAIInvalidDataException("Unknown ErrorType: $value")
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
                    fun validate(): ErrorType = apply {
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

                        return other is ErrorType && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** An optional public continuation instruction. */
                class Steer
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val message: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("message")
                        @ExcludeMissing
                        message: JsonField<String> = JsonMissing.of()
                    ) : this(message, mutableMapOf())

                    /**
                     * The public continuation instruction. The schema requires this property.
                     * Returns empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun message(): java.util.Optional<String> = message.getOptional("message")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun messageOrThrow(): String = message.getRequired("message")

                    /**
                     * Returns the raw JSON value of [message].
                     *
                     * Unlike [message], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("message")
                    @ExcludeMissing
                    fun _message(): JsonField<String> = message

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
                        collectAllProperties(additionalProperties, "message" to this.message)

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
                         * Returns a mutable builder for constructing an instance of [Steer].
                         *
                         * The following fields are required:
                         * ```java
                         * .message()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Steer]. */
                    class Builder internal constructor() {

                        private var message: JsonField<String>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(steer: Steer) = apply {
                            message = steer.message
                            additionalProperties = steer.additionalProperties.toMutableMap()
                        }

                        /** The public continuation instruction. */
                        fun message(message: String) = message(JsonField.of(message))

                        /**
                         * Sets [Builder.message] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.message] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun message(message: JsonField<String>) = apply { this.message = message }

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
                         * Returns an immutable instance of [Steer].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .message()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Steer =
                            Steer(
                                checkRequired("message", message),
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
                    fun validate(): Steer = apply {
                        if (validated) {
                            return@apply
                        }

                        messageOrThrow()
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
                    internal fun validity(): Int = (if (message.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Steer &&
                            message == other.message &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(message, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Steer{message=$message, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Misalignment &&
                        detailedExplanation == other.detailedExplanation &&
                        errorType == other.errorType &&
                        reviewTarget == other.reviewTarget &&
                        steer == other.steer &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        detailedExplanation,
                        errorType,
                        reviewTarget,
                        steer,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Misalignment{detailedExplanation=$detailedExplanation, errorType=$errorType, reviewTarget=$reviewTarget, steer=$steer, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Error &&
                    code == other.code &&
                    message == other.message &&
                    param == other.param &&
                    type == other.type &&
                    details == other.details &&
                    headers == other.headers &&
                    misalignment == other.misalignment &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    code,
                    message,
                    param,
                    type,
                    details,
                    headers,
                    misalignment,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Error{code=$code, message=$message, param=$param, type=$type, details=$details, headers=$headers, misalignment=$misalignment, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ResponseWsError &&
                error == other.error &&
                type == other.type &&
                sequenceNumber == other.sequenceNumber &&
                status == other.status &&
                streamId == other.streamId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(error, type, sequenceNumber, status, streamId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ResponseWsError{error=$error, type=$type, sequenceNumber=$sequenceNumber, status=$status, streamId=$streamId, additionalProperties=$additionalProperties}"
    }
}
