// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferDeleteEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferDeleteEvent =
            BetaResponseContentPartBufferDeleteEvent.builder()
                .bufferId("x")
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferDeleteEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferDeleteEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferDeleteEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferDeleteEvent),
                jacksonTypeRef<BetaResponseContentPartBufferDeleteEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferDeleteEvent)
            .isEqualTo(betaResponseContentPartBufferDeleteEvent)
    }
}
