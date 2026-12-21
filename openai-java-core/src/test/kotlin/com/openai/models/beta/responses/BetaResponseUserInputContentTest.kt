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

internal class BetaResponseUserInputContentTest {

    @Test
    fun ofInputText() {
        val inputText =
            BetaResponseInputTextContent.builder()
                .text("text")
                .promptCacheBreakpoint(
                    BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseUserInputContent = BetaResponseUserInputContent.ofInputText(inputText)

        assertThat(betaResponseUserInputContent.inputText()).contains(inputText)
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputText(
                BetaResponseInputTextContent.builder()
                    .text("text")
                    .promptCacheBreakpoint(
                        BetaResponseInputTextContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofInputImage() {
        val inputImage =
            BetaResponseInputImageContent.builder()
                .detail(BetaResponseInputImageContent.Detail.LOW)
                .fileId("file-123")
                .imageUrl("https://example.com")
                .promptCacheBreakpoint(
                    BetaResponseInputImageContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseUserInputContent = BetaResponseUserInputContent.ofInputImage(inputImage)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).contains(inputImage)
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputImage(
                BetaResponseInputImageContent.builder()
                    .detail(BetaResponseInputImageContent.Detail.LOW)
                    .fileId("file-123")
                    .imageUrl("https://example.com")
                    .promptCacheBreakpoint(
                        BetaResponseInputImageContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofInputFile() {
        val inputFile =
            BetaResponseInputFileContent.builder()
                .detail(BetaResponseInputFileContent.Detail.AUTO)
                .fileData("file_data")
                .fileId("file-123")
                .fileUrl("https://example.com")
                .filename("filename")
                .promptCacheBreakpoint(
                    BetaResponseInputFileContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseUserInputContent = BetaResponseUserInputContent.ofInputFile(inputFile)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).contains(inputFile)
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputFile(
                BetaResponseInputFileContent.builder()
                    .detail(BetaResponseInputFileContent.Detail.AUTO)
                    .fileData("file_data")
                    .fileId("file-123")
                    .fileUrl("https://example.com")
                    .filename("filename")
                    .promptCacheBreakpoint(
                        BetaResponseInputFileContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofInputAudioUrl() {
        val inputAudioUrl =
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

        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputAudioUrl(inputAudioUrl)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).contains(inputAudioUrl)
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputAudioUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputAudioUrl(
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

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofInputAudioFile() {
        val inputAudioFile =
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

        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputAudioFile(inputAudioFile)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).contains(inputAudioFile)
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputAudioFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofInputAudioFile(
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

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofClientVideoReference() {
        val clientVideoReference =
            BetaResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofClientVideoReference(clientVideoReference)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference())
            .contains(clientVideoReference)
        assertThat(betaResponseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofClientVideoReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofClientVideoReference(
                BetaResponseClientVideoReference.builder()
                    .videoId("x")
                    .promptCacheBreakpoint(
                        BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
    }

    @Test
    fun ofHostedVideoReference() {
        val hostedVideoReference =
            BetaResponseHostedVideoReference.builder()
                .fileId("file-123")
                .promptCacheBreakpoint(
                    BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofHostedVideoReference(hostedVideoReference)

        assertThat(betaResponseUserInputContent.inputText()).isEmpty
        assertThat(betaResponseUserInputContent.inputImage()).isEmpty
        assertThat(betaResponseUserInputContent.inputFile()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(betaResponseUserInputContent.inputAudioFile()).isEmpty
        assertThat(betaResponseUserInputContent.clientVideoReference()).isEmpty
        assertThat(betaResponseUserInputContent.hostedVideoReference())
            .contains(hostedVideoReference)
    }

    @Test
    fun ofHostedVideoReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseUserInputContent =
            BetaResponseUserInputContent.ofHostedVideoReference(
                BetaResponseHostedVideoReference.builder()
                    .fileId("file-123")
                    .promptCacheBreakpoint(
                        BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseUserInputContent),
                jacksonTypeRef<BetaResponseUserInputContent>(),
            )

        assertThat(roundtrippedBetaResponseUserInputContent).isEqualTo(betaResponseUserInputContent)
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
        val betaResponseUserInputContent =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaResponseUserInputContent>())

        val e = assertThrows<OpenAIInvalidDataException> { betaResponseUserInputContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
