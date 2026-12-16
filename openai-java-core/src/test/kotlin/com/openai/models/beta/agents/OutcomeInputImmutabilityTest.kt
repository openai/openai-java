package com.openai.models.beta.agents

import com.openai.core.jsonMapper
import com.openai.models.beta.agents.sessions.SessionCreateParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

internal class OutcomeInputImmutabilityTest {

    private val outcome = """{"input":[{"type":"input_text","text":"verify the result"}]}"""

    @Test
    fun sessionCreateEventsAreImmutableAfterDeserialization() {
        val mapper = jsonMapper()
        val event = """{"type":"agent.session.input.set_outcome","outcome":$outcome}"""
        val json = """{"events":[$event]}"""
        val body = mapper.readValue(json, SessionCreateParams.Body::class.java)
        val originalHash = body.hashCode()

        assertThrows<UnsupportedOperationException> {
            (body.eventsOrThrow() as MutableList<*>).clear()
        }

        val roundTrip = mapper.readTree(mapper.writeValueAsBytes(body))
        assertThat(roundTrip["events"].single()).isEqualTo(mapper.readTree(event))
        assertThat(body.hashCode()).isEqualTo(originalHash)
    }

    @Test
    fun sessionOutcomeContentsAreImmutable() {
        val json = """{"outcome":$outcome}"""
        val session = jsonMapper().readValue(json, AgentSession::class.java)
        val contents = session.outcomeOrThrow().inputOrThrow().asContents()

        assertThrows<UnsupportedOperationException> { (contents as MutableList<*>).clear() }

        assertThat(contents.single().asInputText().textOrThrow()).isEqualTo("verify the result")
        assertThat(session).isEqualTo(jsonMapper().readValue(json, AgentSession::class.java))
    }

    @Test
    fun setOutcomeContentParamsAreImmutable() {
        val json = """{"type":"agent.session.input.set_outcome","outcome":$outcome}"""
        val event = jsonMapper().readValue(json, AgentSessionInputParam::class.java)
        val contents =
            event.asAgentSessionInputSetOutcome().outcomeOrThrow().inputOrThrow().asContentParams()

        assertThrows<UnsupportedOperationException> { (contents as MutableList<*>).clear() }

        assertThat(contents.single().asInputText().textOrThrow()).isEqualTo("verify the result")
        assertThat(event)
            .isEqualTo(jsonMapper().readValue(json, AgentSessionInputParam::class.java))
    }
}
