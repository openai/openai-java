// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.beta.agents.sessions

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationListParams
import com.openai.models.beta.agents.sessions.outcomeevaluations.OutcomeEvaluationRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OutcomeEvaluationServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val outcomeEvaluationServiceAsync = client.beta().agents().sessions().outcomeEvaluations()

        val outcomeEvaluationFuture =
            outcomeEvaluationServiceAsync.retrieve(
                OutcomeEvaluationRetrieveParams.builder()
                    .sessionId("session_id")
                    .outcomeId("outcome_id")
                    .evaluationId("evaluation_id")
                    .build()
            )

        val outcomeEvaluation = outcomeEvaluationFuture.get()
        outcomeEvaluation.validate()
    }

    @Test
    fun list() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val outcomeEvaluationServiceAsync = client.beta().agents().sessions().outcomeEvaluations()

        val pageFuture =
            outcomeEvaluationServiceAsync.list(
                OutcomeEvaluationListParams.builder()
                    .sessionId("session_id")
                    .outcomeId("outcome_id")
                    .build()
            )

        val page = pageFuture.get()
        page.response().validate()
    }
}
