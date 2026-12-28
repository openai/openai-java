// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.apikeyexpirypolicy.ApiKeyExpiryPolicyRetrieveParams
import com.openai.models.admin.organization.apikeyexpirypolicy.OrganizationApiKeyExpiryPolicy
import java.util.function.Consumer

interface ApiKeyExpiryPolicyService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeyExpiryPolicyService

    /**
     * Retrieve the organization's API key expiry policy. A null maximum means the organization does
     * not require expiration. Individual projects can set a stricter limit.
     */
    fun retrieve(): OrganizationApiKeyExpiryPolicy =
        retrieve(ApiKeyExpiryPolicyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationApiKeyExpiryPolicy

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none()
    ): OrganizationApiKeyExpiryPolicy = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): OrganizationApiKeyExpiryPolicy =
        retrieve(ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)

    /**
     * A view of [ApiKeyExpiryPolicyService] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeyExpiryPolicyService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/api_key_expiry_policy`, but is
         * otherwise the same as [ApiKeyExpiryPolicyService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<OrganizationApiKeyExpiryPolicy> =
            retrieve(ApiKeyExpiryPolicyRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationApiKeyExpiryPolicy>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none()
        ): HttpResponseFor<OrganizationApiKeyExpiryPolicy> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            requestOptions: RequestOptions
        ): HttpResponseFor<OrganizationApiKeyExpiryPolicy> =
            retrieve(ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)
    }
}
