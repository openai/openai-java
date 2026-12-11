// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadata =
            ResponseVideoMetadata.builder()
                .durationSeconds(0.0)
                .hasAudio(true)
                .height(0L)
                .width(0L)
                .sourceFps(0.0)
                .build()

        assertThat(responseVideoMetadata.durationSeconds()).contains(0.0)
        assertThat(responseVideoMetadata.hasAudio()).contains(true)
        assertThat(responseVideoMetadata.height()).contains(0L)
        assertThat(responseVideoMetadata.width()).contains(0L)
        assertThat(responseVideoMetadata.sourceFps()).contains(0.0)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadata =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadata),
                jacksonTypeRef<ResponseVideoMetadata>(),
            )

        assertThat(roundtrippedResponseVideoMetadata).isEqualTo(responseVideoMetadata)
    }
}
