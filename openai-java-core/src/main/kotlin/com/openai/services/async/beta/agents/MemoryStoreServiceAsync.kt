// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.memorystores.MemoryStore
import com.openai.models.beta.agents.memorystores.MemoryStoreCreateParams
import com.openai.models.beta.agents.memorystores.MemoryStoreListPageAsync
import com.openai.models.beta.agents.memorystores.MemoryStoreListParams
import com.openai.models.beta.agents.memorystores.MemoryStoreRetrieveParams
import com.openai.models.beta.agents.memorystores.MemoryStoreUpdateParams
import com.openai.services.async.beta.agents.memorystores.NoteServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface MemoryStoreServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemoryStoreServiceAsync

    fun notes(): NoteServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Create a memory store. */
    fun create(): CompletableFuture<MemoryStore> = create(MemoryStoreCreateParams.none())

    /** @see create */
    fun create(
        params: MemoryStoreCreateParams = MemoryStoreCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStore>

    /** @see create */
    fun create(
        params: MemoryStoreCreateParams = MemoryStoreCreateParams.none()
    ): CompletableFuture<MemoryStore> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<MemoryStore> =
        create(MemoryStoreCreateParams.none(), requestOptions)

    /** Retrieve a memory store. */
    fun retrieve(storeId: String): CompletableFuture<MemoryStore> =
        retrieve(storeId, MemoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStore> =
        retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
    ): CompletableFuture<MemoryStore> = retrieve(storeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: MemoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStore>

    /** @see retrieve */
    fun retrieve(params: MemoryStoreRetrieveParams): CompletableFuture<MemoryStore> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(storeId: String, requestOptions: RequestOptions): CompletableFuture<MemoryStore> =
        retrieve(storeId, MemoryStoreRetrieveParams.none(), requestOptions)

    /** Update a memory store. */
    fun update(storeId: String): CompletableFuture<MemoryStore> =
        update(storeId, MemoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        storeId: String,
        params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStore> =
        update(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see update */
    fun update(
        storeId: String,
        params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
    ): CompletableFuture<MemoryStore> = update(storeId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: MemoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStore>

    /** @see update */
    fun update(params: MemoryStoreUpdateParams): CompletableFuture<MemoryStore> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(storeId: String, requestOptions: RequestOptions): CompletableFuture<MemoryStore> =
        update(storeId, MemoryStoreUpdateParams.none(), requestOptions)

    /** List memory stores. */
    fun list(): CompletableFuture<MemoryStoreListPageAsync> = list(MemoryStoreListParams.none())

    /** @see list */
    fun list(
        params: MemoryStoreListParams = MemoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemoryStoreListPageAsync>

    /** @see list */
    fun list(
        params: MemoryStoreListParams = MemoryStoreListParams.none()
    ): CompletableFuture<MemoryStoreListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<MemoryStoreListPageAsync> =
        list(MemoryStoreListParams.none(), requestOptions)

    /**
     * A view of [MemoryStoreServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemoryStoreServiceAsync.WithRawResponse

        fun notes(): NoteServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores`, but is otherwise the same
         * as [MemoryStoreServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<MemoryStore>> =
            create(MemoryStoreCreateParams.none())

        /** @see create */
        fun create(
            params: MemoryStoreCreateParams = MemoryStoreCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>>

        /** @see create */
        fun create(
            params: MemoryStoreCreateParams = MemoryStoreCreateParams.none()
        ): CompletableFuture<HttpResponseFor<MemoryStore>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            create(MemoryStoreCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores/{store_id}`, but is otherwise
         * the same as [MemoryStoreServiceAsync.retrieve].
         */
        fun retrieve(storeId: String): CompletableFuture<HttpResponseFor<MemoryStore>> =
            retrieve(storeId, MemoryStoreRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            params: MemoryStoreRetrieveParams = MemoryStoreRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            retrieve(storeId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>>

        /** @see retrieve */
        fun retrieve(
            params: MemoryStoreRetrieveParams
        ): CompletableFuture<HttpResponseFor<MemoryStore>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            retrieve(storeId, MemoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agents/memory_stores/{store_id}`, but is otherwise
         * the same as [MemoryStoreServiceAsync.update].
         */
        fun update(storeId: String): CompletableFuture<HttpResponseFor<MemoryStore>> =
            update(storeId, MemoryStoreUpdateParams.none())

        /** @see update */
        fun update(
            storeId: String,
            params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            update(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see update */
        fun update(
            storeId: String,
            params: MemoryStoreUpdateParams = MemoryStoreUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            update(storeId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStore>>

        /** @see update */
        fun update(
            params: MemoryStoreUpdateParams
        ): CompletableFuture<HttpResponseFor<MemoryStore>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MemoryStore>> =
            update(storeId, MemoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/memory_stores`, but is otherwise the same as
         * [MemoryStoreServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<MemoryStoreListPageAsync>> =
            list(MemoryStoreListParams.none())

        /** @see list */
        fun list(
            params: MemoryStoreListParams = MemoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemoryStoreListPageAsync>>

        /** @see list */
        fun list(
            params: MemoryStoreListParams = MemoryStoreListParams.none()
        ): CompletableFuture<HttpResponseFor<MemoryStoreListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<MemoryStoreListPageAsync>> =
            list(MemoryStoreListParams.none(), requestOptions)
    }
}
