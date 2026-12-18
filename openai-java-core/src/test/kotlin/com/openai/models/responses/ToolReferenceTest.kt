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

internal class ToolReferenceTest {

    @Test
    fun ofFunction() {
        val function = FunctionToolReference.builder().name("x").namespace("x").build()

        val toolReference = ToolReference.ofFunction(function)

        assertThat(toolReference.function()).contains(function)
        assertThat(toolReference.custom()).isEmpty
        assertThat(toolReference.namespace()).isEmpty
        assertThat(toolReference.mcp()).isEmpty
        assertThat(toolReference.hosted()).isEmpty
    }

    @Test
    fun ofFunctionRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolReference =
            ToolReference.ofFunction(
                FunctionToolReference.builder().name("x").namespace("x").build()
            )

        val roundtrippedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReference),
                jacksonTypeRef<ToolReference>(),
            )

        assertThat(roundtrippedToolReference).isEqualTo(toolReference)
    }

    @Test
    fun ofCustom() {
        val custom = CustomToolReference.builder().name("x").namespace("x").build()

        val toolReference = ToolReference.ofCustom(custom)

        assertThat(toolReference.function()).isEmpty
        assertThat(toolReference.custom()).contains(custom)
        assertThat(toolReference.namespace()).isEmpty
        assertThat(toolReference.mcp()).isEmpty
        assertThat(toolReference.hosted()).isEmpty
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolReference =
            ToolReference.ofCustom(CustomToolReference.builder().name("x").namespace("x").build())

        val roundtrippedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReference),
                jacksonTypeRef<ToolReference>(),
            )

        assertThat(roundtrippedToolReference).isEqualTo(toolReference)
    }

    @Test
    fun ofNamespace() {
        val namespace = NamespaceToolReference.builder().name("x").build()

        val toolReference = ToolReference.ofNamespace(namespace)

        assertThat(toolReference.function()).isEmpty
        assertThat(toolReference.custom()).isEmpty
        assertThat(toolReference.namespace()).contains(namespace)
        assertThat(toolReference.mcp()).isEmpty
        assertThat(toolReference.hosted()).isEmpty
    }

    @Test
    fun ofNamespaceRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolReference =
            ToolReference.ofNamespace(NamespaceToolReference.builder().name("x").build())

        val roundtrippedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReference),
                jacksonTypeRef<ToolReference>(),
            )

        assertThat(roundtrippedToolReference).isEqualTo(toolReference)
    }

    @Test
    fun ofMcp() {
        val mcp = McpToolReference.builder().serverLabel("server_label").name("x").build()

        val toolReference = ToolReference.ofMcp(mcp)

        assertThat(toolReference.function()).isEmpty
        assertThat(toolReference.custom()).isEmpty
        assertThat(toolReference.namespace()).isEmpty
        assertThat(toolReference.mcp()).contains(mcp)
        assertThat(toolReference.hosted()).isEmpty
    }

    @Test
    fun ofMcpRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolReference =
            ToolReference.ofMcp(
                McpToolReference.builder().serverLabel("server_label").name("x").build()
            )

        val roundtrippedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReference),
                jacksonTypeRef<ToolReference>(),
            )

        assertThat(roundtrippedToolReference).isEqualTo(toolReference)
    }

    @Test
    fun ofHosted() {
        val hosted =
            HostedToolReference.builder().type(HostedToolReference.Type.CODE_INTERPRETER).build()

        val toolReference = ToolReference.ofHosted(hosted)

        assertThat(toolReference.function()).isEmpty
        assertThat(toolReference.custom()).isEmpty
        assertThat(toolReference.namespace()).isEmpty
        assertThat(toolReference.mcp()).isEmpty
        assertThat(toolReference.hosted()).contains(hosted)
    }

    @Test
    fun ofHostedRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolReference =
            ToolReference.ofHosted(
                HostedToolReference.builder()
                    .type(HostedToolReference.Type.CODE_INTERPRETER)
                    .build()
            )

        val roundtrippedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolReference),
                jacksonTypeRef<ToolReference>(),
            )

        assertThat(roundtrippedToolReference).isEqualTo(toolReference)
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
        val toolReference =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ToolReference>())

        val e = assertThrows<OpenAIInvalidDataException> { toolReference.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
