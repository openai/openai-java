// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HealthAlertTriggeredWebhookEventTest {

    @Test
    fun createAndRoundtrip() {
        val healthAlertTriggeredWebhookEvent =
            HealthAlertTriggeredWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(HealthAlertTriggeredWebhookEvent.Data.builder().id("id").build())
                .build()

        assertThat(healthAlertTriggeredWebhookEvent.id()).isEqualTo("id")
        assertThat(healthAlertTriggeredWebhookEvent.createdAt()).isEqualTo(0L)
        assertThat(healthAlertTriggeredWebhookEvent.data())
            .isEqualTo(HealthAlertTriggeredWebhookEvent.Data.builder().id("id").build())

        val jsonMapper = jsonMapper()

        val roundtrippedHealthAlertTriggeredWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(healthAlertTriggeredWebhookEvent),
                jacksonTypeRef<HealthAlertTriggeredWebhookEvent>(),
            )

        assertThat(roundtrippedHealthAlertTriggeredWebhookEvent)
            .isEqualTo(healthAlertTriggeredWebhookEvent)
    }
}
