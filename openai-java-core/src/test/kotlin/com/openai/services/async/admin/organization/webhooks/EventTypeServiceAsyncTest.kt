// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.webhooks

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EventTypeServiceAsyncTest {

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val eventTypeServiceAsync = client.admin().organization().webhooks().eventTypes()

        val organizationWebhookEventTypeListFuture = eventTypeServiceAsync.list()

        val organizationWebhookEventTypeList = organizationWebhookEventTypeListFuture.get()
        organizationWebhookEventTypeList.validate()
    }
}
