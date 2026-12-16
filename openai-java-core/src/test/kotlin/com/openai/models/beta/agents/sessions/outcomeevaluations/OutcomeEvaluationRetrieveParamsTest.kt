// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OutcomeEvaluationRetrieveParamsTest {

    @Test
    fun create() {
        OutcomeEvaluationRetrieveParams.builder()
            .sessionId("session_id")
            .outcomeId("outcome_id")
            .evaluationId("evaluation_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            OutcomeEvaluationRetrieveParams.builder()
                .sessionId("session_id")
                .outcomeId("outcome_id")
                .evaluationId("evaluation_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("session_id")
        assertThat(params._pathParam(1)).isEqualTo("outcome_id")
        assertThat(params._pathParam(2)).isEqualTo("evaluation_id")
        // out-of-bound path param
        assertThat(params._pathParam(3)).isEqualTo("")
    }
}
