// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingRetrieveParams
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import com.openai.models.admin.organization.apikeysettings.OrganizationApiKeySettings
import java.util.function.Consumer

interface ApiKeySettingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeySettingService

    /** Retrieve the organization policy for creating new project-attached keys. */
    fun retrieve(): OrganizationApiKeySettings = retrieve(ApiKeySettingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationApiKeySettings

    /** @see retrieve */
    fun retrieve(
        params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none()
    ): OrganizationApiKeySettings = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): OrganizationApiKeySettings =
        retrieve(ApiKeySettingRetrieveParams.none(), requestOptions)

    /**
     * Update which project-attached keys can be created. Requires organization.read and
     * organization.write. Omitted key types retain their current policy.
     */
    fun update(params: ApiKeySettingUpdateParams): OrganizationApiKeySettings =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ApiKeySettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationApiKeySettings

    /**
     * A view of [ApiKeySettingService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeySettingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/api_key_settings`, but is otherwise
         * the same as [ApiKeySettingService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<OrganizationApiKeySettings> =
            retrieve(ApiKeySettingRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationApiKeySettings>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ApiKeySettingRetrieveParams = ApiKeySettingRetrieveParams.none()
        ): HttpResponseFor<OrganizationApiKeySettings> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(requestOptions: RequestOptions): HttpResponseFor<OrganizationApiKeySettings> =
            retrieve(ApiKeySettingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/api_key_settings`, but is otherwise
         * the same as [ApiKeySettingService.update].
         */
        @MustBeClosed
        fun update(params: ApiKeySettingUpdateParams): HttpResponseFor<OrganizationApiKeySettings> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ApiKeySettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationApiKeySettings>
    }
}
