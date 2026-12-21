// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingRetrieveParams
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import com.openai.models.admin.organization.apikeysettings.OrganizationApiKeySettings
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ApiKeySettingServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeySettingServiceAsync

    /** Retrieve the organization policy for creating new project-attached keys. */
    fun retrieve(): CompletableFuture<OrganizationApiKeySettings> =
        retrieve(ApiKeySettingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationApiKeySettings>

    /** @see retrieve */
    fun retrieve(
        params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none()
    ): CompletableFuture<OrganizationApiKeySettings> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): CompletableFuture<OrganizationApiKeySettings> =
        retrieve(ApiKeySettingRetrieveParams.none(), requestOptions)

    /**
     * Update which project-attached keys can be created. Requires organization.read and
     * organization.write. Omitted key types retain their current policy.
     */
    fun update(params: ApiKeySettingUpdateParams): CompletableFuture<OrganizationApiKeySettings> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ApiKeySettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationApiKeySettings>

    /**
     * A view of [ApiKeySettingServiceAsync] that provides access to raw HTTP responses for each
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
        ): ApiKeySettingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/api_key_settings`, but is otherwise
         * the same as [ApiKeySettingServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>> =
            retrieve(ApiKeySettingRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>>

        /** @see retrieve */
        fun retrieve(
            params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>> =
            retrieve(ApiKeySettingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/api_key_settings`, but is otherwise
         * the same as [ApiKeySettingServiceAsync.update].
         */
        fun update(
            params: ApiKeySettingUpdateParams
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ApiKeySettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationApiKeySettings>>
    }
}
