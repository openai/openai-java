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
import com.openai.models.beta.agents.historystores.HistoryStore
import com.openai.models.beta.agents.historystores.HistoryStoreCreateParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleteParams
import com.openai.models.beta.agents.historystores.HistoryStoreDeleted
import com.openai.models.beta.agents.historystores.HistoryStoreListPage
import com.openai.models.beta.agents.historystores.HistoryStoreListPageResponse
import com.openai.models.beta.agents.historystores.HistoryStoreListParams
import com.openai.models.beta.agents.historystores.HistoryStoreRetrieveParams
import com.openai.models.beta.agents.historystores.HistoryStoreUpdateParams
import com.openai.services.blocking.beta.agents.historystores.SessionService
import com.openai.services.blocking.beta.agents.historystores.SessionServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class HistoryStoreServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    HistoryStoreService {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: HistoryStoreService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val sessions: SessionService by lazy { SessionServiceImpl(clientOptions) }

    override fun withRawResponse(): HistoryStoreService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): HistoryStoreService =
        HistoryStoreServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun sessions(): SessionService = sessions

    override fun create(
        params: HistoryStoreCreateParams,
        requestOptions: RequestOptions,
    ): HistoryStore =
        // post /agents/history_stores
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(
        params: HistoryStoreRetrieveParams,
        requestOptions: RequestOptions,
    ): HistoryStore =
        // get /agents/history_stores/{store_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: HistoryStoreUpdateParams,
        requestOptions: RequestOptions,
    ): HistoryStore =
        // post /agents/history_stores/{store_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    override fun list(
        params: HistoryStoreListParams,
        requestOptions: RequestOptions,
    ): HistoryStoreListPage =
        // get /agents/history_stores
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    override fun delete(
        params: HistoryStoreDeleteParams,
        requestOptions: RequestOptions,
    ): HistoryStoreDeleted =
        // delete /agents/history_stores/{store_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        HistoryStoreService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val sessions: SessionService.WithRawResponse by lazy {
            SessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): HistoryStoreService.WithRawResponse =
            HistoryStoreServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun sessions(): SessionService.WithRawResponse = sessions

        private val createHandler: Handler<HistoryStore> =
            jsonHandler(clientOptions.jsonMapper, HistoryStore::class.javaObjectType)

        override fun create(
            params: HistoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: HistoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "history_stores")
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

        private val retrieveHandler: Handler<HistoryStore> =
            jsonHandler(clientOptions.jsonMapper, HistoryStore::class.javaObjectType)

        override fun retrieve(
            params: HistoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: HistoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "history_stores", params._pathParam(0))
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

        private val updateHandler: Handler<HistoryStore> =
            jsonHandler(clientOptions.jsonMapper, HistoryStore::class.javaObjectType)

        override fun update(
            params: HistoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: HistoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "history_stores", params._pathParam(0))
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

        private val listHandler: Handler<HistoryStoreListPageResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                HistoryStoreListPageResponse::class.javaObjectType,
            )

        override fun list(
            params: HistoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStoreListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: HistoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStoreListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "history_stores")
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
                        HistoryStoreListPage.builder()
                            .service(HistoryStoreServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<HistoryStoreDeleted> =
            jsonHandler(clientOptions.jsonMapper, HistoryStoreDeleted::class.javaObjectType)

        override fun delete(
            params: HistoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStoreDeleted> =
            requestOptions.observeCall(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: HistoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HistoryStoreDeleted> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "history_stores", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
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
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
