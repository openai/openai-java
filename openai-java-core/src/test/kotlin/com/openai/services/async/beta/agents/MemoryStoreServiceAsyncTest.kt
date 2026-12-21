// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.core.JsonValue
import com.openai.models.beta.agents.memorystores.MemoryStoreCreateParams
import com.openai.models.beta.agents.memorystores.MemoryStoreUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class MemoryStoreServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val memoryStoreServiceAsync = client.beta().agents().memoryStores()

        val memoryStoreFuture =
            memoryStoreServiceAsync.create(
                MemoryStoreCreateParams.builder()
                    .metadata(
                        MemoryStoreCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )

        val memoryStore = memoryStoreFuture.get()
        memoryStore.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val memoryStoreServiceAsync = client.beta().agents().memoryStores()

        val memoryStoreFuture = memoryStoreServiceAsync.retrieve("store_id")

        val memoryStore = memoryStoreFuture.get()
        memoryStore.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val memoryStoreServiceAsync = client.beta().agents().memoryStores()

        val memoryStoreFuture =
            memoryStoreServiceAsync.update(
                MemoryStoreUpdateParams.builder()
                    .storeId("store_id")
                    .metadata(
                        MemoryStoreUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )

        val memoryStore = memoryStoreFuture.get()
        memoryStore.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val memoryStoreServiceAsync = client.beta().agents().memoryStores()

        val pageFuture = memoryStoreServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
