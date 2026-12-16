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

internal class BetaResponseInputVideoReferenceTest {

    @Test
    fun ofClient() {
        val client =
            BetaResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseInputVideoReference = BetaResponseInputVideoReference.ofClient(client)

        assertThat(betaResponseInputVideoReference.client()).contains(client)
        assertThat(betaResponseInputVideoReference.server()).isEmpty
    }

    @Test
    fun ofClientRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputVideoReference =
            BetaResponseInputVideoReference.ofClient(
                BetaResponseClientVideoReference.builder()
                    .videoId("x")
                    .promptCacheBreakpoint(
                        BetaResponseClientVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseInputVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputVideoReference),
                jacksonTypeRef<BetaResponseInputVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseInputVideoReference)
            .isEqualTo(betaResponseInputVideoReference)
    }

    @Test
    fun ofServer() {
        val server =
            BetaResponseHostedVideoReference.builder()
                .fileId("file-123")
                .promptCacheBreakpoint(
                    BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val betaResponseInputVideoReference = BetaResponseInputVideoReference.ofServer(server)

        assertThat(betaResponseInputVideoReference.client()).isEmpty
        assertThat(betaResponseInputVideoReference.server()).contains(server)
    }

    @Test
    fun ofServerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseInputVideoReference =
            BetaResponseInputVideoReference.ofServer(
                BetaResponseHostedVideoReference.builder()
                    .fileId("file-123")
                    .promptCacheBreakpoint(
                        BetaResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseInputVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseInputVideoReference),
                jacksonTypeRef<BetaResponseInputVideoReference>(),
            )

        assertThat(roundtrippedBetaResponseInputVideoReference)
            .isEqualTo(betaResponseInputVideoReference)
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
        val betaResponseInputVideoReference =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaResponseInputVideoReference>())

        val e =
            assertThrows<OpenAIInvalidDataException> { betaResponseInputVideoReference.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
