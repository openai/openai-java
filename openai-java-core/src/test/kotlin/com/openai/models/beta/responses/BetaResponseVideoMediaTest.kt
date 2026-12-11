// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMediaTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMedia =
            BetaResponseVideoMedia.builder()
                .audio(
                    BetaResponseVideoMedia.Audio.builder()
                        .startSeconds(0.0)
                        .audioUrl("audio_url")
                        .build()
                )
                .addFrame(
                    BetaResponseVideoMedia.Frame.builder()
                        .timestampSeconds(0.0)
                        .imageUrl("image_url")
                        .build()
                )
                .build()

        assertThat(betaResponseVideoMedia.audio())
            .contains(
                BetaResponseVideoMedia.Audio.builder()
                    .startSeconds(0.0)
                    .audioUrl("audio_url")
                    .build()
            )
        assertThat(betaResponseVideoMedia.frames().getOrNull())
            .containsExactly(
                BetaResponseVideoMedia.Frame.builder()
                    .timestampSeconds(0.0)
                    .imageUrl("image_url")
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMedia =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMedia),
                jacksonTypeRef<BetaResponseVideoMedia>(),
            )

        assertThat(roundtrippedBetaResponseVideoMedia).isEqualTo(betaResponseVideoMedia)
    }
}
