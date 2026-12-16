// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.realtime

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RealtimeAudioConfigTest {

    @Test
    fun createAndRoundtrip() {
        val realtimeAudioConfig =
            RealtimeAudioConfig.builder()
                .input(
                    RealtimeAudioConfigInput.builder()
                        .format(
                            RealtimeAudioFormats.AudioPcm.builder()
                                .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                                .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                                .build()
                        )
                        .noiseReduction(
                            RealtimeAudioConfigInput.NoiseReduction.builder()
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
                            RealtimeAudioInputTurnDetection.ServerVad.builder()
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
                .output(
                    RealtimeAudioConfigOutput.builder()
                        .format(
                            RealtimeAudioFormats.AudioPcm.builder()
                                .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                                .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                                .build()
                        )
                        .speed(0.25)
                        .voice(RealtimeAudioConfigOutput.Voice.UnionMember1.ALLOY)
                        .build()
                )
                .build()

        assertThat(realtimeAudioConfig.input())
            .contains(
                RealtimeAudioConfigInput.builder()
                    .format(
                        RealtimeAudioFormats.AudioPcm.builder()
                            .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                            .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                            .build()
                    )
                    .noiseReduction(
                        RealtimeAudioConfigInput.NoiseReduction.builder()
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
                        RealtimeAudioInputTurnDetection.ServerVad.builder()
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
        assertThat(realtimeAudioConfig.output())
            .contains(
                RealtimeAudioConfigOutput.builder()
                    .format(
                        RealtimeAudioFormats.AudioPcm.builder()
                            .rate(RealtimeAudioFormats.AudioPcm.Rate._24000)
                            .type(RealtimeAudioFormats.AudioPcm.Type.AUDIO_PCM)
                            .build()
                    )
                    .speed(0.25)
                    .voice(RealtimeAudioConfigOutput.Voice.UnionMember1.ALLOY)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedRealtimeAudioConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(realtimeAudioConfig),
                jacksonTypeRef<RealtimeAudioConfig>(),
            )

        assertThat(roundtrippedRealtimeAudioConfig).isEqualTo(realtimeAudioConfig)
    }
}
