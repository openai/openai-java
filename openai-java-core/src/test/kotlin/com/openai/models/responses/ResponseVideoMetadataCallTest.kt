// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMetadataCallTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMetadataCall =
            ResponseVideoMetadataCall.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoMetadataCall.Execution.CLIENT)
                .fileId("file_id")
                .videoId("video_id")
                .build()

        assertThat(responseVideoMetadataCall.id()).contains("id")
        assertThat(responseVideoMetadataCall.callId()).contains("call_id")
        assertThat(responseVideoMetadataCall.execution())
            .contains(ResponseVideoMetadataCall.Execution.CLIENT)
        assertThat(responseVideoMetadataCall.fileId()).contains("file_id")
        assertThat(responseVideoMetadataCall.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMetadataCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMetadataCall),
                jacksonTypeRef<ResponseVideoMetadataCall>(),
            )

        assertThat(roundtrippedResponseVideoMetadataCall).isEqualTo(responseVideoMetadataCall)
    }
}
