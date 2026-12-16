// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.finetuning

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.finetuning.jobs.FineTuningJob
import com.openai.models.finetuning.jobs.JobCancelParams
import com.openai.models.finetuning.jobs.JobCreateParams
import com.openai.models.finetuning.jobs.JobListEventsPageAsync
import com.openai.models.finetuning.jobs.JobListEventsParams
import com.openai.models.finetuning.jobs.JobListPageAsync
import com.openai.models.finetuning.jobs.JobListParams
import com.openai.models.finetuning.jobs.JobPauseParams
import com.openai.models.finetuning.jobs.JobResumeParams
import com.openai.models.finetuning.jobs.JobRetrieveParams
import com.openai.services.async.finetuning.jobs.CheckpointServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
interface JobServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobServiceAsync

    /** Manage fine-tuning jobs to tailor a model to your specific training data. */
    fun checkpoints(): CheckpointServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Creates a fine-tuning job which begins the process of creating a new model from a given
     * dataset.
     *
     * Response includes details of the enqueued job including job status and the name of the
     * fine-tuned models once complete.
     *
     * [Learn more about
     * fine-tuning](https://developers.openai.com/api/docs/guides/model-optimization)
     */
    @Deprecated("deprecated")
    fun create(params: JobCreateParams): CompletableFuture<FineTuningJob> =
        create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: JobCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob>

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Get info about a fine-tuning job.
     *
     * [Learn more about
     * fine-tuning](https://developers.openai.com/api/docs/guides/model-optimization)
     */
    @Deprecated("deprecated")
    fun retrieve(fineTuningJobId: String): CompletableFuture<FineTuningJob> =
        retrieve(fineTuningJobId, JobRetrieveParams.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        fineTuningJobId: String,
        params: JobRetrieveParams = JobRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob> =
        retrieve(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        fineTuningJobId: String,
        params: JobRetrieveParams = JobRetrieveParams.none(),
    ): CompletableFuture<FineTuningJob> = retrieve(fineTuningJobId, params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        params: JobRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob>

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(params: JobRetrieveParams): CompletableFuture<FineTuningJob> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        fineTuningJobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FineTuningJob> =
        retrieve(fineTuningJobId, JobRetrieveParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * List your organization's fine-tuning jobs
     */
    @Deprecated("deprecated")
    fun list(): CompletableFuture<JobListPageAsync> = list(JobListParams.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(
        params: JobListParams = JobListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobListPageAsync>

    /** @see list */
    @Deprecated("deprecated")
    fun list(params: JobListParams = JobListParams.none()): CompletableFuture<JobListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(requestOptions: RequestOptions): CompletableFuture<JobListPageAsync> =
        list(JobListParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Immediately cancel a fine-tune job.
     */
    @Deprecated("deprecated")
    fun cancel(fineTuningJobId: String): CompletableFuture<FineTuningJob> =
        cancel(fineTuningJobId, JobCancelParams.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        fineTuningJobId: String,
        params: JobCancelParams = JobCancelParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob> =
        cancel(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        fineTuningJobId: String,
        params: JobCancelParams = JobCancelParams.none(),
    ): CompletableFuture<FineTuningJob> = cancel(fineTuningJobId, params, RequestOptions.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        params: JobCancelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob>

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(params: JobCancelParams): CompletableFuture<FineTuningJob> =
        cancel(params, RequestOptions.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        fineTuningJobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FineTuningJob> =
        cancel(fineTuningJobId, JobCancelParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Get status updates for a fine-tuning job.
     */
    @Deprecated("deprecated")
    fun listEvents(fineTuningJobId: String): CompletableFuture<JobListEventsPageAsync> =
        listEvents(fineTuningJobId, JobListEventsParams.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        fineTuningJobId: String,
        params: JobListEventsParams = JobListEventsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobListEventsPageAsync> =
        listEvents(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        fineTuningJobId: String,
        params: JobListEventsParams = JobListEventsParams.none(),
    ): CompletableFuture<JobListEventsPageAsync> =
        listEvents(fineTuningJobId, params, RequestOptions.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        params: JobListEventsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobListEventsPageAsync>

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(params: JobListEventsParams): CompletableFuture<JobListEventsPageAsync> =
        listEvents(params, RequestOptions.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        fineTuningJobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<JobListEventsPageAsync> =
        listEvents(fineTuningJobId, JobListEventsParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Pause a fine-tune job.
     */
    @Deprecated("deprecated")
    fun pause(fineTuningJobId: String): CompletableFuture<FineTuningJob> =
        pause(fineTuningJobId, JobPauseParams.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        fineTuningJobId: String,
        params: JobPauseParams = JobPauseParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob> =
        pause(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        fineTuningJobId: String,
        params: JobPauseParams = JobPauseParams.none(),
    ): CompletableFuture<FineTuningJob> = pause(fineTuningJobId, params, RequestOptions.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        params: JobPauseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob>

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(params: JobPauseParams): CompletableFuture<FineTuningJob> =
        pause(params, RequestOptions.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        fineTuningJobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FineTuningJob> =
        pause(fineTuningJobId, JobPauseParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Resume a fine-tune job.
     */
    @Deprecated("deprecated")
    fun resume(fineTuningJobId: String): CompletableFuture<FineTuningJob> =
        resume(fineTuningJobId, JobResumeParams.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        fineTuningJobId: String,
        params: JobResumeParams = JobResumeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob> =
        resume(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        fineTuningJobId: String,
        params: JobResumeParams = JobResumeParams.none(),
    ): CompletableFuture<FineTuningJob> = resume(fineTuningJobId, params, RequestOptions.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        params: JobResumeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FineTuningJob>

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(params: JobResumeParams): CompletableFuture<FineTuningJob> =
        resume(params, RequestOptions.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        fineTuningJobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FineTuningJob> =
        resume(fineTuningJobId, JobResumeParams.none(), requestOptions)

    /** A view of [JobServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobServiceAsync.WithRawResponse

        /** Manage fine-tuning jobs to tailor a model to your specific training data. */
        fun checkpoints(): CheckpointServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs`, but is otherwise the same as
         * [JobServiceAsync.create].
         */
        @Deprecated("deprecated")
        fun create(params: JobCreateParams): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        fun create(
            params: JobCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>>

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs/{fine_tuning_job_id}`, but is
         * otherwise the same as [JobServiceAsync.retrieve].
         */
        @Deprecated("deprecated")
        fun retrieve(fineTuningJobId: String): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            retrieve(fineTuningJobId, JobRetrieveParams.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        fun retrieve(
            fineTuningJobId: String,
            params: JobRetrieveParams = JobRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            retrieve(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see retrieve */
        @Deprecated("deprecated")
        fun retrieve(
            fineTuningJobId: String,
            params: JobRetrieveParams = JobRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            retrieve(fineTuningJobId, params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        fun retrieve(
            params: JobRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>>

        /** @see retrieve */
        @Deprecated("deprecated")
        fun retrieve(params: JobRetrieveParams): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        fun retrieve(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            retrieve(fineTuningJobId, JobRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs`, but is otherwise the same as
         * [JobServiceAsync.list].
         */
        @Deprecated("deprecated")
        fun list(): CompletableFuture<HttpResponseFor<JobListPageAsync>> =
            list(JobListParams.none())

        /** @see list */
        @Deprecated("deprecated")
        fun list(
            params: JobListParams = JobListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobListPageAsync>>

        /** @see list */
        @Deprecated("deprecated")
        fun list(
            params: JobListParams = JobListParams.none()
        ): CompletableFuture<HttpResponseFor<JobListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        @Deprecated("deprecated")
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<JobListPageAsync>> =
            list(JobListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/cancel`, but
         * is otherwise the same as [JobServiceAsync.cancel].
         */
        @Deprecated("deprecated")
        fun cancel(fineTuningJobId: String): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            cancel(fineTuningJobId, JobCancelParams.none())

        /** @see cancel */
        @Deprecated("deprecated")
        fun cancel(
            fineTuningJobId: String,
            params: JobCancelParams = JobCancelParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            cancel(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see cancel */
        @Deprecated("deprecated")
        fun cancel(
            fineTuningJobId: String,
            params: JobCancelParams = JobCancelParams.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            cancel(fineTuningJobId, params, RequestOptions.none())

        /** @see cancel */
        @Deprecated("deprecated")
        fun cancel(
            params: JobCancelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>>

        /** @see cancel */
        @Deprecated("deprecated")
        fun cancel(params: JobCancelParams): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            cancel(params, RequestOptions.none())

        /** @see cancel */
        @Deprecated("deprecated")
        fun cancel(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            cancel(fineTuningJobId, JobCancelParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs/{fine_tuning_job_id}/events`, but
         * is otherwise the same as [JobServiceAsync.listEvents].
         */
        @Deprecated("deprecated")
        fun listEvents(
            fineTuningJobId: String
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>> =
            listEvents(fineTuningJobId, JobListEventsParams.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        fun listEvents(
            fineTuningJobId: String,
            params: JobListEventsParams = JobListEventsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>> =
            listEvents(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see listEvents */
        @Deprecated("deprecated")
        fun listEvents(
            fineTuningJobId: String,
            params: JobListEventsParams = JobListEventsParams.none(),
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>> =
            listEvents(fineTuningJobId, params, RequestOptions.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        fun listEvents(
            params: JobListEventsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>>

        /** @see listEvents */
        @Deprecated("deprecated")
        fun listEvents(
            params: JobListEventsParams
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>> =
            listEvents(params, RequestOptions.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        fun listEvents(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<JobListEventsPageAsync>> =
            listEvents(fineTuningJobId, JobListEventsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/pause`, but
         * is otherwise the same as [JobServiceAsync.pause].
         */
        @Deprecated("deprecated")
        fun pause(fineTuningJobId: String): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            pause(fineTuningJobId, JobPauseParams.none())

        /** @see pause */
        @Deprecated("deprecated")
        fun pause(
            fineTuningJobId: String,
            params: JobPauseParams = JobPauseParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            pause(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see pause */
        @Deprecated("deprecated")
        fun pause(
            fineTuningJobId: String,
            params: JobPauseParams = JobPauseParams.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            pause(fineTuningJobId, params, RequestOptions.none())

        /** @see pause */
        @Deprecated("deprecated")
        fun pause(
            params: JobPauseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>>

        /** @see pause */
        @Deprecated("deprecated")
        fun pause(params: JobPauseParams): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            pause(params, RequestOptions.none())

        /** @see pause */
        @Deprecated("deprecated")
        fun pause(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            pause(fineTuningJobId, JobPauseParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/resume`, but
         * is otherwise the same as [JobServiceAsync.resume].
         */
        @Deprecated("deprecated")
        fun resume(fineTuningJobId: String): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            resume(fineTuningJobId, JobResumeParams.none())

        /** @see resume */
        @Deprecated("deprecated")
        fun resume(
            fineTuningJobId: String,
            params: JobResumeParams = JobResumeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            resume(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see resume */
        @Deprecated("deprecated")
        fun resume(
            fineTuningJobId: String,
            params: JobResumeParams = JobResumeParams.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            resume(fineTuningJobId, params, RequestOptions.none())

        /** @see resume */
        @Deprecated("deprecated")
        fun resume(
            params: JobResumeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FineTuningJob>>

        /** @see resume */
        @Deprecated("deprecated")
        fun resume(params: JobResumeParams): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            resume(params, RequestOptions.none())

        /** @see resume */
        @Deprecated("deprecated")
        fun resume(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FineTuningJob>> =
            resume(fineTuningJobId, JobResumeParams.none(), requestOptions)
    }
}
