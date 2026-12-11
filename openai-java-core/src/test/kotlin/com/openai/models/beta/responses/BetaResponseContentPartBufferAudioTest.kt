// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferAudioTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferAudio =
            BetaResponseContentPartBufferAudio.builder()
                .format(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
                .build()

        assertThat(betaResponseContentPartBufferAudio.format())
            .contains(
                BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferAudio),
                jacksonTypeRef<BetaResponseContentPartBufferAudio>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferAudio)
            .isEqualTo(betaResponseContentPartBufferAudio)
    }
}
