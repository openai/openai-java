// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alertrules

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HealthAlertRuleTest {

    @Test
    fun createAndRoundtrip() {
        val healthAlertRule =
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
                            HealthAlertRule.Notifications.Webhook.builder().enabled(true).build()
                        )
                        .build()
                )
                .organizationId("organization_id")
                .updatedAt(0L)
                .version(0L)
                .build()

        assertThat(healthAlertRule.id()).contains("id")
        assertThat(healthAlertRule.condition())
            .contains(
                HealthAlertRule.Condition.ofErrorRate(
                    HealthAlertRule.Condition.ErrorRate.builder()
                        .statusClass(HealthAlertRule.Condition.ErrorRate.StatusClass.ALL)
                        .addStatusCode(0L)
                        .threshold(0.0)
                        .windowSeconds(0L)
                        .build()
                )
            )
        assertThat(healthAlertRule.createdAt()).contains(0L)
        assertThat(healthAlertRule.enabled()).contains(true)
        assertThat(healthAlertRule.filters())
            .contains(
                HealthAlertRule.Filters.builder()
                    .addModel("string")
                    .addObservabilityTag("string")
                    .addProjectId("string")
                    .addServiceTier(HealthAlertRule.Filters.ServiceTier.DEFAULT)
                    .build()
            )
        assertThat(healthAlertRule.name()).contains("name")
        assertThat(healthAlertRule.notifications())
            .contains(
                HealthAlertRule.Notifications.builder()
                    .email(
                        HealthAlertRule.Notifications.Email.builder()
                            .addAddress("string")
                            .enabled(true)
                            .orgOwners(true)
                            .projectOwners(true)
                            .build()
                    )
                    .webhook(HealthAlertRule.Notifications.Webhook.builder().enabled(true).build())
                    .build()
            )
        assertThat(healthAlertRule.organizationId()).contains("organization_id")
        assertThat(healthAlertRule.updatedAt()).contains(0L)
        assertThat(healthAlertRule.version()).contains(0L)

        val jsonMapper = jsonMapper()

        val roundtrippedHealthAlertRule =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(healthAlertRule),
                jacksonTypeRef<HealthAlertRule>(),
            )

        assertThat(roundtrippedHealthAlertRule).isEqualTo(healthAlertRule)
    }
}
