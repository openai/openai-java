// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferAppendedEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferAppendedEvent =
            ResponseContentPartBufferAppendedEvent.builder()
                .bufferId("x")
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferAppendedEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferAppendedEvent.expiresAt()).contains(0L)
        assertThat(responseContentPartBufferAppendedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferAppendedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferAppendedEvent),
                jacksonTypeRef<ResponseContentPartBufferAppendedEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferAppendedEvent)
            .isEqualTo(responseContentPartBufferAppendedEvent)
    }
}
