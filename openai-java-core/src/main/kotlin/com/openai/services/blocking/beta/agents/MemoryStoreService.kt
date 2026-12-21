// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.memorystores.MemoryStore
import com.openai.models.beta.agents.memorystores.MemoryStoreCreateParams
import com.openai.models.beta.agents.memorystores.MemoryStoreListPage
import com.openai.models.beta.agents.memorystores.MemoryStoreListParams
import com.openai.models.beta.agents.memorystores.MemoryStoreRetrieveParams
import com.openai.models.beta.agents.memorystores.MemoryStoreUpdateParams
import com.openai.services.blocking.beta.agents.memorystores.NoteService
import java.util.function.Consumer

interface MemoryStoreService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemoryStoreService

    fun notes(): NoteService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Create a memory store. */
    fun create(): MemoryStore = create(MemoryStoreCreateParams.none())

    /** @see create */
    fun create(
        params: MemoryStoreCreateParams = MemoryStoreCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStore

    /** @see create */
    fun create(params: MemoryStoreCreateParams = MemoryStoreCreateParams.none()): MemoryStore =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): MemoryStore =
        create(MemoryStoreCreateParams.none(), requestOptions)

    /** Retrieve a memory store. */
    fun retrieve(storeId: String): MemoryStore = retrieve(storeId, MemoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStore = retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
    ): MemoryStore = retrieve(storeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: MemoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStore

    /** @see retrieve */
    fun retrieve(params: MemoryStoreRetrieveParams): MemoryStore =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(storeId: String, requestOptions: RequestOptions): MemoryStore =
        retrieve(storeId, MemoryStoreRetrieveParams.none(), requestOptions)

    /** Update a memory store. */
    fun update(storeId: String): MemoryStore = update(storeId, MemoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        storeId: String,
        params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStore = update(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see update */
    fun update(
        storeId: String,
        params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
    ): MemoryStore = update(storeId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: MemoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStore

    /** @see update */
    fun update(params: MemoryStoreUpdateParams): MemoryStore = update(params, RequestOptions.none())

    /** @see update */
    fun update(storeId: String, requestOptions: RequestOptions): MemoryStore =
        update(storeId, MemoryStoreUpdateParams.none(), requestOptions)

    /** List memory stores. */
    fun list(): MemoryStoreListPage = list(MemoryStoreListParams.none())

    /** @see list */
    fun list(
        params: MemoryStoreListParams = MemoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MemoryStoreListPage

    /** @see list */
    fun list(params: MemoryStoreListParams = MemoryStoreListParams.none()): MemoryStoreListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): MemoryStoreListPage =
        list(MemoryStoreListParams.none(), requestOptions)

    /**
     * A view of [MemoryStoreService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemoryStoreService.WithRawResponse

        fun notes(): NoteService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores`, but is otherwise the same
         * as [MemoryStoreService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<MemoryStore> = create(MemoryStoreCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: MemoryStoreCreateParams = MemoryStoreCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStore>

        /** @see create */
        @MustBeClosed
        fun create(
            params: MemoryStoreCreateParams = MemoryStoreCreateParams.none()
        ): HttpResponseFor<MemoryStore> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<MemoryStore> =
            create(MemoryStoreCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}`, but is otherwise
         * the same as [MemoryStoreService.retrieve].
         */
        @MustBeClosed
        fun retrieve(storeId: String): HttpResponseFor<MemoryStore> =
            retrieve(storeId, MemoryStoreRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStore> =
            retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
        ): HttpResponseFor<MemoryStore> = retrieve(storeId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStore>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: MemoryStoreRetrieveParams): HttpResponseFor<MemoryStore> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> =
            retrieve(storeId, MemoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}`, but is otherwise
         * the same as [MemoryStoreService.update].
         */
        @MustBeClosed
        fun update(storeId: String): HttpResponseFor<MemoryStore> =
            update(storeId, MemoryStoreUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            storeId: String,
            params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStore> =
            update(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            storeId: String,
            params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
        ): HttpResponseFor<MemoryStore> = update(storeId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStore>

        /** @see update */
        @MustBeClosed
        fun update(params: MemoryStoreUpdateParams): HttpResponseFor<MemoryStore> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(storeId: String, requestOptions: RequestOptions): HttpResponseFor<MemoryStore> =
            update(storeId, MemoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores`, but is otherwise the same as
         * [MemoryStoreService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<MemoryStoreListPage> = list(MemoryStoreListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: MemoryStoreListParams = MemoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MemoryStoreListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: MemoryStoreListParams = MemoryStoreListParams.none()
        ): HttpResponseFor<MemoryStoreListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<MemoryStoreListPage> =
            list(MemoryStoreListParams.none(), requestOptions)
    }
}
