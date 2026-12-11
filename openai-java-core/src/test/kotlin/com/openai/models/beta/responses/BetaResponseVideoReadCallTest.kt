// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoReadCallTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoReadCall =
            BetaResponseVideoReadCall.builder()
                .id("id")
                .callId("call_id")
                .status(BetaResponseVideoReadCall.Status.IN_PROGRESS)
                .agent(BetaResponseVideoReadCall.Agent.builder().agentName("agent_name").build())
                .compression(0.0)
                .endSeconds(0.0)
                .execution(BetaResponseVideoReadCall.Execution.CLIENT)
                .fileId("file_id")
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
                .addModality(BetaResponseVideoReadCall.Modality.FRAMES)
                .startSeconds(0.0)
                .videoId("video_id")
                .build()

        assertThat(betaResponseVideoReadCall.id()).contains("id")
        assertThat(betaResponseVideoReadCall.callId()).contains("call_id")
        assertThat(betaResponseVideoReadCall.status())
            .contains(BetaResponseVideoReadCall.Status.IN_PROGRESS)
        assertThat(betaResponseVideoReadCall.agent())
            .contains(BetaResponseVideoReadCall.Agent.builder().agentName("agent_name").build())
        assertThat(betaResponseVideoReadCall.compression()).contains(0.0)
        assertThat(betaResponseVideoReadCall.endSeconds()).contains(0.0)
        assertThat(betaResponseVideoReadCall.execution())
            .contains(BetaResponseVideoReadCall.Execution.CLIENT)
        assertThat(betaResponseVideoReadCall.fileId()).contains("file_id")
        assertThat(betaResponseVideoReadCall.frames())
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
        assertThat(betaResponseVideoReadCall.modalities().getOrNull())
            .containsExactly(BetaResponseVideoReadCall.Modality.FRAMES)
        assertThat(betaResponseVideoReadCall.startSeconds()).contains(0.0)
        assertThat(betaResponseVideoReadCall.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoReadCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoReadCall),
                jacksonTypeRef<BetaResponseVideoReadCall>(),
            )

        assertThat(roundtrippedBetaResponseVideoReadCall).isEqualTo(betaResponseVideoReadCall)
    }
}
