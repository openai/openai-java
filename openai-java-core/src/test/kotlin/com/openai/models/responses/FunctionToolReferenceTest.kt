// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FunctionToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val functionToolReference = FunctionToolReference.builder().name("x").namespace("x").build()

        assertThat(functionToolReference.name()).contains("x")
        assertThat(functionToolReference.namespace()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedFunctionToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(functionToolReference),
                jacksonTypeRef<FunctionToolReference>(),
            )

        assertThat(roundtrippedFunctionToolReference).isEqualTo(functionToolReference)
    }
}
