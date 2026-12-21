// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.live.LiveCreateParams
import com.openai.models.live.LiveCreateResponse
import com.openai.services.blocking.live.ForkService
import com.openai.services.blocking.live.SessionService
import com.openai.services.blocking.live.SidebandService
import java.util.function.Consumer

interface LiveService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LiveService

    fun sideband(): SidebandService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun forks(): ForkService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun sessions(): SessionService =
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
    fun create(params: LiveCreateParams): LiveCreateResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: LiveCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LiveCreateResponse

    /** A view of [LiveService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): LiveService.WithRawResponse

        fun sideband(): SidebandService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun forks(): ForkService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun sessions(): SessionService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /live/sessions`, but is otherwise the same as
         * [LiveService.create].
         */
        @MustBeClosed
        fun create(params: LiveCreateParams): HttpResponseFor<LiveCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: LiveCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LiveCreateResponse>
    }
}
