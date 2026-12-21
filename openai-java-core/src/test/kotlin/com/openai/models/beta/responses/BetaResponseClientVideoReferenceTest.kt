// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseClientVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseClientVideoReference =
            BetaResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseClientVideoReference.videoId()).contains("x")
        assertThat(betaResponseClientVideoReference.promptCacheBreakpoint())
            .contains(
                BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseClientVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseClientVideoReference),
                jacksonTypeRef<BetaResponseClientVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseClientVideoReference)
            .isEqualTo(betaResponseClientVideoReference)
    }
}
