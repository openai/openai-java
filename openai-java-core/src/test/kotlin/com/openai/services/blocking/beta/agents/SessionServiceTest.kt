// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.core.JsonValue
import com.openai.models.beta.agents.AgentReasoningParam
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentSessionInputParam
import com.openai.models.beta.agents.AgentTextParam
import com.openai.models.beta.agents.AgentToolParam
import com.openai.models.beta.agents.MultiAgentConfigParam
import com.openai.models.beta.agents.sessions.SessionCreateParams
import com.openai.models.beta.agents.sessions.SessionUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SessionServiceTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val sessionService = client.beta().agents().sessions()

        val agentSession =
            sessionService.create(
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
            )

        agentSession.validate()
    }

    // Streaming assertions and lifecycle remain in SDK-owned suite
    // com.openai.services.blocking.beta.agents.AgentSessionStreamingRegressionTest.
    // The callable reference is checked at compile time and never invoked here.
    private fun createStreamingContractCases() =
        listOf(
            com.openai.services.blocking.beta.agents.AgentSessionStreamingRegressionTest::
                createStreaming
        )

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val sessionService = client.beta().agents().sessions()

        val agentSession = sessionService.retrieve("session_id")

        agentSession.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val sessionService = client.beta().agents().sessions()

        val agentSession =
            sessionService.update(
                SessionUpdateParams.builder()
                    .sessionId("session_id")
                    .accessPrograms(
                        SessionUpdateParams.AccessPrograms.builder()
                            .cyber(SessionUpdateParams.AccessPrograms.Cyber.STANDARD)
                            .build()
                    )
                    .agent(
                        SessionUpdateParams.Agent.builder()
                            .model("model")
                            .reasoning(
                                SessionUpdateParams.Agent.Reasoning.builder()
                                    .effort(SessionUpdateParams.Agent.Reasoning.Effort.NONE)
                                    .build()
                            )
                            .serviceTier(SessionUpdateParams.Agent.ServiceTier.AUTO)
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
                    .expiresAfter(AgentSessionExpirationParam.builder().minutes(1L).build())
                    .metadata(
                        SessionUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .promptCacheOptions(
                        SessionUpdateParams.PromptCacheOptions.builder()
                            .ttl(SessionUpdateParams.PromptCacheOptions.Ttl._30M)
                            .build()
                    )
                    .review(SessionUpdateParams.Review.NONE)
                    .spendControl(SessionUpdateParams.SpendControl.builder().limit(1L).build())
                    .addVaultId("string")
                    .build()
            )

        agentSession.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val sessionService = client.beta().agents().sessions()

        val page = sessionService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val sessionService = client.beta().agents().sessions()

        val agentSessionDeleted = sessionService.delete("session_id")

        agentSessionDeleted.validate()
    }
}
