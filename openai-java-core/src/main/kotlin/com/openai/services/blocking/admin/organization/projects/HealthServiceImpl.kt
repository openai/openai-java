// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.projects

import com.openai.core.ClientOptions
import com.openai.services.blocking.admin.organization.projects.health.AlertRuleService
import com.openai.services.blocking.admin.organization.projects.health.AlertRuleServiceImpl
import com.openai.services.blocking.admin.organization.projects.health.AlertService
import com.openai.services.blocking.admin.organization.projects.health.AlertServiceImpl
import java.util.function.Consumer

class HealthServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    HealthService {

    private val withRawResponse: HealthService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val alerts: AlertService by lazy { AlertServiceImpl(clientOptions) }

    private val alertRules: AlertRuleService by lazy { AlertRuleServiceImpl(clientOptions) }

    override fun withRawResponse(): HealthService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): HealthService =
        HealthServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun alerts(): AlertService = alerts

    override fun alertRules(): AlertRuleService = alertRules

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        HealthService.WithRawResponse {

        private val alerts: AlertService.WithRawResponse by lazy {
            AlertServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val alertRules: AlertRuleService.WithRawResponse by lazy {
            AlertRuleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): HealthService.WithRawResponse =
            HealthServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun alerts(): AlertService.WithRawResponse = alerts

        override fun alertRules(): AlertRuleService.WithRawResponse = alertRules
    }
}
