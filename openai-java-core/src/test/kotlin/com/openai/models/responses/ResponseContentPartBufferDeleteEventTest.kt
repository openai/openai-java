// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferDeleteEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferDeleteEvent =
            ResponseContentPartBufferDeleteEvent.builder()
                .bufferId("x")
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferDeleteEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferDeleteEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferDeleteEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferDeleteEvent),
                jacksonTypeRef<ResponseContentPartBufferDeleteEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferDeleteEvent)
            .isEqualTo(responseContentPartBufferDeleteEvent)
    }
}
