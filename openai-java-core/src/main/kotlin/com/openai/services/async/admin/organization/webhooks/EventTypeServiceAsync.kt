// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.webhooks

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEventTypeList
import com.openai.models.admin.organization.webhooks.eventtypes.EventTypeListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface EventTypeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EventTypeServiceAsync

    /** Returns webhook event types visible to the authenticated organization. */
    fun list(): CompletableFuture<OrganizationWebhookEventTypeList> =
        list(EventTypeListParams.none())

    /** @see list */
    fun list(
        params: EventTypeListParams = EventTypeListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEventTypeList>

    /** @see list */
    fun list(
        params: EventTypeListParams = EventTypeListParams.none()
    ): CompletableFuture<OrganizationWebhookEventTypeList> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<OrganizationWebhookEventTypeList> =
        list(EventTypeListParams.none(), requestOptions)

    /**
     * A view of [EventTypeServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EventTypeServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/webhook_event_types`, but is otherwise
         * the same as [EventTypeServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>> =
            list(EventTypeListParams.none())

        /** @see list */
        fun list(
            params: EventTypeListParams = EventTypeListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>>

        /** @see list */
        fun list(
            params: EventTypeListParams = EventTypeListParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEventTypeList>> =
            list(EventTypeListParams.none(), requestOptions)
    }
}
