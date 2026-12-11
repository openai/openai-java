// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseReturnedInputAudioTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseReturnedInputAudio =
            BetaResponseReturnedInputAudio.builder()
                .audioUrl("https://example.com")
                .fileId("file_id")
                .format(
                    BetaResponseReturnedInputAudio.Format.builder()
                        .type("type")
                        .sampleRate(0L)
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseReturnedInputAudio.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseReturnedInputAudio.audioUrl()).contains("https://example.com")
        assertThat(betaResponseReturnedInputAudio.fileId()).contains("file_id")
        assertThat(betaResponseReturnedInputAudio.format())
            .contains(
                BetaResponseReturnedInputAudio.Format.builder().type("type").sampleRate(0L).build()
            )
        assertThat(betaResponseReturnedInputAudio.promptCacheBreakpoint())
            .contains(
                BetaResponseReturnedInputAudio.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseReturnedInputAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseReturnedInputAudio),
                jacksonTypeRef<BetaResponseReturnedInputAudio>(),
            )

        assertThat(roundtrippedBetaResponseReturnedInputAudio)
            .isEqualTo(betaResponseReturnedInputAudio)
    }
}
