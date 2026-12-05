// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemoryStoreTest {

    @Test
    fun createAndRoundtrip() {
        val memoryStore =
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

        assertThat(memoryStore.id()).isEqualTo("id")
        assertThat(memoryStore.createdAt()).isEqualTo(0L)
        assertThat(memoryStore.metadata())
            .contains(
                MemoryStore.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(memoryStore.name()).contains("name")

        val jsonMapper = jsonMapper()

        val roundtrippedMemoryStore =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memoryStore),
                jacksonTypeRef<MemoryStore>(),
            )

        assertThat(roundtrippedMemoryStore).isEqualTo(memoryStore)
    }
}
