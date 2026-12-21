// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects.health

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.checkRequired
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.json
import com.openai.core.http.parseable
import com.openai.core.prepareAsync
import com.openai.models.admin.organization.health.alertrules.DeletedHealthAlertRule
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListPageAsync
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListPageResponse
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class AlertRuleServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AlertRuleServiceAsync {

    private val withRawResponse: AlertRuleServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AlertRuleServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertRuleServiceAsync =
        AlertRuleServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: AlertRuleCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HealthAlertRule> =
        // post /organization/projects/{project_id}/health/alert_rules
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).thenApply { it.parse() }
        }

    override fun retrieve(
        params: AlertRuleRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HealthAlertRule> =
        // get /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun update(
        params: AlertRuleUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HealthAlertRule> =
        // post /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).thenApply { it.parse() }
        }

    override fun list(
        params: AlertRuleListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AlertRuleListPageAsync> =
        // get /organization/projects/{project_id}/health/alert_rules
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).thenApply { it.parse() }
        }

    override fun delete(
        params: AlertRuleDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DeletedHealthAlertRule> =
        // delete /organization/projects/{project_id}/health/alert_rules/{alert_rule_id}
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AlertRuleServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AlertRuleServiceAsync.WithRawResponse =
            AlertRuleServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<HealthAlertRule> =
            jsonHandler(clientOptions.jsonMapper, HealthAlertRule::class.javaObjectType)

        override fun create(
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            requestOptions.observeCallAsync(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: AlertRuleCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectId", params.projectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "health",
                        "alert_rules",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<HealthAlertRule> =
            jsonHandler(clientOptions.jsonMapper, HealthAlertRule::class.javaObjectType)

        override fun retrieve(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: AlertRuleRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertRuleId", params.alertRuleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "health",
                        "alert_rules",
                        params._pathParam(1),
                    )
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<HealthAlertRule> =
            jsonHandler(clientOptions.jsonMapper, HealthAlertRule::class.javaObjectType)

        override fun update(
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> =
            requestOptions.observeCallAsync(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: AlertRuleUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<HealthAlertRule>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertRuleId", params.alertRuleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "health",
                        "alert_rules",
                        params._pathParam(1),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<AlertRuleListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, AlertRuleListPageResponse::class.javaObjectType)

        override fun list(
            params: AlertRuleListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> =
            requestOptions.observeCallAsync(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: AlertRuleListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AlertRuleListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectId", params.projectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "health",
                        "alert_rules",
                    )
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                AlertRuleListPageAsync.builder()
                                    .service(AlertRuleServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<DeletedHealthAlertRule> =
            jsonHandler(clientOptions.jsonMapper, DeletedHealthAlertRule::class.javaObjectType)

        override fun delete(
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>> =
            requestOptions.observeCallAsync(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: AlertRuleDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DeletedHealthAlertRule>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertRuleId", params.alertRuleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "health",
                        "alert_rules",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
