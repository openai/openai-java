// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemoryStoreListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val memoryStoreListPageResponse =
            MemoryStoreListPageResponse.builder()
                .addData(
                    MemoryStore.builder()
                        .id("id")
                        .createdAt(0L)
                        .metadata(
                            MemoryStore.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .name("name")
                        .build()
                )
                .hasMore(true)
                .next("next")
                .build()

        assertThat(memoryStoreListPageResponse.data())
            .containsExactly(
                MemoryStore.builder()
                    .id("id")
                    .createdAt(0L)
                    .metadata(
                        MemoryStore.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )
        assertThat(memoryStoreListPageResponse.hasMore()).isEqualTo(true)
        assertThat(memoryStoreListPageResponse.next()).contains("next")

        val jsonMapper = jsonMapper()

        val roundtrippedMemoryStoreListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memoryStoreListPageResponse),
                jacksonTypeRef<MemoryStoreListPageResponse>(),
            )

        assertThat(roundtrippedMemoryStoreListPageResponse).isEqualTo(memoryStoreListPageResponse)
    }
}
