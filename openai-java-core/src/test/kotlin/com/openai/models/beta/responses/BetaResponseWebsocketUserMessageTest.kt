// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseWebsocketUserMessageTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseWebsocketUserMessage =
            BetaResponseWebsocketUserMessage.builder()
                .content("string")
                .role(BetaResponseWebsocketUserMessage.Role.USER)
                .agent(
                    BetaResponseWebsocketUserMessage.Agent.builder().agentName("agent_name").build()
                )
                .status(BetaResponseWebsocketUserMessage.Status.IN_PROGRESS)
                .type(BetaResponseWebsocketUserMessage.Type.MESSAGE)
                .build()

        assertThat(betaResponseWebsocketUserMessage.content())
            .contains(BetaResponseWebsocketUserMessage.Content.ofString("string"))
        assertThat(betaResponseWebsocketUserMessage.role())
            .contains(BetaResponseWebsocketUserMessage.Role.USER)
        assertThat(betaResponseWebsocketUserMessage.agent())
            .contains(
                BetaResponseWebsocketUserMessage.Agent.builder().agentName("agent_name").build()
            )
        assertThat(betaResponseWebsocketUserMessage.status())
            .contains(BetaResponseWebsocketUserMessage.Status.IN_PROGRESS)
        assertThat(betaResponseWebsocketUserMessage.type()).contains(JsonValue.from("message"))

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseWebsocketUserMessage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseWebsocketUserMessage),
                jacksonTypeRef<BetaResponseWebsocketUserMessage>(),
            )

        assertThat(roundtrippedBetaResponseWebsocketUserMessage)
            .isEqualTo(betaResponseWebsocketUserMessage)
    }
}
