// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaNamespaceToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaNamespaceToolReference = BetaNamespaceToolReference.builder().name("x").build()

        assertThat(betaNamespaceToolReference.name()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaNamespaceToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaNamespaceToolReference),
                jacksonTypeRef<BetaNamespaceToolReference>(),
            )

        assertThat(roundtrippedBetaNamespaceToolReference).isEqualTo(betaNamespaceToolReference)
    }
}
