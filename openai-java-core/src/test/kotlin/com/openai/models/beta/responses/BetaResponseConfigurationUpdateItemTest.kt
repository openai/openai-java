// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseConfigurationUpdateItemTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseConfigurationUpdateItem =
            BetaResponseConfigurationUpdateItem.builder()
                .id("cnfu_123")
                .agent(
                    BetaResponseConfigurationUpdateItem.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .reasoning(
                    BetaResponseConfigurationUpdateItem.Reasoning.builder()
                        .effort(BetaResponseConfigurationUpdateItem.Reasoning.Effort.NONE)
                        .experimental(
                            BetaResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                                .persistent(
                                    BetaResponseConfigurationUpdateItem.Reasoning.Experimental
                                        .Persistent
                                        .builder()
                                        .deadline(
                                            BetaResponseConfigurationUpdateItem.Reasoning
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
                .text(BetaResponseConfigurationUpdateItem.Text.builder().formatText().build())
                .tools(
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
                .build()

        assertThat(betaResponseConfigurationUpdateItem.id()).contains("cnfu_123")
        assertThat(betaResponseConfigurationUpdateItem.agent())
            .contains(
                BetaResponseConfigurationUpdateItem.Agent.builder().agentName("agent_name").build()
            )
        assertThat(betaResponseConfigurationUpdateItem.reasoning())
            .contains(
                BetaResponseConfigurationUpdateItem.Reasoning.builder()
                    .effort(BetaResponseConfigurationUpdateItem.Reasoning.Effort.NONE)
                    .experimental(
                        BetaResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                            .persistent(
                                BetaResponseConfigurationUpdateItem.Reasoning.Experimental
                                    .Persistent
                                    .builder()
                                    .deadline(
                                        BetaResponseConfigurationUpdateItem.Reasoning.Experimental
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
        assertThat(betaResponseConfigurationUpdateItem.text())
            .contains(BetaResponseConfigurationUpdateItem.Text.builder().formatText().build())
        assertThat(betaResponseConfigurationUpdateItem.tools())
            .contains(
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
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseConfigurationUpdateItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseConfigurationUpdateItem),
                jacksonTypeRef<BetaResponseConfigurationUpdateItem>(),
            )

        assertThat(roundtrippedBetaResponseConfigurationUpdateItem)
            .isEqualTo(betaResponseConfigurationUpdateItem)
    }
}
