// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.finetuning

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.finetuning.jobs.FineTuningJob
import com.openai.models.finetuning.jobs.JobCancelParams
import com.openai.models.finetuning.jobs.JobCreateParams
import com.openai.models.finetuning.jobs.JobListEventsPage
import com.openai.models.finetuning.jobs.JobListEventsParams
import com.openai.models.finetuning.jobs.JobListPage
import com.openai.models.finetuning.jobs.JobListParams
import com.openai.models.finetuning.jobs.JobPauseParams
import com.openai.models.finetuning.jobs.JobResumeParams
import com.openai.models.finetuning.jobs.JobRetrieveParams
import com.openai.services.blocking.finetuning.jobs.CheckpointService
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
interface JobService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService

    /** Manage fine-tuning jobs to tailor a model to your specific training data. */
    fun checkpoints(): CheckpointService =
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
    fun create(params: JobCreateParams): FineTuningJob = create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: JobCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob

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
    fun retrieve(fineTuningJobId: String): FineTuningJob =
        retrieve(fineTuningJobId, JobRetrieveParams.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        fineTuningJobId: String,
        params: JobRetrieveParams = JobRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob =
        retrieve(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        fineTuningJobId: String,
        params: JobRetrieveParams = JobRetrieveParams.none(),
    ): FineTuningJob = retrieve(fineTuningJobId, params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        params: JobRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(params: JobRetrieveParams): FineTuningJob = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(fineTuningJobId: String, requestOptions: RequestOptions): FineTuningJob =
        retrieve(fineTuningJobId, JobRetrieveParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * List your organization's fine-tuning jobs
     */
    @Deprecated("deprecated") fun list(): JobListPage = list(JobListParams.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(
        params: JobListParams = JobListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobListPage

    /** @see list */
    @Deprecated("deprecated")
    fun list(params: JobListParams = JobListParams.none()): JobListPage =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(requestOptions: RequestOptions): JobListPage =
        list(JobListParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Immediately cancel a fine-tune job.
     */
    @Deprecated("deprecated")
    fun cancel(fineTuningJobId: String): FineTuningJob =
        cancel(fineTuningJobId, JobCancelParams.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        fineTuningJobId: String,
        params: JobCancelParams = JobCancelParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob =
        cancel(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        fineTuningJobId: String,
        params: JobCancelParams = JobCancelParams.none(),
    ): FineTuningJob = cancel(fineTuningJobId, params, RequestOptions.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(
        params: JobCancelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(params: JobCancelParams): FineTuningJob = cancel(params, RequestOptions.none())

    /** @see cancel */
    @Deprecated("deprecated")
    fun cancel(fineTuningJobId: String, requestOptions: RequestOptions): FineTuningJob =
        cancel(fineTuningJobId, JobCancelParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Get status updates for a fine-tuning job.
     */
    @Deprecated("deprecated")
    fun listEvents(fineTuningJobId: String): JobListEventsPage =
        listEvents(fineTuningJobId, JobListEventsParams.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        fineTuningJobId: String,
        params: JobListEventsParams = JobListEventsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobListEventsPage =
        listEvents(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        fineTuningJobId: String,
        params: JobListEventsParams = JobListEventsParams.none(),
    ): JobListEventsPage = listEvents(fineTuningJobId, params, RequestOptions.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(
        params: JobListEventsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobListEventsPage

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(params: JobListEventsParams): JobListEventsPage =
        listEvents(params, RequestOptions.none())

    /** @see listEvents */
    @Deprecated("deprecated")
    fun listEvents(fineTuningJobId: String, requestOptions: RequestOptions): JobListEventsPage =
        listEvents(fineTuningJobId, JobListEventsParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Pause a fine-tune job.
     */
    @Deprecated("deprecated")
    fun pause(fineTuningJobId: String): FineTuningJob =
        pause(fineTuningJobId, JobPauseParams.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        fineTuningJobId: String,
        params: JobPauseParams = JobPauseParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob =
        pause(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        fineTuningJobId: String,
        params: JobPauseParams = JobPauseParams.none(),
    ): FineTuningJob = pause(fineTuningJobId, params, RequestOptions.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(
        params: JobPauseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(params: JobPauseParams): FineTuningJob = pause(params, RequestOptions.none())

    /** @see pause */
    @Deprecated("deprecated")
    fun pause(fineTuningJobId: String, requestOptions: RequestOptions): FineTuningJob =
        pause(fineTuningJobId, JobPauseParams.none(), requestOptions)

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Resume a fine-tune job.
     */
    @Deprecated("deprecated")
    fun resume(fineTuningJobId: String): FineTuningJob =
        resume(fineTuningJobId, JobResumeParams.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        fineTuningJobId: String,
        params: JobResumeParams = JobResumeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob =
        resume(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        fineTuningJobId: String,
        params: JobResumeParams = JobResumeParams.none(),
    ): FineTuningJob = resume(fineTuningJobId, params, RequestOptions.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(
        params: JobResumeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FineTuningJob

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(params: JobResumeParams): FineTuningJob = resume(params, RequestOptions.none())

    /** @see resume */
    @Deprecated("deprecated")
    fun resume(fineTuningJobId: String, requestOptions: RequestOptions): FineTuningJob =
        resume(fineTuningJobId, JobResumeParams.none(), requestOptions)

    /** A view of [JobService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService.WithRawResponse

        /** Manage fine-tuning jobs to tailor a model to your specific training data. */
        fun checkpoints(): CheckpointService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs`, but is otherwise the same as
         * [JobService.create].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(params: JobCreateParams): HttpResponseFor<FineTuningJob> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(
            params: JobCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob>

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs/{fine_tuning_job_id}`, but is
         * otherwise the same as [JobService.retrieve].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(fineTuningJobId: String): HttpResponseFor<FineTuningJob> =
            retrieve(fineTuningJobId, JobRetrieveParams.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            fineTuningJobId: String,
            params: JobRetrieveParams = JobRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob> =
            retrieve(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            fineTuningJobId: String,
            params: JobRetrieveParams = JobRetrieveParams.none(),
        ): HttpResponseFor<FineTuningJob> = retrieve(fineTuningJobId, params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            params: JobRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob>

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(params: JobRetrieveParams): HttpResponseFor<FineTuningJob> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            retrieve(fineTuningJobId, JobRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs`, but is otherwise the same as
         * [JobService.list].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(): HttpResponseFor<JobListPage> = list(JobListParams.none())

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(
            params: JobListParams = JobListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobListPage>

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(params: JobListParams = JobListParams.none()): HttpResponseFor<JobListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<JobListPage> =
            list(JobListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/cancel`, but
         * is otherwise the same as [JobService.cancel].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(fineTuningJobId: String): HttpResponseFor<FineTuningJob> =
            cancel(fineTuningJobId, JobCancelParams.none())

        /** @see cancel */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(
            fineTuningJobId: String,
            params: JobCancelParams = JobCancelParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob> =
            cancel(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see cancel */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(
            fineTuningJobId: String,
            params: JobCancelParams = JobCancelParams.none(),
        ): HttpResponseFor<FineTuningJob> = cancel(fineTuningJobId, params, RequestOptions.none())

        /** @see cancel */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(
            params: JobCancelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob>

        /** @see cancel */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(params: JobCancelParams): HttpResponseFor<FineTuningJob> =
            cancel(params, RequestOptions.none())

        /** @see cancel */
        @Deprecated("deprecated")
        @MustBeClosed
        fun cancel(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            cancel(fineTuningJobId, JobCancelParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /fine_tuning/jobs/{fine_tuning_job_id}/events`, but
         * is otherwise the same as [JobService.listEvents].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(fineTuningJobId: String): HttpResponseFor<JobListEventsPage> =
            listEvents(fineTuningJobId, JobListEventsParams.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(
            fineTuningJobId: String,
            params: JobListEventsParams = JobListEventsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobListEventsPage> =
            listEvents(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see listEvents */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(
            fineTuningJobId: String,
            params: JobListEventsParams = JobListEventsParams.none(),
        ): HttpResponseFor<JobListEventsPage> =
            listEvents(fineTuningJobId, params, RequestOptions.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(
            params: JobListEventsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobListEventsPage>

        /** @see listEvents */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(params: JobListEventsParams): HttpResponseFor<JobListEventsPage> =
            listEvents(params, RequestOptions.none())

        /** @see listEvents */
        @Deprecated("deprecated")
        @MustBeClosed
        fun listEvents(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListEventsPage> =
            listEvents(fineTuningJobId, JobListEventsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/pause`, but
         * is otherwise the same as [JobService.pause].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(fineTuningJobId: String): HttpResponseFor<FineTuningJob> =
            pause(fineTuningJobId, JobPauseParams.none())

        /** @see pause */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(
            fineTuningJobId: String,
            params: JobPauseParams = JobPauseParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob> =
            pause(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see pause */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(
            fineTuningJobId: String,
            params: JobPauseParams = JobPauseParams.none(),
        ): HttpResponseFor<FineTuningJob> = pause(fineTuningJobId, params, RequestOptions.none())

        /** @see pause */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(
            params: JobPauseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob>

        /** @see pause */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(params: JobPauseParams): HttpResponseFor<FineTuningJob> =
            pause(params, RequestOptions.none())

        /** @see pause */
        @Deprecated("deprecated")
        @MustBeClosed
        fun pause(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            pause(fineTuningJobId, JobPauseParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /fine_tuning/jobs/{fine_tuning_job_id}/resume`, but
         * is otherwise the same as [JobService.resume].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(fineTuningJobId: String): HttpResponseFor<FineTuningJob> =
            resume(fineTuningJobId, JobResumeParams.none())

        /** @see resume */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(
            fineTuningJobId: String,
            params: JobResumeParams = JobResumeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob> =
            resume(params.toBuilder().fineTuningJobId(fineTuningJobId).build(), requestOptions)

        /** @see resume */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(
            fineTuningJobId: String,
            params: JobResumeParams = JobResumeParams.none(),
        ): HttpResponseFor<FineTuningJob> = resume(fineTuningJobId, params, RequestOptions.none())

        /** @see resume */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(
            params: JobResumeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FineTuningJob>

        /** @see resume */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(params: JobResumeParams): HttpResponseFor<FineTuningJob> =
            resume(params, RequestOptions.none())

        /** @see resume */
        @Deprecated("deprecated")
        @MustBeClosed
        fun resume(
            fineTuningJobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<FineTuningJob> =
            resume(fineTuningJobId, JobResumeParams.none(), requestOptions)
    }
}
