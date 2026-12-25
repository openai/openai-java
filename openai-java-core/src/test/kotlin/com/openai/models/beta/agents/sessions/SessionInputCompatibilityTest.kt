package com.openai.models.beta.agents.sessions

import com.openai.core.JsonValue
import com.openai.models.beta.agents.AgentSessionInputMessageParam
import com.openai.models.beta.agents.InputContentParam
import com.openai.models.beta.agents.sessions.SessionCreateParams.Input
import com.openai.models.beta.agents.sessions.SessionCreateParams.Input.CreateSessionItemParam as Item
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionInputCompatibilityTest {
    private val text =
        InputContentParam.ofInputText(InputContentParam.InputText.builder().text("hi").build())
    private val message =
        AgentSessionInputMessageParam.builder()
            .content(listOf(text))
            .putAdditionalProperty("extra", JsonValue.from("keep"))
            .build()
    private val legacy =
        object : Input.Visitor<JsonValue?> {
            override fun visitAgentSessionInputMessageParams(
                agentSessionInputMessageParams: List<AgentSessionInputMessageParam>
            ): JsonValue? {
                assertThat(agentSessionInputMessageParams).containsExactly(message)
                return null
            }

            override fun unknown(json: JsonValue?) = json
        }

    @Test
    fun releasedUserMessages() {
        val messages = mutableListOf(message)
        SessionCreateParams.builder().inputOfAgentSessionInputMessageParams(messages)
        SessionCreateParams.Body.builder().inputOfAgentSessionInputMessageParams(messages)
        val input = Input.ofAgentSessionInputMessageParams(messages)
        val wire = JsonValue.from(messages)
        messages.clear()
        assertThat(JsonValue.from(input)).isEqualTo(wire)
        assertThat(input.isAgentSessionInputMessageParams()).isTrue()
        assertThat(input.asAgentSessionInputMessageParams()).containsExactly(message)
        assertThat(input.accept(legacy)).isNull()
        assertThat(checkNotNull(wire.convert(Input::class.java)).accept(legacy)).isNull()
    }

    @Test
    fun mixedHistoryStaysIntact() {
        val user =
            Input.ofAgentSessionInputMessageParams(listOf(message))
                .asCreateSessionItemParams()
                .single()
        val call =
            Item.ofFunctionCall(
                Item.FunctionCall.builder().name("fn").callId("id").arguments("{}").build()
            )
        val raw =
            Item.ofSessionMessageParamUser(
                Item.SessionMessageParamUser.builder().content(JsonValue.from("hello")).build()
            )
        for (items in listOf(listOf(user, call), listOf(raw, call), listOf(call, raw))) {
            val mixed = Input.ofCreateSessionItemParams(items)
            assertThat(mixed.isAgentSessionInputMessageParams()).isFalse()
            assertThat(mixed.agentSessionInputMessageParams()).isEmpty()
            assertThat(mixed.accept(legacy)).isEqualTo(JsonValue.from(items))
        }
    }
}
