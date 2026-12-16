// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseClientVideoReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val responseClientVideoReference =
            ResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(responseClientVideoReference.videoId()).contains("x")
        assertThat(responseClientVideoReference.promptCacheBreakpoint())
            .contains(
                ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseClientVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseClientVideoReference),
                jacksonTypeRef<ResponseClientVideoReference>(),
            )

        assertThat(roundtrippedResponseClientVideoReference).isEqualTo(responseClientVideoReference)
    }
}
