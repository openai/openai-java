// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin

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
import com.openai.core.prepareAsync
import com.openai.models.admin.organization.OrganizationProfile
import com.openai.models.admin.organization.OrganizationRetrieveParams
import com.openai.models.admin.organization.OrganizationUpdateParams
import com.openai.services.async.admin.organization.AdminApiKeyServiceAsync
import com.openai.services.async.admin.organization.AdminApiKeyServiceAsyncImpl
import com.openai.services.async.admin.organization.ApiKeyExpiryPolicyServiceAsync
import com.openai.services.async.admin.organization.ApiKeyExpiryPolicyServiceAsyncImpl
import com.openai.services.async.admin.organization.ApiKeySettingServiceAsync
import com.openai.services.async.admin.organization.ApiKeySettingServiceAsyncImpl
import com.openai.services.async.admin.organization.AuditLogServiceAsync
import com.openai.services.async.admin.organization.AuditLogServiceAsyncImpl
import com.openai.services.async.admin.organization.CertificateServiceAsync
import com.openai.services.async.admin.organization.CertificateServiceAsyncImpl
import com.openai.services.async.admin.organization.DataRetentionServiceAsync
import com.openai.services.async.admin.organization.DataRetentionServiceAsyncImpl
import com.openai.services.async.admin.organization.ExternalKeyServiceAsync
import com.openai.services.async.admin.organization.ExternalKeyServiceAsyncImpl
import com.openai.services.async.admin.organization.ExternalStorageServiceAsync
import com.openai.services.async.admin.organization.ExternalStorageServiceAsyncImpl
import com.openai.services.async.admin.organization.GroupServiceAsync
import com.openai.services.async.admin.organization.GroupServiceAsyncImpl
import com.openai.services.async.admin.organization.HealthServiceAsync
import com.openai.services.async.admin.organization.HealthServiceAsyncImpl
import com.openai.services.async.admin.organization.InviteServiceAsync
import com.openai.services.async.admin.organization.InviteServiceAsyncImpl
import com.openai.services.async.admin.organization.ProjectServiceAsync
import com.openai.services.async.admin.organization.ProjectServiceAsyncImpl
import com.openai.services.async.admin.organization.RoleServiceAsync
import com.openai.services.async.admin.organization.RoleServiceAsyncImpl
import com.openai.services.async.admin.organization.ServiceTierSettingServiceAsync
import com.openai.services.async.admin.organization.ServiceTierSettingServiceAsyncImpl
import com.openai.services.async.admin.organization.SpendAlertServiceAsync
import com.openai.services.async.admin.organization.SpendAlertServiceAsyncImpl
import com.openai.services.async.admin.organization.SpendLimitServiceAsync
import com.openai.services.async.admin.organization.SpendLimitServiceAsyncImpl
import com.openai.services.async.admin.organization.TextWatermarkingServiceAsync
import com.openai.services.async.admin.organization.TextWatermarkingServiceAsyncImpl
import com.openai.services.async.admin.organization.UsageServiceAsync
import com.openai.services.async.admin.organization.UsageServiceAsyncImpl
import com.openai.services.async.admin.organization.UserServiceAsync
import com.openai.services.async.admin.organization.UserServiceAsyncImpl
import com.openai.services.async.admin.organization.WebhookServiceAsync
import com.openai.services.async.admin.organization.WebhookServiceAsyncImpl
import com.openai.services.async.admin.organization.WorkloadIdentityProviderServiceAsync
import com.openai.services.async.admin.organization.WorkloadIdentityProviderServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class OrganizationServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    OrganizationServiceAsync {

    private val withRawResponse: OrganizationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val auditLogs: AuditLogServiceAsync by lazy { AuditLogServiceAsyncImpl(clientOptions) }

    private val adminApiKeys: AdminApiKeyServiceAsync by lazy {
        AdminApiKeyServiceAsyncImpl(clientOptions)
    }

    private val usage: UsageServiceAsync by lazy { UsageServiceAsyncImpl(clientOptions) }

    private val invites: InviteServiceAsync by lazy { InviteServiceAsyncImpl(clientOptions) }

    private val users: UserServiceAsync by lazy { UserServiceAsyncImpl(clientOptions) }

    private val groups: GroupServiceAsync by lazy { GroupServiceAsyncImpl(clientOptions) }

    private val roles: RoleServiceAsync by lazy { RoleServiceAsyncImpl(clientOptions) }

    private val dataRetention: DataRetentionServiceAsync by lazy {
        DataRetentionServiceAsyncImpl(clientOptions)
    }

    private val externalKeys: ExternalKeyServiceAsync by lazy {
        ExternalKeyServiceAsyncImpl(clientOptions)
    }

    private val workloadIdentityProviders: WorkloadIdentityProviderServiceAsync by lazy {
        WorkloadIdentityProviderServiceAsyncImpl(clientOptions)
    }

    private val externalStorage: ExternalStorageServiceAsync by lazy {
        ExternalStorageServiceAsyncImpl(clientOptions)
    }

    private val spendLimit: SpendLimitServiceAsync by lazy {
        SpendLimitServiceAsyncImpl(clientOptions)
    }

    private val spendAlerts: SpendAlertServiceAsync by lazy {
        SpendAlertServiceAsyncImpl(clientOptions)
    }

    private val certificates: CertificateServiceAsync by lazy {
        CertificateServiceAsyncImpl(clientOptions)
    }

    private val projects: ProjectServiceAsync by lazy { ProjectServiceAsyncImpl(clientOptions) }

    private val health: HealthServiceAsync by lazy { HealthServiceAsyncImpl(clientOptions) }

    private val serviceTierSettings: ServiceTierSettingServiceAsync by lazy {
        ServiceTierSettingServiceAsyncImpl(clientOptions)
    }

    private val apiKeySettings: ApiKeySettingServiceAsync by lazy {
        ApiKeySettingServiceAsyncImpl(clientOptions)
    }

    private val textWatermarking: TextWatermarkingServiceAsync by lazy {
        TextWatermarkingServiceAsyncImpl(clientOptions)
    }

    private val apiKeyExpiryPolicy: ApiKeyExpiryPolicyServiceAsync by lazy {
        ApiKeyExpiryPolicyServiceAsyncImpl(clientOptions)
    }

    private val webhooks: WebhookServiceAsync by lazy { WebhookServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): OrganizationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationServiceAsync =
        OrganizationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** List user actions and configuration changes within this organization. */
    override fun auditLogs(): AuditLogServiceAsync = auditLogs

    override fun adminApiKeys(): AdminApiKeyServiceAsync = adminApiKeys

    override fun usage(): UsageServiceAsync = usage

    override fun invites(): InviteServiceAsync = invites

    override fun users(): UserServiceAsync = users

    override fun groups(): GroupServiceAsync = groups

    override fun roles(): RoleServiceAsync = roles

    override fun dataRetention(): DataRetentionServiceAsync = dataRetention

    override fun externalKeys(): ExternalKeyServiceAsync = externalKeys

    override fun workloadIdentityProviders(): WorkloadIdentityProviderServiceAsync =
        workloadIdentityProviders

    override fun externalStorage(): ExternalStorageServiceAsync = externalStorage

    override fun spendLimit(): SpendLimitServiceAsync = spendLimit

    override fun spendAlerts(): SpendAlertServiceAsync = spendAlerts

    override fun certificates(): CertificateServiceAsync = certificates

    override fun projects(): ProjectServiceAsync = projects

    override fun health(): HealthServiceAsync = health

    override fun serviceTierSettings(): ServiceTierSettingServiceAsync = serviceTierSettings

    override fun apiKeySettings(): ApiKeySettingServiceAsync = apiKeySettings

    override fun textWatermarking(): TextWatermarkingServiceAsync = textWatermarking

    override fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyServiceAsync = apiKeyExpiryPolicy

    override fun webhooks(): WebhookServiceAsync = webhooks

    override fun retrieve(
        params: OrganizationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationProfile> =
        // get /organization
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }
        }

    override fun update(
        params: OrganizationUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationProfile> =
        // post /organization
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().update(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OrganizationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val auditLogs: AuditLogServiceAsync.WithRawResponse by lazy {
            AuditLogServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val adminApiKeys: AdminApiKeyServiceAsync.WithRawResponse by lazy {
            AdminApiKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val usage: UsageServiceAsync.WithRawResponse by lazy {
            UsageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val invites: InviteServiceAsync.WithRawResponse by lazy {
            InviteServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserServiceAsync.WithRawResponse by lazy {
            UserServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val groups: GroupServiceAsync.WithRawResponse by lazy {
            GroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleServiceAsync.WithRawResponse by lazy {
            RoleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataRetention: DataRetentionServiceAsync.WithRawResponse by lazy {
            DataRetentionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalKeys: ExternalKeyServiceAsync.WithRawResponse by lazy {
            ExternalKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val workloadIdentityProviders:
            WorkloadIdentityProviderServiceAsync.WithRawResponse by lazy {
            WorkloadIdentityProviderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalStorage: ExternalStorageServiceAsync.WithRawResponse by lazy {
            ExternalStorageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimit: SpendLimitServiceAsync.WithRawResponse by lazy {
            SpendLimitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendAlerts: SpendAlertServiceAsync.WithRawResponse by lazy {
            SpendAlertServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val certificates: CertificateServiceAsync.WithRawResponse by lazy {
            CertificateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectServiceAsync.WithRawResponse by lazy {
            ProjectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val health: HealthServiceAsync.WithRawResponse by lazy {
            HealthServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceTierSettings: ServiceTierSettingServiceAsync.WithRawResponse by lazy {
            ServiceTierSettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeySettings: ApiKeySettingServiceAsync.WithRawResponse by lazy {
            ApiKeySettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val textWatermarking: TextWatermarkingServiceAsync.WithRawResponse by lazy {
            TextWatermarkingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeyExpiryPolicy: ApiKeyExpiryPolicyServiceAsync.WithRawResponse by lazy {
            ApiKeyExpiryPolicyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationServiceAsync.WithRawResponse =
            OrganizationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** List user actions and configuration changes within this organization. */
        override fun auditLogs(): AuditLogServiceAsync.WithRawResponse = auditLogs

        override fun adminApiKeys(): AdminApiKeyServiceAsync.WithRawResponse = adminApiKeys

        override fun usage(): UsageServiceAsync.WithRawResponse = usage

        override fun invites(): InviteServiceAsync.WithRawResponse = invites

        override fun users(): UserServiceAsync.WithRawResponse = users

        override fun groups(): GroupServiceAsync.WithRawResponse = groups

        override fun roles(): RoleServiceAsync.WithRawResponse = roles

        override fun dataRetention(): DataRetentionServiceAsync.WithRawResponse = dataRetention

        override fun externalKeys(): ExternalKeyServiceAsync.WithRawResponse = externalKeys

        override fun workloadIdentityProviders():
            WorkloadIdentityProviderServiceAsync.WithRawResponse = workloadIdentityProviders

        override fun externalStorage(): ExternalStorageServiceAsync.WithRawResponse =
            externalStorage

        override fun spendLimit(): SpendLimitServiceAsync.WithRawResponse = spendLimit

        override fun spendAlerts(): SpendAlertServiceAsync.WithRawResponse = spendAlerts

        override fun certificates(): CertificateServiceAsync.WithRawResponse = certificates

        override fun projects(): ProjectServiceAsync.WithRawResponse = projects

        override fun health(): HealthServiceAsync.WithRawResponse = health

        override fun serviceTierSettings(): ServiceTierSettingServiceAsync.WithRawResponse =
            serviceTierSettings

        override fun apiKeySettings(): ApiKeySettingServiceAsync.WithRawResponse = apiKeySettings

        override fun textWatermarking(): TextWatermarkingServiceAsync.WithRawResponse =
            textWatermarking

        override fun apiKeyExpiryPolicy(): ApiKeyExpiryPolicyServiceAsync.WithRawResponse =
            apiKeyExpiryPolicy

        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        private val retrieveHandler: Handler<OrganizationProfile> =
            jsonHandler(clientOptions.jsonMapper, OrganizationProfile::class.javaObjectType)

        override fun retrieve(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            requestOptions.observeCallAsync(clientOptions) { retrieveRaw(params, it) }

        private fun retrieveRaw(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<OrganizationProfile> =
            jsonHandler(clientOptions.jsonMapper, OrganizationProfile::class.javaObjectType)

        override fun update(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> =
            requestOptions.observeCallAsync(clientOptions) { updateRaw(params, it) }

        private fun updateRaw(
            params: OrganizationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationProfile>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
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
}
