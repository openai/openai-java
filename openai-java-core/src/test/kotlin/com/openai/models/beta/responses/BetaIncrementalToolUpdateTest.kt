// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncrementalToolUpdateTest {

    @Test
    fun createAndRoundtrip() {
        val betaIncrementalToolUpdate =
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

        assertThat(betaIncrementalToolUpdate.add().getOrNull())
            .containsExactly(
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
            )
        assertThat(betaIncrementalToolUpdate.remove().getOrNull())
            .containsExactly(
                BetaToolReference.ofFunction(
                    BetaFunctionToolReference.builder().name("x").namespace("x").build()
                )
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaIncrementalToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncrementalToolUpdate),
                jacksonTypeRef<BetaIncrementalToolUpdate>(),
            )

        assertThat(roundtrippedBetaIncrementalToolUpdate).isEqualTo(betaIncrementalToolUpdate)
    }
}
