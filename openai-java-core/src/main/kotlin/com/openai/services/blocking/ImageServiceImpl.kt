// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking

import com.openai.core.ClientOptions
import com.openai.core.JsonValue
import com.openai.core.MultipartField
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.handlers.mapJson
import com.openai.core.handlers.sseHandler
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.StreamResponse
import com.openai.core.http.json
import com.openai.core.http.map
import com.openai.core.http.multipartFormData
import com.openai.core.http.parseable
import com.openai.core.prepare
import com.openai.models.images.ImageCreateVariationParams
import com.openai.models.images.ImageEditParams
import com.openai.models.images.ImageEditStreamEvent
import com.openai.models.images.ImageGenStreamEvent
import com.openai.models.images.ImageGenerateParams
import com.openai.models.images.ImagesResponse
import java.util.function.Consumer

/** Given a prompt and/or an input image, the model will generate a new image. */
class ImageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ImageService {

    private val withRawResponse: ImageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ImageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ImageService =
        ImageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    @Deprecated("deprecated")
    override fun createVariation(
        params: ImageCreateVariationParams,
        requestOptions: RequestOptions,
    ): ImagesResponse =
        // post /images/variations
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().createVariation(params, requestOptions).parse()
        }

    override fun edit(params: ImageEditParams, requestOptions: RequestOptions): ImagesResponse =
        // post /images/edits
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().edit(params, requestOptions).parse()
        }

    override fun editStreaming(
        params: ImageEditParams,
        requestOptions: RequestOptions,
    ): StreamResponse<ImageEditStreamEvent> =
        // post /images/edits
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().editStreaming(params, requestOptions).parse()
        }

    override fun generate(
        params: ImageGenerateParams,
        requestOptions: RequestOptions,
    ): ImagesResponse =
        // post /images/generations
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().generate(params, requestOptions).parse()
        }

    override fun generateStreaming(
        params: ImageGenerateParams,
        requestOptions: RequestOptions,
    ): StreamResponse<ImageGenStreamEvent> =
        // post /images/generations
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().generateStreaming(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ImageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ImageService.WithRawResponse =
            ImageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createVariationHandler: Handler<ImagesResponse> =
            jsonHandler(clientOptions.jsonMapper, ImagesResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun createVariation(
            params: ImageCreateVariationParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> =
            requestOptions.observeCall(clientOptions) { createVariationRaw(params, it) }

        private fun createVariationRaw(
            params: ImageCreateVariationParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("images", "variations")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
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
                    .use { createVariationHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val editHandler: Handler<ImagesResponse> =
            jsonHandler(clientOptions.jsonMapper, ImagesResponse::class.javaObjectType)

        override fun edit(
            params: ImageEditParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> =
            requestOptions.observeCall(clientOptions) { editRaw(params, it) }

        private fun editRaw(
            params: ImageEditParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("images", "edits")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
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
                    .use { editHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val editStreamingHandler: Handler<StreamResponse<ImageEditStreamEvent>> =
            sseHandler(clientOptions.jsonMapper).mapJson<ImageEditStreamEvent>()

        override fun editStreaming(
            params: ImageEditParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<ImageEditStreamEvent>> =
            requestOptions.observeCall(clientOptions) { editStreamingRaw(params, it) }

        private fun editStreamingRaw(
            params: ImageEditParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<ImageEditStreamEvent>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("images", "edits")
                    .putHeader("Accept", "text/event-stream")
                    .body(
                        multipartFormData(
                            clientOptions.jsonMapper,
                            params._body() + ("stream" to MultipartField.of(true)),
                        )
                    )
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
                    .let { editStreamingHandler.handle(it) }
                    .let { streamResponse ->
                        if (requestOptions.responseValidation!!) {
                            val headers = response.headers()
                            streamResponse.map {
                                try {
                                    it.validate()
                                } catch (e: com.openai.errors.OpenAIInvalidDataException) {
                                    throw e.withHeaders(headers)
                                }
                            }
                        } else {
                            streamResponse
                        }
                    }
            }
        }

        private val generateHandler: Handler<ImagesResponse> =
            jsonHandler(clientOptions.jsonMapper, ImagesResponse::class.javaObjectType)

        override fun generate(
            params: ImageGenerateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> =
            requestOptions.observeCall(clientOptions) { generateRaw(params, it) }

        private fun generateRaw(
            params: ImageGenerateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ImagesResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("images", "generations")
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
                    .use { generateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val generateStreamingHandler: Handler<StreamResponse<ImageGenStreamEvent>> =
            sseHandler(clientOptions.jsonMapper).mapJson<ImageGenStreamEvent>()

        override fun generateStreaming(
            params: ImageGenerateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<ImageGenStreamEvent>> =
            requestOptions.observeCall(clientOptions) { generateStreamingRaw(params, it) }

        private fun generateStreamingRaw(
            params: ImageGenerateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<ImageGenStreamEvent>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("images", "generations")
                    .putHeader("Accept", "text/event-stream")
                    .body(
                        json(
                            clientOptions.jsonMapper,
                            params
                                ._body()
                                .toBuilder()
                                .putAdditionalProperty("stream", JsonValue.from(true))
                                .build(),
                        )
                    )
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
                    .let { generateStreamingHandler.handle(it) }
                    .let { streamResponse ->
                        if (requestOptions.responseValidation!!) {
                            val headers = response.headers()
                            streamResponse.map {
                                try {
                                    it.validate()
                                } catch (e: com.openai.errors.OpenAIInvalidDataException) {
                                    throw e.withHeaders(headers)
                                }
                            }
                        } else {
                            streamResponse
                        }
                    }
            }
        }
    }
}
