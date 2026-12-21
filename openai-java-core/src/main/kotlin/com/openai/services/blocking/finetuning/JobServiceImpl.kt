// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.finetuning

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
import com.openai.models.finetuning.jobs.FineTuningJob
import com.openai.models.finetuning.jobs.JobCancelParams
import com.openai.models.finetuning.jobs.JobCreateParams
import com.openai.models.finetuning.jobs.JobListEventsPage
import com.openai.models.finetuning.jobs.JobListEventsPageResponse
import com.openai.models.finetuning.jobs.JobListEventsParams
import com.openai.models.finetuning.jobs.JobListPage
import com.openai.models.finetuning.jobs.JobListPageResponse
import com.openai.models.finetuning.jobs.JobListParams
import com.openai.models.finetuning.jobs.JobPauseParams
import com.openai.models.finetuning.jobs.JobResumeParams
import com.openai.models.finetuning.jobs.JobRetrieveParams
import com.openai.services.blocking.finetuning.jobs.CheckpointService
import com.openai.services.blocking.finetuning.jobs.CheckpointServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
class JobServiceImpl internal constructor(private val clientOptions: ClientOptions) : JobService {

    private val withRawResponse: JobService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val checkpoints: CheckpointService by lazy { CheckpointServiceImpl(clientOptions) }

    override fun withRawResponse(): JobService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService =
        JobServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Manage fine-tuning jobs to tailor a model to your specific training data. */
    override fun checkpoints(): CheckpointService = checkpoints

    @Deprecated("deprecated")
    override fun create(params: JobCreateParams, requestOptions: RequestOptions): FineTuningJob =
        // post /fine_tuning/jobs
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().create(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun retrieve(
        params: JobRetrieveParams,
        requestOptions: RequestOptions,
    ): FineTuningJob =
        // get /fine_tuning/jobs/{fine_tuning_job_id}
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun list(params: JobListParams, requestOptions: RequestOptions): JobListPage =
        // get /fine_tuning/jobs
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().list(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun cancel(params: JobCancelParams, requestOptions: RequestOptions): FineTuningJob =
        // post /fine_tuning/jobs/{fine_tuning_job_id}/cancel
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().cancel(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun listEvents(
        params: JobListEventsParams,
        requestOptions: RequestOptions,
    ): JobListEventsPage =
        // get /fine_tuning/jobs/{fine_tuning_job_id}/events
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().listEvents(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun pause(params: JobPauseParams, requestOptions: RequestOptions): FineTuningJob =
        // post /fine_tuning/jobs/{fine_tuning_job_id}/pause
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().pause(params, requestOptions).parse()
        }

    @Deprecated("deprecated")
    override fun resume(params: JobResumeParams, requestOptions: RequestOptions): FineTuningJob =
        // post /fine_tuning/jobs/{fine_tuning_job_id}/resume
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().resume(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        JobService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val checkpoints: CheckpointService.WithRawResponse by lazy {
            CheckpointServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): JobService.WithRawResponse =
            JobServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Manage fine-tuning jobs to tailor a model to your specific training data. */
        override fun checkpoints(): CheckpointService.WithRawResponse = checkpoints

        private val createHandler: Handler<FineTuningJob> =
            jsonHandler(clientOptions.jsonMapper, FineTuningJob::class.javaObjectType)

        @Deprecated("deprecated")
        override fun create(
            params: JobCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            requestOptions.observeCall(clientOptions) { createRaw(params, it) }

        private fun createRaw(
            params: JobCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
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

        private val retrieveHandler: Handler<FineTuningJob> =
            jsonHandler(clientOptions.jsonMapper, FineTuningJob::class.javaObjectType)

        @Deprecated("deprecated")
        override fun retrieve(
            params: JobRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: JobRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fineTuningJobId", params.fineTuningJobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs", params._pathParam(0))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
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

        private val listHandler: Handler<JobListPageResponse> =
            jsonHandler(clientOptions.jsonMapper, JobListPageResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun list(
            params: JobListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListPage> =
            requestOptions.observeCall(clientOptions) { listRaw(params, it) }

        private fun listRaw(
            params: JobListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs")
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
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
                        JobListPage.builder()
                            .service(JobServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val cancelHandler: Handler<FineTuningJob> =
            jsonHandler(clientOptions.jsonMapper, FineTuningJob::class.javaObjectType)

        @Deprecated("deprecated")
        override fun cancel(
            params: JobCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            requestOptions.observeCall(clientOptions) { cancelRaw(params, it) }

        private fun cancelRaw(
            params: JobCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fineTuningJobId", params.fineTuningJobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs", params._pathParam(0), "cancel")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { cancelHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listEventsHandler: Handler<JobListEventsPageResponse> =
            jsonHandler(clientOptions.jsonMapper, JobListEventsPageResponse::class.javaObjectType)

        @Deprecated("deprecated")
        override fun listEvents(
            params: JobListEventsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListEventsPage> =
            requestOptions.observeCall(clientOptions) { listEventsRaw(params, it) }

        private fun listEventsRaw(
            params: JobListEventsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListEventsPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fineTuningJobId", params.fineTuningJobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs", params._pathParam(0), "events")
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listEventsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        JobListEventsPage.builder()
                            .service(JobServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val pauseHandler: Handler<FineTuningJob> =
            jsonHandler(clientOptions.jsonMapper, FineTuningJob::class.javaObjectType)

        @Deprecated("deprecated")
        override fun pause(
            params: JobPauseParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            requestOptions.observeCall(clientOptions) { pauseRaw(params, it) }

        private fun pauseRaw(
            params: JobPauseParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fineTuningJobId", params.fineTuningJobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs", params._pathParam(0), "pause")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { pauseHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val resumeHandler: Handler<FineTuningJob> =
            jsonHandler(clientOptions.jsonMapper, FineTuningJob::class.javaObjectType)

        @Deprecated("deprecated")
        override fun resume(
            params: JobResumeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            requestOptions.observeCall(clientOptions) { resumeRaw(params, it) }

        private fun resumeRaw(
            params: JobResumeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fineTuningJobId", params.fineTuningJobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("fine_tuning", "jobs", params._pathParam(0), "resume")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().bearerAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { resumeHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
