// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val customToolReference = CustomToolReference.builder().name("x").namespace("x").build()

        assertThat(customToolReference.name()).contains("x")
        assertThat(customToolReference.namespace()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedCustomToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customToolReference),
                jacksonTypeRef<CustomToolReference>(),
            )

        assertThat(roundtrippedCustomToolReference).isEqualTo(customToolReference)
    }
}
