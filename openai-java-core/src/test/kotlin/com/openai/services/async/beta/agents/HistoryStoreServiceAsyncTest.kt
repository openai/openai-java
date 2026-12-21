// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.core.JsonValue
import com.openai.models.beta.agents.historystores.HistoryStoreCreateParams
import com.openai.models.beta.agents.historystores.HistoryStoreUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class HistoryStoreServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val historyStoreServiceAsync = client.beta().agents().historyStores()

        val historyStoreFuture =
            historyStoreServiceAsync.create(
                HistoryStoreCreateParams.builder()
                    .metadata(
                        HistoryStoreCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )

        val historyStore = historyStoreFuture.get()
        historyStore.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val historyStoreServiceAsync = client.beta().agents().historyStores()

        val historyStoreFuture = historyStoreServiceAsync.retrieve("store_id")

        val historyStore = historyStoreFuture.get()
        historyStore.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val historyStoreServiceAsync = client.beta().agents().historyStores()

        val historyStoreFuture =
            historyStoreServiceAsync.update(
                HistoryStoreUpdateParams.builder()
                    .storeId("store_id")
                    .metadata(
                        HistoryStoreUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .build()
            )

        val historyStore = historyStoreFuture.get()
        historyStore.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val historyStoreServiceAsync = client.beta().agents().historyStores()

        val pageFuture = historyStoreServiceAsync.list()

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
        val historyStoreServiceAsync = client.beta().agents().historyStores()

        val historyStoreDeletedFuture = historyStoreServiceAsync.delete("store_id")

        val historyStoreDeleted = historyStoreDeletedFuture.get()
        historyStoreDeleted.validate()
    }
}
