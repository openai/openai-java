// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.historystores

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.historystores.sessions.SessionListPageAsync
import com.openai.models.beta.agents.historystores.sessions.SessionListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface SessionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SessionServiceAsync

    /** List sessions enrolled in a history store. */
    fun list(storeId: String): CompletableFuture<SessionListPageAsync> =
        list(storeId, SessionListParams.none())

    /** @see list */
    fun list(
        storeId: String,
        params: SessionListParams = SessionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SessionListPageAsync> =
        list(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see list */
    fun list(
        storeId: String,
        params: SessionListParams = SessionListParams.none(),
    ): CompletableFuture<SessionListPageAsync> = list(storeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: SessionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SessionListPageAsync>

    /** @see list */
    fun list(params: SessionListParams): CompletableFuture<SessionListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        storeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SessionListPageAsync> =
        list(storeId, SessionListParams.none(), requestOptions)

    /**
     * A view of [SessionServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SessionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /agents/history_stores/{store_id}/sessions`, but is
         * otherwise the same as [SessionServiceAsync.list].
         */
        fun list(storeId: String): CompletableFuture<HttpResponseFor<SessionListPageAsync>> =
            list(storeId, SessionListParams.none())

        /** @see list */
        fun list(
            storeId: String,
            params: SessionListParams = SessionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SessionListPageAsync>> =
            list(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see list */
        fun list(
            storeId: String,
            params: SessionListParams = SessionListParams.none(),
        ): CompletableFuture<HttpResponseFor<SessionListPageAsync>> =
            list(storeId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: SessionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SessionListPageAsync>>

        /** @see list */
        fun list(
            params: SessionListParams
        ): CompletableFuture<HttpResponseFor<SessionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            storeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SessionListPageAsync>> =
            list(storeId, SessionListParams.none(), requestOptions)
    }
}
