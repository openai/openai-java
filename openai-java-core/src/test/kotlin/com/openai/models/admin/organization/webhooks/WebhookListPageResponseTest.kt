// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val webhookListPageResponse =
            WebhookListPageResponse.builder()
                .addData(
                    OrganizationWebhookEndpoint.builder()
                        .id("id")
                        .createdAt(0L)
                        .addEventType("string")
                        .name("name")
                        .signingSecretHint("signing_secret_hint")
                        .updatedAt(0L)
                        .url("url")
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        assertThat(webhookListPageResponse.data().getOrNull())
            .containsExactly(
                OrganizationWebhookEndpoint.builder()
                    .id("id")
                    .createdAt(0L)
                    .addEventType("string")
                    .name("name")
                    .signingSecretHint("signing_secret_hint")
                    .updatedAt(0L)
                    .url("url")
                    .build()
            )
        assertThat(webhookListPageResponse.firstId()).contains("first_id")
        assertThat(webhookListPageResponse.hasMore()).contains(true)
        assertThat(webhookListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedWebhookListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webhookListPageResponse),
                jacksonTypeRef<WebhookListPageResponse>(),
            )

        assertThat(roundtrippedWebhookListPageResponse).isEqualTo(webhookListPageResponse)
    }
}
