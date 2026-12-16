// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.beta.agents.TokenUsage
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OutcomeEvaluationListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val outcomeEvaluationListPageResponse =
            OutcomeEvaluationListPageResponse.builder()
                .addData(
                    OutcomeEvaluation.builder()
                        .id("id")
                        .error(
                            OutcomeEvaluation.Error.builder()
                                .code("code")
                                .message("message")
                                .build()
                        )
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
                                    TokenUsage.OutputTokensDetails.builder()
                                        .reasoningTokens(0L)
                                        .build()
                                )
                                .totalTokens(0L)
                                .build()
                        )
                        .verdict(OutcomeEvaluation.Verdict.PASS)
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        assertThat(outcomeEvaluationListPageResponse.data().getOrNull())
            .containsExactly(
                OutcomeEvaluation.builder()
                    .id("id")
                    .error(
                        OutcomeEvaluation.Error.builder().code("code").message("message").build()
                    )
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
            )
        assertThat(outcomeEvaluationListPageResponse.firstId()).contains("first_id")
        assertThat(outcomeEvaluationListPageResponse.hasMore()).contains(true)
        assertThat(outcomeEvaluationListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedOutcomeEvaluationListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(outcomeEvaluationListPageResponse),
                jacksonTypeRef<OutcomeEvaluationListPageResponse>(),
            )

        assertThat(roundtrippedOutcomeEvaluationListPageResponse)
            .isEqualTo(outcomeEvaluationListPageResponse)
    }
}
