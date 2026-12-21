// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseClockCallOutputParamTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseClockCallOutputParam =
            BetaResponseClockCallOutputParam.builder()
                .id("cco_123")
                .callId("call_id")
                .output("+00:00")
                .build()

        assertThat(betaResponseClockCallOutputParam.id()).contains("cco_123")
        assertThat(betaResponseClockCallOutputParam.callId()).contains("call_id")
        assertThat(betaResponseClockCallOutputParam.output()).contains("+00:00")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseClockCallOutputParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseClockCallOutputParam),
                jacksonTypeRef<BetaResponseClockCallOutputParam>(),
            )

        assertThat(roundtrippedBetaResponseClockCallOutputParam)
            .isEqualTo(betaResponseClockCallOutputParam)
    }
}
