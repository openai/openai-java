// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseInputAudioFileTest {

    @Test
    fun createAndRoundtrip() {
        val responseInputAudioFile =
            ResponseInputAudioFile.builder()
                .fileId("x")
                .format(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
                .promptCacheBreakpoint(
                    ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(responseInputAudioFile.fileId()).contains("x")
        assertThat(responseInputAudioFile.format())
            .contains(
                ResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
            )
        assertThat(responseInputAudioFile.promptCacheBreakpoint())
            .contains(
                ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseInputAudioFile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioFile),
                jacksonTypeRef<ResponseInputAudioFile>(),
            )

        assertThat(roundtrippedResponseInputAudioFile).isEqualTo(responseInputAudioFile)
    }
}
