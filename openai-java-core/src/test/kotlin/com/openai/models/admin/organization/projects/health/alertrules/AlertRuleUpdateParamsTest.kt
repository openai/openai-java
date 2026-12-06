// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleUpdateParamsTest {

    @Test
    fun create() {
        AlertRuleUpdateParams.builder()
            .projectId("x")
            .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
            .expectedVersion(1L)
            .condition(
                AlertRuleUpdateParams.Condition.ErrorRate.builder()
                    .threshold(0.0)
                    .windowSeconds(300L)
                    .statusClass(AlertRuleUpdateParams.Condition.ErrorRate.StatusClass.ALL)
                    .addStatusCode(0L)
                    .build()
            )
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
                        AlertRuleUpdateParams.Notifications.Webhook.builder().enabled(true).build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AlertRuleUpdateParams.builder()
                .projectId("x")
                .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                .expectedVersion(1L)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("x")
        assertThat(params._pathParam(1)).isEqualTo("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            AlertRuleUpdateParams.builder()
                .projectId("x")
                .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                .expectedVersion(1L)
                .condition(
                    AlertRuleUpdateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .statusClass(AlertRuleUpdateParams.Condition.ErrorRate.StatusClass.ALL)
                        .addStatusCode(0L)
                        .build()
                )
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

        val body = params._body()

        assertThat(body.expectedVersionOrThrow()).isEqualTo(1L)
        assertThat(body.condition())
            .contains(
                AlertRuleUpdateParams.Condition.ofErrorRate(
                    AlertRuleUpdateParams.Condition.ErrorRate.builder()
                        .threshold(0.0)
                        .windowSeconds(300L)
                        .statusClass(AlertRuleUpdateParams.Condition.ErrorRate.StatusClass.ALL)
                        .addStatusCode(0L)
                        .build()
                )
            )
        assertThat(body.enabled()).contains(true)
        assertThat(body.filters())
            .contains(
                AlertRuleUpdateParams.Filters.builder()
                    .addModel("string")
                    .addObservabilityTag("360")
                    .addProjectId("string")
                    .addServiceTier(AlertRuleUpdateParams.Filters.ServiceTier.DEFAULT)
                    .build()
            )
        assertThat(body.name()).contains("x")
        assertThat(body.notifications())
            .contains(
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
                        AlertRuleUpdateParams.Notifications.Webhook.builder().enabled(true).build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AlertRuleUpdateParams.builder()
                .projectId("x")
                .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                .expectedVersion(1L)
                .build()

        val body = params._body()

        assertThat(body.expectedVersionOrThrow()).isEqualTo(1L)
    }
}
