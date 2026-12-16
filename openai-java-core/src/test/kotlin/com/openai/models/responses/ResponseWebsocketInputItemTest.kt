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

internal class ResponseWebsocketInputItemTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            ResponseWebsocketUserMessage.builder()
                .content("string")
                .role(ResponseWebsocketUserMessage.Role.USER)
                .status(ResponseWebsocketUserMessage.Status.IN_PROGRESS)
                .type(ResponseWebsocketUserMessage.Type.MESSAGE)
                .build()

        val responseWebsocketInputItem = ResponseWebsocketInputItem.ofUserMessage(userMessage)

        assertThat(responseWebsocketInputItem.userMessage()).contains(userMessage)
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofUserMessage(
                ResponseWebsocketUserMessage.builder()
                    .content("string")
                    .role(ResponseWebsocketUserMessage.Role.USER)
                    .status(ResponseWebsocketUserMessage.Status.IN_PROGRESS)
                    .type(ResponseWebsocketUserMessage.Type.MESSAGE)
                    .build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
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

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoMetadataCallInput(videoMetadataCallInput)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput())
            .contains(videoMetadataCallInput)
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoMetadataCallInput(
                ResponseVideoMetadataCallInput.builder()
                    .id("vmc_123")
                    .callId("x")
                    .execution(ResponseVideoMetadataCallInput.Execution.CLIENT)
                    .fileId("x")
                    .videoId("x")
                    .build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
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

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoReadCallInput(videoReadCallInput)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).contains(videoReadCallInput)
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoReadCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoReadCallInput(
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

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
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

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoMetadataCallOutputInput(videoMetadataCallOutputInput)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput())
            .contains(videoMetadataCallOutputInput)
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoMetadataCallOutputInput(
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

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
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

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoReadCallOutputInput(videoReadCallOutputInput)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput())
            .contains(videoReadCallOutputInput)
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofVideoReadCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofVideoReadCallOutputInput(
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

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
    }

    @Test
    fun ofReasoningDeadlineParam() {
        val reasoningDeadlineParam =
            ResponseReasoningDeadlineParam.builder()
                .id("rd_123")
                .deadline("+00:00")
                .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                .build()

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofReasoningDeadlineParam(reasoningDeadlineParam)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam())
            .contains(reasoningDeadlineParam)
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofReasoningDeadlineParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofReasoningDeadlineParam(
                ResponseReasoningDeadlineParam.builder()
                    .id("rd_123")
                    .deadline("+00:00")
                    .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                    .build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
    }

    @Test
    fun ofCurrentTimeReminderParam() {
        val currentTimeReminderParam =
            ResponseCurrentTimeReminderParam.builder().id("ctr_123").currentTime("+00:00").build()

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofCurrentTimeReminderParam(currentTimeReminderParam)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam())
            .contains(currentTimeReminderParam)
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofCurrentTimeReminderParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofCurrentTimeReminderParam(
                ResponseCurrentTimeReminderParam.builder()
                    .id("ctr_123")
                    .currentTime("+00:00")
                    .build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
    }

    @Test
    fun ofClockCallParam() {
        val clockCallParam = ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()

        val responseWebsocketInputItem = ResponseWebsocketInputItem.ofClockCallParam(clockCallParam)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).contains(clockCallParam)
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofClockCallParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofClockCallParam(
                ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
    }

    @Test
    fun ofClockCallOutputParam() {
        val clockCallOutputParam =
            ResponseClockCallOutputParam.builder()
                .id("cco_123")
                .callId("call_id")
                .output("+00:00")
                .build()

        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofClockCallOutputParam(clockCallOutputParam)

        assertThat(responseWebsocketInputItem.userMessage()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
        assertThat(responseWebsocketInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseWebsocketInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallParam()).isEmpty
        assertThat(responseWebsocketInputItem.clockCallOutputParam()).contains(clockCallOutputParam)
    }

    @Test
    fun ofClockCallOutputParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseWebsocketInputItem =
            ResponseWebsocketInputItem.ofClockCallOutputParam(
                ResponseClockCallOutputParam.builder()
                    .id("cco_123")
                    .callId("call_id")
                    .output("+00:00")
                    .build()
            )

        val roundtrippedResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketInputItem),
                jacksonTypeRef<ResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedResponseWebsocketInputItem).isEqualTo(responseWebsocketInputItem)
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
        val responseWebsocketInputItem =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseWebsocketInputItem>())

        val e = assertThrows<OpenAIInvalidDataException> { responseWebsocketInputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
