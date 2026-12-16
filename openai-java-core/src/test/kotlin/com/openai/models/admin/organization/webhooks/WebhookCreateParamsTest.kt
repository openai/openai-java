// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookCreateParamsTest {

    @Test
    fun create() {
        WebhookCreateParams.builder()
            .addEventType("safety.warning_issued")
            .name("Safety warnings")
            .url("https://example.com/openai/webhooks")
            .build()
    }

    @Test
    fun body() {
        val params =
            WebhookCreateParams.builder()
                .addEventType("safety.warning_issued")
                .name("Safety warnings")
                .url("https://example.com/openai/webhooks")
                .build()

        val body = params._body()

        assertThat(body.eventTypesOrThrow()).containsExactly("safety.warning_issued")
        assertThat(body.nameOrThrow()).isEqualTo("Safety warnings")
        assertThat(body.urlOrThrow()).isEqualTo("https://example.com/openai/webhooks")
    }
}
