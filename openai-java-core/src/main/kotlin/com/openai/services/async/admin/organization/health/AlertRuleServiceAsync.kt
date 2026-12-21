// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.health

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleListPageAsync
import com.openai.models.admin.organization.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleUpdateParams
import com.openai.models.admin.organization.health.alertrules.DeletedHealthAlertRule
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AlertRuleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertRuleServiceAsync

    /** Create an organization-owned health alert rule. */
    fun create(params: AlertRuleCreateParams): CompletableFuture<HealthAlertRule> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule>

    /** Retrieve the current configuration of an organization-owned health alert rule. */
    fun retrieve(alertRuleId: String): CompletableFuture<HealthAlertRule> =
        retrieve(alertRuleId, AlertRuleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule> =
        retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
    ): CompletableFuture<HealthAlertRule> = retrieve(alertRuleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule>

    /** @see retrieve */
    fun retrieve(params: AlertRuleRetrieveParams): CompletableFuture<HealthAlertRule> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<HealthAlertRule> =
        retrieve(alertRuleId, AlertRuleRetrieveParams.none(), requestOptions)

    /**
     * Update an organization-owned health alert rule using its current version. Omitted fields are
     * preserved.
     */
    fun update(
        alertRuleId: String,
        params: AlertRuleUpdateParams,
    ): CompletableFuture<HealthAlertRule> = update(alertRuleId, params, RequestOptions.none())

    /** @see update */
    fun update(
        alertRuleId: String,
        params: AlertRuleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule> =
        update(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see update */
    fun update(params: AlertRuleUpdateParams): CompletableFuture<HealthAlertRule> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: AlertRuleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule>

    /** List organization-owned health alert rules. Follow next even when a page has no data. */
    fun list(): CompletableFuture<AlertRuleListPageAsync> = list(AlertRuleListParams.none())

    /** @see list */
    fun list(
        params: AlertRuleListParams = AlertRuleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AlertRuleListPageAsync>

    /** @see list */
    fun list(
        params: AlertRuleListParams = AlertRuleListParams.none()
    ): CompletableFuture<AlertRuleListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<AlertRuleListPageAsync> =
        list(AlertRuleListParams.none(), requestOptions)

    /** Delete an organization-owned health alert rule using its current version. */
    fun delete(
        alertRuleId: String,
        params: AlertRuleDeleteParams,
    ): CompletableFuture<DeletedHealthAlertRule> =
        delete(alertRuleId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        alertRuleId: String,
        params: AlertRuleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DeletedHealthAlertRule> =
        delete(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see delete */
    fun delete(params: AlertRuleDeleteParams): CompletableFuture<DeletedHealthAlertRule> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: AlertRuleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DeletedHealthAlertRule>

    /**
     * A view of [AlertRuleServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AlertRuleServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /organization/health/alert_rules`, but is otherwise
         * the same as [AlertRuleServiceAsync.create].
         */
        fun create(
            params: AlertRuleCreateParams
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>>

        /**
         * Returns a raw HTTP response for `get /organization/health/alert_rules/{alert_rule_id}`,
         * but is otherwise the same as [AlertRuleServiceAsync.retrieve].
         */
        fun retrieve(alertRuleId: String): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(alertRuleId, AlertRuleRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(alertRuleId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>>

        /** @see retrieve */
        fun retrieve(
            params: AlertRuleRetrieveParams
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            alertRuleId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(alertRuleId, AlertRuleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/health/alert_rules/{alert_rule_id}`,
         * but is otherwise the same as [AlertRuleServiceAsync.update].
         */
        fun update(
            alertRuleId: String,
            params: AlertRuleUpdateParams,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            update(alertRuleId, params, RequestOptions.none())

        /** @see update */
        fun update(
            alertRuleId: String,
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            update(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see update */
        fun update(
            params: AlertRuleUpdateParams
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>>

        /**
         * Returns a raw HTTP response for `get /organization/health/alert_rules`, but is otherwise
         * the same as [AlertRuleServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(AlertRuleListParams.none())

        /** @see list */
        fun list(
            params: AlertRuleListParams = AlertRuleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>>

        /** @see list */
        fun list(
            params: AlertRuleListParams = AlertRuleListParams.none()
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(AlertRuleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/health/alert_rules/{alert_rule_id}`, but is otherwise the same as
         * [AlertRuleServiceAsync.delete].
         */
        fun delete(
            alertRuleId: String,
            params: AlertRuleDeleteParams,
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>> =
            delete(alertRuleId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            alertRuleId: String,
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>> =
            delete(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: AlertRuleDeleteParams
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>>
    }
}
