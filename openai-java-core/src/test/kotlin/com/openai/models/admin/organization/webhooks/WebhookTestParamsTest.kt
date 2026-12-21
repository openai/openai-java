// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookTestParamsTest {

    @Test
    fun create() {
        WebhookTestParams.builder()
            .webhookEndpointId("whe_123")
            .eventType("safety.warning_issued")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            WebhookTestParams.builder()
                .webhookEndpointId("whe_123")
                .eventType("safety.warning_issued")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("whe_123")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            WebhookTestParams.builder()
                .webhookEndpointId("whe_123")
                .eventType("safety.warning_issued")
                .build()

        val body = params._body()

        assertThat(body.eventTypeOrThrow()).isEqualTo("safety.warning_issued")
    }
}
