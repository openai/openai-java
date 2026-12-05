// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemoryNoteTest {

    @Test
    fun createAndRoundtrip() {
        val memoryNote =
            MemoryNote.builder()
                .id("id")
                .content("content")
                .createdAt(0L)
                .path("path")
                .revision(0L)
                .updatedAt(0L)
                .build()

        assertThat(memoryNote.id()).isEqualTo("id")
        assertThat(memoryNote.content()).isEqualTo("content")
        assertThat(memoryNote.createdAt()).isEqualTo(0L)
        assertThat(memoryNote.path()).isEqualTo("path")
        assertThat(memoryNote.revision()).isEqualTo(0L)
        assertThat(memoryNote.updatedAt()).isEqualTo(0L)

        val jsonMapper = jsonMapper()

        val roundtrippedMemoryNote =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memoryNote),
                jacksonTypeRef<MemoryNote>(),
            )

        assertThat(roundtrippedMemoryNote).isEqualTo(memoryNote)
    }
}
