// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.sessions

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
import com.openai.core.prepareAsync
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluation
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPageAsync
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListPageResponse
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class OutcomeEvaluationServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : OutcomeEvaluationServiceAsync {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: OutcomeEvaluationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): OutcomeEvaluationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): OutcomeEvaluationServiceAsync =
        OutcomeEvaluationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: OutcomeEvaluationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OutcomeEvaluation> =
        // get /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations/{evaluation_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun list(
        params: OutcomeEvaluationListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OutcomeEvaluationListPageAsync> =
        // get /agents/sessions/{session_id}/outcomes/{outcome_id}/evaluations
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OutcomeEvaluationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OutcomeEvaluationServiceAsync.WithRawResponse =
            OutcomeEvaluationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OutcomeEvaluation> =
            jsonHandler(clientOptions.jsonMapper, OutcomeEvaluation::class.javaObjectType)

        override fun retrieve(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: OutcomeEvaluationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluation>> {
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
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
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
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>> =
            requestOptions.observeCallAsync(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: OutcomeEvaluationListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OutcomeEvaluationListPageAsync>> {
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
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                OutcomeEvaluationListPageAsync.builder()
                                    .service(OutcomeEvaluationServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }
    }
}
