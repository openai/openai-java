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

internal class BetaToolReferenceTest {

    @Test
    fun ofFunction() {
        val function = BetaFunctionToolReference.builder().name("x").namespace("x").build()

        val betaToolReference = BetaToolReference.ofFunction(function)

        assertThat(betaToolReference.function()).contains(function)
        assertThat(betaToolReference.custom()).isEmpty
        assertThat(betaToolReference.namespace()).isEmpty
        assertThat(betaToolReference.mcp()).isEmpty
        assertThat(betaToolReference.hostedTool()).isEmpty
    }

    @Test
    fun ofFunctionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolReference =
            BetaToolReference.ofFunction(
                BetaFunctionToolReference.builder().name("x").namespace("x").build()
            )

        val roundtrippedBetaToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReference),
                jacksonTypeRef<BetaToolReference>(),
            )

        assertThat(roundtrippedBetaToolReference).isEqualTo(betaToolReference)
    }

    @Test
    fun ofCustom() {
        val custom = BetaCustomToolReference.builder().name("x").namespace("x").build()

        val betaToolReference = BetaToolReference.ofCustom(custom)

        assertThat(betaToolReference.function()).isEmpty
        assertThat(betaToolReference.custom()).contains(custom)
        assertThat(betaToolReference.namespace()).isEmpty
        assertThat(betaToolReference.mcp()).isEmpty
        assertThat(betaToolReference.hostedTool()).isEmpty
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolReference =
            BetaToolReference.ofCustom(
                BetaCustomToolReference.builder().name("x").namespace("x").build()
            )

        val roundtrippedBetaToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReference),
                jacksonTypeRef<BetaToolReference>(),
            )

        assertThat(roundtrippedBetaToolReference).isEqualTo(betaToolReference)
    }

    @Test
    fun ofNamespace() {
        val namespace = BetaNamespaceToolReference.builder().name("x").build()

        val betaToolReference = BetaToolReference.ofNamespace(namespace)

        assertThat(betaToolReference.function()).isEmpty
        assertThat(betaToolReference.custom()).isEmpty
        assertThat(betaToolReference.namespace()).contains(namespace)
        assertThat(betaToolReference.mcp()).isEmpty
        assertThat(betaToolReference.hostedTool()).isEmpty
    }

    @Test
    fun ofNamespaceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolReference =
            BetaToolReference.ofNamespace(BetaNamespaceToolReference.builder().name("x").build())

        val roundtrippedBetaToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReference),
                jacksonTypeRef<BetaToolReference>(),
            )

        assertThat(roundtrippedBetaToolReference).isEqualTo(betaToolReference)
    }

    @Test
    fun ofMcp() {
        val mcp = BetaMcpToolReference.builder().serverLabel("server_label").name("x").build()

        val betaToolReference = BetaToolReference.ofMcp(mcp)

        assertThat(betaToolReference.function()).isEmpty
        assertThat(betaToolReference.custom()).isEmpty
        assertThat(betaToolReference.namespace()).isEmpty
        assertThat(betaToolReference.mcp()).contains(mcp)
        assertThat(betaToolReference.hostedTool()).isEmpty
    }

    @Test
    fun ofMcpRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolReference =
            BetaToolReference.ofMcp(
                BetaMcpToolReference.builder().serverLabel("server_label").name("x").build()
            )

        val roundtrippedBetaToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReference),
                jacksonTypeRef<BetaToolReference>(),
            )

        assertThat(roundtrippedBetaToolReference).isEqualTo(betaToolReference)
    }

    @Test
    fun ofHostedTool() {
        val hostedTool =
            BetaHostedToolReference.builder()
                .type(BetaHostedToolReference.Type.CODE_INTERPRETER)
                .build()

        val betaToolReference = BetaToolReference.ofHostedTool(hostedTool)

        assertThat(betaToolReference.function()).isEmpty
        assertThat(betaToolReference.custom()).isEmpty
        assertThat(betaToolReference.namespace()).isEmpty
        assertThat(betaToolReference.mcp()).isEmpty
        assertThat(betaToolReference.hostedTool()).contains(hostedTool)
    }

    @Test
    fun ofHostedToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolReference =
            BetaToolReference.ofHostedTool(
                BetaHostedToolReference.builder()
                    .type(BetaHostedToolReference.Type.CODE_INTERPRETER)
                    .build()
            )

        val roundtrippedBetaToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolReference),
                jacksonTypeRef<BetaToolReference>(),
            )

        assertThat(roundtrippedBetaToolReference).isEqualTo(betaToolReference)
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
        val betaToolReference =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaToolReference>())

        val e = assertThrows<OpenAIInvalidDataException> { betaToolReference.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
