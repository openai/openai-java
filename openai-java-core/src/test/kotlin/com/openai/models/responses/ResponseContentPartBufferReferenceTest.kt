// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseContentPartBufferReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val responseContentPartBufferReference =
            ResponseContentPartBufferReference.builder().bufferId("x").build()

        assertThat(responseContentPartBufferReference.bufferId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseContentPartBufferReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseContentPartBufferReference),
                jacksonTypeRef<ResponseContentPartBufferReference>(),
            )

        assertThat(roundtrippedResponseContentPartBufferReference)
            .isEqualTo(responseContentPartBufferReference)
    }
}
