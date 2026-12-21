// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.memorystores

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
import com.openai.models.beta.agents.memorystores.notes.MemoryNote
import com.openai.models.beta.agents.memorystores.notes.MemoryNoteDeleted
import com.openai.models.beta.agents.memorystores.notes.NoteCreateParams
import com.openai.models.beta.agents.memorystores.notes.NoteDeleteParams
import com.openai.models.beta.agents.memorystores.notes.NoteListPage
import com.openai.models.beta.agents.memorystores.notes.NoteListPageResponse
import com.openai.models.beta.agents.memorystores.notes.NoteListParams
import com.openai.models.beta.agents.memorystores.notes.NoteRetrieveParams
import com.openai.models.beta.agents.memorystores.notes.NoteUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class NoteServiceImpl internal constructor(private val clientOptions: ClientOptions) : NoteService {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: NoteService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): NoteService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): NoteService =
        NoteServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(params: NoteCreateParams, requestOptions: RequestOptions): MemoryNote =
        // post /agents/memory_stores/{store_id}/notes
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(params: NoteRetrieveParams, requestOptions: RequestOptions): MemoryNote =
        // get /agents/memory_stores/{store_id}/notes/{note_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(params: NoteUpdateParams, requestOptions: RequestOptions): MemoryNote =
        // post /agents/memory_stores/{store_id}/notes/{note_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    override fun list(params: NoteListParams, requestOptions: RequestOptions): NoteListPage =
        // get /agents/memory_stores/{store_id}/notes
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    override fun delete(
        params: NoteDeleteParams,
        requestOptions: RequestOptions,
    ): MemoryNoteDeleted =
        // delete /agents/memory_stores/{store_id}/notes/{note_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        NoteService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NoteService.WithRawResponse =
            NoteServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<MemoryNote> =
            jsonHandler(clientOptions.jsonMapper, MemoryNote::class.javaObjectType)

        override fun create(
            params: NoteCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: NoteCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores", params._pathParam(0), "notes")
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

        private val retrieveHandler: Handler<MemoryNote> =
            jsonHandler(clientOptions.jsonMapper, MemoryNote::class.javaObjectType)

        override fun retrieve(
            params: NoteRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: NoteRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("noteId", params.noteId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agents",
                        "memory_stores",
                        params._pathParam(0),
                        "notes",
                        params._pathParam(1),
                    )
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

        private val updateHandler: Handler<MemoryNote> =
            jsonHandler(clientOptions.jsonMapper, MemoryNote::class.javaObjectType)

        override fun update(
            params: NoteUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: NoteUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNote> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("noteId", params.noteId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agents",
                        "memory_stores",
                        params._pathParam(0),
                        "notes",
                        params._pathParam(1),
                    )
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

        private val listHandler: Handler<NoteListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, NoteListPageResponse::class.javaObjectType)

        override fun list(
            params: NoteListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NoteListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: NoteListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NoteListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("storeId", params.storeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "memory_stores", params._pathParam(0), "notes")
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
                        NoteListPage.builder()
                            .service(NoteServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<MemoryNoteDeleted> =
            jsonHandler(clientOptions.jsonMapper, MemoryNoteDeleted::class.javaObjectType)

        override fun delete(
            params: NoteDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNoteDeleted> =
            requestOptions.observeCall(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: NoteDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemoryNoteDeleted> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("noteId", params.noteId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agents",
                        "memory_stores",
                        params._pathParam(0),
                        "notes",
                        params._pathParam(1),
                    )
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
