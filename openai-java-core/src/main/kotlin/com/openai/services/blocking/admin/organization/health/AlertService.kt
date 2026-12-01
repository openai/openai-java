// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.health

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alerts.AlertRetrieveParams
import com.openai.models.admin.organization.health.alerts.HealthAlert
import java.util.function.Consumer

interface AlertService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertService

    /** Retrieve an immutable trigger or recovery snapshot, retained for 30 days. */
    fun retrieve(alertId: String): HealthAlert = retrieve(alertId, AlertRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlert = retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
    ): HealthAlert = retrieve(alertId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlert

    /** @see retrieve */
    fun retrieve(params: AlertRetrieveParams): HealthAlert = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(alertId: String, requestOptions: RequestOptions): HealthAlert =
        retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

    /** A view of [AlertService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/health/alerts/{alert_id}`, but is
         * otherwise the same as [AlertService.retrieve].
         */
        @MustBeClosed
        fun retrieve(alertId: String): HttpResponseFor<HealthAlert> =
            retrieve(alertId, AlertRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlert> =
            retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
        ): HttpResponseFor<HealthAlert> = retrieve(alertId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlert>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: AlertRetrieveParams): HttpResponseFor<HealthAlert> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HealthAlert> =
            retrieve(alertId, AlertRetrieveParams.none(), requestOptions)
    }
}
