// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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

internal class ResponseUserInputContentTest {

    @Test
    fun ofInputText() {
        val inputText =
            ResponseInputTextContent.builder()
                .text("text")
                .promptCacheBreakpoint(
                    ResponseInputTextContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent = ResponseUserInputContent.ofInputText(inputText)

        assertThat(responseUserInputContent.inputText()).contains(inputText)
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofInputText(
                ResponseInputTextContent.builder()
                    .text("text")
                    .promptCacheBreakpoint(
                        ResponseInputTextContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofInputImage() {
        val inputImage =
            ResponseInputImageContent.builder()
                .detail(ResponseInputImageContent.Detail.LOW)
                .fileId("file-123")
                .imageUrl("https://example.com")
                .promptCacheBreakpoint(
                    ResponseInputImageContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent = ResponseUserInputContent.ofInputImage(inputImage)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).contains(inputImage)
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofInputImage(
                ResponseInputImageContent.builder()
                    .detail(ResponseInputImageContent.Detail.LOW)
                    .fileId("file-123")
                    .imageUrl("https://example.com")
                    .promptCacheBreakpoint(
                        ResponseInputImageContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofInputFile() {
        val inputFile =
            ResponseInputFileContent.builder()
                .detail(ResponseInputFileContent.Detail.AUTO)
                .fileData("file_data")
                .fileId("file-123")
                .fileUrl("https://example.com")
                .filename("filename")
                .promptCacheBreakpoint(
                    ResponseInputFileContent.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent = ResponseUserInputContent.ofInputFile(inputFile)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).contains(inputFile)
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofInputFile(
                ResponseInputFileContent.builder()
                    .detail(ResponseInputFileContent.Detail.AUTO)
                    .fileData("file_data")
                    .fileId("file-123")
                    .fileUrl("https://example.com")
                    .filename("filename")
                    .promptCacheBreakpoint(
                        ResponseInputFileContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofInputAudioUrl() {
        val inputAudioUrl =
            ResponseInputAudioUrl.builder()
                .audioUrl("data:")
                .format(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
                .promptCacheBreakpoint(
                    ResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent = ResponseUserInputContent.ofInputAudioUrl(inputAudioUrl)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).contains(inputAudioUrl)
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputAudioUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofInputAudioUrl(
                ResponseInputAudioUrl.builder()
                    .audioUrl("data:")
                    .format(
                        ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                            .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                            .build()
                    )
                    .promptCacheBreakpoint(
                        ResponseInputAudioUrl.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofInputAudioFile() {
        val inputAudioFile =
            ResponseInputAudioFile.builder()
                .fileId("x")
                .format(
                    ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                        .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                        .build()
                )
                .promptCacheBreakpoint(
                    ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent = ResponseUserInputContent.ofInputAudioFile(inputAudioFile)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).contains(inputAudioFile)
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofInputAudioFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofInputAudioFile(
                ResponseInputAudioFile.builder()
                    .fileId("x")
                    .format(
                        ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                            .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                            .build()
                    )
                    .promptCacheBreakpoint(
                        ResponseInputAudioFile.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofClientVideoReference() {
        val clientVideoReference =
            ResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent =
            ResponseUserInputContent.ofClientVideoReference(clientVideoReference)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).contains(clientVideoReference)
        assertThat(responseUserInputContent.hostedVideoReference()).isEmpty
    }

    @Test
    fun ofClientVideoReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofClientVideoReference(
                ResponseClientVideoReference.builder()
                    .videoId("x")
                    .promptCacheBreakpoint(
                        ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
    }

    @Test
    fun ofHostedVideoReference() {
        val hostedVideoReference =
            ResponseHostedVideoReference.builder()
                .fileId("file-123")
                .promptCacheBreakpoint(
                    ResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseUserInputContent =
            ResponseUserInputContent.ofHostedVideoReference(hostedVideoReference)

        assertThat(responseUserInputContent.inputText()).isEmpty
        assertThat(responseUserInputContent.inputImage()).isEmpty
        assertThat(responseUserInputContent.inputFile()).isEmpty
        assertThat(responseUserInputContent.inputAudioUrl()).isEmpty
        assertThat(responseUserInputContent.inputAudioFile()).isEmpty
        assertThat(responseUserInputContent.clientVideoReference()).isEmpty
        assertThat(responseUserInputContent.hostedVideoReference()).contains(hostedVideoReference)
    }

    @Test
    fun ofHostedVideoReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseUserInputContent =
            ResponseUserInputContent.ofHostedVideoReference(
                ResponseHostedVideoReference.builder()
                    .fileId("file-123")
                    .promptCacheBreakpoint(
                        ResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseUserInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseUserInputContent),
                jacksonTypeRef<ResponseUserInputContent>(),
            )

        assertThat(roundtrippedResponseUserInputContent).isEqualTo(responseUserInputContent)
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
        val responseUserInputContent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseUserInputContent>())

        val e = assertThrows<OpenAIInvalidDataException> { responseUserInputContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
