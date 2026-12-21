// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseCurrentTimeReminderTest {

    @Test
    fun createAndRoundtrip() {
        val responseCurrentTimeReminder =
            ResponseCurrentTimeReminder.builder().id("id").currentTime("Z").build()

        assertThat(responseCurrentTimeReminder.id()).contains("id")
        assertThat(responseCurrentTimeReminder.currentTime()).contains("Z")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseCurrentTimeReminder =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseCurrentTimeReminder),
                jacksonTypeRef<ResponseCurrentTimeReminder>(),
            )

        assertThat(roundtrippedResponseCurrentTimeReminder).isEqualTo(responseCurrentTimeReminder)
    }
}
