// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.projects.health

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alertrules.DeletedHealthAlertRule
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListPage
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleUpdateParams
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

    /** Create a project-owned health alert rule. Project filters are bound to the URL project. */
    fun create(projectId: String, params: AlertRuleCreateParams): HealthAlertRule =
        create(projectId, params, RequestOptions.none())

    /** @see create */
    fun create(
        projectId: String,
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule = create(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see create */
    fun create(params: AlertRuleCreateParams): HealthAlertRule =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule

    /** Retrieve the current configuration of a health alert rule owned by this project. */
    fun retrieve(alertRuleId: String, params: AlertRuleRetrieveParams): HealthAlertRule =
        retrieve(alertRuleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule =
        retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: AlertRuleRetrieveParams): HealthAlertRule =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HealthAlertRule

    /**
     * Update a project-owned health alert rule using its current version. Omitted fields are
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

    /** List health alert rules owned by this project. Follow next even when a page has no data. */
    fun list(projectId: String): AlertRuleListPage = list(projectId, AlertRuleListParams.none())

    /** @see list */
    fun list(
        projectId: String,
        params: AlertRuleListParams = AlertRuleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AlertRuleListPage = list(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see list */
    fun list(
        projectId: String,
        params: AlertRuleListParams = AlertRuleListParams.none(),
    ): AlertRuleListPage = list(projectId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AlertRuleListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AlertRuleListPage

    /** @see list */
    fun list(params: AlertRuleListParams): AlertRuleListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(projectId: String, requestOptions: RequestOptions): AlertRuleListPage =
        list(projectId, AlertRuleListParams.none(), requestOptions)

    /** Delete a project-owned health alert rule using its current version. */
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
         * Returns a raw HTTP response for `post
         * /organization/projects/{project_id}/health/alert_rules`, but is otherwise the same as
         * [AlertRuleService.create].
         */
        @MustBeClosed
        fun create(
            projectId: String,
            params: AlertRuleCreateParams,
        ): HttpResponseFor<HealthAlertRule> = create(projectId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            projectId: String,
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule> =
            create(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see create */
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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams,
        ): HttpResponseFor<HealthAlertRule> = retrieve(alertRuleId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule> =
            retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: AlertRuleRetrieveParams): HttpResponseFor<HealthAlertRule> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<HealthAlertRule>

        /**
         * Returns a raw HTTP response for `post
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleService.update].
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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/health/alert_rules`, but is otherwise the same as
         * [AlertRuleService.list].
         */
        @MustBeClosed
        fun list(projectId: String): HttpResponseFor<AlertRuleListPage> =
            list(projectId, AlertRuleListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            projectId: String,
            params: AlertRuleListParams = AlertRuleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AlertRuleListPage> =
            list(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            projectId: String,
            params: AlertRuleListParams = AlertRuleListParams.none(),
        ): HttpResponseFor<AlertRuleListPage> = list(projectId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: AlertRuleListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AlertRuleListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: AlertRuleListParams): HttpResponseFor<AlertRuleListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            projectId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AlertRuleListPage> =
            list(projectId, AlertRuleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleService.delete].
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
