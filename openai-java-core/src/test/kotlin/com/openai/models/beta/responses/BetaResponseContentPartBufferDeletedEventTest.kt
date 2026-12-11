// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseContentPartBufferDeletedEventTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseContentPartBufferDeletedEvent =
            BetaResponseContentPartBufferDeletedEvent.builder()
                .bufferId("x")
                .streamId("stream_id")
                .build()

        assertThat(betaResponseContentPartBufferDeletedEvent.bufferId()).contains("x")
        assertThat(betaResponseContentPartBufferDeletedEvent.streamId()).contains("stream_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseContentPartBufferDeletedEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseContentPartBufferDeletedEvent),
                jacksonTypeRef<BetaResponseContentPartBufferDeletedEvent>(),
            )

        assertThat(roundtrippedBetaResponseContentPartBufferDeletedEvent)
            .isEqualTo(betaResponseContentPartBufferDeletedEvent)
    }
}
