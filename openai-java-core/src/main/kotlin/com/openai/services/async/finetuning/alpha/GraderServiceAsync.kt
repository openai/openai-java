// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.finetuning.alpha

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.finetuning.alpha.graders.GraderRunParams
import com.openai.models.finetuning.alpha.graders.GraderRunResponse
import com.openai.models.finetuning.alpha.graders.GraderValidateParams
import com.openai.models.finetuning.alpha.graders.GraderValidateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage fine-tuning jobs to tailor a model to your specific training data. */
interface GraderServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GraderServiceAsync

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Run a grader.
     */
    @Deprecated("deprecated")
    fun run(params: GraderRunParams): CompletableFuture<GraderRunResponse> =
        run(params, RequestOptions.none())

    /** @see run */
    @Deprecated("deprecated")
    fun run(
        params: GraderRunParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GraderRunResponse>

    /**
     * This operation shut down for self-serve fine-tuning on December 15, 2026. Existing fine-tuned
     * models can serve requests until their base model shuts down. See the
     * [fine-tuning deprecation notice](https://developers.openai.com/api/docs/deprecations#update-to-openais-self-serve-fine-tuning).
     *
     * Validate a grader.
     */
    @Deprecated("deprecated")
    fun validate(params: GraderValidateParams): CompletableFuture<GraderValidateResponse> =
        validate(params, RequestOptions.none())

    /** @see validate */
    @Deprecated("deprecated")
    fun validate(
        params: GraderValidateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GraderValidateResponse>

    /**
     * A view of [GraderServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GraderServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /fine_tuning/alpha/graders/run`, but is otherwise
         * the same as [GraderServiceAsync.run].
         */
        @Deprecated("deprecated")
        fun run(params: GraderRunParams): CompletableFuture<HttpResponseFor<GraderRunResponse>> =
            run(params, RequestOptions.none())

        /** @see run */
        @Deprecated("deprecated")
        fun run(
            params: GraderRunParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GraderRunResponse>>

        /**
         * Returns a raw HTTP response for `post /fine_tuning/alpha/graders/validate`, but is
         * otherwise the same as [GraderServiceAsync.validate].
         */
        @Deprecated("deprecated")
        fun validate(
            params: GraderValidateParams
        ): CompletableFuture<HttpResponseFor<GraderValidateResponse>> =
            validate(params, RequestOptions.none())

        /** @see validate */
        @Deprecated("deprecated")
        fun validate(
            params: GraderValidateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GraderValidateResponse>>
    }
}
