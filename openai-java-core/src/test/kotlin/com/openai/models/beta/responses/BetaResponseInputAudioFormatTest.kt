// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaResponseInputAudioFormatTest {

    @Test
    fun ofEncodedAudioFormatParam() {
        val encodedAudioFormatParam =
            BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                .type(BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV)
                .build()

        val betaResponseInputAudioFormat =
            BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(encodedAudioFormatParam)

        assertThat(betaResponseInputAudioFormat.encodedAudioFormatParam())
            .contains(encodedAudioFormatParam)
        assertThat(betaResponseInputAudioFormat.audioPcm()).isEmpty
    }

    @Test
    fun ofEncodedAudioFormatParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputAudioFormat =
            BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(
                BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.builder()
                    .type(BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam.Type.AUDIO_WAV)
                    .build()
            )

        val roundtrippedBetaResponseInputAudioFormat =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioFormat),
                jacksonTypeRef<BetaResponseInputAudioFormat>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioFormat).isEqualTo(betaResponseInputAudioFormat)
    }

    @Test
    fun ofAudioPcm() {
        val audioPcm =
            BetaResponseInputAudioFormat.BetaRawAudioFormatParam.builder()
                .sampleRate(8000L)
                .type(BetaResponseInputAudioFormat.BetaRawAudioFormatParam.Type.AUDIO_PCM)
                .build()

        val betaResponseInputAudioFormat = BetaResponseInputAudioFormat.ofAudioPcm(audioPcm)

        assertThat(betaResponseInputAudioFormat.encodedAudioFormatParam()).isEmpty
        assertThat(betaResponseInputAudioFormat.audioPcm()).contains(audioPcm)
    }

    @Test
    fun ofAudioPcmRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputAudioFormat =
            BetaResponseInputAudioFormat.ofAudioPcm(
                BetaResponseInputAudioFormat.BetaRawAudioFormatParam.builder()
                    .sampleRate(8000L)
                    .type(BetaResponseInputAudioFormat.BetaRawAudioFormatParam.Type.AUDIO_PCM)
                    .build()
            )

        val roundtrippedBetaResponseInputAudioFormat =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputAudioFormat),
                jacksonTypeRef<BetaResponseInputAudioFormat>(),
            )

        assertThat(roundtrippedBetaResponseInputAudioFormat).isEqualTo(betaResponseInputAudioFormat)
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
        val betaResponseInputAudioFormat =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaResponseInputAudioFormat>())

        val e = assertThrows<OpenAIInvalidDataException> { betaResponseInputAudioFormat.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
