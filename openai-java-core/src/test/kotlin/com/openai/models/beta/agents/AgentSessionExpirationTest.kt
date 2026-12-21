// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentSessionExpirationTest {

    @Test
    fun createAndRoundtrip() {
        val agentSessionExpiration = AgentSessionExpiration.builder().minutes(1L).build()

        assertThat(agentSessionExpiration.minutes()).contains(1L)

        val jsonMapper = jsonMapper()

        val roundtrippedAgentSessionExpiration =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentSessionExpiration),
                jacksonTypeRef<AgentSessionExpiration>(),
            )

        assertThat(roundtrippedAgentSessionExpiration).isEqualTo(agentSessionExpiration)
    }
}
