// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseCurrentTimeReminderTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseCurrentTimeReminder =
            BetaResponseCurrentTimeReminder.builder()
                .id("id")
                .currentTime("Z")
                .agent(
                    BetaResponseCurrentTimeReminder.Agent.builder().agentName("agent_name").build()
                )
                .build()

        assertThat(betaResponseCurrentTimeReminder.id()).contains("id")
        assertThat(betaResponseCurrentTimeReminder.currentTime()).contains("Z")
        assertThat(betaResponseCurrentTimeReminder.agent())
            .contains(
                BetaResponseCurrentTimeReminder.Agent.builder().agentName("agent_name").build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseCurrentTimeReminder =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseCurrentTimeReminder),
                jacksonTypeRef<BetaResponseCurrentTimeReminder>(),
            )

        assertThat(roundtrippedBetaResponseCurrentTimeReminder)
            .isEqualTo(betaResponseCurrentTimeReminder)
    }
}
