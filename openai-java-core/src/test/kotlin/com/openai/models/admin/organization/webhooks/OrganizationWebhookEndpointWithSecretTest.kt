// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookEndpointWithSecretTest {

    @Test
    fun createAndRoundtrip() {
        val organizationWebhookEndpointWithSecret =
            OrganizationWebhookEndpointWithSecret.builder()
                .id("id")
                .createdAt(0L)
                .addEventType("string")
                .name("name")
                .signingSecret("signing_secret")
                .signingSecretHint("signing_secret_hint")
                .updatedAt(0L)
                .url("url")
                .build()

        assertThat(organizationWebhookEndpointWithSecret.id()).contains("id")
        assertThat(organizationWebhookEndpointWithSecret.createdAt()).contains(0L)
        assertThat(organizationWebhookEndpointWithSecret.eventTypes().getOrNull())
            .containsExactly("string")
        assertThat(organizationWebhookEndpointWithSecret.name()).contains("name")
        assertThat(organizationWebhookEndpointWithSecret.signingSecret()).contains("signing_secret")
        assertThat(organizationWebhookEndpointWithSecret.signingSecretHint())
            .contains("signing_secret_hint")
        assertThat(organizationWebhookEndpointWithSecret.updatedAt()).contains(0L)
        assertThat(organizationWebhookEndpointWithSecret.url()).contains("url")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationWebhookEndpointWithSecret =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationWebhookEndpointWithSecret),
                jacksonTypeRef<OrganizationWebhookEndpointWithSecret>(),
            )

        assertThat(roundtrippedOrganizationWebhookEndpointWithSecret)
            .isEqualTo(organizationWebhookEndpointWithSecret)
    }
}
