// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.health

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleListPage
import com.openai.models.admin.organization.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleUpdateParams
import com.openai.models.admin.organization.health.alertrules.DeletedHealthAlertRule
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import java.util.function.Consumer

interface AlertRuleService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertRuleService

    /** Create an organization-owned health alert rule. */
    fun create(params: AlertRuleCreateParams): HealthAlertRule =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule

    /** Retrieve the current configuration of an organization-owned health alert rule. */
    fun retrieve(alertRuleId: String): HealthAlertRule =
        retrieve(alertRuleId, AlertRuleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule =
        retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
    ): HealthAlertRule = retrieve(alertRuleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule

    /** @see retrieve */
    fun retrieve(params: AlertRuleRetrieveParams): HealthAlertRule =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(alertRuleId: String, requestOptions: RequestOptions): HealthAlertRule =
        retrieve(alertRuleId, AlertRuleRetrieveParams.none(), requestOptions)

    /**
     * Update an organization-owned health alert rule using its current version. Omitted fields are
     * preserved.
     */
    fun update(alertRuleId: String, params: AlertRuleUpdateParams): HealthAlertRule =
        update(alertRuleId, params, RequestOptions.none())

    /** @see update */
    fun update(
        alertRuleId: String,
        params: AlertRuleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule = update(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see update */
    fun update(params: AlertRuleUpdateParams): HealthAlertRule =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: AlertRuleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule

    /** List organization-owned health alert rules. Follow next even when a page has no data. */
    fun list(): AlertRuleListPage = list(AlertRuleListParams.none())

    /** @see list */
    fun list(
        params: AlertRuleListParams = AlertRuleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AlertRuleListPage

    /** @see list */
    fun list(params: AlertRuleListParams = AlertRuleListParams.none()): AlertRuleListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): AlertRuleListPage =
        list(AlertRuleListParams.none(), requestOptions)

    /** Delete an organization-owned health alert rule using its current version. */
    fun delete(alertRuleId: String, params: AlertRuleDeleteParams): DeletedHealthAlertRule =
        delete(alertRuleId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        alertRuleId: String,
        params: AlertRuleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DeletedHealthAlertRule =
        delete(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see delete */
    fun delete(params: AlertRuleDeleteParams): DeletedHealthAlertRule =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: AlertRuleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DeletedHealthAlertRule

    /** A view of [AlertRuleService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertRuleService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /organization/health/alert_rules`, but is otherwise
         * the same as [AlertRuleService.create].
         */
        @MustBeClosed
        fun create(params: AlertRuleCreateParams): HttpResponseFor<HealthAlertRule> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule>

        /**
         * Returns a raw HTTP response for `get /organization/health/alert_rules/{alert_rule_id}`,
         * but is otherwise the same as [AlertRuleService.retrieve].
         */
        @MustBeClosed
        fun retrieve(alertRuleId: String): HttpResponseFor<HealthAlertRule> =
            retrieve(alertRuleId, AlertRuleRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule> =
            retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams = AlertRuleRetrieveParams.none(),
        ): HttpResponseFor<HealthAlertRule> = retrieve(alertRuleId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: AlertRuleRetrieveParams): HttpResponseFor<HealthAlertRule> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertRuleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<HealthAlertRule> =
            retrieve(alertRuleId, AlertRuleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/health/alert_rules/{alert_rule_id}`,
         * but is otherwise the same as [AlertRuleService.update].
         */
        @MustBeClosed
        fun update(
            alertRuleId: String,
            params: AlertRuleUpdateParams,
        ): HttpResponseFor<HealthAlertRule> = update(alertRuleId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            alertRuleId: String,
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule> =
            update(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: AlertRuleUpdateParams): HttpResponseFor<HealthAlertRule> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule>

        /**
         * Returns a raw HTTP response for `get /organization/health/alert_rules`, but is otherwise
         * the same as [AlertRuleService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<AlertRuleListPage> = list(AlertRuleListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: AlertRuleListParams = AlertRuleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AlertRuleListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: AlertRuleListParams = AlertRuleListParams.none()
        ): HttpResponseFor<AlertRuleListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<AlertRuleListPage> =
            list(AlertRuleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/health/alert_rules/{alert_rule_id}`, but is otherwise the same as
         * [AlertRuleService.delete].
         */
        @MustBeClosed
        fun delete(
            alertRuleId: String,
            params: AlertRuleDeleteParams,
        ): HttpResponseFor<DeletedHealthAlertRule> =
            delete(alertRuleId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            alertRuleId: String,
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DeletedHealthAlertRule> =
            delete(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: AlertRuleDeleteParams): HttpResponseFor<DeletedHealthAlertRule> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DeletedHealthAlertRule>
    }
}
