// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataCallInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadataCallInput =
            ResponseVideoMetadataCallInput.builder()
                .id("vmc_123")
                .callId("x")
                .execution(ResponseVideoMetadataCallInput.Execution.CLIENT)
                .fileId("x")
                .videoId("x")
                .build()

        assertThat(responseVideoMetadataCallInput.id()).contains("vmc_123")
        assertThat(responseVideoMetadataCallInput.callId()).contains("x")
        assertThat(responseVideoMetadataCallInput.execution())
            .contains(ResponseVideoMetadataCallInput.Execution.CLIENT)
        assertThat(responseVideoMetadataCallInput.fileId()).contains("x")
        assertThat(responseVideoMetadataCallInput.videoId()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadataCallInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadataCallInput),
                jacksonTypeRef<ResponseVideoMetadataCallInput>(),
            )

        assertThat(roundtrippedResponseVideoMetadataCallInput)
            .isEqualTo(responseVideoMetadataCallInput)
    }
}
