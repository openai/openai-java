// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClockCallOutputParamTest {

    @Test
    fun createAndRoundtrip() {
        val responseClockCallOutputParam =
            ResponseClockCallOutputParam.builder()
                .id("cco_123")
                .callId("call_id")
                .output("+00:00")
                .build()

        assertThat(responseClockCallOutputParam.id()).contains("cco_123")
        assertThat(responseClockCallOutputParam.callId()).contains("call_id")
        assertThat(responseClockCallOutputParam.output()).contains("+00:00")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClockCallOutputParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClockCallOutputParam),
                jacksonTypeRef<ResponseClockCallOutputParam>(),
            )

        assertThat(roundtrippedResponseClockCallOutputParam).isEqualTo(responseClockCallOutputParam)
    }
}
