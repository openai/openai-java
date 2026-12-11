// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClientVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val responseClientVideoReference =
            ResponseClientVideoReference.builder().videoId("x").build()

        assertThat(responseClientVideoReference.videoId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClientVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClientVideoReference),
                jacksonTypeRef<ResponseClientVideoReference>(),
            )

        assertThat(roundtrippedResponseClientVideoReference).isEqualTo(responseClientVideoReference)
    }
}
