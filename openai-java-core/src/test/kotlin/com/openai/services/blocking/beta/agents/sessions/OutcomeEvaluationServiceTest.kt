// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.beta.agents.sessions

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OutcomeEvaluationServiceTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val outcomeEvaluationService = client.beta().agents().sessions().outcomeEvaluations()

        val outcomeEvaluation =
            outcomeEvaluationService.retrieve(
                OutcomeEvaluationRetrieveParams.builder()
                    .sessionId("session_id")
                    .outcomeId("outcome_id")
                    .evaluationId("evaluation_id")
                    .build()
            )

        outcomeEvaluation.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val outcomeEvaluationService = client.beta().agents().sessions().outcomeEvaluations()

        val page =
            outcomeEvaluationService.list(
                OutcomeEvaluationListParams.builder()
                    .sessionId("session_id")
                    .outcomeId("outcome_id")
                    .build()
            )

        page.response().validate()
    }
}
