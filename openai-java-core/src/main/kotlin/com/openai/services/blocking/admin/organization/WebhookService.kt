// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.webhooks.OrganizationWebhookDeletion
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpoint
import com.openai.models.admin.organization.webhooks.OrganizationWebhookEndpointWithSecret
import com.openai.models.admin.organization.webhooks.OrganizationWebhookTestResult
import com.openai.models.admin.organization.webhooks.WebhookCreateParams
import com.openai.models.admin.organization.webhooks.WebhookDeleteParams
import com.openai.models.admin.organization.webhooks.WebhookListPage
import com.openai.models.admin.organization.webhooks.WebhookListParams
import com.openai.models.admin.organization.webhooks.WebhookRetrieveParams
import com.openai.models.admin.organization.webhooks.WebhookRotateSecretParams
import com.openai.models.admin.organization.webhooks.WebhookTestParams
import com.openai.models.admin.organization.webhooks.WebhookUpdateParams
import com.openai.services.blocking.admin.organization.webhooks.EventTypeService
import java.util.function.Consumer

interface WebhookService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookService

    fun eventTypes(): EventTypeService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /**
     * Creates a webhook endpoint and returns its signing secret once. If a retry reports that the
     * URL already exists after a lost response, list the endpoints and rotate the matching
     * endpoint's secret.
     */
    fun create(params: WebhookCreateParams): OrganizationWebhookEndpointWithSecret =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WebhookCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpointWithSecret

    /** Retrieves a webhook endpoint for the authenticated organization. */
    fun retrieve(webhookEndpointId: String): OrganizationWebhookEndpoint =
        retrieve(webhookEndpointId, WebhookRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpoint =
        retrieve(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
    ): OrganizationWebhookEndpoint = retrieve(webhookEndpointId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: WebhookRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpoint

    /** @see retrieve */
    fun retrieve(params: WebhookRetrieveParams): OrganizationWebhookEndpoint =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpoint =
        retrieve(webhookEndpointId, WebhookRetrieveParams.none(), requestOptions)

    /** Updates a webhook endpoint for the authenticated organization. */
    fun update(webhookEndpointId: String): OrganizationWebhookEndpoint =
        update(webhookEndpointId, WebhookUpdateParams.none())

    /** @see update */
    fun update(
        webhookEndpointId: String,
        params: WebhookUpdateParams = WebhookUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpoint =
        update(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see update */
    fun update(
        webhookEndpointId: String,
        params: WebhookUpdateParams = WebhookUpdateParams.none(),
    ): OrganizationWebhookEndpoint = update(webhookEndpointId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: WebhookUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpoint

    /** @see update */
    fun update(params: WebhookUpdateParams): OrganizationWebhookEndpoint =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpoint =
        update(webhookEndpointId, WebhookUpdateParams.none(), requestOptions)

    /** Returns webhook endpoints for the authenticated organization in creation order. */
    fun list(): WebhookListPage = list(WebhookListParams.none())

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WebhookListPage

    /** @see list */
    fun list(params: WebhookListParams = WebhookListParams.none()): WebhookListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): WebhookListPage =
        list(WebhookListParams.none(), requestOptions)

    /** Deletes a webhook endpoint for the authenticated organization. */
    fun delete(webhookEndpointId: String): OrganizationWebhookDeletion =
        delete(webhookEndpointId, WebhookDeleteParams.none())

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        params: WebhookDeleteParams = WebhookDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookDeletion =
        delete(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        params: WebhookDeleteParams = WebhookDeleteParams.none(),
    ): OrganizationWebhookDeletion = delete(webhookEndpointId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: WebhookDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookDeletion

    /** @see delete */
    fun delete(params: WebhookDeleteParams): OrganizationWebhookDeletion =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): OrganizationWebhookDeletion =
        delete(webhookEndpointId, WebhookDeleteParams.none(), requestOptions)

    /** Rotates the signing secret for a webhook endpoint in the authenticated organization. */
    fun rotateSecret(webhookEndpointId: String): OrganizationWebhookEndpointWithSecret =
        rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none())

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpointWithSecret =
        rotateSecret(
            params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
            requestOptions,
        )

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
    ): OrganizationWebhookEndpointWithSecret =
        rotateSecret(webhookEndpointId, params, RequestOptions.none())

    /** @see rotateSecret */
    fun rotateSecret(
        params: WebhookRotateSecretParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookEndpointWithSecret

    /** @see rotateSecret */
    fun rotateSecret(params: WebhookRotateSecretParams): OrganizationWebhookEndpointWithSecret =
        rotateSecret(params, RequestOptions.none())

    /** @see rotateSecret */
    fun rotateSecret(
        webhookEndpointId: String,
        requestOptions: RequestOptions,
    ): OrganizationWebhookEndpointWithSecret =
        rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none(), requestOptions)

    /** Sends a sample event to a webhook endpoint for the authenticated organization. */
    fun test(webhookEndpointId: String, params: WebhookTestParams): OrganizationWebhookTestResult =
        test(webhookEndpointId, params, RequestOptions.none())

    /** @see test */
    fun test(
        webhookEndpointId: String,
        params: WebhookTestParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookTestResult =
        test(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

    /** @see test */
    fun test(params: WebhookTestParams): OrganizationWebhookTestResult =
        test(params, RequestOptions.none())

    /** @see test */
    fun test(
        params: WebhookTestParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationWebhookTestResult

    /** A view of [WebhookService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookService.WithRawResponse

        fun eventTypes(): EventTypeService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /organization/webhook_endpoints`, but is otherwise
         * the same as [WebhookService.create].
         */
        @MustBeClosed
        fun create(
            params: WebhookCreateParams
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: WebhookCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret>

        /**
         * Returns a raw HTTP response for `get
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookService.retrieve].
         */
        @MustBeClosed
        fun retrieve(webhookEndpointId: String): HttpResponseFor<OrganizationWebhookEndpoint> =
            retrieve(webhookEndpointId, WebhookRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            webhookEndpointId: String,
            params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            retrieve(
                params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
                requestOptions,
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            webhookEndpointId: String,
            params: WebhookRetrieveParams = WebhookRetrieveParams.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            retrieve(webhookEndpointId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: WebhookRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: WebhookRetrieveParams): HttpResponseFor<OrganizationWebhookEndpoint> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            retrieve(webhookEndpointId, WebhookRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookService.update].
         */
        @MustBeClosed
        fun update(webhookEndpointId: String): HttpResponseFor<OrganizationWebhookEndpoint> =
            update(webhookEndpointId, WebhookUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            webhookEndpointId: String,
            params: WebhookUpdateParams = WebhookUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            update(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            webhookEndpointId: String,
            params: WebhookUpdateParams = WebhookUpdateParams.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            update(webhookEndpointId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: WebhookUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpoint>

        /** @see update */
        @MustBeClosed
        fun update(params: WebhookUpdateParams): HttpResponseFor<OrganizationWebhookEndpoint> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpoint> =
            update(webhookEndpointId, WebhookUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /organization/webhook_endpoints`, but is otherwise
         * the same as [WebhookService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<WebhookListPage> = list(WebhookListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: WebhookListParams = WebhookListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WebhookListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: WebhookListParams = WebhookListParams.none()
        ): HttpResponseFor<WebhookListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<WebhookListPage> =
            list(WebhookListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /organization/webhook_endpoints/{webhook_endpoint_id}`, but is otherwise the same as
         * [WebhookService.delete].
         */
        @MustBeClosed
        fun delete(webhookEndpointId: String): HttpResponseFor<OrganizationWebhookDeletion> =
            delete(webhookEndpointId, WebhookDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            webhookEndpointId: String,
            params: WebhookDeleteParams = WebhookDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookDeletion> =
            delete(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            webhookEndpointId: String,
            params: WebhookDeleteParams = WebhookDeleteParams.none(),
        ): HttpResponseFor<OrganizationWebhookDeletion> =
            delete(webhookEndpointId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: WebhookDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookDeletion>

        /** @see delete */
        @MustBeClosed
        fun delete(params: WebhookDeleteParams): HttpResponseFor<OrganizationWebhookDeletion> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookDeletion> =
            delete(webhookEndpointId, WebhookDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}/rotate_secret`, but is otherwise
         * the same as [WebhookService.rotateSecret].
         */
        @MustBeClosed
        fun rotateSecret(
            webhookEndpointId: String
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none())

        /** @see rotateSecret */
        @MustBeClosed
        fun rotateSecret(
            webhookEndpointId: String,
            params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            rotateSecret(
                params.toBuilder().webhookEndpointId(webhookEndpointId).build(),
                requestOptions,
            )

        /** @see rotateSecret */
        @MustBeClosed
        fun rotateSecret(
            webhookEndpointId: String,
            params: WebhookRotateSecretParams = WebhookRotateSecretParams.none(),
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            rotateSecret(webhookEndpointId, params, RequestOptions.none())

        /** @see rotateSecret */
        @MustBeClosed
        fun rotateSecret(
            params: WebhookRotateSecretParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret>

        /** @see rotateSecret */
        @MustBeClosed
        fun rotateSecret(
            params: WebhookRotateSecretParams
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            rotateSecret(params, RequestOptions.none())

        /** @see rotateSecret */
        @MustBeClosed
        fun rotateSecret(
            webhookEndpointId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationWebhookEndpointWithSecret> =
            rotateSecret(webhookEndpointId, WebhookRotateSecretParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/webhook_endpoints/{webhook_endpoint_id}/test`, but is otherwise the same as
         * [WebhookService.test].
         */
        @MustBeClosed
        fun test(
            webhookEndpointId: String,
            params: WebhookTestParams,
        ): HttpResponseFor<OrganizationWebhookTestResult> =
            test(webhookEndpointId, params, RequestOptions.none())

        /** @see test */
        @MustBeClosed
        fun test(
            webhookEndpointId: String,
            params: WebhookTestParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookTestResult> =
            test(params.toBuilder().webhookEndpointId(webhookEndpointId).build(), requestOptions)

        /** @see test */
        @MustBeClosed
        fun test(params: WebhookTestParams): HttpResponseFor<OrganizationWebhookTestResult> =
            test(params, RequestOptions.none())

        /** @see test */
        @MustBeClosed
        fun test(
            params: WebhookTestParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationWebhookTestResult>
    }
}
