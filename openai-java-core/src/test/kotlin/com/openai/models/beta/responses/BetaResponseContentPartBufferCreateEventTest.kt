// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferCreateEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferCreateEvent =
            BetaResponseContentPartBufferCreateEvent.builder()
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
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferCreateEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferCreateEvent.content())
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
        assertThat(betaResponseContentPartBufferCreateEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferCreateEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferCreateEvent),
                jacksonTypeRef<BetaResponseContentPartBufferCreateEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferCreateEvent)
            .isEqualTo(betaResponseContentPartBufferCreateEvent)
    }
}
