// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleListParamsTest {

    @Test
    fun create() {
        AlertRuleListParams.builder()
            .projectId("x")
            .enabled(true)
            .limit(1L)
            .page("page")
            .type(AlertRuleListParams.Type.ERROR_RATE)
            .build()
    }

    @Test
    fun pathParams() {
        val params = AlertRuleListParams.builder().projectId("x").build()

        assertThat(params._pathParam(0)).isEqualTo("x")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            AlertRuleListParams.builder()
                .projectId("x")
                .enabled(true)
                .limit(1L)
                .page("page")
                .type(AlertRuleListParams.Type.ERROR_RATE)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("enabled", "true")
                    .put("limit", "1")
                    .put("page", "page")
                    .put("type", "error_rate")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = AlertRuleListParams.builder().projectId("x").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
