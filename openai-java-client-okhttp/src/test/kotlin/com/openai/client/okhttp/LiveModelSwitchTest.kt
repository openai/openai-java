package com.openai.client.okhttp

import com.openai.models.live.SessionConfig
import com.openai.models.live.SessionResource
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LiveModelSwitchTest {

    @Test
    @Suppress("DEPRECATION")
    fun releasedModelSwitchesStillCompileAndPreserveNewModelIds() {
        fun label(model: SessionResource.Model): String =
            when (model.value()) {
                SessionResource.Model.Value.GPT_LIVE_1,
                SessionResource.Model.Value.GPT_LIVE_1_1 ->
                    when (model.known()) {
                        SessionResource.Model.Known.GPT_LIVE_1 -> "gpt-live-1"
                        SessionResource.Model.Known.GPT_LIVE_1_1 -> "gpt-live-1.1"
                    }
                SessionResource.Model.Value._UNKNOWN -> model.asString()
            }

        for (id in listOf("gpt-live-1", "gpt-live-1.1", "gpt-live-1.2")) {
            val request = SessionConfig.builder().model(id).build().validate()
            assertThat(request.modelOrThrow().asString()).isEqualTo(id)
            val session =
                SessionResource.builder().id("s").expiresAt(1L).model(id).build().validate()
            assertThat(label(session.modelOrThrow())).isEqualTo(id)
        }
    }
}
