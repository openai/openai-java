// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.memorystores

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.memorystores.notes.MemoryNote
import com.openai.models.beta.agents.memorystores.notes.MemoryNoteDeleted
import com.openai.models.beta.agents.memorystores.notes.NoteCreateParams
import com.openai.models.beta.agents.memorystores.notes.NoteDeleteParams
import com.openai.models.beta.agents.memorystores.notes.NoteListPageAsync
import com.openai.models.beta.agents.memorystores.notes.NoteListParams
import com.openai.models.beta.agents.memorystores.notes.NoteRetrieveParams
import com.openai.models.beta.agents.memorystores.notes.NoteUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface NoteServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NoteServiceAsync

    /** Create a memory note. */
    fun create(storeId: String, params: NoteCreateParams): CompletableFuture<MemoryNote> =
        create(storeId, params, RequestOptions.none())

    /** @see create */
    fun create(
        storeId: String,
        params: NoteCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote> =
        create(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see create */
    fun create(params: NoteCreateParams): CompletableFuture<MemoryNote> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: NoteCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote>

    /** Retrieve a memory note. */
    fun retrieve(noteId: String, params: NoteRetrieveParams): CompletableFuture<MemoryNote> =
        retrieve(noteId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        noteId: String,
        params: NoteRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote> =
        retrieve(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: NoteRetrieveParams): CompletableFuture<MemoryNote> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NoteRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote>

    /** Update a memory note. */
    fun update(noteId: String, params: NoteUpdateParams): CompletableFuture<MemoryNote> =
        update(noteId, params, RequestOptions.none())

    /** @see update */
    fun update(
        noteId: String,
        params: NoteUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote> =
        update(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see update */
    fun update(params: NoteUpdateParams): CompletableFuture<MemoryNote> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: NoteUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNote>

    /** List memory notes. */
    fun list(storeId: String): CompletableFuture<NoteListPageAsync> =
        list(storeId, NoteListParams.none())

    /** @see list */
    fun list(
        storeId: String,
        params: NoteListParams = NoteListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NoteListPageAsync> =
        list(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see list */
    fun list(
        storeId: String,
        params: NoteListParams = NoteListParams.none(),
    ): CompletableFuture<NoteListPageAsync> = list(storeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: NoteListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NoteListPageAsync>

    /** @see list */
    fun list(params: NoteListParams): CompletableFuture<NoteListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        storeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<NoteListPageAsync> = list(storeId, NoteListParams.none(), requestOptions)

    /** Delete a memory note. */
    fun delete(noteId: String, params: NoteDeleteParams): CompletableFuture<MemoryNoteDeleted> =
        delete(noteId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        noteId: String,
        params: NoteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNoteDeleted> =
        delete(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see delete */
    fun delete(params: NoteDeleteParams): CompletableFuture<MemoryNoteDeleted> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: NoteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryNoteDeleted>

    /** A view of [NoteServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): NoteServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}/notes`, but is
         * otherwise the same as [NoteServiceAsync.create].
         */
        fun create(
            storeId: String,
            params: NoteCreateParams,
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            create(storeId, params, RequestOptions.none())

        /** @see create */
        fun create(
            storeId: String,
            params: NoteCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            create(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see create */
        fun create(params: NoteCreateParams): CompletableFuture<HttpResponseFor<MemoryNote>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: NoteCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>>

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}/notes/{note_id}`,
         * but is otherwise the same as [NoteServiceAsync.retrieve].
         */
        fun retrieve(
            noteId: String,
            params: NoteRetrieveParams,
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            retrieve(noteId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            noteId: String,
            params: NoteRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            retrieve(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(params: NoteRetrieveParams): CompletableFuture<HttpResponseFor<MemoryNote>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: NoteRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>>

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}/notes/{note_id}`,
         * but is otherwise the same as [NoteServiceAsync.update].
         */
        fun update(
            noteId: String,
            params: NoteUpdateParams,
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            update(noteId, params, RequestOptions.none())

        /** @see update */
        fun update(
            noteId: String,
            params: NoteUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>> =
            update(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see update */
        fun update(params: NoteUpdateParams): CompletableFuture<HttpResponseFor<MemoryNote>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: NoteUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNote>>

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}/notes`, but is
         * otherwise the same as [NoteServiceAsync.list].
         */
        fun list(storeId: String): CompletableFuture<HttpResponseFor<NoteListPageAsync>> =
            list(storeId, NoteListParams.none())

        /** @see list */
        fun list(
            storeId: String,
            params: NoteListParams = NoteListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NoteListPageAsync>> =
            list(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see list */
        fun list(
            storeId: String,
            params: NoteListParams = NoteListParams.none(),
        ): CompletableFuture<HttpResponseFor<NoteListPageAsync>> =
            list(storeId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: NoteListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NoteListPageAsync>>

        /** @see list */
        fun list(params: NoteListParams): CompletableFuture<HttpResponseFor<NoteListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NoteListPageAsync>> =
            list(storeId, NoteListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agents/memory_stores/{store_id}/notes/{note_id}`, but is otherwise the same as
         * [NoteServiceAsync.delete].
         */
        fun delete(
            noteId: String,
            params: NoteDeleteParams,
        ): CompletableFuture<HttpResponseFor<MemoryNoteDeleted>> =
            delete(noteId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            noteId: String,
            params: NoteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNoteDeleted>> =
            delete(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: NoteDeleteParams
        ): CompletableFuture<HttpResponseFor<MemoryNoteDeleted>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: NoteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryNoteDeleted>>
    }
}
