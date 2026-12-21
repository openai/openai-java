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

internal class ResponseInputVideoReferenceTest {

    @Test
    fun ofClient() {
        val client =
            ResponseClientVideoReference.builder()
                .videoId("x")
                .promptCacheBreakpoint(
                    ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputVideoReference = ResponseInputVideoReference.ofClient(client)

        assertThat(responseInputVideoReference.client()).contains(client)
        assertThat(responseInputVideoReference.server()).isEmpty
    }

    @Test
    fun ofClientRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputVideoReference =
            ResponseInputVideoReference.ofClient(
                ResponseClientVideoReference.builder()
                    .videoId("x")
                    .promptCacheBreakpoint(
                        ResponseClientVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputVideoReference),
                jacksonTypeRef<ResponseInputVideoReference>(),
            )

        assertThat(roundtrippedResponseInputVideoReference).isEqualTo(responseInputVideoReference)
    }

    @Test
    fun ofServer() {
        val server =
            ResponseHostedVideoReference.builder()
                .fileId("file-123")
                .promptCacheBreakpoint(
                    ResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                        .ttl(PromptCacheBreakpointTtl._30M)
                        .build()
                )
                .build()

        val responseInputVideoReference = ResponseInputVideoReference.ofServer(server)

        assertThat(responseInputVideoReference.client()).isEmpty
        assertThat(responseInputVideoReference.server()).contains(server)
    }

    @Test
    fun ofServerRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseInputVideoReference =
            ResponseInputVideoReference.ofServer(
                ResponseHostedVideoReference.builder()
                    .fileId("file-123")
                    .promptCacheBreakpoint(
                        ResponseHostedVideoReference.PromptCacheBreakpoint.builder()
                            .ttl(PromptCacheBreakpointTtl._30M)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseInputVideoReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseInputVideoReference),
                jacksonTypeRef<ResponseInputVideoReference>(),
            )

        assertThat(roundtrippedResponseInputVideoReference).isEqualTo(responseInputVideoReference)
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
        val responseInputVideoReference =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseInputVideoReference>())

        val e = assertThrows<OpenAIInvalidDataException> { responseInputVideoReference.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
