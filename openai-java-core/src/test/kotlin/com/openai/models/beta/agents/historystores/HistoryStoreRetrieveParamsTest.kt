// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HistoryStoreRetrieveParamsTest {

    @Test
    fun create() {
        HistoryStoreRetrieveParams.builder().storeId("store_id").build()
    }

    @Test
    fun pathParams() {
        val params = HistoryStoreRetrieveParams.builder().storeId("store_id").build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
