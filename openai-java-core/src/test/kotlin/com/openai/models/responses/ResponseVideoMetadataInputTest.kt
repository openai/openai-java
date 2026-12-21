// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadataInput =
            ResponseVideoMetadataInput.builder()
                .durationSeconds(1.0)
                .hasAudio(true)
                .height(1L)
                .width(1L)
                .sourceFps(1.0)
                .build()

        assertThat(responseVideoMetadataInput.durationSeconds()).contains(1.0)
        assertThat(responseVideoMetadataInput.hasAudio()).contains(true)
        assertThat(responseVideoMetadataInput.height()).contains(1L)
        assertThat(responseVideoMetadataInput.width()).contains(1L)
        assertThat(responseVideoMetadataInput.sourceFps()).contains(1.0)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadataInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadataInput),
                jacksonTypeRef<ResponseVideoMetadataInput>(),
            )

        assertThat(roundtrippedResponseVideoMetadataInput).isEqualTo(responseVideoMetadataInput)
    }
}
