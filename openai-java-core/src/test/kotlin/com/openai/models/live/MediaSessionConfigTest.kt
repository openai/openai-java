// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.live

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.decisions.DecisionChoiceOption
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MediaSessionConfigTest {

    @Test
    fun createAndRoundtrip() {
        val mediaSessionConfig =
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
                .delegation(ClientDelegation.builder().acknowledgementDelayMs(0L).build())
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
                        .eventType(DecisionTrigger.EventType.SESSION_INPUT_TRANSCRIPT_DELTA)
                        .build()
                )
                .wakePolicy(MediaSessionConfig.WakePolicy.builder().vadThreshold(0.0).build())
                .build()

        assertThat(mediaSessionConfig.model()).contains(MediaSessionConfig.Model.GPT_LIVE_1_1)
        assertThat(mediaSessionConfig.audio())
            .contains(
                MediaSessionConfig.Audio.builder()
                    .output(
                        MediaSessionConfig.Audio.Output.builder()
                            .gainDb(0.0)
                            .voice(BuiltInVoice.ALLOY)
                            .build()
                    )
                    .build()
            )
        assertThat(mediaSessionConfig.client())
            .contains(
                ClientConfig.builder()
                    .dataChannel(
                        DataChannelConfig.builder()
                            .allowedClientEventsOfStrings(listOf("string"))
                            .allowedServerEventsAll()
                            .build()
                    )
                    .build()
            )
        assertThat(mediaSessionConfig.delegation())
            .contains(
                MediaSessionConfig.Delegation.ofClient(
                    ClientDelegation.builder().acknowledgementDelayMs(0L).build()
                )
            )
        assertThat(mediaSessionConfig.idleTimeoutS()).contains(5L)
        assertThat(mediaSessionConfig.input().getOrNull())
            .containsExactly(
                InitialItem.ofDeveloper(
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
            )
        assertThat(mediaSessionConfig.instructions()).contains("instructions")
        assertThat(mediaSessionConfig.safetyIdentifier()).contains("safety_identifier")
        assertThat(mediaSessionConfig.speechEagerness()).contains(SpeechEagerness.LOW)
        assertThat(mediaSessionConfig.store()).contains(true)
        assertThat(mediaSessionConfig.triggers().getOrNull())
            .containsExactly(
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
                    .eventType(DecisionTrigger.EventType.SESSION_INPUT_TRANSCRIPT_DELTA)
                    .build()
            )
        assertThat(mediaSessionConfig.wakePolicy())
            .contains(MediaSessionConfig.WakePolicy.builder().vadThreshold(0.0).build())

        val jsonMapper = jsonMapper()

        val roundtrippedMediaSessionConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(mediaSessionConfig),
                jacksonTypeRef<MediaSessionConfig>(),
            )

        assertThat(roundtrippedMediaSessionConfig).isEqualTo(mediaSessionConfig)
    }
}
