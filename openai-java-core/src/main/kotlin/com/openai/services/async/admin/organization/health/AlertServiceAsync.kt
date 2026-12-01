// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.health

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alerts.AlertRetrieveParams
import com.openai.models.admin.organization.health.alerts.HealthAlert
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AlertServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertServiceAsync

    /** Retrieve an immutable trigger or recovery snapshot, retained for 30 days. */
    fun retrieve(alertId: String): CompletableFuture<HealthAlert> =
        retrieve(alertId, AlertRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlert> =
        retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
    ): CompletableFuture<HealthAlert> = retrieve(alertId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlert>

    /** @see retrieve */
    fun retrieve(params: AlertRetrieveParams): CompletableFuture<HealthAlert> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(alertId: String, requestOptions: RequestOptions): CompletableFuture<HealthAlert> =
        retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

    /** A view of [AlertServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AlertServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/health/alerts/{alert_id}`, but is
         * otherwise the same as [AlertServiceAsync.retrieve].
         */
        fun retrieve(alertId: String): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(alertId, AlertRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(alertId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlert>>

        /** @see retrieve */
        fun retrieve(params: AlertRetrieveParams): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            alertId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(alertId, AlertRetrieveParams.none(), requestOptions)
    }
}
