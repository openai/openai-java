// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects.health

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleDeleteParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleRetrieveParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AlertRuleServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertRuleServiceAsync = client.admin().organization().projects().health().alertRules()

        val healthAlertRuleFuture =
            alertRuleServiceAsync.create(
                AlertRuleCreateParams.builder()
                    .projectId("x")
                    .condition(
                        AlertRuleCreateParams.Condition.ErrorRate.builder()
                            .threshold(0.0)
                            .windowSeconds(300L)
                            .statusClass(AlertRuleCreateParams.Condition.ErrorRate.StatusClass.ALL)
                            .addStatusCode(0L)
                            .build()
                    )
                    .name("x")
                    .enabled(true)
                    .filters(
                        AlertRuleCreateParams.Filters.builder()
                            .addModel("string")
                            .addObservabilityTag("360")
                            .addProjectId("string")
                            .addServiceTier(AlertRuleCreateParams.Filters.ServiceTier.DEFAULT)
                            .build()
                    )
                    .notifications(
                        AlertRuleCreateParams.Notifications.builder()
                            .email(
                                AlertRuleCreateParams.Notifications.Email.builder()
                                    .addAddress("xxx")
                                    .enabled(true)
                                    .orgOwners(true)
                                    .projectOwners(true)
                                    .build()
                            )
                            .webhook(
                                AlertRuleCreateParams.Notifications.Webhook.builder()
                                    .enabled(true)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val healthAlertRule = healthAlertRuleFuture.get()
        healthAlertRule.validate()
    }

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertRuleServiceAsync = client.admin().organization().projects().health().alertRules()

        val healthAlertRuleFuture =
            alertRuleServiceAsync.retrieve(
                AlertRuleRetrieveParams.builder()
                    .projectId("x")
                    .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                    .build()
            )

        val healthAlertRule = healthAlertRuleFuture.get()
        healthAlertRule.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertRuleServiceAsync = client.admin().organization().projects().health().alertRules()

        val healthAlertRuleFuture =
            alertRuleServiceAsync.update(
                AlertRuleUpdateParams.builder()
                    .projectId("x")
                    .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                    .expectedVersion(1L)
                    .promptCacheHitRateCondition(0.0)
                    .enabled(true)
                    .filters(
                        AlertRuleUpdateParams.Filters.builder()
                            .addModel("string")
                            .addObservabilityTag("360")
                            .addProjectId("string")
                            .addServiceTier(AlertRuleUpdateParams.Filters.ServiceTier.DEFAULT)
                            .build()
                    )
                    .name("x")
                    .notifications(
                        AlertRuleUpdateParams.Notifications.builder()
                            .email(
                                AlertRuleUpdateParams.Notifications.Email.builder()
                                    .addAddress("xxx")
                                    .enabled(true)
                                    .orgOwners(true)
                                    .projectOwners(true)
                                    .build()
                            )
                            .webhook(
                                AlertRuleUpdateParams.Notifications.Webhook.builder()
                                    .enabled(true)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val healthAlertRule = healthAlertRuleFuture.get()
        healthAlertRule.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertRuleServiceAsync = client.admin().organization().projects().health().alertRules()

        val pageFuture = alertRuleServiceAsync.list("x")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertRuleServiceAsync = client.admin().organization().projects().health().alertRules()

        val deletedHealthAlertRuleFuture =
            alertRuleServiceAsync.delete(
                AlertRuleDeleteParams.builder()
                    .projectId("x")
                    .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                    .expectedVersion(1L)
                    .build()
            )

        val deletedHealthAlertRule = deletedHealthAlertRuleFuture.get()
        deletedHealthAlertRule.validate()
    }
}
