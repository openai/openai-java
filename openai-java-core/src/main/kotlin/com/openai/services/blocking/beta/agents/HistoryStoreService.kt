// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.historystores.HistoryStore
import com.openai.models.beta.agents.historystores.HistoryStoreCreateParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleteParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleted
import com.openai.models.beta.agents.historystores.HistoryStoreListPage
import com.openai.models.beta.agents.historystores.HistoryStoreListParams
import com.openai.models.beta.agents.historystores.HistoryStoreRetrieveParams
import com.openai.models.beta.agents.historystores.HistoryStoreUpdateParams
import com.openai.services.blocking.beta.agents.historystores.SessionService
import java.util.function.Consumer

interface HistoryStoreService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): HistoryStoreService

    fun sessions(): SessionService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Create a history store. */
    fun create(): HistoryStore = create(HistoryStoreCreateParams.none())

    /** @see create */
    fun create(
        params: HistoryStoreCreateParams = HistoryStoreCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStore

    /** @see create */
    fun create(params: HistoryStoreCreateParams = HistoryStoreCreateParams.none()): HistoryStore =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): HistoryStore =
        create(HistoryStoreCreateParams.none(), requestOptions)

    /** Retrieve a history store. */
    fun retrieve(storeId: String): HistoryStore =
        retrieve(storeId, HistoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStore = retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        storeId: String,
        params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
    ): HistoryStore = retrieve(storeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: HistoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStore

    /** @see retrieve */
    fun retrieve(params: HistoryStoreRetrieveParams): HistoryStore =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(storeId: String, requestOptions: RequestOptions): HistoryStore =
        retrieve(storeId, HistoryStoreRetrieveParams.none(), requestOptions)

    /** Update a history store name or metadata. */
    fun update(storeId: String): HistoryStore = update(storeId, HistoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        storeId: String,
        params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStore = update(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see update */
    fun update(
        storeId: String,
        params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
    ): HistoryStore = update(storeId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: HistoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStore

    /** @see update */
    fun update(params: HistoryStoreUpdateParams): HistoryStore =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(storeId: String, requestOptions: RequestOptions): HistoryStore =
        update(storeId, HistoryStoreUpdateParams.none(), requestOptions)

    /** List history stores. */
    fun list(): HistoryStoreListPage = list(HistoryStoreListParams.none())

    /** @see list */
    fun list(
        params: HistoryStoreListParams = HistoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStoreListPage

    /** @see list */
    fun list(params: HistoryStoreListParams = HistoryStoreListParams.none()): HistoryStoreListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): HistoryStoreListPage =
        list(HistoryStoreListParams.none(), requestOptions)

    /** Delete a history store without deleting its source sessions. */
    fun delete(storeId: String): HistoryStoreDeleted =
        delete(storeId, HistoryStoreDeleteParams.none())

    /** @see delete */
    fun delete(
        storeId: String,
        params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStoreDeleted = delete(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see delete */
    fun delete(
        storeId: String,
        params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
    ): HistoryStoreDeleted = delete(storeId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: HistoryStoreDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HistoryStoreDeleted

    /** @see delete */
    fun delete(params: HistoryStoreDeleteParams): HistoryStoreDeleted =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(storeId: String, requestOptions: RequestOptions): HistoryStoreDeleted =
        delete(storeId, HistoryStoreDeleteParams.none(), requestOptions)

    /**
     * A view of [HistoryStoreService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): HistoryStoreService.WithRawResponse

        fun sessions(): SessionService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /agents/history_stores`, but is otherwise the same
         * as [HistoryStoreService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<HistoryStore> = create(HistoryStoreCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: HistoryStoreCreateParams = HistoryStoreCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStore>

        /** @see create */
        @MustBeClosed
        fun create(
            params: HistoryStoreCreateParams = HistoryStoreCreateParams.none()
        ): HttpResponseFor<HistoryStore> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<HistoryStore> =
            create(HistoryStoreCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/history_stores/{store_id}`, but is otherwise
         * the same as [HistoryStoreService.retrieve].
         */
        @MustBeClosed
        fun retrieve(storeId: String): HttpResponseFor<HistoryStore> =
            retrieve(storeId, HistoryStoreRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStore> =
            retrieve(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            params: HistoryStoreRetrieveParams = HistoryStoreRetrieveParams.none(),
        ): HttpResponseFor<HistoryStore> = retrieve(storeId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: HistoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStore>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: HistoryStoreRetrieveParams): HttpResponseFor<HistoryStore> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            storeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> =
            retrieve(storeId, HistoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agents/history_stores/{store_id}`, but is
         * otherwise the same as [HistoryStoreService.update].
         */
        @MustBeClosed
        fun update(storeId: String): HttpResponseFor<HistoryStore> =
            update(storeId, HistoryStoreUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            storeId: String,
            params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStore> =
            update(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            storeId: String,
            params: HistoryStoreUpdateParams = HistoryStoreUpdateParams.none(),
        ): HttpResponseFor<HistoryStore> = update(storeId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: HistoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStore>

        /** @see update */
        @MustBeClosed
        fun update(params: HistoryStoreUpdateParams): HttpResponseFor<HistoryStore> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(storeId: String, requestOptions: RequestOptions): HttpResponseFor<HistoryStore> =
            update(storeId, HistoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agents/history_stores`, but is otherwise the same
         * as [HistoryStoreService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<HistoryStoreListPage> = list(HistoryStoreListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: HistoryStoreListParams = HistoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStoreListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: HistoryStoreListParams = HistoryStoreListParams.none()
        ): HttpResponseFor<HistoryStoreListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<HistoryStoreListPage> =
            list(HistoryStoreListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agents/history_stores/{store_id}`, but is
         * otherwise the same as [HistoryStoreService.delete].
         */
        @MustBeClosed
        fun delete(storeId: String): HttpResponseFor<HistoryStoreDeleted> =
            delete(storeId, HistoryStoreDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            storeId: String,
            params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStoreDeleted> =
            delete(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            storeId: String,
            params: HistoryStoreDeleteParams = HistoryStoreDeleteParams.none(),
        ): HttpResponseFor<HistoryStoreDeleted> = delete(storeId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: HistoryStoreDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HistoryStoreDeleted>

        /** @see delete */
        @MustBeClosed
        fun delete(params: HistoryStoreDeleteParams): HttpResponseFor<HistoryStoreDeleted> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            storeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStoreDeleted> =
            delete(storeId, HistoryStoreDeleteParams.none(), requestOptions)
    }
}
