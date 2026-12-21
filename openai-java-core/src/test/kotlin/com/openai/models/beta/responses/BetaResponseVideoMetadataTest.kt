// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadata =
            BetaResponseVideoMetadata.builder()
                .durationSeconds(0.0)
                .hasAudio(true)
                .height(0L)
                .width(0L)
                .sourceFps(0.0)
                .build()

        assertThat(betaResponseVideoMetadata.durationSeconds()).contains(0.0)
        assertThat(betaResponseVideoMetadata.hasAudio()).contains(true)
        assertThat(betaResponseVideoMetadata.height()).contains(0L)
        assertThat(betaResponseVideoMetadata.width()).contains(0L)
        assertThat(betaResponseVideoMetadata.sourceFps()).contains(0.0)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadata =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadata),
                jacksonTypeRef<BetaResponseVideoMetadata>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadata).isEqualTo(betaResponseVideoMetadata)
    }
}
