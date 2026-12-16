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

internal class BetaResponseWebsocketInputItemTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaResponseWebsocketUserMessage.builder()
                .content("string")
                .role(BetaResponseWebsocketUserMessage.Role.USER)
                .agent(
                    BetaResponseWebsocketUserMessage.Agent.builder().agentName("agent_name").build()
                )
                .status(BetaResponseWebsocketUserMessage.Status.IN_PROGRESS)
                .type(BetaResponseWebsocketUserMessage.Type.MESSAGE)
                .build()

        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofUserMessage(userMessage)

        assertThat(betaResponseWebsocketInputItem.userMessage()).contains(userMessage)
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofUserMessage(
                BetaResponseWebsocketUserMessage.builder()
                    .content("string")
                    .role(BetaResponseWebsocketUserMessage.Role.USER)
                    .agent(
                        BetaResponseWebsocketUserMessage.Agent.builder()
                            .agentName("agent_name")
                            .build()
                    )
                    .status(BetaResponseWebsocketUserMessage.Status.IN_PROGRESS)
                    .type(BetaResponseWebsocketUserMessage.Type.MESSAGE)
                    .build()
            )

        val roundtrippedBetaResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketInputItem),
                jacksonTypeRef<BetaResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketInputItem)
            .isEqualTo(betaResponseWebsocketInputItem)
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

        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoMetadataCallInput(videoMetadataCallInput)

        assertThat(betaResponseWebsocketInputItem.userMessage()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallInput())
            .contains(videoMetadataCallInput)
        assertThat(betaResponseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoMetadataCallInput(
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

        val roundtrippedBetaResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketInputItem),
                jacksonTypeRef<BetaResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketInputItem)
            .isEqualTo(betaResponseWebsocketInputItem)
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

        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoReadCallInput(videoReadCallInput)

        assertThat(betaResponseWebsocketInputItem.userMessage()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallInput()).contains(videoReadCallInput)
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoReadCallInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoReadCallInput(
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

        val roundtrippedBetaResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketInputItem),
                jacksonTypeRef<BetaResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketInputItem)
            .isEqualTo(betaResponseWebsocketInputItem)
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

        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoMetadataCallOutputInput(
                videoMetadataCallOutputInput
            )

        assertThat(betaResponseWebsocketInputItem.userMessage()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallOutputInput())
            .contains(videoMetadataCallOutputInput)
        assertThat(betaResponseWebsocketInputItem.videoReadCallOutputInput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoMetadataCallOutputInput(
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

        val roundtrippedBetaResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketInputItem),
                jacksonTypeRef<BetaResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketInputItem)
            .isEqualTo(betaResponseWebsocketInputItem)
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

        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoReadCallOutputInput(videoReadCallOutputInput)

        assertThat(betaResponseWebsocketInputItem.userMessage()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoMetadataCallOutputInput()).isEmpty
        assertThat(betaResponseWebsocketInputItem.videoReadCallOutputInput())
            .contains(videoReadCallOutputInput)
    }

    @Test
    fun ofVideoReadCallOutputInputRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseWebsocketInputItem =
            BetaResponseWebsocketInputItem.ofVideoReadCallOutputInput(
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

        val roundtrippedBetaResponseWebsocketInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketInputItem),
                jacksonTypeRef<BetaResponseWebsocketInputItem>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketInputItem)
            .isEqualTo(betaResponseWebsocketInputItem)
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
        val betaResponseWebsocketInputItem =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaResponseWebsocketInputItem>())

        val e =
            assertThrows<OpenAIInvalidDataException> { betaResponseWebsocketInputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
