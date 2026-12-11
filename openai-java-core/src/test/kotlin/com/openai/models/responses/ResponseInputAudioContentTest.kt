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

internal class ResponseInputAudioContentTest {

    @Test
    fun ofResponseInputAudioUrl() {
        val responseInputAudioUrl =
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

        val responseInputAudioContent =
            ResponseInputAudioContent.ofResponseInputAudioUrl(responseInputAudioUrl)

        assertThat(responseInputAudioContent.responseInputAudioUrl())
            .contains(responseInputAudioUrl)
        assertThat(responseInputAudioContent.responseInputAudioFile()).isEmpty
    }

    @Test
    fun ofResponseInputAudioUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputAudioContent =
            ResponseInputAudioContent.ofResponseInputAudioUrl(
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

        val roundtrippedResponseInputAudioContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioContent),
                jacksonTypeRef<ResponseInputAudioContent>(),
            )

        assertThat(roundtrippedResponseInputAudioContent).isEqualTo(responseInputAudioContent)
    }

    @Test
    fun ofResponseInputAudioFile() {
        val responseInputAudioFile =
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

        val responseInputAudioContent =
            ResponseInputAudioContent.ofResponseInputAudioFile(responseInputAudioFile)

        assertThat(responseInputAudioContent.responseInputAudioUrl()).isEmpty
        assertThat(responseInputAudioContent.responseInputAudioFile())
            .contains(responseInputAudioFile)
    }

    @Test
    fun ofResponseInputAudioFileRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputAudioContent =
            ResponseInputAudioContent.ofResponseInputAudioFile(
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

        val roundtrippedResponseInputAudioContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioContent),
                jacksonTypeRef<ResponseInputAudioContent>(),
            )

        assertThat(roundtrippedResponseInputAudioContent).isEqualTo(responseInputAudioContent)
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
        val responseInputAudioContent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseInputAudioContent>())

        val e = assertThrows<OpenAIInvalidDataException> { responseInputAudioContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
