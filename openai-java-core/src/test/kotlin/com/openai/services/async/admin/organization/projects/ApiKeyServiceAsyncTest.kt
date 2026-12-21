// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.projects.apikeys.ApiKeyDeleteParams
import com.openai.models.admin.organization.projects.apikeys.ApiKeyRetrieveParams
import com.openai.models.admin.organization.projects.apikeys.ApiKeyUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ApiKeyServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeyServiceAsync = client.admin().organization().projects().apiKeys()

        val projectApiKeyFuture =
            apiKeyServiceAsync.retrieve(
                ApiKeyRetrieveParams.builder()
                    .projectId("project_id")
                    .apiKeyId("api_key_id")
                    .includeDisabled(true)
                    .build()
            )

        val projectApiKey = projectApiKeyFuture.get()
        projectApiKey.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeyServiceAsync = client.admin().organization().projects().apiKeys()

        val projectApiKeyFuture =
            apiKeyServiceAsync.update(
                ApiKeyUpdateParams.builder()
                    .projectId("project_id")
                    .apiKeyId("api_key_id")
                    .expiresInSeconds(1L)
                    .addScope("api.all.read")
                    .spendLimit(ApiKeyUpdateParams.SpendLimit.builder().thresholdAmount(1L).build())
                    .build()
            )

        val projectApiKey = projectApiKeyFuture.get()
        projectApiKey.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeyServiceAsync = client.admin().organization().projects().apiKeys()

        val pageFuture = apiKeyServiceAsync.list("project_id")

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
        val apiKeyServiceAsync = client.admin().organization().projects().apiKeys()

        val apiKeyFuture =
            apiKeyServiceAsync.delete(
                ApiKeyDeleteParams.builder().projectId("project_id").apiKeyId("api_key_id").build()
            )

        val apiKey = apiKeyFuture.get()
        apiKey.validate()
    }
}
