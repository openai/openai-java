// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseReasoningDeadlineTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseReasoningDeadline =
            BetaResponseReasoningDeadline.builder()
                .id("id")
                .deadline("Z")
                .reason(BetaResponseReasoningDeadline.Reason.ACTIVATED)
                .agent(
                    BetaResponseReasoningDeadline.Agent.builder().agentName("agent_name").build()
                )
                .build()

        assertThat(betaResponseReasoningDeadline.id()).contains("id")
        assertThat(betaResponseReasoningDeadline.deadline()).contains("Z")
        assertThat(betaResponseReasoningDeadline.reason())
            .contains(BetaResponseReasoningDeadline.Reason.ACTIVATED)
        assertThat(betaResponseReasoningDeadline.agent())
            .contains(BetaResponseReasoningDeadline.Agent.builder().agentName("agent_name").build())

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseReasoningDeadline =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseReasoningDeadline),
                jacksonTypeRef<BetaResponseReasoningDeadline>(),
            )

        assertThat(roundtrippedBetaResponseReasoningDeadline)
            .isEqualTo(betaResponseReasoningDeadline)
    }
}
