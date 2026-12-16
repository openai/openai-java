// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.beta.agents.TokenUsage
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OutcomeEvaluationTest {

    @Test
    fun createAndRoundtrip() {
        val outcomeEvaluation =
            OutcomeEvaluation.builder()
                .id("id")
                .error(OutcomeEvaluation.Error.builder().code("code").message("message").build())
                .feedback("feedback")
                .iteration(0L)
                .outcomeId("outcome_id")
                .sessionId("session_id")
                .status(OutcomeEvaluation.Status.QUEUED)
                .turnId("turn_id")
                .usage(
                    TokenUsage.builder()
                        .inputTokens(0L)
                        .inputTokensDetails(
                            TokenUsage.InputTokensDetails.builder().cachedTokens(0L).build()
                        )
                        .outputTokens(0L)
                        .outputTokensDetails(
                            TokenUsage.OutputTokensDetails.builder().reasoningTokens(0L).build()
                        )
                        .totalTokens(0L)
                        .build()
                )
                .verdict(OutcomeEvaluation.Verdict.PASS)
                .build()

        assertThat(outcomeEvaluation.id()).contains("id")
        assertThat(outcomeEvaluation.error())
            .contains(OutcomeEvaluation.Error.builder().code("code").message("message").build())
        assertThat(outcomeEvaluation.feedback()).contains("feedback")
        assertThat(outcomeEvaluation.iteration()).contains(0L)
        assertThat(outcomeEvaluation.outcomeId()).contains("outcome_id")
        assertThat(outcomeEvaluation.sessionId()).contains("session_id")
        assertThat(outcomeEvaluation.status()).contains(OutcomeEvaluation.Status.QUEUED)
        assertThat(outcomeEvaluation.turnId()).contains("turn_id")
        assertThat(outcomeEvaluation.usage())
            .contains(
                TokenUsage.builder()
                    .inputTokens(0L)
                    .inputTokensDetails(
                        TokenUsage.InputTokensDetails.builder().cachedTokens(0L).build()
                    )
                    .outputTokens(0L)
                    .outputTokensDetails(
                        TokenUsage.OutputTokensDetails.builder().reasoningTokens(0L).build()
                    )
                    .totalTokens(0L)
                    .build()
            )
        assertThat(outcomeEvaluation.verdict()).contains(OutcomeEvaluation.Verdict.PASS)

        val jsonMapper = jsonMapper()

        val roundtrippedOutcomeEvaluation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(outcomeEvaluation),
                jacksonTypeRef<OutcomeEvaluation>(),
            )

        assertThat(roundtrippedOutcomeEvaluation).isEqualTo(outcomeEvaluation)
    }
}
