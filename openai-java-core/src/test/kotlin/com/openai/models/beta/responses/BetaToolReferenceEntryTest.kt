// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaToolReferenceEntryTest {

    @Test
    fun createAndRoundtrip() {
        val betaToolReferenceEntry =
            BetaToolReferenceEntry.builder()
                .reference(BetaFunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        assertThat(betaToolReferenceEntry.reference())
            .contains(
                BetaToolReference.ofFunction(
                    BetaFunctionToolReference.builder().name("x").namespace("x").build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaToolReferenceEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReferenceEntry),
                jacksonTypeRef<BetaToolReferenceEntry>(),
            )

        assertThat(roundtrippedBetaToolReferenceEntry).isEqualTo(betaToolReferenceEntry)
    }
}
