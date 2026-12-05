// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HistoryStoreListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val historyStoreListPageResponse =
            HistoryStoreListPageResponse.builder()
                .addData(
                    HistoryStore.builder()
                        .id("id")
                        .createdAt(0L)
                        .metadata(
                            HistoryStore.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .name("name")
                        .build()
                )
                .hasMore(true)
                .next("next")
                .build()

        assertThat(historyStoreListPageResponse.data())
            .containsExactly(
                HistoryStore.builder()
                    .id("id")
                    .createdAt(0L)
                    .metadata(
                        HistoryStore.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )
        assertThat(historyStoreListPageResponse.hasMore()).isEqualTo(true)
        assertThat(historyStoreListPageResponse.next()).contains("next")

        val jsonMapper = jsonMapper()

        val roundtrippedHistoryStoreListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(historyStoreListPageResponse),
                jacksonTypeRef<HistoryStoreListPageResponse>(),
            )

        assertThat(roundtrippedHistoryStoreListPageResponse).isEqualTo(historyStoreListPageResponse)
    }
}
