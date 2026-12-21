// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NoteListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val noteListPageResponse =
            NoteListPageResponse.builder()
                .addData(
                    MemoryNoteMetadata.builder()
                        .id("id")
                        .createdAt(0L)
                        .path("path")
                        .revision(0L)
                        .updatedAt(0L)
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        assertThat(noteListPageResponse.data().getOrNull())
            .containsExactly(
                MemoryNoteMetadata.builder()
                    .id("id")
                    .createdAt(0L)
                    .path("path")
                    .revision(0L)
                    .updatedAt(0L)
                    .build()
            )
        assertThat(noteListPageResponse.firstId()).contains("first_id")
        assertThat(noteListPageResponse.hasMore()).contains(true)
        assertThat(noteListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedNoteListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(noteListPageResponse),
                jacksonTypeRef<NoteListPageResponse>(),
            )

        assertThat(roundtrippedNoteListPageResponse).isEqualTo(noteListPageResponse)
    }
}
