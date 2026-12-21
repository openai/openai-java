// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NoteUpdateParamsTest {

    @Test
    fun create() {
        NoteUpdateParams.builder()
            .storeId("store_id")
            .noteId("note_id")
            .content("content")
            .expectedRevision(0L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            NoteUpdateParams.builder()
                .storeId("store_id")
                .noteId("note_id")
                .content("content")
                .expectedRevision(0L)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        assertThat(params._pathParam(1)).isEqualTo("note_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            NoteUpdateParams.builder()
                .storeId("store_id")
                .noteId("note_id")
                .content("content")
                .expectedRevision(0L)
                .build()

        val body = params._body()

        assertThat(body.contentOrThrow()).isEqualTo("content")
        assertThat(body.expectedRevisionOrThrow()).isEqualTo(0L)
    }
}
