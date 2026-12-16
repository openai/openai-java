// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents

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
import com.openai.core.prepareAsync
import com.openai.models.beta.agents.automations.Automation
import com.openai.models.beta.agents.automations.AutomationCreateParams
import com.openai.models.beta.agents.automations.AutomationDeleteParams
import com.openai.models.beta.agents.automations.AutomationDeleted
import com.openai.models.beta.agents.automations.AutomationListPageAsync
import com.openai.models.beta.agents.automations.AutomationListPageResponse
import com.openai.models.beta.agents.automations.AutomationListParams
import com.openai.models.beta.agents.automations.AutomationPauseParams
import com.openai.models.beta.agents.automations.AutomationResumeParams
import com.openai.models.beta.agents.automations.AutomationRetrieveParams
import com.openai.models.beta.agents.automations.AutomationUpdateParams
import com.openai.services.async.beta.agents.automations.InvocationServiceAsync
import com.openai.services.async.beta.agents.automations.InvocationServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class AutomationServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AutomationServiceAsync {

    companion object {

        private val DEFAULT_HEADERS = Headers.builder().put("OpenAI-Beta", "agents=v1").build()
    }

    private val withRawResponse: AutomationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val invocations: InvocationServiceAsync by lazy {
        InvocationServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): AutomationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AutomationServiceAsync =
        AutomationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun invocations(): InvocationServiceAsync = invocations

    override fun create(
        params: AutomationCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Automation> =
        // post /agents/automations
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).thenApply { it.parse() }
        }

    override fun retrieve(
        params: AutomationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Automation> =
        // get /agents/automations/{automation_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun update(
        params: AutomationUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Automation> =
        // post /agents/automations/{automation_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).thenApply { it.parse() }
        }

    override fun list(
        params: AutomationListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AutomationListPageAsync> =
        // get /agents/automations
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).thenApply { it.parse() }
        }

    override fun delete(
        params: AutomationDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AutomationDeleted> =
        // delete /agents/automations/{automation_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).thenApply { it.parse() }
        }

    override fun pause(
        params: AutomationPauseParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Automation> =
        // post /agents/automations/{automation_id}/pause
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().pause(params, requestOptions).thenApply { it.parse() }
        }

    override fun resume(
        params: AutomationResumeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Automation> =
        // post /agents/automations/{automation_id}/resume
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().resume(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AutomationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val invocations: InvocationServiceAsync.WithRawResponse by lazy {
            InvocationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AutomationServiceAsync.WithRawResponse =
            AutomationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun invocations(): InvocationServiceAsync.WithRawResponse = invocations

        private val createHandler: Handler<Automation> =
            jsonHandler(clientOptions.jsonMapper, Automation::class.javaObjectType)

        override fun create(
            params: AutomationCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> =
            requestOptions.observeCallAsync(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: AutomationCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations")
                    .putAllHeaders(DEFAULT_HEADERS)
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
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<Automation> =
            jsonHandler(clientOptions.jsonMapper, Automation::class.javaObjectType)

        override fun retrieve(
            params: AutomationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: AutomationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("automationId", params.automationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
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
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<Automation> =
            jsonHandler(clientOptions.jsonMapper, Automation::class.javaObjectType)

        override fun update(
            params: AutomationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> =
            requestOptions.observeCallAsync(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: AutomationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("automationId", params.automationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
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
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<AutomationListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, AutomationListPageResponse::class.javaObjectType)

        override fun list(
            params: AutomationListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AutomationListPageAsync>> =
            requestOptions.observeCallAsync(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: AutomationListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AutomationListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations")
                    .putAllHeaders(DEFAULT_HEADERS)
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
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                AutomationListPageAsync.builder()
                                    .service(AutomationServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<AutomationDeleted> =
            jsonHandler(clientOptions.jsonMapper, AutomationDeleted::class.javaObjectType)

        override fun delete(
            params: AutomationDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AutomationDeleted>> =
            requestOptions.observeCallAsync(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: AutomationDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AutomationDeleted>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("automationId", params.automationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                            .use { deleteHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val pauseHandler: Handler<Automation> =
            jsonHandler(clientOptions.jsonMapper, Automation::class.javaObjectType)

        override fun pause(
            params: AutomationPauseParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> =
            requestOptions.observeCallAsync(clientOptions) { pauseRaw(params, it) }

        private fun pauseRaw(
            params: AutomationPauseParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("automationId", params.automationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations", params._pathParam(0), "pause")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                            .use { pauseHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val resumeHandler: Handler<Automation> =
            jsonHandler(clientOptions.jsonMapper, Automation::class.javaObjectType)

        override fun resume(
            params: AutomationResumeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> =
            requestOptions.observeCallAsync(clientOptions) { resumeRaw(params, it) }

        private fun resumeRaw(
            params: AutomationResumeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Automation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("automationId", params.automationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agents", "automations", params._pathParam(0), "resume")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                            .use { resumeHandler.handle(it) }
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
