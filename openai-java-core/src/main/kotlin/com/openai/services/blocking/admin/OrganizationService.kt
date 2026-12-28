// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.OrganizationProfile
import com.openai.models.admin.organization.OrganizationRetrieveParams
import com.openai.models.admin.organization.OrganizationUpdateParams
import com.openai.services.blocking.admin.organization.AdminApiKeyService
import com.openai.services.blocking.admin.organization.ApiKeyExpiryPolicyService
import com.openai.services.blocking.admin.organization.ApiKeySettingService
import com.openai.services.blocking.admin.organization.AuditLogService
import com.openai.services.blocking.admin.organization.CertificateService
import com.openai.services.blocking.admin.organization.DataRetentionService
import com.openai.services.blocking.admin.organization.ExternalKeyService
import com.openai.services.blocking.admin.organization.ExternalStorageService
import com.openai.services.blocking.admin.organization.GroupService
import com.openai.services.blocking.admin.organization.HealthService
import com.openai.services.blocking.admin.organization.InviteService
import com.openai.services.blocking.admin.organization.ProjectService
import com.openai.services.blocking.admin.organization.RoleService
import com.openai.services.blocking.admin.organization.ServiceTierSettingService
import com.openai.services.blocking.admin.organization.SpendAlertService
import com.openai.services.blocking.admin.organization.SpendLimitService
import com.openai.services.blocking.admin.organization.TextWatermarkingService
import com.openai.services.blocking.admin.organization.UsageService
import com.openai.services.blocking.admin.organization.UserService
import com.openai.services.blocking.admin.organization.WebhookService
import com.openai.services.blocking.admin.organization.WorkloadIdentityProviderService
import java.util.function.Consumer

interface OrganizationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationService

    /** List user actions and configuration changes within this organization. */
    fun auditLogs(): AuditLogService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun adminApiKeys(): AdminApiKeyService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun usage(): UsageService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun invites(): InviteService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun users(): UserService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun groups(): GroupService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun roles(): RoleService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun dataRetention(): DataRetentionService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun externalKeys(): ExternalKeyService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun workloadIdentityProviders(): WorkloadIdentityProviderService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun externalStorage(): ExternalStorageService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun spendLimit(): SpendLimitService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun spendAlerts(): SpendAlertService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun certificates(): CertificateService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun projects(): ProjectService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun health(): HealthService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun serviceTierSettings(): ServiceTierSettingService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun apiKeySettings(): ApiKeySettingService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun textWatermarking(): TextWatermarkingService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    fun webhooks(): WebhookService =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /** Retrieve the organization bound to the Admin API key. Requires organization.read. */
    fun retrieve(): OrganizationProfile = retrieve(OrganizationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationProfile =
        throw UnsupportedOperationException("Operation is not supported by this implementation")

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
    ): OrganizationProfile = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): OrganizationProfile =
        retrieve(OrganizationRetrieveParams.none(), requestOptions)

    /** Update the organization bound to the Admin API key. Requires organization.write. */
    fun update(params: OrganizationUpdateParams): OrganizationProfile =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: OrganizationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationProfile =
        throw UnsupportedOperationException("Operation is not supported by this implementation")

    /** @see update */
    fun update(
        body: OrganizationUpdateParams.Body,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationProfile =
        update(OrganizationUpdateParams.builder().body(body).build(), requestOptions)

    /** @see update */
    fun update(body: OrganizationUpdateParams.Body): OrganizationProfile =
        update(body, RequestOptions.none())

    /**
     * A view of [OrganizationService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationService.WithRawResponse

        /** List user actions and configuration changes within this organization. */
        fun auditLogs(): AuditLogService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun adminApiKeys(): AdminApiKeyService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun usage(): UsageService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun invites(): InviteService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun users(): UserService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun groups(): GroupService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun roles(): RoleService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun dataRetention(): DataRetentionService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun externalKeys(): ExternalKeyService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun workloadIdentityProviders(): WorkloadIdentityProviderService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun externalStorage(): ExternalStorageService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun spendLimit(): SpendLimitService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun spendAlerts(): SpendAlertService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun certificates(): CertificateService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun projects(): ProjectService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun health(): HealthService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun serviceTierSettings(): ServiceTierSettingService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun apiKeySettings(): ApiKeySettingService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun textWatermarking(): TextWatermarkingService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        fun webhooks(): WebhookService.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `get /organization`, but is otherwise the same as
         * [OrganizationService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<OrganizationProfile> =
            retrieve(OrganizationRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationProfile> =
            throw UnsupportedOperationException("Operation is not supported by this implementation")

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
        ): HttpResponseFor<OrganizationProfile> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(requestOptions: RequestOptions): HttpResponseFor<OrganizationProfile> =
            retrieve(OrganizationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization`, but is otherwise the same as
         * [OrganizationService.update].
         */
        @MustBeClosed
        fun update(params: OrganizationUpdateParams): HttpResponseFor<OrganizationProfile> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationProfile> =
            throw UnsupportedOperationException("Operation is not supported by this implementation")

        /** @see update */
        @MustBeClosed
        fun update(
            body: OrganizationUpdateParams.Body,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationProfile> =
            update(OrganizationUpdateParams.builder().body(body).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(body: OrganizationUpdateParams.Body): HttpResponseFor<OrganizationProfile> =
            update(body, RequestOptions.none())
    }
}
