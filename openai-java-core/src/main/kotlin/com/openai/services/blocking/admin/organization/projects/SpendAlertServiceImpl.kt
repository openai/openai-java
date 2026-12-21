// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.projects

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
import com.openai.core.prepare
import com.openai.models.admin.organization.projects.spendalerts.ProjectSpendAlert
import com.openai.models.admin.organization.projects.spendalerts.ProjectSpendAlertDeleted
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertCreateParams
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertDeleteParams
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertListPage
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertListPageResponse
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertListParams
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertRetrieveParams
import com.openai.models.admin.organization.projects.spendalerts.SpendAlertUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class SpendAlertServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SpendAlertService {

    private val withRawResponse: SpendAlertService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SpendAlertService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SpendAlertService =
        SpendAlertServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: SpendAlertCreateParams,
        requestOptions: RequestOptions,
    ): ProjectSpendAlert =
        // post /organization/projects/{project_id}/spend_alerts
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(
        params: SpendAlertRetrieveParams,
        requestOptions: RequestOptions,
    ): ProjectSpendAlert =
        // get /organization/projects/{project_id}/spend_alerts/{alert_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: SpendAlertUpdateParams,
        requestOptions: RequestOptions,
    ): ProjectSpendAlert =
        // post /organization/projects/{project_id}/spend_alerts/{alert_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    override fun list(
        params: SpendAlertListParams,
        requestOptions: RequestOptions,
    ): SpendAlertListPage =
        // get /organization/projects/{project_id}/spend_alerts
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    override fun delete(
        params: SpendAlertDeleteParams,
        requestOptions: RequestOptions,
    ): ProjectSpendAlertDeleted =
        // delete /organization/projects/{project_id}/spend_alerts/{alert_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SpendAlertService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SpendAlertService.WithRawResponse =
            SpendAlertServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ProjectSpendAlert> =
            jsonHandler(clientOptions.jsonMapper, ProjectSpendAlert::class.javaObjectType)

        override fun create(
            params: SpendAlertCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: SpendAlertCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> {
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
                        "spend_alerts",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<ProjectSpendAlert> =
            jsonHandler(clientOptions.jsonMapper, ProjectSpendAlert::class.javaObjectType)

        override fun retrieve(
            params: SpendAlertRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: SpendAlertRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertId", params.alertId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "spend_alerts",
                        params._pathParam(1),
                    )
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<ProjectSpendAlert> =
            jsonHandler(clientOptions.jsonMapper, ProjectSpendAlert::class.javaObjectType)

        override fun update(
            params: SpendAlertUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: SpendAlertUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlert> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertId", params.alertId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "spend_alerts",
                        params._pathParam(1),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<SpendAlertListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, SpendAlertListPageResponse::class.javaObjectType)

        override fun list(
            params: SpendAlertListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SpendAlertListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: SpendAlertListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SpendAlertListPage> {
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
                        "spend_alerts",
                    )
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        SpendAlertListPage.builder()
                            .service(SpendAlertServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<ProjectSpendAlertDeleted> =
            jsonHandler(clientOptions.jsonMapper, ProjectSpendAlertDeleted::class.javaObjectType)

        override fun delete(
            params: SpendAlertDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlertDeleted> =
            requestOptions.observeCall(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: SpendAlertDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectSpendAlertDeleted> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("alertId", params.alertId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "projects",
                        params._pathParam(0),
                        "spend_alerts",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
