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

internal class ResponseInputContentTest {

    @Test
    fun ofInputText() {
        val inputText =
            ResponseInputText.builder()
                .text("text")
                .promptCacheBreakpoint(
                    ResponseInputText.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputContent = ResponseInputContent.ofInputText(inputText)

        assertThat(responseInputContent.inputText()).contains(inputText)
        assertThat(responseInputContent.inputImage()).isEmpty
        assertThat(responseInputContent.inputFile()).isEmpty
        assertThat(responseInputContent.returnedInputAudio()).isEmpty
        assertThat(responseInputContent.inputVideoReference()).isEmpty
    }

    @Test
    fun ofInputTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputContent =
            ResponseInputContent.ofInputText(
                ResponseInputText.builder()
                    .text("text")
                    .promptCacheBreakpoint(
                        ResponseInputText.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputContent),
                jacksonTypeRef<ResponseInputContent>(),
            )

        assertThat(roundtrippedResponseInputContent).isEqualTo(responseInputContent)
    }

    @Test
    fun ofInputImage() {
        val inputImage =
            ResponseInputImage.builder()
                .detail(ResponseInputImage.Detail.LOW)
                .fileId("file_id")
                .imageUrl("https://example.com")
                .promptCacheBreakpoint(
                    ResponseInputImage.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputContent = ResponseInputContent.ofInputImage(inputImage)

        assertThat(responseInputContent.inputText()).isEmpty
        assertThat(responseInputContent.inputImage()).contains(inputImage)
        assertThat(responseInputContent.inputFile()).isEmpty
        assertThat(responseInputContent.returnedInputAudio()).isEmpty
        assertThat(responseInputContent.inputVideoReference()).isEmpty
    }

    @Test
    fun ofInputImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputContent =
            ResponseInputContent.ofInputImage(
                ResponseInputImage.builder()
                    .detail(ResponseInputImage.Detail.LOW)
                    .fileId("file_id")
                    .imageUrl("https://example.com")
                    .promptCacheBreakpoint(
                        ResponseInputImage.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputContent),
                jacksonTypeRef<ResponseInputContent>(),
            )

        assertThat(roundtrippedResponseInputContent).isEqualTo(responseInputContent)
    }

    @Test
    fun ofInputFile() {
        val inputFile =
            ResponseInputFile.builder()
                .detail(ResponseInputFile.Detail.AUTO)
                .fileData("file_data")
                .fileId("file_id")
                .fileUrl("https://example.com")
                .filename("filename")
                .promptCacheBreakpoint(
                    ResponseInputFile.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputContent = ResponseInputContent.ofInputFile(inputFile)

        assertThat(responseInputContent.inputText()).isEmpty
        assertThat(responseInputContent.inputImage()).isEmpty
        assertThat(responseInputContent.inputFile()).contains(inputFile)
        assertThat(responseInputContent.returnedInputAudio()).isEmpty
        assertThat(responseInputContent.inputVideoReference()).isEmpty
    }

    @Test
    fun ofInputFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputContent =
            ResponseInputContent.ofInputFile(
                ResponseInputFile.builder()
                    .detail(ResponseInputFile.Detail.AUTO)
                    .fileData("file_data")
                    .fileId("file_id")
                    .fileUrl("https://example.com")
                    .filename("filename")
                    .promptCacheBreakpoint(
                        ResponseInputFile.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputContent),
                jacksonTypeRef<ResponseInputContent>(),
            )

        assertThat(roundtrippedResponseInputContent).isEqualTo(responseInputContent)
    }

    @Test
    fun ofReturnedInputAudio() {
        val returnedInputAudio =
            ResponseReturnedInputAudio.builder()
                .audioUrl("https://example.com")
                .fileId("file_id")
                .format(
                    ResponseReturnedInputAudio.Format.builder().type("type").sampleRate(0L).build()
                )
                .promptCacheBreakpoint(
                    ResponseReturnedInputAudio.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputContent = ResponseInputContent.ofReturnedInputAudio(returnedInputAudio)

        assertThat(responseInputContent.inputText()).isEmpty
        assertThat(responseInputContent.inputImage()).isEmpty
        assertThat(responseInputContent.inputFile()).isEmpty
        assertThat(responseInputContent.returnedInputAudio()).contains(returnedInputAudio)
        assertThat(responseInputContent.inputVideoReference()).isEmpty
    }

    @Test
    fun ofReturnedInputAudioRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputContent =
            ResponseInputContent.ofReturnedInputAudio(
                ResponseReturnedInputAudio.builder()
                    .audioUrl("https://example.com")
                    .fileId("file_id")
                    .format(
                        ResponseReturnedInputAudio.Format.builder()
                            .type("type")
                            .sampleRate(0L)
                            .build()
                    )
                    .promptCacheBreakpoint(
                        ResponseReturnedInputAudio.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputContent),
                jacksonTypeRef<ResponseInputContent>(),
            )

        assertThat(roundtrippedResponseInputContent).isEqualTo(responseInputContent)
    }

    @Test
    fun ofInputVideoReference() {
        val inputVideoReference =
            ResponseReturnedVideoReference.builder()
                .execution(ResponseReturnedVideoReference.Execution.CLIENT)
                .fileId("file_id")
                .promptCacheBreakpoint(
                    ResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .videoId("video_id")
                .build()

        val responseInputContent = ResponseInputContent.ofInputVideoReference(inputVideoReference)

        assertThat(responseInputContent.inputText()).isEmpty
        assertThat(responseInputContent.inputImage()).isEmpty
        assertThat(responseInputContent.inputFile()).isEmpty
        assertThat(responseInputContent.returnedInputAudio()).isEmpty
        assertThat(responseInputContent.inputVideoReference()).contains(inputVideoReference)
    }

    @Test
    fun ofInputVideoReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputContent =
            ResponseInputContent.ofInputVideoReference(
                ResponseReturnedVideoReference.builder()
                    .execution(ResponseReturnedVideoReference.Execution.CLIENT)
                    .fileId("file_id")
                    .promptCacheBreakpoint(
                        ResponseReturnedVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .videoId("video_id")
                    .build()
            )

        val roundtrippedResponseInputContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputContent),
                jacksonTypeRef<ResponseInputContent>(),
            )

        assertThat(roundtrippedResponseInputContent).isEqualTo(responseInputContent)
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
        val responseInputContent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseInputContent>())

        val e = assertThrows<OpenAIInvalidDataException> { responseInputContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
