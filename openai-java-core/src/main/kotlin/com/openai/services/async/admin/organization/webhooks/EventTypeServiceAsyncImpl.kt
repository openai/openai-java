// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.webhooks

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
import com.openai.core.http.parseable
import com.openai.core.prepareAsync
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEventTypeList
import com.openai.models.admin.organization.webhooks.eventtypes.EventTypeListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class EventTypeServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    EventTypeServiceAsync {

    private val withRawResponse: EventTypeServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): EventTypeServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EventTypeServiceAsync =
        EventTypeServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: EventTypeListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationWebhookEventTypeList> =
        // get /organization/webhook_event_types
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EventTypeServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EventTypeServiceAsync.WithRawResponse =
            EventTypeServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<OrganizationWebhookEventTypeList> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationWebhookEventTypeList::class.javaObjectType,
            )

        override fun list(
            params: EventTypeListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>> =
            requestOptions.observeCallAsync(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: EventTypeListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "webhook_event_types")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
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
                    }
                }
        }
    }
}
