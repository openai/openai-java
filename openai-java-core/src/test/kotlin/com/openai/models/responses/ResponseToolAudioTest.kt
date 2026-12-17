// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseToolAudioTest {

    @Test
    fun createAndRoundtrip() {
        val responseToolAudio =
            ResponseToolAudio.builder()
                .audioUrl("https://example.com")
                .fileId("file_id")
                .format(ResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
                .promptCacheBreakpoint(
                    ResponseToolAudio.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(responseToolAudio.audioUrl()).contains("https://example.com")
        assertThat(responseToolAudio.fileId()).contains("file_id")
        assertThat(responseToolAudio.format())
            .contains(ResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
        assertThat(responseToolAudio.promptCacheBreakpoint())
            .contains(
                ResponseToolAudio.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseToolAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseToolAudio),
                jacksonTypeRef<ResponseToolAudio>(),
            )

        assertThat(roundtrippedResponseToolAudio).isEqualTo(responseToolAudio)
    }
}
