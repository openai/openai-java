// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseReasoningDeadlineTest {

    @Test
    fun createAndRoundtrip() {
        val responseReasoningDeadline =
            ResponseReasoningDeadline.builder()
                .id("id")
                .deadline("Z")
                .reason(ResponseReasoningDeadline.Reason.ACTIVATED)
                .build()

        assertThat(responseReasoningDeadline.id()).contains("id")
        assertThat(responseReasoningDeadline.deadline()).contains("Z")
        assertThat(responseReasoningDeadline.reason())
            .contains(ResponseReasoningDeadline.Reason.ACTIVATED)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseReasoningDeadline =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReasoningDeadline),
                jacksonTypeRef<ResponseReasoningDeadline>(),
            )

        assertThat(roundtrippedResponseReasoningDeadline).isEqualTo(responseReasoningDeadline)
    }
}
