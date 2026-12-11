// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferCreatedEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferCreatedEvent =
            BetaResponseContentPartBufferCreatedEvent.builder()
                .bufferId("x")
                .content(
                    BetaResponseContentPartBufferAudio.builder()
                        .format(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                                .type(
                                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                        .AUDIO_WAV
                                )
                                .build()
                        )
                        .build()
                )
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferCreatedEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferCreatedEvent.content())
            .contains(
                BetaResponseContentPartBufferAudio.builder()
                    .format(
                        BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                            .type(
                                BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                    .AUDIO_WAV
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(betaResponseContentPartBufferCreatedEvent.expiresAt()).contains(0L)
        assertThat(betaResponseContentPartBufferCreatedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferCreatedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferCreatedEvent),
                jacksonTypeRef<BetaResponseContentPartBufferCreatedEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferCreatedEvent)
            .isEqualTo(betaResponseContentPartBufferCreatedEvent)
    }
}
