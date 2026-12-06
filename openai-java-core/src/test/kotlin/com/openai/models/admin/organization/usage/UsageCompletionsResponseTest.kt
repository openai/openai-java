// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.usage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageCompletionsResponseTest {

    @Test
    fun createAndRoundtrip() {
        val usageCompletionsResponse =
            UsageCompletionsResponse.builder()
                .addData(
                    UsageCompletionsResponse.Data.builder()
                        .endTime(0L)
                        .addResult(
                            UsageCompletionsResponse.Data.Result.OrganizationUsageCompletionsResult
                                .builder()
                                .inputTokens(0L)
                                .numModelRequests(0L)
                                .outputTokens(0L)
                                .apiKeyId("api_key_id")
                                .apiSource(
                                    UsageCompletionsResponse.Data.Result
                                        .OrganizationUsageCompletionsResult
                                        .ApiSource
                                        .AGENTS_API
                                )
                                .batch(true)
                                .completionWindow(
                                    UsageCompletionsResponse.Data.Result
                                        .OrganizationUsageCompletionsResult
                                        .CompletionWindow
                                        ._2H
                                )
                                .inputAudioTokens(0L)
                                .inputCacheWrite12hTokens(0L)
                                .inputCacheWrite30mTokens(0L)
                                .inputCacheWriteTokens(0L)
                                .inputCachedAudioTokens(0L)
                                .inputCachedImageTokens(0L)
                                .inputCachedTextTokens(0L)
                                .inputCachedTokens(0L)
                                .inputImageTokens(0L)
                                .inputTextTokens(0L)
                                .inputUncachedTokens(0L)
                                .model("model")
                                .outputAudioTokens(0L)
                                .outputImageTokens(0L)
                                .outputTextTokens(0L)
                                .projectId("project_id")
                                .serviceTier("service_tier")
                                .userId("user_id")
                                .build()
                        )
                        .startTime(0L)
                        .build()
                )
                .hasMore(true)
                .nextPage("next_page")
                .build()

        assertThat(usageCompletionsResponse.data().getOrNull())
            .containsExactly(
                UsageCompletionsResponse.Data.builder()
                    .endTime(0L)
                    .addResult(
                        UsageCompletionsResponse.Data.Result.OrganizationUsageCompletionsResult
                            .builder()
                            .inputTokens(0L)
                            .numModelRequests(0L)
                            .outputTokens(0L)
                            .apiKeyId("api_key_id")
                            .apiSource(
                                UsageCompletionsResponse.Data.Result
                                    .OrganizationUsageCompletionsResult
                                    .ApiSource
                                    .AGENTS_API
                            )
                            .batch(true)
                            .completionWindow(
                                UsageCompletionsResponse.Data.Result
                                    .OrganizationUsageCompletionsResult
                                    .CompletionWindow
                                    ._2H
                            )
                            .inputAudioTokens(0L)
                            .inputCacheWrite12hTokens(0L)
                            .inputCacheWrite30mTokens(0L)
                            .inputCacheWriteTokens(0L)
                            .inputCachedAudioTokens(0L)
                            .inputCachedImageTokens(0L)
                            .inputCachedTextTokens(0L)
                            .inputCachedTokens(0L)
                            .inputImageTokens(0L)
                            .inputTextTokens(0L)
                            .inputUncachedTokens(0L)
                            .model("model")
                            .outputAudioTokens(0L)
                            .outputImageTokens(0L)
                            .outputTextTokens(0L)
                            .projectId("project_id")
                            .serviceTier("service_tier")
                            .userId("user_id")
                            .build()
                    )
                    .startTime(0L)
                    .build()
            )
        assertThat(usageCompletionsResponse.hasMore()).contains(true)
        assertThat(usageCompletionsResponse.nextPage()).contains("next_page")

        val jsonMapper = jsonMapper()

        val roundtrippedUsageCompletionsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(usageCompletionsResponse),
                jacksonTypeRef<UsageCompletionsResponse>(),
            )

        assertThat(roundtrippedUsageCompletionsResponse).isEqualTo(usageCompletionsResponse)
    }
}
