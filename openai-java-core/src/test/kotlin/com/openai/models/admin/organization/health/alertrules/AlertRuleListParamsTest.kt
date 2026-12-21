// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alertrules

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AlertRuleListParamsTest {

    @Test
    fun create() {
        AlertRuleListParams.builder()
            .enabled(true)
            .limit(1L)
            .page("page")
            .type(AlertRuleListParams.Type.ERROR_RATE)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AlertRuleListParams.builder()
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
        val params = AlertRuleListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
