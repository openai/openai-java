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

internal class ResponseFunctionCallOutputItemTest {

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

        val responseFunctionCallOutputItem = ResponseFunctionCallOutputItem.ofInputText(inputText)

        assertThat(responseFunctionCallOutputItem.inputText()).contains(inputText)
        assertThat(responseFunctionCallOutputItem.inputImage()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputFile()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputAudio()).isEmpty
    }

    @Test
    fun ofInputTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseFunctionCallOutputItem =
            ResponseFunctionCallOutputItem.ofInputText(
                ResponseInputTextContent.builder()
                    .text("text")
                    .promptCacheBreakpoint(
                        ResponseInputTextContent.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseFunctionCallOutputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseFunctionCallOutputItem),
                jacksonTypeRef<ResponseFunctionCallOutputItem>(),
            )

        assertThat(roundtrippedResponseFunctionCallOutputItem)
            .isEqualTo(responseFunctionCallOutputItem)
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

        val responseFunctionCallOutputItem = ResponseFunctionCallOutputItem.ofInputImage(inputImage)

        assertThat(responseFunctionCallOutputItem.inputText()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputImage()).contains(inputImage)
        assertThat(responseFunctionCallOutputItem.inputFile()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputAudio()).isEmpty
    }

    @Test
    fun ofInputImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseFunctionCallOutputItem =
            ResponseFunctionCallOutputItem.ofInputImage(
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

        val roundtrippedResponseFunctionCallOutputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseFunctionCallOutputItem),
                jacksonTypeRef<ResponseFunctionCallOutputItem>(),
            )

        assertThat(roundtrippedResponseFunctionCallOutputItem)
            .isEqualTo(responseFunctionCallOutputItem)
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

        val responseFunctionCallOutputItem = ResponseFunctionCallOutputItem.ofInputFile(inputFile)

        assertThat(responseFunctionCallOutputItem.inputText()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputImage()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputFile()).contains(inputFile)
        assertThat(responseFunctionCallOutputItem.inputAudio()).isEmpty
    }

    @Test
    fun ofInputFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseFunctionCallOutputItem =
            ResponseFunctionCallOutputItem.ofInputFile(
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

        val roundtrippedResponseFunctionCallOutputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseFunctionCallOutputItem),
                jacksonTypeRef<ResponseFunctionCallOutputItem>(),
            )

        assertThat(roundtrippedResponseFunctionCallOutputItem)
            .isEqualTo(responseFunctionCallOutputItem)
    }

    @Test
    fun ofInputAudio() {
        val inputAudio =
            ResponseToolAudio.builder()
                .audioUrl("https://example.com")
                .fileId("file_id")
                .format(ResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
                .promptCacheBreakpoint(
                    ResponseToolAudio.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseFunctionCallOutputItem = ResponseFunctionCallOutputItem.ofInputAudio(inputAudio)

        assertThat(responseFunctionCallOutputItem.inputText()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputImage()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputFile()).isEmpty
        assertThat(responseFunctionCallOutputItem.inputAudio()).contains(inputAudio)
    }

    @Test
    fun ofInputAudioRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseFunctionCallOutputItem =
            ResponseFunctionCallOutputItem.ofInputAudio(
                ResponseToolAudio.builder()
                    .audioUrl("https://example.com")
                    .fileId("file_id")
                    .format(ResponseToolAudio.Format.builder().type("type").sampleRate(0L).build())
                    .promptCacheBreakpoint(
                        ResponseToolAudio.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseFunctionCallOutputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseFunctionCallOutputItem),
                jacksonTypeRef<ResponseFunctionCallOutputItem>(),
            )

        assertThat(roundtrippedResponseFunctionCallOutputItem)
            .isEqualTo(responseFunctionCallOutputItem)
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
        val responseFunctionCallOutputItem =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<ResponseFunctionCallOutputItem>())

        val e =
            assertThrows<OpenAIInvalidDataException> { responseFunctionCallOutputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
