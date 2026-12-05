// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemoryNoteMetadataTest {

    @Test
    fun createAndRoundtrip() {
        val memoryNoteMetadata =
            MemoryNoteMetadata.builder()
                .id("id")
                .createdAt(0L)
                .path("path")
                .revision(0L)
                .updatedAt(0L)
                .build()

        assertThat(memoryNoteMetadata.id()).isEqualTo("id")
        assertThat(memoryNoteMetadata.createdAt()).isEqualTo(0L)
        assertThat(memoryNoteMetadata.path()).isEqualTo("path")
        assertThat(memoryNoteMetadata.revision()).isEqualTo(0L)
        assertThat(memoryNoteMetadata.updatedAt()).isEqualTo(0L)

        val jsonMapper = jsonMapper()

        val roundtrippedMemoryNoteMetadata =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memoryNoteMetadata),
                jacksonTypeRef<MemoryNoteMetadata>(),
            )

        assertThat(roundtrippedMemoryNoteMetadata).isEqualTo(memoryNoteMetadata)
    }
}
