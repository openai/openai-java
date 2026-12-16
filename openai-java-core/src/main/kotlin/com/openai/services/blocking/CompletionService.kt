// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.StreamResponse
import com.openai.models.completions.Completion
import com.openai.models.completions.CompletionCreateParams
import java.util.function.Consumer

/**
 * Given a prompt, the model will return one or more predicted completions, and can also return the
 * probabilities of alternative tokens at each position.
 */
interface CompletionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CompletionService

    /**
     * All listed base models for this legacy endpoint shut down on September
     * 28, 2026. [Migrate to Responses](https://developers.openai.com/api/docs/guides/migrate-to-responses).
     * For short text tasks, send `input` instead of `prompt` to `POST /v1/responses` with
     * `gpt-6-luna`. Read `output_text` in the SDK or handle `response.output_text.delta` events
     * when streaming. The legacy `suffix` parameter has no direct equivalent.
     */
    @Deprecated("deprecated")
    fun create(params: CompletionCreateParams): Completion = create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Completion

    /**
     * All listed base models for this legacy endpoint shut down on September
     * 28, 2026. [Migrate to Responses](https://developers.openai.com/api/docs/guides/migrate-to-responses).
     * For short text tasks, send `input` instead of `prompt` to `POST /v1/responses` with
     * `gpt-6-luna`. Read `output_text` in the SDK or handle `response.output_text.delta` events
     * when streaming. The legacy `suffix` parameter has no direct equivalent.
     */
    @Deprecated("deprecated")
    @MustBeClosed
    fun createStreaming(params: CompletionCreateParams): StreamResponse<Completion> =
        createStreaming(params, RequestOptions.none())

    /** @see createStreaming */
    @Deprecated("deprecated")
    @MustBeClosed
    fun createStreaming(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<Completion>

    /** A view of [CompletionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CompletionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /completions`, but is otherwise the same as
         * [CompletionService.create].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(params: CompletionCreateParams): HttpResponseFor<Completion> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Completion>

        /**
         * Returns a raw HTTP response for `post /completions`, but is otherwise the same as
         * [CompletionService.createStreaming].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun createStreaming(
            params: CompletionCreateParams
        ): HttpResponseFor<StreamResponse<Completion>> =
            createStreaming(params, RequestOptions.none())

        /** @see createStreaming */
        @Deprecated("deprecated")
        @MustBeClosed
        fun createStreaming(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<Completion>>
    }
}
