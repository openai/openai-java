// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseReasoningDeadlineParamTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseReasoningDeadlineParam =
            BetaResponseReasoningDeadlineParam.builder()
                .id("rd_123")
                .deadline("+00:00")
                .reason(BetaResponseReasoningDeadlineParam.Reason.ACTIVATED)
                .build()

        assertThat(betaResponseReasoningDeadlineParam.id()).contains("rd_123")
        assertThat(betaResponseReasoningDeadlineParam.deadline()).contains("+00:00")
        assertThat(betaResponseReasoningDeadlineParam.reason())
            .contains(BetaResponseReasoningDeadlineParam.Reason.ACTIVATED)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseReasoningDeadlineParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseReasoningDeadlineParam),
                jacksonTypeRef<BetaResponseReasoningDeadlineParam>(),
            )

        assertThat(roundtrippedBetaResponseReasoningDeadlineParam)
            .isEqualTo(betaResponseReasoningDeadlineParam)
    }
}
