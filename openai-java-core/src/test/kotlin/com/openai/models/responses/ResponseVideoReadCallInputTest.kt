// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoReadCallInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoReadCallInput =
            ResponseVideoReadCallInput.builder()
                .id("vrc_123")
                .callId("x")
                .endSeconds(1.0)
                .execution(ResponseVideoReadCallInput.Execution.CLIENT)
                .addModality(ResponseVideoReadCallInput.Modality.FRAMES)
                .startSeconds(0.0)
                .compression(0.0)
                .fileId("x")
                .frames(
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
                )
                .videoId("x")
                .build()

        assertThat(responseVideoReadCallInput.id()).contains("vrc_123")
        assertThat(responseVideoReadCallInput.callId()).contains("x")
        assertThat(responseVideoReadCallInput.endSeconds()).contains(1.0)
        assertThat(responseVideoReadCallInput.execution())
            .contains(ResponseVideoReadCallInput.Execution.CLIENT)
        assertThat(responseVideoReadCallInput.modalities().getOrNull())
            .containsExactly(ResponseVideoReadCallInput.Modality.FRAMES)
        assertThat(responseVideoReadCallInput.startSeconds()).contains(0.0)
        assertThat(responseVideoReadCallInput.compression()).contains(0.0)
        assertThat(responseVideoReadCallInput.fileId()).contains("x")
        assertThat(responseVideoReadCallInput.frames())
            .contains(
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
            )
        assertThat(responseVideoReadCallInput.videoId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoReadCallInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoReadCallInput),
                jacksonTypeRef<ResponseVideoReadCallInput>(),
            )

        assertThat(roundtrippedResponseVideoReadCallInput).isEqualTo(responseVideoReadCallInput)
    }
}
