// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.AsyncStreamResponse
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.StreamResponse
import com.openai.models.completions.Completion
import com.openai.models.completions.CompletionCreateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Given a prompt, the model will return one or more predicted completions, and can also return the
 * probabilities of alternative tokens at each position.
 */
interface CompletionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CompletionServiceAsync

    /**
     * All listed base models for this legacy endpoint shut down on September
     * 28, 2026. [Migrate to Responses](https://developers.openai.com/api/docs/guides/migrate-to-responses).
     * For short text tasks, send `input` instead of `prompt` to `POST /v1/responses` with
     * `gpt-6-luna`. Read `output_text` in the SDK or handle `response.output_text.delta` events
     * when streaming. The legacy `suffix` parameter has no direct equivalent.
     */
    @Deprecated("deprecated")
    fun create(params: CompletionCreateParams): CompletableFuture<Completion> =
        create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Completion>

    /**
     * All listed base models for this legacy endpoint shut down on September
     * 28, 2026. [Migrate to Responses](https://developers.openai.com/api/docs/guides/migrate-to-responses).
     * For short text tasks, send `input` instead of `prompt` to `POST /v1/responses` with
     * `gpt-6-luna`. Read `output_text` in the SDK or handle `response.output_text.delta` events
     * when streaming. The legacy `suffix` parameter has no direct equivalent.
     */
    @Deprecated("deprecated")
    fun createStreaming(params: CompletionCreateParams): AsyncStreamResponse<Completion> =
        createStreaming(params, RequestOptions.none())

    /** @see createStreaming */
    @Deprecated("deprecated")
    fun createStreaming(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<Completion>

    /**
     * A view of [CompletionServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CompletionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /completions`, but is otherwise the same as
         * [CompletionServiceAsync.create].
         */
        @Deprecated("deprecated")
        fun create(params: CompletionCreateParams): CompletableFuture<HttpResponseFor<Completion>> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        fun create(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Completion>>

        /**
         * Returns a raw HTTP response for `post /completions`, but is otherwise the same as
         * [CompletionServiceAsync.createStreaming].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun createStreaming(
            params: CompletionCreateParams
        ): CompletableFuture<HttpResponseFor<StreamResponse<Completion>>> =
            createStreaming(params, RequestOptions.none())

        /** @see createStreaming */
        @Deprecated("deprecated")
        @MustBeClosed
        fun createStreaming(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StreamResponse<Completion>>>
    }
}
