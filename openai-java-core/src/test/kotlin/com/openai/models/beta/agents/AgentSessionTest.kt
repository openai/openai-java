// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentSessionTest {

    @Test
    fun createAndRoundtrip() {
        val agentSession =
            AgentSession.builder()
                .id("id")
                .agent(
                    AgentSession.Agent.builder()
                        .id("id")
                        .instructions("instructions")
                        .model("model")
                        .multiAgent(
                            MultiAgentConfig.builder()
                                .enabled(true)
                                .maxConcurrentSubagents(1L)
                                .build()
                        )
                        .name("name")
                        .reasoning(
                            AgentReasoning.builder()
                                .effort(AgentReasoning.Effort.NONE)
                                .summary(AgentReasoning.Summary.CONCISE)
                                .build()
                        )
                        .serviceTier(AgentSession.Agent.ServiceTier.AUTO)
                        .text(
                            AgentText.builder()
                                .formatText()
                                .verbosity(AgentText.Verbosity.LOW)
                                .build()
                        )
                        .addTool(
                            AgentTool.Function.builder()
                                .deferLoading(true)
                                .description("description")
                                .name("name")
                                .parameters(
                                    AgentTool.Function.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .async(true)
                                .build()
                        )
                        .compaction(AgentSession.Agent.Compaction.builder().async(true).build())
                        .experimental(
                            AgentSession.Agent.Experimental.builder().timeAwareness(true).build()
                        )
                        .build()
                )
                .createdAt(0L)
                .environmentNone()
                .error("error")
                .lastActiveAt(0L)
                .metadata(
                    AgentSession.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addRequiredAction(
                    AgentSession.RequiredAction.McpApprovalRequest.builder()
                        .request(
                            AgentSession.RequiredAction.McpApprovalRequest.Request.builder()
                                .arguments(JsonValue.from(mapOf<String, Any>()))
                                .message("message")
                                .name("name")
                                .serverLabel("server_label")
                                .build()
                        )
                        .requestId("request_id")
                        .turnId("turn_id")
                        .build()
                )
                .spendControl(AgentSession.SpendControl.builder().consumed(0L).limit(1L).build())
                .status(AgentSession.Status.IDLE)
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
                .addVaultId("string")
                .accessPrograms(
                    AgentSession.AccessPrograms.builder()
                        .cyber(AgentSession.AccessPrograms.Cyber.STANDARD)
                        .build()
                )
                .expiresAfter(AgentSessionExpiration.builder().minutes(1L).build())
                .outcome(
                    AgentSession.Outcome.builder()
                        .id("id")
                        .input("string")
                        .maxIterations(0L)
                        .model("model")
                        .remainingIterations(0L)
                        .build()
                )
                .promptCacheOptions(
                    AgentSession.PromptCacheOptions.builder()
                        .ttl(AgentSession.PromptCacheOptions.Ttl._30M)
                        .build()
                )
                .review(AgentSession.Review.NONE)
                .build()

        assertThat(agentSession.id()).contains("id")
        assertThat(agentSession.agent())
            .contains(
                AgentSession.Agent.builder()
                    .id("id")
                    .instructions("instructions")
                    .model("model")
                    .multiAgent(
                        MultiAgentConfig.builder().enabled(true).maxConcurrentSubagents(1L).build()
                    )
                    .name("name")
                    .reasoning(
                        AgentReasoning.builder()
                            .effort(AgentReasoning.Effort.NONE)
                            .summary(AgentReasoning.Summary.CONCISE)
                            .build()
                    )
                    .serviceTier(AgentSession.Agent.ServiceTier.AUTO)
                    .text(
                        AgentText.builder().formatText().verbosity(AgentText.Verbosity.LOW).build()
                    )
                    .addTool(
                        AgentTool.Function.builder()
                            .deferLoading(true)
                            .description("description")
                            .name("name")
                            .parameters(
                                AgentTool.Function.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .async(true)
                            .build()
                    )
                    .compaction(AgentSession.Agent.Compaction.builder().async(true).build())
                    .experimental(
                        AgentSession.Agent.Experimental.builder().timeAwareness(true).build()
                    )
                    .build()
            )
        assertThat(agentSession.createdAt()).contains(0L)
        assertThat(agentSession.environment()).contains(Environment.ofNone())
        assertThat(agentSession.error()).contains("error")
        assertThat(agentSession.lastActiveAt()).contains(0L)
        assertThat(agentSession.metadata())
            .contains(
                AgentSession.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(agentSession.requiredActions().getOrNull())
            .containsExactly(
                AgentSession.RequiredAction.ofMcpApprovalRequest(
                    AgentSession.RequiredAction.McpApprovalRequest.builder()
                        .request(
                            AgentSession.RequiredAction.McpApprovalRequest.Request.builder()
                                .arguments(JsonValue.from(mapOf<String, Any>()))
                                .message("message")
                                .name("name")
                                .serverLabel("server_label")
                                .build()
                        )
                        .requestId("request_id")
                        .turnId("turn_id")
                        .build()
                )
            )
        assertThat(agentSession.spendControl())
            .contains(AgentSession.SpendControl.builder().consumed(0L).limit(1L).build())
        assertThat(agentSession.status()).contains(AgentSession.Status.IDLE)
        assertThat(agentSession.usage())
            .contains(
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
        assertThat(agentSession.vaultIds().getOrNull()).containsExactly("string")
        assertThat(agentSession.accessPrograms())
            .contains(
                AgentSession.AccessPrograms.builder()
                    .cyber(AgentSession.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(agentSession.expiresAfter())
            .contains(AgentSessionExpiration.builder().minutes(1L).build())
        assertThat(agentSession.outcome())
            .contains(
                AgentSession.Outcome.builder()
                    .id("id")
                    .input("string")
                    .maxIterations(0L)
                    .model("model")
                    .remainingIterations(0L)
                    .build()
            )
        assertThat(agentSession.promptCacheOptions())
            .contains(
                AgentSession.PromptCacheOptions.builder()
                    .ttl(AgentSession.PromptCacheOptions.Ttl._30M)
                    .build()
            )
        assertThat(agentSession.review()).contains(AgentSession.Review.NONE)

        val jsonMapper = jsonMapper()

        val roundtrippedAgentSession =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentSession),
                jacksonTypeRef<AgentSession>(),
            )

        assertThat(roundtrippedAgentSession).isEqualTo(agentSession)
    }
}
