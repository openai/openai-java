// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseToolAudioTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseToolAudio =
            BetaResponseToolAudio.builder()
                .audioUrl("https://example.com")
                .fileId("file_id")
                .format(BetaResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
                .promptCacheBreakpoint(
                    BetaResponseToolAudio.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseToolAudio.audioUrl()).contains("https://example.com")
        assertThat(betaResponseToolAudio.fileId()).contains("file_id")
        assertThat(betaResponseToolAudio.format())
            .contains(BetaResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
        assertThat(betaResponseToolAudio.promptCacheBreakpoint())
            .contains(
                BetaResponseToolAudio.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseToolAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolAudio),
                jacksonTypeRef<BetaResponseToolAudio>(),
            )

        assertThat(roundtrippedBetaResponseToolAudio).isEqualTo(betaResponseToolAudio)
    }
}
