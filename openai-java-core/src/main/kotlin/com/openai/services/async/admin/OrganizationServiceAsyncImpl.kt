// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin

import com.openai.core.ClientOptions
import com.openai.services.async.admin.organization.AdminApiKeyServiceAsync
import com.openai.services.async.admin.organization.AdminApiKeyServiceAsyncImpl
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
import com.openai.services.async.admin.organization.SpendAlertServiceAsync
import com.openai.services.async.admin.organization.SpendAlertServiceAsyncImpl
import com.openai.services.async.admin.organization.SpendLimitServiceAsync
import com.openai.services.async.admin.organization.SpendLimitServiceAsyncImpl
import com.openai.services.async.admin.organization.UsageServiceAsync
import com.openai.services.async.admin.organization.UsageServiceAsyncImpl
import com.openai.services.async.admin.organization.UserServiceAsync
import com.openai.services.async.admin.organization.UserServiceAsyncImpl
import com.openai.services.async.admin.organization.WorkloadIdentityProviderServiceAsync
import com.openai.services.async.admin.organization.WorkloadIdentityProviderServiceAsyncImpl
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

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OrganizationServiceAsync.WithRawResponse {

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
    }
}
