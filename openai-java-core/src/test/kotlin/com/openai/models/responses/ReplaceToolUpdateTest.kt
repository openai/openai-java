// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ReplaceToolUpdateTest {

    @Test
    fun createAndRoundtrip() {
        val replaceToolUpdate =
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

        assertThat(replaceToolUpdate.replace().getOrNull())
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

        val jsonMapper = jsonMapper()

        val roundtrippedReplaceToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(replaceToolUpdate),
                jacksonTypeRef<ReplaceToolUpdate>(),
            )

        assertThat(roundtrippedReplaceToolUpdate).isEqualTo(replaceToolUpdate)
    }
}
