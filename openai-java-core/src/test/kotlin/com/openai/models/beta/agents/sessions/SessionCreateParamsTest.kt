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
            .environmentNone()
            .accessPrograms(
                SessionCreateParams.AccessPrograms.builder()
                    .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
            .agent(
                SessionCreateParams.Agent.builder()
                    .compaction(SessionCreateParams.Agent.Compaction.builder().async(true).build())
                    .experimental(
                        SessionCreateParams.Agent.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .model("model")
                    .multiAgent(
                        MultiAgentConfigParam.builder()
                            .enabled(true)
                            .maxConcurrentSubagents(1L)
                            .build()
                    )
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
                    .build()
            )
            .agentId("agent_id")
            .addAgentSessionInputSetOutcomeEvent(
                AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome.builder()
                    .input("string")
                    .maxIterations(0L)
                    .model("model")
                    .build()
            )
            .expiresAfter(AgentSessionExpirationParam.builder().minutes(1L).build())
            .input("string")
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
                .environmentNone()
                .accessPrograms(
                    SessionCreateParams.AccessPrograms.builder()
                        .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                        .build()
                )
                .agent(
                    SessionCreateParams.Agent.builder()
                        .compaction(
                            SessionCreateParams.Agent.Compaction.builder().async(true).build()
                        )
                        .experimental(
                            SessionCreateParams.Agent.Experimental.builder()
                                .timeAwareness(true)
                                .build()
                        )
                        .instructions("instructions")
                        .model("model")
                        .multiAgent(
                            MultiAgentConfigParam.builder()
                                .enabled(true)
                                .maxConcurrentSubagents(1L)
                                .build()
                        )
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
                        .build()
                )
                .agentId("agent_id")
                .addAgentSessionInputSetOutcomeEvent(
                    AgentSessionInputParam.AgentSessionInputSetOutcome.Outcome.builder()
                        .input("string")
                        .maxIterations(0L)
                        .model("model")
                        .build()
                )
                .expiresAfter(AgentSessionExpirationParam.builder().minutes(1L).build())
                .input("string")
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

        assertThat(body.environmentOrThrow()).isEqualTo(EnvironmentParam.ofNone())
        assertThat(body.accessPrograms())
            .contains(
                SessionCreateParams.AccessPrograms.builder()
                    .cyber(SessionCreateParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(body.agent())
            .contains(
                SessionCreateParams.Agent.builder()
                    .compaction(SessionCreateParams.Agent.Compaction.builder().async(true).build())
                    .experimental(
                        SessionCreateParams.Agent.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .model("model")
                    .multiAgent(
                        MultiAgentConfigParam.builder()
                            .enabled(true)
                            .maxConcurrentSubagents(1L)
                            .build()
                    )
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
                    .build()
            )
        assertThat(body.agentId()).contains("agent_id")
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
        assertThat(body.input()).contains(SessionCreateParams.Input.ofString("string"))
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
        val params = SessionCreateParams.builder().environmentNone().build()

        val body = params._body()

        assertThat(body.environmentOrThrow()).isEqualTo(EnvironmentParam.ofNone())
    }
}
