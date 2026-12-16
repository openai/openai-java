// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.finetuning.alpha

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
import com.openai.core.prepare
import com.openai.models.finetuning.alpha.graders.GraderRunParams
import com.openai.models.finetuning.alpha.graders.GraderRunResponse
import com.openai.models.finetuning.alpha.graders.GraderValidateParams
import com.openai.models.finetuning.alpha.graders.GraderValidateResponse
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
class GraderServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    GraderService {

    private val withRawResponse: GraderService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): GraderService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): GraderService =
        GraderServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    @Deprecated("deprecated")
    override fun run(params: GraderRunParams, requestOptions: RequestOptions): GraderRunResponse =
        // post /fine_tuning/alpha/graders/run
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().run(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun validate(
        params: GraderValidateParams,
        requestOptions: RequestOptions,
    ): GraderValidateResponse =
        // post /fine_tuning/alpha/graders/validate
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().validate(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        GraderService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GraderService.WithRawResponse =
            GraderServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val runHandler: Handler<GraderRunResponse> =
            jsonHandler(clientOptions.jsonMapper, GraderRunResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun run(
            params: GraderRunParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GraderRunResponse> =
            requestOptions.observeCall(clientOptions) { runRaw(params, it) }

        private fun runRaw(
            params: GraderRunParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GraderRunResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "alpha", "graders", "run")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                    .use { runHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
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
        ): HttpResponseFor<GraderValidateResponse> =
            requestOptions.observeCall(clientOptions) { validateRaw(params, it) }

        private fun validateRaw(
            params: GraderValidateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GraderValidateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "alpha", "graders", "validate")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
