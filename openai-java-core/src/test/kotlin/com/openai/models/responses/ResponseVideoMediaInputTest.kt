// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoMediaInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoMediaInput =
            ResponseVideoMediaInput.builder()
                .audio(
                    ResponseVideoMediaInput.Audio.builder()
                        .audioUrl("audio_url")
                        .startSeconds(0.0)
                        .build()
                )
                .addFrame(
                    ResponseVideoMediaInput.Frame.builder()
                        .imageUrl("image_url")
                        .timestampSeconds(0.0)
                        .build()
                )
                .promptCacheBreakpoint(
                    ResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        assertThat(responseVideoMediaInput.audio())
            .contains(
                ResponseVideoMediaInput.Audio.builder()
                    .audioUrl("audio_url")
                    .startSeconds(0.0)
                    .build()
            )
        assertThat(responseVideoMediaInput.frames().getOrNull())
            .containsExactly(
                ResponseVideoMediaInput.Frame.builder()
                    .imageUrl("image_url")
                    .timestampSeconds(0.0)
                    .build()
            )
        assertThat(responseVideoMediaInput.promptCacheBreakpoint())
            .contains(
                ResponseVideoMediaInput.PromptCacheBreakpoint.builder()
                    .ttl(PromptCacheBreakpointTtl._30M)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoMediaInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoMediaInput),
                jacksonTypeRef<ResponseVideoMediaInput>(),
            )

        assertThat(roundtrippedResponseVideoMediaInput).isEqualTo(responseVideoMediaInput)
    }
}
