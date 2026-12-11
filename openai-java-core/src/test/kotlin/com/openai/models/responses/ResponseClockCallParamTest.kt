// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClockCallParamTest {

    @Test
    fun createAndRoundtrip() {
        val responseClockCallParam =
            ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()

        assertThat(responseClockCallParam.id()).contains("cc_123")
        assertThat(responseClockCallParam.callId()).contains("call_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClockCallParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClockCallParam),
                jacksonTypeRef<ResponseClockCallParam>(),
            )

        assertThat(roundtrippedResponseClockCallParam).isEqualTo(responseClockCallParam)
    }
}
