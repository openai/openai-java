// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores.sessions

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionListParamsTest {

    @Test
    fun create() {
        SessionListParams.builder().storeId("store_id").limit(1L).page("page").build()
    }

    @Test
    fun pathParams() {
        val params = SessionListParams.builder().storeId("store_id").build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params = SessionListParams.builder().storeId("store_id").limit(1L).page("page").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("limit", "1").put("page", "page").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SessionListParams.builder().storeId("store_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
