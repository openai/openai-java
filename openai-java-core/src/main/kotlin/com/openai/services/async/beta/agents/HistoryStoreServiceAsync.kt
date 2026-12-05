// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.historystores.HistoryStore
import com.openai.models.beta.agents.historystores.HistoryStoreCreateParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleteParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleted
import com.openai.models.beta.agents.historystores.HistoryStoreListPageAsync
import com.openai.models.beta.agents.historystores.HistoryStoreListParams
import com.openai.models.beta.agents.historystores.HistoryStoreRetrieveParams
import com.openai.models.beta.agents.historystores.HistoryStoreUpdateParams
import com.openai.services.async.beta.agents.historystores.SessionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface HistoryStoreServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): HistoryStoreServiceAsync

    fun sessions(): SessionServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Create a history store. */
    fun create(): CompletableFuture<HistoryStore> = create(HistoryStoreCreateParams.none())

    /** @see create */
    fun create(
        params: HistoryStoreCreateParams = HistoryStoreCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStore>

    /** @see create */
    fun create(
        params: HistoryStoreCreateParams = HistoryStoreCreateParams.none()
    ): CompletableFuture<HistoryStore> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<HistoryStore> =
        create(HistoryStoreCreateParams.none(), requestOptions)

    /** Retrieve a history store. */
    fun retrieve(storeId: String): CompletableFuture<HistoryStore> =
        retrieve(storeId, HistoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStore> =
        retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
    ): CompletableFuture<HistoryStore> = retrieve(storeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: HistoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStore>

    /** @see retrieve */
    fun retrieve(params: HistoryStoreRetrieveParams): CompletableFuture<HistoryStore> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(storeId: String, requestOptions: RequestOptions): CompletableFuture<HistoryStore> =
        retrieve(storeId, HistoryStoreRetrieveParams.none(), requestOptions)

    /** Update a history store name or metadata. */
    fun update(storeId: String): CompletableFuture<HistoryStore> =
        update(storeId, HistoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        storeId: String,
        params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStore> =
        update(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see update */
    fun update(
        storeId: String,
        params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
    ): CompletableFuture<HistoryStore> = update(storeId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: HistoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStore>

    /** @see update */
    fun update(params: HistoryStoreUpdateParams): CompletableFuture<HistoryStore> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(storeId: String, requestOptions: RequestOptions): CompletableFuture<HistoryStore> =
        update(storeId, HistoryStoreUpdateParams.none(), requestOptions)

    /** List history stores. */
    fun list(): CompletableFuture<HistoryStoreListPageAsync> = list(HistoryStoreListParams.none())

    /** @see list */
    fun list(
        params: HistoryStoreListParams = HistoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStoreListPageAsync>

    /** @see list */
    fun list(
        params: HistoryStoreListParams = HistoryStoreListParams.none()
    ): CompletableFuture<HistoryStoreListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<HistoryStoreListPageAsync> =
        list(HistoryStoreListParams.none(), requestOptions)

    /** Delete a history store without deleting its source sessions. */
    fun delete(storeId: String): CompletableFuture<HistoryStoreDeleted> =
        delete(storeId, HistoryStoreDeleteParams.none())

    /** @see delete */
    fun delete(
        storeId: String,
        params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStoreDeleted> =
        delete(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see delete */
    fun delete(
        storeId: String,
        params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
    ): CompletableFuture<HistoryStoreDeleted> = delete(storeId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: HistoryStoreDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HistoryStoreDeleted>

    /** @see delete */
    fun delete(params: HistoryStoreDeleteParams): CompletableFuture<HistoryStoreDeleted> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        storeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<HistoryStoreDeleted> =
        delete(storeId, HistoryStoreDeleteParams.none(), requestOptions)

    /**
     * A view of [HistoryStoreServiceAsync] that provides access to raw HTTP responses for each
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
        ): HistoryStoreServiceAsync.WithRawResponse

        fun sessions(): SessionServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /agents/history_stores`, but is otherwise the same
         * as [HistoryStoreServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<HistoryStore>> =
            create(HistoryStoreCreateParams.none())

        /** @see create */
        fun create(
            params: HistoryStoreCreateParams = HistoryStoreCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>>

        /** @see create */
        fun create(
            params: HistoryStoreCreateParams = HistoryStoreCreateParams.none()
        ): CompletableFuture<HttpResponseFor<HistoryStore>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            create(HistoryStoreCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/history_stores/{store_id}`, but is otherwise
         * the same as [HistoryStoreServiceAsync.retrieve].
         */
        fun retrieve(storeId: String): CompletableFuture<HttpResponseFor<HistoryStore>> =
            retrieve(storeId, HistoryStoreRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            retrieve(storeId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: HistoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>>

        /** @see retrieve */
        fun retrieve(
            params: HistoryStoreRetrieveParams
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            retrieve(storeId, HistoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agents/history_stores/{store_id}`, but is
         * otherwise the same as [HistoryStoreServiceAsync.update].
         */
        fun update(storeId: String): CompletableFuture<HttpResponseFor<HistoryStore>> =
            update(storeId, HistoryStoreUpdateParams.none())

        /** @see update */
        fun update(
            storeId: String,
            params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            update(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see update */
        fun update(
            storeId: String,
            params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            update(storeId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: HistoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStore>>

        /** @see update */
        fun update(
            params: HistoryStoreUpdateParams
        ): CompletableFuture<HttpResponseFor<HistoryStore>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HistoryStore>> =
            update(storeId, HistoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/history_stores`, but is otherwise the same
         * as [HistoryStoreServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<HistoryStoreListPageAsync>> =
            list(HistoryStoreListParams.none())

        /** @see list */
        fun list(
            params: HistoryStoreListParams = HistoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStoreListPageAsync>>

        /** @see list */
        fun list(
            params: HistoryStoreListParams = HistoryStoreListParams.none()
        ): CompletableFuture<HttpResponseFor<HistoryStoreListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<HistoryStoreListPageAsync>> =
            list(HistoryStoreListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agents/history_stores/{store_id}`, but is
         * otherwise the same as [HistoryStoreServiceAsync.delete].
         */
        fun delete(storeId: String): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>> =
            delete(storeId, HistoryStoreDeleteParams.none())

        /** @see delete */
        fun delete(
            storeId: String,
            params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>> =
            delete(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see delete */
        fun delete(
            storeId: String,
            params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>> =
            delete(storeId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: HistoryStoreDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>>

        /** @see delete */
        fun delete(
            params: HistoryStoreDeleteParams
        ): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HistoryStoreDeleted>> =
            delete(storeId, HistoryStoreDeleteParams.none(), requestOptions)
    }
}
