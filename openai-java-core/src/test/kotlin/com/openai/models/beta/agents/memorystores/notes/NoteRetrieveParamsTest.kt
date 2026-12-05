// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NoteRetrieveParamsTest {

    @Test
    fun create() {
        NoteRetrieveParams.builder().storeId("store_id").noteId("note_id").build()
    }

    @Test
    fun pathParams() {
        val params = NoteRetrieveParams.builder().storeId("store_id").noteId("note_id").build()

        assertThat(params._pathParam(0)).isEqualTo("store_id")
        assertThat(params._pathParam(1)).isEqualTo("note_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
