// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.OrganizationProfile
import com.openai.models.admin.organization.OrganizationRetrieveParams
import com.openai.models.admin.organization.OrganizationUpdateParams
import com.openai.services.async.admin.organization.AdminApiKeyServiceAsync
import com.openai.services.async.admin.organization.ApiKeyExpiryPolicyServiceAsync
import com.openai.services.async.admin.organization.ApiKeySettingServiceAsync
import com.openai.services.async.admin.organization.AuditLogServiceAsync
import com.openai.services.async.admin.organization.CertificateServiceAsync
import com.openai.services.async.admin.organization.DataRetentionServiceAsync
import com.openai.services.async.admin.organization.ExternalKeyServiceAsync
import com.openai.services.async.admin.organization.ExternalStorageServiceAsync
import com.openai.services.async.admin.organization.GroupServiceAsync
import com.openai.services.async.admin.organization.HealthServiceAsync
import com.openai.services.async.admin.organization.InviteServiceAsync
import com.openai.services.async.admin.organization.ProjectServiceAsync
import com.openai.services.async.admin.organization.RoleServiceAsync
import com.openai.services.async.admin.organization.ServiceTierSettingServiceAsync
import com.openai.services.async.admin.organization.SpendAlertServiceAsync
import com.openai.services.async.admin.organization.SpendLimitServiceAsync
import com.openai.services.async.admin.organization.TextWatermarkingServiceAsync
import com.openai.services.async.admin.organization.UsageServiceAsync
import com.openai.services.async.admin.organization.UserServiceAsync
import com.openai.services.async.admin.organization.WebhookServiceAsync
import com.openai.services.async.admin.organization.WorkloadIdentityProviderServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface OrganizationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationServiceAsync

    /** List user actions and configuration changes within this organization. */
    fun auditLogs(): AuditLogServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun adminApiKeys(): AdminApiKeyServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun usage(): UsageServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun invites(): InviteServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun users(): UserServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun groups(): GroupServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun roles(): RoleServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun dataRetention(): DataRetentionServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun externalKeys(): ExternalKeyServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun workloadIdentityProviders(): WorkloadIdentityProviderServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun externalStorage(): ExternalStorageServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun spendLimit(): SpendLimitServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun spendAlerts(): SpendAlertServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun certificates(): CertificateServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun projects(): ProjectServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun health(): HealthServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun serviceTierSettings(): ServiceTierSettingServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun apiKeySettings(): ApiKeySettingServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun textWatermarking(): TextWatermarkingServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun webhooks(): WebhookServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Retrieve the organization bound to the Admin API key. Requires organization.read. */
    fun retrieve(): CompletableFuture<OrganizationProfile> =
        retrieve(OrganizationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationProfile> =
        throw UnsupportedOperationException("Operation is not supported by this implementation")

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
    ): CompletableFuture<OrganizationProfile> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): CompletableFuture<OrganizationProfile> =
        retrieve(OrganizationRetrieveParams.none(), requestOptions)

    /** Update the organization bound to the Admin API key. Requires organization.write. */
    fun update(params: OrganizationUpdateParams): CompletableFuture<OrganizationProfile> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: OrganizationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationProfile> =
        throw UnsupportedOperationException("Operation is not supported by this implementation")

    /** @see update */
    fun update(
        body: OrganizationUpdateParams.Body,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationProfile> =
        update(OrganizationUpdateParams.builder().body(body).build(), requestOptions)

    /** @see update */
    fun update(body: OrganizationUpdateParams.Body): CompletableFuture<OrganizationProfile> =
        update(body, RequestOptions.none())

    /**
     * A view of [OrganizationServiceAsync] that provides access to raw HTTP responses for each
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
        ): OrganizationServiceAsync.WithRawResponse

        /** List user actions and configuration changes within this organization. */
        fun auditLogs(): AuditLogServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun adminApiKeys(): AdminApiKeyServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun usage(): UsageServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun invites(): InviteServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun users(): UserServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun groups(): GroupServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun roles(): RoleServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun dataRetention(): DataRetentionServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun externalKeys(): ExternalKeyServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun workloadIdentityProviders(): WorkloadIdentityProviderServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun externalStorage(): ExternalStorageServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun spendLimit(): SpendLimitServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun spendAlerts(): SpendAlertServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun certificates(): CertificateServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun projects(): ProjectServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun health(): HealthServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun serviceTierSettings(): ServiceTierSettingServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun apiKeySettings(): ApiKeySettingServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun textWatermarking(): TextWatermarkingServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun webhooks(): WebhookServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `get /organization`, but is otherwise the same as
         * [OrganizationServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            retrieve(OrganizationRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            throw UnsupportedOperationException("Operation is not supported by this implementation")

        /** @see retrieve */
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            retrieve(OrganizationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization`, but is otherwise the same as
         * [OrganizationServiceAsync.update].
         */
        fun update(
            params: OrganizationUpdateParams
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            throw UnsupportedOperationException("Operation is not supported by this implementation")

        /** @see update */
        fun update(
            body: OrganizationUpdateParams.Body,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            update(OrganizationUpdateParams.builder().body(body).build(), requestOptions)

        /** @see update */
        fun update(
            body: OrganizationUpdateParams.Body
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            update(body, RequestOptions.none())
    }
}
