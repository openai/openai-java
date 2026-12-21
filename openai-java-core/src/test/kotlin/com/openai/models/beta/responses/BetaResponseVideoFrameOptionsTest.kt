// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoFrameOptionsTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoFrameOptions =
            BetaResponseVideoFrameOptions.builder()
                .fps(1.0)
                .crop(
                    BetaResponseVideoFrameOptions.Crop.builder()
                        .height(1L)
                        .width(1L)
                        .x(0L)
                        .y(0L)
                        .build()
                )
                .size(BetaResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())
                .build()

        assertThat(betaResponseVideoFrameOptions.fps()).contains(1.0)
        assertThat(betaResponseVideoFrameOptions.crop())
            .contains(
                BetaResponseVideoFrameOptions.Crop.builder()
                    .height(1L)
                    .width(1L)
                    .x(0L)
                    .y(0L)
                    .build()
            )
        assertThat(betaResponseVideoFrameOptions.size())
            .contains(BetaResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoFrameOptions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoFrameOptions),
                jacksonTypeRef<BetaResponseVideoFrameOptions>(),
            )

        assertThat(roundtrippedBetaResponseVideoFrameOptions)
            .isEqualTo(betaResponseVideoFrameOptions)
    }
}
