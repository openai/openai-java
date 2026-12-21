// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.realtime

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RealtimeTranscriptionSessionAudioTest {

    @Test
    fun createAndRoundtrip() {
        val realtimeTranscriptionSessionAudio =
            RealtimeTranscriptionSessionAudio.builder()
                .input(
                    RealtimeTranscriptionSessionAudioInput.builder()
                        .format(
                            RealtimeAudioFormats.AudioPcm.builder()
                                .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                                .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                                .build()
                        )
                        .noiseReduction(
                            RealtimeTranscriptionSessionAudioInput.NoiseReduction.builder()
                                .strength(0.0)
                                .type(NoiseReductionType.NEAR_FIELD)
                                .build()
                        )
                        .transcription(
                            AudioTranscription.builder()
                                .delay(AudioTranscription.Delay.MINIMAL)
                                .addKeyword("string")
                                .language("language")
                                .addLanguage("en")
                                .model(AudioTranscription.Model.GPT_LIVE_TRANSCRIBE)
                                .prompt("prompt")
                                .build()
                        )
                        .turnDetection(
                            RealtimeTranscriptionSessionAudioInputTurnDetection.ServerVad.builder()
                                .createResponse(true)
                                .idleTimeoutMs(5000L)
                                .interruptResponse(true)
                                .prefixPaddingMs(0L)
                                .silenceDurationMs(0L)
                                .threshold(0.0)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(realtimeTranscriptionSessionAudio.input())
            .contains(
                RealtimeTranscriptionSessionAudioInput.builder()
                    .format(
                        RealtimeAudioFormats.AudioPcm.builder()
                            .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                            .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                            .build()
                    )
                    .noiseReduction(
                        RealtimeTranscriptionSessionAudioInput.NoiseReduction.builder()
                            .strength(0.0)
                            .type(NoiseReductionType.NEAR_FIELD)
                            .build()
                    )
                    .transcription(
                        AudioTranscription.builder()
                            .delay(AudioTranscription.Delay.MINIMAL)
                            .addKeyword("string")
                            .language("language")
                            .addLanguage("en")
                            .model(AudioTranscription.Model.GPT_LIVE_TRANSCRIBE)
                            .prompt("prompt")
                            .build()
                    )
                    .turnDetection(
                        RealtimeTranscriptionSessionAudioInputTurnDetection.ServerVad.builder()
                            .createResponse(true)
                            .idleTimeoutMs(5000L)
                            .interruptResponse(true)
                            .prefixPaddingMs(0L)
                            .silenceDurationMs(0L)
                            .threshold(0.0)
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedRealtimeTranscriptionSessionAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(realtimeTranscriptionSessionAudio),
                jacksonTypeRef<RealtimeTranscriptionSessionAudio>(),
            )

        assertThat(roundtrippedRealtimeTranscriptionSessionAudio)
            .isEqualTo(realtimeTranscriptionSessionAudio)
    }
}
