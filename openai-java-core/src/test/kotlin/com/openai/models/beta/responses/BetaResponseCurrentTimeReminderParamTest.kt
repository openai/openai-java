// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseCurrentTimeReminderParamTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseCurrentTimeReminderParam =
            BetaResponseCurrentTimeReminderParam.builder()
                .id("ctr_123")
                .currentTime("+00:00")
                .build()

        assertThat(betaResponseCurrentTimeReminderParam.id()).contains("ctr_123")
        assertThat(betaResponseCurrentTimeReminderParam.currentTime()).contains("+00:00")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseCurrentTimeReminderParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseCurrentTimeReminderParam),
                jacksonTypeRef<BetaResponseCurrentTimeReminderParam>(),
            )

        assertThat(roundtrippedBetaResponseCurrentTimeReminderParam)
            .isEqualTo(betaResponseCurrentTimeReminderParam)
    }
}
