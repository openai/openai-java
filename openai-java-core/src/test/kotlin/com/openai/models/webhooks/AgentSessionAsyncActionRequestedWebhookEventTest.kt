// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentSessionAsyncActionRequestedWebhookEventTest {

    @Test
    fun createAndRoundtrip() {
        val agentSessionAsyncActionRequestedWebhookEvent =
            AgentSessionAsyncActionRequestedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionAsyncActionRequestedWebhookEvent.Data.builder()
                        .id("id")
                        .requestedAction(
                            AgentSessionAsyncActionRequestedWebhookEvent.Data.RequestedAction
                                .builder()
                                .callId("call_id")
                                .turnId("turn_id")
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(agentSessionAsyncActionRequestedWebhookEvent.id()).contains("id")
        assertThat(agentSessionAsyncActionRequestedWebhookEvent.createdAt()).contains(0L)
        assertThat(agentSessionAsyncActionRequestedWebhookEvent.data())
            .contains(
                AgentSessionAsyncActionRequestedWebhookEvent.Data.builder()
                    .id("id")
                    .requestedAction(
                        AgentSessionAsyncActionRequestedWebhookEvent.Data.RequestedAction.builder()
                            .callId("call_id")
                            .turnId("turn_id")
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedAgentSessionAsyncActionRequestedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentSessionAsyncActionRequestedWebhookEvent),
                jacksonTypeRef<AgentSessionAsyncActionRequestedWebhookEvent>(),
            )

        assertThat(roundtrippedAgentSessionAsyncActionRequestedWebhookEvent)
            .isEqualTo(agentSessionAsyncActionRequestedWebhookEvent)
    }
}
