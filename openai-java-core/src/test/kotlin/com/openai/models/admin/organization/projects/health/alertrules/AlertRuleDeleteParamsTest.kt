// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleDeleteParamsTest {

    @Test
    fun create() {
        AlertRuleDeleteParams.builder()
            .projectId("x")
            .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
            .expectedVersion(1L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AlertRuleDeleteParams.builder()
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
    fun queryParams() {
        val params =
            AlertRuleDeleteParams.builder()
                .projectId("x")
                .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                .expectedVersion(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("expected_version", "1").build())
    }
}
