// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferAppendEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferAppendEvent =
            BetaResponseContentPartBufferAppendEvent.builder()
                .bufferId("x")
                .data("U3RhaW5sZXNzIHJvY2tz")
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferAppendEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferAppendEvent.data()).contains("U3RhaW5sZXNzIHJvY2tz")
        assertThat(betaResponseContentPartBufferAppendEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferAppendEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferAppendEvent),
                jacksonTypeRef<BetaResponseContentPartBufferAppendEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferAppendEvent)
            .isEqualTo(betaResponseContentPartBufferAppendEvent)
    }
}
