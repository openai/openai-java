// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.memorystores

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.beta.agents.memorystores.notes.NoteCreateParams
import com.openai.models.beta.agents.memorystores.notes.NoteDeleteParams
import com.openai.models.beta.agents.memorystores.notes.NoteRetrieveParams
import com.openai.models.beta.agents.memorystores.notes.NoteUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class NoteServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteServiceAsync = client.beta().agents().memoryStores().notes()

        val memoryNoteFuture =
            noteServiceAsync.create(
                NoteCreateParams.builder()
                    .storeId("store_id")
                    .content("content")
                    .path("path")
                    .build()
            )

        val memoryNote = memoryNoteFuture.get()
        memoryNote.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteServiceAsync = client.beta().agents().memoryStores().notes()

        val memoryNoteFuture =
            noteServiceAsync.retrieve(
                NoteRetrieveParams.builder().storeId("store_id").noteId("note_id").build()
            )

        val memoryNote = memoryNoteFuture.get()
        memoryNote.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteServiceAsync = client.beta().agents().memoryStores().notes()

        val memoryNoteFuture =
            noteServiceAsync.update(
                NoteUpdateParams.builder()
                    .storeId("store_id")
                    .noteId("note_id")
                    .content("content")
                    .expectedRevision(0L)
                    .build()
            )

        val memoryNote = memoryNoteFuture.get()
        memoryNote.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteServiceAsync = client.beta().agents().memoryStores().notes()

        val pageFuture = noteServiceAsync.list("store_id")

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
        val noteServiceAsync = client.beta().agents().memoryStores().notes()

        val memoryNoteDeletedFuture =
            noteServiceAsync.delete(
                NoteDeleteParams.builder()
                    .storeId("store_id")
                    .noteId("note_id")
                    .expectedRevision(0L)
                    .build()
            )

        val memoryNoteDeleted = memoryNoteDeletedFuture.get()
        memoryNoteDeleted.validate()
    }
}
