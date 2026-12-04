// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alerts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HealthAlertTest {

    @Test
    fun createAndRoundtrip() {
        val healthAlert =
            HealthAlert.builder()
                .id("id")
                .alertRuleId("alert_rule_id")
                .createdAt(0L)
                .dimensions(
                    HealthAlert.Dimensions.builder()
                        .model("model")
                        .projectId("project_id")
                        .serviceTier("service_tier")
                        .httpStatus(0L)
                        .observabilityTag("observability_tag")
                        .build()
                )
                .measurement(
                    HealthAlert.Measurement.ErrorRate.builder()
                        .errorCount(0L)
                        .requestCount(0L)
                        .threshold(0.0)
                        .value(0.0)
                        .build()
                )
                .object_(HealthAlert.Object.HEALTH_ALERT)
                .occurredAt(0L)
                .type(HealthAlert.Type.TRIGGERED)
                .window(HealthAlert.Window.builder().endedAt(0L).startedAt(0L).build())
                .addGroupBy("string")
                .build()

        assertThat(healthAlert.id()).contains("id")
        assertThat(healthAlert.alertRuleId()).contains("alert_rule_id")
        assertThat(healthAlert.createdAt()).contains(0L)
        assertThat(healthAlert.dimensions())
            .contains(
                HealthAlert.Dimensions.builder()
                    .model("model")
                    .projectId("project_id")
                    .serviceTier("service_tier")
                    .httpStatus(0L)
                    .observabilityTag("observability_tag")
                    .build()
            )
        assertThat(healthAlert.measurement())
            .contains(
                HealthAlert.Measurement.ofErrorRate(
                    HealthAlert.Measurement.ErrorRate.builder()
                        .errorCount(0L)
                        .requestCount(0L)
                        .threshold(0.0)
                        .value(0.0)
                        .build()
                )
            )
        assertThat(healthAlert.object_()).contains(HealthAlert.Object.HEALTH_ALERT)
        assertThat(healthAlert.occurredAt()).contains(0L)
        assertThat(healthAlert.type()).contains(HealthAlert.Type.TRIGGERED)
        assertThat(healthAlert.window())
            .contains(HealthAlert.Window.builder().endedAt(0L).startedAt(0L).build())
        assertThat(healthAlert.groupBy().getOrNull()).containsExactly("string")

        val jsonMapper = jsonMapper()

        val roundtrippedHealthAlert =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(healthAlert),
                jacksonTypeRef<HealthAlert>(),
            )

        assertThat(roundtrippedHealthAlert).isEqualTo(healthAlert)
    }
}
