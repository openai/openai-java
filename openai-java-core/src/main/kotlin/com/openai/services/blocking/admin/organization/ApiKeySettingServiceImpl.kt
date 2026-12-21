// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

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
import com.openai.core.prepare
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingRetrieveParams
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import com.openai.models.admin.organization.apikeysettings.OrganizationApiKeySettings
import java.util.function.Consumer

class ApiKeySettingServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ApiKeySettingService {

    private val withRawResponse: ApiKeySettingService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ApiKeySettingService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeySettingService =
        ApiKeySettingServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: ApiKeySettingRetrieveParams,
        requestOptions: RequestOptions,
    ): OrganizationApiKeySettings =
        // get /organization/api_key_settings
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: ApiKeySettingUpdateParams,
        requestOptions: RequestOptions,
    ): OrganizationApiKeySettings =
        // post /organization/api_key_settings
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ApiKeySettingService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeySettingService.WithRawResponse =
            ApiKeySettingServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OrganizationApiKeySettings> =
            jsonHandler(clientOptions.jsonMapper, OrganizationApiKeySettings::class.javaObjectType)

        override fun retrieve(
            params: ApiKeySettingRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeySettings> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: ApiKeySettingRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeySettings> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "api_key_settings")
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

        private val updateHandler: Handler<OrganizationApiKeySettings> =
            jsonHandler(clientOptions.jsonMapper, OrganizationApiKeySettings::class.javaObjectType)

        override fun update(
            params: ApiKeySettingUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeySettings> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: ApiKeySettingUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeySettings> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "api_key_settings")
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
    }
}
