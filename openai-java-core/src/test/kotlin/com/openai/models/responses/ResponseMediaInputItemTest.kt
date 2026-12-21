// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ResponseMediaInputItemTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            ResponseMediaUserMessage.builder()
                .addContent(
                    ResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                .type(
                                    ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .addContent(
                    ResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            ResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .role(ResponseMediaUserMessage.Role.USER)
                .type(ResponseMediaUserMessage.Type.MESSAGE)
                .build()

        val responseMediaInputItem = ResponseMediaInputItem.ofUserMessage(userMessage)

        assertThat(responseMediaInputItem.userMessage()).contains(userMessage)
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofUserMessage(
                ResponseMediaUserMessage.builder()
                    .addContent(
                        ResponseInputAudioFile.builder()
                            .fileId("file-audio-example")
                            .format(
                                ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                    .type(
                                        ResponseInputAudioFormat.EncodedAudioFormatParam.Type
                                            .AUDIO_WAV
                                    )
                                    .build()
                            )
                            .promptCacheBreakpoint(
                                ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .addContent(
                        ResponseInputTextContent.builder()
                            .text("Summarize this recording.")
                            .promptCacheBreakpoint(
                                ResponseInputTextContent.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .role(ResponseMediaUserMessage.Role.USER)
                    .type(ResponseMediaUserMessage.Type.MESSAGE)
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofVideoMetadataCallInput() {
        val videoMetadataCallInput =
            ResponseVideoMetadataCallInput.builder()
                .id("vmc_123")
                .callId("x")
                .execution(ResponseVideoMetadataCallInput.Execution.CLIENT)
                .fileId("x")
                .videoId("x")
                .build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoMetadataCallInput(videoMetadataCallInput)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).contains(videoMetadataCallInput)
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoMetadataCallInput(
                ResponseVideoMetadataCallInput.builder()
                    .id("vmc_123")
                    .callId("x")
                    .execution(ResponseVideoMetadataCallInput.Execution.CLIENT)
                    .fileId("x")
                    .videoId("x")
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofVideoReadCallInput() {
        val videoReadCallInput =
            ResponseVideoReadCallInput.builder()
                .id("vrc_123")
                .callId("x")
                .endSeconds(1.0)
                .execution(ResponseVideoReadCallInput.Execution.CLIENT)
                .addModality(ResponseVideoReadCallInput.Modality.FRAMES)
                .startSeconds(0.0)
                .compression(0.0)
                .fileId("x")
                .frames(
                    ResponseVideoFrameOptions.builder()
                        .fps(1.0)
                        .crop(
                            ResponseVideoFrameOptions.Crop.builder()
                                .height(1L)
                                .width(1L)
                                .x(0L)
                                .y(0L)
                                .build()
                        )
                        .size(ResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())
                        .build()
                )
                .videoId("x")
                .build()

        val responseMediaInputItem = ResponseMediaInputItem.ofVideoReadCallInput(videoReadCallInput)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).contains(videoReadCallInput)
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoReadCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoReadCallInput(
                ResponseVideoReadCallInput.builder()
                    .id("vrc_123")
                    .callId("x")
                    .endSeconds(1.0)
                    .execution(ResponseVideoReadCallInput.Execution.CLIENT)
                    .addModality(ResponseVideoReadCallInput.Modality.FRAMES)
                    .startSeconds(0.0)
                    .compression(0.0)
                    .fileId("x")
                    .frames(
                        ResponseVideoFrameOptions.builder()
                            .fps(1.0)
                            .crop(
                                ResponseVideoFrameOptions.Crop.builder()
                                    .height(1L)
                                    .width(1L)
                                    .x(0L)
                                    .y(0L)
                                    .build()
                            )
                            .size(
                                ResponseVideoFrameOptions.Size.builder()
                                    .height(1L)
                                    .width(1L)
                                    .build()
                            )
                            .build()
                    )
                    .videoId("x")
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofVideoMetadataCallOutputInput() {
        val videoMetadataCallOutputInput =
            ResponseVideoMetadataCallOutputInput.builder()
                .callId("x")
                .output(
                    ResponseVideoMetadataInput.builder()
                        .durationSeconds(1.0)
                        .hasAudio(true)
                        .height(1L)
                        .width(1L)
                        .sourceFps(1.0)
                        .build()
                )
                .id("vmco_123")
                .execution(ResponseVideoMetadataCallOutputInput.Execution.CLIENT)
                .build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoMetadataCallOutputInput(videoMetadataCallOutputInput)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput())
            .contains(videoMetadataCallOutputInput)
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoMetadataCallOutputInput(
                ResponseVideoMetadataCallOutputInput.builder()
                    .callId("x")
                    .output(
                        ResponseVideoMetadataInput.builder()
                            .durationSeconds(1.0)
                            .hasAudio(true)
                            .height(1L)
                            .width(1L)
                            .sourceFps(1.0)
                            .build()
                    )
                    .id("vmco_123")
                    .execution(ResponseVideoMetadataCallOutputInput.Execution.CLIENT)
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofVideoReadCallOutputInput() {
        val videoReadCallOutputInput =
            ResponseVideoReadCallOutputInput.builder()
                .callId("x")
                .execution(ResponseVideoReadCallOutputInput.Execution.CLIENT)
                .output(
                    ResponseVideoMediaInput.builder()
                        .audio(
                            ResponseVideoMediaInput.Audio.builder()
                                .audioUrl("audio_url")
                                .startSeconds(0.0)
                                .build()
                        )
                        .addFrame(
                            ResponseVideoMediaInput.Frame.builder()
                                .imageUrl("image_url")
                                .timestampSeconds(0.0)
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .id("vrco_123")
                .build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoReadCallOutputInput(videoReadCallOutputInput)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput())
            .contains(videoReadCallOutputInput)
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoReadCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofVideoReadCallOutputInput(
                ResponseVideoReadCallOutputInput.builder()
                    .callId("x")
                    .execution(ResponseVideoReadCallOutputInput.Execution.CLIENT)
                    .output(
                        ResponseVideoMediaInput.builder()
                            .audio(
                                ResponseVideoMediaInput.Audio.builder()
                                    .audioUrl("audio_url")
                                    .startSeconds(0.0)
                                    .build()
                            )
                            .addFrame(
                                ResponseVideoMediaInput.Frame.builder()
                                    .imageUrl("image_url")
                                    .timestampSeconds(0.0)
                                    .build()
                            )
                            .promptCacheBreakpoint(
                                ResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .id("vrco_123")
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofReasoningDeadlineParam() {
        val reasoningDeadlineParam =
            ResponseReasoningDeadlineParam.builder()
                .id("rd_123")
                .deadline("+00:00")
                .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                .build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofReasoningDeadlineParam(reasoningDeadlineParam)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).contains(reasoningDeadlineParam)
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofReasoningDeadlineParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofReasoningDeadlineParam(
                ResponseReasoningDeadlineParam.builder()
                    .id("rd_123")
                    .deadline("+00:00")
                    .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofCurrentTimeReminderParam() {
        val currentTimeReminderParam =
            ResponseCurrentTimeReminderParam.builder().id("ctr_123").currentTime("+00:00").build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofCurrentTimeReminderParam(currentTimeReminderParam)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam())
            .contains(currentTimeReminderParam)
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofCurrentTimeReminderParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofCurrentTimeReminderParam(
                ResponseCurrentTimeReminderParam.builder()
                    .id("ctr_123")
                    .currentTime("+00:00")
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofClockCallParam() {
        val clockCallParam = ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()

        val responseMediaInputItem = ResponseMediaInputItem.ofClockCallParam(clockCallParam)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).contains(clockCallParam)
        assertThat(responseMediaInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofClockCallParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofClockCallParam(
                ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
    }

    @Test
    fun ofClockCallOutputParam() {
        val clockCallOutputParam =
            ResponseClockCallOutputParam.builder()
                .id("cco_123")
                .callId("call_id")
                .output("+00:00")
                .build()

        val responseMediaInputItem =
            ResponseMediaInputItem.ofClockCallOutputParam(clockCallOutputParam)

        assertThat(responseMediaInputItem.userMessage()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(responseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseMediaInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseMediaInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallParam()).isEmpty
        assertThat(responseMediaInputItem.clockCallOutputParam()).contains(clockCallOutputParam)
    }

    @Test
    fun ofClockCallOutputParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseMediaInputItem =
            ResponseMediaInputItem.ofClockCallOutputParam(
                ResponseClockCallOutputParam.builder()
                    .id("cco_123")
                    .callId("call_id")
                    .output("+00:00")
                    .build()
            )

        val roundtrippedResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaInputItem),
                jacksonTypeRef<ResponseMediaInputItem>(),
            )

        assertThat(roundtrippedResponseMediaInputItem).isEqualTo(responseMediaInputItem)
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
        val responseMediaInputItem =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseMediaInputItem>())

        val e = assertThrows<OpenAIInvalidDataException> { responseMediaInputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
