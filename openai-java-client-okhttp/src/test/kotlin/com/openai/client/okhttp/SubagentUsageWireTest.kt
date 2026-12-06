package com.openai.client.okhttp

import com.openai.models.beta.agents.sessions.subagents.SubagentListParams
import com.openai.models.beta.agents.sessions.subagents.SubagentRetrieveParams
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SubagentUsageWireTest {
    @Test
    fun listsAndRetrievesOptionalUsage() {
        MockWebServer().use { server ->
            val partial =
                """{"id":"sub_test","object":"agent.session.subagent","session_id":"session_test","name":null,"instructions":null,"parent_agent_id":"parent_test","status":"active","opened_at":42,"closed_at":null"""
            val usage =
                """{"input_tokens":97,"input_tokens_details":{"cached_tokens":13},"output_tokens":31,"output_tokens_details":{"reasoning_tokens":7},"total_tokens":128}"""
            val populated = """$partial,"usage":$usage}"""
            val explicitNull = """$partial,"usage":null}"""
            val omitted = "$partial}"
            val page =
                """{"object":"list","data":[$populated,$explicitNull,$omitted],"first_id":"sub_test","last_id":"sub_test","has_more":false}"""
            for (body in listOf(populated, explicitNull, omitted, page)) {
                server.enqueue(
                    MockResponse().setHeader("Content-Type", "application/json").setBody(body)
                )
            }
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/").toString())
                    .apiKey("synthetic-key")
                    .maxRetries(0)
                    .build()
            try {
                val subagents = client.beta().agents().sessions().subagents()
                val params =
                    SubagentRetrieveParams.builder()
                        .sessionId("session_test")
                        .subagentId("sub_test")
                        .build()
                val retrieved = List(3) { subagents.retrieve(params) }
                val listed =
                    subagents
                        .list(SubagentListParams.builder().sessionId("session_test").build())
                        .items()
                for (rows in listOf(retrieved, listed)) {
                    val counts = rows[0].usageOrThrow()
                    assertThat(counts.inputTokensOrThrow()).isEqualTo(97L)
                    assertThat(counts.inputTokensDetailsOrThrow().cachedTokensOrThrow())
                        .isEqualTo(13L)
                    assertThat(counts.outputTokensOrThrow()).isEqualTo(31L)
                    assertThat(counts.outputTokensDetailsOrThrow().reasoningTokensOrThrow())
                        .isEqualTo(7L)
                    assertThat(counts.totalTokensOrThrow()).isEqualTo(128L)
                    assertThat(rows[1]._usage().isNull()).isTrue()
                    assertThat(rows[2]._usage().isMissing()).isTrue()
                }
                val path = "/agents/sessions/session_test/subagents"
                val requests = List(4) { server.takeRequest() }
                assertThat(requests.map { it.path })
                    .containsExactly("$path/sub_test", "$path/sub_test", "$path/sub_test", path)
                for (request in requests) {
                    assertThat(request.getHeader("OpenAI-Beta")).isEqualTo("agents=v1")
                }
            } finally {
                client.close()
            }
        }
    }
}
