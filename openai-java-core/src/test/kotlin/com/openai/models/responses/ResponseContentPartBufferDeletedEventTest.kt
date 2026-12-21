// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferDeletedEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferDeletedEvent =
            ResponseContentPartBufferDeletedEvent.builder()
                .bufferId("x")
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferDeletedEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferDeletedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferDeletedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferDeletedEvent),
                jacksonTypeRef<ResponseContentPartBufferDeletedEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferDeletedEvent)
            .isEqualTo(responseContentPartBufferDeletedEvent)
    }
}
