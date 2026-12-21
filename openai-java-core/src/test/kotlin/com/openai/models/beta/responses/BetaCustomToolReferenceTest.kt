// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCustomToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaCustomToolReference =
            BetaCustomToolReference.builder().name("x").namespace("x").build()

        assertThat(betaCustomToolReference.name()).contains("x")
        assertThat(betaCustomToolReference.namespace()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaCustomToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCustomToolReference),
                jacksonTypeRef<BetaCustomToolReference>(),
            )

        assertThat(roundtrippedBetaCustomToolReference).isEqualTo(betaCustomToolReference)
    }
}
