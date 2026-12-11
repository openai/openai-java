// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMediaTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMedia =
            ResponseVideoMedia.builder()
                .audio(
                    ResponseVideoMedia.Audio.builder()
                        .startSeconds(0.0)
                        .audioUrl("audio_url")
                        .build()
                )
                .addFrame(
                    ResponseVideoMedia.Frame.builder()
                        .timestampSeconds(0.0)
                        .imageUrl("image_url")
                        .build()
                )
                .build()

        assertThat(responseVideoMedia.audio())
            .contains(
                ResponseVideoMedia.Audio.builder().startSeconds(0.0).audioUrl("audio_url").build()
            )
        assertThat(responseVideoMedia.frames().getOrNull())
            .containsExactly(
                ResponseVideoMedia.Frame.builder()
                    .timestampSeconds(0.0)
                    .imageUrl("image_url")
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMedia =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMedia),
                jacksonTypeRef<ResponseVideoMedia>(),
            )

        assertThat(roundtrippedResponseVideoMedia).isEqualTo(responseVideoMedia)
    }
}
