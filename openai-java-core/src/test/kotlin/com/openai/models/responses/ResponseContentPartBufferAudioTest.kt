// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferAudioTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferAudio =
            ResponseContentPartBufferAudio.builder()
                .format(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
                .build()

        assertThat(responseContentPartBufferAudio.format())
            .contains(
                ResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferAudio),
                jacksonTypeRef<ResponseContentPartBufferAudio>(),
            )

        assertThat(roundtrippedResponseContentPartBufferAudio)
            .isEqualTo(responseContentPartBufferAudio)
    }
}
