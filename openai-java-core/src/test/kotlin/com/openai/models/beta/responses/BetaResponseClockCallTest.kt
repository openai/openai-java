// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseClockCallTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseClockCall =
            BetaResponseClockCall.builder()
                .id("id")
                .callId("call_id")
                .agent(BetaResponseClockCall.Agent.builder().agentName("agent_name").build())
                .build()

        assertThat(betaResponseClockCall.id()).contains("id")
        assertThat(betaResponseClockCall.callId()).contains("call_id")
        assertThat(betaResponseClockCall.agent())
            .contains(BetaResponseClockCall.Agent.builder().agentName("agent_name").build())

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseClockCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseClockCall),
                jacksonTypeRef<BetaResponseClockCall>(),
            )

        assertThat(roundtrippedBetaResponseClockCall).isEqualTo(betaResponseClockCall)
    }
}
