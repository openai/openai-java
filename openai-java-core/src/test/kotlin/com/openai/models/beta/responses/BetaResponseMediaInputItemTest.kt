// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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

internal class BetaResponseMediaInputItemTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaResponseMediaUserMessage.builder()
                .addContent(
                    BetaResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                                .type(
                                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                        .AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .addContent(
                    BetaResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .role(BetaResponseMediaUserMessage.Role.USER)
                .type(BetaResponseMediaUserMessage.Type.MESSAGE)
                .build()

        val betaResponseMediaInputItem = BetaResponseMediaInputItem.ofUserMessage(userMessage)

        assertThat(betaResponseMediaInputItem.userMessage()).contains(userMessage)
        assertThat(betaResponseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofUserMessage(
                BetaResponseMediaUserMessage.builder()
                    .addContent(
                        BetaResponseInputAudioFile.builder()
                            .fileId("file-audio-example")
                            .format(
                                BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                                    .type(
                                        BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam
                                            .Type
                                            .AUDIO_WAV
                                    )
                                    .build()
                            )
                            .promptCacheBreakpoint(
                                BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .addContent(
                        BetaResponseInputTextContent.builder()
                            .text("Summarize this recording.")
                            .promptCacheBreakpoint(
                                BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .role(BetaResponseMediaUserMessage.Role.USER)
                    .type(BetaResponseMediaUserMessage.Type.MESSAGE)
                    .build()
            )

        val roundtrippedBetaResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaInputItem),
                jacksonTypeRef<BetaResponseMediaInputItem>(),
            )

        assertThat(roundtrippedBetaResponseMediaInputItem).isEqualTo(betaResponseMediaInputItem)
    }

    @Test
    fun ofVideoMetadataCallInput() {
        val videoMetadataCallInput =
            BetaResponseVideoMetadataCallInput.builder()
                .id("vmc_123")
                .callId("x")
                .execution(BetaResponseVideoMetadataCallInput.Execution.CLIENT)
                .agent(
                    BetaResponseVideoMetadataCallInput.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .fileId("x")
                .videoId("x")
                .build()

        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoMetadataCallInput(videoMetadataCallInput)

        assertThat(betaResponseMediaInputItem.userMessage()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallInput())
            .contains(videoMetadataCallInput)
        assertThat(betaResponseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoMetadataCallInput(
                BetaResponseVideoMetadataCallInput.builder()
                    .id("vmc_123")
                    .callId("x")
                    .execution(BetaResponseVideoMetadataCallInput.Execution.CLIENT)
                    .agent(
                        BetaResponseVideoMetadataCallInput.Agent.builder()
                            .agentName("agent_name")
                            .build()
                    )
                    .fileId("x")
                    .videoId("x")
                    .build()
            )

        val roundtrippedBetaResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaInputItem),
                jacksonTypeRef<BetaResponseMediaInputItem>(),
            )

        assertThat(roundtrippedBetaResponseMediaInputItem).isEqualTo(betaResponseMediaInputItem)
    }

    @Test
    fun ofVideoReadCallInput() {
        val videoReadCallInput =
            BetaResponseVideoReadCallInput.builder()
                .id("vrc_123")
                .callId("x")
                .endSeconds(1.0)
                .execution(BetaResponseVideoReadCallInput.Execution.CLIENT)
                .addModality(BetaResponseVideoReadCallInput.Modality.FRAMES)
                .startSeconds(0.0)
                .agent(
                    BetaResponseVideoReadCallInput.Agent.builder().agentName("agent_name").build()
                )
                .compression(0.0)
                .fileId("x")
                .frames(
                    BetaResponseVideoFrameOptions.builder()
                        .fps(1.0)
                        .crop(
                            BetaResponseVideoFrameOptions.Crop.builder()
                                .height(1L)
                                .width(1L)
                                .x(0L)
                                .y(0L)
                                .build()
                        )
                        .size(
                            BetaResponseVideoFrameOptions.Size.builder()
                                .height(1L)
                                .width(1L)
                                .build()
                        )
                        .build()
                )
                .videoId("x")
                .build()

        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoReadCallInput(videoReadCallInput)

        assertThat(betaResponseMediaInputItem.userMessage()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallInput()).contains(videoReadCallInput)
        assertThat(betaResponseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoReadCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoReadCallInput(
                BetaResponseVideoReadCallInput.builder()
                    .id("vrc_123")
                    .callId("x")
                    .endSeconds(1.0)
                    .execution(BetaResponseVideoReadCallInput.Execution.CLIENT)
                    .addModality(BetaResponseVideoReadCallInput.Modality.FRAMES)
                    .startSeconds(0.0)
                    .agent(
                        BetaResponseVideoReadCallInput.Agent.builder()
                            .agentName("agent_name")
                            .build()
                    )
                    .compression(0.0)
                    .fileId("x")
                    .frames(
                        BetaResponseVideoFrameOptions.builder()
                            .fps(1.0)
                            .crop(
                                BetaResponseVideoFrameOptions.Crop.builder()
                                    .height(1L)
                                    .width(1L)
                                    .x(0L)
                                    .y(0L)
                                    .build()
                            )
                            .size(
                                BetaResponseVideoFrameOptions.Size.builder()
                                    .height(1L)
                                    .width(1L)
                                    .build()
                            )
                            .build()
                    )
                    .videoId("x")
                    .build()
            )

        val roundtrippedBetaResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaInputItem),
                jacksonTypeRef<BetaResponseMediaInputItem>(),
            )

        assertThat(roundtrippedBetaResponseMediaInputItem).isEqualTo(betaResponseMediaInputItem)
    }

    @Test
    fun ofVideoMetadataCallOutputInput() {
        val videoMetadataCallOutputInput =
            BetaResponseVideoMetadataCallOutputInput.builder()
                .callId("x")
                .output(
                    BetaResponseVideoMetadataInput.builder()
                        .durationSeconds(1.0)
                        .hasAudio(true)
                        .height(1L)
                        .width(1L)
                        .sourceFps(1.0)
                        .build()
                )
                .id("vmco_123")
                .agent(
                    BetaResponseVideoMetadataCallOutputInput.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .execution(BetaResponseVideoMetadataCallOutputInput.Execution.CLIENT)
                .build()

        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoMetadataCallOutputInput(videoMetadataCallOutputInput)

        assertThat(betaResponseMediaInputItem.userMessage()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallOutputInput())
            .contains(videoMetadataCallOutputInput)
        assertThat(betaResponseMediaInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoMetadataCallOutputInput(
                BetaResponseVideoMetadataCallOutputInput.builder()
                    .callId("x")
                    .output(
                        BetaResponseVideoMetadataInput.builder()
                            .durationSeconds(1.0)
                            .hasAudio(true)
                            .height(1L)
                            .width(1L)
                            .sourceFps(1.0)
                            .build()
                    )
                    .id("vmco_123")
                    .agent(
                        BetaResponseVideoMetadataCallOutputInput.Agent.builder()
                            .agentName("agent_name")
                            .build()
                    )
                    .execution(BetaResponseVideoMetadataCallOutputInput.Execution.CLIENT)
                    .build()
            )

        val roundtrippedBetaResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaInputItem),
                jacksonTypeRef<BetaResponseMediaInputItem>(),
            )

        assertThat(roundtrippedBetaResponseMediaInputItem).isEqualTo(betaResponseMediaInputItem)
    }

    @Test
    fun ofVideoReadCallOutputInput() {
        val videoReadCallOutputInput =
            BetaResponseVideoReadCallOutputInput.builder()
                .callId("x")
                .execution(BetaResponseVideoReadCallOutputInput.Execution.CLIENT)
                .output(
                    BetaResponseVideoMediaInput.builder()
                        .audio(
                            BetaResponseVideoMediaInput.Audio.builder()
                                .audioUrl("audio_url")
                                .startSeconds(0.0)
                                .build()
                        )
                        .addFrame(
                            BetaResponseVideoMediaInput.Frame.builder()
                                .imageUrl("image_url")
                                .timestampSeconds(0.0)
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .id("vrco_123")
                .agent(
                    BetaResponseVideoReadCallOutputInput.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .build()

        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoReadCallOutputInput(videoReadCallOutputInput)

        assertThat(betaResponseMediaInputItem.userMessage()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseMediaInputItem.videoReadCallOutputInput())
            .contains(videoReadCallOutputInput)
    }

    @Test
    fun ofVideoReadCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseMediaInputItem =
            BetaResponseMediaInputItem.ofVideoReadCallOutputInput(
                BetaResponseVideoReadCallOutputInput.builder()
                    .callId("x")
                    .execution(BetaResponseVideoReadCallOutputInput.Execution.CLIENT)
                    .output(
                        BetaResponseVideoMediaInput.builder()
                            .audio(
                                BetaResponseVideoMediaInput.Audio.builder()
                                    .audioUrl("audio_url")
                                    .startSeconds(0.0)
                                    .build()
                            )
                            .addFrame(
                                BetaResponseVideoMediaInput.Frame.builder()
                                    .imageUrl("image_url")
                                    .timestampSeconds(0.0)
                                    .build()
                            )
                            .promptCacheBreakpoint(
                                BetaResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .id("vrco_123")
                    .agent(
                        BetaResponseVideoReadCallOutputInput.Agent.builder()
                            .agentName("agent_name")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseMediaInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaInputItem),
                jacksonTypeRef<BetaResponseMediaInputItem>(),
            )

        assertThat(roundtrippedBetaResponseMediaInputItem).isEqualTo(betaResponseMediaInputItem)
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
        val betaResponseMediaInputItem =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaResponseMediaInputItem>())

        val e = assertThrows<OpenAIInvalidDataException> { betaResponseMediaInputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
