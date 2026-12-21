// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.webhooks.WebhookCreateParams
import com.openai.models.admin.organization.webhooks.WebhookRotateSecretParams
import com.openai.models.admin.organization.webhooks.WebhookTestParams
import com.openai.models.admin.organization.webhooks.WebhookUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class WebhookServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookEndpointWithSecretFuture =
            webhookServiceAsync.create(
                WebhookCreateParams.builder()
                    .addEventType("safety.warning_issued")
                    .name("Safety warnings")
                    .url("https://example.com/openai/webhooks")
                    .build()
            )

        val organizationWebhookEndpointWithSecret =
            organizationWebhookEndpointWithSecretFuture.get()
        organizationWebhookEndpointWithSecret.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookEndpointFuture = webhookServiceAsync.retrieve("whe_123")

        val organizationWebhookEndpoint = organizationWebhookEndpointFuture.get()
        organizationWebhookEndpoint.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookEndpointFuture =
            webhookServiceAsync.update(
                WebhookUpdateParams.builder()
                    .webhookEndpointId("whe_123")
                    .addEventType("safety.warning_issued")
                    .name("Operations warnings")
                    .url("https://example.com/openai/webhooks")
                    .build()
            )

        val organizationWebhookEndpoint = organizationWebhookEndpointFuture.get()
        organizationWebhookEndpoint.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val pageFuture = webhookServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookDeletionFuture = webhookServiceAsync.delete("whe_123")

        val organizationWebhookDeletion = organizationWebhookDeletionFuture.get()
        organizationWebhookDeletion.validate()
    }

    @Test
    fun rotateSecret() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookEndpointWithSecretFuture =
            webhookServiceAsync.rotateSecret(
                WebhookRotateSecretParams.builder()
                    .webhookEndpointId("whe_123")
                    .keepOldSecretActiveFor24Hours(true)
                    .build()
            )

        val organizationWebhookEndpointWithSecret =
            organizationWebhookEndpointWithSecretFuture.get()
        organizationWebhookEndpointWithSecret.validate()
    }

    @Test
    fun test() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val webhookServiceAsync = client.admin().organization().webhooks()

        val organizationWebhookTestResultFuture =
            webhookServiceAsync.test(
                WebhookTestParams.builder()
                    .webhookEndpointId("whe_123")
                    .eventType("safety.warning_issued")
                    .build()
            )

        val organizationWebhookTestResult = organizationWebhookTestResultFuture.get()
        organizationWebhookTestResult.validate()
    }
}
