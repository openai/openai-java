package com.openai.client.okhttp

import com.fasterxml.jackson.databind.JsonNode
import com.openai.client.OpenAIClient
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.agents.AgentSession
import com.openai.models.beta.agents.AgentSessionExpirationParam
import com.openai.models.beta.agents.AgentUpdateParams
import com.openai.models.beta.agents.MultiAgentConfigParam
import com.openai.models.beta.agents.sessions.SessionCreateParams
import com.openai.models.beta.agents.sessions.SessionUpdateParams
import com.openai.models.beta.agents.sessions.turns.TurnRetrieveParams
import java.util.Optional
import java.util.concurrent.TimeUnit
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

internal class AgentSessionResponseTest {
    @Test
    fun serializesExpirationOnCreateAndUpdate() = withClient { client, server ->
        val sessions = client.beta().agents().sessions()
        val mapper = jsonMapper()
        val create = creationParams()
        val update =
            SessionUpdateParams.builder()
                .sessionId("session-probe")
                .metadata(SessionUpdateParams.Metadata.builder().build())
                .build()
        val expiration = AgentSessionExpirationParam.builder().minutes(43200).build()
        for ((createParams, updateParams, expected) in
            listOf(
                Triple(create, update, null),
                Triple(
                    create.toBuilder().expiresAfter(Optional.empty()).build(),
                    update.toBuilder().expiresAfter(Optional.empty()).build(),
                    "null",
                ),
                Triple(
                    create.toBuilder().expiresAfter(expiration).build(),
                    update.toBuilder().expiresAfter(expiration).build(),
                    """{"anchor":"last_active_at","minutes":43200}""",
                ),
            )) {
            server.enqueue(jsonResponse(sessionJson()))
            sessions.create(createParams)
            server.enqueue(jsonResponse(sessionJson()))
            sessions.update(updateParams)

            for (path in listOf("/agents/sessions", "/agents/sessions/session-probe")) {
                val request = server.takeRequest(1, TimeUnit.SECONDS)!!
                assertThat(request.method).isEqualTo("POST")
                assertThat(request.path).isEqualTo(path)
                val body = mapper.readTree(request.body.readUtf8())
                if (expected == null) assertThat(body.has("expires_after")).isFalse()
                else assertThat(body.path("expires_after")).isEqualTo(mapper.readTree(expected))
            }
        }
    }

    @Test
    fun readsSessionExpiration() = withClient { client, server ->
        for ((field, minutes) in
            listOf(
                """, "expires_after":{"anchor":"last_active_at","minutes":2719}""" to 2719L,
                """, "expires_after":null""" to null,
                "" to null,
            )) {
            server.enqueue(jsonResponse(sessionJson(field)))
            val session = client.beta().agents().sessions().retrieve("session-probe").validate()
            assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                .isEqualTo("/agents/sessions/session-probe")
            assertThat(session.expiresAfter().map { it.minutesOrThrow() })
                .isEqualTo(Optional.ofNullable(minutes))
            if (minutes != null)
                assertThat(session.expiresAfterOrThrow().anchorOrThrow())
                    .isEqualTo(JsonValue.from("last_active_at"))
        }
    }

    @Test
    fun streamsFinalSessionSnapshotOnExpiration() = withClient { client, server ->
        val sessions = client.beta().agents().sessions()
        val snapshot =
            sessionJson(""", "expires_after":{"anchor":"last_active_at","minutes":1}""")
                .replace("\n", "")
        val event =
            """{"type":"agent.session.expired","event_id":"evt-expired","session":$snapshot}"""
        for (creation in listOf(false, true)) {
            server.enqueue(
                MockResponse()
                    .setHeader("Content-Type", "text/event-stream")
                    .setBody("event: agent.session.expired\ndata: $event\n\n")
            )
            val stream =
                if (creation) sessions.createStreaming(creationParams())
                else sessions.events().streamStreaming("session-probe")
            stream.use {
                val events = it.stream().iterator()
                val expired = events.next().asExpired().validate()
                assertThat(expired.eventIdOrThrow()).isEqualTo("evt-expired")
                val session = expired.sessionOrThrow()
                assertThat(session.idOrThrow()).isEqualTo("session-probe")
                assertThat(session.statusOrThrow()).isEqualTo(AgentSession.Status.IDLE)
                assertThat(session.expiresAfterOrThrow().minutesOrThrow()).isEqualTo(1L)
                assertThat(events.hasNext()).isFalse()
            }
        }
    }

    private fun creationParams() =
        SessionCreateParams.builder()
            .agentId("agent-probe")
            .environmentNone()
            .input("Question")
            .build()

    @Test
    fun preservesSessionBuilderWithoutSpendControl() {
        val original = jsonMapper().readValue(sessionJson(), AgentSession::class.java)
        val session =
            AgentSession.builder()
                .agent(original.agentOrThrow())
                .createdAt(original.createdAtOrThrow())
                .environment(original.environmentOrThrow())
                .id(original.idOrThrow())
                .lastActiveAt(original.lastActiveAtOrThrow())
                .metadata(original.metadataOrThrow())
                .requiredActions(original.requiredActionsOrThrow())
                .status(original.statusOrThrow())
                .vaultIds(original.vaultIdsOrThrow())
                .build()
                .validate()

        assertThat(session.spendControlOrThrow().limit()).isEmpty()
        assertThat(session.spendControlOrThrow().consumed()).isEmpty()
        assertThrows<OpenAIInvalidDataException> {
            session.toBuilder().spendControl(JsonMissing.of()).build().validate()
        }
    }

    @Test
    fun readsRequiredNullableSpendControl() = withClient { client, server ->
        for ((limit, consumed) in listOf(12345L to 6789L, null to 1000L, null to null)) {
            server.enqueue(
                jsonResponse(
                    sessionJson(spendControl = """{"limit":$limit,"consumed":$consumed}""")
                )
            )
            val session = client.beta().agents().sessions().retrieve("session-probe")
            session.validate()
            assertThat(session.spendControlOrThrow().limit()).isEqualTo(Optional.ofNullable(limit))
            assertThat(session.spendControlOrThrow().consumed())
                .isEqualTo(Optional.ofNullable(consumed))
            assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                .isEqualTo("/agents/sessions/session-probe")
        }
    }

    @Test
    fun rejectsMissingSpendControlKeys() = withClient { client, server ->
        for (spendControl in listOf("{}", """{"limit":null}""", """{"consumed":null}""")) {
            server.enqueue(jsonResponse(sessionJson(spendControl = spendControl)))
            val session = client.beta().agents().sessions().retrieve("session-probe")
            assertThrows<OpenAIInvalidDataException> { session.validate() }
            server.takeRequest(1, TimeUnit.SECONDS)
        }
        server.enqueue(
            jsonResponse(
                sessionJson().replace("\"spend_control\": {\"limit\":null,\"consumed\":null},", "")
            )
        )
        val session = client.beta().agents().sessions().retrieve("session-probe")
        assertThrows<OpenAIInvalidDataException> { session.validate() }
        server.takeRequest(1, TimeUnit.SECONDS)
    }

    @Test
    fun serializesSpendControlOnCreateAndUpdate() = withClient { client, server ->
        val mapper = jsonMapper()
        for (spendControl in
            listOf(
                JsonValue.from(mapOf("limit" to 43210L)),
                JsonValue.from(mapOf("limit" to null)),
                JsonValue.from(null),
                JsonMissing.of(),
            )) {
            server.enqueue(jsonResponse(sessionJson()))
            client
                .beta()
                .agents()
                .sessions()
                .create(
                    SessionCreateParams.builder()
                        .agentId("agent-probe")
                        .environmentNone()
                        .input("Question")
                        .spendControl(spendControl)
                        .build()
                )
            val create = server.takeRequest(1, TimeUnit.SECONDS)!!
            assertThat(create.method).isEqualTo("POST")
            assertThat(create.path).isEqualTo("/agents/sessions")
            val createBody = mapper.readTree(create.body.readUtf8())
            if (spendControl.isMissing()) assertThat(createBody.has("spend_control")).isFalse()
            else
                assertThat(createBody.path("spend_control"))
                    .isEqualTo(mapper.readTree(mapper.writeValueAsString(spendControl)))

            server.enqueue(jsonResponse(sessionJson()))
            client
                .beta()
                .agents()
                .sessions()
                .update(
                    SessionUpdateParams.builder()
                        .sessionId("session-probe")
                        .spendControl(spendControl)
                        .build()
                )
            val update = server.takeRequest(1, TimeUnit.SECONDS)!!
            assertThat(update.method).isEqualTo("POST")
            assertThat(update.path).isEqualTo("/agents/sessions/session-probe")
            val updateBody = mapper.readTree(update.body.readUtf8())
            if (spendControl.isMissing()) assertThat(updateBody.has("spend_control")).isFalse()
            else
                assertThat(updateBody.path("spend_control"))
                    .isEqualTo(mapper.readTree(mapper.writeValueAsString(spendControl)))
        }
    }

    @Test
    fun readsPromptCacheOptionsOnSessionsAndTurns() = withClient { client, server ->
        for ((cacheField, expectedTtl) in
            listOf(
                """, "prompt_cache_options": {"ttl": "12h"}""" to "12h",
                """, "prompt_cache_options": null""" to null,
                "" to null,
            )) {
            server.enqueue(jsonResponse(sessionJson(cacheField)))
            val session = client.beta().agents().sessions().retrieve("session-probe")
            session.validate()
            assertThat(session.promptCacheOptions().map { it.ttlOrThrow().asString() }.orElse(null))
                .isEqualTo(expectedTtl)
            assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                .isEqualTo("/agents/sessions/session-probe")

            server.enqueue(
                jsonResponse(
                    """
                    {
                      "id": "turn-probe",
                      "object": "agent.session.turn",
                      "session_id": "session-probe",
                      "agent_id": "agent-probe",
                      "subagent_id": null,
                      "status": "queued",
                      "created_at": 0,
                      "started_at": null,
                      "completed_at": null,
                      "error": null,
                      "usage": null
                      $cacheField
                    }
                    """
                        .trimIndent()
                )
            )
            val turn =
                client
                    .beta()
                    .agents()
                    .sessions()
                    .turns()
                    .retrieve(
                        "turn-probe",
                        TurnRetrieveParams.builder().sessionId("session-probe").build(),
                    )
            turn.validate()
            assertThat(turn.promptCacheOptions().map { it.ttlOrThrow().asString() }.orElse(null))
                .isEqualTo(expectedTtl)
            assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                .isEqualTo("/agents/sessions/session-probe/turns/turn-probe")
        }
    }

    @Test
    fun readsMcpApprovalRequestNameAndArguments() = withClient { client, server ->
        for ((fields, expectedName, expectedArguments) in
            listOf(
                Triple(
                    """"name": "probe-mcp-tool", "arguments": {"probe": "argument-value"}""",
                    "probe-mcp-tool",
                    JsonValue.from(mapOf("probe" to "argument-value")),
                ),
                Triple(""""name": null, "arguments": null""", null, JsonValue.from(null)),
            )) {
            val actions =
                """
                [{
                  "type": "mcp_approval_request",
                  "turn_id": "turn-probe",
                  "request_id": "request-probe",
                  "request": {
                    "type": "mcp_tool_call",
                    "server_label": "server-probe",
                    "message": "Approval required",
                    $fields
                  }
                }]
                """
                    .trimIndent()
            server.enqueue(jsonResponse(sessionJson(requiredActions = actions)))
            val session = client.beta().agents().sessions().retrieve("session-probe")
            session.validate()
            val request =
                session.requiredActionsOrThrow().single().asMcpApprovalRequest().requestOrThrow()
            assertThat(request.name().orElse(null)).isEqualTo(expectedName)
            assertThat(request._arguments()).isEqualTo(expectedArguments)
            assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                .isEqualTo("/agents/sessions/session-probe")
        }
    }

    @Test
    fun readsStoreFieldsAndNoteCursors() = withClient { client, server ->
        val first = """{"data":[],"next":"resume","has_more":true}"""
        val stores =
            """{"next":null,"has_more":false,"data":[
                {"id":"a","created_at":1,"name":"Research","metadata":{"topic":"biology"}},
                {"id":"b","created_at":2,"name":null,"metadata":null}]}"""
        for (body in listOf(first, stores, first, stores)) server.enqueue(jsonResponse(body))
        val agents = client.beta().agents()
        val memory = agents.memoryStores().list().autoPager().toList()
        assertThat(memory[0].name()).contains("Research")
        assertThat(memory[0].metadata().get()._allProperties()["topic"])
            .isEqualTo(JsonValue.from("biology"))
        assertThat(memory[1].name()).isEmpty()
        assertThat(memory[1].metadata()).isEmpty()
        val history = agents.historyStores().list().autoPager().toList()
        assertThat(history[0].name()).contains("Research")
        assertThat(history[0].metadata().get()._allProperties()["topic"])
            .isEqualTo(JsonValue.from("biology"))
        assertThat(history[1].name()).isEmpty()
        assertThat(history[1].metadata()).isEmpty()

        val notes =
            """{"data":[{"id":"a"},{"id":"b"}],"first_id":"a","last_id":"b","has_more":true}"""
        server.enqueue(jsonResponse(notes))
        server.enqueue(
            jsonResponse("""{"data":[],"first_id":null,"last_id":null,"has_more":false}""")
        )
        val page = agents.memoryStores().notes().list("mem")
        assertThat(page.response().firstId()).contains("a")
        assertThat(page.response().lastId()).contains("b")
        val last = page.nextPage().response()
        assertThat(last.firstId()).isEmpty()
        assertThat(last.lastId()).isEmpty()
        assertThat(List(6) { server.takeRequest(1, TimeUnit.SECONDS)?.path })
            .containsExactly(
                "/agents/memory_stores",
                "/agents/memory_stores?page=resume",
                "/agents/history_stores",
                "/agents/history_stores?page=resume",
                "/agents/memory_stores/mem/notes",
                "/agents/memory_stores/mem/notes?after=b",
            )
    }

    @Test
    fun readsStoreToolsOnAgentsAndHistorySessions() = withClient { client, server ->
        val tools =
            listOf(
                """[{"type":"memory","store_id":"mem","memory_store_id":"mem","instructions":"Keep notes"},{"type":"history","store_id":"hist"}]""",
                """[{"type":"memory","store_id":null,"memory_store_id":null,"instructions":null},{"type":"history","store_id":null}]""",
                """[{"type":"memory","store_id":null,"instructions":null},{"type":"history","store_id":null}]""",
            )
        val agents = tools.joinToString { """{"tools":$it}""" }
        val sessions = tools.joinToString { """{"agent":{"tools":$it}}""" }
        server.enqueue(jsonResponse("""{"data":[$agents]}"""))
        server.enqueue(jsonResponse("""{"data":[],"has_more":true,"next":"resume"}"""))
        server.enqueue(jsonResponse("""{"data":[$sessions],"has_more":false,"next":null}"""))

        val service = client.beta().agents()
        val saved = service.list().items().map { it.toolsOrThrow() }
        val enrolled =
            service.historyStores().sessions().list("hist").autoPager().map {
                it.agentOrThrow().toolsOrThrow()
            }
        assertThat(saved.map { it[0].asMemory().storeId().orElse(null) })
            .containsExactly("mem", null, null)
        assertThat(saved.map { it[0].asMemory().memoryStoreId().orElse(null) })
            .containsExactly("mem", null, null)
        assertThat(saved.map { it[0].asMemory().instructions().orElse(null) })
            .containsExactly("Keep notes", null, null)
        assertThat(saved.map { it[1].asHistory().storeId().orElse(null) })
            .containsExactly("hist", null, null)
        assertThat(enrolled.map { it[0].asMemory().storeId().orElse(null) })
            .containsExactly("mem", null, null)
        assertThat(enrolled.map { it[0].asMemory().memoryStoreId().orElse(null) })
            .containsExactly("mem", null, null)
        assertThat(enrolled.map { it[0].asMemory().instructions().orElse(null) })
            .containsExactly("Keep notes", null, null)
        assertThat(enrolled.map { it[1].asHistory().storeId().orElse(null) })
            .containsExactly("hist", null, null)
        assertThat(List(3) { server.takeRequest(1, TimeUnit.SECONDS)?.path })
            .containsExactly(
                "/agents",
                "/agents/history_stores/hist/sessions",
                "/agents/history_stores/hist/sessions?page=resume",
            )
    }

    @Test
    fun overridesSavedAgentWithoutSendingRetrievedIdentity() = withClient { client, server ->
        val config =
            MultiAgentConfigParam.builder().enabled(true).maxConcurrentSubagents(2L).build()
        val overrides =
            SessionCreateParams.Agent.builder().multiAgent(Optional.of(config)).build().validate()
        val read: Optional<MultiAgentConfigParam> = overrides.multiAgent()
        assertThat(read).contains(config)
        val mapper = jsonMapper()
        val expectedOverrides =
            mapper.readTree("""{"multi_agent":{"enabled":true,"max_concurrent_subagents":2}}""")

        val create =
            SessionCreateParams.builder()
                .agentId("agent-probe")
                .agent(overrides)
                .input("Hello")
                .build()
        for ((params, expectedEnvironment) in
            listOf(
                create to null,
                create.toBuilder().environmentNone().build() to
                    mapper.readTree("""{"type":"none"}"""),
            )) {
            server.enqueue(jsonResponse(sessionJson()))
            client.beta().agents().sessions().create(params)
            val body = server.postBody("/agents/sessions")
            assertThat(body["environment"]).isEqualTo(expectedEnvironment)
            assertThat(body["agent_id"].asText()).isEqualTo("agent-probe")
            assertThat(body["agent"]).isEqualTo(expectedOverrides)
        }
    }

    @Test
    fun replaysRetrievedAgentWithSubagentsDisabled() = withClient { client, server ->
        val agents = client.beta().agents()
        val original =
            agentJson(
                """
                {
                  "type":"openai_hosted","container_size":"large","network":null,"desktop":null,
                  "setup_commands":null,"packages":{"python":["numpy"],"system":[],"npm":[]},
                  "skills":[{"type":"skill_reference","skill_id":"skill-probe","version":null}]
                }
                """
                    .trimIndent()
            )
        server.enqueue(jsonResponse(original))
        val saved = agents.retrieve("agent-probe").validate()
        assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path).isEqualTo("/agents/agent-probe")
        val hosted = saved.defaultEnvironmentOrThrow().asOpenAIHosted()
        assertThat(hosted.packagesOrThrow().pythonOrThrow()).containsExactly("numpy")
        val skill = hosted.skillsOrThrow().single()
        assertThat(skill.version()).isEmpty()
        assertThat(skill._version().isNull()).isTrue()

        val replay =
            jsonMapper().convertValue(saved, SessionCreateParams.Agent::class.java).validate()
        server.enqueue(jsonResponse(sessionJson()))
        agents.sessions().create(SessionCreateParams.builder().agent(replay).input("Hello").build())
        val body = server.postBody("/agents/sessions")
        assertThat(body.has("agent_id")).isFalse()
        assertThat(body["agent"]).isEqualTo(jsonMapper().readTree(original))
    }

    @Test
    fun distinguishesOmissionFromClearingDefaultEnvironment() = withClient { client, server ->
        val agents = client.beta().agents()
        val update = AgentUpdateParams.builder().agentId("agent-probe").name("Renamed").build()
        server.enqueue(jsonResponse(agentJson()))
        val renamed = agents.update(update).validate()
        assertThat(renamed.defaultEnvironment()).isEmpty()
        assertThat(renamed._defaultEnvironment().isMissing()).isTrue()
        assertThat(server.postBody("/agents/agent-probe").has("default_environment")).isFalse()

        server.enqueue(jsonResponse(agentJson("null")))
        val clear = update.toBuilder().defaultEnvironment(JsonNull.of()).build()
        val cleared = agents.update(clear).validate()
        assertThat(cleared.defaultEnvironment()).isEmpty()
        assertThat(cleared._defaultEnvironment().isNull()).isTrue()
        assertThat(server.postBody("/agents/agent-probe").path("default_environment").isNull)
            .isTrue()
    }

    private fun MockWebServer.postBody(path: String): JsonNode {
        val request = takeRequest(1, TimeUnit.SECONDS)!!
        assertThat(request.method).isEqualTo("POST")
        assertThat(request.path).isEqualTo(path)
        return jsonMapper().readTree(request.body.readUtf8())
    }

    private fun agentJson(defaultEnvironment: String? = null) =
        """
        {
          ${defaultEnvironment?.let { "\"default_environment\": $it," }.orEmpty()}
          "id":"agent-probe","object":"agent","created_at":1,"updated_at":2,
          "name":null,"metadata":{},"model":"gpt-5","instructions":null,
          "reasoning":{"effort":null,"summary":null},
          "text":{"format":{"type":"text"},"verbosity":"low"},
          "service_tier":"auto","tools":[],
          "multi_agent":{"enabled":false,"max_concurrent_subagents":null}
        }
        """
            .trimIndent()

    private fun sessionJson(
        extraField: String = "",
        requiredActions: String = "[]",
        spendControl: String = """{"limit":null,"consumed":null}""",
    ) =
        """
        {
          "metadata": {},
          "spend_control": $spendControl,
          "id": "session-probe",
          "object": "agent.session",
          "created_at": 0,
          "last_active_at": 0,
          "status": "idle",
          "required_actions": $requiredActions,
          "error": null,
          "agent": {
            "id": "agent-probe",
            "name": null,
            "model": "model-probe",
            "reasoning": {"effort": null, "summary": null},
            "text": {"format": {"type": "text"}, "verbosity": "low"},
            "service_tier": "auto",
            "instructions": null,
            "tools": [],
            "multi_agent": {"enabled": false, "max_concurrent_subagents": null}
          },
          "environment": {"type": "none"},
          "vault_ids": [],
          "usage": null
          $extraField
        }
        """
            .trimIndent()

    private fun jsonResponse(body: String) =
        MockResponse().setHeader("Content-Type", "application/json").setBody(body)

    private fun withClient(test: (OpenAIClient, MockWebServer) -> Unit) {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .apiKey("test-key")
                    .baseUrl(server.url("/").toString())
                    .maxRetries(0)
                    .build()
            try {
                test(client, server)
            } finally {
                client.close()
            }
        }
    }
}
