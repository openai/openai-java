// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.servicetiersettings.OrganizationServiceTierSettings
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingRetrieveParams
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ServiceTierSettingServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceTierSettingServiceAsync

    /** Retrieve the enabled tiers for the organization bound to the Admin API key. */
    fun retrieve(): CompletableFuture<OrganizationServiceTierSettings> =
        retrieve(ServiceTierSettingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationServiceTierSettings>

    /** @see retrieve */
    fun retrieve(
        params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none()
    ): CompletableFuture<OrganizationServiceTierSettings> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        requestOptions: RequestOptions
    ): CompletableFuture<OrganizationServiceTierSettings> =
        retrieve(ServiceTierSettingRetrieveParams.none(), requestOptions)

    /**
     * Choose which service tiers requests in this organization can use. Requires organization.read
     * and organization.write. See
     * [`service_tier` in the Responses API](https://developers.openai.com/api/reference/resources/responses/methods/create).
     */
    fun update(
        params: ServiceTierSettingUpdateParams
    ): CompletableFuture<OrganizationServiceTierSettings> = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ServiceTierSettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationServiceTierSettings>

    /**
     * A view of [ServiceTierSettingServiceAsync] that provides access to raw HTTP responses for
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
        ): ServiceTierSettingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/service_tier_settings`, but is
         * otherwise the same as [ServiceTierSettingServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            retrieve(ServiceTierSettingRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>>

        /** @see retrieve */
        fun retrieve(
            params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            retrieve(ServiceTierSettingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/service_tier_settings`, but is
         * otherwise the same as [ServiceTierSettingServiceAsync.update].
         */
        fun update(
            params: ServiceTierSettingUpdateParams
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ServiceTierSettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationServiceTierSettings>>
    }
}
