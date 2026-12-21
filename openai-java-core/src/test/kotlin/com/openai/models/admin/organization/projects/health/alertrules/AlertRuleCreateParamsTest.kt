// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleCreateParamsTest {

    @Test
    fun create() {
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
                        AlertRuleCreateParams.Notifications.Webhook.builder().enabled(true).build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AlertRuleCreateParams.builder()
                .projectId("x")
                .condition(
                    AlertRuleCreateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .build()
                )
                .name("x")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("x")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.conditionOrThrow())
            .isEqualTo(
                AlertRuleCreateParams.Condition.ofErrorRate(
                    AlertRuleCreateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .statusClass(AlertRuleCreateParams.Condition.ErrorRate.StatusClass.ALL)
                        .addStatusCode(0L)
                        .build()
                )
            )
        assertThat(body.nameOrThrow()).isEqualTo("x")
        assertThat(body.enabled()).contains(true)
        assertThat(body.filters())
            .contains(
                AlertRuleCreateParams.Filters.builder()
                    .addModel("string")
                    .addObservabilityTag("360")
                    .addProjectId("string")
                    .addServiceTier(AlertRuleCreateParams.Filters.ServiceTier.DEFAULT)
                    .build()
            )
        assertThat(body.notifications())
            .contains(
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
                        AlertRuleCreateParams.Notifications.Webhook.builder().enabled(true).build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AlertRuleCreateParams.builder()
                .projectId("x")
                .condition(
                    AlertRuleCreateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .build()
                )
                .name("x")
                .build()

        val body = params._body()

        assertThat(body.conditionOrThrow())
            .isEqualTo(
                AlertRuleCreateParams.Condition.ofErrorRate(
                    AlertRuleCreateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .build()
                )
            )
        assertThat(body.nameOrThrow()).isEqualTo("x")
    }
}
