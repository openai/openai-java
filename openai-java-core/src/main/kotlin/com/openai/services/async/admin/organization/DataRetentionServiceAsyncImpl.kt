// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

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
import com.openai.core.prepareAsync
import com.openai.models.admin.organization.dataretention.DataRetentionRetrieveParams
import com.openai.models.admin.organization.dataretention.DataRetentionUpdateParams
import com.openai.models.admin.organization.dataretention.OrganizationDataRetention
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class DataRetentionServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DataRetentionServiceAsync {

    private val withRawResponse: DataRetentionServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): DataRetentionServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DataRetentionServiceAsync =
        DataRetentionServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: DataRetentionRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationDataRetention> =
        // get /organization/data_retention
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun update(
        params: DataRetentionUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationDataRetention> =
        // post /organization/data_retention
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DataRetentionServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DataRetentionServiceAsync.WithRawResponse =
            DataRetentionServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OrganizationDataRetention> =
            jsonHandler(clientOptions.jsonMapper, OrganizationDataRetention::class.javaObjectType)

        override fun retrieve(
            params: DataRetentionRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationDataRetention>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: DataRetentionRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationDataRetention>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "data_retention")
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
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<OrganizationDataRetention> =
            jsonHandler(clientOptions.jsonMapper, OrganizationDataRetention::class.javaObjectType)

        override fun update(
            params: DataRetentionUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationDataRetention>> =
            requestOptions.observeCallAsync(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: DataRetentionUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationDataRetention>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "data_retention")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
}
