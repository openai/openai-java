// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClockCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val responseClockCallOutput =
            ResponseClockCallOutput.builder().id("id").callId("call_id").output("Z").build()

        assertThat(responseClockCallOutput.id()).contains("id")
        assertThat(responseClockCallOutput.callId()).contains("call_id")
        assertThat(responseClockCallOutput.output()).contains("Z")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClockCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClockCallOutput),
                jacksonTypeRef<ResponseClockCallOutput>(),
            )

        assertThat(roundtrippedResponseClockCallOutput).isEqualTo(responseClockCallOutput)
    }
}
