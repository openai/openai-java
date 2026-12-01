// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HealthAlertResolvedWebhookEventTest {

    @Test
    fun createAndRoundtrip() {
        val healthAlertResolvedWebhookEvent =
            HealthAlertResolvedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(HealthAlertResolvedWebhookEvent.Data.builder().id("id").build())
                .build()

        assertThat(healthAlertResolvedWebhookEvent.id()).isEqualTo("id")
        assertThat(healthAlertResolvedWebhookEvent.createdAt()).isEqualTo(0L)
        assertThat(healthAlertResolvedWebhookEvent.data())
            .isEqualTo(HealthAlertResolvedWebhookEvent.Data.builder().id("id").build())

        val jsonMapper = jsonMapper()

        val roundtrippedHealthAlertResolvedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(healthAlertResolvedWebhookEvent),
                jacksonTypeRef<HealthAlertResolvedWebhookEvent>(),
            )

        assertThat(roundtrippedHealthAlertResolvedWebhookEvent)
            .isEqualTo(healthAlertResolvedWebhookEvent)
    }
}
