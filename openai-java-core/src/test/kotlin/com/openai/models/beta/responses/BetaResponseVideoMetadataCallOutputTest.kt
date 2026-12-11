// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadataCallOutput =
            BetaResponseVideoMetadataCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(BetaResponseVideoMetadataCallOutput.Execution.CLIENT)
                .output(
                    BetaResponseVideoMetadata.builder()
                        .durationSeconds(0.0)
                        .hasAudio(true)
                        .height(0L)
                        .width(0L)
                        .sourceFps(0.0)
                        .build()
                )
                .agent(
                    BetaResponseVideoMetadataCallOutput.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .build()

        assertThat(betaResponseVideoMetadataCallOutput.id()).contains("id")
        assertThat(betaResponseVideoMetadataCallOutput.callId()).contains("call_id")
        assertThat(betaResponseVideoMetadataCallOutput.execution())
            .contains(BetaResponseVideoMetadataCallOutput.Execution.CLIENT)
        assertThat(betaResponseVideoMetadataCallOutput.output())
            .contains(
                BetaResponseVideoMetadataCallOutput.Output.ofBetaResponseVideoMetadata(
                    BetaResponseVideoMetadata.builder()
                        .durationSeconds(0.0)
                        .hasAudio(true)
                        .height(0L)
                        .width(0L)
                        .sourceFps(0.0)
                        .build()
                )
            )
        assertThat(betaResponseVideoMetadataCallOutput.agent())
            .contains(
                BetaResponseVideoMetadataCallOutput.Agent.builder().agentName("agent_name").build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadataCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadataCallOutput),
                jacksonTypeRef<BetaResponseVideoMetadataCallOutput>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadataCallOutput)
            .isEqualTo(betaResponseVideoMetadataCallOutput)
    }
}
