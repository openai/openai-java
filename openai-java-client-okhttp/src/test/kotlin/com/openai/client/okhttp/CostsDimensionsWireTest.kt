package com.openai.client.okhttp

import com.openai.models.admin.organization.usage.UsageCostsParams
import com.openai.models.admin.organization.usage.UsageCostsResponse
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostsDimensionsWireTest {
    @Test
    fun decodesDimensionsAndPreservesNullAndOmission() {
        MockWebServer().use { server ->
            server.enqueue(
                MockResponse()
                    .setHeader("Content-Type", "application/json")
                    .setBody(
                        """
                        {
                          "object": "page",
                          "data": [
                            {
                              "object": "bucket",
                              "start_time": 1795651200,
                              "end_time": 1795737600,
                              "results": [
                                {
                                  "object": "organization.costs.result",
                                  "amount": {"value": 0.17, "currency": "usd"},
                                  "model": "distinct-billed-model",
                                  "model_family": "example-family",
                                  "token_type": "input_cache_write_30m"
                                },
                                {
                                  "object": "organization.costs.result",
                                  "model": null,
                                  "model_family": null,
                                  "token_type": null
                                },
                                {"object": "organization.costs.result"}
                              ]
                            }
                          ],
                          "has_more": false,
                          "next_page": null
                        }
                        """
                            .trimIndent()
                    )
            )
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/v1").toString())
                    .adminApiKey("test-admin-key")
                    .build()
            try {
                val params =
                    UsageCostsParams.builder()
                        .startTime(1795651200L)
                        .apiSource(UsageCostsParams.ApiSource.AGENTS_API)
                        .build()
                val page: UsageCostsResponse = client.admin().organization().usage().costs(params)
                val (populated, explicitNull, omitted) =
                    page.dataOrThrow().single().resultsOrThrow().map { it.asOrganizationCosts() }
                assertThat(populated.modelFamily()).contains("example-family")
                assertThat(explicitNull._modelFamily().isNull()).isTrue()
                assertThat(omitted._modelFamily().isMissing()).isTrue()
                assertThat(populated.model()).contains("distinct-billed-model")
                assertThat(populated.tokenType()).contains("input_cache_write_30m")
                assertThat(explicitNull._model().isNull()).isTrue()
                assertThat(explicitNull._tokenType().isNull()).isTrue()
                assertThat(omitted._model().isMissing()).isTrue()
                assertThat(omitted._tokenType().isMissing()).isTrue()
                val url = checkNotNull(server.takeRequest().requestUrl)
                assertThat(url.queryParameter("api_source")).isEqualTo("agents_api")
                assertThat(url.encodedPath).isEqualTo("/v1/organization/costs")
                assertThat(url.queryParameter("start_time")).isEqualTo("1795651200")
            } finally {
                client.close()
            }
        }
    }
}
