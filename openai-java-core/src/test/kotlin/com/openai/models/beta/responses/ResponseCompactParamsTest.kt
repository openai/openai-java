// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.openai.core.JsonValue
import com.openai.core.http.Headers
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseCompactParamsTest {

    @Test
    fun create() {
        ResponseCompactParams.builder()
            .addBeta(ResponseCompactParams.Beta.RESPONSES_MULTI_AGENT_V1)
            .model(ResponseCompactParams.Model.GPT_6_3_ASTRA)
            .image(
                ResponseCompactParams.Image.builder()
                    .contextCompression(ResponseCompactParams.Image.ContextCompression.AUTO)
                    .build()
            )
            .input("string")
            .instructions("instructions")
            .previousResponseId("resp_123")
            .promptCacheKey("prompt_cache_key")
            .promptCacheOptions(
                ResponseCompactParams.PromptCacheOptions.builder()
                    .mode(ResponseCompactParams.PromptCacheOptions.Mode.IMPLICIT)
                    .ttl(ResponseCompactParams.PromptCacheOptions.Ttl._30M)
                    .build()
            )
            .promptCacheRetention(ResponseCompactParams.PromptCacheRetention.IN_MEMORY)
            .reasoning(
                ResponseCompactParams.Reasoning.builder()
                    .context(ResponseCompactParams.Reasoning.Context.AUTO)
                    .effort(ResponseCompactParams.Reasoning.Effort.NONE)
                    .experimental(
                        ResponseCompactParams.Reasoning.Experimental.builder()
                            .persistent(
                                ResponseCompactParams.Reasoning.Experimental.Persistent.builder()
                                    .deadline(
                                        ResponseCompactParams.Reasoning.Experimental.Persistent
                                            .Deadline
                                            ._24H
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(ResponseCompactParams.Reasoning.GenerateSummary.AUTO)
                    .mode(ResponseCompactParams.Reasoning.Mode.STANDARD)
                    .summary(ResponseCompactParams.Reasoning.Summary.AUTO)
                    .build()
            )
            .safetyIdentifier("safety_identifier")
            .serviceTier(ResponseCompactParams.ServiceTier.AUTO)
            .addTool(
                BetaFunctionTool.builder()
                    .name("name")
                    .parameters(
                        BetaFunctionTool.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .addAllowedCaller(BetaFunctionTool.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .outputSchema(
                        BetaFunctionTool.OutputSchema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun headers() {
        val params =
            ResponseCompactParams.builder()
                .addBeta(ResponseCompactParams.Beta.RESPONSES_MULTI_AGENT_V1)
                .model(ResponseCompactParams.Model.GPT_6_3_ASTRA)
                .image(
                    ResponseCompactParams.Image.builder()
                        .contextCompression(ResponseCompactParams.Image.ContextCompression.AUTO)
                        .build()
                )
                .input("string")
                .instructions("instructions")
                .previousResponseId("resp_123")
                .promptCacheKey("prompt_cache_key")
                .promptCacheOptions(
                    ResponseCompactParams.PromptCacheOptions.builder()
                        .mode(ResponseCompactParams.PromptCacheOptions.Mode.IMPLICIT)
                        .ttl(ResponseCompactParams.PromptCacheOptions.Ttl._30M)
                        .build()
                )
                .promptCacheRetention(ResponseCompactParams.PromptCacheRetention.IN_MEMORY)
                .reasoning(
                    ResponseCompactParams.Reasoning.builder()
                        .context(ResponseCompactParams.Reasoning.Context.AUTO)
                        .effort(ResponseCompactParams.Reasoning.Effort.NONE)
                        .experimental(
                            ResponseCompactParams.Reasoning.Experimental.builder()
                                .persistent(
                                    ResponseCompactParams.Reasoning.Experimental.Persistent
                                        .builder()
                                        .deadline(
                                            ResponseCompactParams.Reasoning.Experimental.Persistent
                                                .Deadline
                                                ._24H
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .generateSummary(ResponseCompactParams.Reasoning.GenerateSummary.AUTO)
                        .mode(ResponseCompactParams.Reasoning.Mode.STANDARD)
                        .summary(ResponseCompactParams.Reasoning.Summary.AUTO)
                        .build()
                )
                .safetyIdentifier("safety_identifier")
                .serviceTier(ResponseCompactParams.ServiceTier.AUTO)
                .addTool(
                    BetaFunctionTool.builder()
                        .name("name")
                        .parameters(
                            BetaFunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(BetaFunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            BetaFunctionTool.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(Headers.builder().put("openai-beta", "responses_multi_agent=v1").build())
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            ResponseCompactParams.builder().model(ResponseCompactParams.Model.GPT_6_3_ASTRA).build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            ResponseCompactParams.builder()
                .addBeta(ResponseCompactParams.Beta.RESPONSES_MULTI_AGENT_V1)
                .model(ResponseCompactParams.Model.GPT_6_3_ASTRA)
                .image(
                    ResponseCompactParams.Image.builder()
                        .contextCompression(ResponseCompactParams.Image.ContextCompression.AUTO)
                        .build()
                )
                .input("string")
                .instructions("instructions")
                .previousResponseId("resp_123")
                .promptCacheKey("prompt_cache_key")
                .promptCacheOptions(
                    ResponseCompactParams.PromptCacheOptions.builder()
                        .mode(ResponseCompactParams.PromptCacheOptions.Mode.IMPLICIT)
                        .ttl(ResponseCompactParams.PromptCacheOptions.Ttl._30M)
                        .build()
                )
                .promptCacheRetention(ResponseCompactParams.PromptCacheRetention.IN_MEMORY)
                .reasoning(
                    ResponseCompactParams.Reasoning.builder()
                        .context(ResponseCompactParams.Reasoning.Context.AUTO)
                        .effort(ResponseCompactParams.Reasoning.Effort.NONE)
                        .experimental(
                            ResponseCompactParams.Reasoning.Experimental.builder()
                                .persistent(
                                    ResponseCompactParams.Reasoning.Experimental.Persistent
                                        .builder()
                                        .deadline(
                                            ResponseCompactParams.Reasoning.Experimental.Persistent
                                                .Deadline
                                                ._24H
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .generateSummary(ResponseCompactParams.Reasoning.GenerateSummary.AUTO)
                        .mode(ResponseCompactParams.Reasoning.Mode.STANDARD)
                        .summary(ResponseCompactParams.Reasoning.Summary.AUTO)
                        .build()
                )
                .safetyIdentifier("safety_identifier")
                .serviceTier(ResponseCompactParams.ServiceTier.AUTO)
                .addTool(
                    BetaFunctionTool.builder()
                        .name("name")
                        .parameters(
                            BetaFunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(BetaFunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            BetaFunctionTool.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.model()).contains(ResponseCompactParams.Model.GPT_6_3_ASTRA)
        assertThat(body.image())
            .contains(
                ResponseCompactParams.Image.builder()
                    .contextCompression(ResponseCompactParams.Image.ContextCompression.AUTO)
                    .build()
            )
        assertThat(body.input()).contains(ResponseCompactParams.Input.ofString("string"))
        assertThat(body.instructions()).contains("instructions")
        assertThat(body.previousResponseId()).contains("resp_123")
        assertThat(body.promptCacheKey()).contains("prompt_cache_key")
        assertThat(body.promptCacheOptions())
            .contains(
                ResponseCompactParams.PromptCacheOptions.builder()
                    .mode(ResponseCompactParams.PromptCacheOptions.Mode.IMPLICIT)
                    .ttl(ResponseCompactParams.PromptCacheOptions.Ttl._30M)
                    .build()
            )
        assertThat(body.promptCacheRetention())
            .contains(ResponseCompactParams.PromptCacheRetention.IN_MEMORY)
        assertThat(body.reasoning())
            .contains(
                ResponseCompactParams.Reasoning.builder()
                    .context(ResponseCompactParams.Reasoning.Context.AUTO)
                    .effort(ResponseCompactParams.Reasoning.Effort.NONE)
                    .experimental(
                        ResponseCompactParams.Reasoning.Experimental.builder()
                            .persistent(
                                ResponseCompactParams.Reasoning.Experimental.Persistent.builder()
                                    .deadline(
                                        ResponseCompactParams.Reasoning.Experimental.Persistent
                                            .Deadline
                                            ._24H
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(ResponseCompactParams.Reasoning.GenerateSummary.AUTO)
                    .mode(ResponseCompactParams.Reasoning.Mode.STANDARD)
                    .summary(ResponseCompactParams.Reasoning.Summary.AUTO)
                    .build()
            )
        assertThat(body.safetyIdentifier()).contains("safety_identifier")
        assertThat(body.serviceTier()).contains(ResponseCompactParams.ServiceTier.AUTO)
        assertThat(body.tools().getOrNull())
            .containsExactly(
                BetaTool.ofFunction(
                    BetaFunctionTool.builder()
                        .name("name")
                        .parameters(
                            BetaFunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(BetaFunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            BetaFunctionTool.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ResponseCompactParams.builder().model(ResponseCompactParams.Model.GPT_6_3_ASTRA).build()

        val body = params._body()

        assertThat(body.model()).contains(ResponseCompactParams.Model.GPT_6_3_ASTRA)
    }
}
