// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.core.JsonValue
import com.openai.models.beta.agents.AgentCreateParams
import com.openai.models.beta.agents.AgentReasoningParam
import com.openai.models.beta.agents.AgentTextParam
import com.openai.models.beta.agents.AgentUpdateParams
import com.openai.models.beta.agents.MultiAgentConfigParam
import com.openai.models.beta.agents.PersistedAgentToolParam
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AgentServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val agentServiceAsync = client.beta().agents()

        val agentFuture =
            agentServiceAsync.create(
                AgentCreateParams.builder()
                    .model("model")
                    .compaction(AgentCreateParams.Compaction.builder().async(true).build())
                    .defaultEnvironmentNone()
                    .experimental(
                        AgentCreateParams.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .metadata(
                        AgentCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .multiAgent(
                        MultiAgentConfigParam.builder()
                            .enabled(true)
                            .maxConcurrentSubagents(1L)
                            .build()
                    )
                    .name("name")
                    .reasoning(
                        AgentReasoningParam.builder()
                            .effort(AgentReasoningParam.Effort.NONE)
                            .summary(AgentReasoningParam.Summary.CONCISE)
                            .build()
                    )
                    .serviceTier(AgentCreateParams.ServiceTier.AUTO)
                    .text(
                        AgentTextParam.builder()
                            .formatText()
                            .verbosity(AgentTextParam.Verbosity.LOW)
                            .build()
                    )
                    .addTool(
                        PersistedAgentToolParam.Function.builder()
                            .description("description")
                            .name("name")
                            .parameters(
                                PersistedAgentToolParam.Function.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .async(true)
                            .deferLoading(true)
                            .build()
                    )
                    .build()
            )

        val agent = agentFuture.get()
        agent.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val agentServiceAsync = client.beta().agents()

        val agentFuture = agentServiceAsync.retrieve("agent_id")

        val agent = agentFuture.get()
        agent.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val agentServiceAsync = client.beta().agents()

        val agentFuture =
            agentServiceAsync.update(
                AgentUpdateParams.builder()
                    .agentId("agent_id")
                    .compaction(AgentUpdateParams.Compaction.builder().async(true).build())
                    .defaultEnvironmentNone()
                    .experimental(
                        AgentUpdateParams.Experimental.builder().timeAwareness(true).build()
                    )
                    .instructions("instructions")
                    .metadata(
                        AgentUpdateParams.Metadata.builder()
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
                    .reasoning(
                        AgentReasoningParam.builder()
                            .effort(AgentReasoningParam.Effort.NONE)
                            .summary(AgentReasoningParam.Summary.CONCISE)
                            .build()
                    )
                    .serviceTier(AgentUpdateParams.ServiceTier.AUTO)
                    .text(
                        AgentTextParam.builder()
                            .formatText()
                            .verbosity(AgentTextParam.Verbosity.LOW)
                            .build()
                    )
                    .addTool(
                        PersistedAgentToolParam.Function.builder()
                            .description("description")
                            .name("name")
                            .parameters(
                                PersistedAgentToolParam.Function.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .async(true)
                            .deferLoading(true)
                            .build()
                    )
                    .build()
            )

        val agent = agentFuture.get()
        agent.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val agentServiceAsync = client.beta().agents()

        val pageFuture = agentServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val agentServiceAsync = client.beta().agents()

        val agentDeletedFuture = agentServiceAsync.delete("agent_id")

        val agentDeleted = agentDeletedFuture.get()
        agentDeleted.validate()
    }
}
