// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.sessions

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluation
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPageAsync
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface OutcomeEvaluationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OutcomeEvaluationServiceAsync

    /** Returns one evaluation and its latest status. */
    fun retrieve(
        evaluationId: String,
        params: OutcomeEvaluationRetrieveParams,
    ): CompletableFuture<OutcomeEvaluation> = retrieve(evaluationId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        evaluationId: String,
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OutcomeEvaluation> =
        retrieve(params.toBuilder().evaluationId(evaluationId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: OutcomeEvaluationRetrieveParams): CompletableFuture<OutcomeEvaluation> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OutcomeEvaluation>

    /** Lists evaluations in turn order, including pending evaluations. */
    fun list(
        outcomeId: String,
        params: OutcomeEvaluationListParams,
    ): CompletableFuture<OutcomeEvaluationListPageAsync> =
        list(outcomeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        outcomeId: String,
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OutcomeEvaluationListPageAsync> =
        list(params.toBuilder().outcomeId(outcomeId).build(), requestOptions)

    /** @see list */
    fun list(
        params: OutcomeEvaluationListParams
    ): CompletableFuture<OutcomeEvaluationListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OutcomeEvaluationListPageAsync>

    /**
     * A view of [OutcomeEvaluationServiceAsync] that provides access to raw HTTP responses for each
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
        ): OutcomeEvaluationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations/{evaluation_id}`, but is
         * otherwise the same as [OutcomeEvaluationServiceAsync.retrieve].
         */
        fun retrieve(
            evaluationId: String,
            params: OutcomeEvaluationRetrieveParams,
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>> =
            retrieve(evaluationId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            evaluationId: String,
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>> =
            retrieve(params.toBuilder().evaluationId(evaluationId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: OutcomeEvaluationRetrieveParams
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>>

        /**
         * Returns a raw HTTP response for `get
         * /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations`, but is otherwise the
         * same as [OutcomeEvaluationServiceAsync.list].
         */
        fun list(
            outcomeId: String,
            params: OutcomeEvaluationListParams,
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>> =
            list(outcomeId, params, RequestOptions.none())

        /** @see list */
        fun list(
            outcomeId: String,
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>> =
            list(params.toBuilder().outcomeId(outcomeId).build(), requestOptions)

        /** @see list */
        fun list(
            params: OutcomeEvaluationListParams
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>>
    }
}
