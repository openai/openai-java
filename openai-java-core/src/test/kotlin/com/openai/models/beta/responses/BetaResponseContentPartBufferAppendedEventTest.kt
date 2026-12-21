// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferAppendedEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferAppendedEvent =
            BetaResponseContentPartBufferAppendedEvent.builder()
                .bufferId("x")
                .expiresAt(0L)
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferAppendedEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferAppendedEvent.expiresAt()).contains(0L)
        assertThat(betaResponseContentPartBufferAppendedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferAppendedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferAppendedEvent),
                jacksonTypeRef<BetaResponseContentPartBufferAppendedEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferAppendedEvent)
            .isEqualTo(betaResponseContentPartBufferAppendedEvent)
    }
}
