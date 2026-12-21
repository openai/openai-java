// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.servicetiersettings.OrganizationServiceTierSettings
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingRetrieveParams
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingUpdateParams
import java.util.function.Consumer

interface ServiceTierSettingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceTierSettingService

    /** Retrieve the enabled tiers for the organization bound to the Admin API key. */
    fun retrieve(): OrganizationServiceTierSettings =
        retrieve(ServiceTierSettingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationServiceTierSettings

    /** @see retrieve */
    fun retrieve(
        params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none()
    ): OrganizationServiceTierSettings = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): OrganizationServiceTierSettings =
        retrieve(ServiceTierSettingRetrieveParams.none(), requestOptions)

    /**
     * Choose which service tiers requests in this organization can use. Requires organization.read
     * and organization.write. See
     * [`service_tier` in the Responses API](https://developers.openai.com/api/reference/resources/responses/methods/create).
     */
    fun update(params: ServiceTierSettingUpdateParams): OrganizationServiceTierSettings =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ServiceTierSettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationServiceTierSettings

    /**
     * A view of [ServiceTierSettingService] that provides access to raw HTTP responses for each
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
        ): ServiceTierSettingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/service_tier_settings`, but is
         * otherwise the same as [ServiceTierSettingService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<OrganizationServiceTierSettings> =
            retrieve(ServiceTierSettingRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationServiceTierSettings>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ServiceTierSettingRetrieveParams = ServiceTierSettingRetrieveParams.none()
        ): HttpResponseFor<OrganizationServiceTierSettings> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            requestOptions: RequestOptions
        ): HttpResponseFor<OrganizationServiceTierSettings> =
            retrieve(ServiceTierSettingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/service_tier_settings`, but is
         * otherwise the same as [ServiceTierSettingService.update].
         */
        @MustBeClosed
        fun update(
            params: ServiceTierSettingUpdateParams
        ): HttpResponseFor<OrganizationServiceTierSettings> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ServiceTierSettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationServiceTierSettings>
    }
}
