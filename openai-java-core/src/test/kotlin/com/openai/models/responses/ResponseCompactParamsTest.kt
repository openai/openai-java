// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.openai.core.JsonValue
import com.openai.models.Reasoning
import com.openai.models.ReasoningEffort
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseCompactParamsTest {

    @Test
    fun create() {
        ResponseCompactParams.builder()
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
                Reasoning.builder()
                    .context(Reasoning.Context.AUTO)
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        Reasoning.Experimental.builder()
                            .persistent(
                                Reasoning.Experimental.Persistent.builder()
                                    .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                    .mode(Reasoning.Mode.STANDARD)
                    .summary(Reasoning.Summary.AUTO)
                    .build()
            )
            .safetyIdentifier("safety_identifier")
            .serviceTier(ResponseCompactParams.ServiceTier.AUTO)
            .addTool(
                FunctionTool.builder()
                    .name("name")
                    .parameters(
                        FunctionTool.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .outputSchema(
                        FunctionTool.OutputSchema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ResponseCompactParams.builder()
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
                    Reasoning.builder()
                        .context(Reasoning.Context.AUTO)
                        .effort(ReasoningEffort.NONE)
                        .experimental(
                            Reasoning.Experimental.builder()
                                .persistent(
                                    Reasoning.Experimental.Persistent.builder()
                                        .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                        .build()
                                )
                                .build()
                        )
                        .generateSummary(Reasoning.GenerateSummary.AUTO)
                        .mode(Reasoning.Mode.STANDARD)
                        .summary(Reasoning.Summary.AUTO)
                        .build()
                )
                .safetyIdentifier("safety_identifier")
                .serviceTier(ResponseCompactParams.ServiceTier.AUTO)
                .addTool(
                    FunctionTool.builder()
                        .name("name")
                        .parameters(
                            FunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            FunctionTool.OutputSchema.builder()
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
                Reasoning.builder()
                    .context(Reasoning.Context.AUTO)
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        Reasoning.Experimental.builder()
                            .persistent(
                                Reasoning.Experimental.Persistent.builder()
                                    .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                    .mode(Reasoning.Mode.STANDARD)
                    .summary(Reasoning.Summary.AUTO)
                    .build()
            )
        assertThat(body.safetyIdentifier()).contains("safety_identifier")
        assertThat(body.serviceTier()).contains(ResponseCompactParams.ServiceTier.AUTO)
        assertThat(body.tools().getOrNull())
            .containsExactly(
                Tool.ofFunction(
                    FunctionTool.builder()
                        .name("name")
                        .parameters(
                            FunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            FunctionTool.OutputSchema.builder()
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
