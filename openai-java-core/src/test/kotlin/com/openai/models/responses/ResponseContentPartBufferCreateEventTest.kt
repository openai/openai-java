// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferCreateEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferCreateEvent =
            ResponseContentPartBufferCreateEvent.builder()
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
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferCreateEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferCreateEvent.content())
            .contains(
                ResponseContentPartBufferAudio.builder()
                    .format(
                        ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                            .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                            .build()
                    )
                    .build()
            )
        assertThat(responseContentPartBufferCreateEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferCreateEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferCreateEvent),
                jacksonTypeRef<ResponseContentPartBufferCreateEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferCreateEvent)
            .isEqualTo(responseContentPartBufferCreateEvent)
    }
}
