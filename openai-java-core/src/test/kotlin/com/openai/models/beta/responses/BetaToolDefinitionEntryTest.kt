// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaToolDefinitionEntryTest {

    @Test
    fun createAndRoundtrip() {
        val betaToolDefinitionEntry =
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

        assertThat(betaToolDefinitionEntry.definition())
            .contains(
                BetaToolDefinition.ofFunction(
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
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaToolDefinitionEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinitionEntry),
                jacksonTypeRef<BetaToolDefinitionEntry>(),
            )

        assertThat(roundtrippedBetaToolDefinitionEntry).isEqualTo(betaToolDefinitionEntry)
    }
}
