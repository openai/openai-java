// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.projects

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.checkRequired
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
import com.openai.models.admin.organization.projects.textwatermarking.ProjectTextWatermarking
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingRetrieveParams
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class TextWatermarkingServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    TextWatermarkingService {

    private val withRawResponse: TextWatermarkingService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): TextWatermarkingService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TextWatermarkingService =
        TextWatermarkingServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: TextWatermarkingRetrieveParams,
        requestOptions: RequestOptions,
    ): ProjectTextWatermarking =
        // get /organization/projects/{project_id}/text_watermarking
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: TextWatermarkingUpdateParams,
        requestOptions: RequestOptions,
    ): ProjectTextWatermarking =
        // post /organization/projects/{project_id}/text_watermarking
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TextWatermarkingService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TextWatermarkingService.WithRawResponse =
            TextWatermarkingServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<ProjectTextWatermarking> =
            jsonHandler(clientOptions.jsonMapper, ProjectTextWatermarking::class.javaObjectType)

        override fun retrieve(
            params: TextWatermarkingRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectTextWatermarking> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: TextWatermarkingRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectTextWatermarking> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectId", params.projectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "text_watermarking",
                    )
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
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

        private val updateHandler: Handler<ProjectTextWatermarking> =
            jsonHandler(clientOptions.jsonMapper, ProjectTextWatermarking::class.javaObjectType)

        override fun update(
            params: TextWatermarkingUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectTextWatermarking> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: TextWatermarkingUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectTextWatermarking> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectId", params.projectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "text_watermarking",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
