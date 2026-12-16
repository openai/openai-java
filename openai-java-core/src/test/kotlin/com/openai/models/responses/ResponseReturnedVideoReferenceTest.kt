// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseReturnedVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val responseReturnedVideoReference =
            ResponseReturnedVideoReference.builder()
                .execution(ResponseReturnedVideoReference.Execution.CLIENT)
                .fileId("file_id")
                .promptCacheBreakpoint(
                    ResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .videoId("video_id")
                .build()

        assertThat(responseReturnedVideoReference.execution())
            .contains(ResponseReturnedVideoReference.Execution.CLIENT)
        assertThat(responseReturnedVideoReference.fileId()).contains("file_id")
        assertThat(responseReturnedVideoReference.promptCacheBreakpoint())
            .contains(
                ResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )
        assertThat(responseReturnedVideoReference.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseReturnedVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReturnedVideoReference),
                jacksonTypeRef<ResponseReturnedVideoReference>(),
            )

        assertThat(roundtrippedResponseReturnedVideoReference)
            .isEqualTo(responseReturnedVideoReference)
    }
}
