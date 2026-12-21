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
import com.openai.models.admin.organization.servicetiersettings.OrganizationServiceTierSettings
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingRetrieveParams
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class ServiceTierSettingServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : ServiceTierSettingServiceAsync {

    private val withRawResponse: ServiceTierSettingServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ServiceTierSettingServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): ServiceTierSettingServiceAsync =
        ServiceTierSettingServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun retrieve(
        params: ServiceTierSettingRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationServiceTierSettings> =
        // get /organization/service_tier_settings
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun update(
        params: ServiceTierSettingUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationServiceTierSettings> =
        // post /organization/service_tier_settings
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ServiceTierSettingServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ServiceTierSettingServiceAsync.WithRawResponse =
            ServiceTierSettingServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OrganizationServiceTierSettings> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationServiceTierSettings::class.javaObjectType,
            )

        override fun retrieve(
            params: ServiceTierSettingRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: ServiceTierSettingRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "service_tier_settings")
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

        private val updateHandler: Handler<OrganizationServiceTierSettings> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationServiceTierSettings::class.javaObjectType,
            )

        override fun update(
            params: ServiceTierSettingUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            requestOptions.observeCallAsync(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: ServiceTierSettingUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "service_tier_settings")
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
