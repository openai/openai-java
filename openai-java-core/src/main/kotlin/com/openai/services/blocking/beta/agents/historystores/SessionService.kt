// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.historystores

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.historystores.sessions.SessionListPage
import com.openai.models.beta.agents.historystores.sessions.SessionListParams
import java.util.function.Consumer

interface SessionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SessionService

    /** List sessions enrolled in a history store. */
    fun list(storeId: String): SessionListPage = list(storeId, SessionListParams.none())

    /** @see list */
    fun list(
        storeId: String,
        params: SessionListParams = SessionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SessionListPage = list(params.toBuilder().storeId(storeId).build(), requestOptions)

    /** @see list */
    fun list(
        storeId: String,
        params: SessionListParams = SessionListParams.none(),
    ): SessionListPage = list(storeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: SessionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SessionListPage

    /** @see list */
    fun list(params: SessionListParams): SessionListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(storeId: String, requestOptions: RequestOptions): SessionListPage =
        list(storeId, SessionListParams.none(), requestOptions)

    /** A view of [SessionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): SessionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /agents/history_stores/{store_id}/sessions`, but is
         * otherwise the same as [SessionService.list].
         */
        @MustBeClosed
        fun list(storeId: String): HttpResponseFor<SessionListPage> =
            list(storeId, SessionListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            storeId: String,
            params: SessionListParams = SessionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SessionListPage> =
            list(params.toBuilder().storeId(storeId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            storeId: String,
            params: SessionListParams = SessionListParams.none(),
        ): HttpResponseFor<SessionListPage> = list(storeId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: SessionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SessionListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: SessionListParams): HttpResponseFor<SessionListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            storeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SessionListPage> =
            list(storeId, SessionListParams.none(), requestOptions)
    }
}
