// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookUpdateParamsTest {

    @Test
    fun create() {
        WebhookUpdateParams.builder()
            .webhookEndpointId("whe_123")
            .addEventType("safety.warning_issued")
            .name("Operations warnings")
            .url("https://example.com/openai/webhooks")
            .build()
    }

    @Test
    fun pathParams() {
        val params = WebhookUpdateParams.builder().webhookEndpointId("whe_123").build()

        assertThat(params._pathParam(0)).isEqualTo("whe_123")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            WebhookUpdateParams.builder()
                .webhookEndpointId("whe_123")
                .addEventType("safety.warning_issued")
                .name("Operations warnings")
                .url("https://example.com/openai/webhooks")
                .build()

        val body = params._body()

        assertThat(body.eventTypes().getOrNull()).containsExactly("safety.warning_issued")
        assertThat(body.name()).contains("Operations warnings")
        assertThat(body.url()).contains("https://example.com/openai/webhooks")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = WebhookUpdateParams.builder().webhookEndpointId("whe_123").build()

        val body = params._body()
    }
}
