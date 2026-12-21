// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoReadCallInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoReadCallInput =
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

        assertThat(betaResponseVideoReadCallInput.id()).contains("vrc_123")
        assertThat(betaResponseVideoReadCallInput.callId()).contains("x")
        assertThat(betaResponseVideoReadCallInput.endSeconds()).contains(1.0)
        assertThat(betaResponseVideoReadCallInput.execution())
            .contains(BetaResponseVideoReadCallInput.Execution.CLIENT)
        assertThat(betaResponseVideoReadCallInput.modalities().getOrNull())
            .containsExactly(BetaResponseVideoReadCallInput.Modality.FRAMES)
        assertThat(betaResponseVideoReadCallInput.startSeconds()).contains(0.0)
        assertThat(betaResponseVideoReadCallInput.agent())
            .contains(
                BetaResponseVideoReadCallInput.Agent.builder().agentName("agent_name").build()
            )
        assertThat(betaResponseVideoReadCallInput.compression()).contains(0.0)
        assertThat(betaResponseVideoReadCallInput.fileId()).contains("x")
        assertThat(betaResponseVideoReadCallInput.frames())
            .contains(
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
                    .size(BetaResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())
                    .build()
            )
        assertThat(betaResponseVideoReadCallInput.videoId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoReadCallInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoReadCallInput),
                jacksonTypeRef<BetaResponseVideoReadCallInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoReadCallInput)
            .isEqualTo(betaResponseVideoReadCallInput)
    }
}
