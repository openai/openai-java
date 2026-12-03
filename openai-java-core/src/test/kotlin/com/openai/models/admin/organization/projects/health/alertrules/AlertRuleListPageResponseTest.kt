// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val alertRuleListPageResponse =
            AlertRuleListPageResponse.builder()
                .addData(
                    HealthAlertRule.builder()
                        .id("id")
                        .condition(
                            HealthAlertRule.Condition.ErrorRate.builder()
                                .statusClass(HealthAlertRule.Condition.ErrorRate.StatusClass.ALL)
                                .addStatusCode(0L)
                                .threshold(0.0)
                                .windowSeconds(0L)
                                .build()
                        )
                        .createdAt(0L)
                        .enabled(true)
                        .filters(
                            HealthAlertRule.Filters.builder()
                                .addModel("string")
                                .addObservabilityTag("string")
                                .addProjectId("string")
                                .addServiceTier(HealthAlertRule.Filters.ServiceTier.DEFAULT)
                                .build()
                        )
                        .name("name")
                        .notifications(
                            HealthAlertRule.Notifications.builder()
                                .email(
                                    HealthAlertRule.Notifications.Email.builder()
                                        .addAddress("string")
                                        .enabled(true)
                                        .orgOwners(true)
                                        .projectOwners(true)
                                        .build()
                                )
                                .webhook(
                                    HealthAlertRule.Notifications.Webhook.builder()
                                        .enabled(true)
                                        .build()
                                )
                                .build()
                        )
                        .organizationId("organization_id")
                        .updatedAt(0L)
                        .version(0L)
                        .build()
                )
                .hasMore(true)
                .next("next")
                .build()

        assertThat(alertRuleListPageResponse.data().getOrNull())
            .containsExactly(
                HealthAlertRule.builder()
                    .id("id")
                    .condition(
                        HealthAlertRule.Condition.ErrorRate.builder()
                            .statusClass(HealthAlertRule.Condition.ErrorRate.StatusClass.ALL)
                            .addStatusCode(0L)
                            .threshold(0.0)
                            .windowSeconds(0L)
                            .build()
                    )
                    .createdAt(0L)
                    .enabled(true)
                    .filters(
                        HealthAlertRule.Filters.builder()
                            .addModel("string")
                            .addObservabilityTag("string")
                            .addProjectId("string")
                            .addServiceTier(HealthAlertRule.Filters.ServiceTier.DEFAULT)
                            .build()
                    )
                    .name("name")
                    .notifications(
                        HealthAlertRule.Notifications.builder()
                            .email(
                                HealthAlertRule.Notifications.Email.builder()
                                    .addAddress("string")
                                    .enabled(true)
                                    .orgOwners(true)
                                    .projectOwners(true)
                                    .build()
                            )
                            .webhook(
                                HealthAlertRule.Notifications.Webhook.builder()
                                    .enabled(true)
                                    .build()
                            )
                            .build()
                    )
                    .organizationId("organization_id")
                    .updatedAt(0L)
                    .version(0L)
                    .build()
            )
        assertThat(alertRuleListPageResponse.hasMore()).contains(true)
        assertThat(alertRuleListPageResponse.next()).contains("next")

        val jsonMapper = jsonMapper()

        val roundtrippedAlertRuleListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(alertRuleListPageResponse),
                jacksonTypeRef<AlertRuleListPageResponse>(),
            )

        assertThat(roundtrippedAlertRuleListPageResponse).isEqualTo(alertRuleListPageResponse)
    }
}
