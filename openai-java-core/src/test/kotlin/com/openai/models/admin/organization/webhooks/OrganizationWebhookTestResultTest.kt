// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookTestResultTest {

    @Test
    fun createAndRoundtrip() {
        val organizationWebhookTestResult =
            OrganizationWebhookTestResult.builder()
                .eventType("event_type")
                .statusCode(0L)
                .webhookEndpointId("webhook_endpoint_id")
                .build()

        assertThat(organizationWebhookTestResult.eventType()).contains("event_type")
        assertThat(organizationWebhookTestResult.statusCode()).contains(0L)
        assertThat(organizationWebhookTestResult.webhookEndpointId())
            .contains("webhook_endpoint_id")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationWebhookTestResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationWebhookTestResult),
                jacksonTypeRef<OrganizationWebhookTestResult>(),
            )

        assertThat(roundtrippedOrganizationWebhookTestResult)
            .isEqualTo(organizationWebhookTestResult)
    }
}
