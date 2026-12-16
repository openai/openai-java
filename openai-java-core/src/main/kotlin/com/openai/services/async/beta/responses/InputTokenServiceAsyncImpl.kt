// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.responses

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
import com.openai.models.beta.responses.inputtokens.InputTokenCountParams
import com.openai.models.beta.responses.inputtokens.InputTokenCountResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Create and manage model responses. */
class InputTokenServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    InputTokenServiceAsync {

    private val withRawResponse: InputTokenServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): InputTokenServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): InputTokenServiceAsync =
        InputTokenServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun count(
        params: InputTokenCountParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<InputTokenCountResponse> =
        // post /responses/input_tokens?beta=true
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().count(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        InputTokenServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): InputTokenServiceAsync.WithRawResponse =
            InputTokenServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val countHandler: Handler<InputTokenCountResponse> =
            jsonHandler(clientOptions.jsonMapper, InputTokenCountResponse::class.javaObjectType)

        override fun count(
            params: InputTokenCountParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<InputTokenCountResponse>> =
            requestOptions.observeCallAsync(clientOptions) { countRaw(params, it) }

        private fun countRaw(
            params: InputTokenCountParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<InputTokenCountResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("responses", "input_tokens")
                    .putQueryParam("beta", "true")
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
                            .use { countHandler.handle(it) }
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
