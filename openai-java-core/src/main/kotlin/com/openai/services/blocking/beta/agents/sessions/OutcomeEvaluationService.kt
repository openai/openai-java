// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.sessions

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluation
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPage
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import java.util.function.Consumer

interface OutcomeEvaluationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OutcomeEvaluationService

    /** Returns one evaluation and its latest status. */
    fun retrieve(evaluationId: String, params: OutcomeEvaluationRetrieveParams): OutcomeEvaluation =
        retrieve(evaluationId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        evaluationId: String,
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OutcomeEvaluation =
        retrieve(params.toBuilder().evaluationId(evaluationId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: OutcomeEvaluationRetrieveParams): OutcomeEvaluation =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OutcomeEvaluation

    /** Lists evaluations in turn order, including pending evaluations. */
    fun list(outcomeId: String, params: OutcomeEvaluationListParams): OutcomeEvaluationListPage =
        list(outcomeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        outcomeId: String,
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OutcomeEvaluationListPage =
        list(params.toBuilder().outcomeId(outcomeId).build(), requestOptions)

    /** @see list */
    fun list(params: OutcomeEvaluationListParams): OutcomeEvaluationListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OutcomeEvaluationListPage

    /**
     * A view of [OutcomeEvaluationService] that provides access to raw HTTP responses for each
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
        ): OutcomeEvaluationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations/{evaluation_id}`, but is
         * otherwise the same as [OutcomeEvaluationService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            evaluationId: String,
            params: OutcomeEvaluationRetrieveParams,
        ): HttpResponseFor<OutcomeEvaluation> =
            retrieve(evaluationId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            evaluationId: String,
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OutcomeEvaluation> =
            retrieve(params.toBuilder().evaluationId(evaluationId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: OutcomeEvaluationRetrieveParams): HttpResponseFor<OutcomeEvaluation> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OutcomeEvaluation>

        /**
         * Returns a raw HTTP response for `get
         * /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations`, but is otherwise the
         * same as [OutcomeEvaluationService.list].
         */
        @MustBeClosed
        fun list(
            outcomeId: String,
            params: OutcomeEvaluationListParams,
        ): HttpResponseFor<OutcomeEvaluationListPage> =
            list(outcomeId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            outcomeId: String,
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OutcomeEvaluationListPage> =
            list(params.toBuilder().outcomeId(outcomeId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(params: OutcomeEvaluationListParams): HttpResponseFor<OutcomeEvaluationListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OutcomeEvaluationListPage>
    }
}
