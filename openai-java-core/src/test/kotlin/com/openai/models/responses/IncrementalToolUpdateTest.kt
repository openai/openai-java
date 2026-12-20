// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IncrementalToolUpdateTest {

    @Test
    fun createAndRoundtrip() {
        val incrementalToolUpdate =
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

        assertThat(incrementalToolUpdate.add().getOrNull())
            .containsExactly(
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
            )
        assertThat(incrementalToolUpdate.remove().getOrNull())
            .containsExactly(
                ToolReference.ofFunction(
                    FunctionToolReference.builder().name("x").namespace("x").build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedIncrementalToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(incrementalToolUpdate),
                jacksonTypeRef<IncrementalToolUpdate>(),
            )

        assertThat(roundtrippedIncrementalToolUpdate).isEqualTo(incrementalToolUpdate)
    }
}
