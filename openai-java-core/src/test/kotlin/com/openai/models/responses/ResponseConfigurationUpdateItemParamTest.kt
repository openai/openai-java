// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseConfigurationUpdateItemParamTest {

    @Test
    fun createAndRoundtrip() {
        val responseConfigurationUpdateItemParam =
            ResponseConfigurationUpdateItemParam.builder()
                .id("cnfu_123")
                .reasoning(
                    ResponseConfigurationUpdateItemParam.Reasoning.builder()
                        .effort(ReasoningEffort.NONE)
                        .experimental(
                            ResponseConfigurationUpdateItemParam.Reasoning.Experimental.builder()
                                .persistent(
                                    ResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                        .Persistent
                                        .builder()
                                        .deadline(
                                            ResponseConfigurationUpdateItemParam.Reasoning
                                                .Experimental
                                                .Persistent
                                                .Deadline
                                                ._24H
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .text(
                    ResponseConfigurationUpdateItemParam.Text.builder()
                        .format(ResponseFormatText.builder().build())
                        .build()
                )
                .tools(
                    ReplaceToolUpdate.builder()
                        .addReplace(
                            ToolDefinitionEntry.builder()
                                .definition(
                                    ToolDefinition.Function.builder()
                                        .name("name")
                                        .addAllowedCaller(
                                            ToolDefinition.Function.AllowedCaller.DIRECT
                                        )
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
                .build()

        assertThat(responseConfigurationUpdateItemParam.id()).contains("cnfu_123")
        assertThat(responseConfigurationUpdateItemParam.reasoning())
            .contains(
                ResponseConfigurationUpdateItemParam.Reasoning.builder()
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        ResponseConfigurationUpdateItemParam.Reasoning.Experimental.builder()
                            .persistent(
                                ResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                    .Persistent
                                    .builder()
                                    .deadline(
                                        ResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                            .Persistent
                                            .Deadline
                                            ._24H
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(responseConfigurationUpdateItemParam.text())
            .contains(
                ResponseConfigurationUpdateItemParam.Text.builder()
                    .format(ResponseFormatText.builder().build())
                    .build()
            )
        assertThat(responseConfigurationUpdateItemParam.tools())
            .contains(
                ToolUpdate.ofReplace(
                    ReplaceToolUpdate.builder()
                        .addReplace(
                            ToolDefinitionEntry.builder()
                                .definition(
                                    ToolDefinition.Function.builder()
                                        .name("name")
                                        .addAllowedCaller(
                                            ToolDefinition.Function.AllowedCaller.DIRECT
                                        )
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
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseConfigurationUpdateItemParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseConfigurationUpdateItemParam),
                jacksonTypeRef<ResponseConfigurationUpdateItemParam>(),
            )

        assertThat(roundtrippedResponseConfigurationUpdateItemParam)
            .isEqualTo(responseConfigurationUpdateItemParam)
    }
}
