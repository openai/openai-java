// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferAppendEventTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferAppendEvent =
            ResponseContentPartBufferAppendEvent.builder()
                .bufferId("x")
                .data("U3RhaW5sZXNzIHJvY2tz")
                .streamId("stream_id")
                .build()

        assertThat(responseContentPartBufferAppendEvent.bufferId()).contains("x")
        assertThat(responseContentPartBufferAppendEvent.data()).contains("U3RhaW5sZXNzIHJvY2tz")
        assertThat(responseContentPartBufferAppendEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferAppendEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferAppendEvent),
                jacksonTypeRef<ResponseContentPartBufferAppendEvent>(),
            )

        assertThat(roundtrippedResponseContentPartBufferAppendEvent)
            .isEqualTo(responseContentPartBufferAppendEvent)
    }
}
