// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClockCallTest {

    @Test
    fun createAndRoundtrip() {
        val responseClockCall = ResponseClockCall.builder().id("id").callId("call_id").build()

        assertThat(responseClockCall.id()).contains("id")
        assertThat(responseClockCall.callId()).contains("call_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClockCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClockCall),
                jacksonTypeRef<ResponseClockCall>(),
            )

        assertThat(roundtrippedResponseClockCall).isEqualTo(responseClockCall)
    }
}
