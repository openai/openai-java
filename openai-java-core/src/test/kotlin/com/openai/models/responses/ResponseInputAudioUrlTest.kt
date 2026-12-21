// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseInputAudioUrlTest {

    @Test
    fun createAndRoundtrip() {
        val responseInputAudioUrl =
            ResponseInputAudioUrl.builder()
                .audioUrl("data:")
                .format(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
                .promptCacheBreakpoint(
                    ResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(responseInputAudioUrl.audioUrl()).contains("data:")
        assertThat(responseInputAudioUrl.format())
            .contains(
                ResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
            )
        assertThat(responseInputAudioUrl.promptCacheBreakpoint())
            .contains(
                ResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseInputAudioUrl =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioUrl),
                jacksonTypeRef<ResponseInputAudioUrl>(),
            )

        assertThat(roundtrippedResponseInputAudioUrl).isEqualTo(responseInputAudioUrl)
    }
}
