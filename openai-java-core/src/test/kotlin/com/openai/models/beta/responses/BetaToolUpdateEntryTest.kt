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

internal class BetaToolUpdateEntryTest {

    @Test
    fun ofDefinition() {
        val definition =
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

        val betaToolUpdateEntry = BetaToolUpdateEntry.ofDefinition(definition)

        assertThat(betaToolUpdateEntry.definition()).contains(definition)
        assertThat(betaToolUpdateEntry.reference()).isEmpty
    }

    @Test
    fun ofDefinitionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolUpdateEntry =
            BetaToolUpdateEntry.ofDefinition(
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

        val roundtrippedBetaToolUpdateEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolUpdateEntry),
                jacksonTypeRef<BetaToolUpdateEntry>(),
            )

        assertThat(roundtrippedBetaToolUpdateEntry).isEqualTo(betaToolUpdateEntry)
    }

    @Test
    fun ofReference() {
        val reference =
            BetaToolReferenceEntry.builder()
                .reference(BetaFunctionToolReference.builder().name("x").namespace("x").build())
                .build()

        val betaToolUpdateEntry = BetaToolUpdateEntry.ofReference(reference)

        assertThat(betaToolUpdateEntry.definition()).isEmpty
        assertThat(betaToolUpdateEntry.reference()).contains(reference)
    }

    @Test
    fun ofReferenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolUpdateEntry =
            BetaToolUpdateEntry.ofReference(
                BetaToolReferenceEntry.builder()
                    .reference(BetaFunctionToolReference.builder().name("x").namespace("x").build())
                    .build()
            )

        val roundtrippedBetaToolUpdateEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolUpdateEntry),
                jacksonTypeRef<BetaToolUpdateEntry>(),
            )

        assertThat(roundtrippedBetaToolUpdateEntry).isEqualTo(betaToolUpdateEntry)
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
        val betaToolUpdateEntry =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaToolUpdateEntry>())

        val e = assertThrows<OpenAIInvalidDataException> { betaToolUpdateEntry.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
