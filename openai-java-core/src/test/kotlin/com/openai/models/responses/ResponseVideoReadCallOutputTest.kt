// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoReadCallOutputTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoReadCallOutput =
            ResponseVideoReadCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoReadCallOutput.Execution.CLIENT)
                .status(ResponseVideoReadCallOutput.Status.IN_PROGRESS)
                .output(
                    ResponseVideoMedia.builder()
                        .audio(
                            ResponseVideoMedia.Audio.builder()
                                .startSeconds(0.0)
                                .audioUrl("audio_url")
                                .build()
                        )
                        .addFrame(
                            ResponseVideoMedia.Frame.builder()
                                .timestampSeconds(0.0)
                                .imageUrl("image_url")
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseVideoMedia.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(responseVideoReadCallOutput.id()).contains("id")
        assertThat(responseVideoReadCallOutput.callId()).contains("call_id")
        assertThat(responseVideoReadCallOutput.execution())
            .contains(ResponseVideoReadCallOutput.Execution.CLIENT)
        assertThat(responseVideoReadCallOutput.status())
            .contains(ResponseVideoReadCallOutput.Status.IN_PROGRESS)
        assertThat(responseVideoReadCallOutput.output())
            .contains(
                ResponseVideoReadCallOutput.Output.ofResponseVideoMedia(
                    ResponseVideoMedia.builder()
                        .audio(
                            ResponseVideoMedia.Audio.builder()
                                .startSeconds(0.0)
                                .audioUrl("audio_url")
                                .build()
                        )
                        .addFrame(
                            ResponseVideoMedia.Frame.builder()
                                .timestampSeconds(0.0)
                                .imageUrl("image_url")
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseVideoMedia.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoReadCallOutput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoReadCallOutput),
                jacksonTypeRef<ResponseVideoReadCallOutput>(),
            )

        assertThat(roundtrippedResponseVideoReadCallOutput).isEqualTo(responseVideoReadCallOutput)
    }
}
