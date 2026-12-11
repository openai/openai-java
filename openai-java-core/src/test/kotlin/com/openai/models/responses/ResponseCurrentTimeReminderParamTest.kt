// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseCurrentTimeReminderParamTest {

    @Test
    fun createAndRoundtrip() {
        val responseCurrentTimeReminderParam =
            ResponseCurrentTimeReminderParam.builder().id("ctr_123").currentTime("+00:00").build()

        assertThat(responseCurrentTimeReminderParam.id()).contains("ctr_123")
        assertThat(responseCurrentTimeReminderParam.currentTime()).contains("+00:00")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseCurrentTimeReminderParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseCurrentTimeReminderParam),
                jacksonTypeRef<ResponseCurrentTimeReminderParam>(),
            )

        assertThat(roundtrippedResponseCurrentTimeReminderParam)
            .isEqualTo(responseCurrentTimeReminderParam)
    }
}
