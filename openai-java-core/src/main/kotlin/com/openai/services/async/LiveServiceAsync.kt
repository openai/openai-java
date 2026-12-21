// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.live.LiveCreateParams
import com.openai.models.live.LiveCreateResponse
import com.openai.services.async.live.ForkServiceAsync
import com.openai.services.async.live.SessionServiceAsync
import com.openai.services.async.live.SidebandServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface LiveServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LiveServiceAsync

    fun sideband(): SidebandServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun forks(): ForkServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun sessions(): SessionServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /**
     * Create a Live WebRTC session. Start with the
     * [Live prompting guide](https://developers.openai.com/api/docs/guides/live-prompting).
     *
     * For video input on supported models, add a video track alongside audio on the same WebRTC
     * peer connection before calling `createOffer()`. Keep H.264 enabled and pass the offer in
     * `transport.sdp`. To start video later, negotiate a `sendonly` video transceiver in the
     * initial offer and attach the track with `replaceTrack()`.
     */
    fun create(params: LiveCreateParams): CompletableFuture<LiveCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: LiveCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LiveCreateResponse>

    /** A view of [LiveServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): LiveServiceAsync.WithRawResponse

        fun sideband(): SidebandServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun forks(): ForkServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun sessions(): SessionServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /live/sessions`, but is otherwise the same as
         * [LiveServiceAsync.create].
         */
        fun create(
            params: LiveCreateParams
        ): CompletableFuture<HttpResponseFor<LiveCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: LiveCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LiveCreateResponse>>
    }
}
