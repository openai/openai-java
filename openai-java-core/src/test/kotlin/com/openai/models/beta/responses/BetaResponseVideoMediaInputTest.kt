// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMediaInputTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMediaInput =
            BetaResponseVideoMediaInput.builder()
                .audio(
                    BetaResponseVideoMediaInput.Audio.builder()
                        .audioUrl("audio_url")
                        .startSeconds(0.0)
                        .build()
                )
                .addFrame(
                    BetaResponseVideoMediaInput.Frame.builder()
                        .imageUrl("image_url")
                        .timestampSeconds(0.0)
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseVideoMediaInput.audio())
            .contains(
                BetaResponseVideoMediaInput.Audio.builder()
                    .audioUrl("audio_url")
                    .startSeconds(0.0)
                    .build()
            )
        assertThat(betaResponseVideoMediaInput.frames().getOrNull())
            .containsExactly(
                BetaResponseVideoMediaInput.Frame.builder()
                    .imageUrl("image_url")
                    .timestampSeconds(0.0)
                    .build()
            )
        assertThat(betaResponseVideoMediaInput.promptCacheBreakpoint())
            .contains(
                BetaResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMediaInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMediaInput),
                jacksonTypeRef<BetaResponseVideoMediaInput>(),
            )

        assertThat(roundtrippedBetaResponseVideoMediaInput).isEqualTo(betaResponseVideoMediaInput)
    }
}
