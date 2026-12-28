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
import com.openai.core.http.parseable
import com.openai.core.prepare
import com.openai.models.admin.organization.apikeyexpirypolicy.ApiKeyExpiryPolicyRetrieveParams
import com.openai.models.admin.organization.apikeyexpirypolicy.OrganizationApiKeyExpiryPolicy
import java.util.function.Consumer

class ApiKeyExpiryPolicyServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ApiKeyExpiryPolicyService {

    private val withRawResponse: ApiKeyExpiryPolicyService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ApiKeyExpiryPolicyService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeyExpiryPolicyService =
        ApiKeyExpiryPolicyServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams,
        requestOptions: RequestOptions,
    ): OrganizationApiKeyExpiryPolicy =
        // get /organization/api_key_expiry_policy
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ApiKeyExpiryPolicyService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeyExpiryPolicyService.WithRawResponse =
            ApiKeyExpiryPolicyServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<OrganizationApiKeyExpiryPolicy> =
            jsonHandler(
                clientOptions.jsonMapper,
                OrganizationApiKeyExpiryPolicy::class.javaObjectType,
            )

        override fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeyExpiryPolicy> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: ApiKeyExpiryPolicyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationApiKeyExpiryPolicy> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "api_key_expiry_policy")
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
    }
}
