// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ResponseInputAudioFormatTest {

    @Test
    fun ofEncodedAudioFormatParam() {
        val encodedAudioFormatParam =
            ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                .build()

        val responseInputAudioFormat =
            ResponseInputAudioFormat.ofEncodedAudioFormatParam(encodedAudioFormatParam)

        assertThat(responseInputAudioFormat.encodedAudioFormatParam())
            .contains(encodedAudioFormatParam)
        assertThat(responseInputAudioFormat.audioPcm()).isEmpty
    }

    @Test
    fun ofEncodedAudioFormatParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputAudioFormat =
            ResponseInputAudioFormat.ofEncodedAudioFormatParam(
                ResponseInputAudioFormat.EncodedAudioFormatParam.builder()
                    .type(ResponseInputAudioFormat.EncodedAudioFormatParam.Type.AUDIO_WAV)
                    .build()
            )

        val roundtrippedResponseInputAudioFormat =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioFormat),
                jacksonTypeRef<ResponseInputAudioFormat>(),
            )

        assertThat(roundtrippedResponseInputAudioFormat).isEqualTo(responseInputAudioFormat)
    }

    @Test
    fun ofAudioPcm() {
        val audioPcm =
            ResponseInputAudioFormat.RawAudioFormatParam.builder()
                .sampleRate(8000L)
                .type(ResponseInputAudioFormat.RawAudioFormatParam.Type.AUDIO_PCM)
                .build()

        val responseInputAudioFormat = ResponseInputAudioFormat.ofAudioPcm(audioPcm)

        assertThat(responseInputAudioFormat.encodedAudioFormatParam()).isEmpty
        assertThat(responseInputAudioFormat.audioPcm()).contains(audioPcm)
    }

    @Test
    fun ofAudioPcmRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputAudioFormat =
            ResponseInputAudioFormat.ofAudioPcm(
                ResponseInputAudioFormat.RawAudioFormatParam.builder()
                    .sampleRate(8000L)
                    .type(ResponseInputAudioFormat.RawAudioFormatParam.Type.AUDIO_PCM)
                    .build()
            )

        val roundtrippedResponseInputAudioFormat =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputAudioFormat),
                jacksonTypeRef<ResponseInputAudioFormat>(),
            )

        assertThat(roundtrippedResponseInputAudioFormat).isEqualTo(responseInputAudioFormat)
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
        val responseInputAudioFormat =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseInputAudioFormat>())

        val e = assertThrows<OpenAIInvalidDataException> { responseInputAudioFormat.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
