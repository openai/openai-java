// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseConfigurationUpdateItemParamTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseConfigurationUpdateItemParam =
            BetaResponseConfigurationUpdateItemParam.builder()
                .id("cnfu_123")
                .agent(
                    BetaResponseConfigurationUpdateItemParam.Agent.builder()
                        .agentName("agent_name")
                        .build()
                )
                .reasoning(
                    BetaResponseConfigurationUpdateItemParam.Reasoning.builder()
                        .effort(BetaResponseConfigurationUpdateItemParam.Reasoning.Effort.NONE)
                        .experimental(
                            BetaResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                .builder()
                                .persistent(
                                    BetaResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                        .Persistent
                                        .builder()
                                        .deadline(
                                            BetaResponseConfigurationUpdateItemParam.Reasoning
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
                .text(BetaResponseConfigurationUpdateItemParam.Text.builder().formatText().build())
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

        assertThat(betaResponseConfigurationUpdateItemParam.id()).contains("cnfu_123")
        assertThat(betaResponseConfigurationUpdateItemParam.agent())
            .contains(
                BetaResponseConfigurationUpdateItemParam.Agent.builder()
                    .agentName("agent_name")
                    .build()
            )
        assertThat(betaResponseConfigurationUpdateItemParam.reasoning())
            .contains(
                BetaResponseConfigurationUpdateItemParam.Reasoning.builder()
                    .effort(BetaResponseConfigurationUpdateItemParam.Reasoning.Effort.NONE)
                    .experimental(
                        BetaResponseConfigurationUpdateItemParam.Reasoning.Experimental.builder()
                            .persistent(
                                BetaResponseConfigurationUpdateItemParam.Reasoning.Experimental
                                    .Persistent
                                    .builder()
                                    .deadline(
                                        BetaResponseConfigurationUpdateItemParam.Reasoning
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
        assertThat(betaResponseConfigurationUpdateItemParam.text())
            .contains(BetaResponseConfigurationUpdateItemParam.Text.builder().formatText().build())
        assertThat(betaResponseConfigurationUpdateItemParam.tools())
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

        val roundtrippedBetaResponseConfigurationUpdateItemParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseConfigurationUpdateItemParam),
                jacksonTypeRef<BetaResponseConfigurationUpdateItemParam>(),
            )

        assertThat(roundtrippedBetaResponseConfigurationUpdateItemParam)
            .isEqualTo(betaResponseConfigurationUpdateItemParam)
    }
}
