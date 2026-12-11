// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.ChatModel
import com.openai.models.Reasoning
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ResponsesServerEventTest {

    @Test
    fun ofResponseAudioDelta() {
        val responseAudioDelta =
            ResponseAudioDeltaEvent.builder().delta("delta").sequenceNumber(0L).build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseAudioDelta(responseAudioDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).contains(responseAudioDelta)
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseAudioDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioDelta(
                ResponseAudioDeltaEvent.builder().delta("delta").sequenceNumber(0L).build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseAudioDeltaStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofResponseAudioDelta(
                ResponseAudioDeltaEvent.builder().delta("delta").sequenceNumber(0L).build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofResponseAudioDelta(
                    mapper.readValue(json, original.asResponseAudioDelta().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isResponseAudioDelta()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofResponseAudioDone() {
        val responseAudioDone = ResponseAudioDoneEvent.builder().sequenceNumber(0L).build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseAudioDone(responseAudioDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).contains(responseAudioDone)
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseAudioDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioDone(
                ResponseAudioDoneEvent.builder().sequenceNumber(0L).build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseAudioTranscriptDelta() {
        val responseAudioTranscriptDelta =
            ResponseAudioTranscriptDeltaEvent.builder().delta("delta").sequenceNumber(0L).build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioTranscriptDelta(responseAudioTranscriptDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta())
            .contains(responseAudioTranscriptDelta)
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseAudioTranscriptDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioTranscriptDelta(
                ResponseAudioTranscriptDeltaEvent.builder()
                    .delta("delta")
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseAudioTranscriptDone() {
        val responseAudioTranscriptDone =
            ResponseAudioTranscriptDoneEvent.builder().sequenceNumber(0L).build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioTranscriptDone(responseAudioTranscriptDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone())
            .contains(responseAudioTranscriptDone)
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseAudioTranscriptDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseAudioTranscriptDone(
                ResponseAudioTranscriptDoneEvent.builder().sequenceNumber(0L).build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCodeInterpreterCallCodeDelta() {
        val responseCodeInterpreterCallCodeDelta =
            ResponseCodeInterpreterCallCodeDeltaEvent.builder()
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCodeDelta(
                responseCodeInterpreterCallCodeDelta
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta())
            .contains(responseCodeInterpreterCallCodeDelta)
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCodeInterpreterCallCodeDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCodeDelta(
                ResponseCodeInterpreterCallCodeDeltaEvent.builder()
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCodeInterpreterCallCodeDone() {
        val responseCodeInterpreterCallCodeDone =
            ResponseCodeInterpreterCallCodeDoneEvent.builder()
                .code("code")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCodeDone(
                responseCodeInterpreterCallCodeDone
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone())
            .contains(responseCodeInterpreterCallCodeDone)
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCodeInterpreterCallCodeDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCodeDone(
                ResponseCodeInterpreterCallCodeDoneEvent.builder()
                    .code("code")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCodeInterpreterCallCompleted() {
        val responseCodeInterpreterCallCompleted =
            ResponseCodeInterpreterCallCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCompleted(
                responseCodeInterpreterCallCompleted
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted())
            .contains(responseCodeInterpreterCallCompleted)
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCodeInterpreterCallCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallCompleted(
                ResponseCodeInterpreterCallCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCodeInterpreterCallInProgress() {
        val responseCodeInterpreterCallInProgress =
            ResponseCodeInterpreterCallInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallInProgress(
                responseCodeInterpreterCallInProgress
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress())
            .contains(responseCodeInterpreterCallInProgress)
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCodeInterpreterCallInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallInProgress(
                ResponseCodeInterpreterCallInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCodeInterpreterCallInterpreting() {
        val responseCodeInterpreterCallInterpreting =
            ResponseCodeInterpreterCallInterpretingEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallInterpreting(
                responseCodeInterpreterCallInterpreting
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting())
            .contains(responseCodeInterpreterCallInterpreting)
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCodeInterpreterCallInterpretingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCodeInterpreterCallInterpreting(
                ResponseCodeInterpreterCallInterpretingEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCompactionCompacting() {
        val responseCompactionCompacting =
            ResponseCompactionCompactingEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCompactionCompacting(responseCompactionCompacting)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting())
            .contains(responseCompactionCompacting)
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCompactionCompactingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCompactionCompacting(
                ResponseCompactionCompactingEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCompleted() {
        val responseCompleted =
            ResponseCompletedEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseCompleted(responseCompleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).contains(responseCompleted)
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCompleted(
                ResponseCompletedEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseContentPartAdded() {
        val responseContentPartAdded =
            ResponseContentPartAddedEvent.builder()
                .contentIndex(0L)
                .itemId("item_id")
                .outputIndex(0L)
                .part(
                    ResponseOutputText.builder()
                        .addAnnotation(
                            ResponseOutputText.Annotation.FileCitation.builder()
                                .fileId("file_id")
                                .filename("filename")
                                .index(0L)
                                .build()
                        )
                        .text("text")
                        .addLogprob(
                            ResponseOutputText.Logprob.builder()
                                .token("token")
                                .addByte(0L)
                                .logprob(0.0)
                                .addTopLogprob(
                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                        .token("token")
                                        .addByte(0L)
                                        .logprob(0.0)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseContentPartAdded(responseContentPartAdded)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded())
            .contains(responseContentPartAdded)
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseContentPartAddedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseContentPartAdded(
                ResponseContentPartAddedEvent.builder()
                    .contentIndex(0L)
                    .itemId("item_id")
                    .outputIndex(0L)
                    .part(
                        ResponseOutputText.builder()
                            .addAnnotation(
                                ResponseOutputText.Annotation.FileCitation.builder()
                                    .fileId("file_id")
                                    .filename("filename")
                                    .index(0L)
                                    .build()
                            )
                            .text("text")
                            .addLogprob(
                                ResponseOutputText.Logprob.builder()
                                    .token("token")
                                    .addByte(0L)
                                    .logprob(0.0)
                                    .addTopLogprob(
                                        ResponseOutputText.Logprob.TopLogprob.builder()
                                            .token("token")
                                            .addByte(0L)
                                            .logprob(0.0)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseContentPartDone() {
        val responseContentPartDone =
            ResponseContentPartDoneEvent.builder()
                .contentIndex(0L)
                .itemId("item_id")
                .outputIndex(0L)
                .part(
                    ResponseOutputText.builder()
                        .addAnnotation(
                            ResponseOutputText.Annotation.FileCitation.builder()
                                .fileId("file_id")
                                .filename("filename")
                                .index(0L)
                                .build()
                        )
                        .text("text")
                        .addLogprob(
                            ResponseOutputText.Logprob.builder()
                                .token("token")
                                .addByte(0L)
                                .logprob(0.0)
                                .addTopLogprob(
                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                        .token("token")
                                        .addByte(0L)
                                        .logprob(0.0)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseContentPartDone(responseContentPartDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).contains(responseContentPartDone)
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseContentPartDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseContentPartDone(
                ResponseContentPartDoneEvent.builder()
                    .contentIndex(0L)
                    .itemId("item_id")
                    .outputIndex(0L)
                    .part(
                        ResponseOutputText.builder()
                            .addAnnotation(
                                ResponseOutputText.Annotation.FileCitation.builder()
                                    .fileId("file_id")
                                    .filename("filename")
                                    .index(0L)
                                    .build()
                            )
                            .text("text")
                            .addLogprob(
                                ResponseOutputText.Logprob.builder()
                                    .token("token")
                                    .addByte(0L)
                                    .logprob(0.0)
                                    .addTopLogprob(
                                        ResponseOutputText.Logprob.TopLogprob.builder()
                                            .token("token")
                                            .addByte(0L)
                                            .logprob(0.0)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCreated() {
        val responseCreated =
            ResponseCreatedEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseCreated(responseCreated)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).contains(responseCreated)
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCreated(
                ResponseCreatedEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFileSearchCallCompleted() {
        val responseFileSearchCallCompleted =
            ResponseFileSearchCallCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallCompleted(responseFileSearchCallCompleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted())
            .contains(responseFileSearchCallCompleted)
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFileSearchCallCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallCompleted(
                ResponseFileSearchCallCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFileSearchCallInProgress() {
        val responseFileSearchCallInProgress =
            ResponseFileSearchCallInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallInProgress(
                responseFileSearchCallInProgress
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress())
            .contains(responseFileSearchCallInProgress)
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFileSearchCallInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallInProgress(
                ResponseFileSearchCallInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFileSearchCallSearching() {
        val responseFileSearchCallSearching =
            ResponseFileSearchCallSearchingEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallSearching(responseFileSearchCallSearching)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching())
            .contains(responseFileSearchCallSearching)
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFileSearchCallSearchingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFileSearchCallSearching(
                ResponseFileSearchCallSearchingEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFunctionCallArgumentsDelta() {
        val responseFunctionCallArgumentsDelta =
            ResponseFunctionCallArgumentsDeltaEvent.builder()
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFunctionCallArgumentsDelta(
                responseFunctionCallArgumentsDelta
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta())
            .contains(responseFunctionCallArgumentsDelta)
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFunctionCallArgumentsDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFunctionCallArgumentsDelta(
                ResponseFunctionCallArgumentsDeltaEvent.builder()
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFunctionCallArgumentsDone() {
        val responseFunctionCallArgumentsDone =
            ResponseFunctionCallArgumentsDoneEvent.builder()
                .arguments("arguments")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFunctionCallArgumentsDone(
                responseFunctionCallArgumentsDone
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone())
            .contains(responseFunctionCallArgumentsDone)
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFunctionCallArgumentsDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFunctionCallArgumentsDone(
                ResponseFunctionCallArgumentsDoneEvent.builder()
                    .arguments("arguments")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseShellCallCommandAdded() {
        val responseShellCallCommandAdded =
            ResponseShellCallCommandAddedEvent.builder()
                .command("command")
                .commandIndex(0L)
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandAdded(responseShellCallCommandAdded)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded())
            .contains(responseShellCallCommandAdded)
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseShellCallCommandAddedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandAdded(
                ResponseShellCallCommandAddedEvent.builder()
                    .command("command")
                    .commandIndex(0L)
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseShellCallCommandDelta() {
        val responseShellCallCommandDelta =
            ResponseShellCallCommandDeltaEvent.builder()
                .commandIndex(0L)
                .delta("delta")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .obfuscation("obfuscation")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandDelta(responseShellCallCommandDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta())
            .contains(responseShellCallCommandDelta)
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseShellCallCommandDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandDelta(
                ResponseShellCallCommandDeltaEvent.builder()
                    .commandIndex(0L)
                    .delta("delta")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .obfuscation("obfuscation")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseShellCallCommandDone() {
        val responseShellCallCommandDone =
            ResponseShellCallCommandDoneEvent.builder()
                .command("command")
                .commandIndex(0L)
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandDone(responseShellCallCommandDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone())
            .contains(responseShellCallCommandDone)
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseShellCallCommandDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallCommandDone(
                ResponseShellCallCommandDoneEvent.builder()
                    .command("command")
                    .commandIndex(0L)
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseShellCallOutputContentDelta() {
        val responseShellCallOutputContentDelta =
            ResponseShellCallOutputContentDeltaEvent.builder()
                .commandIndex(0L)
                .delta(
                    ResponseShellCallOutputContentDeltaEvent.Delta.builder()
                        .stderr("stderr")
                        .stdout("stdout")
                        .build()
                )
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallOutputContentDelta(
                responseShellCallOutputContentDelta
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta())
            .contains(responseShellCallOutputContentDelta)
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseShellCallOutputContentDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallOutputContentDelta(
                ResponseShellCallOutputContentDeltaEvent.builder()
                    .commandIndex(0L)
                    .delta(
                        ResponseShellCallOutputContentDeltaEvent.Delta.builder()
                            .stderr("stderr")
                            .stdout("stdout")
                            .build()
                    )
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseShellCallOutputContentDone() {
        val responseShellCallOutputContentDone =
            ResponseShellCallOutputContentDoneEvent.builder()
                .commandIndex(0L)
                .itemId("item_id")
                .addOutput(
                    ResponseShellCallOutputContentDoneEvent.Output.builder()
                        .outcomeTimeout()
                        .stderr("stderr")
                        .stdout("stdout")
                        .createdBy("created_by")
                        .build()
                )
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallOutputContentDone(
                responseShellCallOutputContentDone
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone())
            .contains(responseShellCallOutputContentDone)
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseShellCallOutputContentDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseShellCallOutputContentDone(
                ResponseShellCallOutputContentDoneEvent.builder()
                    .commandIndex(0L)
                    .itemId("item_id")
                    .addOutput(
                        ResponseShellCallOutputContentDoneEvent.Output.builder()
                            .outcomeTimeout()
                            .stderr("stderr")
                            .stdout("stdout")
                            .createdBy("created_by")
                            .build()
                    )
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseInProgress() {
        val responseInProgress =
            ResponseInProgressEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseInProgress(responseInProgress)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).contains(responseInProgress)
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseInProgress(
                ResponseInProgressEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseFailed() {
        val responseFailed =
            ResponseFailedEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseFailed(responseFailed)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).contains(responseFailed)
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseFailed(
                ResponseFailedEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseIncomplete() {
        val responseIncomplete =
            ResponseIncompleteEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseIncomplete(responseIncomplete)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).contains(responseIncomplete)
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseIncompleteRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseIncomplete(
                ResponseIncompleteEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseOutputItemAdded() {
        val responseOutputItemAdded =
            ResponseOutputItemAddedEvent.builder()
                .item(
                    ResponseOutputMessage.builder()
                        .id("id")
                        .addContent(
                            ResponseOutputText.builder()
                                .addAnnotation(
                                    ResponseOutputText.Annotation.FileCitation.builder()
                                        .fileId("file_id")
                                        .filename("filename")
                                        .index(0L)
                                        .build()
                                )
                                .text("text")
                                .addLogprob(
                                    ResponseOutputText.Logprob.builder()
                                        .token("token")
                                        .addByte(0L)
                                        .logprob(0.0)
                                        .addTopLogprob(
                                            ResponseOutputText.Logprob.TopLogprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .status(ResponseOutputMessage.Status.IN_PROGRESS)
                        .phase(ResponseOutputMessage.Phase.COMMENTARY)
                        .build()
                )
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputItemAdded(responseOutputItemAdded)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).contains(responseOutputItemAdded)
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseOutputItemAddedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputItemAdded(
                ResponseOutputItemAddedEvent.builder()
                    .item(
                        ResponseOutputMessage.builder()
                            .id("id")
                            .addContent(
                                ResponseOutputText.builder()
                                    .addAnnotation(
                                        ResponseOutputText.Annotation.FileCitation.builder()
                                            .fileId("file_id")
                                            .filename("filename")
                                            .index(0L)
                                            .build()
                                    )
                                    .text("text")
                                    .addLogprob(
                                        ResponseOutputText.Logprob.builder()
                                            .token("token")
                                            .addByte(0L)
                                            .logprob(0.0)
                                            .addTopLogprob(
                                                ResponseOutputText.Logprob.TopLogprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .status(ResponseOutputMessage.Status.IN_PROGRESS)
                            .phase(ResponseOutputMessage.Phase.COMMENTARY)
                            .build()
                    )
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseOutputItemDone() {
        val responseOutputItemDone =
            ResponseOutputItemDoneEvent.builder()
                .item(
                    ResponseOutputMessage.builder()
                        .id("id")
                        .addContent(
                            ResponseOutputText.builder()
                                .addAnnotation(
                                    ResponseOutputText.Annotation.FileCitation.builder()
                                        .fileId("file_id")
                                        .filename("filename")
                                        .index(0L)
                                        .build()
                                )
                                .text("text")
                                .addLogprob(
                                    ResponseOutputText.Logprob.builder()
                                        .token("token")
                                        .addByte(0L)
                                        .logprob(0.0)
                                        .addTopLogprob(
                                            ResponseOutputText.Logprob.TopLogprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .status(ResponseOutputMessage.Status.IN_PROGRESS)
                        .phase(ResponseOutputMessage.Phase.COMMENTARY)
                        .build()
                )
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputItemDone(responseOutputItemDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).contains(responseOutputItemDone)
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseOutputItemDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputItemDone(
                ResponseOutputItemDoneEvent.builder()
                    .item(
                        ResponseOutputMessage.builder()
                            .id("id")
                            .addContent(
                                ResponseOutputText.builder()
                                    .addAnnotation(
                                        ResponseOutputText.Annotation.FileCitation.builder()
                                            .fileId("file_id")
                                            .filename("filename")
                                            .index(0L)
                                            .build()
                                    )
                                    .text("text")
                                    .addLogprob(
                                        ResponseOutputText.Logprob.builder()
                                            .token("token")
                                            .addByte(0L)
                                            .logprob(0.0)
                                            .addTopLogprob(
                                                ResponseOutputText.Logprob.TopLogprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .status(ResponseOutputMessage.Status.IN_PROGRESS)
                            .phase(ResponseOutputMessage.Phase.COMMENTARY)
                            .build()
                    )
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningSummaryPartAdded() {
        val responseReasoningSummaryPartAdded =
            ResponseReasoningSummaryPartAddedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .part(ResponseReasoningSummaryPartAddedEvent.Part.builder().text("text").build())
                .sequenceNumber(0L)
                .summaryIndex(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryPartAdded(
                responseReasoningSummaryPartAdded
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded())
            .contains(responseReasoningSummaryPartAdded)
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningSummaryPartAddedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryPartAdded(
                ResponseReasoningSummaryPartAddedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .part(
                        ResponseReasoningSummaryPartAddedEvent.Part.builder().text("text").build()
                    )
                    .sequenceNumber(0L)
                    .summaryIndex(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningSummaryPartDone() {
        val responseReasoningSummaryPartDone =
            ResponseReasoningSummaryPartDoneEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .part(ResponseReasoningSummaryPartDoneEvent.Part.builder().text("text").build())
                .sequenceNumber(0L)
                .summaryIndex(0L)
                .status(ResponseReasoningSummaryPartDoneEvent.Status.INCOMPLETE)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryPartDone(
                responseReasoningSummaryPartDone
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone())
            .contains(responseReasoningSummaryPartDone)
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningSummaryPartDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryPartDone(
                ResponseReasoningSummaryPartDoneEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .part(ResponseReasoningSummaryPartDoneEvent.Part.builder().text("text").build())
                    .sequenceNumber(0L)
                    .summaryIndex(0L)
                    .status(ResponseReasoningSummaryPartDoneEvent.Status.INCOMPLETE)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningSummaryTextDelta() {
        val responseReasoningSummaryTextDelta =
            ResponseReasoningSummaryTextDeltaEvent.builder()
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .summaryIndex(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryTextDelta(
                responseReasoningSummaryTextDelta
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta())
            .contains(responseReasoningSummaryTextDelta)
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningSummaryTextDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryTextDelta(
                ResponseReasoningSummaryTextDeltaEvent.builder()
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .summaryIndex(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningSummaryTextDone() {
        val responseReasoningSummaryTextDone =
            ResponseReasoningSummaryTextDoneEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .summaryIndex(0L)
                .text("text")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryTextDone(
                responseReasoningSummaryTextDone
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone())
            .contains(responseReasoningSummaryTextDone)
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningSummaryTextDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningSummaryTextDone(
                ResponseReasoningSummaryTextDoneEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .summaryIndex(0L)
                    .text("text")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningTextDelta() {
        val responseReasoningTextDelta =
            ResponseReasoningTextDeltaEvent.builder()
                .contentIndex(0L)
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningTextDelta(responseReasoningTextDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta())
            .contains(responseReasoningTextDelta)
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningTextDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningTextDelta(
                ResponseReasoningTextDeltaEvent.builder()
                    .contentIndex(0L)
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseReasoningTextDone() {
        val responseReasoningTextDone =
            ResponseReasoningTextDoneEvent.builder()
                .contentIndex(0L)
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .text("text")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningTextDone(responseReasoningTextDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone())
            .contains(responseReasoningTextDone)
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseReasoningTextDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseReasoningTextDone(
                ResponseReasoningTextDoneEvent.builder()
                    .contentIndex(0L)
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .text("text")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseRefusalDelta() {
        val responseRefusalDelta =
            ResponseRefusalDeltaEvent.builder()
                .contentIndex(0L)
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseRefusalDelta(responseRefusalDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).contains(responseRefusalDelta)
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseRefusalDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseRefusalDelta(
                ResponseRefusalDeltaEvent.builder()
                    .contentIndex(0L)
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseRefusalDone() {
        val responseRefusalDone =
            ResponseRefusalDoneEvent.builder()
                .contentIndex(0L)
                .itemId("item_id")
                .outputIndex(0L)
                .refusal("refusal")
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseRefusalDone(responseRefusalDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).contains(responseRefusalDone)
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseRefusalDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseRefusalDone(
                ResponseRefusalDoneEvent.builder()
                    .contentIndex(0L)
                    .itemId("item_id")
                    .outputIndex(0L)
                    .refusal("refusal")
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseOutputTextDelta() {
        val responseOutputTextDelta =
            ResponseTextDeltaEvent.builder()
                .contentIndex(0L)
                .delta("delta")
                .itemId("item_id")
                .addLogprob(
                    ResponseTextDeltaEvent.Logprob.builder()
                        .token("token")
                        .logprob(0.0)
                        .addTopLogprob(
                            ResponseTextDeltaEvent.Logprob.TopLogprob.builder()
                                .token("token")
                                .logprob(0.0)
                                .build()
                        )
                        .build()
                )
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextDelta(responseOutputTextDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).contains(responseOutputTextDelta)
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseOutputTextDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextDelta(
                ResponseTextDeltaEvent.builder()
                    .contentIndex(0L)
                    .delta("delta")
                    .itemId("item_id")
                    .addLogprob(
                        ResponseTextDeltaEvent.Logprob.builder()
                            .token("token")
                            .logprob(0.0)
                            .addTopLogprob(
                                ResponseTextDeltaEvent.Logprob.TopLogprob.builder()
                                    .token("token")
                                    .logprob(0.0)
                                    .build()
                            )
                            .build()
                    )
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseOutputTextDone() {
        val responseOutputTextDone =
            ResponseTextDoneEvent.builder()
                .contentIndex(0L)
                .itemId("item_id")
                .addLogprob(
                    ResponseTextDoneEvent.Logprob.builder()
                        .token("token")
                        .logprob(0.0)
                        .addTopLogprob(
                            ResponseTextDoneEvent.Logprob.TopLogprob.builder()
                                .token("token")
                                .logprob(0.0)
                                .build()
                        )
                        .build()
                )
                .outputIndex(0L)
                .sequenceNumber(0L)
                .text("text")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextDone(responseOutputTextDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).contains(responseOutputTextDone)
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseOutputTextDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextDone(
                ResponseTextDoneEvent.builder()
                    .contentIndex(0L)
                    .itemId("item_id")
                    .addLogprob(
                        ResponseTextDoneEvent.Logprob.builder()
                            .token("token")
                            .logprob(0.0)
                            .addTopLogprob(
                                ResponseTextDoneEvent.Logprob.TopLogprob.builder()
                                    .token("token")
                                    .logprob(0.0)
                                    .build()
                            )
                            .build()
                    )
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .text("text")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseWebSearchCallCompleted() {
        val responseWebSearchCallCompleted =
            ResponseWebSearchCallCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallCompleted(responseWebSearchCallCompleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted())
            .contains(responseWebSearchCallCompleted)
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseWebSearchCallCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallCompleted(
                ResponseWebSearchCallCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseWebSearchCallInProgress() {
        val responseWebSearchCallInProgress =
            ResponseWebSearchCallInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallInProgress(responseWebSearchCallInProgress)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress())
            .contains(responseWebSearchCallInProgress)
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseWebSearchCallInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallInProgress(
                ResponseWebSearchCallInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseWebSearchCallSearching() {
        val responseWebSearchCallSearching =
            ResponseWebSearchCallSearchingEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallSearching(responseWebSearchCallSearching)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching())
            .contains(responseWebSearchCallSearching)
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseWebSearchCallSearchingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseWebSearchCallSearching(
                ResponseWebSearchCallSearchingEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseImageGenerationCallCompleted() {
        val responseImageGenerationCallCompleted =
            ResponseImageGenCallCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallCompleted(
                responseImageGenerationCallCompleted
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted())
            .contains(responseImageGenerationCallCompleted)
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseImageGenerationCallCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallCompleted(
                ResponseImageGenCallCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseImageGenerationCallGenerating() {
        val responseImageGenerationCallGenerating =
            ResponseImageGenCallGeneratingEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallGenerating(
                responseImageGenerationCallGenerating
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating())
            .contains(responseImageGenerationCallGenerating)
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseImageGenerationCallGeneratingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallGenerating(
                ResponseImageGenCallGeneratingEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseImageGenerationCallInProgress() {
        val responseImageGenerationCallInProgress =
            ResponseImageGenCallInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallInProgress(
                responseImageGenerationCallInProgress
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress())
            .contains(responseImageGenerationCallInProgress)
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseImageGenerationCallInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallInProgress(
                ResponseImageGenCallInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseImageGenerationCallPartialImage() {
        val responseImageGenerationCallPartialImage =
            ResponseImageGenCallPartialImageEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .partialImageB64("partial_image_b64")
                .partialImageIndex(0L)
                .sequenceNumber(0L)
                .background("background")
                .outputFormat("output_format")
                .quality("quality")
                .size("size")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallPartialImage(
                responseImageGenerationCallPartialImage
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage())
            .contains(responseImageGenerationCallPartialImage)
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseImageGenerationCallPartialImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseImageGenerationCallPartialImage(
                ResponseImageGenCallPartialImageEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .partialImageB64("partial_image_b64")
                    .partialImageIndex(0L)
                    .sequenceNumber(0L)
                    .background("background")
                    .outputFormat("output_format")
                    .quality("quality")
                    .size("size")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpCallArgumentsDelta() {
        val responseMcpCallArgumentsDelta =
            ResponseMcpCallArgumentsDeltaEvent.builder()
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallArgumentsDelta(responseMcpCallArgumentsDelta)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta())
            .contains(responseMcpCallArgumentsDelta)
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpCallArgumentsDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallArgumentsDelta(
                ResponseMcpCallArgumentsDeltaEvent.builder()
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpCallArgumentsDone() {
        val responseMcpCallArgumentsDone =
            ResponseMcpCallArgumentsDoneEvent.builder()
                .arguments("arguments")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallArgumentsDone(responseMcpCallArgumentsDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone())
            .contains(responseMcpCallArgumentsDone)
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpCallArgumentsDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallArgumentsDone(
                ResponseMcpCallArgumentsDoneEvent.builder()
                    .arguments("arguments")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpCallCompleted() {
        val responseMcpCallCompleted =
            ResponseMcpCallCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallCompleted(responseMcpCallCompleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted())
            .contains(responseMcpCallCompleted)
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpCallCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallCompleted(
                ResponseMcpCallCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpCallFailed() {
        val responseMcpCallFailed =
            ResponseMcpCallFailedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallFailed(responseMcpCallFailed)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).contains(responseMcpCallFailed)
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpCallFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallFailed(
                ResponseMcpCallFailedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpCallInProgress() {
        val responseMcpCallInProgress =
            ResponseMcpCallInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallInProgress(responseMcpCallInProgress)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress())
            .contains(responseMcpCallInProgress)
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpCallInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpCallInProgress(
                ResponseMcpCallInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpListToolsCompleted() {
        val responseMcpListToolsCompleted =
            ResponseMcpListToolsCompletedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsCompleted(responseMcpListToolsCompleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted())
            .contains(responseMcpListToolsCompleted)
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpListToolsCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsCompleted(
                ResponseMcpListToolsCompletedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpListToolsFailed() {
        val responseMcpListToolsFailed =
            ResponseMcpListToolsFailedEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsFailed(responseMcpListToolsFailed)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed())
            .contains(responseMcpListToolsFailed)
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpListToolsFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsFailed(
                ResponseMcpListToolsFailedEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseMcpListToolsInProgress() {
        val responseMcpListToolsInProgress =
            ResponseMcpListToolsInProgressEvent.builder()
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsInProgress(responseMcpListToolsInProgress)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress())
            .contains(responseMcpListToolsInProgress)
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseMcpListToolsInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseMcpListToolsInProgress(
                ResponseMcpListToolsInProgressEvent.builder()
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseOutputTextAnnotationAdded() {
        val responseOutputTextAnnotationAdded =
            ResponseOutputTextAnnotationAddedEvent.builder()
                .annotation(
                    ResponseOutputTextAnnotationAddedEvent.Annotation.FileCitation.builder()
                        .fileId("file_id")
                        .filename("filename")
                        .index(0L)
                        .build()
                )
                .annotationIndex(0L)
                .contentIndex(0L)
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextAnnotationAdded(
                responseOutputTextAnnotationAdded
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded())
            .contains(responseOutputTextAnnotationAdded)
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseOutputTextAnnotationAddedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseOutputTextAnnotationAdded(
                ResponseOutputTextAnnotationAddedEvent.builder()
                    .annotation(
                        ResponseOutputTextAnnotationAddedEvent.Annotation.FileCitation.builder()
                            .fileId("file_id")
                            .filename("filename")
                            .index(0L)
                            .build()
                    )
                    .annotationIndex(0L)
                    .contentIndex(0L)
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseQueued() {
        val responseQueued =
            ResponseQueuedEvent.builder()
                .response(
                    Response.builder()
                        .id("id")
                        .accessPrograms(
                            Response.AccessPrograms.builder()
                                .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                .build()
                        )
                        .createdAt(0.0)
                        .error(
                            ResponseError.builder()
                                .code(ResponseError.Code.SERVER_ERROR)
                                .message("message")
                                .misalignment(
                                    ResponseError.Misalignment.builder()
                                        .detailedExplanation("detailed_explanation")
                                        .errorType(
                                            ResponseError.Misalignment.ErrorType
                                                .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                        )
                                        .reviewTarget("review_target")
                                        .steer(
                                            ResponseError.Misalignment.Steer.builder()
                                                .message("message")
                                                .build()
                                        )
                                        .build()
                                )
                                .param("param")
                                .type("type")
                                .build()
                        )
                        .incompleteDetails(
                            Response.IncompleteDetails.builder()
                                .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                .build()
                        )
                        .instructions("string")
                        .metadata(
                            Response.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model(ChatModel.GPT_6_3_ASTRA)
                        .addOutput(
                            ResponseOutputMessage.builder()
                                .id("id")
                                .addContent(
                                    ResponseOutputText.builder()
                                        .addAnnotation(
                                            ResponseOutputText.Annotation.FileCitation.builder()
                                                .fileId("file_id")
                                                .filename("filename")
                                                .index(0L)
                                                .build()
                                        )
                                        .text("text")
                                        .addLogprob(
                                            ResponseOutputText.Logprob.builder()
                                                .token("token")
                                                .addByte(0L)
                                                .logprob(0.0)
                                                .addTopLogprob(
                                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                                        .token("token")
                                                        .addByte(0L)
                                                        .logprob(0.0)
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                .build()
                        )
                        .parallelToolCalls(true)
                        .temperature(1.0)
                        .toolChoice(ToolChoiceOptions.NONE)
                        .addTool(
                            FunctionTool.builder()
                                .name("name")
                                .parameters(
                                    FunctionTool.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .strict(true)
                                .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    FunctionTool.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .topP(1.0)
                        .background(true)
                        .completedAt(0.0)
                        .conversation(Response.Conversation.builder().id("id").build())
                        .image(
                            Response.Image.builder()
                                .contextCompression(Response.Image.ContextCompression.ENABLED)
                                .build()
                        )
                        .addInputTransformation(
                            Response.InputTransformation.builder()
                                .id("id")
                                .reason(Response.InputTransformation.Reason.ORGANIZATION_MISMATCH)
                                .build()
                        )
                        .maxOutputTokens(0L)
                        .maxToolCalls(0L)
                        .moderation(
                            Response.Moderation.builder()
                                .input(
                                    Response.Moderation.Input.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Input.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Input.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .output(
                                    Response.Moderation.Output.ModerationResult.builder()
                                        .categories(
                                            Response.Moderation.Output.ModerationResult.Categories
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(true))
                                                .build()
                                        )
                                        .categoryAppliedInputTypes(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryAppliedInputTypes
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from(listOf("text")),
                                                )
                                                .build()
                                        )
                                        .categoryScores(
                                            Response.Moderation.Output.ModerationResult
                                                .CategoryScores
                                                .builder()
                                                .putAdditionalProperty("foo", JsonValue.from(0))
                                                .build()
                                        )
                                        .flagged(true)
                                        .model("model")
                                        .build()
                                )
                                .build()
                        )
                        .previousResponseId("previous_response_id")
                        .prompt(
                            ResponsePrompt.builder()
                                .id("id")
                                .variables(
                                    ResponsePrompt.Variables.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .version("version")
                                .build()
                        )
                        .promptCacheDiagnostics(
                            Response.PromptCacheDiagnostics.CacheMiss.builder()
                                .cacheMissedTokens(0L)
                                .reason(
                                    Response.PromptCacheDiagnostics.CacheMiss.Reason.MODEL_CHANGED
                                )
                                .comparisonReusableTokens(0L)
                                .build()
                        )
                        .promptCacheKey("prompt-cache-key-1234")
                        .promptCacheOptions(
                            Response.PromptCacheOptions.builder()
                                .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                .ttl(Response.PromptCacheOptions.Ttl._30M)
                                .comparisonResponseId("comparison_response_id")
                                .build()
                        )
                        .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                        .reasoning(
                            Reasoning.builder()
                                .context(Reasoning.Context.AUTO)
                                .effort(ReasoningEffort.NONE)
                                .experimental(
                                    Reasoning.Experimental.builder()
                                        .persistent(
                                            Reasoning.Experimental.Persistent.builder()
                                                .deadline(
                                                    Reasoning.Experimental.Persistent.Deadline._24H
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .generateSummary(Reasoning.GenerateSummary.AUTO)
                                .mode(Reasoning.Mode.STANDARD)
                                .summary(Reasoning.Summary.AUTO)
                                .build()
                        )
                        .safetyIdentifier("safety-identifier-1234")
                        .serviceTier(Response.ServiceTier.AUTO)
                        .status(ResponseStatus.COMPLETED)
                        .text(
                            ResponseTextConfig.builder()
                                .format(ResponseFormatText.builder().build())
                                .verbosity(ResponseTextConfig.Verbosity.LOW)
                                .build()
                        )
                        .toolUsage(
                            Response.ToolUsage.builder()
                                .imageGen(
                                    Response.ToolUsage.ImageGen.builder()
                                        .inputTokens(0L)
                                        .inputTokensDetails(
                                            Response.ToolUsage.ImageGen.InputTokensDetails.builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(0L)
                                        .totalTokens(0L)
                                        .cachedTokens(0L)
                                        .cachedTokensDetails(
                                            Response.ToolUsage.ImageGen.CachedTokensDetails
                                                .builder()
                                                .cachedImageTokens(0L)
                                                .cachedTextTokens(0L)
                                                .build()
                                        )
                                        .outputTokensDetails(
                                            Response.ToolUsage.ImageGen.OutputTokensDetails
                                                .builder()
                                                .imageTokens(0L)
                                                .textTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .webSearch(
                                    Response.ToolUsage.WebSearch.builder().numRequests(0L).build()
                                )
                                .build()
                        )
                        .topLogprobs(0L)
                        .truncation(Response.Truncation.AUTO)
                        .usage(
                            ResponseUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    ResponseUsage.InputTokensDetails.builder()
                                        .cacheWriteTokens(0L)
                                        .cachedTokens(0L)
                                        .cacheWriteTokensDetails(
                                            ResponseUsage.InputTokensDetails.CacheWriteTokensDetails
                                                .builder()
                                                .ttl12hTokens(0L)
                                                .ttl30mTokens(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    ResponseUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .user("user-1234")
                        .build()
                )
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseQueued(responseQueued)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).contains(responseQueued)
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseQueuedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseQueued(
                ResponseQueuedEvent.builder()
                    .response(
                        Response.builder()
                            .id("id")
                            .accessPrograms(
                                Response.AccessPrograms.builder()
                                    .cyber(Response.AccessPrograms.Cyber.STANDARD)
                                    .build()
                            )
                            .createdAt(0.0)
                            .error(
                                ResponseError.builder()
                                    .code(ResponseError.Code.SERVER_ERROR)
                                    .message("message")
                                    .misalignment(
                                        ResponseError.Misalignment.builder()
                                            .detailedExplanation("detailed_explanation")
                                            .errorType(
                                                ResponseError.Misalignment.ErrorType
                                                    .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                            )
                                            .reviewTarget("review_target")
                                            .steer(
                                                ResponseError.Misalignment.Steer.builder()
                                                    .message("message")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .param("param")
                                    .type("type")
                                    .build()
                            )
                            .incompleteDetails(
                                Response.IncompleteDetails.builder()
                                    .reason(Response.IncompleteDetails.Reason.MAX_OUTPUT_TOKENS)
                                    .build()
                            )
                            .instructions("string")
                            .metadata(
                                Response.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .model(ChatModel.GPT_6_3_ASTRA)
                            .addOutput(
                                ResponseOutputMessage.builder()
                                    .id("id")
                                    .addContent(
                                        ResponseOutputText.builder()
                                            .addAnnotation(
                                                ResponseOutputText.Annotation.FileCitation.builder()
                                                    .fileId("file_id")
                                                    .filename("filename")
                                                    .index(0L)
                                                    .build()
                                            )
                                            .text("text")
                                            .addLogprob(
                                                ResponseOutputText.Logprob.builder()
                                                    .token("token")
                                                    .addByte(0L)
                                                    .logprob(0.0)
                                                    .addTopLogprob(
                                                        ResponseOutputText.Logprob.TopLogprob
                                                            .builder()
                                                            .token("token")
                                                            .addByte(0L)
                                                            .logprob(0.0)
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                                    .build()
                            )
                            .parallelToolCalls(true)
                            .temperature(1.0)
                            .toolChoice(ToolChoiceOptions.NONE)
                            .addTool(
                                FunctionTool.builder()
                                    .name("name")
                                    .parameters(
                                        FunctionTool.Parameters.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        FunctionTool.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .topP(1.0)
                            .background(true)
                            .completedAt(0.0)
                            .conversation(Response.Conversation.builder().id("id").build())
                            .image(
                                Response.Image.builder()
                                    .contextCompression(Response.Image.ContextCompression.ENABLED)
                                    .build()
                            )
                            .addInputTransformation(
                                Response.InputTransformation.builder()
                                    .id("id")
                                    .reason(
                                        Response.InputTransformation.Reason.ORGANIZATION_MISMATCH
                                    )
                                    .build()
                            )
                            .maxOutputTokens(0L)
                            .maxToolCalls(0L)
                            .moderation(
                                Response.Moderation.builder()
                                    .input(
                                        Response.Moderation.Input.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Input.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Input.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .output(
                                        Response.Moderation.Output.ModerationResult.builder()
                                            .categories(
                                                Response.Moderation.Output.ModerationResult
                                                    .Categories
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(true),
                                                    )
                                                    .build()
                                            )
                                            .categoryAppliedInputTypes(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryAppliedInputTypes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(listOf("text")),
                                                    )
                                                    .build()
                                            )
                                            .categoryScores(
                                                Response.Moderation.Output.ModerationResult
                                                    .CategoryScores
                                                    .builder()
                                                    .putAdditionalProperty("foo", JsonValue.from(0))
                                                    .build()
                                            )
                                            .flagged(true)
                                            .model("model")
                                            .build()
                                    )
                                    .build()
                            )
                            .previousResponseId("previous_response_id")
                            .prompt(
                                ResponsePrompt.builder()
                                    .id("id")
                                    .variables(
                                        ResponsePrompt.Variables.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .version("version")
                                    .build()
                            )
                            .promptCacheDiagnostics(
                                Response.PromptCacheDiagnostics.CacheMiss.builder()
                                    .cacheMissedTokens(0L)
                                    .reason(
                                        Response.PromptCacheDiagnostics.CacheMiss.Reason
                                            .MODEL_CHANGED
                                    )
                                    .comparisonReusableTokens(0L)
                                    .build()
                            )
                            .promptCacheKey("prompt-cache-key-1234")
                            .promptCacheOptions(
                                Response.PromptCacheOptions.builder()
                                    .mode(Response.PromptCacheOptions.Mode.IMPLICIT)
                                    .ttl(Response.PromptCacheOptions.Ttl._30M)
                                    .comparisonResponseId("comparison_response_id")
                                    .build()
                            )
                            .promptCacheRetention(Response.PromptCacheRetention.IN_MEMORY)
                            .reasoning(
                                Reasoning.builder()
                                    .context(Reasoning.Context.AUTO)
                                    .effort(ReasoningEffort.NONE)
                                    .experimental(
                                        Reasoning.Experimental.builder()
                                            .persistent(
                                                Reasoning.Experimental.Persistent.builder()
                                                    .deadline(
                                                        Reasoning.Experimental.Persistent.Deadline
                                                            ._24H
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                                    .mode(Reasoning.Mode.STANDARD)
                                    .summary(Reasoning.Summary.AUTO)
                                    .build()
                            )
                            .safetyIdentifier("safety-identifier-1234")
                            .serviceTier(Response.ServiceTier.AUTO)
                            .status(ResponseStatus.COMPLETED)
                            .text(
                                ResponseTextConfig.builder()
                                    .format(ResponseFormatText.builder().build())
                                    .verbosity(ResponseTextConfig.Verbosity.LOW)
                                    .build()
                            )
                            .toolUsage(
                                Response.ToolUsage.builder()
                                    .imageGen(
                                        Response.ToolUsage.ImageGen.builder()
                                            .inputTokens(0L)
                                            .inputTokensDetails(
                                                Response.ToolUsage.ImageGen.InputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .outputTokens(0L)
                                            .totalTokens(0L)
                                            .cachedTokens(0L)
                                            .cachedTokensDetails(
                                                Response.ToolUsage.ImageGen.CachedTokensDetails
                                                    .builder()
                                                    .cachedImageTokens(0L)
                                                    .cachedTextTokens(0L)
                                                    .build()
                                            )
                                            .outputTokensDetails(
                                                Response.ToolUsage.ImageGen.OutputTokensDetails
                                                    .builder()
                                                    .imageTokens(0L)
                                                    .textTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .webSearch(
                                        Response.ToolUsage.WebSearch.builder()
                                            .numRequests(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .topLogprobs(0L)
                            .truncation(Response.Truncation.AUTO)
                            .usage(
                                ResponseUsage.builder()
                                    .inputTokens(0L)
                                    .inputTokensDetails(
                                        ResponseUsage.InputTokensDetails.builder()
                                            .cacheWriteTokens(0L)
                                            .cachedTokens(0L)
                                            .cacheWriteTokensDetails(
                                                ResponseUsage.InputTokensDetails
                                                    .CacheWriteTokensDetails
                                                    .builder()
                                                    .ttl12hTokens(0L)
                                                    .ttl30mTokens(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .outputTokens(0L)
                                    .outputTokensDetails(
                                        ResponseUsage.OutputTokensDetails.builder()
                                            .reasoningTokens(0L)
                                            .build()
                                    )
                                    .totalTokens(0L)
                                    .build()
                            )
                            .user("user-1234")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCustomToolCallInputDelta() {
        val responseCustomToolCallInputDelta =
            ResponseCustomToolCallInputDeltaEvent.builder()
                .delta("delta")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCustomToolCallInputDelta(
                responseCustomToolCallInputDelta
            )

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta())
            .contains(responseCustomToolCallInputDelta)
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCustomToolCallInputDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCustomToolCallInputDelta(
                ResponseCustomToolCallInputDeltaEvent.builder()
                    .delta("delta")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseCustomToolCallInputDone() {
        val responseCustomToolCallInputDone =
            ResponseCustomToolCallInputDoneEvent.builder()
                .input("input")
                .itemId("item_id")
                .outputIndex(0L)
                .sequenceNumber(0L)
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCustomToolCallInputDone(responseCustomToolCallInputDone)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone())
            .contains(responseCustomToolCallInputDone)
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseCustomToolCallInputDoneRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseCustomToolCallInputDone(
                ResponseCustomToolCallInputDoneEvent.builder()
                    .input("input")
                    .itemId("item_id")
                    .outputIndex(0L)
                    .sequenceNumber(0L)
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofError() {
        val error =
            ResponsesServerEvent.ResponseWsError.builder()
                .error(
                    ResponsesServerEvent.ResponseWsError.Error.builder()
                        .code("code")
                        .message("message")
                        .param("param")
                        .type("type")
                        .details(
                            ResponsesServerEvent.ResponseWsError.Error.Details.builder()
                                .bufferId("buffer_id")
                                .expiresAt(0L)
                                .build()
                        )
                        .headers(
                            ResponsesServerEvent.ResponseWsError.Error.Headers.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .misalignment(
                            ResponsesServerEvent.ResponseWsError.Error.Misalignment.builder()
                                .detailedExplanation("detailed_explanation")
                                .errorType(
                                    ResponsesServerEvent.ResponseWsError.Error.Misalignment
                                        .ErrorType
                                        .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                )
                                .reviewTarget("review_target")
                                .steer(
                                    ResponsesServerEvent.ResponseWsError.Error.Misalignment.Steer
                                        .builder()
                                        .message("message")
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .sequenceNumber(0L)
                .status(0L)
                .streamId("stream_id")
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofError(error)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).contains(error)
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofError(
                ResponsesServerEvent.ResponseWsError.builder()
                    .error(
                        ResponsesServerEvent.ResponseWsError.Error.builder()
                            .code("code")
                            .message("message")
                            .param("param")
                            .type("type")
                            .details(
                                ResponsesServerEvent.ResponseWsError.Error.Details.builder()
                                    .bufferId("buffer_id")
                                    .expiresAt(0L)
                                    .build()
                            )
                            .headers(
                                ResponsesServerEvent.ResponseWsError.Error.Headers.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .misalignment(
                                ResponsesServerEvent.ResponseWsError.Error.Misalignment.builder()
                                    .detailedExplanation("detailed_explanation")
                                    .errorType(
                                        ResponsesServerEvent.ResponseWsError.Error.Misalignment
                                            .ErrorType
                                            .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                    )
                                    .reviewTarget("review_target")
                                    .steer(
                                        ResponsesServerEvent.ResponseWsError.Error.Misalignment
                                            .Steer
                                            .builder()
                                            .message("message")
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .sequenceNumber(0L)
                    .status(0L)
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofErrorStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofError(
                ResponsesServerEvent.ResponseWsError.builder()
                    .error(
                        ResponsesServerEvent.ResponseWsError.Error.builder()
                            .code("code")
                            .message("message")
                            .param("param")
                            .type("type")
                            .details(
                                ResponsesServerEvent.ResponseWsError.Error.Details.builder()
                                    .bufferId("buffer_id")
                                    .expiresAt(0L)
                                    .build()
                            )
                            .headers(
                                ResponsesServerEvent.ResponseWsError.Error.Headers.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .misalignment(
                                ResponsesServerEvent.ResponseWsError.Error.Misalignment.builder()
                                    .detailedExplanation("detailed_explanation")
                                    .errorType(
                                        ResponsesServerEvent.ResponseWsError.Error.Misalignment
                                            .ErrorType
                                            .POTENTIALLY_UNINTENDED_DATA_TRANSFER
                                    )
                                    .reviewTarget("review_target")
                                    .steer(
                                        ResponsesServerEvent.ResponseWsError.Error.Misalignment
                                            .Steer
                                            .builder()
                                            .message("message")
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .sequenceNumber(0L)
                    .status(0L)
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofError(mapper.readValue(json, original.asError().javaClass))
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isError()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofResponseSteerAccepted() {
        val responseSteerAccepted =
            ResponseSteerAcceptedEvent.builder()
                .sequenceNumber(0L)
                .steer(
                    ResponseSteerAcceptedEvent.Steer.builder()
                        .id("id")
                        .previousResponseId("previous_response_id")
                        .build()
                )
                .streamId("stream_id")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofResponseSteerAccepted(responseSteerAccepted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).contains(responseSteerAccepted)
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseSteerAcceptedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseSteerAccepted(
                ResponseSteerAcceptedEvent.builder()
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerAcceptedEvent.Steer.builder()
                            .id("id")
                            .previousResponseId("previous_response_id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseSteerAcceptedStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofResponseSteerAccepted(
                ResponseSteerAcceptedEvent.builder()
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerAcceptedEvent.Steer.builder()
                            .id("id")
                            .previousResponseId("previous_response_id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofResponseSteerAccepted(
                    mapper.readValue(json, original.asResponseSteerAccepted().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isResponseSteerAccepted()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofResponseSteerPending() {
        val responseSteerPending =
            ResponseSteerPendingEvent.builder()
                .reason(ResponseSteerPendingReason.WAITING_FOR_REQUIRED_INPUT)
                .addRequiredInput(
                    ResponseSteerRequiredInput.FunctionCallOutput.builder()
                        .callId("call_id")
                        .name("name")
                        .build()
                )
                .sequenceNumber(0L)
                .steer(
                    ResponseSteerPendingEvent.Steer.builder()
                        .id("id")
                        .previousResponseId("previous_response_id")
                        .build()
                )
                .streamId("stream_id")
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseSteerPending(responseSteerPending)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).contains(responseSteerPending)
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseSteerPendingRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseSteerPending(
                ResponseSteerPendingEvent.builder()
                    .reason(ResponseSteerPendingReason.WAITING_FOR_REQUIRED_INPUT)
                    .addRequiredInput(
                        ResponseSteerRequiredInput.FunctionCallOutput.builder()
                            .callId("call_id")
                            .name("name")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerPendingEvent.Steer.builder()
                            .id("id")
                            .previousResponseId("previous_response_id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseSteerPendingStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofResponseSteerPending(
                ResponseSteerPendingEvent.builder()
                    .reason(ResponseSteerPendingReason.WAITING_FOR_REQUIRED_INPUT)
                    .addRequiredInput(
                        ResponseSteerRequiredInput.FunctionCallOutput.builder()
                            .callId("call_id")
                            .name("name")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerPendingEvent.Steer.builder()
                            .id("id")
                            .previousResponseId("previous_response_id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofResponseSteerPending(
                    mapper.readValue(json, original.asResponseSteerPending().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isResponseSteerPending()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofResponseSteerFailed() {
        val responseSteerFailed =
            ResponseSteerFailedEvent.builder()
                .error(
                    ResponseSteerFailedEvent.Error.builder()
                        .code(ResponseSteerErrorCode.RESPONSE_NOT_FOUND)
                        .message("message")
                        .build()
                )
                .sequenceNumber(0L)
                .steer(
                    ResponseSteerFailedEvent.Steer.builder()
                        .input("string")
                        .previousResponseId("previous_response_id")
                        .id("id")
                        .build()
                )
                .streamId("stream_id")
                .build()

        val responsesServerEvent = ResponsesServerEvent.ofResponseSteerFailed(responseSteerFailed)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).contains(responseSteerFailed)
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofResponseSteerFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofResponseSteerFailed(
                ResponseSteerFailedEvent.builder()
                    .error(
                        ResponseSteerFailedEvent.Error.builder()
                            .code(ResponseSteerErrorCode.RESPONSE_NOT_FOUND)
                            .message("message")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerFailedEvent.Steer.builder()
                            .input("string")
                            .previousResponseId("previous_response_id")
                            .id("id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofResponseSteerFailedStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofResponseSteerFailed(
                ResponseSteerFailedEvent.builder()
                    .error(
                        ResponseSteerFailedEvent.Error.builder()
                            .code(ResponseSteerErrorCode.RESPONSE_NOT_FOUND)
                            .message("message")
                            .build()
                    )
                    .sequenceNumber(0L)
                    .steer(
                        ResponseSteerFailedEvent.Steer.builder()
                            .input("string")
                            .previousResponseId("previous_response_id")
                            .id("id")
                            .build()
                    )
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofResponseSteerFailed(
                    mapper.readValue(json, original.asResponseSteerFailed().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isResponseSteerFailed()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofContentPartBufferCreated() {
        val contentPartBufferCreated =
            ResponseContentPartBufferCreatedEvent.builder()
                .bufferId("x")
                .content(
                    ResponseContentPartBufferAudio.builder()
                        .format(
                            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                .type(
                                    ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV
                                )
                                .build()
                        )
                        .build()
                )
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferCreated(contentPartBufferCreated)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated())
            .contains(contentPartBufferCreated)
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofContentPartBufferCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferCreated(
                ResponseContentPartBufferCreatedEvent.builder()
                    .bufferId("x")
                    .content(
                        ResponseContentPartBufferAudio.builder()
                            .format(
                                ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                    .type(
                                        ResponseInputAudioFormat.EncodedAudioFormatParam.Type
                                            .AUDIO_WAV
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .expiresAt(0L)
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofContentPartBufferCreatedStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofContentPartBufferCreated(
                ResponseContentPartBufferCreatedEvent.builder()
                    .bufferId("x")
                    .content(
                        ResponseContentPartBufferAudio.builder()
                            .format(
                                ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                    .type(
                                        ResponseInputAudioFormat.EncodedAudioFormatParam.Type
                                            .AUDIO_WAV
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .expiresAt(0L)
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofContentPartBufferCreated(
                    mapper.readValue(json, original.asContentPartBufferCreated().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isContentPartBufferCreated()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofContentPartBufferAppended() {
        val contentPartBufferAppended =
            ResponseContentPartBufferAppendedEvent.builder()
                .bufferId("x")
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferAppended(contentPartBufferAppended)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended())
            .contains(contentPartBufferAppended)
        assertThat(responsesServerEvent.contentPartBufferDeleted()).isEmpty
    }

    @Test
    fun ofContentPartBufferAppendedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferAppended(
                ResponseContentPartBufferAppendedEvent.builder()
                    .bufferId("x")
                    .expiresAt(0L)
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofContentPartBufferAppendedStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofContentPartBufferAppended(
                ResponseContentPartBufferAppendedEvent.builder()
                    .bufferId("x")
                    .expiresAt(0L)
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofContentPartBufferAppended(
                    mapper.readValue(json, original.asContentPartBufferAppended().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isContentPartBufferAppended()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    @Test
    fun ofContentPartBufferDeleted() {
        val contentPartBufferDeleted =
            ResponseContentPartBufferDeletedEvent.builder()
                .bufferId("x")
                .streamId("stream_id")
                .build()

        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferDeleted(contentPartBufferDeleted)

        assertThat(responsesServerEvent.responseAudioDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioDone()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDelta()).isEmpty
        assertThat(responsesServerEvent.responseAudioTranscriptDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDelta()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCodeDone()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseCodeInterpreterCallInterpreting()).isEmpty
        assertThat(responsesServerEvent.responseCompactionCompacting()).isEmpty
        assertThat(responsesServerEvent.responseCompleted()).isEmpty
        assertThat(responsesServerEvent.responseContentPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseContentPartDone()).isEmpty
        assertThat(responsesServerEvent.responseCreated()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFileSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseFunctionCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandAdded()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallCommandDone()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDelta()).isEmpty
        assertThat(responsesServerEvent.responseShellCallOutputContentDone()).isEmpty
        assertThat(responsesServerEvent.responseInProgress()).isEmpty
        assertThat(responsesServerEvent.responseFailed()).isEmpty
        assertThat(responsesServerEvent.responseIncomplete()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemAdded()).isEmpty
        assertThat(responsesServerEvent.responseOutputItemDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartAdded()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryPartDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningSummaryTextDone()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseReasoningTextDone()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDelta()).isEmpty
        assertThat(responsesServerEvent.responseRefusalDone()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDelta()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextDone()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseWebSearchCallSearching()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallGenerating()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseImageGenerationCallPartialImage()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDelta()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallArgumentsDone()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpCallInProgress()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsCompleted()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsFailed()).isEmpty
        assertThat(responsesServerEvent.responseMcpListToolsInProgress()).isEmpty
        assertThat(responsesServerEvent.responseOutputTextAnnotationAdded()).isEmpty
        assertThat(responsesServerEvent.responseQueued()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDelta()).isEmpty
        assertThat(responsesServerEvent.responseCustomToolCallInputDone()).isEmpty
        assertThat(responsesServerEvent.error()).isEmpty
        assertThat(responsesServerEvent.responseSteerAccepted()).isEmpty
        assertThat(responsesServerEvent.responseSteerPending()).isEmpty
        assertThat(responsesServerEvent.responseSteerFailed()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferCreated()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferAppended()).isEmpty
        assertThat(responsesServerEvent.contentPartBufferDeleted())
            .contains(contentPartBufferDeleted)
    }

    @Test
    fun ofContentPartBufferDeletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val responsesServerEvent =
            ResponsesServerEvent.ofContentPartBufferDeleted(
                ResponseContentPartBufferDeletedEvent.builder()
                    .bufferId("x")
                    .streamId("stream_id")
                    .build()
            )

        val roundtrippedResponsesServerEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responsesServerEvent),
                jacksonTypeRef<ResponsesServerEvent>(),
            )

        assertThat(roundtrippedResponsesServerEvent).isEqualTo(responsesServerEvent)
    }

    @Test
    fun ofContentPartBufferDeletedStreamIdMetadata() {
        val mapper = jsonMapper()
        val original =
            ResponsesServerEvent.ofContentPartBufferDeleted(
                ResponseContentPartBufferDeletedEvent.builder()
                    .bufferId("x")
                    .streamId("stream_id")
                    .build()
            )
        val originalIsValid = original.isValid()
        val seed = mapper.readTree(mapper.writeValueAsString(original))
        for (value in listOf(null, "null", "\"route\"", "42", "[]", "{}")) {
            val node = seed.deepCopy<com.fasterxml.jackson.databind.node.ObjectNode>()
            node.put("x_castiron_unknown", "preserved")
            if (value == null) {
                node.remove("stream_id")
            } else {
                node.set<com.fasterxml.jackson.databind.JsonNode>(
                    "stream_id",
                    mapper.readTree(value),
                )
            }
            val json = mapper.writeValueAsString(node)
            val deserialized = mapper.readValue(json, jacksonTypeRef<ResponsesServerEvent>())
            val wrapped =
                ResponsesServerEvent.ofContentPartBufferDeleted(
                    mapper.readValue(json, original.asContentPartBufferDeleted().javaClass)
                )
            for (event in listOf(deserialized, wrapped)) {
                assertThat(event.isContentPartBufferDeleted()).isTrue()
                assertThat(mapper.readTree(mapper.writeValueAsString(event))).isEqualTo(node)
                when (value) {
                    null,
                    "null" -> assertThat(event.streamId()).isEmpty
                    "\"route\"" -> assertThat(event.streamId()).contains("route")
                    else -> {
                        assertThrows<OpenAIInvalidDataException> { event.streamId() }
                        assertThrows<OpenAIInvalidDataException> { event.validate() }
                        assertThat(event.isValid()).isFalse()
                        continue
                    }
                }
                assertThat(event.isValid()).isEqualTo(originalIsValid)
                if (originalIsValid) {
                    assertThat(event.validate()).isSameAs(event)
                    assertThat(event.validate()).isSameAs(event)
                }
            }
        }
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val responsesServerEvent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponsesServerEvent>())

        val e = assertThrows<OpenAIInvalidDataException> { responsesServerEvent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
