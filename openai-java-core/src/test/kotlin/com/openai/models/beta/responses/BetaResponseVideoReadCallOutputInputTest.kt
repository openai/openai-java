// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoReadCallOutputInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoReadCallOutputInput =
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

        assertThat(betaResponseVideoReadCallOutputInput.callId()).contains("x")
        assertThat(betaResponseVideoReadCallOutputInput.execution())
            .contains(BetaResponseVideoReadCallOutputInput.Execution.CLIENT)
        assertThat(betaResponseVideoReadCallOutputInput.output())
            .contains(
                BetaResponseVideoReadCallOutputInput.Output.ofBetaResponseVideoMediaInput(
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
            )
        assertThat(betaResponseVideoReadCallOutputInput.id()).contains("vrco_123")
        assertThat(betaResponseVideoReadCallOutputInput.agent())
            .contains(
                BetaResponseVideoReadCallOutputInput.Agent.builder().agentName("agent_name").build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoReadCallOutputInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoReadCallOutputInput),
                jacksonTypeRef<BetaResponseVideoReadCallOutputInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoReadCallOutputInput)
            .isEqualTo(betaResponseVideoReadCallOutputInput)
    }
}
