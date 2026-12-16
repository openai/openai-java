// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoReadCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoReadCallOutput =
            BetaResponseVideoReadCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(BetaResponseVideoReadCallOutput.Execution.CLIENT)
                .status(BetaResponseVideoReadCallOutput.Status.IN_PROGRESS)
                .agent(
                    BetaResponseVideoReadCallOutput.Agent.builder().agentName("agent_name").build()
                )
                .output(
                    BetaResponseVideoMedia.builder()
                        .audio(
                            BetaResponseVideoMedia.Audio.builder()
                                .startSeconds(0.0)
                                .audioUrl("audio_url")
                                .build()
                        )
                        .addFrame(
                            BetaResponseVideoMedia.Frame.builder()
                                .timestampSeconds(0.0)
                                .imageUrl("image_url")
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseVideoMedia.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(betaResponseVideoReadCallOutput.id()).contains("id")
        assertThat(betaResponseVideoReadCallOutput.callId()).contains("call_id")
        assertThat(betaResponseVideoReadCallOutput.execution())
            .contains(BetaResponseVideoReadCallOutput.Execution.CLIENT)
        assertThat(betaResponseVideoReadCallOutput.status())
            .contains(BetaResponseVideoReadCallOutput.Status.IN_PROGRESS)
        assertThat(betaResponseVideoReadCallOutput.agent())
            .contains(
                BetaResponseVideoReadCallOutput.Agent.builder().agentName("agent_name").build()
            )
        assertThat(betaResponseVideoReadCallOutput.output())
            .contains(
                BetaResponseVideoReadCallOutput.Output.ofBetaResponseVideoMedia(
                    BetaResponseVideoMedia.builder()
                        .audio(
                            BetaResponseVideoMedia.Audio.builder()
                                .startSeconds(0.0)
                                .audioUrl("audio_url")
                                .build()
                        )
                        .addFrame(
                            BetaResponseVideoMedia.Frame.builder()
                                .timestampSeconds(0.0)
                                .imageUrl("image_url")
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseVideoMedia.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoReadCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoReadCallOutput),
                jacksonTypeRef<BetaResponseVideoReadCallOutput>(),
            )

        assertThat(roundtrippedBetaResponseVideoReadCallOutput)
            .isEqualTo(betaResponseVideoReadCallOutput)
    }
}
