// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentSessionBudgetConsumedPercentageEventTest {

    @Test
    fun createAndRoundtrip() {
        val agentSessionBudgetConsumedPercentageEvent =
            AgentSessionBudgetConsumedPercentageEvent.builder()
                .eventId("event_id")
                .sessionId("session_id")
                .spendControl(
                    AgentSessionBudgetConsumedPercentageEvent.SpendControl.builder()
                        .limit(1L)
                        .build()
                )
                .thresholdPercentage(1L)
                .obfuscation("obfuscation")
                .build()

        assertThat(agentSessionBudgetConsumedPercentageEvent.eventId()).contains("event_id")
        assertThat(agentSessionBudgetConsumedPercentageEvent.sessionId()).contains("session_id")
        assertThat(agentSessionBudgetConsumedPercentageEvent.spendControl())
            .contains(
                AgentSessionBudgetConsumedPercentageEvent.SpendControl.builder().limit(1L).build()
            )
        assertThat(agentSessionBudgetConsumedPercentageEvent.thresholdPercentage()).contains(1L)
        assertThat(agentSessionBudgetConsumedPercentageEvent.obfuscation()).contains("obfuscation")

        val jsonMapper = jsonMapper()

        val roundtrippedAgentSessionBudgetConsumedPercentageEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentSessionBudgetConsumedPercentageEvent),
                jacksonTypeRef<AgentSessionBudgetConsumedPercentageEvent>(),
            )

        assertThat(roundtrippedAgentSessionBudgetConsumedPercentageEvent)
            .isEqualTo(agentSessionBudgetConsumedPercentageEvent)
    }
}
