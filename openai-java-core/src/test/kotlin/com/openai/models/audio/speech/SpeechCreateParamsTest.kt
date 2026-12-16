// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.audio.speech

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpeechCreateParamsTest {

    @Test
    fun create() {
        SpeechCreateParams.builder()
            .input("input")
            .model(SpeechModel.GPT_4O_MINI_TTS)
            .voice(SpeechCreateParams.Voice.UnionMember1.ALLOY)
            .instructions("instructions")
            .responseFormat(SpeechCreateParams.ResponseFormat.MP3)
            .speed(0.25)
            .streamFormat(SpeechCreateParams.StreamFormat.SSE)
            .build()
    }

    @Test
    fun body() {
        val params =
            SpeechCreateParams.builder()
                .input("input")
                .model(SpeechModel.GPT_4O_MINI_TTS)
                .voice(SpeechCreateParams.Voice.UnionMember1.ALLOY)
                .instructions("instructions")
                .responseFormat(SpeechCreateParams.ResponseFormat.MP3)
                .speed(0.25)
                .streamFormat(SpeechCreateParams.StreamFormat.SSE)
                .build()

        val body = params._body()

        assertThat(body.inputOrThrow()).isEqualTo("input")
        assertThat(body.modelOrThrow()).isEqualTo(SpeechModel.GPT_4O_MINI_TTS)
        assertThat(body.voiceOrThrow())
            .isEqualTo(
                SpeechCreateParams.Voice.ofUnionMember1(SpeechCreateParams.Voice.UnionMember1.ALLOY)
            )
        assertThat(body.instructions()).contains("instructions")
        assertThat(body.responseFormat()).contains(SpeechCreateParams.ResponseFormat.MP3)
        assertThat(body.speed()).contains(0.25)
        assertThat(body.streamFormat()).contains(SpeechCreateParams.StreamFormat.SSE)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SpeechCreateParams.builder()
                .input("input")
                .model(SpeechModel.GPT_4O_MINI_TTS)
                .voice(SpeechCreateParams.Voice.UnionMember1.ALLOY)
                .build()

        val body = params._body()

        assertThat(body.inputOrThrow()).isEqualTo("input")
        assertThat(body.modelOrThrow()).isEqualTo(SpeechModel.GPT_4O_MINI_TTS)
        assertThat(body.voiceOrThrow())
            .isEqualTo(
                SpeechCreateParams.Voice.ofUnionMember1(SpeechCreateParams.Voice.UnionMember1.ALLOY)
            )
    }
}
