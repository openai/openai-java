// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.memorystores

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.beta.agents.memorystores.notes.NoteCreateParams
import com.openai.models.beta.agents.memorystores.notes.NoteDeleteParams
import com.openai.models.beta.agents.memorystores.notes.NoteRetrieveParams
import com.openai.models.beta.agents.memorystores.notes.NoteUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class NoteServiceTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteService = client.beta().agents().memoryStores().notes()

        val memoryNote =
            noteService.create(
                NoteCreateParams.builder()
                    .storeId("store_id")
                    .content("content")
                    .path("path")
                    .build()
            )

        memoryNote.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteService = client.beta().agents().memoryStores().notes()

        val memoryNote =
            noteService.retrieve(
                NoteRetrieveParams.builder().storeId("store_id").noteId("note_id").build()
            )

        memoryNote.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteService = client.beta().agents().memoryStores().notes()

        val memoryNote =
            noteService.update(
                NoteUpdateParams.builder()
                    .storeId("store_id")
                    .noteId("note_id")
                    .content("content")
                    .expectedRevision(0L)
                    .build()
            )

        memoryNote.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteService = client.beta().agents().memoryStores().notes()

        val page = noteService.list("store_id")

        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val noteService = client.beta().agents().memoryStores().notes()

        val memoryNoteDeleted =
            noteService.delete(
                NoteDeleteParams.builder()
                    .storeId("store_id")
                    .noteId("note_id")
                    .expectedRevision(0L)
                    .build()
            )

        memoryNoteDeleted.validate()
    }
}
