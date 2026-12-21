// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects.health

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.health.alertrules.DeletedHealthAlertRule
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListPageAsync
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleUpdateParams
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

    /** Create a project-owned health alert rule. Project filters are bound to the URL project. */
    fun create(
        projectId: String,
        params: AlertRuleCreateParams,
    ): CompletableFuture<HealthAlertRule> = create(projectId, params, RequestOptions.none())

    /** @see create */
    fun create(
        projectId: String,
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule> =
        create(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see create */
    fun create(params: AlertRuleCreateParams): CompletableFuture<HealthAlertRule> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule>

    /** Retrieve the current configuration of a health alert rule owned by this project. */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams,
    ): CompletableFuture<HealthAlertRule> = retrieve(alertRuleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        alertRuleId: String,
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule> =
        retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: AlertRuleRetrieveParams): CompletableFuture<HealthAlertRule> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HealthAlertRule>

    /**
     * Update a project-owned health alert rule using its current version. Omitted fields are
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

    /** List health alert rules owned by this project. Follow next even when a page has no data. */
    fun list(projectId: String): CompletableFuture<AlertRuleListPageAsync> =
        list(projectId, AlertRuleListParams.none())

    /** @see list */
    fun list(
        projectId: String,
        params: AlertRuleListParams = AlertRuleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AlertRuleListPageAsync> =
        list(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see list */
    fun list(
        projectId: String,
        params: AlertRuleListParams = AlertRuleListParams.none(),
    ): CompletableFuture<AlertRuleListPageAsync> = list(projectId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AlertRuleListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AlertRuleListPageAsync>

    /** @see list */
    fun list(params: AlertRuleListParams): CompletableFuture<AlertRuleListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        projectId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<AlertRuleListPageAsync> =
        list(projectId, AlertRuleListParams.none(), requestOptions)

    /** Delete a project-owned health alert rule using its current version. */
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
         * Returns a raw HTTP response for `post
         * /organization/projects/{project_id}/health/alert_rules`, but is otherwise the same as
         * [AlertRuleServiceAsync.create].
         */
        fun create(
            projectId: String,
            params: AlertRuleCreateParams,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            create(projectId, params, RequestOptions.none())

        /** @see create */
        fun create(
            projectId: String,
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            create(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see create */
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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleServiceAsync.retrieve].
         */
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(alertRuleId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            alertRuleId: String,
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(params.toBuilder().alertRuleId(alertRuleId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: AlertRuleRetrieveParams
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>>

        /**
         * Returns a raw HTTP response for `post
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleServiceAsync.update].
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
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/health/alert_rules`, but is otherwise the same as
         * [AlertRuleServiceAsync.list].
         */
        fun list(projectId: String): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(projectId, AlertRuleListParams.none())

        /** @see list */
        fun list(
            projectId: String,
            params: AlertRuleListParams = AlertRuleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see list */
        fun list(
            projectId: String,
            params: AlertRuleListParams = AlertRuleListParams.none(),
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(projectId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: AlertRuleListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>>

        /** @see list */
        fun list(
            params: AlertRuleListParams
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            projectId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            list(projectId, AlertRuleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}`, but is otherwise
         * the same as [AlertRuleServiceAsync.delete].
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
