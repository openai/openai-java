// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents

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
import com.openai.core.http.json
import com.openai.core.http.parseable
import com.openai.core.prepare
import com.openai.models.beta.agents.memorystores.MemoryStore
import com.openai.models.beta.agents.memorystores.MemoryStoreCreateParams
import com.openai.models.beta.agents.memorystores.MemoryStoreListPage
import com.openai.models.beta.agents.memorystores.MemoryStoreListPageResponse
import com.openai.models.beta.agents.memorystores.MemoryStoreListParams
import com.openai.models.beta.agents.memorystores.MemoryStoreRetrieveParams
import com.openai.models.beta.agents.memorystores.MemoryStoreUpdateParams
import com.openai.services.blocking.beta.agents.memorystores.NoteService
import com.openai.services.blocking.beta.agents.memorystores.NoteServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class MemoryStoreServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    MemoryStoreService {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: MemoryStoreService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val notes: NoteService by lazy { NoteServiceImpl(clientOptions) }

    override fun withRawResponse(): MemoryStoreService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemoryStoreService =
        MemoryStoreServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun notes(): NoteService = notes

    override fun create(
        params: MemoryStoreCreateParams,
        requestOptions: RequestOptions,
    ): MemoryStore =
        // post /agents/memory_stores
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(
        params: MemoryStoreRetrieveParams,
        requestOptions: RequestOptions,
    ): MemoryStore =
        // get /agents/memory_stores/{store_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: MemoryStoreUpdateParams,
        requestOptions: RequestOptions,
    ): MemoryStore =
        // post /agents/memory_stores/{store_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    override fun list(
        params: MemoryStoreListParams,
        requestOptions: RequestOptions,
    ): MemoryStoreListPage =
        // get /agents/memory_stores
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MemoryStoreService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val notes: NoteService.WithRawResponse by lazy {
            NoteServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemoryStoreService.WithRawResponse =
            MemoryStoreServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun notes(): NoteService.WithRawResponse = notes

        private val createHandler: Handler<MemoryStore> =
            jsonHandler(clientOptions.jsonMapper, MemoryStore::class.javaObjectType)

        override fun create(
            params: MemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: MemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores")
                    .putAllHeaders(DEFAULT_HEADERS)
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

        private val retrieveHandler: Handler<MemoryStore> =
            jsonHandler(clientOptions.jsonMapper, MemoryStore::class.javaObjectType)

        override fun retrieve(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores", params._pathParam(0))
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

        private val updateHandler: Handler<MemoryStore> =
            jsonHandler(clientOptions.jsonMapper, MemoryStore::class.javaObjectType)

        override fun update(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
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
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<MemoryStoreListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, MemoryStoreListPageResponse::class.javaObjectType)

        override fun list(
            params: MemoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStoreListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: MemoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryStoreListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores")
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
                        MemoryStoreListPage.builder()
                            .service(MemoryStoreServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
