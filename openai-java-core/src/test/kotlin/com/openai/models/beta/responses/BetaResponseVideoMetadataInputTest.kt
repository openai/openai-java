// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadataInput =
            BetaResponseVideoMetadataInput.builder()
                .durationSeconds(1.0)
                .hasAudio(true)
                .height(1L)
                .width(1L)
                .sourceFps(1.0)
                .build()

        assertThat(betaResponseVideoMetadataInput.durationSeconds()).contains(1.0)
        assertThat(betaResponseVideoMetadataInput.hasAudio()).contains(true)
        assertThat(betaResponseVideoMetadataInput.height()).contains(1L)
        assertThat(betaResponseVideoMetadataInput.width()).contains(1L)
        assertThat(betaResponseVideoMetadataInput.sourceFps()).contains(1.0)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadataInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadataInput),
                jacksonTypeRef<BetaResponseVideoMetadataInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadataInput)
            .isEqualTo(betaResponseVideoMetadataInput)
    }
}
