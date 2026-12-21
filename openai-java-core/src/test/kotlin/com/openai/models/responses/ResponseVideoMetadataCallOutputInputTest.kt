// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataCallOutputInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadataCallOutputInput =
            ResponseVideoMetadataCallOutputInput.builder()
                .callId("x")
                .output(
                    ResponseVideoMetadataInput.builder()
                        .durationSeconds(1.0)
                        .hasAudio(true)
                        .height(1L)
                        .width(1L)
                        .sourceFps(1.0)
                        .build()
                )
                .id("vmco_123")
                .execution(ResponseVideoMetadataCallOutputInput.Execution.CLIENT)
                .build()

        assertThat(responseVideoMetadataCallOutputInput.callId()).contains("x")
        assertThat(responseVideoMetadataCallOutputInput.output())
            .contains(
                ResponseVideoMetadataCallOutputInput.Output.ofResponseVideoMetadataInput(
                    ResponseVideoMetadataInput.builder()
                        .durationSeconds(1.0)
                        .hasAudio(true)
                        .height(1L)
                        .width(1L)
                        .sourceFps(1.0)
                        .build()
                )
            )
        assertThat(responseVideoMetadataCallOutputInput.id()).contains("vmco_123")
        assertThat(responseVideoMetadataCallOutputInput.execution())
            .contains(ResponseVideoMetadataCallOutputInput.Execution.CLIENT)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadataCallOutputInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadataCallOutputInput),
                jacksonTypeRef<ResponseVideoMetadataCallOutputInput>(),
            )

        assertThat(roundtrippedResponseVideoMetadataCallOutputInput)
            .isEqualTo(responseVideoMetadataCallOutputInput)
    }
}
