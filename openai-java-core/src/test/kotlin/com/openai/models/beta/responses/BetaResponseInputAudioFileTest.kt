// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseInputAudioFileTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseInputAudioFile =
            BetaResponseInputAudioFile.builder()
                .fileId("x")
                .format(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseInputAudioFile.fileId()).contains("x")
        assertThat(betaResponseInputAudioFile.format())
            .contains(
                BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
            )
        assertThat(betaResponseInputAudioFile.promptCacheBreakpoint())
            .contains(
                BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseInputAudioFile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioFile),
                jacksonTypeRef<BetaResponseInputAudioFile>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioFile).isEqualTo(betaResponseInputAudioFile)
    }
}
