// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseMediaUserMessageTest {

    @Test
    fun createAndRoundtrip() {
        val responseMediaUserMessage =
            ResponseMediaUserMessage.builder()
                .addContent(
                    ResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                .type(
                                    ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .addContent(
                    ResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            ResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .role(ResponseMediaUserMessage.Role.USER)
                .type(ResponseMediaUserMessage.Type.MESSAGE)
                .build()

        assertThat(responseMediaUserMessage.content().getOrNull())
            .containsExactly(
                ResponseUserInputContent.ofInputAudioFile(
                    ResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                                .type(
                                    ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                ),
                ResponseUserInputContent.ofInputText(
                    ResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            ResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                ),
            )
        assertThat(responseMediaUserMessage.role()).contains(ResponseMediaUserMessage.Role.USER)
        assertThat(responseMediaUserMessage.type()).contains(JsonValue.from("message"))

        val jsonMapper = jsonMapper()

        val roundtrippedResponseMediaUserMessage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseMediaUserMessage),
                jacksonTypeRef<ResponseMediaUserMessage>(),
            )

        assertThat(roundtrippedResponseMediaUserMessage).isEqualTo(responseMediaUserMessage)
    }
}
