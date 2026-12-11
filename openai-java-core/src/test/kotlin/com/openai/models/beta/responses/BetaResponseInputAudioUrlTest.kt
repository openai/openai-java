// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseInputAudioUrlTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseInputAudioUrl =
            BetaResponseInputAudioUrl.builder()
                .audioUrl("data:")
                .format(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseInputAudioUrl.audioUrl()).contains("data:")
        assertThat(betaResponseInputAudioUrl.format())
            .contains(
                BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
            )
        assertThat(betaResponseInputAudioUrl.promptCacheBreakpoint())
            .contains(
                BetaResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseInputAudioUrl =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioUrl),
                jacksonTypeRef<BetaResponseInputAudioUrl>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioUrl).isEqualTo(betaResponseInputAudioUrl)
    }
}
