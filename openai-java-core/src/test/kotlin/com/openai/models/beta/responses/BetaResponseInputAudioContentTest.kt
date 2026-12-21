// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaResponseInputAudioContentTest {

    @Test
    fun ofBetaResponseInputAudioUrl() {
        val betaResponseInputAudioUrl =
            BetaResponseInputAudioUrl.builder()
                .audioUrl("data:")
                .format(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseInputAudioContent =
            BetaResponseInputAudioContent.ofBetaResponseInputAudioUrl(betaResponseInputAudioUrl)

        assertThat(betaResponseInputAudioContent.betaResponseInputAudioUrl())
            .contains(betaResponseInputAudioUrl)
        assertThat(betaResponseInputAudioContent.betaResponseInputAudioFile()).isEmpty
    }

    @Test
    fun ofBetaResponseInputAudioUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputAudioContent =
            BetaResponseInputAudioContent.ofBetaResponseInputAudioUrl(
                BetaResponseInputAudioUrl.builder()
                    .audioUrl("data:")
                    .format(
                        BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                            .type(
                                BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type
                                    .AUDIO_WAV
                            )
                            .build()
                    )
                    .promptCacheBreakpoint(
                        BetaResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseInputAudioContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioContent),
                jacksonTypeRef<BetaResponseInputAudioContent>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioContent)
            .isEqualTo(betaResponseInputAudioContent)
    }

    @Test
    fun ofBetaResponseInputAudioFile() {
        val betaResponseInputAudioFile =
            BetaResponseInputAudioFile.builder()
                .fileId("x")
                .format(
                    BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                        .type(
                            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV
                        )
                        .build()
                )
                .promptCacheBreakpoint(
                    BetaResponseInputAudioFile.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseInputAudioContent =
            BetaResponseInputAudioContent.ofBetaResponseInputAudioFile(betaResponseInputAudioFile)

        assertThat(betaResponseInputAudioContent.betaResponseInputAudioUrl()).isEmpty
        assertThat(betaResponseInputAudioContent.betaResponseInputAudioFile())
            .contains(betaResponseInputAudioFile)
    }

    @Test
    fun ofBetaResponseInputAudioFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputAudioContent =
            BetaResponseInputAudioContent.ofBetaResponseInputAudioFile(
                BetaResponseInputAudioFile.builder()
                    .fileId("x")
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

        val roundtrippedBetaResponseInputAudioContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioContent),
                jacksonTypeRef<BetaResponseInputAudioContent>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioContent)
            .isEqualTo(betaResponseInputAudioContent)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaResponseInputAudioContent =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaResponseInputAudioContent>())

        val e =
            assertThrows<OpenAIInvalidDataException> { betaResponseInputAudioContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
