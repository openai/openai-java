// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.finetuning.alpha

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.json
import com.openai.core.http.parseable
import com.openai.core.prepareAsync
import com.openai.models.finetuning.alpha.graders.GraderRunParams
import com.openai.models.finetuning.alpha.graders.GraderRunResponse
import com.openai.models.finetuning.alpha.graders.GraderValidateParams
import com.openai.models.finetuning.alpha.graders.GraderValidateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
class GraderServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    GraderServiceAsync {

    private val withRawResponse: GraderServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): GraderServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): GraderServiceAsync =
        GraderServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    @Deprecated("deprecated")
    override fun run(
        params: GraderRunParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<GraderRunResponse> =
        // post /fine_tuning/alpha/graders/run
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().run(params, requestOptions).thenApply { it.parse() }
        }

    @Deprecated("deprecated")
    override fun validate(
        params: GraderValidateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<GraderValidateResponse> =
        // post /fine_tuning/alpha/graders/validate
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().validate(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        GraderServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GraderServiceAsync.WithRawResponse =
            GraderServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val runHandler: Handler<GraderRunResponse> =
            jsonHandler(clientOptions.jsonMapper, GraderRunResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun run(
            params: GraderRunParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GraderRunResponse>> =
            requestOptions.observeCallAsync(clientOptions) { runRaw(params, it) }

        private fun runRaw(
            params: GraderRunParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GraderRunResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "alpha", "graders", "run")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            .use { runHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val validateHandler: Handler<GraderValidateResponse> =
            jsonHandler(clientOptions.jsonMapper, GraderValidateResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun validate(
            params: GraderValidateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GraderValidateResponse>> =
            requestOptions.observeCallAsync(clientOptions) { validateRaw(params, it) }

        private fun validateRaw(
            params: GraderValidateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GraderValidateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "alpha", "graders", "validate")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            .use { validateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
