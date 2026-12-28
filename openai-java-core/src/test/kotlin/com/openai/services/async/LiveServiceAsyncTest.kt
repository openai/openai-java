// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.decisions.DecisionChoiceOption
import com.openai.models.live.BuiltInVoice
import com.openai.models.live.ClientConfig
import com.openai.models.live.ClientDelegation
import com.openai.models.live.DataChannelConfig
import com.openai.models.live.DecisionQuestion
import com.openai.models.live.DecisionTrigger
import com.openai.models.live.InitialItem
import com.openai.models.live.LiveCreateParams
import com.openai.models.live.MediaSessionConfig
import com.openai.models.live.SpeechEagerness
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class LiveServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val liveServiceAsync = client.live()

        val liveFuture =
            liveServiceAsync.create(
                LiveCreateParams.builder()
                    .session(
                        MediaSessionConfig.builder()
                            .model(MediaSessionConfig.Model.GPT_LIVE_1_1)
                            .audio(
                                MediaSessionConfig.Audio.builder()
                                    .output(
                                        MediaSessionConfig.Audio.Output.builder()
                                            .gainDb(0.0)
                                            .voice(BuiltInVoice.ALLOY)
                                            .build()
                                    )
                                    .build()
                            )
                            .client(
                                ClientConfig.builder()
                                    .dataChannel(
                                        DataChannelConfig.builder()
                                            .allowedClientEventsOfStrings(listOf("string"))
                                            .allowedServerEventsAll()
                                            .build()
                                    )
                                    .build()
                            )
                            .delegation(
                                ClientDelegation.builder().acknowledgementDelayMs(0L).build()
                            )
                            .idleTimeoutS(5L)
                            .addInput(
                                InitialItem.Developer.builder()
                                    .addContent(
                                        InitialItem.Developer.Content.builder()
                                            .text("text")
                                            .type(InitialItem.Developer.Content.Type.INPUT_TEXT)
                                            .build()
                                    )
                                    .id("id")
                                    .status(InitialItem.Developer.Status.INCOMPLETE)
                                    .type(InitialItem.Developer.Type.MESSAGE)
                                    .build()
                            )
                            .instructions("instructions")
                            .safetyIdentifier("safety_identifier")
                            .speechEagerness(SpeechEagerness.LOW)
                            .store(true)
                            .addTrigger(
                                DecisionTrigger.builder()
                                    .decisions(
                                        DecisionTrigger.Decisions.builder()
                                            .addQuestion(
                                                DecisionQuestion.Choice.builder()
                                                    .addChoice(
                                                        DecisionChoiceOption.builder()
                                                            .value("string")
                                                            .description("description")
                                                            .build()
                                                    )
                                                    .instructions("string")
                                                    .name("name")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .eventType(
                                        DecisionTrigger.EventType.SESSION_INPUT_TRANSCRIPT_DELTA
                                    )
                                    .build()
                            )
                            .wakePolicy(
                                MediaSessionConfig.WakePolicy.builder().vadThreshold(0.0).build()
                            )
                            .build()
                    )
                    .transport(LiveCreateParams.Transport.builder().sdp("x").build())
                    .build()
            )

        val live = liveFuture.get()
        live.validate()
    }
}
