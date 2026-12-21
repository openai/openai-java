package com.openai.client.okhttp

import com.fasterxml.jackson.databind.ObjectMapper
import com.openai.errors.BadRequestException
import com.openai.models.beta.responses.BetaResponseClientVideoReference
import com.openai.models.beta.responses.BetaResponseHostedVideoReference
import com.openai.models.beta.responses.BetaResponseMediaInputItem
import com.openai.models.beta.responses.BetaResponseMediaUserMessage
import com.openai.models.beta.responses.ResponseCreateParams as BetaCreateParams
import com.openai.models.responses.ResponseClientVideoReference
import com.openai.models.responses.ResponseCreateParams
import com.openai.models.responses.ResponseHostedVideoReference
import com.openai.models.responses.ResponseMediaInputItem
import com.openai.models.responses.ResponseMediaUserMessage
import java.util.concurrent.TimeUnit
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

internal class VideoReferenceSourcesWireTest {
    @Test
    fun sendsModeSpecificSourceIdsThroughStableAndBetaResponses() {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/").toString())
                    .apiKey("synthetic-key")
                    .maxRetries(0)
                    .build()
            try {
                val stableMessage =
                    ResponseMediaUserMessage.builder()
                        .role(ResponseMediaUserMessage.Role.USER)
                        .addContent(
                            ResponseClientVideoReference.builder().videoId("video_stable").build()
                        )
                        .addContent(
                            ResponseHostedVideoReference.builder().fileId("file_stable").build()
                        )
                        .build()
                val betaMessage =
                    BetaResponseMediaUserMessage.builder()
                        .role(BetaResponseMediaUserMessage.Role.USER)
                        .addContent(
                            BetaResponseClientVideoReference.builder().videoId("video_beta").build()
                        )
                        .addContent(
                            BetaResponseHostedVideoReference.builder().fileId("file_beta").build()
                        )
                        .build()
                for (variant in listOf("stable", "beta")) {
                    server.enqueue(MockResponse().setResponseCode(400).setBody("{}"))
                    assertThrows<BadRequestException> {
                        if (variant == "beta") {
                            client
                                .beta()
                                .responses()
                                .create(
                                    BetaCreateParams.builder()
                                        .model("synthetic-model")
                                        .inputOfMediaInputItemList(
                                            listOf(
                                                BetaResponseMediaInputItem.ofUserMessage(
                                                    betaMessage
                                                )
                                            )
                                        )
                                        .build()
                                )
                        } else {
                            client
                                .responses()
                                .create(
                                    ResponseCreateParams.builder()
                                        .model("synthetic-model")
                                        .inputOfMediaInputItemList(
                                            listOf(
                                                ResponseMediaInputItem.ofUserMessage(stableMessage)
                                            )
                                        )
                                        .build()
                                )
                        }
                    }
                    val request = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
                    val content =
                        ObjectMapper()
                            .readTree(request.body.readUtf8())
                            .path("input")
                            .get(0)
                            .path("content")
                    assertThat(content.size()).isEqualTo(2)
                    assertThat(content[0].path("execution").asText()).isEqualTo("client")
                    assertThat(content[0].path("video_id").asText()).isEqualTo("video_$variant")
                    assertThat(content[0].has("file_id")).isFalse()
                    assertThat(content[1].path("execution").asText()).isEqualTo("server")
                    assertThat(content[1].path("file_id").asText()).isEqualTo("file_$variant")
                    assertThat(content[1].has("video_id")).isFalse()
                }
            } finally {
                client.close()
            }
        }
    }
}
