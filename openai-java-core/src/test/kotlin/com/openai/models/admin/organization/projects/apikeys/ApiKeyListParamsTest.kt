// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeys

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyListParamsTest {

    @Test
    fun create() {
        ApiKeyListParams.builder()
            .projectId("project_id")
            .after("after")
            .limit(0L)
            .ownerProjectAccess(ApiKeyListParams.OwnerProjectAccess.ACTIVE)
            .status(ApiKeyListParams.Status.ACTIVE)
            .build()
    }

    @Test
    fun pathParams() {
        val params = ApiKeyListParams.builder().projectId("project_id").build()

        assertThat(params._pathParam(0)).isEqualTo("project_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ApiKeyListParams.builder()
                .projectId("project_id")
                .after("after")
                .limit(0L)
                .ownerProjectAccess(ApiKeyListParams.OwnerProjectAccess.ACTIVE)
                .status(ApiKeyListParams.Status.ACTIVE)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("after", "after")
                    .put("limit", "0")
                    .put("owner_project_access", "active")
                    .put("status", "active")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ApiKeyListParams.builder().projectId("project_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
