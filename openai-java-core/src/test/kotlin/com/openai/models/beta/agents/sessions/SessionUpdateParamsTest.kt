// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions

import com.openai.core.JsonValue
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentToolParam
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionUpdateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params = SessionUpdateParams.builder().sessionId("session_id").build()

        assertThat(params._pathParam(0)).isEqualTo("session_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.accessPrograms())
            .contains(
                SessionUpdateParams.AccessPrograms.builder()
                    .cyber(SessionUpdateParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(body.agent())
            .contains(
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
        assertThat(body.expiresAfter())
            .contains(AgentSessionExpirationParam.builder().minutes(1L).build())
        assertThat(body.metadata())
            .contains(
                SessionUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.promptCacheOptions())
            .contains(
                SessionUpdateParams.PromptCacheOptions.builder()
                    .ttl(SessionUpdateParams.PromptCacheOptions.Ttl._30M)
                    .build()
            )
        assertThat(body.review()).contains(SessionUpdateParams.Review.NONE)
        assertThat(body.spendControl())
            .contains(SessionUpdateParams.SpendControl.builder().limit(1L).build())
        assertThat(body.vaultIds().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SessionUpdateParams.builder().sessionId("session_id").build()

        val body = params._body()
    }
}
