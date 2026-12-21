// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseReturnedVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseReturnedVideoReference =
            BetaResponseReturnedVideoReference.builder()
                .execution(BetaResponseReturnedVideoReference.Execution.CLIENT)
                .fileId("file_id")
                .promptCacheBreakpoint(
                    BetaResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .videoId("video_id")
                .build()

        assertThat(betaResponseReturnedVideoReference.execution())
            .contains(BetaResponseReturnedVideoReference.Execution.CLIENT)
        assertThat(betaResponseReturnedVideoReference.fileId()).contains("file_id")
        assertThat(betaResponseReturnedVideoReference.promptCacheBreakpoint())
            .contains(
                BetaResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )
        assertThat(betaResponseReturnedVideoReference.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseReturnedVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseReturnedVideoReference),
                jacksonTypeRef<BetaResponseReturnedVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseReturnedVideoReference)
            .isEqualTo(betaResponseReturnedVideoReference)
    }
}
