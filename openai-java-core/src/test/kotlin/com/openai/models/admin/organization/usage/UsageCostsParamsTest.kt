// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.usage

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageCostsParamsTest {

    @Test
    fun create() {
        UsageCostsParams.builder()
            .startTime(1796256000L)
            .addApiKeyId("string")
            .apiSource(UsageCostsParams.ApiSource.AGENTS_API)
            .bucketWidth(UsageCostsParams.BucketWidth._1D)
            .endTime(1796342400L)
            .addGroupBy(UsageCostsParams.GroupBy.PROJECT_ID)
            .limit(0L)
            .addLineItem("string")
            .page("page")
            .addProjectId("string")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            UsageCostsParams.builder()
                .startTime(1796256000L)
                .addApiKeyId("string")
                .apiSource(UsageCostsParams.ApiSource.AGENTS_API)
                .bucketWidth(UsageCostsParams.BucketWidth._1D)
                .endTime(1796342400L)
                .addGroupBy(UsageCostsParams.GroupBy.PROJECT_ID)
                .limit(0L)
                .addLineItem("string")
                .page("page")
                .addProjectId("string")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("start_time", "1796256000")
                    .put("api_key_ids[]", "string")
                    .put("api_source", "agents_api")
                    .put("bucket_width", "1d")
                    .put("end_time", "1796342400")
                    .put("group_by[]", "project_id")
                    .put("limit", "0")
                    .put("line_items[]", "string")
                    .put("page", "page")
                    .put("project_ids[]", "string")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UsageCostsParams.builder().startTime(1796256000L).build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("start_time", "1796256000").build())
    }
}
