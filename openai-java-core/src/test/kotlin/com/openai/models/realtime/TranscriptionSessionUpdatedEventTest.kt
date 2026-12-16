// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.realtime

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TranscriptionSessionUpdatedEventTest {

    @Test
    fun createAndRoundtrip() {
        val transcriptionSessionUpdatedEvent =
            TranscriptionSessionUpdatedEvent.builder()
                .eventId("event_id")
                .session(
                    TranscriptionSessionUpdatedEvent.Session.builder()
                        .clientSecret(
                            TranscriptionSessionUpdatedEvent.Session.ClientSecret.builder()
                                .expiresAt(0L)
                                .value("value")
                                .build()
                        )
                        .inputAudioFormat("input_audio_format")
                        .inputAudioTranscription(
                            AudioTranscription.builder()
                                .delay(AudioTranscription.Delay.MINIMAL)
                                .addKeyword("string")
                                .language("language")
                                .addLanguage("string")
                                .model(AudioTranscription.Model.GPT_LIVE_TRANSCRIBE)
                                .prompt("prompt")
                                .build()
                        )
                        .addModality(TranscriptionSessionUpdatedEvent.Session.Modality.TEXT)
                        .turnDetection(
                            TranscriptionSessionUpdatedEvent.Session.TurnDetection.builder()
                                .prefixPaddingMs(0L)
                                .silenceDurationMs(0L)
                                .threshold(0.0)
                                .type("type")
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(transcriptionSessionUpdatedEvent.eventId()).contains("event_id")
        assertThat(transcriptionSessionUpdatedEvent.session())
            .contains(
                TranscriptionSessionUpdatedEvent.Session.builder()
                    .clientSecret(
                        TranscriptionSessionUpdatedEvent.Session.ClientSecret.builder()
                            .expiresAt(0L)
                            .value("value")
                            .build()
                    )
                    .inputAudioFormat("input_audio_format")
                    .inputAudioTranscription(
                        AudioTranscription.builder()
                            .delay(AudioTranscription.Delay.MINIMAL)
                            .addKeyword("string")
                            .language("language")
                            .addLanguage("string")
                            .model(AudioTranscription.Model.GPT_LIVE_TRANSCRIBE)
                            .prompt("prompt")
                            .build()
                    )
                    .addModality(TranscriptionSessionUpdatedEvent.Session.Modality.TEXT)
                    .turnDetection(
                        TranscriptionSessionUpdatedEvent.Session.TurnDetection.builder()
                            .prefixPaddingMs(0L)
                            .silenceDurationMs(0L)
                            .threshold(0.0)
                            .type("type")
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedTranscriptionSessionUpdatedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(transcriptionSessionUpdatedEvent),
                jacksonTypeRef<TranscriptionSessionUpdatedEvent>(),
            )

        assertThat(roundtrippedTranscriptionSessionUpdatedEvent)
            .isEqualTo(transcriptionSessionUpdatedEvent)
    }
}
