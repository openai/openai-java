// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoFrameOptionsTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoFrameOptions =
            ResponseVideoFrameOptions.builder()
                .fps(1.0)
                .crop(
                    ResponseVideoFrameOptions.Crop.builder()
                        .height(1L)
                        .width(1L)
                        .x(0L)
                        .y(0L)
                        .build()
                )
                .size(ResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())
                .build()

        assertThat(responseVideoFrameOptions.fps()).contains(1.0)
        assertThat(responseVideoFrameOptions.crop())
            .contains(
                ResponseVideoFrameOptions.Crop.builder().height(1L).width(1L).x(0L).y(0L).build()
            )
        assertThat(responseVideoFrameOptions.size())
            .contains(ResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoFrameOptions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoFrameOptions),
                jacksonTypeRef<ResponseVideoFrameOptions>(),
            )

        assertThat(roundtrippedResponseVideoFrameOptions).isEqualTo(responseVideoFrameOptions)
    }
}
