// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions

import com.openai.core.JsonValue
import com.openai.models.beta.agents.AgentReasoningParam
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentSessionInputParam
import com.openai.models.beta.agents.AgentTextParam
import com.openai.models.beta.agents.AgentToolParam
import com.openai.models.beta.agents.EnvironmentParam
import com.openai.models.beta.agents.MultiAgentConfigParam
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionCreateParamsTest {

    @Test
    fun create() {
        SessionCreateParams.builder()
            .accessPrograms(
                SessionCreateParams.AccessPrograms.builder()
                    .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
            .agent(
                SessionCreateParams.Agent.builder()
                    .id("id")
                    .compaction(SessionCreateParams.Agent.Compaction.builder().async(true).build())
                    .createdAt(0L)
                    .defaultEnvironmentNone()
                    .experimental(
                        SessionCreateParams.Agent.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .metadata(
                        SessionCreateParams.Agent.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .model("model")
                    .multiAgent(
                        MultiAgentConfigParam.builder()
                            .enabled(true)
                            .maxConcurrentSubagents(1L)
                            .build()
                    )
                    .name("name")
                    .object_(SessionCreateParams.Agent.Object.AGENT)
                    .reasoning(
                        AgentReasoningParam.builder()
                            .effort(AgentReasoningParam.Effort.NONE)
                            .summary(AgentReasoningParam.Summary.CONCISE)
                            .build()
                    )
                    .serviceTier(SessionCreateParams.Agent.ServiceTier.AUTO)
                    .text(
                        AgentTextParam.builder()
                            .formatText()
                            .verbosity(AgentTextParam.Verbosity.LOW)
                            .build()
                    )
                    .addTool(
                        AgentToolParam.Function.builder()
                            .description("description")
                            .name("name")
                            .parameters(
                                AgentToolParam.Function.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .async(true)
                            .deferLoading(true)
                            .build()
                    )
                    .updatedAt(0L)
                    .build()
            )
            .agentId("agent_123")
            .environmentNone()
            .addAgentSessionInputSetOutcomeEvent(
                AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome.builder()
                    .input("string")
                    .maxIterations(0L)
                    .model("model")
                    .build()
            )
            .expiresAfter(AgentSessionExpirationParam.builder().minutes(1L).build())
            .input("Hello")
            .metadata(
                SessionCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .promptCacheOptions(
                SessionCreateParams.PromptCacheOptions.builder()
                    .ttl(SessionCreateParams.PromptCacheOptions.Ttl._30M)
                    .build()
            )
            .review(SessionCreateParams.Review.NONE)
            .spendControl(SessionCreateParams.SpendControl.builder().limit(1L).build())
            .streamOptions(
                SessionCreateParams.StreamOptions.builder().includeObfuscation(true).build()
            )
            .addVaultId("string")
            .build()
    }

    @Test
    fun body() {
        val params =
            SessionCreateParams.builder()
                .accessPrograms(
                    SessionCreateParams.AccessPrograms.builder()
                        .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                        .build()
                )
                .agent(
                    SessionCreateParams.Agent.builder()
                        .id("id")
                        .compaction(
                            SessionCreateParams.Agent.Compaction.builder().async(true).build()
                        )
                        .createdAt(0L)
                        .defaultEnvironmentNone()
                        .experimental(
                            SessionCreateParams.Agent.Experimental.builder()
                                .timeAwareness(true)
                                .build()
                        )
                        .instructions("instructions")
                        .metadata(
                            SessionCreateParams.Agent.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .model("model")
                        .multiAgent(
                            MultiAgentConfigParam.builder()
                                .enabled(true)
                                .maxConcurrentSubagents(1L)
                                .build()
                        )
                        .name("name")
                        .object_(SessionCreateParams.Agent.Object.AGENT)
                        .reasoning(
                            AgentReasoningParam.builder()
                                .effort(AgentReasoningParam.Effort.NONE)
                                .summary(AgentReasoningParam.Summary.CONCISE)
                                .build()
                        )
                        .serviceTier(SessionCreateParams.Agent.ServiceTier.AUTO)
                        .text(
                            AgentTextParam.builder()
                                .formatText()
                                .verbosity(AgentTextParam.Verbosity.LOW)
                                .build()
                        )
                        .addTool(
                            AgentToolParam.Function.builder()
                                .description("description")
                                .name("name")
                                .parameters(
                                    AgentToolParam.Function.Parameters.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .async(true)
                                .deferLoading(true)
                                .build()
                        )
                        .updatedAt(0L)
                        .build()
                )
                .agentId("agent_123")
                .environmentNone()
                .addAgentSessionInputSetOutcomeEvent(
                    AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome.builder()
                        .input("string")
                        .maxIterations(0L)
                        .model("model")
                        .build()
                )
                .expiresAfter(AgentSessionExpirationParam.builder().minutes(1L).build())
                .input("Hello")
                .metadata(
                    SessionCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .promptCacheOptions(
                    SessionCreateParams.PromptCacheOptions.builder()
                        .ttl(SessionCreateParams.PromptCacheOptions.Ttl._30M)
                        .build()
                )
                .review(SessionCreateParams.Review.NONE)
                .spendControl(SessionCreateParams.SpendControl.builder().limit(1L).build())
                .streamOptions(
                    SessionCreateParams.StreamOptions.builder().includeObfuscation(true).build()
                )
                .addVaultId("string")
                .build()

        val body = params._body()

        assertThat(body.accessPrograms())
            .contains(
                SessionCreateParams.AccessPrograms.builder()
                    .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(body.agent())
            .contains(
                SessionCreateParams.Agent.builder()
                    .id("id")
                    .compaction(SessionCreateParams.Agent.Compaction.builder().async(true).build())
                    .createdAt(0L)
                    .defaultEnvironmentNone()
                    .experimental(
                        SessionCreateParams.Agent.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .metadata(
                        SessionCreateParams.Agent.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .model("model")
                    .multiAgent(
                        MultiAgentConfigParam.builder()
                            .enabled(true)
                            .maxConcurrentSubagents(1L)
                            .build()
                    )
                    .name("name")
                    .object_(SessionCreateParams.Agent.Object.AGENT)
                    .reasoning(
                        AgentReasoningParam.builder()
                            .effort(AgentReasoningParam.Effort.NONE)
                            .summary(AgentReasoningParam.Summary.CONCISE)
                            .build()
                    )
                    .serviceTier(SessionCreateParams.Agent.ServiceTier.AUTO)
                    .text(
                        AgentTextParam.builder()
                            .formatText()
                            .verbosity(AgentTextParam.Verbosity.LOW)
                            .build()
                    )
                    .addTool(
                        AgentToolParam.Function.builder()
                            .description("description")
                            .name("name")
                            .parameters(
                                AgentToolParam.Function.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .async(true)
                            .deferLoading(true)
                            .build()
                    )
                    .updatedAt(0L)
                    .build()
            )
        assertThat(body.agentId()).contains("agent_123")
        assertThat(body.environment()).contains(EnvironmentParam.ofNone())
        assertThat(body.events().getOrNull())
            .containsExactly(
                AgentSessionInputParam.ofAgentSessionInputSetOutcome(
                    AgentSessionInputParam.AgentSessionInputSetOutcome.builder()
                        .outcome(
                            AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome.builder()
                                .input("string")
                                .maxIterations(0L)
                                .model("model")
                                .build()
                        )
                        .build()
                )
            )
        assertThat(body.expiresAfter())
            .contains(AgentSessionExpirationParam.builder().minutes(1L).build())
        assertThat(body.input()).contains(SessionCreateParams.Input.ofString("Hello"))
        assertThat(body.metadata())
            .contains(
                SessionCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.promptCacheOptions())
            .contains(
                SessionCreateParams.PromptCacheOptions.builder()
                    .ttl(SessionCreateParams.PromptCacheOptions.Ttl._30M)
                    .build()
            )
        assertThat(body.review()).contains(SessionCreateParams.Review.NONE)
        assertThat(body.spendControl())
            .contains(SessionCreateParams.SpendControl.builder().limit(1L).build())
        assertThat(body.streamOptions())
            .contains(SessionCreateParams.StreamOptions.builder().includeObfuscation(true).build())
        assertThat(body.vaultIds().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SessionCreateParams.builder().build()

        val body = params._body()
    }
}
