// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseConfigurationUpdateItemTest {

    @Test
    fun createAndRoundtrip() {
        val responseConfigurationUpdateItem =
            ResponseConfigurationUpdateItem.builder()
                .id("cnfu_123")
                .reasoning(
                    ResponseConfigurationUpdateItem.Reasoning.builder()
                        .effort(ReasoningEffort.NONE)
                        .experimental(
                            ResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                                .persistent(
                                    ResponseConfigurationUpdateItem.Reasoning.Experimental
                                        .Persistent
                                        .builder()
                                        .deadline(
                                            ResponseConfigurationUpdateItem.Reasoning.Experimental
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
                    ResponseConfigurationUpdateItem.Text.builder()
                        .format(ResponseFormatText.builder().build())
                        .build()
                )
                .build()

        assertThat(responseConfigurationUpdateItem.id()).contains("cnfu_123")
        assertThat(responseConfigurationUpdateItem.reasoning())
            .contains(
                ResponseConfigurationUpdateItem.Reasoning.builder()
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        ResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                            .persistent(
                                ResponseConfigurationUpdateItem.Reasoning.Experimental.Persistent
                                    .builder()
                                    .deadline(
                                        ResponseConfigurationUpdateItem.Reasoning.Experimental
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
        assertThat(responseConfigurationUpdateItem.text())
            .contains(
                ResponseConfigurationUpdateItem.Text.builder()
                    .format(ResponseFormatText.builder().build())
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedResponseConfigurationUpdateItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseConfigurationUpdateItem),
                jacksonTypeRef<ResponseConfigurationUpdateItem>(),
            )

        assertThat(roundtrippedResponseConfigurationUpdateItem)
            .isEqualTo(responseConfigurationUpdateItem)
    }
}
