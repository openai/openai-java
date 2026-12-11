// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadataCallOutput =
            ResponseVideoMetadataCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoMetadataCallOutput.Execution.CLIENT)
                .output(
                    ResponseVideoMetadata.builder()
                        .durationSeconds(0.0)
                        .hasAudio(true)
                        .height(0L)
                        .width(0L)
                        .sourceFps(0.0)
                        .build()
                )
                .build()

        assertThat(responseVideoMetadataCallOutput.id()).contains("id")
        assertThat(responseVideoMetadataCallOutput.callId()).contains("call_id")
        assertThat(responseVideoMetadataCallOutput.execution())
            .contains(ResponseVideoMetadataCallOutput.Execution.CLIENT)
        assertThat(responseVideoMetadataCallOutput.output())
            .contains(
                ResponseVideoMetadataCallOutput.Output.ofResponseVideoMetadata(
                    ResponseVideoMetadata.builder()
                        .durationSeconds(0.0)
                        .hasAudio(true)
                        .height(0L)
                        .width(0L)
                        .sourceFps(0.0)
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadataCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadataCallOutput),
                jacksonTypeRef<ResponseVideoMetadataCallOutput>(),
            )

        assertThat(roundtrippedResponseVideoMetadataCallOutput)
            .isEqualTo(responseVideoMetadataCallOutput)
    }
}
