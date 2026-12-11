// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.core.JsonValue
import com.openai.models.Reasoning
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import com.openai.models.responses.FunctionTool
import com.openai.models.responses.ResponseCreateParams
import com.openai.models.responses.ResponseIncludable
import com.openai.models.responses.ResponsePrompt
import com.openai.models.responses.ResponseRetrieveParams
import com.openai.models.responses.ResponseTextConfig
import com.openai.models.responses.ToolChoiceOptions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ResponseServiceAsyncStreamingServerContractTest {

    @Test
    fun createStreaming() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val responseServiceAsync = client.responses()

        val responseStreamResponse =
            responseServiceAsync.createStreaming(
                ResponseCreateParams.builder()
                    .accessPrograms(
                        ResponseCreateParams.AccessPrograms.builder()
                            .cyber(ResponseCreateParams.AccessPrograms.Cyber.STANDARD)
                            .build()
                    )
                    .background(true)
                    .backgroundOptions(
                        ResponseCreateParams.BackgroundOptions.builder()
                            .completionWindow(
                                ResponseCreateParams.BackgroundOptions.CompletionWindow.SOONEST
                            )
                            .continuationId("continuation_id")
                            .build()
                    )
                    .addContextManagement(
                        ResponseCreateParams.ContextManagement.builder()
                            .type("type")
                            .compactThreshold(1000L)
                            .build()
                    )
                    .conversation("string")
                    .image(
                        ResponseCreateParams.Image.builder()
                            .contextCompression(ResponseCreateParams.Image.ContextCompression.AUTO)
                            .build()
                    )
                    .addInclude(ResponseIncludable.FILE_SEARCH_CALL_RESULTS)
                    .input("Write a one-sentence bedtime story about a unicorn.")
                    .instructions("instructions")
                    .maxOutputTokens(16L)
                    .maxToolCalls(0L)
                    .metadata(
                        ResponseCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .model("gpt-6.3-astra")
                    .moderation(
                        ResponseCreateParams.Moderation.builder()
                            .model("model")
                            .policy(
                                ResponseCreateParams.Moderation.Policy.builder()
                                    .input(
                                        ResponseCreateParams.Moderation.Policy.Input.builder()
                                            .mode(
                                                ResponseCreateParams.Moderation.Policy.Input.Mode
                                                    .SCORE
                                            )
                                            .build()
                                    )
                                    .output(
                                        ResponseCreateParams.Moderation.Policy.Output.builder()
                                            .mode(
                                                ResponseCreateParams.Moderation.Policy.Output.Mode
                                                    .SCORE
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .parallelToolCalls(true)
                    .previousResponseId("previous_response_id")
                    .prompt(
                        ResponsePrompt.builder()
                            .id("id")
                            .variables(
                                ResponsePrompt.Variables.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .version("version")
                            .build()
                    )
                    .promptCacheKey("prompt-cache-key-1234")
                    .promptCacheOptions(
                        ResponseCreateParams.PromptCacheOptions.builder()
                            .comparisonResponseId("resp_123")
                            .mode(ResponseCreateParams.PromptCacheOptions.Mode.IMPLICIT)
                            .prewarm(true)
                            .ttl(ResponseCreateParams.PromptCacheOptions.Ttl._30M)
                            .build()
                    )
                    .promptCacheRetention(ResponseCreateParams.PromptCacheRetention.IN_MEMORY)
                    .reasoning(
                        Reasoning.builder()
                            .context(Reasoning.Context.AUTO)
                            .effort(ReasoningEffort.NONE)
                            .experimental(
                                Reasoning.Experimental.builder()
                                    .persistent(
                                        Reasoning.Experimental.Persistent.builder()
                                            .deadline(
                                                Reasoning.Experimental.Persistent.Deadline._24H
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .generateSummary(Reasoning.GenerateSummary.AUTO)
                            .mode(Reasoning.Mode.STANDARD)
                            .summary(Reasoning.Summary.AUTO)
                            .build()
                    )
                    .safetyIdentifier("safety-identifier-1234")
                    .serviceTier(ResponseCreateParams.ServiceTier.AUTO)
                    .storageRouting(
                        ResponseCreateParams.StorageRouting.builder().routingKey("x").build()
                    )
                    .store(true)
                    .streamOptions(
                        ResponseCreateParams.StreamOptions.builder()
                            .includeObfuscation(true)
                            .build()
                    )
                    .temperature(1.0)
                    .text(
                        ResponseTextConfig.builder()
                            .format(ResponseFormatText.builder().build())
                            .verbosity(ResponseTextConfig.Verbosity.LOW)
                            .build()
                    )
                    .toolChoice(ToolChoiceOptions.NONE)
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
                    .topLogprobs(0L)
                    .topP(1.0)
                    .truncation(ResponseCreateParams.Truncation.AUTO)
                    .user("user-1234")
                    .build()
            )

        val received = java.util.concurrent.atomic.AtomicInteger()
        val onCompleteFuture =
            responseStreamResponse
                .subscribe { event ->
                    event.validate()
                    received.incrementAndGet()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
        check(received.get() > 0) { "Expected at least one streaming event" }
    }

    @Test
    fun retrieveStreaming() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val responseServiceAsync = client.responses()

        val responseStreamResponse =
            responseServiceAsync.retrieveStreaming(
                ResponseRetrieveParams.builder()
                    .responseId("resp_677efb5139a88190b512bc3fef8e535d")
                    .addInclude(ResponseIncludable.FILE_SEARCH_CALL_RESULTS)
                    .includeObfuscation(true)
                    .startingAfter(0L)
                    .build()
            )

        val received = java.util.concurrent.atomic.AtomicInteger()
        val onCompleteFuture =
            responseStreamResponse
                .subscribe { event ->
                    event.validate()
                    received.incrementAndGet()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
        check(received.get() > 0) { "Expected at least one streaming event" }
    }
}
