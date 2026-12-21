// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NoteDeleteParamsTest {

    @Test
    fun create() {
        NoteDeleteParams.builder()
            .storeId("store_id")
            .noteId("note_id")
            .expectedRevision(0L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            NoteDeleteParams.builder()
                .storeId("store_id")
                .noteId("note_id")
                .expectedRevision(0L)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        assertThat(params._pathParam(1)).isEqualTo("note_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            NoteDeleteParams.builder()
                .storeId("store_id")
                .noteId("note_id")
                .expectedRevision(0L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("expected_revision", "0").build())
    }
}
