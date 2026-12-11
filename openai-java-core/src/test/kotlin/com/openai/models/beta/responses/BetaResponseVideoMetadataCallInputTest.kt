// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataCallInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadataCallInput =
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

        assertThat(betaResponseVideoMetadataCallInput.id()).contains("vmc_123")
        assertThat(betaResponseVideoMetadataCallInput.callId()).contains("x")
        assertThat(betaResponseVideoMetadataCallInput.execution())
            .contains(BetaResponseVideoMetadataCallInput.Execution.CLIENT)
        assertThat(betaResponseVideoMetadataCallInput.agent())
            .contains(
                BetaResponseVideoMetadataCallInput.Agent.builder().agentName("agent_name").build()
            )
        assertThat(betaResponseVideoMetadataCallInput.fileId()).contains("x")
        assertThat(betaResponseVideoMetadataCallInput.videoId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadataCallInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadataCallInput),
                jacksonTypeRef<BetaResponseVideoMetadataCallInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadataCallInput)
            .isEqualTo(betaResponseVideoMetadataCallInput)
    }
}
