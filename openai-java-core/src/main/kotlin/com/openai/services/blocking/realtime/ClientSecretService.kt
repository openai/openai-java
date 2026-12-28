// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.realtime

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.realtime.clientsecrets.ClientSecretCreateParams
import com.openai.models.realtime.clientsecrets.ClientSecretCreateResponse
import java.util.function.Consumer

interface ClientSecretService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ClientSecretService

    /**
     * Create a Realtime client secret with an associated session configuration.
     *
     * Client secrets are short-lived tokens that can be passed to a client app, such as a web
     * frontend or mobile client, which grants access to the Realtime API without leaking your main
     * API key. You can configure a custom TTL for each client secret.
     *
     * You can also attach session configuration options to the client secret, which will be applied
     * to any sessions created using that client secret, but these can also be overridden by the
     * client connection.
     *
     * To associate a safety identifier with the client secret, send the optional
     * `OpenAI-Safety-Identifier` header from your server. Use a stable, privacy-preserving value of
     * 128 characters or fewer. The Realtime API binds the identifier to the ephemeral token, so the
     * client doesn't need to send the header when it connects.
     *
     * [Learn more about using ephemeral tokens with
     * WebRTC](https://developers.openai.com/api/docs/guides/voice-webrtc?api=realtime#creating-an-ephemeral-token).
     *
     * Returns the created client secret and the effective session object. The client secret is a
     * string that looks like `ek_1234`.
     */
    fun create(): ClientSecretCreateResponse = create(ClientSecretCreateParams.none())

    /** @see create */
    fun create(
        params: ClientSecretCreateParams = ClientSecretCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ClientSecretCreateResponse

    /** @see create */
    fun create(
        params: ClientSecretCreateParams = ClientSecretCreateParams.none()
    ): ClientSecretCreateResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): ClientSecretCreateResponse =
        create(ClientSecretCreateParams.none(), requestOptions)

    /**
     * A view of [ClientSecretService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ClientSecretService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /realtime/client_secrets`, but is otherwise the
         * same as [ClientSecretService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<ClientSecretCreateResponse> =
            create(ClientSecretCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ClientSecretCreateParams = ClientSecretCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ClientSecretCreateResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            params: ClientSecretCreateParams = ClientSecretCreateParams.none()
        ): HttpResponseFor<ClientSecretCreateResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<ClientSecretCreateResponse> =
            create(ClientSecretCreateParams.none(), requestOptions)
    }
}
