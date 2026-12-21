// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaHostedToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaHostedToolReference =
            BetaHostedToolReference.builder()
                .type(BetaHostedToolReference.Type.CODE_INTERPRETER)
                .build()

        assertThat(betaHostedToolReference.type())
            .contains(BetaHostedToolReference.Type.CODE_INTERPRETER)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaHostedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaHostedToolReference),
                jacksonTypeRef<BetaHostedToolReference>(),
            )

        assertThat(roundtrippedBetaHostedToolReference).isEqualTo(betaHostedToolReference)
    }
}
