// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.finetuning.alpha

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.finetuning.alpha.graders.GraderRunParams
import com.openai.models.finetuning.alpha.graders.GraderRunResponse
import com.openai.models.finetuning.alpha.graders.GraderValidateParams
import com.openai.models.finetuning.alpha.graders.GraderValidateResponse
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
interface GraderService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GraderService

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Run a grader.
     */
    @Deprecated("deprecated")
    fun run(params: GraderRunParams): GraderRunResponse = run(params, RequestOptions.none())

    /** @see run */
    @Deprecated("deprecated")
    fun run(
        params: GraderRunParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GraderRunResponse

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Validate a grader.
     */
    @Deprecated("deprecated")
    fun validate(params: GraderValidateParams): GraderValidateResponse =
        validate(params, RequestOptions.none())

    /** @see validate */
    @Deprecated("deprecated")
    fun validate(
        params: GraderValidateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GraderValidateResponse

    /** A view of [GraderService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): GraderService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /fine_tuning/alpha/graders/run`, but is otherwise
         * the same as [GraderService.run].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun run(params: GraderRunParams): HttpResponseFor<GraderRunResponse> =
            run(params, RequestOptions.none())

        /** @see run */
        @Deprecated("deprecated")
        @MustBeClosed
        fun run(
            params: GraderRunParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GraderRunResponse>

        /**
         * Returns a raw HTTP response for `post /fine_tuning/alpha/graders/validate`, but is
         * otherwise the same as [GraderService.validate].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun validate(params: GraderValidateParams): HttpResponseFor<GraderValidateResponse> =
            validate(params, RequestOptions.none())

        /** @see validate */
        @Deprecated("deprecated")
        @MustBeClosed
        fun validate(
            params: GraderValidateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GraderValidateResponse>
    }
}
