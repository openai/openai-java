// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.projects.apikeyexpirypolicy.ApiKeyExpiryPolicyRetrieveParams
import com.openai.models.admin.organization.projects.apikeyexpirypolicy.ProjectApiKeyExpiryPolicy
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
     * Retrieve the project's saved API key expiry limit and the effective limit. The shorter limit
     * applies. If only one limit is set, it applies. When the limits are equal,
     * `effective_max_expiry_seconds.source` is `project`. If `effective_max_expiry_seconds` is
     * null, expiration is optional.
     */
    fun retrieve(projectId: String): CompletableFuture<ProjectApiKeyExpiryPolicy> =
        retrieve(projectId, ApiKeyExpiryPolicyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectApiKeyExpiryPolicy> =
        retrieve(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
    ): CompletableFuture<ProjectApiKeyExpiryPolicy> =
        retrieve(projectId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectApiKeyExpiryPolicy>

    /** @see retrieve */
    fun retrieve(
        params: ApiKeyExpiryPolicyRetrieveParams
    ): CompletableFuture<ProjectApiKeyExpiryPolicy> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ProjectApiKeyExpiryPolicy> =
        retrieve(projectId, ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/api_key_expiry_policy`, but is otherwise the same as
         * [ApiKeyExpiryPolicyServiceAsync.retrieve].
         */
        fun retrieve(
            projectId: String
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>> =
            retrieve(projectId, ApiKeyExpiryPolicyRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>> =
            retrieve(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            params: ApiKeyExpiryPolicyRetrieveParams = ApiKeyExpiryPolicyRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>> =
            retrieve(projectId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>>

        /** @see retrieve */
        fun retrieve(
            params: ApiKeyExpiryPolicyRetrieveParams
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ProjectApiKeyExpiryPolicy>> =
            retrieve(projectId, ApiKeyExpiryPolicyRetrieveParams.none(), requestOptions)
    }
}
