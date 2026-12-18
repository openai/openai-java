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

internal class ToolUpdateEntryTest {

    @Test
    fun ofDefinition() {
        val definition =
            ToolDefinitionEntry.builder()
                .definition(
                    ToolDefinition.Function.builder()
                        .name("name")
                        .addAllowedCaller(ToolDefinition.Function.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            ToolDefinition.Function.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .parameters(JsonValue.from(mapOf<String, Any>()))
                        .strict(true)
                        .build()
                )
                .build()

        val toolUpdateEntry = ToolUpdateEntry.ofDefinition(definition)

        assertThat(toolUpdateEntry.definition()).contains(definition)
        assertThat(toolUpdateEntry.reference()).isEmpty
    }

    @Test
    fun ofDefinitionRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolUpdateEntry =
            ToolUpdateEntry.ofDefinition(
                ToolDefinitionEntry.builder()
                    .definition(
                        ToolDefinition.Function.builder()
                            .name("name")
                            .addAllowedCaller(ToolDefinition.Function.AllowedCaller.DIRECT)
                            .async(true)
                            .deferLoading(true)
                            .description("description")
                            .outputSchema(
                                ToolDefinition.Function.OutputSchema.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .parameters(JsonValue.from(mapOf<String, Any>()))
                            .strict(true)
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolUpdateEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolUpdateEntry),
                jacksonTypeRef<ToolUpdateEntry>(),
            )

        assertThat(roundtrippedToolUpdateEntry).isEqualTo(toolUpdateEntry)
    }

    @Test
    fun ofReference() {
        val reference =
            ToolReferenceEntry.builder()
                .reference(FunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        val toolUpdateEntry = ToolUpdateEntry.ofReference(reference)

        assertThat(toolUpdateEntry.definition()).isEmpty
        assertThat(toolUpdateEntry.reference()).contains(reference)
    }

    @Test
    fun ofReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolUpdateEntry =
            ToolUpdateEntry.ofReference(
                ToolReferenceEntry.builder()
                    .reference(FunctionToolReference.builder().name("x").namespace("x").build())
                    .build()
            )

        val roundtrippedToolUpdateEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolUpdateEntry),
                jacksonTypeRef<ToolUpdateEntry>(),
            )

        assertThat(roundtrippedToolUpdateEntry).isEqualTo(toolUpdateEntry)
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
        val toolUpdateEntry =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ToolUpdateEntry>())

        val e = assertThrows<OpenAIInvalidDataException> { toolUpdateEntry.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
