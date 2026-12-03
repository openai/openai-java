// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.live.sideband

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.live.CommentaryAppendedEvent
import com.openai.models.live.DecisionEvent
import com.openai.models.live.DecisionItemCreatedEvent
import com.openai.models.live.DecisionItemDeletedEvent
import com.openai.models.live.DelegationCreatedEvent
import com.openai.models.live.ErrorEvent
import com.openai.models.live.InfoEvent
import com.openai.models.live.InputAudioMutedEvent
import com.openai.models.live.InputAudioUnmutedEvent
import com.openai.models.live.InputTranscriptDeltaEvent
import com.openai.models.live.InstructionsAppendedEvent
import com.openai.models.live.OutputAudioDeltaEvent
import com.openai.models.live.OutputAudioFixturePlayedEvent
import com.openai.models.live.OutputAudioFixturePlayingEvent
import com.openai.models.live.OutputTranscriptDeltaEvent
import com.openai.models.live.ResponseEvent
import com.openai.models.live.SessionClosedEvent
import com.openai.models.live.SessionStartedEvent
import com.openai.models.live.SessionUpdatedEvent
import com.openai.models.live.SessionUsageUpdatedEvent
import com.openai.models.live.ThinkingAppendedEvent
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Server events received by an attached Live sideband WebSocket, including reflected input and
 * output audio and transport notifications.
 */
@JsonDeserialize(using = SidebandServerEvent.Deserializer::class)
@JsonSerialize(using = SidebandServerEvent.Serializer::class)
class SidebandServerEvent
private constructor(
    private val sessionStarted: SessionStartedEvent? = null,
    private val sessionUpdated: SessionUpdatedEvent? = null,
    private val sessionResumed: SessionResumed? = null,
    private val sessionPaused: SessionPaused? = null,
    private val sessionInputAudioMuted: InputAudioMutedEvent? = null,
    private val sessionInputAudioUnmuted: InputAudioUnmutedEvent? = null,
    private val sessionOutputAudioFixturePlaying: OutputAudioFixturePlayingEvent? = null,
    private val sessionOutputAudioFixturePlayed: OutputAudioFixturePlayedEvent? = null,
    private val sessionInstructionsAppended: InstructionsAppendedEvent? = null,
    private val sessionThinkingAppended: ThinkingAppendedEvent? = null,
    private val sessionCommentaryAppended: CommentaryAppendedEvent? = null,
    private val sessionInputTranscriptDelta: InputTranscriptDeltaEvent? = null,
    private val sessionOutputTranscriptDelta: OutputTranscriptDeltaEvent? = null,
    private val sessionDelegationCreated: DelegationCreatedEvent? = null,
    private val decisionEvent: DecisionEvent? = null,
    private val decisionItemCreated: DecisionItemCreatedEvent? = null,
    private val decisionItemDeleted: DecisionItemDeletedEvent? = null,
    private val responseEvent: ResponseEvent? = null,
    private val sessionUsageUpdated: SessionUsageUpdatedEvent? = null,
    private val sessionClosed: SessionClosedEvent? = null,
    private val errorEvent: ErrorEvent? = null,
    private val infoEvent: InfoEvent? = null,
    private val sessionInputAudioAppend: SessionInputAudioAppend? = null,
    private val sessionOutputAudioDelta: OutputAudioDeltaEvent? = null,
    private val transportDtmfReceived: TransportDtmfReceived? = null,
    private val transportDtmfSend: TransportDtmfSend? = null,
    private val transportDtmfSent: TransportDtmfSent? = null,
    private val transportRinging: TransportRinging? = null,
    private val transportAnswered: TransportAnswered? = null,
    private val transportFailed: TransportFailed? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * Returned when a Live session has started. Contains the resolved session configuration,
     * including server defaults.
     */
    fun sessionStarted(): Optional<SessionStartedEvent> = Optional.ofNullable(sessionStarted)

    /**
     * Returned when a Live session update is accepted. Contains the resolved session configuration
     * after the update.
     */
    fun sessionUpdated(): Optional<SessionUpdatedEvent> = Optional.ofNullable(sessionUpdated)

    /**
     * Sent when speech wakes inference and it is ready for audio in a Live WebRTC session. This
     * occurs on the first wake and after each later wake. Delivered to the sideband and, when
     * permitted by its event settings, the data channel.
     */
    fun sessionResumed(): Optional<SessionResumed> = Optional.ofNullable(sessionResumed)

    /**
     * Sent when the idle timeout pauses inference in a Live WebRTC session. The WebRTC connection,
     * sideband, and session ID persist. Delivered to the sideband and, when permitted by its event
     * settings, the data channel.
     */
    fun sessionPaused(): Optional<SessionPaused> = Optional.ofNullable(sessionPaused)

    /**
     * Acknowledges a session.input_audio.mute command. An independent input mute sends silence to
     * the model and preserves sideband audio reflection. Fixture playback does not emit this event.
     */
    fun sessionInputAudioMuted(): Optional<InputAudioMutedEvent> =
        Optional.ofNullable(sessionInputAudioMuted)

    /**
     * Acknowledges a session.input_audio.unmute command, removing the independent input mute. An
     * active audio fixture still pauses inference until playback finishes. Fixture playback does
     * not emit this event.
     */
    fun sessionInputAudioUnmuted(): Optional<InputAudioUnmutedEvent> =
        Optional.ofNullable(sessionInputAudioUnmuted)

    /**
     * The existing playback path has accepted the validated audio fixture. This acknowledgment does
     * not identify when the listener receives the first sample. The optional client_event_id echoes
     * the play command.
     */
    fun sessionOutputAudioFixturePlaying(): Optional<OutputAudioFixturePlayingEvent> =
        Optional.ofNullable(sessionOutputAudioFixturePlaying)

    /**
     * The complete audio fixture has drained from the server mixer and normal inference has
     * resumed. Transport buffers may still contain audio; this event does not prove listener-side
     * completion. The optional client_event_id echoes the play command. This event is not emitted
     * for canceled or failed playback.
     */
    fun sessionOutputAudioFixturePlayed(): Optional<OutputAudioFixturePlayedEvent> =
        Optional.ofNullable(sessionOutputAudioFixturePlayed)

    /**
     * Returned when a session.instructions.append command is accepted into the Live session
     * timeline. Acknowledges the appended instructions without guaranteeing that the model has
     * acted on them.
     */
    fun sessionInstructionsAppended(): Optional<InstructionsAppendedEvent> =
        Optional.ofNullable(sessionInstructionsAppended)

    /**
     * Returned when a session.thinking.append command is accepted into the Live session timeline.
     * Acknowledges the added reasoning context without guaranteeing any spoken output.
     */
    fun sessionThinkingAppended(): Optional<ThinkingAppendedEvent> =
        Optional.ofNullable(sessionThinkingAppended)

    /**
     * Returned when a session.commentary.append command is accepted into the Live session timeline.
     * Acknowledges the added commentary without guaranteeing exact wording or completed audio
     * playback.
     */
    fun sessionCommentaryAppended(): Optional<CommentaryAppendedEvent> =
        Optional.ofNullable(sessionCommentaryAppended)

    /**
     * A transcript fragment for user input audio in the Live session. Accumulate fragments in
     * delivery order; these events do not define complete turns or include a transcript-done event.
     */
    fun sessionInputTranscriptDelta(): Optional<InputTranscriptDeltaEvent> =
        Optional.ofNullable(sessionInputTranscriptDelta)

    /**
     * A transcript fragment for assistant output audio in the Live session. Accumulate fragments in
     * delivery order; these events do not define complete turns or include a transcript-done event.
     */
    fun sessionOutputTranscriptDelta(): Optional<OutputTranscriptDeltaEvent> =
        Optional.ofNullable(sessionOutputTranscriptDelta)

    /**
     * Returned when the Live model delegates work to your application, Responses, or Decisions.
     * Contains delegation metadata and the position on the session timeline where the work was
     * delegated.
     */
    fun sessionDelegationCreated(): Optional<DelegationCreatedEvent> =
        Optional.ofNullable(sessionDelegationCreated)

    /**
     * A Decision API event for a Live delegation or transcript trigger. For a trigger,
     * source_event_id identifies the transcript delta that caused this evaluation.
     */
    fun decisionEvent(): Optional<DecisionEvent> = Optional.ofNullable(decisionEvent)

    /** An input item was appended for future decisions. */
    fun decisionItemCreated(): Optional<DecisionItemCreatedEvent> =
        Optional.ofNullable(decisionItemCreated)

    /** An input item was removed from future decisions. */
    fun decisionItemDeleted(): Optional<DecisionItemDeletedEvent> =
        Optional.ofNullable(decisionItemDeleted)

    /**
     * A streaming Responses API event from a backend delegated to by the Live session. Use the
     * outer delegation_id to associate the nested stream with its Live delegation.
     */
    fun responseEvent(): Optional<ResponseEvent> = Optional.ofNullable(responseEvent)

    /**
     * Reports cumulative Live audio usage and, when available, the most recent context-window
     * usage. Delegated Responses token usage is reported separately in response.event events.
     */
    fun sessionUsageUpdated(): Optional<SessionUsageUpdatedEvent> =
        Optional.ofNullable(sessionUsageUpdated)

    /**
     * Returned after the Live session finishes finalizing, with the close reason, final session
     * snapshot, and cumulative audio usage. A connection closing without this event does not
     * confirm successful finalization.
     */
    fun sessionClosed(): Optional<SessionClosedEvent> = Optional.ofNullable(sessionClosed)

    /**
     * Reports an error in the Live session, such as an invalid client command. Use
     * error.client_event_id, when present, to identify the command that caused the error.
     */
    fun errorEvent(): Optional<ErrorEvent> = Optional.ofNullable(errorEvent)

    /**
     * An informational notice about the Live session, such as the event permissions applied to a
     * frontend data channel.
     */
    fun infoEvent(): Optional<InfoEvent> = Optional.ofNullable(infoEvent)

    /**
     * Input audio received from the primary transport and reflected to a Live sideband connection
     * before model-input muting.
     */
    fun sessionInputAudioAppend(): Optional<SessionInputAudioAppend> =
        Optional.ofNullable(sessionInputAudioAppend)

    /**
     * An audio chunk generated by the Live model. Decode and play primary WebSocket chunks in
     * delivery order using the configured session audio format. Sideband connections receive
     * reflected output audio with timestamps.
     */
    fun sessionOutputAudioDelta(): Optional<OutputAudioDeltaEvent> =
        Optional.ofNullable(sessionOutputAudioDelta)

    /** A SIP DTMF keypress received from the caller. Delivered only to sideband observers. */
    fun transportDtmfReceived(): Optional<TransportDtmfReceived> =
        Optional.ofNullable(transportDtmfReceived)

    /**
     * Legacy SIP DTMF delivery notification retained for SDK compatibility and saved events.
     * Current servers confirm delivery with transport.dtmf.sent; transport.dtmf.send is now the
     * client command.
     */
    fun transportDtmfSend(): Optional<TransportDtmfSend> = Optional.ofNullable(transportDtmfSend)

    /**
     * A SIP DTMF keypress successfully sent to the SIP trunk. Delivered only to sideband observers;
     * this is not a client command.
     */
    fun transportDtmfSent(): Optional<TransportDtmfSent> = Optional.ofNullable(transportDtmfSent)

    /**
     * The outbound SIP provider leg is ringing or providing early media. Delivered only to sideband
     * observers.
     */
    fun transportRinging(): Optional<TransportRinging> = Optional.ofNullable(transportRinging)

    /**
     * The outbound SIP provider leg answered and media is established. Delivered only to sideband
     * observers.
     */
    fun transportAnswered(): Optional<TransportAnswered> = Optional.ofNullable(transportAnswered)

    /** An asynchronous outbound SIP setup failure. Delivered only to sideband observers. */
    fun transportFailed(): Optional<TransportFailed> = Optional.ofNullable(transportFailed)

    fun isSessionStarted(): Boolean = sessionStarted != null

    fun isSessionUpdated(): Boolean = sessionUpdated != null

    fun isSessionResumed(): Boolean = sessionResumed != null

    fun isSessionPaused(): Boolean = sessionPaused != null

    fun isSessionInputAudioMuted(): Boolean = sessionInputAudioMuted != null

    fun isSessionInputAudioUnmuted(): Boolean = sessionInputAudioUnmuted != null

    fun isSessionOutputAudioFixturePlaying(): Boolean = sessionOutputAudioFixturePlaying != null

    fun isSessionOutputAudioFixturePlayed(): Boolean = sessionOutputAudioFixturePlayed != null

    fun isSessionInstructionsAppended(): Boolean = sessionInstructionsAppended != null

    fun isSessionThinkingAppended(): Boolean = sessionThinkingAppended != null

    fun isSessionCommentaryAppended(): Boolean = sessionCommentaryAppended != null

    fun isSessionInputTranscriptDelta(): Boolean = sessionInputTranscriptDelta != null

    fun isSessionOutputTranscriptDelta(): Boolean = sessionOutputTranscriptDelta != null

    fun isSessionDelegationCreated(): Boolean = sessionDelegationCreated != null

    fun isDecisionEvent(): Boolean = decisionEvent != null

    fun isDecisionItemCreated(): Boolean = decisionItemCreated != null

    fun isDecisionItemDeleted(): Boolean = decisionItemDeleted != null

    fun isResponseEvent(): Boolean = responseEvent != null

    fun isSessionUsageUpdated(): Boolean = sessionUsageUpdated != null

    fun isSessionClosed(): Boolean = sessionClosed != null

    fun isErrorEvent(): Boolean = errorEvent != null

    fun isInfoEvent(): Boolean = infoEvent != null

    fun isSessionInputAudioAppend(): Boolean = sessionInputAudioAppend != null

    fun isSessionOutputAudioDelta(): Boolean = sessionOutputAudioDelta != null

    fun isTransportDtmfReceived(): Boolean = transportDtmfReceived != null

    fun isTransportDtmfSend(): Boolean = transportDtmfSend != null

    fun isTransportDtmfSent(): Boolean = transportDtmfSent != null

    fun isTransportRinging(): Boolean = transportRinging != null

    fun isTransportAnswered(): Boolean = transportAnswered != null

    fun isTransportFailed(): Boolean = transportFailed != null

    /**
     * Returned when a Live session has started. Contains the resolved session configuration,
     * including server defaults.
     */
    fun asSessionStarted(): SessionStartedEvent = sessionStarted.getOrThrow("sessionStarted")

    /**
     * Returned when a Live session update is accepted. Contains the resolved session configuration
     * after the update.
     */
    fun asSessionUpdated(): SessionUpdatedEvent = sessionUpdated.getOrThrow("sessionUpdated")

    /**
     * Sent when speech wakes inference and it is ready for audio in a Live WebRTC session. This
     * occurs on the first wake and after each later wake. Delivered to the sideband and, when
     * permitted by its event settings, the data channel.
     */
    fun asSessionResumed(): SessionResumed = sessionResumed.getOrThrow("sessionResumed")

    /**
     * Sent when the idle timeout pauses inference in a Live WebRTC session. The WebRTC connection,
     * sideband, and session ID persist. Delivered to the sideband and, when permitted by its event
     * settings, the data channel.
     */
    fun asSessionPaused(): SessionPaused = sessionPaused.getOrThrow("sessionPaused")

    /**
     * Acknowledges a session.input_audio.mute command. An independent input mute sends silence to
     * the model and preserves sideband audio reflection. Fixture playback does not emit this event.
     */
    fun asSessionInputAudioMuted(): InputAudioMutedEvent =
        sessionInputAudioMuted.getOrThrow("sessionInputAudioMuted")

    /**
     * Acknowledges a session.input_audio.unmute command, removing the independent input mute. An
     * active audio fixture still pauses inference until playback finishes. Fixture playback does
     * not emit this event.
     */
    fun asSessionInputAudioUnmuted(): InputAudioUnmutedEvent =
        sessionInputAudioUnmuted.getOrThrow("sessionInputAudioUnmuted")

    /**
     * The existing playback path has accepted the validated audio fixture. This acknowledgment does
     * not identify when the listener receives the first sample. The optional client_event_id echoes
     * the play command.
     */
    fun asSessionOutputAudioFixturePlaying(): OutputAudioFixturePlayingEvent =
        sessionOutputAudioFixturePlaying.getOrThrow("sessionOutputAudioFixturePlaying")

    /**
     * The complete audio fixture has drained from the server mixer and normal inference has
     * resumed. Transport buffers may still contain audio; this event does not prove listener-side
     * completion. The optional client_event_id echoes the play command. This event is not emitted
     * for canceled or failed playback.
     */
    fun asSessionOutputAudioFixturePlayed(): OutputAudioFixturePlayedEvent =
        sessionOutputAudioFixturePlayed.getOrThrow("sessionOutputAudioFixturePlayed")

    /**
     * Returned when a session.instructions.append command is accepted into the Live session
     * timeline. Acknowledges the appended instructions without guaranteeing that the model has
     * acted on them.
     */
    fun asSessionInstructionsAppended(): InstructionsAppendedEvent =
        sessionInstructionsAppended.getOrThrow("sessionInstructionsAppended")

    /**
     * Returned when a session.thinking.append command is accepted into the Live session timeline.
     * Acknowledges the added reasoning context without guaranteeing any spoken output.
     */
    fun asSessionThinkingAppended(): ThinkingAppendedEvent =
        sessionThinkingAppended.getOrThrow("sessionThinkingAppended")

    /**
     * Returned when a session.commentary.append command is accepted into the Live session timeline.
     * Acknowledges the added commentary without guaranteeing exact wording or completed audio
     * playback.
     */
    fun asSessionCommentaryAppended(): CommentaryAppendedEvent =
        sessionCommentaryAppended.getOrThrow("sessionCommentaryAppended")

    /**
     * A transcript fragment for user input audio in the Live session. Accumulate fragments in
     * delivery order; these events do not define complete turns or include a transcript-done event.
     */
    fun asSessionInputTranscriptDelta(): InputTranscriptDeltaEvent =
        sessionInputTranscriptDelta.getOrThrow("sessionInputTranscriptDelta")

    /**
     * A transcript fragment for assistant output audio in the Live session. Accumulate fragments in
     * delivery order; these events do not define complete turns or include a transcript-done event.
     */
    fun asSessionOutputTranscriptDelta(): OutputTranscriptDeltaEvent =
        sessionOutputTranscriptDelta.getOrThrow("sessionOutputTranscriptDelta")

    /**
     * Returned when the Live model delegates work to your application, Responses, or Decisions.
     * Contains delegation metadata and the position on the session timeline where the work was
     * delegated.
     */
    fun asSessionDelegationCreated(): DelegationCreatedEvent =
        sessionDelegationCreated.getOrThrow("sessionDelegationCreated")

    /**
     * A Decision API event for a Live delegation or transcript trigger. For a trigger,
     * source_event_id identifies the transcript delta that caused this evaluation.
     */
    fun asDecisionEvent(): DecisionEvent = decisionEvent.getOrThrow("decisionEvent")

    /** An input item was appended for future decisions. */
    fun asDecisionItemCreated(): DecisionItemCreatedEvent =
        decisionItemCreated.getOrThrow("decisionItemCreated")

    /** An input item was removed from future decisions. */
    fun asDecisionItemDeleted(): DecisionItemDeletedEvent =
        decisionItemDeleted.getOrThrow("decisionItemDeleted")

    /**
     * A streaming Responses API event from a backend delegated to by the Live session. Use the
     * outer delegation_id to associate the nested stream with its Live delegation.
     */
    fun asResponseEvent(): ResponseEvent = responseEvent.getOrThrow("responseEvent")

    /**
     * Reports cumulative Live audio usage and, when available, the most recent context-window
     * usage. Delegated Responses token usage is reported separately in response.event events.
     */
    fun asSessionUsageUpdated(): SessionUsageUpdatedEvent =
        sessionUsageUpdated.getOrThrow("sessionUsageUpdated")

    /**
     * Returned after the Live session finishes finalizing, with the close reason, final session
     * snapshot, and cumulative audio usage. A connection closing without this event does not
     * confirm successful finalization.
     */
    fun asSessionClosed(): SessionClosedEvent = sessionClosed.getOrThrow("sessionClosed")

    /**
     * Reports an error in the Live session, such as an invalid client command. Use
     * error.client_event_id, when present, to identify the command that caused the error.
     */
    fun asErrorEvent(): ErrorEvent = errorEvent.getOrThrow("errorEvent")

    /**
     * An informational notice about the Live session, such as the event permissions applied to a
     * frontend data channel.
     */
    fun asInfoEvent(): InfoEvent = infoEvent.getOrThrow("infoEvent")

    /**
     * Input audio received from the primary transport and reflected to a Live sideband connection
     * before model-input muting.
     */
    fun asSessionInputAudioAppend(): SessionInputAudioAppend =
        sessionInputAudioAppend.getOrThrow("sessionInputAudioAppend")

    /**
     * An audio chunk generated by the Live model. Decode and play primary WebSocket chunks in
     * delivery order using the configured session audio format. Sideband connections receive
     * reflected output audio with timestamps.
     */
    fun asSessionOutputAudioDelta(): OutputAudioDeltaEvent =
        sessionOutputAudioDelta.getOrThrow("sessionOutputAudioDelta")

    /** A SIP DTMF keypress received from the caller. Delivered only to sideband observers. */
    fun asTransportDtmfReceived(): TransportDtmfReceived =
        transportDtmfReceived.getOrThrow("transportDtmfReceived")

    /**
     * Legacy SIP DTMF delivery notification retained for SDK compatibility and saved events.
     * Current servers confirm delivery with transport.dtmf.sent; transport.dtmf.send is now the
     * client command.
     */
    fun asTransportDtmfSend(): TransportDtmfSend = transportDtmfSend.getOrThrow("transportDtmfSend")

    /**
     * A SIP DTMF keypress successfully sent to the SIP trunk. Delivered only to sideband observers;
     * this is not a client command.
     */
    fun asTransportDtmfSent(): TransportDtmfSent = transportDtmfSent.getOrThrow("transportDtmfSent")

    /**
     * The outbound SIP provider leg is ringing or providing early media. Delivered only to sideband
     * observers.
     */
    fun asTransportRinging(): TransportRinging = transportRinging.getOrThrow("transportRinging")

    /**
     * The outbound SIP provider leg answered and media is established. Delivered only to sideband
     * observers.
     */
    fun asTransportAnswered(): TransportAnswered = transportAnswered.getOrThrow("transportAnswered")

    /** An asynchronous outbound SIP setup failure. Delivered only to sideband observers. */
    fun asTransportFailed(): TransportFailed = transportFailed.getOrThrow("transportFailed")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.openai.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = sidebandServerEvent.accept(new SidebandServerEvent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitSessionStarted(SessionStartedEvent sessionStarted) {
     *         return Optional.of(sessionStarted.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            sessionStarted != null -> visitor.visitSessionStarted(sessionStarted)
            sessionUpdated != null -> visitor.visitSessionUpdated(sessionUpdated)
            sessionResumed != null -> visitor.visitSessionResumed(sessionResumed)
            sessionPaused != null -> visitor.visitSessionPaused(sessionPaused)
            sessionInputAudioMuted != null ->
                visitor.visitSessionInputAudioMuted(sessionInputAudioMuted)
            sessionInputAudioUnmuted != null ->
                visitor.visitSessionInputAudioUnmuted(sessionInputAudioUnmuted)
            sessionOutputAudioFixturePlaying != null ->
                visitor.visitSessionOutputAudioFixturePlaying(sessionOutputAudioFixturePlaying)
            sessionOutputAudioFixturePlayed != null ->
                visitor.visitSessionOutputAudioFixturePlayed(sessionOutputAudioFixturePlayed)
            sessionInstructionsAppended != null ->
                visitor.visitSessionInstructionsAppended(sessionInstructionsAppended)
            sessionThinkingAppended != null ->
                visitor.visitSessionThinkingAppended(sessionThinkingAppended)
            sessionCommentaryAppended != null ->
                visitor.visitSessionCommentaryAppended(sessionCommentaryAppended)
            sessionInputTranscriptDelta != null ->
                visitor.visitSessionInputTranscriptDelta(sessionInputTranscriptDelta)
            sessionOutputTranscriptDelta != null ->
                visitor.visitSessionOutputTranscriptDelta(sessionOutputTranscriptDelta)
            sessionDelegationCreated != null ->
                visitor.visitSessionDelegationCreated(sessionDelegationCreated)
            decisionEvent != null -> visitor.visitDecisionEvent(decisionEvent)
            decisionItemCreated != null -> visitor.visitDecisionItemCreated(decisionItemCreated)
            decisionItemDeleted != null -> visitor.visitDecisionItemDeleted(decisionItemDeleted)
            responseEvent != null -> visitor.visitResponseEvent(responseEvent)
            sessionUsageUpdated != null -> visitor.visitSessionUsageUpdated(sessionUsageUpdated)
            sessionClosed != null -> visitor.visitSessionClosed(sessionClosed)
            errorEvent != null -> visitor.visitErrorEvent(errorEvent)
            infoEvent != null -> visitor.visitInfoEvent(infoEvent)
            sessionInputAudioAppend != null ->
                visitor.visitSessionInputAudioAppend(sessionInputAudioAppend)
            sessionOutputAudioDelta != null ->
                visitor.visitSessionOutputAudioDelta(sessionOutputAudioDelta)
            transportDtmfReceived != null ->
                visitor.visitTransportDtmfReceived(transportDtmfReceived)
            transportDtmfSend != null -> visitor.visitTransportDtmfSend(transportDtmfSend)
            transportDtmfSent != null -> visitor.visitTransportDtmfSent(transportDtmfSent)
            transportRinging != null -> visitor.visitTransportRinging(transportRinging)
            transportAnswered != null -> visitor.visitTransportAnswered(transportAnswered)
            transportFailed != null -> visitor.visitTransportFailed(transportFailed)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): SidebandServerEvent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitSessionStarted(sessionStarted: SessionStartedEvent) {
                    sessionStarted.validate()
                }

                override fun visitSessionUpdated(sessionUpdated: SessionUpdatedEvent) {
                    sessionUpdated.validate()
                }

                override fun visitSessionResumed(sessionResumed: SessionResumed) {
                    sessionResumed.validate()
                }

                override fun visitSessionPaused(sessionPaused: SessionPaused) {
                    sessionPaused.validate()
                }

                override fun visitSessionInputAudioMuted(
                    sessionInputAudioMuted: InputAudioMutedEvent
                ) {
                    sessionInputAudioMuted.validate()
                }

                override fun visitSessionInputAudioUnmuted(
                    sessionInputAudioUnmuted: InputAudioUnmutedEvent
                ) {
                    sessionInputAudioUnmuted.validate()
                }

                override fun visitSessionOutputAudioFixturePlaying(
                    sessionOutputAudioFixturePlaying: OutputAudioFixturePlayingEvent
                ) {
                    sessionOutputAudioFixturePlaying.validate()
                }

                override fun visitSessionOutputAudioFixturePlayed(
                    sessionOutputAudioFixturePlayed: OutputAudioFixturePlayedEvent
                ) {
                    sessionOutputAudioFixturePlayed.validate()
                }

                override fun visitSessionInstructionsAppended(
                    sessionInstructionsAppended: InstructionsAppendedEvent
                ) {
                    sessionInstructionsAppended.validate()
                }

                override fun visitSessionThinkingAppended(
                    sessionThinkingAppended: ThinkingAppendedEvent
                ) {
                    sessionThinkingAppended.validate()
                }

                override fun visitSessionCommentaryAppended(
                    sessionCommentaryAppended: CommentaryAppendedEvent
                ) {
                    sessionCommentaryAppended.validate()
                }

                override fun visitSessionInputTranscriptDelta(
                    sessionInputTranscriptDelta: InputTranscriptDeltaEvent
                ) {
                    sessionInputTranscriptDelta.validate()
                }

                override fun visitSessionOutputTranscriptDelta(
                    sessionOutputTranscriptDelta: OutputTranscriptDeltaEvent
                ) {
                    sessionOutputTranscriptDelta.validate()
                }

                override fun visitSessionDelegationCreated(
                    sessionDelegationCreated: DelegationCreatedEvent
                ) {
                    sessionDelegationCreated.validate()
                }

                override fun visitDecisionEvent(decisionEvent: DecisionEvent) {
                    decisionEvent.validate()
                }

                override fun visitDecisionItemCreated(
                    decisionItemCreated: DecisionItemCreatedEvent
                ) {
                    decisionItemCreated.validate()
                }

                override fun visitDecisionItemDeleted(
                    decisionItemDeleted: DecisionItemDeletedEvent
                ) {
                    decisionItemDeleted.validate()
                }

                override fun visitResponseEvent(responseEvent: ResponseEvent) {
                    responseEvent.validate()
                }

                override fun visitSessionUsageUpdated(
                    sessionUsageUpdated: SessionUsageUpdatedEvent
                ) {
                    sessionUsageUpdated.validate()
                }

                override fun visitSessionClosed(sessionClosed: SessionClosedEvent) {
                    sessionClosed.validate()
                }

                override fun visitErrorEvent(errorEvent: ErrorEvent) {
                    errorEvent.validate()
                }

                override fun visitInfoEvent(infoEvent: InfoEvent) {
                    infoEvent.validate()
                }

                override fun visitSessionInputAudioAppend(
                    sessionInputAudioAppend: SessionInputAudioAppend
                ) {
                    sessionInputAudioAppend.validate()
                }

                override fun visitSessionOutputAudioDelta(
                    sessionOutputAudioDelta: OutputAudioDeltaEvent
                ) {
                    sessionOutputAudioDelta.validate()
                }

                override fun visitTransportDtmfReceived(
                    transportDtmfReceived: TransportDtmfReceived
                ) {
                    transportDtmfReceived.validate()
                }

                override fun visitTransportDtmfSend(transportDtmfSend: TransportDtmfSend) {
                    transportDtmfSend.validate()
                }

                override fun visitTransportDtmfSent(transportDtmfSent: TransportDtmfSent) {
                    transportDtmfSent.validate()
                }

                override fun visitTransportRinging(transportRinging: TransportRinging) {
                    transportRinging.validate()
                }

                override fun visitTransportAnswered(transportAnswered: TransportAnswered) {
                    transportAnswered.validate()
                }

                override fun visitTransportFailed(transportFailed: TransportFailed) {
                    transportFailed.validate()
                }
            }
        )
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: OpenAIInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitSessionStarted(sessionStarted: SessionStartedEvent) =
                    sessionStarted.validity()

                override fun visitSessionUpdated(sessionUpdated: SessionUpdatedEvent) =
                    sessionUpdated.validity()

                override fun visitSessionResumed(sessionResumed: SessionResumed) =
                    sessionResumed.validity()

                override fun visitSessionPaused(sessionPaused: SessionPaused) =
                    sessionPaused.validity()

                override fun visitSessionInputAudioMuted(
                    sessionInputAudioMuted: InputAudioMutedEvent
                ) = sessionInputAudioMuted.validity()

                override fun visitSessionInputAudioUnmuted(
                    sessionInputAudioUnmuted: InputAudioUnmutedEvent
                ) = sessionInputAudioUnmuted.validity()

                override fun visitSessionOutputAudioFixturePlaying(
                    sessionOutputAudioFixturePlaying: OutputAudioFixturePlayingEvent
                ) = sessionOutputAudioFixturePlaying.validity()

                override fun visitSessionOutputAudioFixturePlayed(
                    sessionOutputAudioFixturePlayed: OutputAudioFixturePlayedEvent
                ) = sessionOutputAudioFixturePlayed.validity()

                override fun visitSessionInstructionsAppended(
                    sessionInstructionsAppended: InstructionsAppendedEvent
                ) = sessionInstructionsAppended.validity()

                override fun visitSessionThinkingAppended(
                    sessionThinkingAppended: ThinkingAppendedEvent
                ) = sessionThinkingAppended.validity()

                override fun visitSessionCommentaryAppended(
                    sessionCommentaryAppended: CommentaryAppendedEvent
                ) = sessionCommentaryAppended.validity()

                override fun visitSessionInputTranscriptDelta(
                    sessionInputTranscriptDelta: InputTranscriptDeltaEvent
                ) = sessionInputTranscriptDelta.validity()

                override fun visitSessionOutputTranscriptDelta(
                    sessionOutputTranscriptDelta: OutputTranscriptDeltaEvent
                ) = sessionOutputTranscriptDelta.validity()

                override fun visitSessionDelegationCreated(
                    sessionDelegationCreated: DelegationCreatedEvent
                ) = sessionDelegationCreated.validity()

                override fun visitDecisionEvent(decisionEvent: DecisionEvent) =
                    decisionEvent.validity()

                override fun visitDecisionItemCreated(
                    decisionItemCreated: DecisionItemCreatedEvent
                ) = decisionItemCreated.validity()

                override fun visitDecisionItemDeleted(
                    decisionItemDeleted: DecisionItemDeletedEvent
                ) = decisionItemDeleted.validity()

                override fun visitResponseEvent(responseEvent: ResponseEvent) =
                    responseEvent.validity()

                override fun visitSessionUsageUpdated(
                    sessionUsageUpdated: SessionUsageUpdatedEvent
                ) = sessionUsageUpdated.validity()

                override fun visitSessionClosed(sessionClosed: SessionClosedEvent) =
                    sessionClosed.validity()

                override fun visitErrorEvent(errorEvent: ErrorEvent) = errorEvent.validity()

                override fun visitInfoEvent(infoEvent: InfoEvent) = infoEvent.validity()

                override fun visitSessionInputAudioAppend(
                    sessionInputAudioAppend: SessionInputAudioAppend
                ) = sessionInputAudioAppend.validity()

                override fun visitSessionOutputAudioDelta(
                    sessionOutputAudioDelta: OutputAudioDeltaEvent
                ) = sessionOutputAudioDelta.validity()

                override fun visitTransportDtmfReceived(
                    transportDtmfReceived: TransportDtmfReceived
                ) = transportDtmfReceived.validity()

                override fun visitTransportDtmfSend(transportDtmfSend: TransportDtmfSend) =
                    transportDtmfSend.validity()

                override fun visitTransportDtmfSent(transportDtmfSent: TransportDtmfSent) =
                    transportDtmfSent.validity()

                override fun visitTransportRinging(transportRinging: TransportRinging) =
                    transportRinging.validity()

                override fun visitTransportAnswered(transportAnswered: TransportAnswered) =
                    transportAnswered.validity()

                override fun visitTransportFailed(transportFailed: TransportFailed) =
                    transportFailed.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SidebandServerEvent &&
            sessionStarted == other.sessionStarted &&
            sessionUpdated == other.sessionUpdated &&
            sessionResumed == other.sessionResumed &&
            sessionPaused == other.sessionPaused &&
            sessionInputAudioMuted == other.sessionInputAudioMuted &&
            sessionInputAudioUnmuted == other.sessionInputAudioUnmuted &&
            sessionOutputAudioFixturePlaying == other.sessionOutputAudioFixturePlaying &&
            sessionOutputAudioFixturePlayed == other.sessionOutputAudioFixturePlayed &&
            sessionInstructionsAppended == other.sessionInstructionsAppended &&
            sessionThinkingAppended == other.sessionThinkingAppended &&
            sessionCommentaryAppended == other.sessionCommentaryAppended &&
            sessionInputTranscriptDelta == other.sessionInputTranscriptDelta &&
            sessionOutputTranscriptDelta == other.sessionOutputTranscriptDelta &&
            sessionDelegationCreated == other.sessionDelegationCreated &&
            decisionEvent == other.decisionEvent &&
            decisionItemCreated == other.decisionItemCreated &&
            decisionItemDeleted == other.decisionItemDeleted &&
            responseEvent == other.responseEvent &&
            sessionUsageUpdated == other.sessionUsageUpdated &&
            sessionClosed == other.sessionClosed &&
            errorEvent == other.errorEvent &&
            infoEvent == other.infoEvent &&
            sessionInputAudioAppend == other.sessionInputAudioAppend &&
            sessionOutputAudioDelta == other.sessionOutputAudioDelta &&
            transportDtmfReceived == other.transportDtmfReceived &&
            transportDtmfSend == other.transportDtmfSend &&
            transportDtmfSent == other.transportDtmfSent &&
            transportRinging == other.transportRinging &&
            transportAnswered == other.transportAnswered &&
            transportFailed == other.transportFailed &&
            (sessionStarted != null ||
                sessionUpdated != null ||
                sessionResumed != null ||
                sessionPaused != null ||
                sessionInputAudioMuted != null ||
                sessionInputAudioUnmuted != null ||
                sessionOutputAudioFixturePlaying != null ||
                sessionOutputAudioFixturePlayed != null ||
                sessionInstructionsAppended != null ||
                sessionThinkingAppended != null ||
                sessionCommentaryAppended != null ||
                sessionInputTranscriptDelta != null ||
                sessionOutputTranscriptDelta != null ||
                sessionDelegationCreated != null ||
                decisionEvent != null ||
                decisionItemCreated != null ||
                decisionItemDeleted != null ||
                responseEvent != null ||
                sessionUsageUpdated != null ||
                sessionClosed != null ||
                errorEvent != null ||
                infoEvent != null ||
                sessionInputAudioAppend != null ||
                sessionOutputAudioDelta != null ||
                transportDtmfReceived != null ||
                transportDtmfSend != null ||
                transportDtmfSent != null ||
                transportRinging != null ||
                transportAnswered != null ||
                transportFailed != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            sessionStarted == null &&
                sessionUpdated == null &&
                sessionResumed == null &&
                sessionPaused == null &&
                sessionInputAudioMuted == null &&
                sessionInputAudioUnmuted == null &&
                sessionOutputAudioFixturePlaying == null &&
                sessionOutputAudioFixturePlayed == null &&
                sessionInstructionsAppended == null &&
                sessionThinkingAppended == null &&
                sessionCommentaryAppended == null &&
                sessionInputTranscriptDelta == null &&
                sessionOutputTranscriptDelta == null &&
                sessionDelegationCreated == null &&
                decisionEvent == null &&
                decisionItemCreated == null &&
                decisionItemDeleted == null &&
                responseEvent == null &&
                sessionUsageUpdated == null &&
                sessionClosed == null &&
                errorEvent == null &&
                infoEvent == null &&
                sessionInputAudioAppend == null &&
                sessionOutputAudioDelta == null &&
                transportDtmfReceived == null &&
                transportDtmfSend == null &&
                transportDtmfSent == null &&
                transportRinging == null &&
                transportAnswered == null &&
                transportFailed == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                sessionStarted,
                sessionUpdated,
                sessionResumed,
                sessionPaused,
                sessionInputAudioMuted,
                sessionInputAudioUnmuted,
                sessionOutputAudioFixturePlaying,
                sessionOutputAudioFixturePlayed,
                sessionInstructionsAppended,
                sessionThinkingAppended,
                sessionCommentaryAppended,
                sessionInputTranscriptDelta,
                sessionOutputTranscriptDelta,
                sessionDelegationCreated,
                decisionEvent,
                decisionItemCreated,
                decisionItemDeleted,
                responseEvent,
                sessionUsageUpdated,
                sessionClosed,
                errorEvent,
                infoEvent,
                sessionInputAudioAppend,
                sessionOutputAudioDelta,
                transportDtmfReceived,
                transportDtmfSend,
                transportDtmfSent,
                transportRinging,
                transportAnswered,
                transportFailed,
            )

    override fun toString(): String =
        when {
            sessionStarted != null -> "SidebandServerEvent{sessionStarted=$sessionStarted}"
            sessionUpdated != null -> "SidebandServerEvent{sessionUpdated=$sessionUpdated}"
            sessionResumed != null -> "SidebandServerEvent{sessionResumed=$sessionResumed}"
            sessionPaused != null -> "SidebandServerEvent{sessionPaused=$sessionPaused}"
            sessionInputAudioMuted != null ->
                "SidebandServerEvent{sessionInputAudioMuted=$sessionInputAudioMuted}"
            sessionInputAudioUnmuted != null ->
                "SidebandServerEvent{sessionInputAudioUnmuted=$sessionInputAudioUnmuted}"
            sessionOutputAudioFixturePlaying != null ->
                "SidebandServerEvent{sessionOutputAudioFixturePlaying=$sessionOutputAudioFixturePlaying}"
            sessionOutputAudioFixturePlayed != null ->
                "SidebandServerEvent{sessionOutputAudioFixturePlayed=$sessionOutputAudioFixturePlayed}"
            sessionInstructionsAppended != null ->
                "SidebandServerEvent{sessionInstructionsAppended=$sessionInstructionsAppended}"
            sessionThinkingAppended != null ->
                "SidebandServerEvent{sessionThinkingAppended=$sessionThinkingAppended}"
            sessionCommentaryAppended != null ->
                "SidebandServerEvent{sessionCommentaryAppended=$sessionCommentaryAppended}"
            sessionInputTranscriptDelta != null ->
                "SidebandServerEvent{sessionInputTranscriptDelta=$sessionInputTranscriptDelta}"
            sessionOutputTranscriptDelta != null ->
                "SidebandServerEvent{sessionOutputTranscriptDelta=$sessionOutputTranscriptDelta}"
            sessionDelegationCreated != null ->
                "SidebandServerEvent{sessionDelegationCreated=$sessionDelegationCreated}"
            decisionEvent != null -> "SidebandServerEvent{decisionEvent=$decisionEvent}"
            decisionItemCreated != null ->
                "SidebandServerEvent{decisionItemCreated=$decisionItemCreated}"
            decisionItemDeleted != null ->
                "SidebandServerEvent{decisionItemDeleted=$decisionItemDeleted}"
            responseEvent != null -> "SidebandServerEvent{responseEvent=$responseEvent}"
            sessionUsageUpdated != null ->
                "SidebandServerEvent{sessionUsageUpdated=$sessionUsageUpdated}"
            sessionClosed != null -> "SidebandServerEvent{sessionClosed=$sessionClosed}"
            errorEvent != null -> "SidebandServerEvent{errorEvent=$errorEvent}"
            infoEvent != null -> "SidebandServerEvent{infoEvent=$infoEvent}"
            sessionInputAudioAppend != null ->
                "SidebandServerEvent{sessionInputAudioAppend=$sessionInputAudioAppend}"
            sessionOutputAudioDelta != null ->
                "SidebandServerEvent{sessionOutputAudioDelta=$sessionOutputAudioDelta}"
            transportDtmfReceived != null ->
                "SidebandServerEvent{transportDtmfReceived=$transportDtmfReceived}"
            transportDtmfSend != null -> "SidebandServerEvent{transportDtmfSend=$transportDtmfSend}"
            transportDtmfSent != null -> "SidebandServerEvent{transportDtmfSent=$transportDtmfSent}"
            transportRinging != null -> "SidebandServerEvent{transportRinging=$transportRinging}"
            transportAnswered != null -> "SidebandServerEvent{transportAnswered=$transportAnswered}"
            transportFailed != null -> "SidebandServerEvent{transportFailed=$transportFailed}"
            _json != null -> "SidebandServerEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid SidebandServerEvent")
        }

    companion object {

        /**
         * Returned when a Live session has started. Contains the resolved session configuration,
         * including server defaults.
         */
        @JvmStatic
        fun ofSessionStarted(sessionStarted: SessionStartedEvent) =
            SidebandServerEvent(sessionStarted = sessionStarted)

        /**
         * Returned when a Live session update is accepted. Contains the resolved session
         * configuration after the update.
         */
        @JvmStatic
        fun ofSessionUpdated(sessionUpdated: SessionUpdatedEvent) =
            SidebandServerEvent(sessionUpdated = sessionUpdated)

        /**
         * Sent when speech wakes inference and it is ready for audio in a Live WebRTC session. This
         * occurs on the first wake and after each later wake. Delivered to the sideband and, when
         * permitted by its event settings, the data channel.
         */
        @JvmStatic
        fun ofSessionResumed(sessionResumed: SessionResumed) =
            SidebandServerEvent(sessionResumed = sessionResumed)

        /**
         * Sent when the idle timeout pauses inference in a Live WebRTC session. The WebRTC
         * connection, sideband, and session ID persist. Delivered to the sideband and, when
         * permitted by its event settings, the data channel.
         */
        @JvmStatic
        fun ofSessionPaused(sessionPaused: SessionPaused) =
            SidebandServerEvent(sessionPaused = sessionPaused)

        /**
         * Acknowledges a session.input_audio.mute command. An independent input mute sends silence
         * to the model and preserves sideband audio reflection. Fixture playback does not emit this
         * event.
         */
        @JvmStatic
        fun ofSessionInputAudioMuted(sessionInputAudioMuted: InputAudioMutedEvent) =
            SidebandServerEvent(sessionInputAudioMuted = sessionInputAudioMuted)

        /**
         * Acknowledges a session.input_audio.unmute command, removing the independent input mute.
         * An active audio fixture still pauses inference until playback finishes. Fixture playback
         * does not emit this event.
         */
        @JvmStatic
        fun ofSessionInputAudioUnmuted(sessionInputAudioUnmuted: InputAudioUnmutedEvent) =
            SidebandServerEvent(sessionInputAudioUnmuted = sessionInputAudioUnmuted)

        /**
         * The existing playback path has accepted the validated audio fixture. This acknowledgment
         * does not identify when the listener receives the first sample. The optional
         * client_event_id echoes the play command.
         */
        @JvmStatic
        fun ofSessionOutputAudioFixturePlaying(
            sessionOutputAudioFixturePlaying: OutputAudioFixturePlayingEvent
        ) = SidebandServerEvent(sessionOutputAudioFixturePlaying = sessionOutputAudioFixturePlaying)

        /**
         * The complete audio fixture has drained from the server mixer and normal inference has
         * resumed. Transport buffers may still contain audio; this event does not prove
         * listener-side completion. The optional client_event_id echoes the play command. This
         * event is not emitted for canceled or failed playback.
         */
        @JvmStatic
        fun ofSessionOutputAudioFixturePlayed(
            sessionOutputAudioFixturePlayed: OutputAudioFixturePlayedEvent
        ) = SidebandServerEvent(sessionOutputAudioFixturePlayed = sessionOutputAudioFixturePlayed)

        /**
         * Returned when a session.instructions.append command is accepted into the Live session
         * timeline. Acknowledges the appended instructions without guaranteeing that the model has
         * acted on them.
         */
        @JvmStatic
        fun ofSessionInstructionsAppended(sessionInstructionsAppended: InstructionsAppendedEvent) =
            SidebandServerEvent(sessionInstructionsAppended = sessionInstructionsAppended)

        /**
         * Returned when a session.thinking.append command is accepted into the Live session
         * timeline. Acknowledges the added reasoning context without guaranteeing any spoken
         * output.
         */
        @JvmStatic
        fun ofSessionThinkingAppended(sessionThinkingAppended: ThinkingAppendedEvent) =
            SidebandServerEvent(sessionThinkingAppended = sessionThinkingAppended)

        /**
         * Returned when a session.commentary.append command is accepted into the Live session
         * timeline. Acknowledges the added commentary without guaranteeing exact wording or
         * completed audio playback.
         */
        @JvmStatic
        fun ofSessionCommentaryAppended(sessionCommentaryAppended: CommentaryAppendedEvent) =
            SidebandServerEvent(sessionCommentaryAppended = sessionCommentaryAppended)

        /**
         * A transcript fragment for user input audio in the Live session. Accumulate fragments in
         * delivery order; these events do not define complete turns or include a transcript-done
         * event.
         */
        @JvmStatic
        fun ofSessionInputTranscriptDelta(sessionInputTranscriptDelta: InputTranscriptDeltaEvent) =
            SidebandServerEvent(sessionInputTranscriptDelta = sessionInputTranscriptDelta)

        /**
         * A transcript fragment for assistant output audio in the Live session. Accumulate
         * fragments in delivery order; these events do not define complete turns or include a
         * transcript-done event.
         */
        @JvmStatic
        fun ofSessionOutputTranscriptDelta(
            sessionOutputTranscriptDelta: OutputTranscriptDeltaEvent
        ) = SidebandServerEvent(sessionOutputTranscriptDelta = sessionOutputTranscriptDelta)

        /**
         * Returned when the Live model delegates work to your application, Responses, or Decisions.
         * Contains delegation metadata and the position on the session timeline where the work was
         * delegated.
         */
        @JvmStatic
        fun ofSessionDelegationCreated(sessionDelegationCreated: DelegationCreatedEvent) =
            SidebandServerEvent(sessionDelegationCreated = sessionDelegationCreated)

        /**
         * A Decision API event for a Live delegation or transcript trigger. For a trigger,
         * source_event_id identifies the transcript delta that caused this evaluation.
         */
        @JvmStatic
        fun ofDecisionEvent(decisionEvent: DecisionEvent) =
            SidebandServerEvent(decisionEvent = decisionEvent)

        /** An input item was appended for future decisions. */
        @JvmStatic
        fun ofDecisionItemCreated(decisionItemCreated: DecisionItemCreatedEvent) =
            SidebandServerEvent(decisionItemCreated = decisionItemCreated)

        /** An input item was removed from future decisions. */
        @JvmStatic
        fun ofDecisionItemDeleted(decisionItemDeleted: DecisionItemDeletedEvent) =
            SidebandServerEvent(decisionItemDeleted = decisionItemDeleted)

        /**
         * A streaming Responses API event from a backend delegated to by the Live session. Use the
         * outer delegation_id to associate the nested stream with its Live delegation.
         */
        @JvmStatic
        fun ofResponseEvent(responseEvent: ResponseEvent) =
            SidebandServerEvent(responseEvent = responseEvent)

        /**
         * Reports cumulative Live audio usage and, when available, the most recent context-window
         * usage. Delegated Responses token usage is reported separately in response.event events.
         */
        @JvmStatic
        fun ofSessionUsageUpdated(sessionUsageUpdated: SessionUsageUpdatedEvent) =
            SidebandServerEvent(sessionUsageUpdated = sessionUsageUpdated)

        /**
         * Returned after the Live session finishes finalizing, with the close reason, final session
         * snapshot, and cumulative audio usage. A connection closing without this event does not
         * confirm successful finalization.
         */
        @JvmStatic
        fun ofSessionClosed(sessionClosed: SessionClosedEvent) =
            SidebandServerEvent(sessionClosed = sessionClosed)

        /**
         * Reports an error in the Live session, such as an invalid client command. Use
         * error.client_event_id, when present, to identify the command that caused the error.
         */
        @JvmStatic
        fun ofErrorEvent(errorEvent: ErrorEvent) = SidebandServerEvent(errorEvent = errorEvent)

        /**
         * An informational notice about the Live session, such as the event permissions applied to
         * a frontend data channel.
         */
        @JvmStatic
        fun ofInfoEvent(infoEvent: InfoEvent) = SidebandServerEvent(infoEvent = infoEvent)

        /**
         * Input audio received from the primary transport and reflected to a Live sideband
         * connection before model-input muting.
         */
        @JvmStatic
        fun ofSessionInputAudioAppend(sessionInputAudioAppend: SessionInputAudioAppend) =
            SidebandServerEvent(sessionInputAudioAppend = sessionInputAudioAppend)

        /**
         * An audio chunk generated by the Live model. Decode and play primary WebSocket chunks in
         * delivery order using the configured session audio format. Sideband connections receive
         * reflected output audio with timestamps.
         */
        @JvmStatic
        fun ofSessionOutputAudioDelta(sessionOutputAudioDelta: OutputAudioDeltaEvent) =
            SidebandServerEvent(sessionOutputAudioDelta = sessionOutputAudioDelta)

        /** A SIP DTMF keypress received from the caller. Delivered only to sideband observers. */
        @JvmStatic
        fun ofTransportDtmfReceived(transportDtmfReceived: TransportDtmfReceived) =
            SidebandServerEvent(transportDtmfReceived = transportDtmfReceived)

        /**
         * Legacy SIP DTMF delivery notification retained for SDK compatibility and saved events.
         * Current servers confirm delivery with transport.dtmf.sent; transport.dtmf.send is now the
         * client command.
         */
        @JvmStatic
        fun ofTransportDtmfSend(transportDtmfSend: TransportDtmfSend) =
            SidebandServerEvent(transportDtmfSend = transportDtmfSend)

        /**
         * A SIP DTMF keypress successfully sent to the SIP trunk. Delivered only to sideband
         * observers; this is not a client command.
         */
        @JvmStatic
        fun ofTransportDtmfSent(transportDtmfSent: TransportDtmfSent) =
            SidebandServerEvent(transportDtmfSent = transportDtmfSent)

        /**
         * The outbound SIP provider leg is ringing or providing early media. Delivered only to
         * sideband observers.
         */
        @JvmStatic
        fun ofTransportRinging(transportRinging: TransportRinging) =
            SidebandServerEvent(transportRinging = transportRinging)

        /**
         * The outbound SIP provider leg answered and media is established. Delivered only to
         * sideband observers.
         */
        @JvmStatic
        fun ofTransportAnswered(transportAnswered: TransportAnswered) =
            SidebandServerEvent(transportAnswered = transportAnswered)

        /** An asynchronous outbound SIP setup failure. Delivered only to sideband observers. */
        @JvmStatic
        fun ofTransportFailed(transportFailed: TransportFailed) =
            SidebandServerEvent(transportFailed = transportFailed)
    }

    /**
     * An interface that defines how to map each variant of [SidebandServerEvent] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /**
         * Returned when a Live session has started. Contains the resolved session configuration,
         * including server defaults.
         */
        fun visitSessionStarted(sessionStarted: SessionStartedEvent): T =
            unknown(JsonValue.from(sessionStarted))

        /**
         * Returned when a Live session update is accepted. Contains the resolved session
         * configuration after the update.
         */
        fun visitSessionUpdated(sessionUpdated: SessionUpdatedEvent): T =
            unknown(JsonValue.from(sessionUpdated))

        /**
         * Sent when speech wakes inference and it is ready for audio in a Live WebRTC session. This
         * occurs on the first wake and after each later wake. Delivered to the sideband and, when
         * permitted by its event settings, the data channel.
         */
        fun visitSessionResumed(sessionResumed: SessionResumed): T =
            unknown(JsonValue.from(sessionResumed))

        /**
         * Sent when the idle timeout pauses inference in a Live WebRTC session. The WebRTC
         * connection, sideband, and session ID persist. Delivered to the sideband and, when
         * permitted by its event settings, the data channel.
         */
        fun visitSessionPaused(sessionPaused: SessionPaused): T =
            unknown(JsonValue.from(sessionPaused))

        /**
         * Acknowledges a session.input_audio.mute command. An independent input mute sends silence
         * to the model and preserves sideband audio reflection. Fixture playback does not emit this
         * event.
         */
        fun visitSessionInputAudioMuted(sessionInputAudioMuted: InputAudioMutedEvent): T =
            unknown(JsonValue.from(sessionInputAudioMuted))

        /**
         * Acknowledges a session.input_audio.unmute command, removing the independent input mute.
         * An active audio fixture still pauses inference until playback finishes. Fixture playback
         * does not emit this event.
         */
        fun visitSessionInputAudioUnmuted(sessionInputAudioUnmuted: InputAudioUnmutedEvent): T =
            unknown(JsonValue.from(sessionInputAudioUnmuted))

        /**
         * The existing playback path has accepted the validated audio fixture. This acknowledgment
         * does not identify when the listener receives the first sample. The optional
         * client_event_id echoes the play command.
         */
        fun visitSessionOutputAudioFixturePlaying(
            sessionOutputAudioFixturePlaying: OutputAudioFixturePlayingEvent
        ): T = unknown(JsonValue.from(sessionOutputAudioFixturePlaying))

        /**
         * The complete audio fixture has drained from the server mixer and normal inference has
         * resumed. Transport buffers may still contain audio; this event does not prove
         * listener-side completion. The optional client_event_id echoes the play command. This
         * event is not emitted for canceled or failed playback.
         */
        fun visitSessionOutputAudioFixturePlayed(
            sessionOutputAudioFixturePlayed: OutputAudioFixturePlayedEvent
        ): T = unknown(JsonValue.from(sessionOutputAudioFixturePlayed))

        /**
         * Returned when a session.instructions.append command is accepted into the Live session
         * timeline. Acknowledges the appended instructions without guaranteeing that the model has
         * acted on them.
         */
        fun visitSessionInstructionsAppended(
            sessionInstructionsAppended: InstructionsAppendedEvent
        ): T = unknown(JsonValue.from(sessionInstructionsAppended))

        /**
         * Returned when a session.thinking.append command is accepted into the Live session
         * timeline. Acknowledges the added reasoning context without guaranteeing any spoken
         * output.
         */
        fun visitSessionThinkingAppended(sessionThinkingAppended: ThinkingAppendedEvent): T =
            unknown(JsonValue.from(sessionThinkingAppended))

        /**
         * Returned when a session.commentary.append command is accepted into the Live session
         * timeline. Acknowledges the added commentary without guaranteeing exact wording or
         * completed audio playback.
         */
        fun visitSessionCommentaryAppended(sessionCommentaryAppended: CommentaryAppendedEvent): T =
            unknown(JsonValue.from(sessionCommentaryAppended))

        /**
         * A transcript fragment for user input audio in the Live session. Accumulate fragments in
         * delivery order; these events do not define complete turns or include a transcript-done
         * event.
         */
        fun visitSessionInputTranscriptDelta(
            sessionInputTranscriptDelta: InputTranscriptDeltaEvent
        ): T = unknown(JsonValue.from(sessionInputTranscriptDelta))

        /**
         * A transcript fragment for assistant output audio in the Live session. Accumulate
         * fragments in delivery order; these events do not define complete turns or include a
         * transcript-done event.
         */
        fun visitSessionOutputTranscriptDelta(
            sessionOutputTranscriptDelta: OutputTranscriptDeltaEvent
        ): T = unknown(JsonValue.from(sessionOutputTranscriptDelta))

        /**
         * Returned when the Live model delegates work to your application, Responses, or Decisions.
         * Contains delegation metadata and the position on the session timeline where the work was
         * delegated.
         */
        fun visitSessionDelegationCreated(sessionDelegationCreated: DelegationCreatedEvent): T =
            unknown(JsonValue.from(sessionDelegationCreated))

        /**
         * A Decision API event for a Live delegation or transcript trigger. For a trigger,
         * source_event_id identifies the transcript delta that caused this evaluation.
         */
        fun visitDecisionEvent(decisionEvent: DecisionEvent): T =
            unknown(JsonValue.from(decisionEvent))

        /** An input item was appended for future decisions. */
        fun visitDecisionItemCreated(decisionItemCreated: DecisionItemCreatedEvent): T =
            unknown(JsonValue.from(decisionItemCreated))

        /** An input item was removed from future decisions. */
        fun visitDecisionItemDeleted(decisionItemDeleted: DecisionItemDeletedEvent): T =
            unknown(JsonValue.from(decisionItemDeleted))

        /**
         * A streaming Responses API event from a backend delegated to by the Live session. Use the
         * outer delegation_id to associate the nested stream with its Live delegation.
         */
        fun visitResponseEvent(responseEvent: ResponseEvent): T =
            unknown(JsonValue.from(responseEvent))

        /**
         * Reports cumulative Live audio usage and, when available, the most recent context-window
         * usage. Delegated Responses token usage is reported separately in response.event events.
         */
        fun visitSessionUsageUpdated(sessionUsageUpdated: SessionUsageUpdatedEvent): T =
            unknown(JsonValue.from(sessionUsageUpdated))

        /**
         * Returned after the Live session finishes finalizing, with the close reason, final session
         * snapshot, and cumulative audio usage. A connection closing without this event does not
         * confirm successful finalization.
         */
        fun visitSessionClosed(sessionClosed: SessionClosedEvent): T =
            unknown(JsonValue.from(sessionClosed))

        /**
         * Reports an error in the Live session, such as an invalid client command. Use
         * error.client_event_id, when present, to identify the command that caused the error.
         */
        fun visitErrorEvent(errorEvent: ErrorEvent): T = unknown(JsonValue.from(errorEvent))

        /**
         * An informational notice about the Live session, such as the event permissions applied to
         * a frontend data channel.
         */
        fun visitInfoEvent(infoEvent: InfoEvent): T = unknown(JsonValue.from(infoEvent))

        /**
         * Input audio received from the primary transport and reflected to a Live sideband
         * connection before model-input muting.
         */
        fun visitSessionInputAudioAppend(sessionInputAudioAppend: SessionInputAudioAppend): T =
            unknown(JsonValue.from(sessionInputAudioAppend))

        /**
         * An audio chunk generated by the Live model. Decode and play primary WebSocket chunks in
         * delivery order using the configured session audio format. Sideband connections receive
         * reflected output audio with timestamps.
         */
        fun visitSessionOutputAudioDelta(sessionOutputAudioDelta: OutputAudioDeltaEvent): T =
            unknown(JsonValue.from(sessionOutputAudioDelta))

        /** A SIP DTMF keypress received from the caller. Delivered only to sideband observers. */
        fun visitTransportDtmfReceived(transportDtmfReceived: TransportDtmfReceived): T =
            unknown(JsonValue.from(transportDtmfReceived))

        /**
         * Legacy SIP DTMF delivery notification retained for SDK compatibility and saved events.
         * Current servers confirm delivery with transport.dtmf.sent; transport.dtmf.send is now the
         * client command.
         */
        fun visitTransportDtmfSend(transportDtmfSend: TransportDtmfSend): T =
            unknown(JsonValue.from(transportDtmfSend))

        /**
         * A SIP DTMF keypress successfully sent to the SIP trunk. Delivered only to sideband
         * observers; this is not a client command.
         */
        fun visitTransportDtmfSent(transportDtmfSent: TransportDtmfSent): T =
            unknown(JsonValue.from(transportDtmfSent))

        /**
         * The outbound SIP provider leg is ringing or providing early media. Delivered only to
         * sideband observers.
         */
        fun visitTransportRinging(transportRinging: TransportRinging): T =
            unknown(JsonValue.from(transportRinging))

        /**
         * The outbound SIP provider leg answered and media is established. Delivered only to
         * sideband observers.
         */
        fun visitTransportAnswered(transportAnswered: TransportAnswered): T =
            unknown(JsonValue.from(transportAnswered))

        /** An asynchronous outbound SIP setup failure. Delivered only to sideband observers. */
        fun visitTransportFailed(transportFailed: TransportFailed): T =
            unknown(JsonValue.from(transportFailed))

        /**
         * Maps an unknown variant of [SidebandServerEvent] to a value of type [T].
         *
         * An instance of [SidebandServerEvent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown SidebandServerEvent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<SidebandServerEvent>(SidebandServerEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): SidebandServerEvent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "session.started" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionStartedEvent>())?.let {
                        SidebandServerEvent(sessionStarted = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionUpdatedEvent>())?.let {
                        SidebandServerEvent(sessionUpdated = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.resumed" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionResumed>())?.let {
                        SidebandServerEvent(sessionResumed = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.paused" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionPaused>())?.let {
                        SidebandServerEvent(sessionPaused = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.input_audio.muted" -> {
                    return tryDeserialize(node, jacksonTypeRef<InputAudioMutedEvent>())?.let {
                        SidebandServerEvent(sessionInputAudioMuted = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.input_audio.unmuted" -> {
                    return tryDeserialize(node, jacksonTypeRef<InputAudioUnmutedEvent>())?.let {
                        SidebandServerEvent(sessionInputAudioUnmuted = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.output_audio.fixture.playing" -> {
                    return tryDeserialize(node, jacksonTypeRef<OutputAudioFixturePlayingEvent>())
                        ?.let {
                            SidebandServerEvent(sessionOutputAudioFixturePlaying = it, _json = json)
                        } ?: SidebandServerEvent(_json = json)
                }
                "session.output_audio.fixture.played" -> {
                    return tryDeserialize(node, jacksonTypeRef<OutputAudioFixturePlayedEvent>())
                        ?.let {
                            SidebandServerEvent(sessionOutputAudioFixturePlayed = it, _json = json)
                        } ?: SidebandServerEvent(_json = json)
                }
                "session.instructions.appended" -> {
                    return tryDeserialize(node, jacksonTypeRef<InstructionsAppendedEvent>())?.let {
                        SidebandServerEvent(sessionInstructionsAppended = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.thinking.appended" -> {
                    return tryDeserialize(node, jacksonTypeRef<ThinkingAppendedEvent>())?.let {
                        SidebandServerEvent(sessionThinkingAppended = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.commentary.appended" -> {
                    return tryDeserialize(node, jacksonTypeRef<CommentaryAppendedEvent>())?.let {
                        SidebandServerEvent(sessionCommentaryAppended = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.input_transcript.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<InputTranscriptDeltaEvent>())?.let {
                        SidebandServerEvent(sessionInputTranscriptDelta = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.output_transcript.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<OutputTranscriptDeltaEvent>())?.let {
                        SidebandServerEvent(sessionOutputTranscriptDelta = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.delegation.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<DelegationCreatedEvent>())?.let {
                        SidebandServerEvent(sessionDelegationCreated = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "decision.event" -> {
                    return tryDeserialize(node, jacksonTypeRef<DecisionEvent>())?.let {
                        SidebandServerEvent(decisionEvent = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "decision.item.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<DecisionItemCreatedEvent>())?.let {
                        SidebandServerEvent(decisionItemCreated = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "decision.item.deleted" -> {
                    return tryDeserialize(node, jacksonTypeRef<DecisionItemDeletedEvent>())?.let {
                        SidebandServerEvent(decisionItemDeleted = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "response.event" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseEvent>())?.let {
                        SidebandServerEvent(responseEvent = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.usage.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionUsageUpdatedEvent>())?.let {
                        SidebandServerEvent(sessionUsageUpdated = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.closed" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionClosedEvent>())?.let {
                        SidebandServerEvent(sessionClosed = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "error" -> {
                    return tryDeserialize(node, jacksonTypeRef<ErrorEvent>())?.let {
                        SidebandServerEvent(errorEvent = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "info" -> {
                    return tryDeserialize(node, jacksonTypeRef<InfoEvent>())?.let {
                        SidebandServerEvent(infoEvent = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.input_audio.append" -> {
                    return tryDeserialize(node, jacksonTypeRef<SessionInputAudioAppend>())?.let {
                        SidebandServerEvent(sessionInputAudioAppend = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "session.output_audio.delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<OutputAudioDeltaEvent>())?.let {
                        SidebandServerEvent(sessionOutputAudioDelta = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.dtmf.received" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportDtmfReceived>())?.let {
                        SidebandServerEvent(transportDtmfReceived = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.dtmf.send" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportDtmfSend>())?.let {
                        SidebandServerEvent(transportDtmfSend = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.dtmf.sent" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportDtmfSent>())?.let {
                        SidebandServerEvent(transportDtmfSent = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.ringing" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportRinging>())?.let {
                        SidebandServerEvent(transportRinging = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.answered" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportAnswered>())?.let {
                        SidebandServerEvent(transportAnswered = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
                "transport.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<TransportFailed>())?.let {
                        SidebandServerEvent(transportFailed = it, _json = json)
                    } ?: SidebandServerEvent(_json = json)
                }
            }

            return SidebandServerEvent(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<SidebandServerEvent>(SidebandServerEvent::class) {

        override fun serialize(
            value: SidebandServerEvent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.sessionStarted != null -> generator.writeObject(value.sessionStarted)
                value.sessionUpdated != null -> generator.writeObject(value.sessionUpdated)
                value.sessionResumed != null -> generator.writeObject(value.sessionResumed)
                value.sessionPaused != null -> generator.writeObject(value.sessionPaused)
                value.sessionInputAudioMuted != null ->
                    generator.writeObject(value.sessionInputAudioMuted)
                value.sessionInputAudioUnmuted != null ->
                    generator.writeObject(value.sessionInputAudioUnmuted)
                value.sessionOutputAudioFixturePlaying != null ->
                    generator.writeObject(value.sessionOutputAudioFixturePlaying)
                value.sessionOutputAudioFixturePlayed != null ->
                    generator.writeObject(value.sessionOutputAudioFixturePlayed)
                value.sessionInstructionsAppended != null ->
                    generator.writeObject(value.sessionInstructionsAppended)
                value.sessionThinkingAppended != null ->
                    generator.writeObject(value.sessionThinkingAppended)
                value.sessionCommentaryAppended != null ->
                    generator.writeObject(value.sessionCommentaryAppended)
                value.sessionInputTranscriptDelta != null ->
                    generator.writeObject(value.sessionInputTranscriptDelta)
                value.sessionOutputTranscriptDelta != null ->
                    generator.writeObject(value.sessionOutputTranscriptDelta)
                value.sessionDelegationCreated != null ->
                    generator.writeObject(value.sessionDelegationCreated)
                value.decisionEvent != null -> generator.writeObject(value.decisionEvent)
                value.decisionItemCreated != null ->
                    generator.writeObject(value.decisionItemCreated)
                value.decisionItemDeleted != null ->
                    generator.writeObject(value.decisionItemDeleted)
                value.responseEvent != null -> generator.writeObject(value.responseEvent)
                value.sessionUsageUpdated != null ->
                    generator.writeObject(value.sessionUsageUpdated)
                value.sessionClosed != null -> generator.writeObject(value.sessionClosed)
                value.errorEvent != null -> generator.writeObject(value.errorEvent)
                value.infoEvent != null -> generator.writeObject(value.infoEvent)
                value.sessionInputAudioAppend != null ->
                    generator.writeObject(value.sessionInputAudioAppend)
                value.sessionOutputAudioDelta != null ->
                    generator.writeObject(value.sessionOutputAudioDelta)
                value.transportDtmfReceived != null ->
                    generator.writeObject(value.transportDtmfReceived)
                value.transportDtmfSend != null -> generator.writeObject(value.transportDtmfSend)
                value.transportDtmfSent != null -> generator.writeObject(value.transportDtmfSent)
                value.transportRinging != null -> generator.writeObject(value.transportRinging)
                value.transportAnswered != null -> generator.writeObject(value.transportAnswered)
                value.transportFailed != null -> generator.writeObject(value.transportFailed)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid SidebandServerEvent")
            }
        }
    }

    /**
     * Sent when speech wakes inference and it is ready for audio in a Live WebRTC session. This
     * occurs on the first wake and after each later wake. Delivered to the sideband and, when
     * permitted by its event settings, the data channel.
     */
    class SessionResumed
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val type: JsonValue,
        private val clientEventId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("client_event_id")
            @ExcludeMissing
            clientEventId: JsonField<String> = JsonMissing.of(),
        ) : this(eventId, type, clientEventId, mutableMapOf())

        /**
         * The unique ID of the Live server event. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("session.resumed")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * The event_id of the client command associated with this server event, when supplied.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun clientEventId(): java.util.Optional<String> =
            clientEventId.getOptional("client_event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun clientEventIdOrThrow(): String = clientEventId.getRequired("client_event_id")

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [clientEventId].
         *
         * Unlike [clientEventId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("client_event_id")
        @ExcludeMissing
        fun _clientEventId(): JsonField<String> = clientEventId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "type" to this.type,
                "client_event_id" to this.clientEventId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SessionResumed].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SessionResumed]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("session.resumed")
            private var clientEventId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sessionResumed: SessionResumed) = apply {
                eventId = sessionResumed.eventId
                type = sessionResumed.type
                clientEventId = sessionResumed.clientEventId
                additionalProperties = sessionResumed.additionalProperties.toMutableMap()
            }

            /** The unique ID of the Live server event. */
            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("session.resumed")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /**
             * The event_id of the client command associated with this server event, when supplied.
             */
            fun clientEventId(clientEventId: String) = clientEventId(JsonField.of(clientEventId))

            /**
             * Sets [Builder.clientEventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.clientEventId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun clientEventId(clientEventId: JsonField<String>) = apply {
                this.clientEventId = clientEventId
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [SessionResumed].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SessionResumed =
                SessionResumed(
                    checkRequired("eventId", eventId),
                    type,
                    clientEventId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SessionResumed = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            typeOrThrow()
            clientEventId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("session.resumed")) 1 else 0 } +
                (if (clientEventId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SessionResumed &&
                eventId == other.eventId &&
                type == other.type &&
                clientEventId == other.clientEventId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, type, clientEventId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SessionResumed{eventId=$eventId, type=$type, clientEventId=$clientEventId, additionalProperties=$additionalProperties}"
    }

    /**
     * Sent when the idle timeout pauses inference in a Live WebRTC session. The WebRTC connection,
     * sideband, and session ID persist. Delivered to the sideband and, when permitted by its event
     * settings, the data channel.
     */
    class SessionPaused
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val type: JsonValue,
        private val clientEventId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("client_event_id")
            @ExcludeMissing
            clientEventId: JsonField<String> = JsonMissing.of(),
        ) : this(eventId, type, clientEventId, mutableMapOf())

        /**
         * The unique ID of the Live server event. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("session.paused")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * The event_id of the client command associated with this server event, when supplied.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun clientEventId(): java.util.Optional<String> =
            clientEventId.getOptional("client_event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun clientEventIdOrThrow(): String = clientEventId.getRequired("client_event_id")

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [clientEventId].
         *
         * Unlike [clientEventId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("client_event_id")
        @ExcludeMissing
        fun _clientEventId(): JsonField<String> = clientEventId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "type" to this.type,
                "client_event_id" to this.clientEventId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SessionPaused].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SessionPaused]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("session.paused")
            private var clientEventId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sessionPaused: SessionPaused) = apply {
                eventId = sessionPaused.eventId
                type = sessionPaused.type
                clientEventId = sessionPaused.clientEventId
                additionalProperties = sessionPaused.additionalProperties.toMutableMap()
            }

            /** The unique ID of the Live server event. */
            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("session.paused")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /**
             * The event_id of the client command associated with this server event, when supplied.
             */
            fun clientEventId(clientEventId: String) = clientEventId(JsonField.of(clientEventId))

            /**
             * Sets [Builder.clientEventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.clientEventId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun clientEventId(clientEventId: JsonField<String>) = apply {
                this.clientEventId = clientEventId
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [SessionPaused].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SessionPaused =
                SessionPaused(
                    checkRequired("eventId", eventId),
                    type,
                    clientEventId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SessionPaused = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            typeOrThrow()
            clientEventId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("session.paused")) 1 else 0 } +
                (if (clientEventId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SessionPaused &&
                eventId == other.eventId &&
                type == other.type &&
                clientEventId == other.clientEventId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, type, clientEventId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SessionPaused{eventId=$eventId, type=$type, clientEventId=$clientEventId, additionalProperties=$additionalProperties}"
    }

    /**
     * Input audio received from the primary transport and reflected to a Live sideband connection
     * before model-input muting.
     */
    class SessionInputAudioAppend
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val audio: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("audio") @ExcludeMissing audio: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(audio, type, mutableMapOf())

        /**
         * Base64-encoded raw mono PCM16LE at 24 kHz received from the primary transport, reflected
         * to the sideband before model-input muting. This server event uses the same audio key as
         * the client command, but is not an acknowledgment of it. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun audio(): java.util.Optional<String> = audio.getOptional("audio")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun audioOrThrow(): String = audio.getRequired("audio")

        /**
         * The event type, always `session.input_audio.append`. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("session.input_audio.append")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [audio].
         *
         * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audio") @ExcludeMissing fun _audio(): JsonField<String> = audio

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(additionalProperties, "audio" to this.audio, "type" to this.type)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SessionInputAudioAppend].
             *
             * The following fields are required:
             * ```java
             * .audio()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SessionInputAudioAppend]. */
        class Builder internal constructor() {

            private var audio: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("session.input_audio.append")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sessionInputAudioAppend: SessionInputAudioAppend) = apply {
                audio = sessionInputAudioAppend.audio
                type = sessionInputAudioAppend.type
                additionalProperties = sessionInputAudioAppend.additionalProperties.toMutableMap()
            }

            /**
             * Base64-encoded raw mono PCM16LE at 24 kHz received from the primary transport,
             * reflected to the sideband before model-input muting. This server event uses the same
             * audio key as the client command, but is not an acknowledgment of it.
             */
            fun audio(audio: String) = audio(JsonField.of(audio))

            /**
             * Sets [Builder.audio] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audio] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audio(audio: JsonField<String>) = apply { this.audio = audio }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("session.input_audio.append")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [SessionInputAudioAppend].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .audio()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SessionInputAudioAppend =
                SessionInputAudioAppend(
                    checkRequired("audio", audio),
                    type,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SessionInputAudioAppend = apply {
            if (validated) {
                return@apply
            }

            audioOrThrow()
            typeOrThrow()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (audio.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("session.input_audio.append")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SessionInputAudioAppend &&
                audio == other.audio &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(audio, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SessionInputAudioAppend{audio=$audio, type=$type, additionalProperties=$additionalProperties}"
    }

    /** A SIP DTMF keypress received from the caller. Delivered only to sideband observers. */
    class TransportDtmfReceived
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val event: JsonField<String>,
        private val eventId: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event") @ExcludeMissing event: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(event, eventId, type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun event(): java.util.Optional<String> = event.getOptional("event")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventOrThrow(): String = event.getRequired("event")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.dtmf.received")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [event].
         *
         * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<String> = event

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event" to this.event,
                "event_id" to this.eventId,
                "type" to this.type,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportDtmfReceived].
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportDtmfReceived]. */
        class Builder internal constructor() {

            private var event: JsonField<String>? = null
            private var eventId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.dtmf.received")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportDtmfReceived: TransportDtmfReceived) = apply {
                event = transportDtmfReceived.event
                eventId = transportDtmfReceived.eventId
                type = transportDtmfReceived.type
                additionalProperties = transportDtmfReceived.additionalProperties.toMutableMap()
            }

            fun event(event: String) = event(JsonField.of(event))

            /**
             * Sets [Builder.event] to an arbitrary JSON value.
             *
             * You should usually call [Builder.event] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun event(event: JsonField<String>) = apply { this.event = event }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.dtmf.received")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportDtmfReceived].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportDtmfReceived =
                TransportDtmfReceived(
                    checkRequired("event", event),
                    checkRequired("eventId", eventId),
                    type,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportDtmfReceived = apply {
            if (validated) {
                return@apply
            }

            eventOrThrow()
            eventIdOrThrow()
            typeOrThrow()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (event.asKnown().isPresent) 1 else 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.dtmf.received")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportDtmfReceived &&
                event == other.event &&
                eventId == other.eventId &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(event, eventId, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportDtmfReceived{event=$event, eventId=$eventId, type=$type, additionalProperties=$additionalProperties}"
    }

    /**
     * Legacy SIP DTMF delivery notification retained for SDK compatibility and saved events.
     * Current servers confirm delivery with transport.dtmf.sent; transport.dtmf.send is now the
     * client command.
     */
    class TransportDtmfSend
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val event: JsonField<String>,
        private val eventId: JsonField<String>,
        private val type: JsonValue,
        private val clientEventId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event") @ExcludeMissing event: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("client_event_id")
            @ExcludeMissing
            clientEventId: JsonField<String> = JsonMissing.of(),
        ) : this(event, eventId, type, clientEventId, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun event(): java.util.Optional<String> = event.getOptional("event")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventOrThrow(): String = event.getRequired("event")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.dtmf.send")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * The event_id of the client command, when supplied. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun clientEventId(): java.util.Optional<String> =
            clientEventId.getOptional("client_event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun clientEventIdOrThrow(): String = clientEventId.getRequired("client_event_id")

        /**
         * Returns the raw JSON value of [event].
         *
         * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<String> = event

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [clientEventId].
         *
         * Unlike [clientEventId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("client_event_id")
        @ExcludeMissing
        fun _clientEventId(): JsonField<String> = clientEventId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event" to this.event,
                "event_id" to this.eventId,
                "type" to this.type,
                "client_event_id" to this.clientEventId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportDtmfSend].
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportDtmfSend]. */
        class Builder internal constructor() {

            private var event: JsonField<String>? = null
            private var eventId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.dtmf.send")
            private var clientEventId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportDtmfSend: TransportDtmfSend) = apply {
                event = transportDtmfSend.event
                eventId = transportDtmfSend.eventId
                type = transportDtmfSend.type
                clientEventId = transportDtmfSend.clientEventId
                additionalProperties = transportDtmfSend.additionalProperties.toMutableMap()
            }

            fun event(event: String) = event(JsonField.of(event))

            /**
             * Sets [Builder.event] to an arbitrary JSON value.
             *
             * You should usually call [Builder.event] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun event(event: JsonField<String>) = apply { this.event = event }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.dtmf.send")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** The event_id of the client command, when supplied. */
            fun clientEventId(clientEventId: String) = clientEventId(JsonField.of(clientEventId))

            /**
             * Sets [Builder.clientEventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.clientEventId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun clientEventId(clientEventId: JsonField<String>) = apply {
                this.clientEventId = clientEventId
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportDtmfSend].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportDtmfSend =
                TransportDtmfSend(
                    checkRequired("event", event),
                    checkRequired("eventId", eventId),
                    type,
                    clientEventId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportDtmfSend = apply {
            if (validated) {
                return@apply
            }

            eventOrThrow()
            eventIdOrThrow()
            typeOrThrow()
            clientEventId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (event.asKnown().isPresent) 1 else 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.dtmf.send")) 1 else 0 } +
                (if (clientEventId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportDtmfSend &&
                event == other.event &&
                eventId == other.eventId &&
                type == other.type &&
                clientEventId == other.clientEventId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(event, eventId, type, clientEventId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportDtmfSend{event=$event, eventId=$eventId, type=$type, clientEventId=$clientEventId, additionalProperties=$additionalProperties}"
    }

    /**
     * A SIP DTMF keypress successfully sent to the SIP trunk. Delivered only to sideband observers;
     * this is not a client command.
     */
    class TransportDtmfSent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val event: JsonField<String>,
        private val eventId: JsonField<String>,
        private val type: JsonValue,
        private val clientEventId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event") @ExcludeMissing event: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("client_event_id")
            @ExcludeMissing
            clientEventId: JsonField<String> = JsonMissing.of(),
        ) : this(event, eventId, type, clientEventId, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun event(): java.util.Optional<String> = event.getOptional("event")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventOrThrow(): String = event.getRequired("event")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.dtmf.sent")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * The event_id of the client command, when supplied. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun clientEventId(): java.util.Optional<String> =
            clientEventId.getOptional("client_event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun clientEventIdOrThrow(): String = clientEventId.getRequired("client_event_id")

        /**
         * Returns the raw JSON value of [event].
         *
         * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<String> = event

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [clientEventId].
         *
         * Unlike [clientEventId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("client_event_id")
        @ExcludeMissing
        fun _clientEventId(): JsonField<String> = clientEventId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event" to this.event,
                "event_id" to this.eventId,
                "type" to this.type,
                "client_event_id" to this.clientEventId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportDtmfSent].
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportDtmfSent]. */
        class Builder internal constructor() {

            private var event: JsonField<String>? = null
            private var eventId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.dtmf.sent")
            private var clientEventId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportDtmfSent: TransportDtmfSent) = apply {
                event = transportDtmfSent.event
                eventId = transportDtmfSent.eventId
                type = transportDtmfSent.type
                clientEventId = transportDtmfSent.clientEventId
                additionalProperties = transportDtmfSent.additionalProperties.toMutableMap()
            }

            fun event(event: String) = event(JsonField.of(event))

            /**
             * Sets [Builder.event] to an arbitrary JSON value.
             *
             * You should usually call [Builder.event] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun event(event: JsonField<String>) = apply { this.event = event }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.dtmf.sent")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** The event_id of the client command, when supplied. */
            fun clientEventId(clientEventId: String) = clientEventId(JsonField.of(clientEventId))

            /**
             * Sets [Builder.clientEventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.clientEventId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun clientEventId(clientEventId: JsonField<String>) = apply {
                this.clientEventId = clientEventId
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportDtmfSent].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .event()
             * .eventId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportDtmfSent =
                TransportDtmfSent(
                    checkRequired("event", event),
                    checkRequired("eventId", eventId),
                    type,
                    clientEventId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportDtmfSent = apply {
            if (validated) {
                return@apply
            }

            eventOrThrow()
            eventIdOrThrow()
            typeOrThrow()
            clientEventId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (event.asKnown().isPresent) 1 else 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.dtmf.sent")) 1 else 0 } +
                (if (clientEventId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportDtmfSent &&
                event == other.event &&
                eventId == other.eventId &&
                type == other.type &&
                clientEventId == other.clientEventId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(event, eventId, type, clientEventId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportDtmfSent{event=$event, eventId=$eventId, type=$type, clientEventId=$clientEventId, additionalProperties=$additionalProperties}"
    }

    /**
     * The outbound SIP provider leg is ringing or providing early media. Delivered only to sideband
     * observers.
     */
    class TransportRinging
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(eventId, sessionId, type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The canonical Live session ID. The schema requires this property. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.ringing")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "type" to this.type,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportRinging].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportRinging]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.ringing")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportRinging: TransportRinging) = apply {
                eventId = transportRinging.eventId
                sessionId = transportRinging.sessionId
                type = transportRinging.type
                additionalProperties = transportRinging.additionalProperties.toMutableMap()
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /** The canonical Live session ID. */
            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.ringing")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportRinging].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportRinging =
                TransportRinging(
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    type,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportRinging = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            sessionIdOrThrow()
            typeOrThrow()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.ringing")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportRinging &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, sessionId, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportRinging{eventId=$eventId, sessionId=$sessionId, type=$type, additionalProperties=$additionalProperties}"
    }

    /**
     * The outbound SIP provider leg answered and media is established. Delivered only to sideband
     * observers.
     */
    class TransportAnswered
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(eventId, sessionId, type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The canonical Live session ID. The schema requires this property. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.answered")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "type" to this.type,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportAnswered].
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportAnswered]. */
        class Builder internal constructor() {

            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.answered")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportAnswered: TransportAnswered) = apply {
                eventId = transportAnswered.eventId
                sessionId = transportAnswered.sessionId
                type = transportAnswered.type
                additionalProperties = transportAnswered.additionalProperties.toMutableMap()
            }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /** The canonical Live session ID. */
            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.answered")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportAnswered].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .eventId()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportAnswered =
                TransportAnswered(
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    type,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportAnswered = apply {
            if (validated) {
                return@apply
            }

            eventIdOrThrow()
            sessionIdOrThrow()
            typeOrThrow()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.answered")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportAnswered &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventId, sessionId, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportAnswered{eventId=$eventId, sessionId=$sessionId, type=$type, additionalProperties=$additionalProperties}"
    }

    /** An asynchronous outbound SIP setup failure. Delivered only to sideband observers. */
    class TransportFailed
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val error: JsonField<Error>,
        private val eventId: JsonField<String>,
        private val sessionId: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
            @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(error, eventId, sessionId, type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun error(): java.util.Optional<Error> = error.getOptional("error")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun errorOrThrow(): Error = error.getRequired("error")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventIdOrThrow(): String = eventId.getRequired("event_id")

        /**
         * The canonical Live session ID. The schema requires this property. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("transport.failed")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [error].
         *
         * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<Error> = error

        /**
         * Returns the raw JSON value of [eventId].
         *
         * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "error" to this.error,
                "event_id" to this.eventId,
                "session_id" to this.sessionId,
                "type" to this.type,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [TransportFailed].
             *
             * The following fields are required:
             * ```java
             * .error()
             * .eventId()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TransportFailed]. */
        class Builder internal constructor() {

            private var error: JsonField<Error>? = null
            private var eventId: JsonField<String>? = null
            private var sessionId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("transport.failed")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(transportFailed: TransportFailed) = apply {
                error = transportFailed.error
                eventId = transportFailed.eventId
                sessionId = transportFailed.sessionId
                type = transportFailed.type
                additionalProperties = transportFailed.additionalProperties.toMutableMap()
            }

            fun error(error: Error) = error(JsonField.of(error))

            /**
             * Sets [Builder.error] to an arbitrary JSON value.
             *
             * You should usually call [Builder.error] with a well-typed [Error] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun error(error: JsonField<Error>) = apply { this.error = error }

            fun eventId(eventId: String) = eventId(JsonField.of(eventId))

            /**
             * Sets [Builder.eventId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

            /** The canonical Live session ID. */
            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("transport.failed")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [TransportFailed].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .error()
             * .eventId()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TransportFailed =
                TransportFailed(
                    checkRequired("error", error),
                    checkRequired("eventId", eventId),
                    checkRequired("sessionId", sessionId),
                    type,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): TransportFailed = apply {
            if (validated) {
                return@apply
            }

            errorOrThrow().validate()
            eventIdOrThrow()
            sessionIdOrThrow()
            typeOrThrow()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (error.asKnown().getOrNull()?.validity() ?: 0) +
                (if (eventId.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("transport.failed")) 1 else 0 }

        class Error
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val code: JsonField<String>,
            private val message: JsonField<String>,
            private val type: JsonValue,
            private val param: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of(),
                @JsonProperty("message")
                @ExcludeMissing
                message: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("param") @ExcludeMissing param: JsonField<String> = JsonMissing.of(),
            ) : this(code, message, type, param, mutableMapOf())

            /**
             * The call setup failure code. The schema requires this property. Returns empty if the
             * JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun code(): java.util.Optional<String> = code.getOptional("code")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun codeOrThrow(): String = code.getRequired("code")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun message(): java.util.Optional<String> = message.getOptional("message")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun messageOrThrow(): String = message.getRequired("message")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("call_error")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * The parameter related to the error, if any. Empty when no parameter applies. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun param(): java.util.Optional<String> = param.getOptional("param")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun paramOrThrow(): String = param.getRequired("param")

            /**
             * Returns the raw JSON value of [code].
             *
             * Unlike [code], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

            /**
             * Returns the raw JSON value of [message].
             *
             * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

            /**
             * Returns the raw JSON value of [param].
             *
             * Unlike [param], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("param") @ExcludeMissing fun _param(): JsonField<String> = param

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "code" to this.code,
                    "message" to this.message,
                    "type" to this.type,
                    "param" to this.param,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Error].
                 *
                 * The following fields are required:
                 * ```java
                 * .code()
                 * .message()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Error]. */
            class Builder internal constructor() {

                private var code: JsonField<String>? = null
                private var message: JsonField<String>? = null
                private var type: JsonValue = JsonValue.from("call_error")
                private var param: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(error: Error) = apply {
                    code = error.code
                    message = error.message
                    type = error.type
                    param = error.param
                    additionalProperties = error.additionalProperties.toMutableMap()
                }

                /** The call setup failure code. */
                fun code(code: String) = code(JsonField.of(code))

                /**
                 * Sets [Builder.code] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.code] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun code(code: JsonField<String>) = apply { this.code = code }

                fun message(message: String) = message(JsonField.of(message))

                /**
                 * Sets [Builder.message] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.message] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun message(message: JsonField<String>) = apply { this.message = message }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("call_error")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /** The parameter related to the error, if any. Empty when no parameter applies. */
                fun param(param: String) = param(JsonField.of(param))

                /**
                 * Sets [Builder.param] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.param] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun param(param: JsonField<String>) = apply { this.param = param }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Error].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .code()
                 * .message()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Error =
                    Error(
                        checkRequired("code", code),
                        checkRequired("message", message),
                        type,
                        param,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Error = apply {
                if (validated) {
                    return@apply
                }

                codeOrThrow()
                messageOrThrow()
                typeOrThrow()
                param()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OpenAIInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (code.asKnown().isPresent) 1 else 0) +
                    (if (message.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("call_error")) 1 else 0 } +
                    (if (param.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Error &&
                    code == other.code &&
                    message == other.message &&
                    type == other.type &&
                    param == other.param &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(code, message, type, param, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Error{code=$code, message=$message, type=$type, param=$param, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TransportFailed &&
                error == other.error &&
                eventId == other.eventId &&
                sessionId == other.sessionId &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(error, eventId, sessionId, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TransportFailed{error=$error, eventId=$eventId, sessionId=$sessionId, type=$type, additionalProperties=$additionalProperties}"
    }
}
