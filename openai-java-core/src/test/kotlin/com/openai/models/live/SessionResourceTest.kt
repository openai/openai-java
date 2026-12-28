// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.live

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.decisions.DecisionChoiceOption
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionResourceTest {

    @Test
    fun createAndRoundtrip() {
        val sessionResource =
            SessionResource.builder()
                .id("id")
                .expiresAt(0L)
                .model(SessionResource.Model.GPT_LIVE_1_1)
                .audio(
                    SessionResource.Audio.builder()
                        .audioPcmFormat(AudioFormat.AudioPcm.Rate._16000)
                        .output(
                            SessionResource.Audio.Output.builder()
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
                .build()

        assertThat(sessionResource.id()).contains("id")
        assertThat(sessionResource.expiresAt()).contains(0L)
        assertThat(sessionResource.model()).contains(SessionResource.Model.GPT_LIVE_1_1)
        assertThat(sessionResource.audio())
            .contains(
                SessionResource.Audio.builder()
                    .audioPcmFormat(AudioFormat.AudioPcm.Rate._16000)
                    .output(
                        SessionResource.Audio.Output.builder()
                            .gainDb(0.0)
                            .voice(BuiltInVoice.ALLOY)
                            .build()
                    )
                    .build()
            )
        assertThat(sessionResource.client())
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
        assertThat(sessionResource.delegation())
            .contains(
                SessionResource.Delegation.ofClient(
                    ClientDelegation.builder().acknowledgementDelayMs(0L).build()
                )
            )
        assertThat(sessionResource.input().getOrNull())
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
        assertThat(sessionResource.instructions()).contains("instructions")
        assertThat(sessionResource.safetyIdentifier()).contains("safety_identifier")
        assertThat(sessionResource.speechEagerness()).contains(SpeechEagerness.LOW)
        assertThat(sessionResource.store()).contains(true)
        assertThat(sessionResource.triggers().getOrNull())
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

        val jsonMapper = jsonMapper()

        val roundtrippedSessionResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sessionResource),
                jacksonTypeRef<SessionResource>(),
            )

        assertThat(roundtrippedSessionResource).isEqualTo(sessionResource)
    }
}
