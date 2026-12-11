// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.models.PromptCacheBreakpointTtl
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseMediaUserMessageTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseMediaUserMessage =
            BetaResponseMediaUserMessage.builder()
                .addContent(
                    BetaResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                                .type(
                                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                        .AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .addContent(
                    BetaResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .role(BetaResponseMediaUserMessage.Role.USER)
                .type(BetaResponseMediaUserMessage.Type.MESSAGE)
                .build()

        assertThat(betaResponseMediaUserMessage.content().getOrNull())
            .containsExactly(
                BetaResponseUserInputContent.ofInputAudioFile(
                    BetaResponseInputAudioFile.builder()
                        .fileId("file-audio-example")
                        .format(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                                .type(
                                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                        .AUDIO_WAV
                                )
                                .build()
                        )
                        .promptCacheBreakpoint(
                            BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                ),
                BetaResponseUserInputContent.ofInputText(
                    BetaResponseInputTextContent.builder()
                        .text("Summarize this recording.")
                        .promptCacheBreakpoint(
                            BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                ),
            )
        assertThat(betaResponseMediaUserMessage.role())
            .contains(BetaResponseMediaUserMessage.Role.USER)
        assertThat(betaResponseMediaUserMessage.type()).contains(JsonValue.from("message"))

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseMediaUserMessage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseMediaUserMessage),
                jacksonTypeRef<BetaResponseMediaUserMessage>(),
            )

        assertThat(roundtrippedBetaResponseMediaUserMessage).isEqualTo(betaResponseMediaUserMessage)
    }
}
