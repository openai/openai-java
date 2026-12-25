// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LiveTransportConnectedWebhookEventTest {

    @Test
    fun createAndRoundtrip() {
        val liveTransportConnectedWebhookEvent =
            LiveTransportConnectedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    LiveTransportConnectedWebhookEvent.Data.builder()
                        .sessionId("session_id")
                        .type(LiveTransportConnectedWebhookEvent.Data.Type.WEBRTC)
                        .app(
                            LiveTransportConnectedWebhookEvent.Data.App.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(liveTransportConnectedWebhookEvent.id()).contains("id")
        assertThat(liveTransportConnectedWebhookEvent.createdAt()).contains(0L)
        assertThat(liveTransportConnectedWebhookEvent.data())
            .contains(
                LiveTransportConnectedWebhookEvent.Data.builder()
                    .sessionId("session_id")
                    .type(LiveTransportConnectedWebhookEvent.Data.Type.WEBRTC)
                    .app(
                        LiveTransportConnectedWebhookEvent.Data.App.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedLiveTransportConnectedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(liveTransportConnectedWebhookEvent),
                jacksonTypeRef<LiveTransportConnectedWebhookEvent>(),
            )

        assertThat(roundtrippedLiveTransportConnectedWebhookEvent)
            .isEqualTo(liveTransportConnectedWebhookEvent)
    }
}
