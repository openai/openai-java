// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.openai.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HistoryStoreUpdateParamsTest {

    @Test
    fun create() {
        HistoryStoreUpdateParams.builder()
            .storeId("store_id")
            .metadata(
                HistoryStoreUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .name("name")
            .build()
    }

    @Test
    fun pathParams() {
        val params = HistoryStoreUpdateParams.builder().storeId("store_id").build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            HistoryStoreUpdateParams.builder()
                .storeId("store_id")
                .metadata(
                    HistoryStoreUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("name")
                .build()

        val body = params._body()

        assertThat(body.metadata())
            .contains(
                HistoryStoreUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.name()).contains("name")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = HistoryStoreUpdateParams.builder().storeId("store_id").build()

        val body = params._body()
    }
}
