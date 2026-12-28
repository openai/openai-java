// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.json
import com.openai.core.http.parseable
import com.openai.core.prepare
import com.openai.models.admin.organization.OrganizationProfile
import com.openai.models.admin.organization.OrganizationRetrieveParams
import com.openai.models.admin.organization.OrganizationUpdateParams
import com.openai.services.blocking.admin.organization.AdminApiKeyService
import com.openai.services.blocking.admin.organization.AdminApiKeyServiceImpl
import com.openai.services.blocking.admin.organization.ApiKeyExpiryPolicyService
import com.openai.services.blocking.admin.organization.ApiKeyExpiryPolicyServiceImpl
import com.openai.services.blocking.admin.organization.ApiKeySettingService
import com.openai.services.blocking.admin.organization.ApiKeySettingServiceImpl
import com.openai.services.blocking.admin.organization.AuditLogService
import com.openai.services.blocking.admin.organization.AuditLogServiceImpl
import com.openai.services.blocking.admin.organization.CertificateService
import com.openai.services.blocking.admin.organization.CertificateServiceImpl
import com.openai.services.blocking.admin.organization.DataRetentionService
import com.openai.services.blocking.admin.organization.DataRetentionServiceImpl
import com.openai.services.blocking.admin.organization.ExternalKeyService
import com.openai.services.blocking.admin.organization.ExternalKeyServiceImpl
import com.openai.services.blocking.admin.organization.ExternalStorageService
import com.openai.services.blocking.admin.organization.ExternalStorageServiceImpl
import com.openai.services.blocking.admin.organization.GroupService
import com.openai.services.blocking.admin.organization.GroupServiceImpl
import com.openai.services.blocking.admin.organization.HealthService
import com.openai.services.blocking.admin.organization.HealthServiceImpl
import com.openai.services.blocking.admin.organization.InviteService
import com.openai.services.blocking.admin.organization.InviteServiceImpl
import com.openai.services.blocking.admin.organization.ProjectService
import com.openai.services.blocking.admin.organization.ProjectServiceImpl
import com.openai.services.blocking.admin.organization.RoleService
import com.openai.services.blocking.admin.organization.RoleServiceImpl
import com.openai.services.blocking.admin.organization.ServiceTierSettingService
import com.openai.services.blocking.admin.organization.ServiceTierSettingServiceImpl
import com.openai.services.blocking.admin.organization.SpendAlertService
import com.openai.services.blocking.admin.organization.SpendAlertServiceImpl
import com.openai.services.blocking.admin.organization.SpendLimitService
import com.openai.services.blocking.admin.organization.SpendLimitServiceImpl
import com.openai.services.blocking.admin.organization.TextWatermarkingService
import com.openai.services.blocking.admin.organization.TextWatermarkingServiceImpl
import com.openai.services.blocking.admin.organization.UsageService
import com.openai.services.blocking.admin.organization.UsageServiceImpl
import com.openai.services.blocking.admin.organization.UserService
import com.openai.services.blocking.admin.organization.UserServiceImpl
import com.openai.services.blocking.admin.organization.WebhookService
import com.openai.services.blocking.admin.organization.WebhookServiceImpl
import com.openai.services.blocking.admin.organization.WorkloadIdentityProviderService
import com.openai.services.blocking.admin.organization.WorkloadIdentityProviderServiceImpl
import java.util.function.Consumer

class OrganizationServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    OrganizationService {

    private val withRawResponse: OrganizationService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val auditLogs: AuditLogService by lazy { AuditLogServiceImpl(clientOptions) }

    private val adminApiKeys: AdminApiKeyService by lazy { AdminApiKeyServiceImpl(clientOptions) }

    private val usage: UsageService by lazy { UsageServiceImpl(clientOptions) }

    private val invites: InviteService by lazy { InviteServiceImpl(clientOptions) }

    private val users: UserService by lazy { UserServiceImpl(clientOptions) }

    private val groups: GroupService by lazy { GroupServiceImpl(clientOptions) }

    private val roles: RoleService by lazy { RoleServiceImpl(clientOptions) }

    private val dataRetention: DataRetentionService by lazy {
        DataRetentionServiceImpl(clientOptions)
    }

    private val externalKeys: ExternalKeyService by lazy { ExternalKeyServiceImpl(clientOptions) }

    private val workloadIdentityProviders: WorkloadIdentityProviderService by lazy {
        WorkloadIdentityProviderServiceImpl(clientOptions)
    }

    private val externalStorage: ExternalStorageService by lazy {
        ExternalStorageServiceImpl(clientOptions)
    }

    private val spendLimit: SpendLimitService by lazy { SpendLimitServiceImpl(clientOptions) }

    private val spendAlerts: SpendAlertService by lazy { SpendAlertServiceImpl(clientOptions) }

    private val certificates: CertificateService by lazy { CertificateServiceImpl(clientOptions) }

    private val projects: ProjectService by lazy { ProjectServiceImpl(clientOptions) }

    private val health: HealthService by lazy { HealthServiceImpl(clientOptions) }

    private val serviceTierSettings: ServiceTierSettingService by lazy {
        ServiceTierSettingServiceImpl(clientOptions)
    }

    private val apiKeySettings: ApiKeySettingService by lazy {
        ApiKeySettingServiceImpl(clientOptions)
    }

    private val textWatermarking: TextWatermarkingService by lazy {
        TextWatermarkingServiceImpl(clientOptions)
    }

    private val apiKeyExpiryPolicy: ApiKeyExpiryPolicyService by lazy {
        ApiKeyExpiryPolicyServiceImpl(clientOptions)
    }

    private val webhooks: WebhookService by lazy { WebhookServiceImpl(clientOptions) }

    override fun withRawResponse(): OrganizationService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationService =
        OrganizationServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** List user actions and configuration changes within this organization. */
    override fun auditLogs(): AuditLogService = auditLogs

    override fun adminApiKeys(): AdminApiKeyService = adminApiKeys

    override fun usage(): UsageService = usage

    override fun invites(): InviteService = invites

    override fun users(): UserService = users

    override fun groups(): GroupService = groups

    override fun roles(): RoleService = roles

    override fun dataRetention(): DataRetentionService = dataRetention

    override fun externalKeys(): ExternalKeyService = externalKeys

    override fun workloadIdentityProviders(): WorkloadIdentityProviderService =
        workloadIdentityProviders

    override fun externalStorage(): ExternalStorageService = externalStorage

    override fun spendLimit(): SpendLimitService = spendLimit

    override fun spendAlerts(): SpendAlertService = spendAlerts

    override fun certificates(): CertificateService = certificates

    override fun projects(): ProjectService = projects

    override fun health(): HealthService = health

    override fun serviceTierSettings(): ServiceTierSettingService = serviceTierSettings

    override fun apiKeySettings(): ApiKeySettingService = apiKeySettings

    override fun textWatermarking(): TextWatermarkingService = textWatermarking

    override fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyService = apiKeyExpiryPolicy

    override fun webhooks(): WebhookService = webhooks

    override fun retrieve(
        params: OrganizationRetrieveParams,
        requestOptions: RequestOptions,
    ): OrganizationProfile =
        // get /organization
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).parse()
        }

    override fun update(
        params: OrganizationUpdateParams,
        requestOptions: RequestOptions,
    ): OrganizationProfile =
        // post /organization
        requestOptions.observeCall(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OrganizationService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val auditLogs: AuditLogService.WithRawResponse by lazy {
            AuditLogServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val adminApiKeys: AdminApiKeyService.WithRawResponse by lazy {
            AdminApiKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val usage: UsageService.WithRawResponse by lazy {
            UsageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val invites: InviteService.WithRawResponse by lazy {
            InviteServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserService.WithRawResponse by lazy {
            UserServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val groups: GroupService.WithRawResponse by lazy {
            GroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleService.WithRawResponse by lazy {
            RoleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataRetention: DataRetentionService.WithRawResponse by lazy {
            DataRetentionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalKeys: ExternalKeyService.WithRawResponse by lazy {
            ExternalKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workloadIdentityProviders:
            WorkloadIdentityProviderService.WithRawResponse by lazy {
            WorkloadIdentityProviderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalStorage: ExternalStorageService.WithRawResponse by lazy {
            ExternalStorageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimit: SpendLimitService.WithRawResponse by lazy {
            SpendLimitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendAlerts: SpendAlertService.WithRawResponse by lazy {
            SpendAlertServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val certificates: CertificateService.WithRawResponse by lazy {
            CertificateServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectService.WithRawResponse by lazy {
            ProjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val health: HealthService.WithRawResponse by lazy {
            HealthServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceTierSettings: ServiceTierSettingService.WithRawResponse by lazy {
            ServiceTierSettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeySettings: ApiKeySettingService.WithRawResponse by lazy {
            ApiKeySettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val textWatermarking: TextWatermarkingService.WithRawResponse by lazy {
            TextWatermarkingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeyExpiryPolicy: ApiKeyExpiryPolicyService.WithRawResponse by lazy {
            ApiKeyExpiryPolicyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookService.WithRawResponse by lazy {
            WebhookServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationService.WithRawResponse =
            OrganizationServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** List user actions and configuration changes within this organization. */
        override fun auditLogs(): AuditLogService.WithRawResponse = auditLogs

        override fun adminApiKeys(): AdminApiKeyService.WithRawResponse = adminApiKeys

        override fun usage(): UsageService.WithRawResponse = usage

        override fun invites(): InviteService.WithRawResponse = invites

        override fun users(): UserService.WithRawResponse = users

        override fun groups(): GroupService.WithRawResponse = groups

        override fun roles(): RoleService.WithRawResponse = roles

        override fun dataRetention(): DataRetentionService.WithRawResponse = dataRetention

        override fun externalKeys(): ExternalKeyService.WithRawResponse = externalKeys

        override fun workloadIdentityProviders(): WorkloadIdentityProviderService.WithRawResponse =
            workloadIdentityProviders

        override fun externalStorage(): ExternalStorageService.WithRawResponse = externalStorage

        override fun spendLimit(): SpendLimitService.WithRawResponse = spendLimit

        override fun spendAlerts(): SpendAlertService.WithRawResponse = spendAlerts

        override fun certificates(): CertificateService.WithRawResponse = certificates

        override fun projects(): ProjectService.WithRawResponse = projects

        override fun health(): HealthService.WithRawResponse = health

        override fun serviceTierSettings(): ServiceTierSettingService.WithRawResponse =
            serviceTierSettings

        override fun apiKeySettings(): ApiKeySettingService.WithRawResponse = apiKeySettings

        override fun textWatermarking(): TextWatermarkingService.WithRawResponse = textWatermarking

        override fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyService.WithRawResponse =
            apiKeyExpiryPolicy

        override fun webhooks(): WebhookService.WithRawResponse = webhooks

        private val retrieveHandler: Handler<OrganizationProfile> =
            jsonHandler(clientOptions.jsonMapper, OrganizationProfile::class.javaObjectType)

        override fun retrieve(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationProfile> =
            requestOptions.observeCall(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationProfile> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization")
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<OrganizationProfile> =
            jsonHandler(clientOptions.jsonMapper, OrganizationProfile::class.javaObjectType)

        override fun update(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationProfile> =
            requestOptions.observeCall(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OrganizationProfile> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
