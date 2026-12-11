// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataCallOutputInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadataCallOutputInput =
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

        assertThat(betaResponseVideoMetadataCallOutputInput.callId()).contains("x")
        assertThat(betaResponseVideoMetadataCallOutputInput.output())
            .contains(
                BetaResponseVideoMetadataCallOutputInput.Output.ofBetaResponseVideoMetadataInput(
                    BetaResponseVideoMetadataInput.builder()
                        .durationSeconds(1.0)
                        .hasAudio(true)
                        .height(1L)
                        .width(1L)
                        .sourceFps(1.0)
                        .build()
                )
            )
        assertThat(betaResponseVideoMetadataCallOutputInput.id()).contains("vmco_123")
        assertThat(betaResponseVideoMetadataCallOutputInput.agent())
            .contains(
                BetaResponseVideoMetadataCallOutputInput.Agent.builder()
                    .agentName("agent_name")
                    .build()
            )
        assertThat(betaResponseVideoMetadataCallOutputInput.execution())
            .contains(BetaResponseVideoMetadataCallOutputInput.Execution.CLIENT)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadataCallOutputInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadataCallOutputInput),
                jacksonTypeRef<BetaResponseVideoMetadataCallOutputInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadataCallOutputInput)
            .isEqualTo(betaResponseVideoMetadataCallOutputInput)
    }
}
