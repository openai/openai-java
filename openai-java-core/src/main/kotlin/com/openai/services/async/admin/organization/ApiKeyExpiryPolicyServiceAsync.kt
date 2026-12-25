// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.apikeyexpirypolicy.ApiKeyExpiryPolicyRetrieveParams
import com.openai.models.admin.organization.apikeyexpirypolicy.OrganizationApiKeyExpiryPolicy
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ApiKeyExpiryPolicyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeyExpiryPolicyServiceAsync

    /**
     * Retrieve the organization's API key expiry policy. A null maximum means the organization does
     * not require expiration. Individual projects can set a stricter limit.
     */
    fun retrieve(): CompletableFuture<OrganizationApiKeyExpiryPolicy> =
        retrieve(ApiKeyExpiryPolicyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationApiKeyExpiryPolicy>

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none()
    ): CompletableFuture<OrganizationApiKeyExpiryPolicy> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        requestOptions: RequestOptions
    ): CompletableFuture<OrganizationApiKeyExpiryPolicy> =
        retrieve(ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)

    /**
     * A view of [ApiKeyExpiryPolicyServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeyExpiryPolicyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/api_key_expiry_policy`, but is
         * otherwise the same as [ApiKeyExpiryPolicyServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationApiKeyExpiryPolicy>> =
            retrieve(ApiKeyExpiryPolicyRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeyExpiryPolicy>>

        /** @see retrieve */
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeyExpiryPolicy>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeyExpiryPolicy>> =
            retrieve(ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)
    }
}
