// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.sessions

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.checkRequired
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.http.Headers
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.parseable
import com.openai.core.prepare
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluation
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPage
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPageResponse
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class OutcomeEvaluationServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    OutcomeEvaluationService {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: OutcomeEvaluationService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): OutcomeEvaluationService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OutcomeEvaluationService =
        OutcomeEvaluationServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions,
    ): OutcomeEvaluation =
        // get /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations/{evaluation_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun list(
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions,
    ): OutcomeEvaluationListPage =
        // get /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OutcomeEvaluationService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OutcomeEvaluationService.WithRawResponse =
            OutcomeEvaluationServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OutcomeEvaluation> =
            jsonHandler(clientOptions.jsonMapper, OutcomeEvaluation::class.javaObjectType)

        override fun retrieve(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OutcomeEvaluation> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OutcomeEvaluation> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("evaluationId", params.evaluationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agents",
                        "sessions",
                        params._pathParam(0),
                        "outcomes",
                        params._pathParam(1),
                        "evaluations",
                        params._pathParam(2),
                    )
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<OutcomeEvaluationListPageResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                OutcomeEvaluationListPageResponse::class.javaObjectType,
            )

        override fun list(
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OutcomeEvaluationListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OutcomeEvaluationListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("outcomeId", params.outcomeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agents",
                        "sessions",
                        params._pathParam(0),
                        "outcomes",
                        params._pathParam(1),
                        "evaluations",
                    )
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        OutcomeEvaluationListPage.builder()
                            .service(OutcomeEvaluationServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
