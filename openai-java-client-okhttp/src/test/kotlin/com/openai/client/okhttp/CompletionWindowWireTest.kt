package com.openai.client.okhttp

import com.openai.client.OpenAIClient
import com.openai.models.admin.organization.usage.UsageCompletionsParams
import com.openai.models.admin.organization.usage.UsageCostsParams
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CompletionWindowWireTest {
    private val windows = listOf("2h", "8h", "unlabeled")

    @Test
    fun costsPreserveDimensionsAndFiltersAcrossPages() = withClient { client, server ->
        val results =
            windows
                .mapIndexed { index, window ->
                    """{"object":"organization.costs.result","completion_window":"$window",
                "amount":{"value":${index + 1}.0,"currency":"usd"},
                "model":"billed-model","token_type":"input_cache_write_30m",
                "line_item":"batch inference, input","project_id":"project-test",
                "quantity":2.0,"quantity_unit":"tokens"}"""
                }
                .joinToString(",")
        server.enqueue(page(results, "next-page"))
        server.enqueue(page(""))
        val params =
            UsageCostsParams.builder()
                .startTime(1795651200L)
                .endTime(1795737600L)
                .projectIds(listOf("project-test"))
                .groupBy(
                    listOf(
                        UsageCostsParams.GroupBy.COMPLETION_WINDOW,
                        UsageCostsParams.GroupBy.PROJECT_ID,
                        UsageCostsParams.GroupBy.LINE_ITEM,
                    )
                )
                .lineItems(listOf("batch inference, input", "batch inference output"))
                .build()
        val usage = client.admin().organization().usage()
        val first = usage.costs(params)
        val costs = first.dataOrThrow().single().resultsOrThrow().map { it.asOrganizationCosts() }
        assertThat(costs.map { it.completionWindow().get().validate().asString() })
            .containsExactlyElementsOf(windows)
        assertThat(costs.first().model()).contains("billed-model")
        assertThat(costs.first().tokenType()).contains("input_cache_write_30m")
        assertThat(costs.first().lineItem()).contains("batch inference, input")
        assertThat(costs.first().projectId()).contains("project-test")
        assertThat(costs.first().quantity()).contains(2.0)
        assertThat(costs.first().quantityUnit().get().asString()).isEqualTo("tokens")
        assertThat(costs.sumOf { it.amount().get().value().get() }).isEqualTo(6.0)
        assertThat(first.hasMoreOrThrow()).isTrue()
        assertThat(first.nextPage()).contains("next-page")
        val second = usage.costs(params.toBuilder().page(first.nextPage().get()).build())
        assertThat(second.hasMoreOrThrow()).isFalse()
        assertThat(second.dataOrThrow().single().resultsOrThrow()).isEmpty()
        assertPageRequests(
            server,
            "/v1/organization/costs",
            listOf("completion_window", "project_id", "line_item"),
            listOf("batch inference, input", "batch inference output"),
        )
    }

    @Test
    fun completionsPreserveUsageAndGroupingAcrossPages() = withClient { client, server ->
        val results =
            windows
                .mapIndexed { index, window ->
                    """{"object":"organization.usage.completions.result","completion_window":"$window",
                "input_tokens":${100 + index},"output_tokens":${20 + index},
                "num_model_requests":${index + 1},"model":"usage-model"}"""
                }
                .joinToString(",")
        server.enqueue(page(results, "next-page"))
        server.enqueue(page(""))
        val params =
            UsageCompletionsParams.builder()
                .startTime(1795651200L)
                .endTime(1795737600L)
                .projectIds(listOf("project-test"))
                .groupBy(
                    listOf(
                        UsageCompletionsParams.GroupBy.COMPLETION_WINDOW,
                        UsageCompletionsParams.GroupBy.MODEL,
                        UsageCompletionsParams.GroupBy.PROJECT_ID,
                    )
                )
                .build()
        val usage = client.admin().organization().usage()
        val first = usage.completions(params)
        val completions =
            first.dataOrThrow().single().resultsOrThrow().map {
                it.asOrganizationUsageCompletions()
            }
        assertThat(completions.map { it.completionWindow().get().validate().asString() })
            .containsExactlyElementsOf(windows)
        assertThat(completions.sumOf { it.inputTokensOrThrow() }).isEqualTo(303L)
        assertThat(completions.sumOf { it.outputTokensOrThrow() }).isEqualTo(63L)
        assertThat(completions.sumOf { it.numModelRequestsOrThrow() }).isEqualTo(6L)
        assertThat(completions.first().model()).contains("usage-model")
        assertThat(first.hasMoreOrThrow()).isTrue()
        assertThat(first.nextPage()).contains("next-page")
        val second = usage.completions(params.toBuilder().page(first.nextPage().get()).build())
        assertThat(second.hasMoreOrThrow()).isFalse()
        assertThat(second.dataOrThrow().single().resultsOrThrow()).isEmpty()
        assertPageRequests(
            server,
            "/v1/organization/usage/completions",
            listOf("completion_window", "model", "project_id"),
        )
    }

    @Test
    fun ungroupedResponsesDistinguishNullFromOmission() = withClient { client, server ->
        server.enqueue(
            page(
                """
                {"object":"organization.costs.result","completion_window":null},
                {"object":"organization.costs.result"}
                """
                    .trimIndent()
            )
        )
        server.enqueue(
            page(
                """
                {"object":"organization.usage.completions.result","completion_window":null,
                 "input_tokens":0,"output_tokens":0,"num_model_requests":0},
                {"object":"organization.usage.completions.result",
                 "input_tokens":0,"output_tokens":0,"num_model_requests":0}
                """
                    .trimIndent()
            )
        )
        val usage = client.admin().organization().usage()
        val costs =
            usage
                .costs(UsageCostsParams.builder().startTime(1795651200L).build())
                .dataOrThrow()
                .single()
                .resultsOrThrow()
                .map { it.asOrganizationCosts() }
        assertThat(costs.map { it.completionWindow() }).allSatisfy { assertThat(it).isEmpty() }
        assertThat(costs[0]._completionWindow().isNull()).isTrue()
        assertThat(costs[1]._completionWindow().isMissing()).isTrue()
        val completions =
            usage
                .completions(UsageCompletionsParams.builder().startTime(1795651200L).build())
                .dataOrThrow()
                .single()
                .resultsOrThrow()
                .map { it.asOrganizationUsageCompletions() }
        assertThat(completions.map { it.completionWindow() }).allSatisfy {
            assertThat(it).isEmpty()
        }
        assertThat(completions[0]._completionWindow().isNull()).isTrue()
        assertThat(completions[1]._completionWindow().isMissing()).isTrue()
        repeat(2) {
            val url = checkNotNull(server.takeRequest().requestUrl)
            assertThat(url.queryParameterValues("group_by[]")).isEmpty()
            assertThat(url.queryParameter("completion_window")).isNull()
        }
    }

    private fun assertPageRequests(
        server: MockWebServer,
        path: String,
        groups: List<String>,
        lineItems: List<String> = emptyList(),
    ) {
        repeat(2) { index ->
            val url = checkNotNull(server.takeRequest().requestUrl)
            assertThat(url.encodedPath).isEqualTo(path)
            assertThat(url.queryParameter("start_time")).isEqualTo("1795651200")
            assertThat(url.queryParameter("end_time")).isEqualTo("1795737600")
            assertThat(url.queryParameterValues("project_ids[]")).containsExactly("project-test")
            assertThat(url.queryParameterValues("group_by[]")).containsExactlyElementsOf(groups)
            assertThat(url.queryParameterValues("line_items[]"))
                .containsExactlyElementsOf(lineItems)
            assertThat(url.queryParameter("page")).isEqualTo(if (index == 0) null else "next-page")
            assertThat(url.queryParameter("completion_window")).isNull()
        }
    }

    private fun withClient(test: (OpenAIClient, MockWebServer) -> Unit) {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/v1/").toString())
                    .adminApiKey("test-admin-key")
                    .maxRetries(0)
                    .build()
            try {
                test(client, server)
            } finally {
                client.close()
            }
        }
    }

    private fun page(results: String, cursor: String? = null) =
        MockResponse()
            .setHeader("Content-Type", "application/json")
            .setBody(
                """
            {"object":"page","data":[{"object":"bucket","start_time":1795651200,
             "end_time":1795737600,"results":[$results]}],"has_more":${cursor != null},
             "next_page":${cursor?.let { "\"$it\"" } ?: "null"}}
        """
                    .trimIndent()
            )
}
