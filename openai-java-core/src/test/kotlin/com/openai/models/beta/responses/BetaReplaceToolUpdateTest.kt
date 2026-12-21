// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaReplaceToolUpdateTest {

    @Test
    fun createAndRoundtrip() {
        val betaReplaceToolUpdate =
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

        assertThat(betaReplaceToolUpdate.replace().getOrNull())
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

        val jsonMapper = jsonMapper()

        val roundtrippedBetaReplaceToolUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaReplaceToolUpdate),
                jacksonTypeRef<BetaReplaceToolUpdate>(),
            )

        assertThat(roundtrippedBetaReplaceToolUpdate).isEqualTo(betaReplaceToolUpdate)
    }
}
