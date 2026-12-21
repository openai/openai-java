// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleRetrieveParamsTest {

    @Test
    fun create() {
        AlertRuleRetrieveParams.builder()
            .projectId("x")
            .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AlertRuleRetrieveParams.builder()
                .projectId("x")
                .alertRuleId("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("x")
        assertThat(params._pathParam(1)).isEqualTo("alertrule_ecc2efdd09bd231a9ad9bd2aada37aa7")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
