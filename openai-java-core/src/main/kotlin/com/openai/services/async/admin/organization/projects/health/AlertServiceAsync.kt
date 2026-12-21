// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects.health

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alerts.HealthAlert
import com.openai.models.admin.organization.projects.health.alerts.AlertRetrieveParams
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

    /**
     * Retrieve a retained notification owned by this project using an organization Admin API key.
     */
    fun retrieve(alertId: String, params: AlertRetrieveParams): CompletableFuture<HealthAlert> =
        retrieve(alertId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlert> =
        retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: AlertRetrieveParams): CompletableFuture<HealthAlert> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlert>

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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/health/alerts/{alert_id}`, but is otherwise the same
         * as [AlertServiceAsync.retrieve].
         */
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams,
        ): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(alertId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(params: AlertRetrieveParams): CompletableFuture<HttpResponseFor<HealthAlert>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlert>>
    }
}
