// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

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
import com.openai.models.admin.organization.externalstorage.ExternalStorageConfiguration
import com.openai.models.admin.organization.externalstorage.ExternalStorageCreateParams
import com.openai.models.admin.organization.externalstorage.ExternalStorageDeleteParams
import com.openai.models.admin.organization.externalstorage.ExternalStorageDeleted
import com.openai.models.admin.organization.externalstorage.ExternalStorageListPage
import com.openai.models.admin.organization.externalstorage.ExternalStorageListPageResponse
import com.openai.models.admin.organization.externalstorage.ExternalStorageListParams
import com.openai.models.admin.organization.externalstorage.ExternalStorageRetrieveParams
import com.openai.models.admin.organization.externalstorage.ExternalStorageValidateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ExternalStorageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ExternalStorageService {

    private val withRawResponse: ExternalStorageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ExternalStorageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExternalStorageService =
        ExternalStorageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ExternalStorageCreateParams,
        requestOptions: RequestOptions,
    ): ExternalStorageConfiguration =
        // post /organization/external_storage
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    override fun retrieve(
        params: ExternalStorageRetrieveParams,
        requestOptions: RequestOptions,
    ): ExternalStorageConfiguration =
        // get /organization/external_storage/{external_storage_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun list(
        params: ExternalStorageListParams,
        requestOptions: RequestOptions,
    ): ExternalStorageListPage =
        // get /organization/external_storage
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    override fun delete(
        params: ExternalStorageDeleteParams,
        requestOptions: RequestOptions,
    ): ExternalStorageDeleted =
        // delete /organization/external_storage/{external_storage_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().delete(params, requestOptions).parse()
        }

    override fun validate(
        params: ExternalStorageValidateParams,
        requestOptions: RequestOptions,
    ): ExternalStorageConfiguration =
        // post /organization/external_storage/{external_storage_id}/validate
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().validate(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ExternalStorageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ExternalStorageService.WithRawResponse =
            ExternalStorageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ExternalStorageConfiguration> =
            jsonHandler(
                clientOptions.jsonMapper,
                ExternalStorageConfiguration::class.javaObjectType,
            )

        override fun create(
            params: ExternalStorageCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: ExternalStorageCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "external_storage")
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

        private val retrieveHandler: Handler<ExternalStorageConfiguration> =
            jsonHandler(
                clientOptions.jsonMapper,
                ExternalStorageConfiguration::class.javaObjectType,
            )

        override fun retrieve(
            params: ExternalStorageRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: ExternalStorageRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("externalStorageId", params.externalStorageId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "external_storage", params._pathParam(0))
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

        private val listHandler: Handler<ExternalStorageListPageResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                ExternalStorageListPageResponse::class.javaObjectType,
            )

        override fun list(
            params: ExternalStorageListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: ExternalStorageListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "external_storage")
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
                        ExternalStorageListPage.builder()
                            .service(ExternalStorageServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<ExternalStorageDeleted> =
            jsonHandler(clientOptions.jsonMapper, ExternalStorageDeleted::class.javaObjectType)

        override fun delete(
            params: ExternalStorageDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageDeleted> =
            requestOptions.observeCall(clientOptions) { deleteRaw(params, it) }

        private fun deleteRaw(
            params: ExternalStorageDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageDeleted> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("externalStorageId", params.externalStorageId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "external_storage", params._pathParam(0))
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

        private val validateHandler: Handler<ExternalStorageConfiguration> =
            jsonHandler(
                clientOptions.jsonMapper,
                ExternalStorageConfiguration::class.javaObjectType,
            )

        override fun validate(
            params: ExternalStorageValidateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> =
            requestOptions.observeCall(clientOptions) { validateRaw(params, it) }

        private fun validateRaw(
            params: ExternalStorageValidateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExternalStorageConfiguration> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("externalStorageId", params.externalStorageId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "organization",
                        "external_storage",
                        params._pathParam(0),
                        "validate",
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
                    .use { validateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
