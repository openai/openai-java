// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ToolDefinitionEntryTest {

    @Test
    fun createAndRoundtrip() {
        val toolDefinitionEntry =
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

        assertThat(toolDefinitionEntry.definition())
            .contains(
                ToolDefinition.ofFunction(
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
            )

        val jsonMapper = jsonMapper()

        val roundtrippedToolDefinitionEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinitionEntry),
                jacksonTypeRef<ToolDefinitionEntry>(),
            )

        assertThat(roundtrippedToolDefinitionEntry).isEqualTo(toolDefinitionEntry)
    }
}
