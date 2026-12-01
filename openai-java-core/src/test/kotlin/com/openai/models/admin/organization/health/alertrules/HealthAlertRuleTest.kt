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

        assertThat(healthAlertRule.id()).isEqualTo("id")
        assertThat(healthAlertRule.condition())
            .isEqualTo(
                HealthAlertRule.Condition.ofErrorRate(
                    HealthAlertRule.Condition.ErrorRate.builder()
                        .statusClass(HealthAlertRule.Condition.ErrorRate.StatusClass.ALL)
                        .addStatusCode(0L)
                        .threshold(0.0)
                        .windowSeconds(0L)
                        .build()
                )
            )
        assertThat(healthAlertRule.createdAt()).isEqualTo(0L)
        assertThat(healthAlertRule.enabled()).isEqualTo(true)
        assertThat(healthAlertRule.filters())
            .isEqualTo(
                HealthAlertRule.Filters.builder()
                    .addModel("string")
                    .addObservabilityTag("string")
                    .addProjectId("string")
                    .addServiceTier(HealthAlertRule.Filters.ServiceTier.DEFAULT)
                    .build()
            )
        assertThat(healthAlertRule.name()).isEqualTo("name")
        assertThat(healthAlertRule.notifications())
            .isEqualTo(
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
        assertThat(healthAlertRule.organizationId()).isEqualTo("organization_id")
        assertThat(healthAlertRule.updatedAt()).isEqualTo(0L)
        assertThat(healthAlertRule.version()).isEqualTo(0L)

        val jsonMapper = jsonMapper()

        val roundtrippedHealthAlertRule =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(healthAlertRule),
                jacksonTypeRef<HealthAlertRule>(),
            )

        assertThat(roundtrippedHealthAlertRule).isEqualTo(healthAlertRule)
    }
}
