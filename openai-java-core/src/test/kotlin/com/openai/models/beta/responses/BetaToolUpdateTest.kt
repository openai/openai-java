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

internal class BetaToolUpdateTest {

    @Test
    fun ofReplaceTool() {
        val replaceTool =
            BetaReplaceToolUpdate.builder()
                .addReplace(
                    BetaToolDefinitionEntry.builder()
                        .definition(
                            BetaToolDefinition.Function.builder()
                                .name("name")
                                .addAllowedCaller(BetaToolDefinition.Function.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    BetaToolDefinition.Function.OutputSchema.builder()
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

        val betaToolUpdate = BetaToolUpdate.ofReplaceTool(replaceTool)

        assertThat(betaToolUpdate.replaceTool()).contains(replaceTool)
        assertThat(betaToolUpdate.incrementalTool()).isEmpty
    }

    @Test
    fun ofReplaceToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolUpdate =
            BetaToolUpdate.ofReplaceTool(
                BetaReplaceToolUpdate.builder()
                    .addReplace(
                        BetaToolDefinitionEntry.builder()
                            .definition(
                                BetaToolDefinition.Function.builder()
                                    .name("name")
                                    .addAllowedCaller(
                                        BetaToolDefinition.Function.AllowedCaller.DIRECT
                                    )
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        BetaToolDefinition.Function.OutputSchema.builder()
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

        val roundtrippedBetaToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolUpdate),
                jacksonTypeRef<BetaToolUpdate>(),
            )

        assertThat(roundtrippedBetaToolUpdate).isEqualTo(betaToolUpdate)
    }

    @Test
    fun ofIncrementalTool() {
        val incrementalTool =
            BetaIncrementalToolUpdate.builder()
                .addAdd(
                    BetaToolDefinitionEntry.builder()
                        .definition(
                            BetaToolDefinition.Function.builder()
                                .name("name")
                                .addAllowedCaller(BetaToolDefinition.Function.AllowedCaller.DIRECT)
                                .async(true)
                                .deferLoading(true)
                                .description("description")
                                .outputSchema(
                                    BetaToolDefinition.Function.OutputSchema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .parameters(JsonValue.from(mapOf<String, Any>()))
                                .strict(true)
                                .build()
                        )
                        .build()
                )
                .addRemove(BetaFunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        val betaToolUpdate = BetaToolUpdate.ofIncrementalTool(incrementalTool)

        assertThat(betaToolUpdate.replaceTool()).isEmpty
        assertThat(betaToolUpdate.incrementalTool()).contains(incrementalTool)
    }

    @Test
    fun ofIncrementalToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolUpdate =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder()
                    .addAdd(
                        BetaToolDefinitionEntry.builder()
                            .definition(
                                BetaToolDefinition.Function.builder()
                                    .name("name")
                                    .addAllowedCaller(
                                        BetaToolDefinition.Function.AllowedCaller.DIRECT
                                    )
                                    .async(true)
                                    .deferLoading(true)
                                    .description("description")
                                    .outputSchema(
                                        BetaToolDefinition.Function.OutputSchema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .parameters(JsonValue.from(mapOf<String, Any>()))
                                    .strict(true)
                                    .build()
                            )
                            .build()
                    )
                    .addRemove(BetaFunctionToolReference.builder().name("x").namespace("x").build())
                    .build()
            )

        val roundtrippedBetaToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolUpdate),
                jacksonTypeRef<BetaToolUpdate>(),
            )

        assertThat(roundtrippedBetaToolUpdate).isEqualTo(betaToolUpdate)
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
        val betaToolUpdate =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaToolUpdate>())

        val e = assertThrows<OpenAIInvalidDataException> { betaToolUpdate.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
