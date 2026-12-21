// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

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
import com.openai.models.admin.organization.webhooks.OrganizationWebhookDeletion
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpoint
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpointWithSecret
import com.openai.models.admin.organization.webhooks.OrganizationWebhookTestResult
import com.openai.models.admin.organization.webhooks.WebhookCreateParams
import com.openai.models.admin.organization.webhooks.WebhookDeleteParams
import com.openai.models.admin.organization.webhooks.WebhookListPage
import com.openai.models.admin.organization.webhooks.WebhookListPageResponse
import com.openai.models.admin.organization.webhooks.WebhookListParams
import com.openai.models.admin.organization.webhooks.WebhookRetrieveParams
import com.openai.models.admin.organization.webhooks.WebhookRotateSecretParams
import com.openai.models.admin.organization.webhooks.WebhookTestParams
import com.openai.models.admin.organization.webhooks.WebhookUpdateParams
import com.openai.services.blocking.admin.organization.webhooks.EventTypeService
import com.openai.services.blocking.admin.organization.webhooks.EventTypeServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class WebhookServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    WebhookService {

    private val withRawResponse: WebhookService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val eventTypes: EventTypeService by lazy { EventTypeServiceImpl(clientOptions) }

    override fun withRawResponse(): WebhookService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookService =
        WebhookServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun eventTypes(): EventTypeService = eventTypes

    override fun create(
        params: WebhookCreateParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpointWithSecret =
        // post /organization/webhook_endpoints
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(
        params: WebhookRetrieveParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpoint =
        // get /organization/webhook_endpoints/{webhook_endpoint_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: WebhookUpdateParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpoint =
        // post /organization/webhook_endpoints/{webhook_endpoint_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    override fun list(params: WebhookListParams, requestOptions: RequestOptions): WebhookListPage =
        // get /organization/webhook_endpoints
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    override fun delete(
        params: WebhookDeleteParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookDeletion =
        // delete /organization/webhook_endpoints/{webhook_endpoint_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).parse()
        }

    override fun rotateSecret(
        params: WebhookRotateSecretParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpointWithSecret =
        // post /organization/webhook_endpoints/{webhook_endpoint_id}/rotate_secret
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().rotateSecret(params, requestOptions).parse()
        }

    override fun test(
        params: WebhookTestParams,
        requestOptions: RequestOptions,
    ): OrganizationWebhookTestResult =
        // post /organization/webhook_endpoints/{webhook_endpoint_id}/test
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().test(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        WebhookService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val eventTypes: EventTypeService.WithRawResponse by lazy {
            EventTypeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WebhookService.WithRawResponse =
            WebhookServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun eventTypes(): EventTypeService.WithRawResponse = eventTypes

        private val createHandlerHttpClient by lazy {
            clientOptions.toBuilder().maxRetries(0).build().httpClient
        }

        private val createHandler: Handler<OrganizationWebhookEndpointWithSecret> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationWebhookEndpointWithSecret::class.javaObjectType,
            )

        override fun create(
            params: WebhookCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: WebhookCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_endpoints")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = createHandlerHttpClient.execute(request, requestOptions)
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

        private val retrieveHandler: Handler<OrganizationWebhookEndpoint> =
            jsonHandler(clientOptions.jsonMapper, OrganizationWebhookEndpoint::class.javaObjectType)

        override fun retrieve(
            params: WebhookRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: WebhookRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("webhookEndpointId", params.webhookEndpointId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_endpoints", params._pathParam(0))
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

        private val updateHandler: Handler<OrganizationWebhookEndpoint> =
            jsonHandler(clientOptions.jsonMapper, OrganizationWebhookEndpoint::class.javaObjectType)

        override fun update(
            params: WebhookUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: WebhookUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("webhookEndpointId", params.webhookEndpointId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_endpoints", params._pathParam(0))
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

        private val listHandler: Handler<WebhookListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, WebhookListPageResponse::class.javaObjectType)

        override fun list(
            params: WebhookListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WebhookListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: WebhookListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WebhookListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_endpoints")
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
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        WebhookListPage.builder()
                            .service(WebhookServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<OrganizationWebhookDeletion> =
            jsonHandler(clientOptions.jsonMapper, OrganizationWebhookDeletion::class.javaObjectType)

        override fun delete(
            params: WebhookDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookDeletion> =
            requestOptions.observeCall(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: WebhookDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookDeletion> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("webhookEndpointId", params.webhookEndpointId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_endpoints", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val rotateSecretHandlerHttpClient by lazy {
            clientOptions.toBuilder().maxRetries(0).build().httpClient
        }

        private val rotateSecretHandler: Handler<OrganizationWebhookEndpointWithSecret> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationWebhookEndpointWithSecret::class.javaObjectType,
            )

        override fun rotateSecret(
            params: WebhookRotateSecretParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            requestOptions.observeCall(clientOptions) { rotateSecretRaw(params, it) }

        private fun rotateSecretRaw(
            params: WebhookRotateSecretParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("webhookEndpointId", params.webhookEndpointId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "webhook_endpoints",
                        params._pathParam(0),
                        "rotate_secret",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = rotateSecretHandlerHttpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { rotateSecretHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val testHandlerHttpClient by lazy {
            clientOptions.toBuilder().maxRetries(0).build().httpClient
        }

        private val testHandler: Handler<OrganizationWebhookTestResult> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationWebhookTestResult::class.javaObjectType,
            )

        override fun test(
            params: WebhookTestParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookTestResult> =
            requestOptions.observeCall(clientOptions) { testRaw(params, it) }

        private fun testRaw(
            params: WebhookTestParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookTestResult> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("webhookEndpointId", params.webhookEndpointId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "webhook_endpoints",
                        params._pathParam(0),
                        "test",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = testHandlerHttpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { testHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
