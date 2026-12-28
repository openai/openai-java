// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.live.sessions

import com.openai.models.decisions.DecisionChoiceOption
import com.openai.models.live.BuiltInVoice
import com.openai.models.live.ClientDelegation
import com.openai.models.live.DecisionQuestion
import com.openai.models.live.DecisionTrigger
import com.openai.models.live.InitialItem
import com.openai.models.live.SpeechEagerness
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionAcceptParamsTest {

    @Test
    fun create() {
        SessionAcceptParams.builder()
            .sessionId("session_id")
            .session(
                SessionAcceptParams.Session.builder()
                    .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                    .audio(
                        SessionAcceptParams.Session.Audio.builder()
                            .output(
                                SessionAcceptParams.Session.Audio.Output.builder()
                                    .gainDb(0.0)
                                    .voice(BuiltInVoice.ALLOY)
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
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SessionAcceptParams.builder()
                .sessionId("session_id")
                .session(
                    SessionAcceptParams.Session.builder()
                        .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("session_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            SessionAcceptParams.builder()
                .sessionId("session_id")
                .session(
                    SessionAcceptParams.Session.builder()
                        .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                        .audio(
                            SessionAcceptParams.Session.Audio.builder()
                                .output(
                                    SessionAcceptParams.Session.Audio.Output.builder()
                                        .gainDb(0.0)
                                        .voice(BuiltInVoice.ALLOY)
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
                )
                .build()

        val body = params._body()

        assertThat(body.sessionOrThrow())
            .isEqualTo(
                SessionAcceptParams.Session.builder()
                    .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                    .audio(
                        SessionAcceptParams.Session.Audio.builder()
                            .output(
                                SessionAcceptParams.Session.Audio.Output.builder()
                                    .gainDb(0.0)
                                    .voice(BuiltInVoice.ALLOY)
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
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SessionAcceptParams.builder()
                .sessionId("session_id")
                .session(
                    SessionAcceptParams.Session.builder()
                        .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.sessionOrThrow())
            .isEqualTo(
                SessionAcceptParams.Session.builder()
                    .model(SessionAcceptParams.Session.Model.GPT_LIVE_1_1)
                    .build()
            )
    }
}
