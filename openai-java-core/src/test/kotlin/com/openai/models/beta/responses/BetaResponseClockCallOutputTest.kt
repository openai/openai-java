// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseClockCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseClockCallOutput =
            BetaResponseClockCallOutput.builder()
                .id("id")
                .callId("call_id")
                .output("Z")
                .agent(BetaResponseClockCallOutput.Agent.builder().agentName("agent_name").build())
                .build()

        assertThat(betaResponseClockCallOutput.id()).contains("id")
        assertThat(betaResponseClockCallOutput.callId()).contains("call_id")
        assertThat(betaResponseClockCallOutput.output()).contains("Z")
        assertThat(betaResponseClockCallOutput.agent())
            .contains(BetaResponseClockCallOutput.Agent.builder().agentName("agent_name").build())

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseClockCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseClockCallOutput),
                jacksonTypeRef<BetaResponseClockCallOutput>(),
            )

        assertThat(roundtrippedBetaResponseClockCallOutput).isEqualTo(betaResponseClockCallOutput)
    }
}
