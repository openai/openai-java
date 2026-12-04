// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeys

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyRetrieveParamsTest {

    @Test
    fun create() {
        ApiKeyRetrieveParams.builder()
            .projectId("project_id")
            .apiKeyId("api_key_id")
            .includeDisabled(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ApiKeyRetrieveParams.builder().projectId("project_id").apiKeyId("api_key_id").build()

        assertThat(params._pathParam(0)).isEqualTo("project_id")
        assertThat(params._pathParam(1)).isEqualTo("api_key_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ApiKeyRetrieveParams.builder()
                .projectId("project_id")
                .apiKeyId("api_key_id")
                .includeDisabled(true)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("include_disabled", "true").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ApiKeyRetrieveParams.builder().projectId("project_id").apiKeyId("api_key_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
