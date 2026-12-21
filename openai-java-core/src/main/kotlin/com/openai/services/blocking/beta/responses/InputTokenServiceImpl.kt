// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.responses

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
import com.openai.models.beta.responses.inputtokens.InputTokenCountParams
import com.openai.models.beta.responses.inputtokens.InputTokenCountResponse
import java.util.function.Consumer

/** Create and manage model responses. */
class InputTokenServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    InputTokenService {

    private val withRawResponse: InputTokenService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): InputTokenService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): InputTokenService =
        InputTokenServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun count(
        params: InputTokenCountParams,
        requestOptions: RequestOptions,
    ): InputTokenCountResponse =
        // post /responses/input_tokens?beta=true
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().count(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        InputTokenService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): InputTokenService.WithRawResponse =
            InputTokenServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val countHandler: Handler<InputTokenCountResponse> =
            jsonHandler(clientOptions.jsonMapper, InputTokenCountResponse::class.javaObjectType)

        override fun count(
            params: InputTokenCountParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<InputTokenCountResponse> =
            requestOptions.observeCall(clientOptions) { countRaw(params, it) }

        private fun countRaw(
            params: InputTokenCountParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<InputTokenCountResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("responses", "input_tokens")
                    .putQueryParam("beta", "true")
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
