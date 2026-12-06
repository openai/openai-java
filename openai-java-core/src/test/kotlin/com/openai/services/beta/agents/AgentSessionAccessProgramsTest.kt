package com.openai.services.beta.agents

import com.github.tomakehurst.wiremock.client.WireMock.equalToJson
import com.github.tomakehurst.wiremock.client.WireMock.okJson
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.reset
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.beta.agents.AgentSession
import com.openai.models.beta.agents.sessions.SessionUpdateParams
import com.openai.models.beta.agents.sessions.SessionUpdateParams.AccessPrograms
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class AgentSessionAccessProgramsTest {

    @Test
    fun updateDistinguishesMissingEmptyAndNull(info: WireMockRuntimeInfo) {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(info.httpBaseUrl)
                .apiKey("test-key")
                .maxRetries(0)
                .build()
        try {
            fun update(params: SessionUpdateParams, body: String, response: String): AgentSession {
                reset()
                stubFor(
                    post(urlEqualTo("/agents/sessions/session_test"))
                        .withRequestBody(equalToJson(body))
                        .willReturn(okJson(response))
                )
                return client.beta().agents().sessions().update("session_test", params)
            }

            val selected = """{"access_programs":{"cyber":"daybreak_blue"}}"""
            val metadata =
                SessionUpdateParams.builder()
                    .metadata(SessionUpdateParams.Metadata.builder().build())
            val omitted = update(metadata.build(), """{"metadata":{}}""", selected)
            val empty =
                update(
                    metadata.accessPrograms(AccessPrograms.builder().build()).build(),
                    """{"metadata":{},"access_programs":{}}""",
                    selected,
                )
            for (session in listOf(omitted, empty)) {
                assertThat(session.accessProgramsOrThrow().cyberOrThrow())
                    .isEqualTo(AgentSession.AccessPrograms.Cyber.DAYBREAK_BLUE)
            }

            val cleared =
                update(
                    SessionUpdateParams.builder().accessPrograms(Optional.empty()).build(),
                    """{"access_programs":null}""",
                    "{}",
                )
            val nestedNull =
                update(
                    SessionUpdateParams.builder()
                        .accessPrograms(AccessPrograms.builder().cyber(Optional.empty()).build())
                        .build(),
                    """{"access_programs":{"cyber":null}}""",
                    "{}",
                )
            assertThat(cleared.accessPrograms()).isEmpty
            assertThat(nestedNull.accessPrograms()).isEmpty

            val standard = """{"access_programs":{"cyber":"standard"}}"""
            val explicit =
                update(
                    SessionUpdateParams.builder()
                        .accessPrograms(
                            AccessPrograms.builder().cyber(AccessPrograms.Cyber.STANDARD).build()
                        )
                        .build(),
                    standard,
                    standard,
                )
            assertThat(explicit.accessProgramsOrThrow().cyberOrThrow())
                .isEqualTo(AgentSession.AccessPrograms.Cyber.STANDARD)
        } finally {
            client.close()
        }
    }
}
