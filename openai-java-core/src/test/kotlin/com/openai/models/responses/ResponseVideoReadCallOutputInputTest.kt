// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoReadCallOutputInputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoReadCallOutputInput =
            ResponseVideoReadCallOutputInput.builder()
                .callId("x")
                .execution(ResponseVideoReadCallOutputInput.Execution.CLIENT)
                .output(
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
                )
                .id("vrco_123")
                .build()

        assertThat(responseVideoReadCallOutputInput.callId()).contains("x")
        assertThat(responseVideoReadCallOutputInput.execution())
            .contains(ResponseVideoReadCallOutputInput.Execution.CLIENT)
        assertThat(responseVideoReadCallOutputInput.output())
            .contains(
                ResponseVideoReadCallOutputInput.Output.ofResponseVideoMediaInput(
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
                )
            )
        assertThat(responseVideoReadCallOutputInput.id()).contains("vrco_123")

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoReadCallOutputInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoReadCallOutputInput),
                jacksonTypeRef<ResponseVideoReadCallOutputInput>(),
            )

        assertThat(roundtrippedResponseVideoReadCallOutputInput)
            .isEqualTo(responseVideoReadCallOutputInput)
    }
}
