// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseReasoningDeadlineParamTest {

    @Test
    fun createAndRoundtrip() {
        val responseReasoningDeadlineParam =
            ResponseReasoningDeadlineParam.builder()
                .id("rd_123")
                .deadline("+00:00")
                .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                .build()

        assertThat(responseReasoningDeadlineParam.id()).contains("rd_123")
        assertThat(responseReasoningDeadlineParam.deadline()).contains("+00:00")
        assertThat(responseReasoningDeadlineParam.reason())
            .contains(ResponseReasoningDeadlineParam.Reason.ACTIVATED)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseReasoningDeadlineParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReasoningDeadlineParam),
                jacksonTypeRef<ResponseReasoningDeadlineParam>(),
            )

        assertThat(roundtrippedResponseReasoningDeadlineParam)
            .isEqualTo(responseReasoningDeadlineParam)
    }
}
