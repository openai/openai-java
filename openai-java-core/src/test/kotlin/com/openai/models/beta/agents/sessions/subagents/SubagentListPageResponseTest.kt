// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.subagents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.beta.agents.Subagent
import com.openai.models.beta.agents.TokenUsage
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SubagentListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val subagentListPageResponse =
            SubagentListPageResponse.builder()
                .addData(
                    Subagent.builder()
                        .id("id")
                        .closedAt(0L)
                        .addOutputTextInstruction("text")
                        .name("name")
                        .object_(Subagent.Object.AGENT_SESSION_SUBAGENT)
                        .openedAt(0L)
                        .parentAgentId("parent_agent_id")
                        .sessionId("session_id")
                        .status(Subagent.Status.ACTIVE)
                        .usage(
                            TokenUsage.builder()
                                .inputTokens(0L)
                                .inputTokensDetails(
                                    TokenUsage.InputTokensDetails.builder().cachedTokens(0L).build()
                                )
                                .outputTokens(0L)
                                .outputTokensDetails(
                                    TokenUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        assertThat(subagentListPageResponse.data().getOrNull())
            .containsExactly(
                Subagent.builder()
                    .id("id")
                    .closedAt(0L)
                    .addOutputTextInstruction("text")
                    .name("name")
                    .object_(Subagent.Object.AGENT_SESSION_SUBAGENT)
                    .openedAt(0L)
                    .parentAgentId("parent_agent_id")
                    .sessionId("session_id")
                    .status(Subagent.Status.ACTIVE)
                    .usage(
                        TokenUsage.builder()
                            .inputTokens(0L)
                            .inputTokensDetails(
                                TokenUsage.InputTokensDetails.builder().cachedTokens(0L).build()
                            )
                            .outputTokens(0L)
                            .outputTokensDetails(
                                TokenUsage.OutputTokensDetails.builder().reasoningTokens(0L).build()
                            )
                            .totalTokens(0L)
                            .build()
                    )
                    .build()
            )
        assertThat(subagentListPageResponse.firstId()).contains("first_id")
        assertThat(subagentListPageResponse.hasMore()).contains(true)
        assertThat(subagentListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedSubagentListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(subagentListPageResponse),
                jacksonTypeRef<SubagentListPageResponse>(),
            )

        assertThat(roundtrippedSubagentListPageResponse).isEqualTo(subagentListPageResponse)
    }
}
