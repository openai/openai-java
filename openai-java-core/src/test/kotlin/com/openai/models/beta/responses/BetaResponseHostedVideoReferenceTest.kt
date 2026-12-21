// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseHostedVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseHostedVideoReference =
            BetaResponseHostedVideoReference.builder()
                .fileId("file-123")
                .promptCacheBreakpoint(
                    BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(betaResponseHostedVideoReference.fileId()).contains("file-123")
        assertThat(betaResponseHostedVideoReference.promptCacheBreakpoint())
            .contains(
                BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseHostedVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseHostedVideoReference),
                jacksonTypeRef<BetaResponseHostedVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseHostedVideoReference)
            .isEqualTo(betaResponseHostedVideoReference)
    }
}
