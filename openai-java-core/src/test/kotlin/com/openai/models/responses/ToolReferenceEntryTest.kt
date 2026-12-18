// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ToolReferenceEntryTest {

    @Test
    fun createAndRoundtrip() {
        val toolReferenceEntry =
            ToolReferenceEntry.builder()
                .reference(FunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        assertThat(toolReferenceEntry.reference())
            .contains(
                ToolReference.ofFunction(
                    FunctionToolReference.builder().name("x").namespace("x").build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedToolReferenceEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReferenceEntry),
                jacksonTypeRef<ToolReferenceEntry>(),
            )

        assertThat(roundtrippedToolReferenceEntry).isEqualTo(toolReferenceEntry)
    }
}
