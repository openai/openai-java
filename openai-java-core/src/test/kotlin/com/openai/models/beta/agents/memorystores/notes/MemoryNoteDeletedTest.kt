// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemoryNoteDeletedTest {

    @Test
    fun createAndRoundtrip() {
        val memoryNoteDeleted = MemoryNoteDeleted.builder().id("id").deleted(true).build()

        assertThat(memoryNoteDeleted.id()).isEqualTo("id")
        assertThat(memoryNoteDeleted.deleted()).isEqualTo(true)

        val jsonMapper = jsonMapper()

        val roundtrippedMemoryNoteDeleted =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memoryNoteDeleted),
                jacksonTypeRef<MemoryNoteDeleted>(),
            )

        assertThat(roundtrippedMemoryNoteDeleted).isEqualTo(memoryNoteDeleted)
    }
}
