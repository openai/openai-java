// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseClockCallParamTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseClockCallParam =
            BetaResponseClockCallParam.builder().id("cc_123").callId("call_id").build()

        assertThat(betaResponseClockCallParam.id()).contains("cc_123")
        assertThat(betaResponseClockCallParam.callId()).contains("call_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseClockCallParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseClockCallParam),
                jacksonTypeRef<BetaResponseClockCallParam>(),
            )

        assertThat(roundtrippedBetaResponseClockCallParam).isEqualTo(betaResponseClockCallParam)
    }
}
