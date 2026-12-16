// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.webhooks.OrganizationWebhookDeletion
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpoint
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpointWithSecret
import com.openai.models.admin.organization.webhooks.OrganizationWebhookTestResult
import com.openai.models.admin.organization.webhooks.WebhookCreateParams
import com.openai.models.admin.organization.webhooks.WebhookDeleteParams
import com.openai.models.admin.organization.webhooks.WebhookListPageAsync
import com.openai.models.admin.organization.webhooks.WebhookListParams
import com.openai.models.admin.organization.webhooks.WebhookRetrieveParams
import com.openai.models.admin.organization.webhooks.WebhookRotateSecretParams
import com.openai.models.admin.organization.webhooks.WebhookTestParams
import com.openai.models.admin.organization.webhooks.WebhookUpdateParams
import com.openai.services.async.admin.organization.webhooks.EventTypeServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface WebhookServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookServiceAsync

    fun eventTypes(): EventTypeServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /**
     * Creates a webhook endpoint and returns its signing secret once. If a retry reports that the
     * URL already exists after a lost response, list the endpoints and rotate the matching
     * endpoint's secret.
     */
    fun create(
        params: WebhookCreateParams
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WebhookCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret>

    /** Retrieves a webhook endpoint for the authenticated organization. */
    fun retrieve(webhookEndpointId: String): CompletableFuture<OrganizationWebhookEndpoint> =
        retrieve(webhookEndpointId, WebhookRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        retrieve(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        retrieve(webhookEndpointId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: WebhookRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint>

    /** @see retrieve */
    fun retrieve(params: WebhookRetrieveParams): CompletableFuture<OrganizationWebhookEndpoint> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        retrieve(webhookEndpointId, WebhookRetrieveParams.none(), requestOptions)

    /** Updates a webhook endpoint for the authenticated organization. */
    fun update(webhookEndpointId: String): CompletableFuture<OrganizationWebhookEndpoint> =
        update(webhookEndpointId, WebhookUpdateParams.none())

    /** @see update */
    fun update(
        webhookEndpointId: String,
        params: WebhookUpdateParams = WebhookUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        update(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see update */
    fun update(
        webhookEndpointId: String,
        params: WebhookUpdateParams = WebhookUpdateParams.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        update(webhookEndpointId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: WebhookUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpoint>

    /** @see update */
    fun update(params: WebhookUpdateParams): CompletableFuture<OrganizationWebhookEndpoint> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationWebhookEndpoint> =
        update(webhookEndpointId, WebhookUpdateParams.none(), requestOptions)

    /** Returns webhook endpoints for the authenticated organization in creation order. */
    fun list(): CompletableFuture<WebhookListPageAsync> = list(WebhookListParams.none())

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WebhookListPageAsync>

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none()
    ): CompletableFuture<WebhookListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<WebhookListPageAsync> =
        list(WebhookListParams.none(), requestOptions)

    /** Deletes a webhook endpoint for the authenticated organization. */
    fun delete(webhookEndpointId: String): CompletableFuture<OrganizationWebhookDeletion> =
        delete(webhookEndpointId, WebhookDeleteParams.none())

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        params: WebhookDeleteParams = WebhookDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookDeletion> =
        delete(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        params: WebhookDeleteParams = WebhookDeleteParams.none(),
    ): CompletableFuture<OrganizationWebhookDeletion> =
        delete(webhookEndpointId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: WebhookDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookDeletion>

    /** @see delete */
    fun delete(params: WebhookDeleteParams): CompletableFuture<OrganizationWebhookDeletion> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationWebhookDeletion> =
        delete(webhookEndpointId, WebhookDeleteParams.none(), requestOptions)

    /** Rotates the signing secret for a webhook endpoint in the authenticated organization. */
    fun rotateSecret(
        webhookEndpointId: String
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none())

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        rotateSecret(
            params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
            requestOptions,
        )

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        rotateSecret(webhookEndpointId, params, RequestOptions.none())

    /** @see rotateSecret */
    fun rotateSecret(
        params: WebhookRotateSecretParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret>

    /** @see rotateSecret */
    fun rotateSecret(
        params: WebhookRotateSecretParams
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        rotateSecret(params, RequestOptions.none())

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationWebhookEndpointWithSecret> =
        rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none(), requestOptions)

    /** Sends a sample event to a webhook endpoint for the authenticated organization. */
    fun test(
        webhookEndpointId: String,
        params: WebhookTestParams,
    ): CompletableFuture<OrganizationWebhookTestResult> =
        test(webhookEndpointId, params, RequestOptions.none())

    /** @see test */
    fun test(
        webhookEndpointId: String,
        params: WebhookTestParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookTestResult> =
        test(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see test */
    fun test(params: WebhookTestParams): CompletableFuture<OrganizationWebhookTestResult> =
        test(params, RequestOptions.none())

    /** @see test */
    fun test(
        params: WebhookTestParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationWebhookTestResult>

    /**
     * A view of [WebhookServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WebhookServiceAsync.WithRawResponse

        fun eventTypes(): EventTypeServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /organization/webhook_endpoints`, but is otherwise
         * the same as [WebhookServiceAsync.create].
         */
        fun create(
            params: WebhookCreateParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: WebhookCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>>

        /**
         * Returns a raw HTTP response for `get
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookServiceAsync.retrieve].
         */
        fun retrieve(
            webhookEndpointId: String
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            retrieve(webhookEndpointId, WebhookRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            webhookEndpointId: String,
            params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            retrieve(
                params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
                requestOptions,
            )

        /** @see retrieve */
        fun retrieve(
            webhookEndpointId: String,
            params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            retrieve(webhookEndpointId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: WebhookRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>>

        /** @see retrieve */
        fun retrieve(
            params: WebhookRetrieveParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            retrieve(webhookEndpointId, WebhookRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookServiceAsync.update].
         */
        fun update(
            webhookEndpointId: String
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            update(webhookEndpointId, WebhookUpdateParams.none())

        /** @see update */
        fun update(
            webhookEndpointId: String,
            params: WebhookUpdateParams = WebhookUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            update(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see update */
        fun update(
            webhookEndpointId: String,
            params: WebhookUpdateParams = WebhookUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            update(webhookEndpointId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: WebhookUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>>

        /** @see update */
        fun update(
            params: WebhookUpdateParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpoint>> =
            update(webhookEndpointId, WebhookUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /organization/webhook_endpoints`, but is otherwise
         * the same as [WebhookServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<WebhookListPageAsync>> =
            list(WebhookListParams.none())

        /** @see list */
        fun list(
            params: WebhookListParams = WebhookListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WebhookListPageAsync>>

        /** @see list */
        fun list(
            params: WebhookListParams = WebhookListParams.none()
        ): CompletableFuture<HttpResponseFor<WebhookListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<WebhookListPageAsync>> =
            list(WebhookListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookServiceAsync.delete].
         */
        fun delete(
            webhookEndpointId: String
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>> =
            delete(webhookEndpointId, WebhookDeleteParams.none())

        /** @see delete */
        fun delete(
            webhookEndpointId: String,
            params: WebhookDeleteParams = WebhookDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>> =
            delete(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see delete */
        fun delete(
            webhookEndpointId: String,
            params: WebhookDeleteParams = WebhookDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>> =
            delete(webhookEndpointId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: WebhookDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>>

        /** @see delete */
        fun delete(
            params: WebhookDeleteParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookDeletion>> =
            delete(webhookEndpointId, WebhookDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}/rotate_secret`, but is otherwise
         * the same as [WebhookServiceAsync.rotateSecret].
         */
        fun rotateSecret(
            webhookEndpointId: String
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none())

        /** @see rotateSecret */
        fun rotateSecret(
            webhookEndpointId: String,
            params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            rotateSecret(
                params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
                requestOptions,
            )

        /** @see rotateSecret */
        fun rotateSecret(
            webhookEndpointId: String,
            params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            rotateSecret(webhookEndpointId, params, RequestOptions.none())

        /** @see rotateSecret */
        fun rotateSecret(
            params: WebhookRotateSecretParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>>

        /** @see rotateSecret */
        fun rotateSecret(
            params: WebhookRotateSecretParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            rotateSecret(params, RequestOptions.none())

        /** @see rotateSecret */
        fun rotateSecret(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookEndpointWithSecret>> =
            rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}/test`, but is otherwise the same as
         * [WebhookServiceAsync.test].
         */
        fun test(
            webhookEndpointId: String,
            params: WebhookTestParams,
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookTestResult>> =
            test(webhookEndpointId, params, RequestOptions.none())

        /** @see test */
        fun test(
            webhookEndpointId: String,
            params: WebhookTestParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookTestResult>> =
            test(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see test */
        fun test(
            params: WebhookTestParams
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookTestResult>> =
            test(params, RequestOptions.none())

        /** @see test */
        fun test(
            params: WebhookTestParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationWebhookTestResult>>
    }
}
