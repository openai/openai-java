// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.memorystores

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.memorystores.notes.MemoryNote
import com.openai.models.beta.agents.memorystores.notes.MemoryNoteDeleted
import com.openai.models.beta.agents.memorystores.notes.NoteCreateParams
import com.openai.models.beta.agents.memorystores.notes.NoteDeleteParams
import com.openai.models.beta.agents.memorystores.notes.NoteListPage
import com.openai.models.beta.agents.memorystores.notes.NoteListParams
import com.openai.models.beta.agents.memorystores.notes.NoteRetrieveParams
import com.openai.models.beta.agents.memorystores.notes.NoteUpdateParams
import java.util.function.Consumer

interface NoteService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NoteService

    /** Create a memory note. */
    fun create(storeId: String, params: NoteCreateParams): MemoryNote =
        create(storeId, params, RequestOptions.none())

    /** @see create */
    fun create(
        storeId: String,
        params: NoteCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote = create(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see create */
    fun create(params: NoteCreateParams): MemoryNote = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: NoteCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote

    /** Retrieve a memory note. */
    fun retrieve(noteId: String, params: NoteRetrieveParams): MemoryNote =
        retrieve(noteId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        noteId: String,
        params: NoteRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote = retrieve(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: NoteRetrieveParams): MemoryNote = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NoteRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote

    /** Update a memory note. */
    fun update(noteId: String, params: NoteUpdateParams): MemoryNote =
        update(noteId, params, RequestOptions.none())

    /** @see update */
    fun update(
        noteId: String,
        params: NoteUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote = update(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see update */
    fun update(params: NoteUpdateParams): MemoryNote = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: NoteUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNote

    /** List memory notes. */
    fun list(storeId: String): NoteListPage = list(storeId, NoteListParams.none())

    /** @see list */
    fun list(
        storeId: String,
        params: NoteListParams = NoteListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NoteListPage = list(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see list */
    fun list(storeId: String, params: NoteListParams = NoteListParams.none()): NoteListPage =
        list(storeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: NoteListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NoteListPage

    /** @see list */
    fun list(params: NoteListParams): NoteListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(storeId: String, requestOptions: RequestOptions): NoteListPage =
        list(storeId, NoteListParams.none(), requestOptions)

    /** Delete a memory note. */
    fun delete(noteId: String, params: NoteDeleteParams): MemoryNoteDeleted =
        delete(noteId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        noteId: String,
        params: NoteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNoteDeleted = delete(params.toBuilder().noteId(noteId).build(), requestOptions)

    /** @see delete */
    fun delete(params: NoteDeleteParams): MemoryNoteDeleted = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: NoteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryNoteDeleted

    /** A view of [NoteService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): NoteService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}/notes`, but is
         * otherwise the same as [NoteService.create].
         */
        @MustBeClosed
        fun create(storeId: String, params: NoteCreateParams): HttpResponseFor<MemoryNote> =
            create(storeId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            storeId: String,
            params: NoteCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote> =
            create(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: NoteCreateParams): HttpResponseFor<MemoryNote> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: NoteCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote>

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}/notes/{note_id}`,
         * but is otherwise the same as [NoteService.retrieve].
         */
        @MustBeClosed
        fun retrieve(noteId: String, params: NoteRetrieveParams): HttpResponseFor<MemoryNote> =
            retrieve(noteId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            noteId: String,
            params: NoteRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote> =
            retrieve(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: NoteRetrieveParams): HttpResponseFor<MemoryNote> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NoteRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote>

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}/notes/{note_id}`,
         * but is otherwise the same as [NoteService.update].
         */
        @MustBeClosed
        fun update(noteId: String, params: NoteUpdateParams): HttpResponseFor<MemoryNote> =
            update(noteId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            noteId: String,
            params: NoteUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote> =
            update(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: NoteUpdateParams): HttpResponseFor<MemoryNote> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: NoteUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNote>

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}/notes`, but is
         * otherwise the same as [NoteService.list].
         */
        @MustBeClosed
        fun list(storeId: String): HttpResponseFor<NoteListPage> =
            list(storeId, NoteListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            storeId: String,
            params: NoteListParams = NoteListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NoteListPage> =
            list(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            storeId: String,
            params: NoteListParams = NoteListParams.none(),
        ): HttpResponseFor<NoteListPage> = list(storeId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: NoteListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NoteListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: NoteListParams): HttpResponseFor<NoteListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(storeId: String, requestOptions: RequestOptions): HttpResponseFor<NoteListPage> =
            list(storeId, NoteListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agents/memory_stores/{store_id}/notes/{note_id}`, but is otherwise the same as
         * [NoteService.delete].
         */
        @MustBeClosed
        fun delete(noteId: String, params: NoteDeleteParams): HttpResponseFor<MemoryNoteDeleted> =
            delete(noteId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            noteId: String,
            params: NoteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNoteDeleted> =
            delete(params.toBuilder().noteId(noteId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: NoteDeleteParams): HttpResponseFor<MemoryNoteDeleted> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: NoteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryNoteDeleted>
    }
}
