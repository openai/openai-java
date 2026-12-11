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
@JsonDeserialize(using = BetaResponsesServerEvent.Deserializer::class)
@JsonSerialize(using = BetaResponsesServerEvent.Serializer::class)
class BetaResponsesServerEvent
private constructor(
    private val responseAudioDelta: BetaResponseAudioDeltaEvent? = null,
    private val responseAudioDone: BetaResponseAudioDoneEvent? = null,
    private val responseAudioTranscriptDelta: BetaResponseAudioTranscriptDeltaEvent? = null,
    private val responseAudioTranscriptDone: BetaResponseAudioTranscriptDoneEvent? = null,
    private val responseCodeInterpreterCallCodeDelta:
        BetaResponseCodeInterpreterCallCodeDeltaEvent? =
        null,
    private val responseCodeInterpreterCallCodeDone: BetaResponseCodeInterpreterCallCodeDoneEvent? =
        null,
    private val responseCodeInterpreterCallCompleted:
        BetaResponseCodeInterpreterCallCompletedEvent? =
        null,
    private val responseCodeInterpreterCallInProgress:
        BetaResponseCodeInterpreterCallInProgressEvent? =
        null,
    private val responseCodeInterpreterCallInterpreting:
        BetaResponseCodeInterpreterCallInterpretingEvent? =
        null,
    private val responseCompactionCompacting: BetaResponseCompactionCompactingEvent? = null,
    private val responseCompleted: BetaResponseCompletedEvent? = null,
    private val responseContentPartAdded: BetaResponseContentPartAddedEvent? = null,
    private val responseContentPartDone: BetaResponseContentPartDoneEvent? = null,
    private val responseCreated: BetaResponseCreatedEvent? = null,
    private val responseFileSearchCallCompleted: BetaResponseFileSearchCallCompletedEvent? = null,
    private val responseFileSearchCallInProgress: BetaResponseFileSearchCallInProgressEvent? = null,
    private val responseFileSearchCallSearching: BetaResponseFileSearchCallSearchingEvent? = null,
    private val responseFunctionCallArgumentsDelta: BetaResponseFunctionCallArgumentsDeltaEvent? =
        null,
    private val responseFunctionCallArgumentsDone: BetaResponseFunctionCallArgumentsDoneEvent? =
        null,
    private val responseShellCallCommandAdded: BetaResponseShellCallCommandAddedEvent? = null,
    private val responseShellCallCommandDelta: BetaResponseShellCallCommandDeltaEvent? = null,
    private val responseShellCallCommandDone: BetaResponseShellCallCommandDoneEvent? = null,
    private val responseShellCallOutputContentDelta: BetaResponseShellCallOutputContentDeltaEvent? =
        null,
    private val responseShellCallOutputContentDone: BetaResponseShellCallOutputContentDoneEvent? =
        null,
    private val responseInProgress: BetaResponseInProgressEvent? = null,
    private val responseFailed: BetaResponseFailedEvent? = null,
    private val responseIncomplete: BetaResponseIncompleteEvent? = null,
    private val responseOutputItemAdded: BetaResponseOutputItemAddedEvent? = null,
    private val responseOutputItemDone: BetaResponseOutputItemDoneEvent? = null,
    private val responseReasoningSummaryPartAdded: BetaResponseReasoningSummaryPartAddedEvent? =
        null,
    private val responseReasoningSummaryPartDone: BetaResponseReasoningSummaryPartDoneEvent? = null,
    private val responseReasoningSummaryTextDelta: BetaResponseReasoningSummaryTextDeltaEvent? =
        null,
    private val responseReasoningSummaryTextDone: BetaResponseReasoningSummaryTextDoneEvent? = null,
    private val responseReasoningTextDelta: BetaResponseReasoningTextDeltaEvent? = null,
    private val responseReasoningTextDone: BetaResponseReasoningTextDoneEvent? = null,
    private val responseRefusalDelta: BetaResponseRefusalDeltaEvent? = null,
    private val responseRefusalDone: BetaResponseRefusalDoneEvent? = null,
    private val responseOutputTextDelta: BetaResponseTextDeltaEvent? = null,
    private val responseOutputTextDone: BetaResponseTextDoneEvent? = null,
    private val responseWebSearchCallCompleted: BetaResponseWebSearchCallCompletedEvent? = null,
    private val responseWebSearchCallInProgress: BetaResponseWebSearchCallInProgressEvent? = null,
    private val responseWebSearchCallSearching: BetaResponseWebSearchCallSearchingEvent? = null,
    private val responseImageGenerationCallCompleted: BetaResponseImageGenCallCompletedEvent? =
        null,
    private val responseImageGenerationCallGenerating: BetaResponseImageGenCallGeneratingEvent? =
        null,
    private val responseImageGenerationCallInProgress: BetaResponseImageGenCallInProgressEvent? =
        null,
    private val responseImageGenerationCallPartialImage:
        BetaResponseImageGenCallPartialImageEvent? =
        null,
    private val responseMcpCallArgumentsDelta: BetaResponseMcpCallArgumentsDeltaEvent? = null,
    private val responseMcpCallArgumentsDone: BetaResponseMcpCallArgumentsDoneEvent? = null,
    private val responseMcpCallCompleted: BetaResponseMcpCallCompletedEvent? = null,
    private val responseMcpCallFailed: BetaResponseMcpCallFailedEvent? = null,
    private val responseMcpCallInProgress: BetaResponseMcpCallInProgressEvent? = null,
    private val responseMcpListToolsCompleted: BetaResponseMcpListToolsCompletedEvent? = null,
    private val responseMcpListToolsFailed: BetaResponseMcpListToolsFailedEvent? = null,
    private val responseMcpListToolsInProgress: BetaResponseMcpListToolsInProgressEvent? = null,
    private val responseOutputTextAnnotationAdded: BetaResponseOutputTextAnnotationAddedEvent? =
        null,
    private val responseQueued: BetaResponseQueuedEvent? = null,
    private val responseCustomToolCallInputDelta: BetaResponseCustomToolCallInputDeltaEvent? = null,
    private val responseCustomToolCallInputDone: BetaResponseCustomToolCallInputDoneEvent? = null,
    private val error: BetaResponseWsError? = null,
    private val responseSteerAccepted: BetaResponseSteerAcceptedEvent? = null,
    private val responseSteerPending: BetaResponseSteerPendingEvent? = null,
    private val responseSteerFailed: BetaResponseSteerFailedEvent? = null,
    private val responseInjectCreated: BetaResponseInjectCreatedEvent? = null,
    private val responseInjectFailed: BetaResponseInjectFailedEvent? = null,
    private val contentPartBufferCreated: BetaResponseContentPartBufferCreatedEvent? = null,
    private val contentPartBufferAppended: BetaResponseContentPartBufferAppendedEvent? = null,
    private val contentPartBufferDeleted: BetaResponseContentPartBufferDeletedEvent? = null,
    private val _json: JsonValue? = null,
) {

    /** Emitted when there is a partial audio response. */
    fun responseAudioDelta(): Optional<BetaResponseAudioDeltaEvent> =
        Optional.ofNullable(responseAudioDelta)

    /** Emitted when the audio response is complete. */
    fun responseAudioDone(): Optional<BetaResponseAudioDoneEvent> =
        Optional.ofNullable(responseAudioDone)

    /** Emitted when there is a partial transcript of audio. */
    fun responseAudioTranscriptDelta(): Optional<BetaResponseAudioTranscriptDeltaEvent> =
        Optional.ofNullable(responseAudioTranscriptDelta)

    /** Emitted when the full audio transcript is completed. */
    fun responseAudioTranscriptDone(): Optional<BetaResponseAudioTranscriptDoneEvent> =
        Optional.ofNullable(responseAudioTranscriptDone)

    /** Emitted when a partial code snippet is streamed by the code interpreter. */
    fun responseCodeInterpreterCallCodeDelta():
        Optional<BetaResponseCodeInterpreterCallCodeDeltaEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCodeDelta)

    /** Emitted when the code snippet is finalized by the code interpreter. */
    fun responseCodeInterpreterCallCodeDone():
        Optional<BetaResponseCodeInterpreterCallCodeDoneEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCodeDone)

    /** Emitted when the code interpreter call is completed. */
    fun responseCodeInterpreterCallCompleted():
        Optional<BetaResponseCodeInterpreterCallCompletedEvent> =
        Optional.ofNullable(responseCodeInterpreterCallCompleted)

    /** Emitted when a code interpreter call is in progress. */
    fun responseCodeInterpreterCallInProgress():
        Optional<BetaResponseCodeInterpreterCallInProgressEvent> =
        Optional.ofNullable(responseCodeInterpreterCallInProgress)

    /** Emitted when the code interpreter is actively interpreting the code snippet. */
    fun responseCodeInterpreterCallInterpreting():
        Optional<BetaResponseCodeInterpreterCallInterpretingEvent> =
        Optional.ofNullable(responseCodeInterpreterCallInterpreting)

    /**
     * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
     * content.
     */
    fun responseCompactionCompacting(): Optional<BetaResponseCompactionCompactingEvent> =
        Optional.ofNullable(responseCompactionCompacting)

    /** Emitted when the model response is complete. */
    fun responseCompleted(): Optional<BetaResponseCompletedEvent> =
        Optional.ofNullable(responseCompleted)

    /** Emitted when a new content part is added. */
    fun responseContentPartAdded(): Optional<BetaResponseContentPartAddedEvent> =
        Optional.ofNullable(responseContentPartAdded)

    /** Emitted when a content part is done. */
    fun responseContentPartDone(): Optional<BetaResponseContentPartDoneEvent> =
        Optional.ofNullable(responseContentPartDone)

    /** An event that is emitted when a response is created. */
    fun responseCreated(): Optional<BetaResponseCreatedEvent> = Optional.ofNullable(responseCreated)

    /** Emitted when a file search call is completed (results found). */
    fun responseFileSearchCallCompleted(): Optional<BetaResponseFileSearchCallCompletedEvent> =
        Optional.ofNullable(responseFileSearchCallCompleted)

    /** Emitted when a file search call is initiated. */
    fun responseFileSearchCallInProgress(): Optional<BetaResponseFileSearchCallInProgressEvent> =
        Optional.ofNullable(responseFileSearchCallInProgress)

    /** Emitted when a file search is currently searching. */
    fun responseFileSearchCallSearching(): Optional<BetaResponseFileSearchCallSearchingEvent> =
        Optional.ofNullable(responseFileSearchCallSearching)

    /** Emitted when there is a partial function-call arguments delta. */
    fun responseFunctionCallArgumentsDelta():
        Optional<BetaResponseFunctionCallArgumentsDeltaEvent> =
        Optional.ofNullable(responseFunctionCallArgumentsDelta)

    /** Emitted when function-call arguments are finalized. */
    fun responseFunctionCallArgumentsDone(): Optional<BetaResponseFunctionCallArgumentsDoneEvent> =
        Optional.ofNullable(responseFunctionCallArgumentsDone)

    /** A streaming event that indicated a shell command was added to a tool call. */
    fun responseShellCallCommandAdded(): Optional<BetaResponseShellCallCommandAddedEvent> =
        Optional.ofNullable(responseShellCallCommandAdded)

    /** A streaming event that indicated a shell command was incrementally updated. */
    fun responseShellCallCommandDelta(): Optional<BetaResponseShellCallCommandDeltaEvent> =
        Optional.ofNullable(responseShellCallCommandDelta)

    /** A streaming event that indicated a shell command was completed. */
    fun responseShellCallCommandDone(): Optional<BetaResponseShellCallCommandDoneEvent> =
        Optional.ofNullable(responseShellCallCommandDone)

    /** A streaming event that indicated shell call output was incrementally added. */
    fun responseShellCallOutputContentDelta():
        Optional<BetaResponseShellCallOutputContentDeltaEvent> =
        Optional.ofNullable(responseShellCallOutputContentDelta)

    /** A streaming event that indicated shell call output was completed. */
    fun responseShellCallOutputContentDone():
        Optional<BetaResponseShellCallOutputContentDoneEvent> =
        Optional.ofNullable(responseShellCallOutputContentDone)

    /** Emitted when the response is in progress. */
    fun responseInProgress(): Optional<BetaResponseInProgressEvent> =
        Optional.ofNullable(responseInProgress)

    /** An event that is emitted when a response fails. */
    fun responseFailed(): Optional<BetaResponseFailedEvent> = Optional.ofNullable(responseFailed)

    /**
     * An event that is emitted when a response finishes as incomplete.
     *
     * Over WebSocket, steering can finish a response with `response.incomplete_details.reason` set
     * to `steered`, followed automatically by a successor `response.created` that commits the
     * queued steering input.
     */
    fun responseIncomplete(): Optional<BetaResponseIncompleteEvent> =
        Optional.ofNullable(responseIncomplete)

    /** Emitted when a new output item is added. */
    fun responseOutputItemAdded(): Optional<BetaResponseOutputItemAddedEvent> =
        Optional.ofNullable(responseOutputItemAdded)

    /** Emitted when an output item is marked done. */
    fun responseOutputItemDone(): Optional<BetaResponseOutputItemDoneEvent> =
        Optional.ofNullable(responseOutputItemDone)

    /** Emitted when a new reasoning summary part is added. */
    fun responseReasoningSummaryPartAdded(): Optional<BetaResponseReasoningSummaryPartAddedEvent> =
        Optional.ofNullable(responseReasoningSummaryPartAdded)

    /** Emitted when a reasoning summary part is completed. */
    fun responseReasoningSummaryPartDone(): Optional<BetaResponseReasoningSummaryPartDoneEvent> =
        Optional.ofNullable(responseReasoningSummaryPartDone)

    /** Emitted when a delta is added to a reasoning summary text. */
    fun responseReasoningSummaryTextDelta(): Optional<BetaResponseReasoningSummaryTextDeltaEvent> =
        Optional.ofNullable(responseReasoningSummaryTextDelta)

    /** Emitted when a reasoning summary text is completed. */
    fun responseReasoningSummaryTextDone(): Optional<BetaResponseReasoningSummaryTextDoneEvent> =
        Optional.ofNullable(responseReasoningSummaryTextDone)

    /** Emitted when a delta is added to a reasoning text. */
    fun responseReasoningTextDelta(): Optional<BetaResponseReasoningTextDeltaEvent> =
        Optional.ofNullable(responseReasoningTextDelta)

    /** Emitted when a reasoning text is completed. */
    fun responseReasoningTextDone(): Optional<BetaResponseReasoningTextDoneEvent> =
        Optional.ofNullable(responseReasoningTextDone)

    /** Emitted when there is a partial refusal text. */
    fun responseRefusalDelta(): Optional<BetaResponseRefusalDeltaEvent> =
        Optional.ofNullable(responseRefusalDelta)

    /** Emitted when refusal text is finalized. */
    fun responseRefusalDone(): Optional<BetaResponseRefusalDoneEvent> =
        Optional.ofNullable(responseRefusalDone)

    /** Emitted when there is an additional text delta. */
    fun responseOutputTextDelta(): Optional<BetaResponseTextDeltaEvent> =
        Optional.ofNullable(responseOutputTextDelta)

    /** Emitted when text content is finalized. */
    fun responseOutputTextDone(): Optional<BetaResponseTextDoneEvent> =
        Optional.ofNullable(responseOutputTextDone)

    /** Emitted when a web search call is completed. */
    fun responseWebSearchCallCompleted(): Optional<BetaResponseWebSearchCallCompletedEvent> =
        Optional.ofNullable(responseWebSearchCallCompleted)

    /** Emitted when a web search call is initiated. */
    fun responseWebSearchCallInProgress(): Optional<BetaResponseWebSearchCallInProgressEvent> =
        Optional.ofNullable(responseWebSearchCallInProgress)

    /** Emitted when a web search call is executing. */
    fun responseWebSearchCallSearching(): Optional<BetaResponseWebSearchCallSearchingEvent> =
        Optional.ofNullable(responseWebSearchCallSearching)

    /**
     * Emitted when an image generation tool call has completed and the final image is available.
     */
    fun responseImageGenerationCallCompleted(): Optional<BetaResponseImageGenCallCompletedEvent> =
        Optional.ofNullable(responseImageGenerationCallCompleted)

    /**
     * Emitted when an image generation tool call is actively generating an image (intermediate
     * state).
     */
    fun responseImageGenerationCallGenerating(): Optional<BetaResponseImageGenCallGeneratingEvent> =
        Optional.ofNullable(responseImageGenerationCallGenerating)

    /** Emitted when an image generation tool call is in progress. */
    fun responseImageGenerationCallInProgress(): Optional<BetaResponseImageGenCallInProgressEvent> =
        Optional.ofNullable(responseImageGenerationCallInProgress)

    /** Emitted when a partial image is available during image generation streaming. */
    fun responseImageGenerationCallPartialImage():
        Optional<BetaResponseImageGenCallPartialImageEvent> =
        Optional.ofNullable(responseImageGenerationCallPartialImage)

    /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
    fun responseMcpCallArgumentsDelta(): Optional<BetaResponseMcpCallArgumentsDeltaEvent> =
        Optional.ofNullable(responseMcpCallArgumentsDelta)

    /** Emitted when the arguments for an MCP tool call are finalized. */
    fun responseMcpCallArgumentsDone(): Optional<BetaResponseMcpCallArgumentsDoneEvent> =
        Optional.ofNullable(responseMcpCallArgumentsDone)

    /** Emitted when an MCP tool call has completed successfully. */
    fun responseMcpCallCompleted(): Optional<BetaResponseMcpCallCompletedEvent> =
        Optional.ofNullable(responseMcpCallCompleted)

    /** Emitted when an MCP tool call has failed. */
    fun responseMcpCallFailed(): Optional<BetaResponseMcpCallFailedEvent> =
        Optional.ofNullable(responseMcpCallFailed)

    /** Emitted when an MCP tool call is in progress. */
    fun responseMcpCallInProgress(): Optional<BetaResponseMcpCallInProgressEvent> =
        Optional.ofNullable(responseMcpCallInProgress)

    /** Emitted when the list of available MCP tools has been successfully retrieved. */
    fun responseMcpListToolsCompleted(): Optional<BetaResponseMcpListToolsCompletedEvent> =
        Optional.ofNullable(responseMcpListToolsCompleted)

    /** Emitted when the attempt to list available MCP tools has failed. */
    fun responseMcpListToolsFailed(): Optional<BetaResponseMcpListToolsFailedEvent> =
        Optional.ofNullable(responseMcpListToolsFailed)

    /** Emitted when the system is in the process of retrieving the list of available MCP tools. */
    fun responseMcpListToolsInProgress(): Optional<BetaResponseMcpListToolsInProgressEvent> =
        Optional.ofNullable(responseMcpListToolsInProgress)

    /** Emitted when an annotation is added to output text content. */
    fun responseOutputTextAnnotationAdded(): Optional<BetaResponseOutputTextAnnotationAddedEvent> =
        Optional.ofNullable(responseOutputTextAnnotationAdded)

    /** Emitted when a response is queued and waiting to be processed. */
    fun responseQueued(): Optional<BetaResponseQueuedEvent> = Optional.ofNullable(responseQueued)

    /** Event representing a delta (partial update) to the input of a custom tool call. */
    fun responseCustomToolCallInputDelta(): Optional<BetaResponseCustomToolCallInputDeltaEvent> =
        Optional.ofNullable(responseCustomToolCallInputDelta)

    /** Event indicating that input for a custom tool call is complete. */
    fun responseCustomToolCallInputDone(): Optional<BetaResponseCustomToolCallInputDoneEvent> =
        Optional.ofNullable(responseCustomToolCallInputDone)

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    fun error(): Optional<BetaResponseWsError> = Optional.ofNullable(error)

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
    fun responseSteerAccepted(): Optional<BetaResponseSteerAcceptedEvent> =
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
    fun responseSteerPending(): Optional<BetaResponseSteerPendingEvent> =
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
    fun responseSteerFailed(): Optional<BetaResponseSteerFailedEvent> =
        Optional.ofNullable(responseSteerFailed)

    /**
     * Emitted when all injected input items were validated and committed to the active response.
     */
    fun responseInjectCreated(): Optional<BetaResponseInjectCreatedEvent> =
        Optional.ofNullable(responseInjectCreated)

    /**
     * Emitted when injected input could not be committed to a response. The event returns the
     * uncommitted raw input so the client can retry it in another response when appropriate.
     */
    fun responseInjectFailed(): Optional<BetaResponseInjectFailedEvent> =
        Optional.ofNullable(responseInjectFailed)

    /** Acknowledges buffer creation and reports its expiration time. */
    fun contentPartBufferCreated(): Optional<BetaResponseContentPartBufferCreatedEvent> =
        Optional.ofNullable(contentPartBufferCreated)

    /** Acknowledges an append and reports the refreshed expiration time. */
    fun contentPartBufferAppended(): Optional<BetaResponseContentPartBufferAppendedEvent> =
        Optional.ofNullable(contentPartBufferAppended)

    /** Acknowledges deletion of an unused audio buffer. */
    fun contentPartBufferDeleted(): Optional<BetaResponseContentPartBufferDeletedEvent> =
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

                responseInjectCreated != null -> responseInjectCreated._streamId()

                responseInjectFailed != null -> responseInjectFailed._streamId()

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

    fun isResponseInjectCreated(): Boolean = responseInjectCreated != null

    fun isResponseInjectFailed(): Boolean = responseInjectFailed != null

    fun isContentPartBufferCreated(): Boolean = contentPartBufferCreated != null

    fun isContentPartBufferAppended(): Boolean = contentPartBufferAppended != null

    fun isContentPartBufferDeleted(): Boolean = contentPartBufferDeleted != null

    /** Emitted when there is a partial audio response. */
    fun asResponseAudioDelta(): BetaResponseAudioDeltaEvent =
        responseAudioDelta.getOrThrow("responseAudioDelta")

    /** Emitted when the audio response is complete. */
    fun asResponseAudioDone(): BetaResponseAudioDoneEvent =
        responseAudioDone.getOrThrow("responseAudioDone")

    /** Emitted when there is a partial transcript of audio. */
    fun asResponseAudioTranscriptDelta(): BetaResponseAudioTranscriptDeltaEvent =
        responseAudioTranscriptDelta.getOrThrow("responseAudioTranscriptDelta")

    /** Emitted when the full audio transcript is completed. */
    fun asResponseAudioTranscriptDone(): BetaResponseAudioTranscriptDoneEvent =
        responseAudioTranscriptDone.getOrThrow("responseAudioTranscriptDone")

    /** Emitted when a partial code snippet is streamed by the code interpreter. */
    fun asResponseCodeInterpreterCallCodeDelta(): BetaResponseCodeInterpreterCallCodeDeltaEvent =
        responseCodeInterpreterCallCodeDelta.getOrThrow("responseCodeInterpreterCallCodeDelta")

    /** Emitted when the code snippet is finalized by the code interpreter. */
    fun asResponseCodeInterpreterCallCodeDone(): BetaResponseCodeInterpreterCallCodeDoneEvent =
        responseCodeInterpreterCallCodeDone.getOrThrow("responseCodeInterpreterCallCodeDone")

    /** Emitted when the code interpreter call is completed. */
    fun asResponseCodeInterpreterCallCompleted(): BetaResponseCodeInterpreterCallCompletedEvent =
        responseCodeInterpreterCallCompleted.getOrThrow("responseCodeInterpreterCallCompleted")

    /** Emitted when a code interpreter call is in progress. */
    fun asResponseCodeInterpreterCallInProgress(): BetaResponseCodeInterpreterCallInProgressEvent =
        responseCodeInterpreterCallInProgress.getOrThrow("responseCodeInterpreterCallInProgress")

    /** Emitted when the code interpreter is actively interpreting the code snippet. */
    fun asResponseCodeInterpreterCallInterpreting():
        BetaResponseCodeInterpreterCallInterpretingEvent =
        responseCodeInterpreterCallInterpreting.getOrThrow(
            "responseCodeInterpreterCallInterpreting"
        )

    /**
     * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
     * content.
     */
    fun asResponseCompactionCompacting(): BetaResponseCompactionCompactingEvent =
        responseCompactionCompacting.getOrThrow("responseCompactionCompacting")

    /** Emitted when the model response is complete. */
    fun asResponseCompleted(): BetaResponseCompletedEvent =
        responseCompleted.getOrThrow("responseCompleted")

    /** Emitted when a new content part is added. */
    fun asResponseContentPartAdded(): BetaResponseContentPartAddedEvent =
        responseContentPartAdded.getOrThrow("responseContentPartAdded")

    /** Emitted when a content part is done. */
    fun asResponseContentPartDone(): BetaResponseContentPartDoneEvent =
        responseContentPartDone.getOrThrow("responseContentPartDone")

    /** An event that is emitted when a response is created. */
    fun asResponseCreated(): BetaResponseCreatedEvent =
        responseCreated.getOrThrow("responseCreated")

    /** Emitted when a file search call is completed (results found). */
    fun asResponseFileSearchCallCompleted(): BetaResponseFileSearchCallCompletedEvent =
        responseFileSearchCallCompleted.getOrThrow("responseFileSearchCallCompleted")

    /** Emitted when a file search call is initiated. */
    fun asResponseFileSearchCallInProgress(): BetaResponseFileSearchCallInProgressEvent =
        responseFileSearchCallInProgress.getOrThrow("responseFileSearchCallInProgress")

    /** Emitted when a file search is currently searching. */
    fun asResponseFileSearchCallSearching(): BetaResponseFileSearchCallSearchingEvent =
        responseFileSearchCallSearching.getOrThrow("responseFileSearchCallSearching")

    /** Emitted when there is a partial function-call arguments delta. */
    fun asResponseFunctionCallArgumentsDelta(): BetaResponseFunctionCallArgumentsDeltaEvent =
        responseFunctionCallArgumentsDelta.getOrThrow("responseFunctionCallArgumentsDelta")

    /** Emitted when function-call arguments are finalized. */
    fun asResponseFunctionCallArgumentsDone(): BetaResponseFunctionCallArgumentsDoneEvent =
        responseFunctionCallArgumentsDone.getOrThrow("responseFunctionCallArgumentsDone")

    /** A streaming event that indicated a shell command was added to a tool call. */
    fun asResponseShellCallCommandAdded(): BetaResponseShellCallCommandAddedEvent =
        responseShellCallCommandAdded.getOrThrow("responseShellCallCommandAdded")

    /** A streaming event that indicated a shell command was incrementally updated. */
    fun asResponseShellCallCommandDelta(): BetaResponseShellCallCommandDeltaEvent =
        responseShellCallCommandDelta.getOrThrow("responseShellCallCommandDelta")

    /** A streaming event that indicated a shell command was completed. */
    fun asResponseShellCallCommandDone(): BetaResponseShellCallCommandDoneEvent =
        responseShellCallCommandDone.getOrThrow("responseShellCallCommandDone")

    /** A streaming event that indicated shell call output was incrementally added. */
    fun asResponseShellCallOutputContentDelta(): BetaResponseShellCallOutputContentDeltaEvent =
        responseShellCallOutputContentDelta.getOrThrow("responseShellCallOutputContentDelta")

    /** A streaming event that indicated shell call output was completed. */
    fun asResponseShellCallOutputContentDone(): BetaResponseShellCallOutputContentDoneEvent =
        responseShellCallOutputContentDone.getOrThrow("responseShellCallOutputContentDone")

    /** Emitted when the response is in progress. */
    fun asResponseInProgress(): BetaResponseInProgressEvent =
        responseInProgress.getOrThrow("responseInProgress")

    /** An event that is emitted when a response fails. */
    fun asResponseFailed(): BetaResponseFailedEvent = responseFailed.getOrThrow("responseFailed")

    /**
     * An event that is emitted when a response finishes as incomplete.
     *
     * Over WebSocket, steering can finish a response with `response.incomplete_details.reason` set
     * to `steered`, followed automatically by a successor `response.created` that commits the
     * queued steering input.
     */
    fun asResponseIncomplete(): BetaResponseIncompleteEvent =
        responseIncomplete.getOrThrow("responseIncomplete")

    /** Emitted when a new output item is added. */
    fun asResponseOutputItemAdded(): BetaResponseOutputItemAddedEvent =
        responseOutputItemAdded.getOrThrow("responseOutputItemAdded")

    /** Emitted when an output item is marked done. */
    fun asResponseOutputItemDone(): BetaResponseOutputItemDoneEvent =
        responseOutputItemDone.getOrThrow("responseOutputItemDone")

    /** Emitted when a new reasoning summary part is added. */
    fun asResponseReasoningSummaryPartAdded(): BetaResponseReasoningSummaryPartAddedEvent =
        responseReasoningSummaryPartAdded.getOrThrow("responseReasoningSummaryPartAdded")

    /** Emitted when a reasoning summary part is completed. */
    fun asResponseReasoningSummaryPartDone(): BetaResponseReasoningSummaryPartDoneEvent =
        responseReasoningSummaryPartDone.getOrThrow("responseReasoningSummaryPartDone")

    /** Emitted when a delta is added to a reasoning summary text. */
    fun asResponseReasoningSummaryTextDelta(): BetaResponseReasoningSummaryTextDeltaEvent =
        responseReasoningSummaryTextDelta.getOrThrow("responseReasoningSummaryTextDelta")

    /** Emitted when a reasoning summary text is completed. */
    fun asResponseReasoningSummaryTextDone(): BetaResponseReasoningSummaryTextDoneEvent =
        responseReasoningSummaryTextDone.getOrThrow("responseReasoningSummaryTextDone")

    /** Emitted when a delta is added to a reasoning text. */
    fun asResponseReasoningTextDelta(): BetaResponseReasoningTextDeltaEvent =
        responseReasoningTextDelta.getOrThrow("responseReasoningTextDelta")

    /** Emitted when a reasoning text is completed. */
    fun asResponseReasoningTextDone(): BetaResponseReasoningTextDoneEvent =
        responseReasoningTextDone.getOrThrow("responseReasoningTextDone")

    /** Emitted when there is a partial refusal text. */
    fun asResponseRefusalDelta(): BetaResponseRefusalDeltaEvent =
        responseRefusalDelta.getOrThrow("responseRefusalDelta")

    /** Emitted when refusal text is finalized. */
    fun asResponseRefusalDone(): BetaResponseRefusalDoneEvent =
        responseRefusalDone.getOrThrow("responseRefusalDone")

    /** Emitted when there is an additional text delta. */
    fun asResponseOutputTextDelta(): BetaResponseTextDeltaEvent =
        responseOutputTextDelta.getOrThrow("responseOutputTextDelta")

    /** Emitted when text content is finalized. */
    fun asResponseOutputTextDone(): BetaResponseTextDoneEvent =
        responseOutputTextDone.getOrThrow("responseOutputTextDone")

    /** Emitted when a web search call is completed. */
    fun asResponseWebSearchCallCompleted(): BetaResponseWebSearchCallCompletedEvent =
        responseWebSearchCallCompleted.getOrThrow("responseWebSearchCallCompleted")

    /** Emitted when a web search call is initiated. */
    fun asResponseWebSearchCallInProgress(): BetaResponseWebSearchCallInProgressEvent =
        responseWebSearchCallInProgress.getOrThrow("responseWebSearchCallInProgress")

    /** Emitted when a web search call is executing. */
    fun asResponseWebSearchCallSearching(): BetaResponseWebSearchCallSearchingEvent =
        responseWebSearchCallSearching.getOrThrow("responseWebSearchCallSearching")

    /**
     * Emitted when an image generation tool call has completed and the final image is available.
     */
    fun asResponseImageGenerationCallCompleted(): BetaResponseImageGenCallCompletedEvent =
        responseImageGenerationCallCompleted.getOrThrow("responseImageGenerationCallCompleted")

    /**
     * Emitted when an image generation tool call is actively generating an image (intermediate
     * state).
     */
    fun asResponseImageGenerationCallGenerating(): BetaResponseImageGenCallGeneratingEvent =
        responseImageGenerationCallGenerating.getOrThrow("responseImageGenerationCallGenerating")

    /** Emitted when an image generation tool call is in progress. */
    fun asResponseImageGenerationCallInProgress(): BetaResponseImageGenCallInProgressEvent =
        responseImageGenerationCallInProgress.getOrThrow("responseImageGenerationCallInProgress")

    /** Emitted when a partial image is available during image generation streaming. */
    fun asResponseImageGenerationCallPartialImage(): BetaResponseImageGenCallPartialImageEvent =
        responseImageGenerationCallPartialImage.getOrThrow(
            "responseImageGenerationCallPartialImage"
        )

    /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
    fun asResponseMcpCallArgumentsDelta(): BetaResponseMcpCallArgumentsDeltaEvent =
        responseMcpCallArgumentsDelta.getOrThrow("responseMcpCallArgumentsDelta")

    /** Emitted when the arguments for an MCP tool call are finalized. */
    fun asResponseMcpCallArgumentsDone(): BetaResponseMcpCallArgumentsDoneEvent =
        responseMcpCallArgumentsDone.getOrThrow("responseMcpCallArgumentsDone")

    /** Emitted when an MCP tool call has completed successfully. */
    fun asResponseMcpCallCompleted(): BetaResponseMcpCallCompletedEvent =
        responseMcpCallCompleted.getOrThrow("responseMcpCallCompleted")

    /** Emitted when an MCP tool call has failed. */
    fun asResponseMcpCallFailed(): BetaResponseMcpCallFailedEvent =
        responseMcpCallFailed.getOrThrow("responseMcpCallFailed")

    /** Emitted when an MCP tool call is in progress. */
    fun asResponseMcpCallInProgress(): BetaResponseMcpCallInProgressEvent =
        responseMcpCallInProgress.getOrThrow("responseMcpCallInProgress")

    /** Emitted when the list of available MCP tools has been successfully retrieved. */
    fun asResponseMcpListToolsCompleted(): BetaResponseMcpListToolsCompletedEvent =
        responseMcpListToolsCompleted.getOrThrow("responseMcpListToolsCompleted")

    /** Emitted when the attempt to list available MCP tools has failed. */
    fun asResponseMcpListToolsFailed(): BetaResponseMcpListToolsFailedEvent =
        responseMcpListToolsFailed.getOrThrow("responseMcpListToolsFailed")

    /** Emitted when the system is in the process of retrieving the list of available MCP tools. */
    fun asResponseMcpListToolsInProgress(): BetaResponseMcpListToolsInProgressEvent =
        responseMcpListToolsInProgress.getOrThrow("responseMcpListToolsInProgress")

    /** Emitted when an annotation is added to output text content. */
    fun asResponseOutputTextAnnotationAdded(): BetaResponseOutputTextAnnotationAddedEvent =
        responseOutputTextAnnotationAdded.getOrThrow("responseOutputTextAnnotationAdded")

    /** Emitted when a response is queued and waiting to be processed. */
    fun asResponseQueued(): BetaResponseQueuedEvent = responseQueued.getOrThrow("responseQueued")

    /** Event representing a delta (partial update) to the input of a custom tool call. */
    fun asResponseCustomToolCallInputDelta(): BetaResponseCustomToolCallInputDeltaEvent =
        responseCustomToolCallInputDelta.getOrThrow("responseCustomToolCallInputDelta")

    /** Event indicating that input for a custom tool call is complete. */
    fun asResponseCustomToolCallInputDone(): BetaResponseCustomToolCallInputDoneEvent =
        responseCustomToolCallInputDone.getOrThrow("responseCustomToolCallInputDone")

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    fun asError(): BetaResponseWsError = error.getOrThrow("error")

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
    fun asResponseSteerAccepted(): BetaResponseSteerAcceptedEvent =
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
    fun asResponseSteerPending(): BetaResponseSteerPendingEvent =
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
    fun asResponseSteerFailed(): BetaResponseSteerFailedEvent =
        responseSteerFailed.getOrThrow("responseSteerFailed")

    /**
     * Emitted when all injected input items were validated and committed to the active response.
     */
    fun asResponseInjectCreated(): BetaResponseInjectCreatedEvent =
        responseInjectCreated.getOrThrow("responseInjectCreated")

    /**
     * Emitted when injected input could not be committed to a response. The event returns the
     * uncommitted raw input so the client can retry it in another response when appropriate.
     */
    fun asResponseInjectFailed(): BetaResponseInjectFailedEvent =
        responseInjectFailed.getOrThrow("responseInjectFailed")

    /** Acknowledges buffer creation and reports its expiration time. */
    fun asContentPartBufferCreated(): BetaResponseContentPartBufferCreatedEvent =
        contentPartBufferCreated.getOrThrow("contentPartBufferCreated")

    /** Acknowledges an append and reports the refreshed expiration time. */
    fun asContentPartBufferAppended(): BetaResponseContentPartBufferAppendedEvent =
        contentPartBufferAppended.getOrThrow("contentPartBufferAppended")

    /** Acknowledges deletion of an unused audio buffer. */
    fun asContentPartBufferDeleted(): BetaResponseContentPartBufferDeletedEvent =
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
     * Optional<String> result = betaResponsesServerEvent.accept(new BetaResponsesServerEvent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitResponseAudioDelta(BetaResponseAudioDeltaEvent responseAudioDelta) {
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
            responseInjectCreated != null ->
                visitor.visitResponseInjectCreated(responseInjectCreated)
            responseInjectFailed != null -> visitor.visitResponseInjectFailed(responseInjectFailed)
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
    fun validate(): BetaResponsesServerEvent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitResponseAudioDelta(
                    responseAudioDelta: BetaResponseAudioDeltaEvent
                ) {
                    responseAudioDelta.validate()
                }

                override fun visitResponseAudioDone(responseAudioDone: BetaResponseAudioDoneEvent) {
                    responseAudioDone.validate()
                }

                override fun visitResponseAudioTranscriptDelta(
                    responseAudioTranscriptDelta: BetaResponseAudioTranscriptDeltaEvent
                ) {
                    responseAudioTranscriptDelta.validate()
                }

                override fun visitResponseAudioTranscriptDone(
                    responseAudioTranscriptDone: BetaResponseAudioTranscriptDoneEvent
                ) {
                    responseAudioTranscriptDone.validate()
                }

                override fun visitResponseCodeInterpreterCallCodeDelta(
                    responseCodeInterpreterCallCodeDelta:
                        BetaResponseCodeInterpreterCallCodeDeltaEvent
                ) {
                    responseCodeInterpreterCallCodeDelta.validate()
                }

                override fun visitResponseCodeInterpreterCallCodeDone(
                    responseCodeInterpreterCallCodeDone:
                        BetaResponseCodeInterpreterCallCodeDoneEvent
                ) {
                    responseCodeInterpreterCallCodeDone.validate()
                }

                override fun visitResponseCodeInterpreterCallCompleted(
                    responseCodeInterpreterCallCompleted:
                        BetaResponseCodeInterpreterCallCompletedEvent
                ) {
                    responseCodeInterpreterCallCompleted.validate()
                }

                override fun visitResponseCodeInterpreterCallInProgress(
                    responseCodeInterpreterCallInProgress:
                        BetaResponseCodeInterpreterCallInProgressEvent
                ) {
                    responseCodeInterpreterCallInProgress.validate()
                }

                override fun visitResponseCodeInterpreterCallInterpreting(
                    responseCodeInterpreterCallInterpreting:
                        BetaResponseCodeInterpreterCallInterpretingEvent
                ) {
                    responseCodeInterpreterCallInterpreting.validate()
                }

                override fun visitResponseCompactionCompacting(
                    responseCompactionCompacting: BetaResponseCompactionCompactingEvent
                ) {
                    responseCompactionCompacting.validate()
                }

                override fun visitResponseCompleted(responseCompleted: BetaResponseCompletedEvent) {
                    responseCompleted.validate()
                }

                override fun visitResponseContentPartAdded(
                    responseContentPartAdded: BetaResponseContentPartAddedEvent
                ) {
                    responseContentPartAdded.validate()
                }

                override fun visitResponseContentPartDone(
                    responseContentPartDone: BetaResponseContentPartDoneEvent
                ) {
                    responseContentPartDone.validate()
                }

                override fun visitResponseCreated(responseCreated: BetaResponseCreatedEvent) {
                    responseCreated.validate()
                }

                override fun visitResponseFileSearchCallCompleted(
                    responseFileSearchCallCompleted: BetaResponseFileSearchCallCompletedEvent
                ) {
                    responseFileSearchCallCompleted.validate()
                }

                override fun visitResponseFileSearchCallInProgress(
                    responseFileSearchCallInProgress: BetaResponseFileSearchCallInProgressEvent
                ) {
                    responseFileSearchCallInProgress.validate()
                }

                override fun visitResponseFileSearchCallSearching(
                    responseFileSearchCallSearching: BetaResponseFileSearchCallSearchingEvent
                ) {
                    responseFileSearchCallSearching.validate()
                }

                override fun visitResponseFunctionCallArgumentsDelta(
                    responseFunctionCallArgumentsDelta: BetaResponseFunctionCallArgumentsDeltaEvent
                ) {
                    responseFunctionCallArgumentsDelta.validate()
                }

                override fun visitResponseFunctionCallArgumentsDone(
                    responseFunctionCallArgumentsDone: BetaResponseFunctionCallArgumentsDoneEvent
                ) {
                    responseFunctionCallArgumentsDone.validate()
                }

                override fun visitResponseShellCallCommandAdded(
                    responseShellCallCommandAdded: BetaResponseShellCallCommandAddedEvent
                ) {
                    responseShellCallCommandAdded.validate()
                }

                override fun visitResponseShellCallCommandDelta(
                    responseShellCallCommandDelta: BetaResponseShellCallCommandDeltaEvent
                ) {
                    responseShellCallCommandDelta.validate()
                }

                override fun visitResponseShellCallCommandDone(
                    responseShellCallCommandDone: BetaResponseShellCallCommandDoneEvent
                ) {
                    responseShellCallCommandDone.validate()
                }

                override fun visitResponseShellCallOutputContentDelta(
                    responseShellCallOutputContentDelta:
                        BetaResponseShellCallOutputContentDeltaEvent
                ) {
                    responseShellCallOutputContentDelta.validate()
                }

                override fun visitResponseShellCallOutputContentDone(
                    responseShellCallOutputContentDone: BetaResponseShellCallOutputContentDoneEvent
                ) {
                    responseShellCallOutputContentDone.validate()
                }

                override fun visitResponseInProgress(
                    responseInProgress: BetaResponseInProgressEvent
                ) {
                    responseInProgress.validate()
                }

                override fun visitResponseFailed(responseFailed: BetaResponseFailedEvent) {
                    responseFailed.validate()
                }

                override fun visitResponseIncomplete(
                    responseIncomplete: BetaResponseIncompleteEvent
                ) {
                    responseIncomplete.validate()
                }

                override fun visitResponseOutputItemAdded(
                    responseOutputItemAdded: BetaResponseOutputItemAddedEvent
                ) {
                    responseOutputItemAdded.validate()
                }

                override fun visitResponseOutputItemDone(
                    responseOutputItemDone: BetaResponseOutputItemDoneEvent
                ) {
                    responseOutputItemDone.validate()
                }

                override fun visitResponseReasoningSummaryPartAdded(
                    responseReasoningSummaryPartAdded: BetaResponseReasoningSummaryPartAddedEvent
                ) {
                    responseReasoningSummaryPartAdded.validate()
                }

                override fun visitResponseReasoningSummaryPartDone(
                    responseReasoningSummaryPartDone: BetaResponseReasoningSummaryPartDoneEvent
                ) {
                    responseReasoningSummaryPartDone.validate()
                }

                override fun visitResponseReasoningSummaryTextDelta(
                    responseReasoningSummaryTextDelta: BetaResponseReasoningSummaryTextDeltaEvent
                ) {
                    responseReasoningSummaryTextDelta.validate()
                }

                override fun visitResponseReasoningSummaryTextDone(
                    responseReasoningSummaryTextDone: BetaResponseReasoningSummaryTextDoneEvent
                ) {
                    responseReasoningSummaryTextDone.validate()
                }

                override fun visitResponseReasoningTextDelta(
                    responseReasoningTextDelta: BetaResponseReasoningTextDeltaEvent
                ) {
                    responseReasoningTextDelta.validate()
                }

                override fun visitResponseReasoningTextDone(
                    responseReasoningTextDone: BetaResponseReasoningTextDoneEvent
                ) {
                    responseReasoningTextDone.validate()
                }

                override fun visitResponseRefusalDelta(
                    responseRefusalDelta: BetaResponseRefusalDeltaEvent
                ) {
                    responseRefusalDelta.validate()
                }

                override fun visitResponseRefusalDone(
                    responseRefusalDone: BetaResponseRefusalDoneEvent
                ) {
                    responseRefusalDone.validate()
                }

                override fun visitResponseOutputTextDelta(
                    responseOutputTextDelta: BetaResponseTextDeltaEvent
                ) {
                    responseOutputTextDelta.validate()
                }

                override fun visitResponseOutputTextDone(
                    responseOutputTextDone: BetaResponseTextDoneEvent
                ) {
                    responseOutputTextDone.validate()
                }

                override fun visitResponseWebSearchCallCompleted(
                    responseWebSearchCallCompleted: BetaResponseWebSearchCallCompletedEvent
                ) {
                    responseWebSearchCallCompleted.validate()
                }

                override fun visitResponseWebSearchCallInProgress(
                    responseWebSearchCallInProgress: BetaResponseWebSearchCallInProgressEvent
                ) {
                    responseWebSearchCallInProgress.validate()
                }

                override fun visitResponseWebSearchCallSearching(
                    responseWebSearchCallSearching: BetaResponseWebSearchCallSearchingEvent
                ) {
                    responseWebSearchCallSearching.validate()
                }

                override fun visitResponseImageGenerationCallCompleted(
                    responseImageGenerationCallCompleted: BetaResponseImageGenCallCompletedEvent
                ) {
                    responseImageGenerationCallCompleted.validate()
                }

                override fun visitResponseImageGenerationCallGenerating(
                    responseImageGenerationCallGenerating: BetaResponseImageGenCallGeneratingEvent
                ) {
                    responseImageGenerationCallGenerating.validate()
                }

                override fun visitResponseImageGenerationCallInProgress(
                    responseImageGenerationCallInProgress: BetaResponseImageGenCallInProgressEvent
                ) {
                    responseImageGenerationCallInProgress.validate()
                }

                override fun visitResponseImageGenerationCallPartialImage(
                    responseImageGenerationCallPartialImage:
                        BetaResponseImageGenCallPartialImageEvent
                ) {
                    responseImageGenerationCallPartialImage.validate()
                }

                override fun visitResponseMcpCallArgumentsDelta(
                    responseMcpCallArgumentsDelta: BetaResponseMcpCallArgumentsDeltaEvent
                ) {
                    responseMcpCallArgumentsDelta.validate()
                }

                override fun visitResponseMcpCallArgumentsDone(
                    responseMcpCallArgumentsDone: BetaResponseMcpCallArgumentsDoneEvent
                ) {
                    responseMcpCallArgumentsDone.validate()
                }

                override fun visitResponseMcpCallCompleted(
                    responseMcpCallCompleted: BetaResponseMcpCallCompletedEvent
                ) {
                    responseMcpCallCompleted.validate()
                }

                override fun visitResponseMcpCallFailed(
                    responseMcpCallFailed: BetaResponseMcpCallFailedEvent
                ) {
                    responseMcpCallFailed.validate()
                }

                override fun visitResponseMcpCallInProgress(
                    responseMcpCallInProgress: BetaResponseMcpCallInProgressEvent
                ) {
                    responseMcpCallInProgress.validate()
                }

                override fun visitResponseMcpListToolsCompleted(
                    responseMcpListToolsCompleted: BetaResponseMcpListToolsCompletedEvent
                ) {
                    responseMcpListToolsCompleted.validate()
                }

                override fun visitResponseMcpListToolsFailed(
                    responseMcpListToolsFailed: BetaResponseMcpListToolsFailedEvent
                ) {
                    responseMcpListToolsFailed.validate()
                }

                override fun visitResponseMcpListToolsInProgress(
                    responseMcpListToolsInProgress: BetaResponseMcpListToolsInProgressEvent
                ) {
                    responseMcpListToolsInProgress.validate()
                }

                override fun visitResponseOutputTextAnnotationAdded(
                    responseOutputTextAnnotationAdded: BetaResponseOutputTextAnnotationAddedEvent
                ) {
                    responseOutputTextAnnotationAdded.validate()
                }

                override fun visitResponseQueued(responseQueued: BetaResponseQueuedEvent) {
                    responseQueued.validate()
                }

                override fun visitResponseCustomToolCallInputDelta(
                    responseCustomToolCallInputDelta: BetaResponseCustomToolCallInputDeltaEvent
                ) {
                    responseCustomToolCallInputDelta.validate()
                }

                override fun visitResponseCustomToolCallInputDone(
                    responseCustomToolCallInputDone: BetaResponseCustomToolCallInputDoneEvent
                ) {
                    responseCustomToolCallInputDone.validate()
                }

                override fun visitError(error: BetaResponseWsError) {
                    error.validate()
                }

                override fun visitResponseSteerAccepted(
                    responseSteerAccepted: BetaResponseSteerAcceptedEvent
                ) {
                    responseSteerAccepted.validate()
                }

                override fun visitResponseSteerPending(
                    responseSteerPending: BetaResponseSteerPendingEvent
                ) {
                    responseSteerPending.validate()
                }

                override fun visitResponseSteerFailed(
                    responseSteerFailed: BetaResponseSteerFailedEvent
                ) {
                    responseSteerFailed.validate()
                }

                override fun visitResponseInjectCreated(
                    responseInjectCreated: BetaResponseInjectCreatedEvent
                ) {
                    responseInjectCreated.validate()
                }

                override fun visitResponseInjectFailed(
                    responseInjectFailed: BetaResponseInjectFailedEvent
                ) {
                    responseInjectFailed.validate()
                }

                override fun visitContentPartBufferCreated(
                    contentPartBufferCreated: BetaResponseContentPartBufferCreatedEvent
                ) {
                    contentPartBufferCreated.validate()
                }

                override fun visitContentPartBufferAppended(
                    contentPartBufferAppended: BetaResponseContentPartBufferAppendedEvent
                ) {
                    contentPartBufferAppended.validate()
                }

                override fun visitContentPartBufferDeleted(
                    contentPartBufferDeleted: BetaResponseContentPartBufferDeletedEvent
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
                override fun visitResponseAudioDelta(
                    responseAudioDelta: BetaResponseAudioDeltaEvent
                ) = responseAudioDelta.validity()

                override fun visitResponseAudioDone(responseAudioDone: BetaResponseAudioDoneEvent) =
                    responseAudioDone.validity()

                override fun visitResponseAudioTranscriptDelta(
                    responseAudioTranscriptDelta: BetaResponseAudioTranscriptDeltaEvent
                ) = responseAudioTranscriptDelta.validity()

                override fun visitResponseAudioTranscriptDone(
                    responseAudioTranscriptDone: BetaResponseAudioTranscriptDoneEvent
                ) = responseAudioTranscriptDone.validity()

                override fun visitResponseCodeInterpreterCallCodeDelta(
                    responseCodeInterpreterCallCodeDelta:
                        BetaResponseCodeInterpreterCallCodeDeltaEvent
                ) = responseCodeInterpreterCallCodeDelta.validity()

                override fun visitResponseCodeInterpreterCallCodeDone(
                    responseCodeInterpreterCallCodeDone:
                        BetaResponseCodeInterpreterCallCodeDoneEvent
                ) = responseCodeInterpreterCallCodeDone.validity()

                override fun visitResponseCodeInterpreterCallCompleted(
                    responseCodeInterpreterCallCompleted:
                        BetaResponseCodeInterpreterCallCompletedEvent
                ) = responseCodeInterpreterCallCompleted.validity()

                override fun visitResponseCodeInterpreterCallInProgress(
                    responseCodeInterpreterCallInProgress:
                        BetaResponseCodeInterpreterCallInProgressEvent
                ) = responseCodeInterpreterCallInProgress.validity()

                override fun visitResponseCodeInterpreterCallInterpreting(
                    responseCodeInterpreterCallInterpreting:
                        BetaResponseCodeInterpreterCallInterpretingEvent
                ) = responseCodeInterpreterCallInterpreting.validity()

                override fun visitResponseCompactionCompacting(
                    responseCompactionCompacting: BetaResponseCompactionCompactingEvent
                ) = responseCompactionCompacting.validity()

                override fun visitResponseCompleted(responseCompleted: BetaResponseCompletedEvent) =
                    responseCompleted.validity()

                override fun visitResponseContentPartAdded(
                    responseContentPartAdded: BetaResponseContentPartAddedEvent
                ) = responseContentPartAdded.validity()

                override fun visitResponseContentPartDone(
                    responseContentPartDone: BetaResponseContentPartDoneEvent
                ) = responseContentPartDone.validity()

                override fun visitResponseCreated(responseCreated: BetaResponseCreatedEvent) =
                    responseCreated.validity()

                override fun visitResponseFileSearchCallCompleted(
                    responseFileSearchCallCompleted: BetaResponseFileSearchCallCompletedEvent
                ) = responseFileSearchCallCompleted.validity()

                override fun visitResponseFileSearchCallInProgress(
                    responseFileSearchCallInProgress: BetaResponseFileSearchCallInProgressEvent
                ) = responseFileSearchCallInProgress.validity()

                override fun visitResponseFileSearchCallSearching(
                    responseFileSearchCallSearching: BetaResponseFileSearchCallSearchingEvent
                ) = responseFileSearchCallSearching.validity()

                override fun visitResponseFunctionCallArgumentsDelta(
                    responseFunctionCallArgumentsDelta: BetaResponseFunctionCallArgumentsDeltaEvent
                ) = responseFunctionCallArgumentsDelta.validity()

                override fun visitResponseFunctionCallArgumentsDone(
                    responseFunctionCallArgumentsDone: BetaResponseFunctionCallArgumentsDoneEvent
                ) = responseFunctionCallArgumentsDone.validity()

                override fun visitResponseShellCallCommandAdded(
                    responseShellCallCommandAdded: BetaResponseShellCallCommandAddedEvent
                ) = responseShellCallCommandAdded.validity()

                override fun visitResponseShellCallCommandDelta(
                    responseShellCallCommandDelta: BetaResponseShellCallCommandDeltaEvent
                ) = responseShellCallCommandDelta.validity()

                override fun visitResponseShellCallCommandDone(
                    responseShellCallCommandDone: BetaResponseShellCallCommandDoneEvent
                ) = responseShellCallCommandDone.validity()

                override fun visitResponseShellCallOutputContentDelta(
                    responseShellCallOutputContentDelta:
                        BetaResponseShellCallOutputContentDeltaEvent
                ) = responseShellCallOutputContentDelta.validity()

                override fun visitResponseShellCallOutputContentDone(
                    responseShellCallOutputContentDone: BetaResponseShellCallOutputContentDoneEvent
                ) = responseShellCallOutputContentDone.validity()

                override fun visitResponseInProgress(
                    responseInProgress: BetaResponseInProgressEvent
                ) = responseInProgress.validity()

                override fun visitResponseFailed(responseFailed: BetaResponseFailedEvent) =
                    responseFailed.validity()

                override fun visitResponseIncomplete(
                    responseIncomplete: BetaResponseIncompleteEvent
                ) = responseIncomplete.validity()

                override fun visitResponseOutputItemAdded(
                    responseOutputItemAdded: BetaResponseOutputItemAddedEvent
                ) = responseOutputItemAdded.validity()

                override fun visitResponseOutputItemDone(
                    responseOutputItemDone: BetaResponseOutputItemDoneEvent
                ) = responseOutputItemDone.validity()

                override fun visitResponseReasoningSummaryPartAdded(
                    responseReasoningSummaryPartAdded: BetaResponseReasoningSummaryPartAddedEvent
                ) = responseReasoningSummaryPartAdded.validity()

                override fun visitResponseReasoningSummaryPartDone(
                    responseReasoningSummaryPartDone: BetaResponseReasoningSummaryPartDoneEvent
                ) = responseReasoningSummaryPartDone.validity()

                override fun visitResponseReasoningSummaryTextDelta(
                    responseReasoningSummaryTextDelta: BetaResponseReasoningSummaryTextDeltaEvent
                ) = responseReasoningSummaryTextDelta.validity()

                override fun visitResponseReasoningSummaryTextDone(
                    responseReasoningSummaryTextDone: BetaResponseReasoningSummaryTextDoneEvent
                ) = responseReasoningSummaryTextDone.validity()

                override fun visitResponseReasoningTextDelta(
                    responseReasoningTextDelta: BetaResponseReasoningTextDeltaEvent
                ) = responseReasoningTextDelta.validity()

                override fun visitResponseReasoningTextDone(
                    responseReasoningTextDone: BetaResponseReasoningTextDoneEvent
                ) = responseReasoningTextDone.validity()

                override fun visitResponseRefusalDelta(
                    responseRefusalDelta: BetaResponseRefusalDeltaEvent
                ) = responseRefusalDelta.validity()

                override fun visitResponseRefusalDone(
                    responseRefusalDone: BetaResponseRefusalDoneEvent
                ) = responseRefusalDone.validity()

                override fun visitResponseOutputTextDelta(
                    responseOutputTextDelta: BetaResponseTextDeltaEvent
                ) = responseOutputTextDelta.validity()

                override fun visitResponseOutputTextDone(
                    responseOutputTextDone: BetaResponseTextDoneEvent
                ) = responseOutputTextDone.validity()

                override fun visitResponseWebSearchCallCompleted(
                    responseWebSearchCallCompleted: BetaResponseWebSearchCallCompletedEvent
                ) = responseWebSearchCallCompleted.validity()

                override fun visitResponseWebSearchCallInProgress(
                    responseWebSearchCallInProgress: BetaResponseWebSearchCallInProgressEvent
                ) = responseWebSearchCallInProgress.validity()

                override fun visitResponseWebSearchCallSearching(
                    responseWebSearchCallSearching: BetaResponseWebSearchCallSearchingEvent
                ) = responseWebSearchCallSearching.validity()

                override fun visitResponseImageGenerationCallCompleted(
                    responseImageGenerationCallCompleted: BetaResponseImageGenCallCompletedEvent
                ) = responseImageGenerationCallCompleted.validity()

                override fun visitResponseImageGenerationCallGenerating(
                    responseImageGenerationCallGenerating: BetaResponseImageGenCallGeneratingEvent
                ) = responseImageGenerationCallGenerating.validity()

                override fun visitResponseImageGenerationCallInProgress(
                    responseImageGenerationCallInProgress: BetaResponseImageGenCallInProgressEvent
                ) = responseImageGenerationCallInProgress.validity()

                override fun visitResponseImageGenerationCallPartialImage(
                    responseImageGenerationCallPartialImage:
                        BetaResponseImageGenCallPartialImageEvent
                ) = responseImageGenerationCallPartialImage.validity()

                override fun visitResponseMcpCallArgumentsDelta(
                    responseMcpCallArgumentsDelta: BetaResponseMcpCallArgumentsDeltaEvent
                ) = responseMcpCallArgumentsDelta.validity()

                override fun visitResponseMcpCallArgumentsDone(
                    responseMcpCallArgumentsDone: BetaResponseMcpCallArgumentsDoneEvent
                ) = responseMcpCallArgumentsDone.validity()

                override fun visitResponseMcpCallCompleted(
                    responseMcpCallCompleted: BetaResponseMcpCallCompletedEvent
                ) = responseMcpCallCompleted.validity()

                override fun visitResponseMcpCallFailed(
                    responseMcpCallFailed: BetaResponseMcpCallFailedEvent
                ) = responseMcpCallFailed.validity()

                override fun visitResponseMcpCallInProgress(
                    responseMcpCallInProgress: BetaResponseMcpCallInProgressEvent
                ) = responseMcpCallInProgress.validity()

                override fun visitResponseMcpListToolsCompleted(
                    responseMcpListToolsCompleted: BetaResponseMcpListToolsCompletedEvent
                ) = responseMcpListToolsCompleted.validity()

                override fun visitResponseMcpListToolsFailed(
                    responseMcpListToolsFailed: BetaResponseMcpListToolsFailedEvent
                ) = responseMcpListToolsFailed.validity()

                override fun visitResponseMcpListToolsInProgress(
                    responseMcpListToolsInProgress: BetaResponseMcpListToolsInProgressEvent
                ) = responseMcpListToolsInProgress.validity()

                override fun visitResponseOutputTextAnnotationAdded(
                    responseOutputTextAnnotationAdded: BetaResponseOutputTextAnnotationAddedEvent
                ) = responseOutputTextAnnotationAdded.validity()

                override fun visitResponseQueued(responseQueued: BetaResponseQueuedEvent) =
                    responseQueued.validity()

                override fun visitResponseCustomToolCallInputDelta(
                    responseCustomToolCallInputDelta: BetaResponseCustomToolCallInputDeltaEvent
                ) = responseCustomToolCallInputDelta.validity()

                override fun visitResponseCustomToolCallInputDone(
                    responseCustomToolCallInputDone: BetaResponseCustomToolCallInputDoneEvent
                ) = responseCustomToolCallInputDone.validity()

                override fun visitError(error: BetaResponseWsError) = error.validity()

                override fun visitResponseSteerAccepted(
                    responseSteerAccepted: BetaResponseSteerAcceptedEvent
                ) = responseSteerAccepted.validity()

                override fun visitResponseSteerPending(
                    responseSteerPending: BetaResponseSteerPendingEvent
                ) = responseSteerPending.validity()

                override fun visitResponseSteerFailed(
                    responseSteerFailed: BetaResponseSteerFailedEvent
                ) = responseSteerFailed.validity()

                override fun visitResponseInjectCreated(
                    responseInjectCreated: BetaResponseInjectCreatedEvent
                ) = responseInjectCreated.validity()

                override fun visitResponseInjectFailed(
                    responseInjectFailed: BetaResponseInjectFailedEvent
                ) = responseInjectFailed.validity()

                override fun visitContentPartBufferCreated(
                    contentPartBufferCreated: BetaResponseContentPartBufferCreatedEvent
                ) = contentPartBufferCreated.validity()

                override fun visitContentPartBufferAppended(
                    contentPartBufferAppended: BetaResponseContentPartBufferAppendedEvent
                ) = contentPartBufferAppended.validity()

                override fun visitContentPartBufferDeleted(
                    contentPartBufferDeleted: BetaResponseContentPartBufferDeletedEvent
                ) = contentPartBufferDeleted.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponsesServerEvent &&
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
            responseInjectCreated == other.responseInjectCreated &&
            responseInjectFailed == other.responseInjectFailed &&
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
                responseInjectCreated != null ||
                responseInjectFailed != null ||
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
                responseInjectCreated == null &&
                responseInjectFailed == null &&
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
                responseInjectCreated,
                responseInjectFailed,
                contentPartBufferCreated,
                contentPartBufferAppended,
                contentPartBufferDeleted,
            )

    override fun toString(): String =
        when {
            responseAudioDelta != null ->
                "BetaResponsesServerEvent{responseAudioDelta=$responseAudioDelta}"
            responseAudioDone != null ->
                "BetaResponsesServerEvent{responseAudioDone=$responseAudioDone}"
            responseAudioTranscriptDelta != null ->
                "BetaResponsesServerEvent{responseAudioTranscriptDelta=$responseAudioTranscriptDelta}"
            responseAudioTranscriptDone != null ->
                "BetaResponsesServerEvent{responseAudioTranscriptDone=$responseAudioTranscriptDone}"
            responseCodeInterpreterCallCodeDelta != null ->
                "BetaResponsesServerEvent{responseCodeInterpreterCallCodeDelta=$responseCodeInterpreterCallCodeDelta}"
            responseCodeInterpreterCallCodeDone != null ->
                "BetaResponsesServerEvent{responseCodeInterpreterCallCodeDone=$responseCodeInterpreterCallCodeDone}"
            responseCodeInterpreterCallCompleted != null ->
                "BetaResponsesServerEvent{responseCodeInterpreterCallCompleted=$responseCodeInterpreterCallCompleted}"
            responseCodeInterpreterCallInProgress != null ->
                "BetaResponsesServerEvent{responseCodeInterpreterCallInProgress=$responseCodeInterpreterCallInProgress}"
            responseCodeInterpreterCallInterpreting != null ->
                "BetaResponsesServerEvent{responseCodeInterpreterCallInterpreting=$responseCodeInterpreterCallInterpreting}"
            responseCompactionCompacting != null ->
                "BetaResponsesServerEvent{responseCompactionCompacting=$responseCompactionCompacting}"
            responseCompleted != null ->
                "BetaResponsesServerEvent{responseCompleted=$responseCompleted}"
            responseContentPartAdded != null ->
                "BetaResponsesServerEvent{responseContentPartAdded=$responseContentPartAdded}"
            responseContentPartDone != null ->
                "BetaResponsesServerEvent{responseContentPartDone=$responseContentPartDone}"
            responseCreated != null -> "BetaResponsesServerEvent{responseCreated=$responseCreated}"
            responseFileSearchCallCompleted != null ->
                "BetaResponsesServerEvent{responseFileSearchCallCompleted=$responseFileSearchCallCompleted}"
            responseFileSearchCallInProgress != null ->
                "BetaResponsesServerEvent{responseFileSearchCallInProgress=$responseFileSearchCallInProgress}"
            responseFileSearchCallSearching != null ->
                "BetaResponsesServerEvent{responseFileSearchCallSearching=$responseFileSearchCallSearching}"
            responseFunctionCallArgumentsDelta != null ->
                "BetaResponsesServerEvent{responseFunctionCallArgumentsDelta=$responseFunctionCallArgumentsDelta}"
            responseFunctionCallArgumentsDone != null ->
                "BetaResponsesServerEvent{responseFunctionCallArgumentsDone=$responseFunctionCallArgumentsDone}"
            responseShellCallCommandAdded != null ->
                "BetaResponsesServerEvent{responseShellCallCommandAdded=$responseShellCallCommandAdded}"
            responseShellCallCommandDelta != null ->
                "BetaResponsesServerEvent{responseShellCallCommandDelta=$responseShellCallCommandDelta}"
            responseShellCallCommandDone != null ->
                "BetaResponsesServerEvent{responseShellCallCommandDone=$responseShellCallCommandDone}"
            responseShellCallOutputContentDelta != null ->
                "BetaResponsesServerEvent{responseShellCallOutputContentDelta=$responseShellCallOutputContentDelta}"
            responseShellCallOutputContentDone != null ->
                "BetaResponsesServerEvent{responseShellCallOutputContentDone=$responseShellCallOutputContentDone}"
            responseInProgress != null ->
                "BetaResponsesServerEvent{responseInProgress=$responseInProgress}"
            responseFailed != null -> "BetaResponsesServerEvent{responseFailed=$responseFailed}"
            responseIncomplete != null ->
                "BetaResponsesServerEvent{responseIncomplete=$responseIncomplete}"
            responseOutputItemAdded != null ->
                "BetaResponsesServerEvent{responseOutputItemAdded=$responseOutputItemAdded}"
            responseOutputItemDone != null ->
                "BetaResponsesServerEvent{responseOutputItemDone=$responseOutputItemDone}"
            responseReasoningSummaryPartAdded != null ->
                "BetaResponsesServerEvent{responseReasoningSummaryPartAdded=$responseReasoningSummaryPartAdded}"
            responseReasoningSummaryPartDone != null ->
                "BetaResponsesServerEvent{responseReasoningSummaryPartDone=$responseReasoningSummaryPartDone}"
            responseReasoningSummaryTextDelta != null ->
                "BetaResponsesServerEvent{responseReasoningSummaryTextDelta=$responseReasoningSummaryTextDelta}"
            responseReasoningSummaryTextDone != null ->
                "BetaResponsesServerEvent{responseReasoningSummaryTextDone=$responseReasoningSummaryTextDone}"
            responseReasoningTextDelta != null ->
                "BetaResponsesServerEvent{responseReasoningTextDelta=$responseReasoningTextDelta}"
            responseReasoningTextDone != null ->
                "BetaResponsesServerEvent{responseReasoningTextDone=$responseReasoningTextDone}"
            responseRefusalDelta != null ->
                "BetaResponsesServerEvent{responseRefusalDelta=$responseRefusalDelta}"
            responseRefusalDone != null ->
                "BetaResponsesServerEvent{responseRefusalDone=$responseRefusalDone}"
            responseOutputTextDelta != null ->
                "BetaResponsesServerEvent{responseOutputTextDelta=$responseOutputTextDelta}"
            responseOutputTextDone != null ->
                "BetaResponsesServerEvent{responseOutputTextDone=$responseOutputTextDone}"
            responseWebSearchCallCompleted != null ->
                "BetaResponsesServerEvent{responseWebSearchCallCompleted=$responseWebSearchCallCompleted}"
            responseWebSearchCallInProgress != null ->
                "BetaResponsesServerEvent{responseWebSearchCallInProgress=$responseWebSearchCallInProgress}"
            responseWebSearchCallSearching != null ->
                "BetaResponsesServerEvent{responseWebSearchCallSearching=$responseWebSearchCallSearching}"
            responseImageGenerationCallCompleted != null ->
                "BetaResponsesServerEvent{responseImageGenerationCallCompleted=$responseImageGenerationCallCompleted}"
            responseImageGenerationCallGenerating != null ->
                "BetaResponsesServerEvent{responseImageGenerationCallGenerating=$responseImageGenerationCallGenerating}"
            responseImageGenerationCallInProgress != null ->
                "BetaResponsesServerEvent{responseImageGenerationCallInProgress=$responseImageGenerationCallInProgress}"
            responseImageGenerationCallPartialImage != null ->
                "BetaResponsesServerEvent{responseImageGenerationCallPartialImage=$responseImageGenerationCallPartialImage}"
            responseMcpCallArgumentsDelta != null ->
                "BetaResponsesServerEvent{responseMcpCallArgumentsDelta=$responseMcpCallArgumentsDelta}"
            responseMcpCallArgumentsDone != null ->
                "BetaResponsesServerEvent{responseMcpCallArgumentsDone=$responseMcpCallArgumentsDone}"
            responseMcpCallCompleted != null ->
                "BetaResponsesServerEvent{responseMcpCallCompleted=$responseMcpCallCompleted}"
            responseMcpCallFailed != null ->
                "BetaResponsesServerEvent{responseMcpCallFailed=$responseMcpCallFailed}"
            responseMcpCallInProgress != null ->
                "BetaResponsesServerEvent{responseMcpCallInProgress=$responseMcpCallInProgress}"
            responseMcpListToolsCompleted != null ->
                "BetaResponsesServerEvent{responseMcpListToolsCompleted=$responseMcpListToolsCompleted}"
            responseMcpListToolsFailed != null ->
                "BetaResponsesServerEvent{responseMcpListToolsFailed=$responseMcpListToolsFailed}"
            responseMcpListToolsInProgress != null ->
                "BetaResponsesServerEvent{responseMcpListToolsInProgress=$responseMcpListToolsInProgress}"
            responseOutputTextAnnotationAdded != null ->
                "BetaResponsesServerEvent{responseOutputTextAnnotationAdded=$responseOutputTextAnnotationAdded}"
            responseQueued != null -> "BetaResponsesServerEvent{responseQueued=$responseQueued}"
            responseCustomToolCallInputDelta != null ->
                "BetaResponsesServerEvent{responseCustomToolCallInputDelta=$responseCustomToolCallInputDelta}"
            responseCustomToolCallInputDone != null ->
                "BetaResponsesServerEvent{responseCustomToolCallInputDone=$responseCustomToolCallInputDone}"
            error != null -> "BetaResponsesServerEvent{error=$error}"
            responseSteerAccepted != null ->
                "BetaResponsesServerEvent{responseSteerAccepted=$responseSteerAccepted}"
            responseSteerPending != null ->
                "BetaResponsesServerEvent{responseSteerPending=$responseSteerPending}"
            responseSteerFailed != null ->
                "BetaResponsesServerEvent{responseSteerFailed=$responseSteerFailed}"
            responseInjectCreated != null ->
                "BetaResponsesServerEvent{responseInjectCreated=$responseInjectCreated}"
            responseInjectFailed != null ->
                "BetaResponsesServerEvent{responseInjectFailed=$responseInjectFailed}"
            contentPartBufferCreated != null ->
                "BetaResponsesServerEvent{contentPartBufferCreated=$contentPartBufferCreated}"
            contentPartBufferAppended != null ->
                "BetaResponsesServerEvent{contentPartBufferAppended=$contentPartBufferAppended}"
            contentPartBufferDeleted != null ->
                "BetaResponsesServerEvent{contentPartBufferDeleted=$contentPartBufferDeleted}"
            _json != null -> "BetaResponsesServerEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponsesServerEvent")
        }

    companion object {

        /** Emitted when there is a partial audio response. */
        @JvmStatic
        fun ofResponseAudioDelta(responseAudioDelta: BetaResponseAudioDeltaEvent) =
            BetaResponsesServerEvent(responseAudioDelta = responseAudioDelta)

        /** Emitted when the audio response is complete. */
        @JvmStatic
        fun ofResponseAudioDone(responseAudioDone: BetaResponseAudioDoneEvent) =
            BetaResponsesServerEvent(responseAudioDone = responseAudioDone)

        /** Emitted when there is a partial transcript of audio. */
        @JvmStatic
        fun ofResponseAudioTranscriptDelta(
            responseAudioTranscriptDelta: BetaResponseAudioTranscriptDeltaEvent
        ) = BetaResponsesServerEvent(responseAudioTranscriptDelta = responseAudioTranscriptDelta)

        /** Emitted when the full audio transcript is completed. */
        @JvmStatic
        fun ofResponseAudioTranscriptDone(
            responseAudioTranscriptDone: BetaResponseAudioTranscriptDoneEvent
        ) = BetaResponsesServerEvent(responseAudioTranscriptDone = responseAudioTranscriptDone)

        /** Emitted when a partial code snippet is streamed by the code interpreter. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCodeDelta(
            responseCodeInterpreterCallCodeDelta: BetaResponseCodeInterpreterCallCodeDeltaEvent
        ) =
            BetaResponsesServerEvent(
                responseCodeInterpreterCallCodeDelta = responseCodeInterpreterCallCodeDelta
            )

        /** Emitted when the code snippet is finalized by the code interpreter. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCodeDone(
            responseCodeInterpreterCallCodeDone: BetaResponseCodeInterpreterCallCodeDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseCodeInterpreterCallCodeDone = responseCodeInterpreterCallCodeDone
            )

        /** Emitted when the code interpreter call is completed. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallCompleted(
            responseCodeInterpreterCallCompleted: BetaResponseCodeInterpreterCallCompletedEvent
        ) =
            BetaResponsesServerEvent(
                responseCodeInterpreterCallCompleted = responseCodeInterpreterCallCompleted
            )

        /** Emitted when a code interpreter call is in progress. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallInProgress(
            responseCodeInterpreterCallInProgress: BetaResponseCodeInterpreterCallInProgressEvent
        ) =
            BetaResponsesServerEvent(
                responseCodeInterpreterCallInProgress = responseCodeInterpreterCallInProgress
            )

        /** Emitted when the code interpreter is actively interpreting the code snippet. */
        @JvmStatic
        fun ofResponseCodeInterpreterCallInterpreting(
            responseCodeInterpreterCallInterpreting:
                BetaResponseCodeInterpreterCallInterpretingEvent
        ) =
            BetaResponsesServerEvent(
                responseCodeInterpreterCallInterpreting = responseCodeInterpreterCallInterpreting
            )

        /**
         * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
         * content.
         */
        @JvmStatic
        fun ofResponseCompactionCompacting(
            responseCompactionCompacting: BetaResponseCompactionCompactingEvent
        ) = BetaResponsesServerEvent(responseCompactionCompacting = responseCompactionCompacting)

        /** Emitted when the model response is complete. */
        @JvmStatic
        fun ofResponseCompleted(responseCompleted: BetaResponseCompletedEvent) =
            BetaResponsesServerEvent(responseCompleted = responseCompleted)

        /** Emitted when a new content part is added. */
        @JvmStatic
        fun ofResponseContentPartAdded(
            responseContentPartAdded: BetaResponseContentPartAddedEvent
        ) = BetaResponsesServerEvent(responseContentPartAdded = responseContentPartAdded)

        /** Emitted when a content part is done. */
        @JvmStatic
        fun ofResponseContentPartDone(responseContentPartDone: BetaResponseContentPartDoneEvent) =
            BetaResponsesServerEvent(responseContentPartDone = responseContentPartDone)

        /** An event that is emitted when a response is created. */
        @JvmStatic
        fun ofResponseCreated(responseCreated: BetaResponseCreatedEvent) =
            BetaResponsesServerEvent(responseCreated = responseCreated)

        /** Emitted when a file search call is completed (results found). */
        @JvmStatic
        fun ofResponseFileSearchCallCompleted(
            responseFileSearchCallCompleted: BetaResponseFileSearchCallCompletedEvent
        ) =
            BetaResponsesServerEvent(
                responseFileSearchCallCompleted = responseFileSearchCallCompleted
            )

        /** Emitted when a file search call is initiated. */
        @JvmStatic
        fun ofResponseFileSearchCallInProgress(
            responseFileSearchCallInProgress: BetaResponseFileSearchCallInProgressEvent
        ) =
            BetaResponsesServerEvent(
                responseFileSearchCallInProgress = responseFileSearchCallInProgress
            )

        /** Emitted when a file search is currently searching. */
        @JvmStatic
        fun ofResponseFileSearchCallSearching(
            responseFileSearchCallSearching: BetaResponseFileSearchCallSearchingEvent
        ) =
            BetaResponsesServerEvent(
                responseFileSearchCallSearching = responseFileSearchCallSearching
            )

        /** Emitted when there is a partial function-call arguments delta. */
        @JvmStatic
        fun ofResponseFunctionCallArgumentsDelta(
            responseFunctionCallArgumentsDelta: BetaResponseFunctionCallArgumentsDeltaEvent
        ) =
            BetaResponsesServerEvent(
                responseFunctionCallArgumentsDelta = responseFunctionCallArgumentsDelta
            )

        /** Emitted when function-call arguments are finalized. */
        @JvmStatic
        fun ofResponseFunctionCallArgumentsDone(
            responseFunctionCallArgumentsDone: BetaResponseFunctionCallArgumentsDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseFunctionCallArgumentsDone = responseFunctionCallArgumentsDone
            )

        /** A streaming event that indicated a shell command was added to a tool call. */
        @JvmStatic
        fun ofResponseShellCallCommandAdded(
            responseShellCallCommandAdded: BetaResponseShellCallCommandAddedEvent
        ) = BetaResponsesServerEvent(responseShellCallCommandAdded = responseShellCallCommandAdded)

        /** A streaming event that indicated a shell command was incrementally updated. */
        @JvmStatic
        fun ofResponseShellCallCommandDelta(
            responseShellCallCommandDelta: BetaResponseShellCallCommandDeltaEvent
        ) = BetaResponsesServerEvent(responseShellCallCommandDelta = responseShellCallCommandDelta)

        /** A streaming event that indicated a shell command was completed. */
        @JvmStatic
        fun ofResponseShellCallCommandDone(
            responseShellCallCommandDone: BetaResponseShellCallCommandDoneEvent
        ) = BetaResponsesServerEvent(responseShellCallCommandDone = responseShellCallCommandDone)

        /** A streaming event that indicated shell call output was incrementally added. */
        @JvmStatic
        fun ofResponseShellCallOutputContentDelta(
            responseShellCallOutputContentDelta: BetaResponseShellCallOutputContentDeltaEvent
        ) =
            BetaResponsesServerEvent(
                responseShellCallOutputContentDelta = responseShellCallOutputContentDelta
            )

        /** A streaming event that indicated shell call output was completed. */
        @JvmStatic
        fun ofResponseShellCallOutputContentDone(
            responseShellCallOutputContentDone: BetaResponseShellCallOutputContentDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseShellCallOutputContentDone = responseShellCallOutputContentDone
            )

        /** Emitted when the response is in progress. */
        @JvmStatic
        fun ofResponseInProgress(responseInProgress: BetaResponseInProgressEvent) =
            BetaResponsesServerEvent(responseInProgress = responseInProgress)

        /** An event that is emitted when a response fails. */
        @JvmStatic
        fun ofResponseFailed(responseFailed: BetaResponseFailedEvent) =
            BetaResponsesServerEvent(responseFailed = responseFailed)

        /**
         * An event that is emitted when a response finishes as incomplete.
         *
         * Over WebSocket, steering can finish a response with `response.incomplete_details.reason`
         * set to `steered`, followed automatically by a successor `response.created` that commits
         * the queued steering input.
         */
        @JvmStatic
        fun ofResponseIncomplete(responseIncomplete: BetaResponseIncompleteEvent) =
            BetaResponsesServerEvent(responseIncomplete = responseIncomplete)

        /** Emitted when a new output item is added. */
        @JvmStatic
        fun ofResponseOutputItemAdded(responseOutputItemAdded: BetaResponseOutputItemAddedEvent) =
            BetaResponsesServerEvent(responseOutputItemAdded = responseOutputItemAdded)

        /** Emitted when an output item is marked done. */
        @JvmStatic
        fun ofResponseOutputItemDone(responseOutputItemDone: BetaResponseOutputItemDoneEvent) =
            BetaResponsesServerEvent(responseOutputItemDone = responseOutputItemDone)

        /** Emitted when a new reasoning summary part is added. */
        @JvmStatic
        fun ofResponseReasoningSummaryPartAdded(
            responseReasoningSummaryPartAdded: BetaResponseReasoningSummaryPartAddedEvent
        ) =
            BetaResponsesServerEvent(
                responseReasoningSummaryPartAdded = responseReasoningSummaryPartAdded
            )

        /** Emitted when a reasoning summary part is completed. */
        @JvmStatic
        fun ofResponseReasoningSummaryPartDone(
            responseReasoningSummaryPartDone: BetaResponseReasoningSummaryPartDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseReasoningSummaryPartDone = responseReasoningSummaryPartDone
            )

        /** Emitted when a delta is added to a reasoning summary text. */
        @JvmStatic
        fun ofResponseReasoningSummaryTextDelta(
            responseReasoningSummaryTextDelta: BetaResponseReasoningSummaryTextDeltaEvent
        ) =
            BetaResponsesServerEvent(
                responseReasoningSummaryTextDelta = responseReasoningSummaryTextDelta
            )

        /** Emitted when a reasoning summary text is completed. */
        @JvmStatic
        fun ofResponseReasoningSummaryTextDone(
            responseReasoningSummaryTextDone: BetaResponseReasoningSummaryTextDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseReasoningSummaryTextDone = responseReasoningSummaryTextDone
            )

        /** Emitted when a delta is added to a reasoning text. */
        @JvmStatic
        fun ofResponseReasoningTextDelta(
            responseReasoningTextDelta: BetaResponseReasoningTextDeltaEvent
        ) = BetaResponsesServerEvent(responseReasoningTextDelta = responseReasoningTextDelta)

        /** Emitted when a reasoning text is completed. */
        @JvmStatic
        fun ofResponseReasoningTextDone(
            responseReasoningTextDone: BetaResponseReasoningTextDoneEvent
        ) = BetaResponsesServerEvent(responseReasoningTextDone = responseReasoningTextDone)

        /** Emitted when there is a partial refusal text. */
        @JvmStatic
        fun ofResponseRefusalDelta(responseRefusalDelta: BetaResponseRefusalDeltaEvent) =
            BetaResponsesServerEvent(responseRefusalDelta = responseRefusalDelta)

        /** Emitted when refusal text is finalized. */
        @JvmStatic
        fun ofResponseRefusalDone(responseRefusalDone: BetaResponseRefusalDoneEvent) =
            BetaResponsesServerEvent(responseRefusalDone = responseRefusalDone)

        /** Emitted when there is an additional text delta. */
        @JvmStatic
        fun ofResponseOutputTextDelta(responseOutputTextDelta: BetaResponseTextDeltaEvent) =
            BetaResponsesServerEvent(responseOutputTextDelta = responseOutputTextDelta)

        /** Emitted when text content is finalized. */
        @JvmStatic
        fun ofResponseOutputTextDone(responseOutputTextDone: BetaResponseTextDoneEvent) =
            BetaResponsesServerEvent(responseOutputTextDone = responseOutputTextDone)

        /** Emitted when a web search call is completed. */
        @JvmStatic
        fun ofResponseWebSearchCallCompleted(
            responseWebSearchCallCompleted: BetaResponseWebSearchCallCompletedEvent
        ) =
            BetaResponsesServerEvent(
                responseWebSearchCallCompleted = responseWebSearchCallCompleted
            )

        /** Emitted when a web search call is initiated. */
        @JvmStatic
        fun ofResponseWebSearchCallInProgress(
            responseWebSearchCallInProgress: BetaResponseWebSearchCallInProgressEvent
        ) =
            BetaResponsesServerEvent(
                responseWebSearchCallInProgress = responseWebSearchCallInProgress
            )

        /** Emitted when a web search call is executing. */
        @JvmStatic
        fun ofResponseWebSearchCallSearching(
            responseWebSearchCallSearching: BetaResponseWebSearchCallSearchingEvent
        ) =
            BetaResponsesServerEvent(
                responseWebSearchCallSearching = responseWebSearchCallSearching
            )

        /**
         * Emitted when an image generation tool call has completed and the final image is
         * available.
         */
        @JvmStatic
        fun ofResponseImageGenerationCallCompleted(
            responseImageGenerationCallCompleted: BetaResponseImageGenCallCompletedEvent
        ) =
            BetaResponsesServerEvent(
                responseImageGenerationCallCompleted = responseImageGenerationCallCompleted
            )

        /**
         * Emitted when an image generation tool call is actively generating an image (intermediate
         * state).
         */
        @JvmStatic
        fun ofResponseImageGenerationCallGenerating(
            responseImageGenerationCallGenerating: BetaResponseImageGenCallGeneratingEvent
        ) =
            BetaResponsesServerEvent(
                responseImageGenerationCallGenerating = responseImageGenerationCallGenerating
            )

        /** Emitted when an image generation tool call is in progress. */
        @JvmStatic
        fun ofResponseImageGenerationCallInProgress(
            responseImageGenerationCallInProgress: BetaResponseImageGenCallInProgressEvent
        ) =
            BetaResponsesServerEvent(
                responseImageGenerationCallInProgress = responseImageGenerationCallInProgress
            )

        /** Emitted when a partial image is available during image generation streaming. */
        @JvmStatic
        fun ofResponseImageGenerationCallPartialImage(
            responseImageGenerationCallPartialImage: BetaResponseImageGenCallPartialImageEvent
        ) =
            BetaResponsesServerEvent(
                responseImageGenerationCallPartialImage = responseImageGenerationCallPartialImage
            )

        /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
        @JvmStatic
        fun ofResponseMcpCallArgumentsDelta(
            responseMcpCallArgumentsDelta: BetaResponseMcpCallArgumentsDeltaEvent
        ) = BetaResponsesServerEvent(responseMcpCallArgumentsDelta = responseMcpCallArgumentsDelta)

        /** Emitted when the arguments for an MCP tool call are finalized. */
        @JvmStatic
        fun ofResponseMcpCallArgumentsDone(
            responseMcpCallArgumentsDone: BetaResponseMcpCallArgumentsDoneEvent
        ) = BetaResponsesServerEvent(responseMcpCallArgumentsDone = responseMcpCallArgumentsDone)

        /** Emitted when an MCP tool call has completed successfully. */
        @JvmStatic
        fun ofResponseMcpCallCompleted(
            responseMcpCallCompleted: BetaResponseMcpCallCompletedEvent
        ) = BetaResponsesServerEvent(responseMcpCallCompleted = responseMcpCallCompleted)

        /** Emitted when an MCP tool call has failed. */
        @JvmStatic
        fun ofResponseMcpCallFailed(responseMcpCallFailed: BetaResponseMcpCallFailedEvent) =
            BetaResponsesServerEvent(responseMcpCallFailed = responseMcpCallFailed)

        /** Emitted when an MCP tool call is in progress. */
        @JvmStatic
        fun ofResponseMcpCallInProgress(
            responseMcpCallInProgress: BetaResponseMcpCallInProgressEvent
        ) = BetaResponsesServerEvent(responseMcpCallInProgress = responseMcpCallInProgress)

        /** Emitted when the list of available MCP tools has been successfully retrieved. */
        @JvmStatic
        fun ofResponseMcpListToolsCompleted(
            responseMcpListToolsCompleted: BetaResponseMcpListToolsCompletedEvent
        ) = BetaResponsesServerEvent(responseMcpListToolsCompleted = responseMcpListToolsCompleted)

        /** Emitted when the attempt to list available MCP tools has failed. */
        @JvmStatic
        fun ofResponseMcpListToolsFailed(
            responseMcpListToolsFailed: BetaResponseMcpListToolsFailedEvent
        ) = BetaResponsesServerEvent(responseMcpListToolsFailed = responseMcpListToolsFailed)

        /**
         * Emitted when the system is in the process of retrieving the list of available MCP tools.
         */
        @JvmStatic
        fun ofResponseMcpListToolsInProgress(
            responseMcpListToolsInProgress: BetaResponseMcpListToolsInProgressEvent
        ) =
            BetaResponsesServerEvent(
                responseMcpListToolsInProgress = responseMcpListToolsInProgress
            )

        /** Emitted when an annotation is added to output text content. */
        @JvmStatic
        fun ofResponseOutputTextAnnotationAdded(
            responseOutputTextAnnotationAdded: BetaResponseOutputTextAnnotationAddedEvent
        ) =
            BetaResponsesServerEvent(
                responseOutputTextAnnotationAdded = responseOutputTextAnnotationAdded
            )

        /** Emitted when a response is queued and waiting to be processed. */
        @JvmStatic
        fun ofResponseQueued(responseQueued: BetaResponseQueuedEvent) =
            BetaResponsesServerEvent(responseQueued = responseQueued)

        /** Event representing a delta (partial update) to the input of a custom tool call. */
        @JvmStatic
        fun ofResponseCustomToolCallInputDelta(
            responseCustomToolCallInputDelta: BetaResponseCustomToolCallInputDeltaEvent
        ) =
            BetaResponsesServerEvent(
                responseCustomToolCallInputDelta = responseCustomToolCallInputDelta
            )

        /** Event indicating that input for a custom tool call is complete. */
        @JvmStatic
        fun ofResponseCustomToolCallInputDone(
            responseCustomToolCallInputDone: BetaResponseCustomToolCallInputDoneEvent
        ) =
            BetaResponsesServerEvent(
                responseCustomToolCallInputDone = responseCustomToolCallInputDone
            )

        /** Emitted when an error occurs while processing a Responses WebSocket request. */
        @JvmStatic fun ofError(error: BetaResponseWsError) = BetaResponsesServerEvent(error = error)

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
        fun ofResponseSteerAccepted(responseSteerAccepted: BetaResponseSteerAcceptedEvent) =
            BetaResponsesServerEvent(responseSteerAccepted = responseSteerAccepted)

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
        fun ofResponseSteerPending(responseSteerPending: BetaResponseSteerPendingEvent) =
            BetaResponsesServerEvent(responseSteerPending = responseSteerPending)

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
        fun ofResponseSteerFailed(responseSteerFailed: BetaResponseSteerFailedEvent) =
            BetaResponsesServerEvent(responseSteerFailed = responseSteerFailed)

        /**
         * Emitted when all injected input items were validated and committed to the active
         * response.
         */
        @JvmStatic
        fun ofResponseInjectCreated(responseInjectCreated: BetaResponseInjectCreatedEvent) =
            BetaResponsesServerEvent(responseInjectCreated = responseInjectCreated)

        /**
         * Emitted when injected input could not be committed to a response. The event returns the
         * uncommitted raw input so the client can retry it in another response when appropriate.
         */
        @JvmStatic
        fun ofResponseInjectFailed(responseInjectFailed: BetaResponseInjectFailedEvent) =
            BetaResponsesServerEvent(responseInjectFailed = responseInjectFailed)

        /** Acknowledges buffer creation and reports its expiration time. */
        @JvmStatic
        fun ofContentPartBufferCreated(
            contentPartBufferCreated: BetaResponseContentPartBufferCreatedEvent
        ) = BetaResponsesServerEvent(contentPartBufferCreated = contentPartBufferCreated)

        /** Acknowledges an append and reports the refreshed expiration time. */
        @JvmStatic
        fun ofContentPartBufferAppended(
            contentPartBufferAppended: BetaResponseContentPartBufferAppendedEvent
        ) = BetaResponsesServerEvent(contentPartBufferAppended = contentPartBufferAppended)

        /** Acknowledges deletion of an unused audio buffer. */
        @JvmStatic
        fun ofContentPartBufferDeleted(
            contentPartBufferDeleted: BetaResponseContentPartBufferDeletedEvent
        ) = BetaResponsesServerEvent(contentPartBufferDeleted = contentPartBufferDeleted)
    }

    /**
     * An interface that defines how to map each variant of [BetaResponsesServerEvent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** Emitted when there is a partial audio response. */
        fun visitResponseAudioDelta(responseAudioDelta: BetaResponseAudioDeltaEvent): T =
            unknown(JsonValue.from(responseAudioDelta))

        /** Emitted when the audio response is complete. */
        fun visitResponseAudioDone(responseAudioDone: BetaResponseAudioDoneEvent): T =
            unknown(JsonValue.from(responseAudioDone))

        /** Emitted when there is a partial transcript of audio. */
        fun visitResponseAudioTranscriptDelta(
            responseAudioTranscriptDelta: BetaResponseAudioTranscriptDeltaEvent
        ): T = unknown(JsonValue.from(responseAudioTranscriptDelta))

        /** Emitted when the full audio transcript is completed. */
        fun visitResponseAudioTranscriptDone(
            responseAudioTranscriptDone: BetaResponseAudioTranscriptDoneEvent
        ): T = unknown(JsonValue.from(responseAudioTranscriptDone))

        /** Emitted when a partial code snippet is streamed by the code interpreter. */
        fun visitResponseCodeInterpreterCallCodeDelta(
            responseCodeInterpreterCallCodeDelta: BetaResponseCodeInterpreterCallCodeDeltaEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCodeDelta))

        /** Emitted when the code snippet is finalized by the code interpreter. */
        fun visitResponseCodeInterpreterCallCodeDone(
            responseCodeInterpreterCallCodeDone: BetaResponseCodeInterpreterCallCodeDoneEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCodeDone))

        /** Emitted when the code interpreter call is completed. */
        fun visitResponseCodeInterpreterCallCompleted(
            responseCodeInterpreterCallCompleted: BetaResponseCodeInterpreterCallCompletedEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallCompleted))

        /** Emitted when a code interpreter call is in progress. */
        fun visitResponseCodeInterpreterCallInProgress(
            responseCodeInterpreterCallInProgress: BetaResponseCodeInterpreterCallInProgressEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallInProgress))

        /** Emitted when the code interpreter is actively interpreting the code snippet. */
        fun visitResponseCodeInterpreterCallInterpreting(
            responseCodeInterpreterCallInterpreting:
                BetaResponseCodeInterpreterCallInterpretingEvent
        ): T = unknown(JsonValue.from(responseCodeInterpreterCallInterpreting))

        /**
         * Emitted when new summary content is sampled for a compaction trigger. Contains no summary
         * content.
         */
        fun visitResponseCompactionCompacting(
            responseCompactionCompacting: BetaResponseCompactionCompactingEvent
        ): T = unknown(JsonValue.from(responseCompactionCompacting))

        /** Emitted when the model response is complete. */
        fun visitResponseCompleted(responseCompleted: BetaResponseCompletedEvent): T =
            unknown(JsonValue.from(responseCompleted))

        /** Emitted when a new content part is added. */
        fun visitResponseContentPartAdded(
            responseContentPartAdded: BetaResponseContentPartAddedEvent
        ): T = unknown(JsonValue.from(responseContentPartAdded))

        /** Emitted when a content part is done. */
        fun visitResponseContentPartDone(
            responseContentPartDone: BetaResponseContentPartDoneEvent
        ): T = unknown(JsonValue.from(responseContentPartDone))

        /** An event that is emitted when a response is created. */
        fun visitResponseCreated(responseCreated: BetaResponseCreatedEvent): T =
            unknown(JsonValue.from(responseCreated))

        /** Emitted when a file search call is completed (results found). */
        fun visitResponseFileSearchCallCompleted(
            responseFileSearchCallCompleted: BetaResponseFileSearchCallCompletedEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallCompleted))

        /** Emitted when a file search call is initiated. */
        fun visitResponseFileSearchCallInProgress(
            responseFileSearchCallInProgress: BetaResponseFileSearchCallInProgressEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallInProgress))

        /** Emitted when a file search is currently searching. */
        fun visitResponseFileSearchCallSearching(
            responseFileSearchCallSearching: BetaResponseFileSearchCallSearchingEvent
        ): T = unknown(JsonValue.from(responseFileSearchCallSearching))

        /** Emitted when there is a partial function-call arguments delta. */
        fun visitResponseFunctionCallArgumentsDelta(
            responseFunctionCallArgumentsDelta: BetaResponseFunctionCallArgumentsDeltaEvent
        ): T = unknown(JsonValue.from(responseFunctionCallArgumentsDelta))

        /** Emitted when function-call arguments are finalized. */
        fun visitResponseFunctionCallArgumentsDone(
            responseFunctionCallArgumentsDone: BetaResponseFunctionCallArgumentsDoneEvent
        ): T = unknown(JsonValue.from(responseFunctionCallArgumentsDone))

        /** A streaming event that indicated a shell command was added to a tool call. */
        fun visitResponseShellCallCommandAdded(
            responseShellCallCommandAdded: BetaResponseShellCallCommandAddedEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandAdded))

        /** A streaming event that indicated a shell command was incrementally updated. */
        fun visitResponseShellCallCommandDelta(
            responseShellCallCommandDelta: BetaResponseShellCallCommandDeltaEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandDelta))

        /** A streaming event that indicated a shell command was completed. */
        fun visitResponseShellCallCommandDone(
            responseShellCallCommandDone: BetaResponseShellCallCommandDoneEvent
        ): T = unknown(JsonValue.from(responseShellCallCommandDone))

        /** A streaming event that indicated shell call output was incrementally added. */
        fun visitResponseShellCallOutputContentDelta(
            responseShellCallOutputContentDelta: BetaResponseShellCallOutputContentDeltaEvent
        ): T = unknown(JsonValue.from(responseShellCallOutputContentDelta))

        /** A streaming event that indicated shell call output was completed. */
        fun visitResponseShellCallOutputContentDone(
            responseShellCallOutputContentDone: BetaResponseShellCallOutputContentDoneEvent
        ): T = unknown(JsonValue.from(responseShellCallOutputContentDone))

        /** Emitted when the response is in progress. */
        fun visitResponseInProgress(responseInProgress: BetaResponseInProgressEvent): T =
            unknown(JsonValue.from(responseInProgress))

        /** An event that is emitted when a response fails. */
        fun visitResponseFailed(responseFailed: BetaResponseFailedEvent): T =
            unknown(JsonValue.from(responseFailed))

        /**
         * An event that is emitted when a response finishes as incomplete.
         *
         * Over WebSocket, steering can finish a response with `response.incomplete_details.reason`
         * set to `steered`, followed automatically by a successor `response.created` that commits
         * the queued steering input.
         */
        fun visitResponseIncomplete(responseIncomplete: BetaResponseIncompleteEvent): T =
            unknown(JsonValue.from(responseIncomplete))

        /** Emitted when a new output item is added. */
        fun visitResponseOutputItemAdded(
            responseOutputItemAdded: BetaResponseOutputItemAddedEvent
        ): T = unknown(JsonValue.from(responseOutputItemAdded))

        /** Emitted when an output item is marked done. */
        fun visitResponseOutputItemDone(
            responseOutputItemDone: BetaResponseOutputItemDoneEvent
        ): T = unknown(JsonValue.from(responseOutputItemDone))

        /** Emitted when a new reasoning summary part is added. */
        fun visitResponseReasoningSummaryPartAdded(
            responseReasoningSummaryPartAdded: BetaResponseReasoningSummaryPartAddedEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryPartAdded))

        /** Emitted when a reasoning summary part is completed. */
        fun visitResponseReasoningSummaryPartDone(
            responseReasoningSummaryPartDone: BetaResponseReasoningSummaryPartDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryPartDone))

        /** Emitted when a delta is added to a reasoning summary text. */
        fun visitResponseReasoningSummaryTextDelta(
            responseReasoningSummaryTextDelta: BetaResponseReasoningSummaryTextDeltaEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryTextDelta))

        /** Emitted when a reasoning summary text is completed. */
        fun visitResponseReasoningSummaryTextDone(
            responseReasoningSummaryTextDone: BetaResponseReasoningSummaryTextDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningSummaryTextDone))

        /** Emitted when a delta is added to a reasoning text. */
        fun visitResponseReasoningTextDelta(
            responseReasoningTextDelta: BetaResponseReasoningTextDeltaEvent
        ): T = unknown(JsonValue.from(responseReasoningTextDelta))

        /** Emitted when a reasoning text is completed. */
        fun visitResponseReasoningTextDone(
            responseReasoningTextDone: BetaResponseReasoningTextDoneEvent
        ): T = unknown(JsonValue.from(responseReasoningTextDone))

        /** Emitted when there is a partial refusal text. */
        fun visitResponseRefusalDelta(responseRefusalDelta: BetaResponseRefusalDeltaEvent): T =
            unknown(JsonValue.from(responseRefusalDelta))

        /** Emitted when refusal text is finalized. */
        fun visitResponseRefusalDone(responseRefusalDone: BetaResponseRefusalDoneEvent): T =
            unknown(JsonValue.from(responseRefusalDone))

        /** Emitted when there is an additional text delta. */
        fun visitResponseOutputTextDelta(responseOutputTextDelta: BetaResponseTextDeltaEvent): T =
            unknown(JsonValue.from(responseOutputTextDelta))

        /** Emitted when text content is finalized. */
        fun visitResponseOutputTextDone(responseOutputTextDone: BetaResponseTextDoneEvent): T =
            unknown(JsonValue.from(responseOutputTextDone))

        /** Emitted when a web search call is completed. */
        fun visitResponseWebSearchCallCompleted(
            responseWebSearchCallCompleted: BetaResponseWebSearchCallCompletedEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallCompleted))

        /** Emitted when a web search call is initiated. */
        fun visitResponseWebSearchCallInProgress(
            responseWebSearchCallInProgress: BetaResponseWebSearchCallInProgressEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallInProgress))

        /** Emitted when a web search call is executing. */
        fun visitResponseWebSearchCallSearching(
            responseWebSearchCallSearching: BetaResponseWebSearchCallSearchingEvent
        ): T = unknown(JsonValue.from(responseWebSearchCallSearching))

        /**
         * Emitted when an image generation tool call has completed and the final image is
         * available.
         */
        fun visitResponseImageGenerationCallCompleted(
            responseImageGenerationCallCompleted: BetaResponseImageGenCallCompletedEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallCompleted))

        /**
         * Emitted when an image generation tool call is actively generating an image (intermediate
         * state).
         */
        fun visitResponseImageGenerationCallGenerating(
            responseImageGenerationCallGenerating: BetaResponseImageGenCallGeneratingEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallGenerating))

        /** Emitted when an image generation tool call is in progress. */
        fun visitResponseImageGenerationCallInProgress(
            responseImageGenerationCallInProgress: BetaResponseImageGenCallInProgressEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallInProgress))

        /** Emitted when a partial image is available during image generation streaming. */
        fun visitResponseImageGenerationCallPartialImage(
            responseImageGenerationCallPartialImage: BetaResponseImageGenCallPartialImageEvent
        ): T = unknown(JsonValue.from(responseImageGenerationCallPartialImage))

        /** Emitted when there is a delta (partial update) to the arguments of an MCP tool call. */
        fun visitResponseMcpCallArgumentsDelta(
            responseMcpCallArgumentsDelta: BetaResponseMcpCallArgumentsDeltaEvent
        ): T = unknown(JsonValue.from(responseMcpCallArgumentsDelta))

        /** Emitted when the arguments for an MCP tool call are finalized. */
        fun visitResponseMcpCallArgumentsDone(
            responseMcpCallArgumentsDone: BetaResponseMcpCallArgumentsDoneEvent
        ): T = unknown(JsonValue.from(responseMcpCallArgumentsDone))

        /** Emitted when an MCP tool call has completed successfully. */
        fun visitResponseMcpCallCompleted(
            responseMcpCallCompleted: BetaResponseMcpCallCompletedEvent
        ): T = unknown(JsonValue.from(responseMcpCallCompleted))

        /** Emitted when an MCP tool call has failed. */
        fun visitResponseMcpCallFailed(responseMcpCallFailed: BetaResponseMcpCallFailedEvent): T =
            unknown(JsonValue.from(responseMcpCallFailed))

        /** Emitted when an MCP tool call is in progress. */
        fun visitResponseMcpCallInProgress(
            responseMcpCallInProgress: BetaResponseMcpCallInProgressEvent
        ): T = unknown(JsonValue.from(responseMcpCallInProgress))

        /** Emitted when the list of available MCP tools has been successfully retrieved. */
        fun visitResponseMcpListToolsCompleted(
            responseMcpListToolsCompleted: BetaResponseMcpListToolsCompletedEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsCompleted))

        /** Emitted when the attempt to list available MCP tools has failed. */
        fun visitResponseMcpListToolsFailed(
            responseMcpListToolsFailed: BetaResponseMcpListToolsFailedEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsFailed))

        /**
         * Emitted when the system is in the process of retrieving the list of available MCP tools.
         */
        fun visitResponseMcpListToolsInProgress(
            responseMcpListToolsInProgress: BetaResponseMcpListToolsInProgressEvent
        ): T = unknown(JsonValue.from(responseMcpListToolsInProgress))

        /** Emitted when an annotation is added to output text content. */
        fun visitResponseOutputTextAnnotationAdded(
            responseOutputTextAnnotationAdded: BetaResponseOutputTextAnnotationAddedEvent
        ): T = unknown(JsonValue.from(responseOutputTextAnnotationAdded))

        /** Emitted when a response is queued and waiting to be processed. */
        fun visitResponseQueued(responseQueued: BetaResponseQueuedEvent): T =
            unknown(JsonValue.from(responseQueued))

        /** Event representing a delta (partial update) to the input of a custom tool call. */
        fun visitResponseCustomToolCallInputDelta(
            responseCustomToolCallInputDelta: BetaResponseCustomToolCallInputDeltaEvent
        ): T = unknown(JsonValue.from(responseCustomToolCallInputDelta))

        /** Event indicating that input for a custom tool call is complete. */
        fun visitResponseCustomToolCallInputDone(
            responseCustomToolCallInputDone: BetaResponseCustomToolCallInputDoneEvent
        ): T = unknown(JsonValue.from(responseCustomToolCallInputDone))

        /** Emitted when an error occurs while processing a Responses WebSocket request. */
        fun visitError(error: BetaResponseWsError): T = unknown(JsonValue.from(error))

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
        fun visitResponseSteerAccepted(responseSteerAccepted: BetaResponseSteerAcceptedEvent): T =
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
        fun visitResponseSteerPending(responseSteerPending: BetaResponseSteerPendingEvent): T =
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
        fun visitResponseSteerFailed(responseSteerFailed: BetaResponseSteerFailedEvent): T =
            unknown(JsonValue.from(responseSteerFailed))

        /**
         * Emitted when all injected input items were validated and committed to the active
         * response.
         */
        fun visitResponseInjectCreated(responseInjectCreated: BetaResponseInjectCreatedEvent): T =
            unknown(JsonValue.from(responseInjectCreated))

        /**
         * Emitted when injected input could not be committed to a response. The event returns the
         * uncommitted raw input so the client can retry it in another response when appropriate.
         */
        fun visitResponseInjectFailed(responseInjectFailed: BetaResponseInjectFailedEvent): T =
            unknown(JsonValue.from(responseInjectFailed))

        /** Acknowledges buffer creation and reports its expiration time. */
        fun visitContentPartBufferCreated(
            contentPartBufferCreated: BetaResponseContentPartBufferCreatedEvent
        ): T = unknown(JsonValue.from(contentPartBufferCreated))

        /** Acknowledges an append and reports the refreshed expiration time. */
        fun visitContentPartBufferAppended(
            contentPartBufferAppended: BetaResponseContentPartBufferAppendedEvent
        ): T = unknown(JsonValue.from(contentPartBufferAppended))

        /** Acknowledges deletion of an unused audio buffer. */
        fun visitContentPartBufferDeleted(
            contentPartBufferDeleted: BetaResponseContentPartBufferDeletedEvent
        ): T = unknown(JsonValue.from(contentPartBufferDeleted))

        /**
         * Maps an unknown variant of [BetaResponsesServerEvent] to a value of type [T].
         *
         * An instance of [BetaResponsesServerEvent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponsesServerEvent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponsesServerEvent>(BetaResponsesServerEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponsesServerEvent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "response.audio.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseAudioDeltaEvent>())
                        ?.let { BetaResponsesServerEvent(responseAudioDelta = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.audio.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseAudioDoneEvent>())?.let {
                        BetaResponsesServerEvent(responseAudioDone = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.audio.transcript.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseAudioTranscriptDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseAudioTranscriptDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.audio.transcript.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseAudioTranscriptDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(responseAudioTranscriptDone = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call_code.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCodeInterpreterCallCodeDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCodeInterpreterCallCodeDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call_code.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCodeInterpreterCallCodeDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCodeInterpreterCallCodeDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCodeInterpreterCallCompletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCodeInterpreterCallCompleted = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCodeInterpreterCallInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCodeInterpreterCallInProgress = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.code_interpreter_call.interpreting" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCodeInterpreterCallInterpretingEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCodeInterpreterCallInterpreting = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.compaction.compacting" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCompactionCompactingEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCompactionCompacting = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.completed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseCompletedEvent>())?.let {
                        BetaResponsesServerEvent(responseCompleted = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.content_part.added" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseContentPartAddedEvent>())
                        ?.let {
                            BetaResponsesServerEvent(responseContentPartAdded = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.content_part.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseContentPartDoneEvent>())
                        ?.let {
                            BetaResponsesServerEvent(responseContentPartDone = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseCreatedEvent>())?.let {
                        BetaResponsesServerEvent(responseCreated = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.file_search_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseFileSearchCallCompletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseFileSearchCallCompleted = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.file_search_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseFileSearchCallInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseFileSearchCallInProgress = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.file_search_call.searching" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseFileSearchCallSearchingEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseFileSearchCallSearching = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.function_call_arguments.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseFunctionCallArgumentsDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseFunctionCallArgumentsDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.function_call_arguments.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseFunctionCallArgumentsDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseFunctionCallArgumentsDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseShellCallCommandAddedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseShellCallCommandAdded = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseShellCallCommandDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseShellCallCommandDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.shell_call_command.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseShellCallCommandDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseShellCallCommandDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.shell_call_output_content.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseShellCallOutputContentDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseShellCallOutputContentDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.shell_call_output_content.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseShellCallOutputContentDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseShellCallOutputContentDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.in_progress" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInProgressEvent>())
                        ?.let { BetaResponsesServerEvent(responseInProgress = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseFailedEvent>())?.let {
                        BetaResponsesServerEvent(responseFailed = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.incomplete" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseIncompleteEvent>())
                        ?.let { BetaResponsesServerEvent(responseIncomplete = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.output_item.added" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseOutputItemAddedEvent>())
                        ?.let {
                            BetaResponsesServerEvent(responseOutputItemAdded = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.output_item.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseOutputItemDoneEvent>())
                        ?.let {
                            BetaResponsesServerEvent(responseOutputItemDone = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_part.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningSummaryPartAddedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseReasoningSummaryPartAdded = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_part.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningSummaryPartDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseReasoningSummaryPartDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_text.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningSummaryTextDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseReasoningSummaryTextDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_summary_text.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningSummaryTextDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseReasoningSummaryTextDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_text.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningTextDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(responseReasoningTextDelta = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.reasoning_text.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReasoningTextDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(responseReasoningTextDone = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.refusal.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseRefusalDeltaEvent>())
                        ?.let { BetaResponsesServerEvent(responseRefusalDelta = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.refusal.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseRefusalDoneEvent>())
                        ?.let { BetaResponsesServerEvent(responseRefusalDone = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.output_text.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseTextDeltaEvent>())?.let {
                        BetaResponsesServerEvent(responseOutputTextDelta = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.output_text.done" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseTextDoneEvent>())?.let {
                        BetaResponsesServerEvent(responseOutputTextDone = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.web_search_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseWebSearchCallCompletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseWebSearchCallCompleted = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.web_search_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseWebSearchCallInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseWebSearchCallInProgress = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.web_search_call.searching" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseWebSearchCallSearchingEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseWebSearchCallSearching = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseImageGenCallCompletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseImageGenerationCallCompleted = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.generating" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseImageGenCallGeneratingEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseImageGenerationCallGenerating = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseImageGenCallInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseImageGenerationCallInProgress = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.image_generation_call.partial_image" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseImageGenCallPartialImageEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseImageGenerationCallPartialImage = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_call_arguments.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpCallArgumentsDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseMcpCallArgumentsDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_call_arguments.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpCallArgumentsDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseMcpCallArgumentsDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_call.completed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseMcpCallCompletedEvent>())
                        ?.let {
                            BetaResponsesServerEvent(responseMcpCallCompleted = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_call.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseMcpCallFailedEvent>())
                        ?.let { BetaResponsesServerEvent(responseMcpCallFailed = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_call.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpCallInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(responseMcpCallInProgress = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpListToolsCompletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseMcpListToolsCompleted = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.failed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpListToolsFailedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(responseMcpListToolsFailed = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.mcp_list_tools.in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseMcpListToolsInProgressEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseMcpListToolsInProgress = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.output_text.annotation.added" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseOutputTextAnnotationAddedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseOutputTextAnnotationAdded = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.queued" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseQueuedEvent>())?.let {
                        BetaResponsesServerEvent(responseQueued = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.custom_tool_call_input.delta" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCustomToolCallInputDeltaEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCustomToolCallInputDelta = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.custom_tool_call_input.done" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseCustomToolCallInputDoneEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(
                                responseCustomToolCallInputDone = it,
                                _json = json,
                            )
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "error" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseWsError>())?.let {
                        BetaResponsesServerEvent(error = it, _json = json)
                    } ?: BetaResponsesServerEvent(_json = json)
                }
                "response.steer.accepted" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseSteerAcceptedEvent>())
                        ?.let { BetaResponsesServerEvent(responseSteerAccepted = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.steer.pending" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseSteerPendingEvent>())
                        ?.let { BetaResponsesServerEvent(responseSteerPending = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.steer.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseSteerFailedEvent>())
                        ?.let { BetaResponsesServerEvent(responseSteerFailed = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.inject.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInjectCreatedEvent>())
                        ?.let { BetaResponsesServerEvent(responseInjectCreated = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "response.inject.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInjectFailedEvent>())
                        ?.let { BetaResponsesServerEvent(responseInjectFailed = it, _json = json) }
                        ?: BetaResponsesServerEvent(_json = json)
                }
                "content_part_buffer.created" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseContentPartBufferCreatedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(contentPartBufferCreated = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "content_part_buffer.appended" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseContentPartBufferAppendedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(contentPartBufferAppended = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
                "content_part_buffer.deleted" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseContentPartBufferDeletedEvent>(),
                        )
                        ?.let {
                            BetaResponsesServerEvent(contentPartBufferDeleted = it, _json = json)
                        } ?: BetaResponsesServerEvent(_json = json)
                }
            }

            return BetaResponsesServerEvent(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponsesServerEvent>(BetaResponsesServerEvent::class) {

        override fun serialize(
            value: BetaResponsesServerEvent,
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
                value.responseInjectCreated != null ->
                    generator.writeObject(value.responseInjectCreated)
                value.responseInjectFailed != null ->
                    generator.writeObject(value.responseInjectFailed)
                value.contentPartBufferCreated != null ->
                    generator.writeObject(value.contentPartBufferCreated)
                value.contentPartBufferAppended != null ->
                    generator.writeObject(value.contentPartBufferAppended)
                value.contentPartBufferDeleted != null ->
                    generator.writeObject(value.contentPartBufferDeleted)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponsesServerEvent")
            }
        }
    }

    /** Emitted when an error occurs while processing a Responses WebSocket request. */
    class BetaResponseWsError
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val error: JsonField<Error>,
        private val type: JsonValue,
        private val agent: JsonField<Agent>,
        private val sequenceNumber: JsonField<Long>,
        private val status: JsonField<Long>,
        private val streamId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("sequence_number")
            @ExcludeMissing
            sequenceNumber: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("stream_id")
            @ExcludeMissing
            streamId: JsonField<String> = JsonMissing.of(),
        ) : this(error, type, agent, sequenceNumber, status, streamId, mutableMapOf())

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
         * The agent that owns this multi-agent streaming event. Returns empty if the JSON property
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
         * Returns the raw JSON value of [agent].
         *
         * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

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
                "agent" to this.agent,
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
             * Returns a mutable builder for constructing an instance of [BetaResponseWsError].
             *
             * The following fields are required:
             * ```java
             * .error()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [BetaResponseWsError]. */
        class Builder internal constructor() {

            private var error: JsonField<Error>? = null
            private var type: JsonValue = JsonValue.from("error")
            private var agent: JsonField<Agent> = JsonMissing.of()
            private var sequenceNumber: JsonField<Long> = JsonMissing.of()
            private var status: JsonField<Long> = JsonMissing.of()
            private var streamId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(betaResponseWsError: BetaResponseWsError) = apply {
                error = betaResponseWsError.error
                type = betaResponseWsError.type
                agent = betaResponseWsError.agent
                sequenceNumber = betaResponseWsError.sequenceNumber
                status = betaResponseWsError.status
                streamId = betaResponseWsError.streamId
                additionalProperties = betaResponseWsError.additionalProperties.toMutableMap()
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

            /** The agent that owns this multi-agent streaming event. */
            fun agent(agent: Agent?) = agent(JsonField.ofNullable(agent))

            /** Alias for calling [Builder.agent] with `agent.orElse(null)`. */
            fun agent(agent: Optional<Agent>) = agent(agent.getOrNull())

            /**
             * Sets [Builder.agent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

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
             * Returns an immutable instance of [BetaResponseWsError].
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
            fun build(): BetaResponseWsError =
                BetaResponseWsError(
                    checkRequired("error", error),
                    type,
                    agent,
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
        fun validate(): BetaResponseWsError = apply {
            if (validated) {
                return@apply
            }

            errorOrThrow().validate()
            typeOrThrow()
            agent().ifPresent { it.validate() }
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
                (agent.asKnown().getOrNull()?.validity() ?: 0) +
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

        /** The agent that owns this multi-agent streaming event. */
        class Agent
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val agentName: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("agent_name")
                @ExcludeMissing
                agentName: JsonField<String> = JsonMissing.of()
            ) : this(agentName, mutableMapOf())

            /**
             * The canonical name of the agent that produced this item. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun agentName(): java.util.Optional<String> = agentName.getOptional("agent_name")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun agentNameOrThrow(): String = agentName.getRequired("agent_name")

            /**
             * Returns the raw JSON value of [agentName].
             *
             * Unlike [agentName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("agent_name")
            @ExcludeMissing
            fun _agentName(): JsonField<String> = agentName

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
                collectAllProperties(additionalProperties, "agent_name" to this.agentName)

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
                 * .agentName()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Agent]. */
            class Builder internal constructor() {

                private var agentName: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(agent: Agent) = apply {
                    agentName = agent.agentName
                    additionalProperties = agent.additionalProperties.toMutableMap()
                }

                /** The canonical name of the agent that produced this item. */
                fun agentName(agentName: String) = agentName(JsonField.of(agentName))

                /**
                 * Sets [Builder.agentName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.agentName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun agentName(agentName: JsonField<String>) = apply { this.agentName = agentName }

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
                 * Returns an immutable instance of [Agent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .agentName()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Agent =
                    Agent(
                        checkRequired("agentName", agentName),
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
            fun validate(): Agent = apply {
                if (validated) {
                    return@apply
                }

                agentNameOrThrow()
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
            internal fun validity(): Int = (if (agentName.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Agent &&
                    agentName == other.agentName &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(agentName, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Agent{agentName=$agentName, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BetaResponseWsError &&
                error == other.error &&
                type == other.type &&
                agent == other.agent &&
                sequenceNumber == other.sequenceNumber &&
                status == other.status &&
                streamId == other.streamId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(error, type, agent, sequenceNumber, status, streamId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "BetaResponseWsError{error=$error, type=$type, agent=$agent, sequenceNumber=$sequenceNumber, status=$status, streamId=$streamId, additionalProperties=$additionalProperties}"
    }
}
