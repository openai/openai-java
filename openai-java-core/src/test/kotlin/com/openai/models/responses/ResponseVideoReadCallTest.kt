// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoReadCallTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoReadCall =
            ResponseVideoReadCall.builder()
                .id("id")
                .callId("call_id")
                .status(ResponseVideoReadCall.Status.IN_PROGRESS)
                .compression(0.0)
                .endSeconds(0.0)
                .execution(ResponseVideoReadCall.Execution.CLIENT)
                .fileId("file_id")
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
                .addModality(ResponseVideoReadCall.Modality.FRAMES)
                .startSeconds(0.0)
                .videoId("video_id")
                .build()

        assertThat(responseVideoReadCall.id()).contains("id")
        assertThat(responseVideoReadCall.callId()).contains("call_id")
        assertThat(responseVideoReadCall.status())
            .contains(ResponseVideoReadCall.Status.IN_PROGRESS)
        assertThat(responseVideoReadCall.compression()).contains(0.0)
        assertThat(responseVideoReadCall.endSeconds()).contains(0.0)
        assertThat(responseVideoReadCall.execution())
            .contains(ResponseVideoReadCall.Execution.CLIENT)
        assertThat(responseVideoReadCall.fileId()).contains("file_id")
        assertThat(responseVideoReadCall.frames())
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
        assertThat(responseVideoReadCall.modalities().getOrNull())
            .containsExactly(ResponseVideoReadCall.Modality.FRAMES)
        assertThat(responseVideoReadCall.startSeconds()).contains(0.0)
        assertThat(responseVideoReadCall.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoReadCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoReadCall),
                jacksonTypeRef<ResponseVideoReadCall>(),
            )

        assertThat(roundtrippedResponseVideoReadCall).isEqualTo(responseVideoReadCall)
    }
}
