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

internal class ToolUpdateTest {

    @Test
    fun ofReplace() {
        val replace =
            ReplaceToolUpdate.builder()
                .addReplace(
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
                .build()

        val toolUpdate = ToolUpdate.ofReplace(replace)

        assertThat(toolUpdate.replace()).contains(replace)
        assertThat(toolUpdate.incremental()).isEmpty
    }

    @Test
    fun ofReplaceRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolUpdate =
            ToolUpdate.ofReplace(
                ReplaceToolUpdate.builder()
                    .addReplace(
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
                    .build()
            )

        val roundtrippedToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolUpdate),
                jacksonTypeRef<ToolUpdate>(),
            )

        assertThat(roundtrippedToolUpdate).isEqualTo(toolUpdate)
    }

    @Test
    fun ofIncremental() {
        val incremental =
            IncrementalToolUpdate.builder()
                .addAdd(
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
                .addRemove(FunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        val toolUpdate = ToolUpdate.ofIncremental(incremental)

        assertThat(toolUpdate.replace()).isEmpty
        assertThat(toolUpdate.incremental()).contains(incremental)
    }

    @Test
    fun ofIncrementalRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolUpdate =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder()
                    .addAdd(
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
                    .addRemove(FunctionToolReference.builder().name("x").namespace("x").build())
                    .build()
            )

        val roundtrippedToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolUpdate),
                jacksonTypeRef<ToolUpdate>(),
            )

        assertThat(roundtrippedToolUpdate).isEqualTo(toolUpdate)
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
        val toolUpdate = jsonMapper().convertValue(testCase.value, jacksonTypeRef<ToolUpdate>())

        val e = assertThrows<OpenAIInvalidDataException> { toolUpdate.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
