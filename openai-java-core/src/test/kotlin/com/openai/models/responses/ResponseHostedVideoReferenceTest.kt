// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseHostedVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val responseHostedVideoReference =
            ResponseHostedVideoReference.builder().fileId("file-123").build()

        assertThat(responseHostedVideoReference.fileId()).contains("file-123")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseHostedVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseHostedVideoReference),
                jacksonTypeRef<ResponseHostedVideoReference>(),
            )

        assertThat(roundtrippedResponseHostedVideoReference).isEqualTo(responseHostedVideoReference)
    }
}
