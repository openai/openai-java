// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseFunctionWebSearchTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseFunctionWebSearch =
            BetaResponseFunctionWebSearch.builder()
                .id("id")
                .status(BetaResponseFunctionWebSearch.Status.IN_PROGRESS)
                .action(
                    BetaResponseFunctionWebSearch.Action.Search.builder()
                        .addQuery("string")
                        .query("query")
                        .addSource(
                            BetaResponseFunctionWebSearch.Action.Search.Source.builder()
                                .url("https://example.com")
                                .build()
                        )
                        .build()
                )
                .agent(
                    BetaResponseFunctionWebSearch.Agent.builder().agentName("agent_name").build()
                )
                .addResult(
                    BetaResponseFunctionWebSearch.Result.TextResult.builder()
                        .snippet("snippet")
                        .title("title")
                        .url("https://example.com")
                        .build()
                )
                .build()

        assertThat(betaResponseFunctionWebSearch.id()).contains("id")
        assertThat(betaResponseFunctionWebSearch.status())
            .contains(BetaResponseFunctionWebSearch.Status.IN_PROGRESS)
        assertThat(betaResponseFunctionWebSearch.action())
            .contains(
                BetaResponseFunctionWebSearch.Action.ofSearch(
                    BetaResponseFunctionWebSearch.Action.Search.builder()
                        .addQuery("string")
                        .query("query")
                        .addSource(
                            BetaResponseFunctionWebSearch.Action.Search.Source.builder()
                                .url("https://example.com")
                                .build()
                        )
                        .build()
                )
            )
        assertThat(betaResponseFunctionWebSearch.agent())
            .contains(BetaResponseFunctionWebSearch.Agent.builder().agentName("agent_name").build())
        assertThat(betaResponseFunctionWebSearch.results().getOrNull())
            .containsExactly(
                BetaResponseFunctionWebSearch.Result.ofText(
                    BetaResponseFunctionWebSearch.Result.TextResult.builder()
                        .snippet("snippet")
                        .title("title")
                        .url("https://example.com")
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseFunctionWebSearch =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseFunctionWebSearch),
                jacksonTypeRef<BetaResponseFunctionWebSearch>(),
            )

        assertThat(roundtrippedBetaResponseFunctionWebSearch)
            .isEqualTo(betaResponseFunctionWebSearch)
    }
}
