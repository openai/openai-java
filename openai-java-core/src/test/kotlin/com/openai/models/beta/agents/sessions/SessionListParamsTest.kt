// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions

import com.openai.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionListParamsTest {

    @Test
    fun create() {
        SessionListParams.builder()
            .after("after")
            .agentId("agent_id")
            .fleetId("fleet_id")
            .limit(1L)
            .metadata(
                SessionListParams.Metadata.builder().putAdditionalProperty("foo", "string").build()
            )
            .order(SessionListParams.Order.ASC)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SessionListParams.builder()
                .after("after")
                .agentId("agent_id")
                .fleetId("fleet_id")
                .limit(1L)
                .metadata(
                    SessionListParams.Metadata.builder()
                        .putAdditionalProperty("foo", "string")
                        .build()
                )
                .order(SessionListParams.Order.ASC)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("after", "after")
                    .put("agent_id", "agent_id")
                    .put("fleet_id", "fleet_id")
                    .put("limit", "1")
                    .put("metadata[foo]", "string")
                    .put("order", "asc")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SessionListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
