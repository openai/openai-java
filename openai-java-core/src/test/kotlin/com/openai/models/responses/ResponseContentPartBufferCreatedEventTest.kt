// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferCreatedEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferCreatedEvent =
            ResponseContentPartBufferCreatedEvent.builder()
                .bufferId("x")
                .content(
                    ResponseContentPartBufferAudio.builder()
                        .format(
                            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                .type(
                                    ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV
                                )
                                .build()
                        )
                        .build()
                )
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferCreatedEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferCreatedEvent.content())
            .contains(
                ResponseContentPartBufferAudio.builder()
                    .format(
                        ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                            .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                            .build()
                    )
                    .build()
            )
        assertThat(responseContentPartBufferCreatedEvent.expiresAt()).contains(0L)
        assertThat(responseContentPartBufferCreatedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferCreatedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferCreatedEvent),
                jacksonTypeRef<ResponseContentPartBufferCreatedEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferCreatedEvent)
            .isEqualTo(responseContentPartBufferCreatedEvent)
    }
}
