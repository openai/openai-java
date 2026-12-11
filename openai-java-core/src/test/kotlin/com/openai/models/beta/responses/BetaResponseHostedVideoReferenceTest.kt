// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseHostedVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseHostedVideoReference =
            BetaResponseHostedVideoReference.builder().fileId("file-123").build()

        assertThat(betaResponseHostedVideoReference.fileId()).contains("file-123")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseHostedVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseHostedVideoReference),
                jacksonTypeRef<BetaResponseHostedVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseHostedVideoReference)
            .isEqualTo(betaResponseHostedVideoReference)
    }
}
