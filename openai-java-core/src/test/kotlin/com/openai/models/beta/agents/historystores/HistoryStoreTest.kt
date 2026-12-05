// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HistoryStoreTest {

    @Test
    fun createAndRoundtrip() {
        val historyStore =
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

        assertThat(historyStore.id()).isEqualTo("id")
        assertThat(historyStore.createdAt()).isEqualTo(0L)
        assertThat(historyStore.metadata())
            .contains(
                HistoryStore.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(historyStore.name()).contains("name")

        val jsonMapper = jsonMapper()

        val roundtrippedHistoryStore =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(historyStore),
                jacksonTypeRef<HistoryStore>(),
            )

        assertThat(roundtrippedHistoryStore).isEqualTo(historyStore)
    }
}
