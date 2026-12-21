// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookEndpointTest {

    @Test
    fun createAndRoundtrip() {
        val organizationWebhookEndpoint =
            OrganizationWebhookEndpoint.builder()
                .id("id")
                .createdAt(0L)
                .addEventType("string")
                .name("name")
                .signingSecretHint("signing_secret_hint")
                .updatedAt(0L)
                .url("url")
                .build()

        assertThat(organizationWebhookEndpoint.id()).contains("id")
        assertThat(organizationWebhookEndpoint.createdAt()).contains(0L)
        assertThat(organizationWebhookEndpoint.eventTypes().getOrNull()).containsExactly("string")
        assertThat(organizationWebhookEndpoint.name()).contains("name")
        assertThat(organizationWebhookEndpoint.signingSecretHint()).contains("signing_secret_hint")
        assertThat(organizationWebhookEndpoint.updatedAt()).contains(0L)
        assertThat(organizationWebhookEndpoint.url()).contains("url")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationWebhookEndpoint =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationWebhookEndpoint),
                jacksonTypeRef<OrganizationWebhookEndpoint>(),
            )

        assertThat(roundtrippedOrganizationWebhookEndpoint).isEqualTo(organizationWebhookEndpoint)
    }
}
