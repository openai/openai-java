// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking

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
import com.openai.models.uploads.Upload
import com.openai.models.uploads.UploadCancelParams
import com.openai.models.uploads.UploadCompleteParams
import com.openai.models.uploads.UploadCreateParams
import com.openai.services.blocking.uploads.PartService
import com.openai.services.blocking.uploads.PartServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Use Uploads to upload large files in multiple parts. */
class UploadServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    UploadService {

    private val withRawResponse: UploadService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val parts: PartService by lazy { PartServiceImpl(clientOptions) }

    override fun withRawResponse(): UploadService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UploadService =
        UploadServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Use Uploads to upload large files in multiple parts. */
    override fun parts(): PartService = parts

    override fun create(params: UploadCreateParams, requestOptions: RequestOptions): Upload =
        // post /uploads
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun cancel(params: UploadCancelParams, requestOptions: RequestOptions): Upload =
        // post /uploads/{upload_id}/cancel
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().cancel(params, requestOptions).parse()
        }

    override fun complete(params: UploadCompleteParams, requestOptions: RequestOptions): Upload =
        // post /uploads/{upload_id}/complete
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().complete(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UploadService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val parts: PartService.WithRawResponse by lazy {
            PartServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UploadService.WithRawResponse =
            UploadServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Use Uploads to upload large files in multiple parts. */
        override fun parts(): PartService.WithRawResponse = parts

        private val createHandler: Handler<Upload> =
            jsonHandler(clientOptions.jsonMapper, Upload::class.javaObjectType)

        override fun create(
            params: UploadCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: UploadCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("uploads")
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
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val cancelHandler: Handler<Upload> =
            jsonHandler(clientOptions.jsonMapper, Upload::class.javaObjectType)

        override fun cancel(
            params: UploadCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> =
            requestOptions.observeCall(clientOptions) { cancelRaw(params, it) }

        private fun cancelRaw(
            params: UploadCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("uploadId", params.uploadId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("uploads", params._pathParam(0), "cancel")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                    .use { cancelHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val completeHandler: Handler<Upload> =
            jsonHandler(clientOptions.jsonMapper, Upload::class.javaObjectType)

        override fun complete(
            params: UploadCompleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> =
            requestOptions.observeCall(clientOptions) { completeRaw(params, it) }

        private fun completeRaw(
            params: UploadCompleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Upload> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("uploadId", params.uploadId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("uploads", params._pathParam(0), "complete")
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
                    .use { completeHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
