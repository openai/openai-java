package com.openai.core

import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.ReasoningEffort
import com.openai.models.beta.realtime.ConversationItemContent
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

internal class EnumEvolutionTest {
    @Test
    fun unfamiliarStringReachesFallbackWithoutStrictValidation() {
        val effort = ReasoningEffort.of("future-effort")

        assertThat(effort.value()).isEqualTo(ReasoningEffort.Value._UNKNOWN)
        assertThat(
                when (effort.value()) {
                    ReasoningEffort.Value.LOW -> "low"
                    else -> "other"
                }
            )
            .isEqualTo("other")
        assertThatThrownBy { effort.known() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        assertThatThrownBy { effort.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
            .hasMessageStartingWith("Unknown ReasoningEffort:")
        assertThat(effort.isValid()).isFalse()
        assertThat(jsonMapper().writeValueAsString(effort)).isEqualTo("\"future-effort\"")
    }

    @Test
    fun unexpectedJsonTypeStillFailsValidation() {
        val effort = jsonMapper().readValue("42", ReasoningEffort::class.java)

        assertThatThrownBy { effort.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
            .hasMessageStartingWith("Unknown ReasoningEffort:")
    }

    @Test
    fun sdkOwnedRealtimeEnumKeepsStrictValidation() {
        val type = ConversationItemContent.Type.of("future-content")

        assertThat(type.value()).isEqualTo(ConversationItemContent.Type.Value._UNKNOWN)
        assertThatThrownBy { type.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
            .hasMessageStartingWith("Unknown Type:")
        assertThat(type.isValid()).isFalse()

        val wrongType = jsonMapper().readValue("42", ConversationItemContent.Type::class.java)
        assertThatThrownBy { wrongType.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
            .hasMessageStartingWith("Unknown Type:")
    }
}
