// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferReference =
            BetaResponseContentPartBufferReference.builder().bufferId("x").build()

        assertThat(betaResponseContentPartBufferReference.bufferId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferReference),
                jacksonTypeRef<BetaResponseContentPartBufferReference>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferReference)
            .isEqualTo(betaResponseContentPartBufferReference)
    }
}
