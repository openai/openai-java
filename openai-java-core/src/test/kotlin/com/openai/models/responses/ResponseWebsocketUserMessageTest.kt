// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseWebsocketUserMessageTest {

    @Test
    fun createAndRoundtrip() {
        val responseWebsocketUserMessage =
            ResponseWebsocketUserMessage.builder()
                .content("string")
                .role(ResponseWebsocketUserMessage.Role.USER)
                .status(ResponseWebsocketUserMessage.Status.IN_PROGRESS)
                .type(ResponseWebsocketUserMessage.Type.MESSAGE)
                .build()

        assertThat(responseWebsocketUserMessage.content())
            .contains(ResponseWebsocketUserMessage.Content.ofString("string"))
        assertThat(responseWebsocketUserMessage.role())
            .contains(ResponseWebsocketUserMessage.Role.USER)
        assertThat(responseWebsocketUserMessage.status())
            .contains(ResponseWebsocketUserMessage.Status.IN_PROGRESS)
        assertThat(responseWebsocketUserMessage.type()).contains(JsonValue.from("message"))

        val jsonMapper = jsonMapper()

        val roundtrippedResponseWebsocketUserMessage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseWebsocketUserMessage),
                jacksonTypeRef<ResponseWebsocketUserMessage>(),
            )

        assertThat(roundtrippedResponseWebsocketUserMessage).isEqualTo(responseWebsocketUserMessage)
    }
}
