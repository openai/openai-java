// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NoteCreateParamsTest {

    @Test
    fun create() {
        NoteCreateParams.builder().storeId("store_id").content("content").path("path").build()
    }

    @Test
    fun pathParams() {
        val params =
            NoteCreateParams.builder().storeId("store_id").content("content").path("path").build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            NoteCreateParams.builder().storeId("store_id").content("content").path("path").build()

        val body = params._body()

        assertThat(body.contentOrThrow()).isEqualTo("content")
        assertThat(body.pathOrThrow()).isEqualTo("path")
    }
}
