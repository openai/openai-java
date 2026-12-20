// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaFunctionToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaFunctionToolReference =
            BetaFunctionToolReference.builder().name("x").namespace("x").build()

        assertThat(betaFunctionToolReference.name()).contains("x")
        assertThat(betaFunctionToolReference.namespace()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaFunctionToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaFunctionToolReference),
                jacksonTypeRef<BetaFunctionToolReference>(),
            )

        assertThat(roundtrippedBetaFunctionToolReference).isEqualTo(betaFunctionToolReference)
    }
}
