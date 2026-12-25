// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.live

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
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.allMaxBy
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The resolved Live session configuration and server-assigned session metadata. */
class SessionResource
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val expiresAt: JsonField<Long>,
    private val model: JsonField<Model>,
    private val status: JsonValue,
    private val audio: JsonField<Audio>,
    private val client: JsonField<ClientConfig>,
    private val delegation: JsonField<Delegation>,
    private val input: JsonField<List<InitialItem>>,
    private val instructions: JsonField<String>,
    private val safetyIdentifier: JsonField<String>,
    private val speechEagerness: JsonField<SpeechEagerness>,
    private val store: JsonField<Boolean>,
    private val triggers: JsonField<List<DecisionTrigger>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expires_at") @ExcludeMissing expiresAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonValue = JsonMissing.of(),
        @JsonProperty("audio") @ExcludeMissing audio: JsonField<Audio> = JsonMissing.of(),
        @JsonProperty("client") @ExcludeMissing client: JsonField<ClientConfig> = JsonMissing.of(),
        @JsonProperty("delegation")
        @ExcludeMissing
        delegation: JsonField<Delegation> = JsonMissing.of(),
        @JsonProperty("input")
        @ExcludeMissing
        input: JsonField<List<InitialItem>> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("safety_identifier")
        @ExcludeMissing
        safetyIdentifier: JsonField<String> = JsonMissing.of(),
        @JsonProperty("speech_eagerness")
        @ExcludeMissing
        speechEagerness: JsonField<SpeechEagerness> = JsonMissing.of(),
        @JsonProperty("store") @ExcludeMissing store: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("triggers")
        @ExcludeMissing
        triggers: JsonField<List<DecisionTrigger>> = JsonMissing.of(),
    ) : this(
        id,
        expiresAt,
        model,
        status,
        audio,
        client,
        delegation,
        input.map { it.toImmutable() },
        instructions,
        safetyIdentifier,
        speechEagerness,
        store,
        triggers.map { it.toImmutable() },
        mutableMapOf(),
    )

    /**
     * The unique ID of the Live session. Use this ID for sideband connections, forking, and
     * recording download. The schema requires this property. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * The Unix timestamp, in seconds, at which the Live session expires. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun expiresAt(): java.util.Optional<Long> = expiresAt.getOptional("expires_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun expiresAtOrThrow(): Long = expiresAt.getRequired("expires_at")

    /**
     * The Live model. Required in the session configuration for every transport; do not pass it as
     * a URL query parameter. The schema requires this property. Returns empty if the JSON property
     * is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun model(): java.util.Optional<Model> = model.getOptional("model")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun modelOrThrow(): Model = model.getRequired("model")

    /**
     * The status of the session snapshot. Always `active`, including the final snapshot in
     * session.closed; use the event type to determine that the session has closed. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun status(): java.util.Optional<JsonValue> {
        val raw = status
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("active")) ->
                throw OpenAIInvalidDataException("`status` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun statusOrThrow(): JsonValue = status().orElseGet { status.getRequired("status") }

    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<JsonValue> = status

    /**
     * Startup audio configuration. Only primary WebSockets accept audio.format; WebRTC and SIP
     * negotiate their media format. Voice and format are immutable after startup. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun audio(): java.util.Optional<Audio> = audio.getOptional("audio")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun audioOrThrow(): Audio = audio.getRequired("audio")

    /**
     * Startup-only capabilities for an untrusted frontend attached to a unified WebRTC session.
     * Trusted sideband connections are unaffected. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun client(): java.util.Optional<ClientConfig> = client.getOptional("client")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun clientOrThrow(): ClientConfig = client.getRequired("client")

    /**
     * Who handles tasks delegated by the Live model. Omitted or null selects your application; use
     * `responses` or `decisions` to delegate to the corresponding API. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun delegation(): java.util.Optional<Delegation> = delegation.getOptional("delegation")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun delegationOrThrow(): Delegation = delegation.getRequired("delegation")

    /**
     * Ordered text-only history supplied before startup. Supports developer, user, and assistant
     * messages with one text part each; at most 128 messages and a configured rendered-token limit
     * (8,192 by default). Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun input(): java.util.Optional<List<InitialItem>> = input.getOptional("input")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun inputOrThrow(): List<InitialItem> = input.getRequired("input")

    /**
     * Frontend instructions for voice, conversation, interruptions, and when to delegate. Start
     * with the
     * [Live prompting guide](https://developers.openai.com/api/docs/guides/live-prompting); put
     * business rules and tool workflows in a separate
     * [backend prompt](https://developers.openai.com/api/docs/guides/live-delegation#start-with-your-existing-backend-prompt).
     * Limited to 16,384 client-supplied tokens. Omitted or blank instructions use server defaults.
     * Immutable after startup. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun instructions(): java.util.Optional<String> = instructions.getOptional("instructions")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun instructionsOrThrow(): String = instructions.getRequired("instructions")

    /**
     * A stable identifier for your end user, used for safety monitoring and abuse detection.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun safetyIdentifier(): java.util.Optional<String> =
        safetyIdentifier.getOptional("safety_identifier")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun safetyIdentifierOrThrow(): String = safetyIdentifier.getRequired("safety_identifier")

    /**
     * The speech eagerness resolved at session startup. Older snapshots may omit this field.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun speechEagerness(): java.util.Optional<SpeechEagerness> =
        speechEagerness.getOptional("speech_eagerness")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun speechEagernessOrThrow(): SpeechEagerness = speechEagerness.getRequired("speech_eagerness")

    /**
     * Whether to store the session for later forking and recording download. Defaults to false for
     * new sessions. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun store(): java.util.Optional<Boolean> = store.getOptional("store")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun storeOrThrow(): Boolean = store.getRequired("store")

    /**
     * At most one Decisions trigger per transcript event type. Triggers run independently of
     * delegation. On update, omit triggers to keep the current configuration, send a list to
     * replace it, or send an empty list to disable triggers. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun triggers(): java.util.Optional<List<DecisionTrigger>> = triggers.getOptional("triggers")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun triggersOrThrow(): List<DecisionTrigger> = triggers.getRequired("triggers")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_at") @ExcludeMissing fun _expiresAt(): JsonField<Long> = expiresAt

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

    /**
     * Returns the raw JSON value of [audio].
     *
     * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("audio") @ExcludeMissing fun _audio(): JsonField<Audio> = audio

    /**
     * Returns the raw JSON value of [client].
     *
     * Unlike [client], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("client") @ExcludeMissing fun _client(): JsonField<ClientConfig> = client

    /**
     * Returns the raw JSON value of [delegation].
     *
     * Unlike [delegation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("delegation")
    @ExcludeMissing
    fun _delegation(): JsonField<Delegation> = delegation

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<List<InitialItem>> = input

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [safetyIdentifier].
     *
     * Unlike [safetyIdentifier], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("safety_identifier")
    @ExcludeMissing
    fun _safetyIdentifier(): JsonField<String> = safetyIdentifier

    /**
     * Returns the raw JSON value of [speechEagerness].
     *
     * Unlike [speechEagerness], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("speech_eagerness")
    @ExcludeMissing
    fun _speechEagerness(): JsonField<SpeechEagerness> = speechEagerness

    /**
     * Returns the raw JSON value of [store].
     *
     * Unlike [store], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("store") @ExcludeMissing fun _store(): JsonField<Boolean> = store

    /**
     * Returns the raw JSON value of [triggers].
     *
     * Unlike [triggers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("triggers")
    @ExcludeMissing
    fun _triggers(): JsonField<List<DecisionTrigger>> = triggers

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
            "id" to this.id,
            "expires_at" to this.expiresAt,
            "model" to this.model,
            "status" to this.status,
            "audio" to this.audio,
            "client" to this.client,
            "delegation" to this.delegation,
            "input" to this.input,
            "instructions" to this.instructions,
            "safety_identifier" to this.safetyIdentifier,
            "speech_eagerness" to this.speechEagerness,
            "store" to this.store,
            "triggers" to this.triggers,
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
         * Returns a mutable builder for constructing an instance of [SessionResource].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .expiresAt()
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionResource]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var expiresAt: JsonField<Long>? = null
        private var model: JsonField<Model>? = null
        private var status: JsonValue = JsonValue.from("active")
        private var audio: JsonField<Audio> = JsonMissing.of()
        private var client: JsonField<ClientConfig> = JsonMissing.of()
        private var delegation: JsonField<Delegation> = JsonMissing.of()
        private var input: JsonField<MutableList<InitialItem>>? = null
        private var instructions: JsonField<String> = JsonMissing.of()
        private var safetyIdentifier: JsonField<String> = JsonMissing.of()
        private var speechEagerness: JsonField<SpeechEagerness> = JsonMissing.of()
        private var store: JsonField<Boolean> = JsonMissing.of()
        private var triggers: JsonField<MutableList<DecisionTrigger>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sessionResource: SessionResource) = apply {
            id = sessionResource.id
            expiresAt = sessionResource.expiresAt
            model = sessionResource.model
            status = sessionResource.status
            audio = sessionResource.audio
            client = sessionResource.client
            delegation = sessionResource.delegation
            input = sessionResource.input.map { it.toMutableList() }
            instructions = sessionResource.instructions
            safetyIdentifier = sessionResource.safetyIdentifier
            speechEagerness = sessionResource.speechEagerness
            store = sessionResource.store
            triggers = sessionResource.triggers.map { it.toMutableList() }
            additionalProperties = sessionResource.additionalProperties.toMutableMap()
        }

        /**
         * The unique ID of the Live session. Use this ID for sideband connections, forking, and
         * recording download.
         */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The Unix timestamp, in seconds, at which the Live session expires. */
        fun expiresAt(expiresAt: Long) = expiresAt(JsonField.of(expiresAt))

        /**
         * Sets [Builder.expiresAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun expiresAt(expiresAt: JsonField<Long>) = apply { this.expiresAt = expiresAt }

        /**
         * The Live model. Required in the session configuration for every transport; do not pass it
         * as a URL query parameter.
         */
        fun model(model: Model) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { this.model = model }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = model(Model.of(value))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("active")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun status(status: JsonValue) = apply { this.status = status }

        /**
         * Startup audio configuration. Only primary WebSockets accept audio.format; WebRTC and SIP
         * negotiate their media format. Voice and format are immutable after startup.
         */
        fun audio(audio: Audio) = audio(JsonField.of(audio))

        /**
         * Sets [Builder.audio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.audio] with a well-typed [Audio] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun audio(audio: JsonField<Audio>) = apply { this.audio = audio }

        /**
         * Startup-only capabilities for an untrusted frontend attached to a unified WebRTC session.
         * Trusted sideband connections are unaffected.
         */
        fun client(client: ClientConfig) = client(JsonField.of(client))

        /**
         * Sets [Builder.client] to an arbitrary JSON value.
         *
         * You should usually call [Builder.client] with a well-typed [ClientConfig] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun client(client: JsonField<ClientConfig>) = apply { this.client = client }

        /**
         * Who handles tasks delegated by the Live model. Omitted or null selects your application;
         * use `responses` or `decisions` to delegate to the corresponding API.
         */
        fun delegation(delegation: Delegation?) = delegation(JsonField.ofNullable(delegation))

        /** Alias for calling [Builder.delegation] with `delegation.orElse(null)`. */
        fun delegation(delegation: Optional<Delegation>) = delegation(delegation.getOrNull())

        /**
         * Sets [Builder.delegation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.delegation] with a well-typed [Delegation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun delegation(delegation: JsonField<Delegation>) = apply { this.delegation = delegation }

        /** Alias for calling [delegation] with `Delegation.ofClient(client)`. */
        fun delegation(client: ClientDelegation) = delegation(Delegation.ofClient(client))

        /** Alias for calling [delegation] with `Delegation.ofResponses(responses)`. */
        fun delegation(responses: Delegation.Responses) =
            delegation(Delegation.ofResponses(responses))

        /**
         * Alias for calling [delegation] with the following:
         * ```java
         * Delegation.Responses.builder()
         *     .responses(responses)
         *     .build()
         * ```
         */
        fun responsesDelegation(responses: ResponsesDelegationConfig) =
            delegation(Delegation.Responses.builder().responses(responses).build())

        /** Alias for calling [delegation] with `Delegation.ofDecisions(decisions)`. */
        fun delegation(decisions: Delegation.Decisions) =
            delegation(Delegation.ofDecisions(decisions))

        /**
         * Alias for calling [delegation] with the following:
         * ```java
         * Delegation.Decisions.builder()
         *     .decisions(decisions)
         *     .build()
         * ```
         */
        fun decisionsDelegation(decisions: DecisionsDelegationConfig) =
            delegation(Delegation.Decisions.builder().decisions(decisions).build())

        /**
         * Ordered text-only history supplied before startup. Supports developer, user, and
         * assistant messages with one text part each; at most 128 messages and a configured
         * rendered-token limit (8,192 by default).
         */
        fun input(input: List<InitialItem>) = input(JsonField.of(input))

        /**
         * Sets [Builder.input] to an arbitrary JSON value.
         *
         * You should usually call [Builder.input] with a well-typed `List<InitialItem>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun input(input: JsonField<List<InitialItem>>) = apply {
            this.input = input.map { it.toMutableList() }
        }

        /**
         * Adds a single [InitialItem] to [Builder.input].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInput(input: InitialItem) = apply {
            this.input =
                (this.input?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("input", it).add(input)
                }
        }

        /** Alias for calling [addInput] with `InitialItem.ofDeveloper(developer)`. */
        fun addInput(developer: InitialItem.Developer) =
            addInput(InitialItem.ofDeveloper(developer))

        /**
         * Alias for calling [addInput] with the following:
         * ```java
         * InitialItem.Developer.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addDeveloperInput(content: List<InitialItem.Developer.Content>) =
            addInput(InitialItem.Developer.builder().content(content).build())

        /** Alias for calling [addInput] with `InitialItem.ofUser(user)`. */
        fun addInput(user: InitialItem.User) = addInput(InitialItem.ofUser(user))

        /**
         * Alias for calling [addInput] with the following:
         * ```java
         * InitialItem.User.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserInput(content: List<InitialItem.User.Content>) =
            addInput(InitialItem.User.builder().content(content).build())

        /** Alias for calling [addInput] with `InitialItem.ofAssistant(assistant)`. */
        fun addInput(assistant: InitialItem.Assistant) =
            addInput(InitialItem.ofAssistant(assistant))

        /**
         * Alias for calling [addInput] with the following:
         * ```java
         * InitialItem.Assistant.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addAssistantInput(content: List<InitialItem.Assistant.Content>) =
            addInput(InitialItem.Assistant.builder().content(content).build())

        /**
         * Frontend instructions for voice, conversation, interruptions, and when to delegate. Start
         * with the
         * [Live prompting guide](https://developers.openai.com/api/docs/guides/live-prompting); put
         * business rules and tool workflows in a separate
         * [backend prompt](https://developers.openai.com/api/docs/guides/live-delegation#start-with-your-existing-backend-prompt).
         * Limited to 16,384 client-supplied tokens. Omitted or blank instructions use server
         * defaults. Immutable after startup.
         */
        fun instructions(instructions: String?) = instructions(JsonField.ofNullable(instructions))

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /**
         * A stable identifier for your end user, used for safety monitoring and abuse detection.
         */
        fun safetyIdentifier(safetyIdentifier: String?) =
            safetyIdentifier(JsonField.ofNullable(safetyIdentifier))

        /** Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`. */
        fun safetyIdentifier(safetyIdentifier: Optional<String>) =
            safetyIdentifier(safetyIdentifier.getOrNull())

        /**
         * Sets [Builder.safetyIdentifier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safetyIdentifier(safetyIdentifier: JsonField<String>) = apply {
            this.safetyIdentifier = safetyIdentifier
        }

        /**
         * The speech eagerness resolved at session startup. Older snapshots may omit this field.
         */
        fun speechEagerness(speechEagerness: SpeechEagerness) =
            speechEagerness(JsonField.of(speechEagerness))

        /**
         * Sets [Builder.speechEagerness] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speechEagerness] with a well-typed [SpeechEagerness]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun speechEagerness(speechEagerness: JsonField<SpeechEagerness>) = apply {
            this.speechEagerness = speechEagerness
        }

        /**
         * Whether to store the session for later forking and recording download. Defaults to false
         * for new sessions.
         */
        fun store(store: Boolean) = store(JsonField.of(store))

        /**
         * Sets [Builder.store] to an arbitrary JSON value.
         *
         * You should usually call [Builder.store] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun store(store: JsonField<Boolean>) = apply { this.store = store }

        /**
         * At most one Decisions trigger per transcript event type. Triggers run independently of
         * delegation. On update, omit triggers to keep the current configuration, send a list to
         * replace it, or send an empty list to disable triggers.
         */
        fun triggers(triggers: List<DecisionTrigger>) = triggers(JsonField.of(triggers))

        /**
         * Sets [Builder.triggers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.triggers] with a well-typed `List<DecisionTrigger>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun triggers(triggers: JsonField<List<DecisionTrigger>>) = apply {
            this.triggers = triggers.map { it.toMutableList() }
        }

        /**
         * Adds a single [DecisionTrigger] to [triggers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTrigger(trigger: DecisionTrigger) = apply {
            triggers =
                (triggers?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("triggers", it).add(trigger)
                }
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
         * Returns an immutable instance of [SessionResource].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .expiresAt()
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SessionResource =
            SessionResource(
                checkRequired("id", id),
                checkRequired("expiresAt", expiresAt),
                checkRequired("model", model),
                status,
                audio,
                client,
                delegation,
                (input ?: JsonMissing.of()).map { it.toImmutable() },
                instructions,
                safetyIdentifier,
                speechEagerness,
                store,
                (triggers ?: JsonMissing.of()).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): SessionResource = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        expiresAtOrThrow()
        modelOrThrow()
        statusOrThrow()
        audio().ifPresent { it.validate() }
        client().ifPresent { it.validate() }
        delegation().ifPresent { it.validate() }
        input().ifPresent { it.forEach { it.validate() } }
        instructions()
        safetyIdentifier()
        speechEagerness().ifPresent { it.validate() }
        store()
        triggers().ifPresent { it.forEach { it.validate() } }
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (expiresAt.asKnown().isPresent) 1 else 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            status.let { if (it == JsonValue.from("active")) 1 else 0 } +
            (audio.asKnown().getOrNull()?.validity() ?: 0) +
            (client.asKnown().getOrNull()?.validity() ?: 0) +
            (delegation.asKnown().getOrNull()?.validity() ?: 0) +
            (input.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (if (safetyIdentifier.asKnown().isPresent) 1 else 0) +
            (speechEagerness.asKnown().getOrNull()?.validity() ?: 0) +
            (if (store.asKnown().isPresent) 1 else 0) +
            (triggers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    /**
     * The Live model. Required in the session configuration for every transport; do not pass it as
     * a URL query parameter.
     */
    class Model @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @Deprecated(
                "Announced shutdown date: 2027-06-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_LIVE_1 = of("gpt-live-1")

            @JvmField val GPT_LIVE_1_1 = of("gpt-live-1.1")

            @JvmStatic fun of(value: String) = Model(JsonField.of(value))
        }

        /** An enum containing [Model]'s known values. */
        enum class Known {
            @Deprecated(
                "Announced shutdown date: 2027-06-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_LIVE_1,
            GPT_LIVE_1_1,
        }

        /**
         * An enum containing [Model]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Model] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            @Deprecated(
                "Announced shutdown date: 2027-06-01. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_LIVE_1,
            GPT_LIVE_1_1,
            /** An enum member indicating that [Model] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                GPT_LIVE_1 -> Value.GPT_LIVE_1
                GPT_LIVE_1_1 -> Value.GPT_LIVE_1_1
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                GPT_LIVE_1 -> Known.GPT_LIVE_1
                GPT_LIVE_1_1 -> Known.GPT_LIVE_1_1
                else -> throw OpenAIInvalidDataException("Unknown Model: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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
        fun validate(): Model = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Model && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Startup audio configuration. Only primary WebSockets accept audio.format; WebRTC and SIP
     * negotiate their media format. Voice and format are immutable after startup.
     */
    class Audio
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val format: JsonField<AudioFormat>,
        private val output: JsonField<Output>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("format")
            @ExcludeMissing
            format: JsonField<AudioFormat> = JsonMissing.of(),
            @JsonProperty("output") @ExcludeMissing output: JsonField<Output> = JsonMissing.of(),
        ) : this(format, output, mutableMapOf())

        /**
         * Audio encoding and sample rate for audio sent and received over a Live WebSocket
         * connection. WebRTC and SIP negotiate their media format separately. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun format(): java.util.Optional<AudioFormat> = format.getOptional("format")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun formatOrThrow(): AudioFormat = format.getRequired("format")

        /**
         * Voice and gain settings for Live audio output. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun output(): java.util.Optional<Output> = output.getOptional("output")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outputOrThrow(): Output = output.getRequired("output")

        /**
         * Returns the raw JSON value of [format].
         *
         * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<AudioFormat> = format

        /**
         * Returns the raw JSON value of [output].
         *
         * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("output") @ExcludeMissing fun _output(): JsonField<Output> = output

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
                "format" to this.format,
                "output" to this.output,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Audio]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Audio]. */
        class Builder internal constructor() {

            private var format: JsonField<AudioFormat> = JsonMissing.of()
            private var output: JsonField<Output> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(audio: Audio) = apply {
                format = audio.format
                output = audio.output
                additionalProperties = audio.additionalProperties.toMutableMap()
            }

            /**
             * Audio encoding and sample rate for audio sent and received over a Live WebSocket
             * connection. WebRTC and SIP negotiate their media format separately.
             */
            fun format(format: AudioFormat) = format(JsonField.of(format))

            /**
             * Sets [Builder.format] to an arbitrary JSON value.
             *
             * You should usually call [Builder.format] with a well-typed [AudioFormat] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun format(format: JsonField<AudioFormat>) = apply { this.format = format }

            /** Alias for calling [format] with `AudioFormat.ofAudioPcm(audioPcm)`. */
            fun format(audioPcm: AudioFormat.AudioPcm) = format(AudioFormat.ofAudioPcm(audioPcm))

            /**
             * Alias for calling [format] with the following:
             * ```java
             * AudioFormat.AudioPcm.builder()
             *     .rate(rate)
             *     .build()
             * ```
             */
            fun audioPcmFormat(rate: AudioFormat.AudioPcm.Rate) =
                format(AudioFormat.AudioPcm.builder().rate(rate).build())

            /** Alias for calling [format] with `AudioFormat.ofAudioPcmu(audioPcmu)`. */
            fun format(audioPcmu: AudioFormat.AudioPcmu) =
                format(AudioFormat.ofAudioPcmu(audioPcmu))

            /**
             * Alias for calling [format] with the following:
             * ```java
             * AudioFormat.AudioPcmu.builder()
             *     .rate(rate)
             *     .build()
             * ```
             */
            fun audioPcmuFormat(rate: Long) =
                format(AudioFormat.AudioPcmu.builder().rate(rate).build())

            /** Alias for calling [format] with `AudioFormat.ofAudioPcma(audioPcma)`. */
            fun format(audioPcma: AudioFormat.AudioPcma) =
                format(AudioFormat.ofAudioPcma(audioPcma))

            /**
             * Alias for calling [format] with the following:
             * ```java
             * AudioFormat.AudioPcma.builder()
             *     .rate(rate)
             *     .build()
             * ```
             */
            fun audioPcmaFormat(rate: Long) =
                format(AudioFormat.AudioPcma.builder().rate(rate).build())

            /** Voice and gain settings for Live audio output. */
            fun output(output: Output) = output(JsonField.of(output))

            /**
             * Sets [Builder.output] to an arbitrary JSON value.
             *
             * You should usually call [Builder.output] with a well-typed [Output] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun output(output: JsonField<Output>) = apply { this.output = output }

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
             * Returns an immutable instance of [Audio].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Audio = Audio(format, output, additionalProperties.toMutableMap())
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
        fun validate(): Audio = apply {
            if (validated) {
                return@apply
            }

            format().ifPresent { it.validate() }
            output().ifPresent { it.validate() }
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
            (format.asKnown().getOrNull()?.validity() ?: 0) +
                (output.asKnown().getOrNull()?.validity() ?: 0)

        /** Voice and gain settings for Live audio output. */
        class Output
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val gainDb: JsonField<Double>,
            private val voice: JsonField<Voice>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("gain_db")
                @ExcludeMissing
                gainDb: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("voice") @ExcludeMissing voice: JsonField<Voice> = JsonMissing.of(),
            ) : this(gainDb, voice, mutableMapOf())

            /**
             * Gain applied to the mixed output before recording and encoding, from -12 to +12 dB.
             * Defaults to 0 dB (unchanged). Negative values lower the volume. Positive values raise
             * it, subject to peak limiting. Cannot change after startup. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun gainDb(): java.util.Optional<Double> = gainDb.getOptional("gain_db")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun gainDbOrThrow(): Double = gainDb.getRequired("gain_db")

            /**
             * The voice used for Live speech, as a built-in voice name or a custom voice object
             * containing its ID. Defaults to `marin` and cannot change after startup. Returns empty
             * if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun voice(): java.util.Optional<Voice> = voice.getOptional("voice")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun voiceOrThrow(): Voice = voice.getRequired("voice")

            /**
             * Returns the raw JSON value of [gainDb].
             *
             * Unlike [gainDb], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gain_db") @ExcludeMissing fun _gainDb(): JsonField<Double> = gainDb

            /**
             * Returns the raw JSON value of [voice].
             *
             * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("voice") @ExcludeMissing fun _voice(): JsonField<Voice> = voice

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
                    "gain_db" to this.gainDb,
                    "voice" to this.voice,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Output]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Output]. */
            class Builder internal constructor() {

                private var gainDb: JsonField<Double> = JsonMissing.of()
                private var voice: JsonField<Voice> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(output: Output) = apply {
                    gainDb = output.gainDb
                    voice = output.voice
                    additionalProperties = output.additionalProperties.toMutableMap()
                }

                /**
                 * Gain applied to the mixed output before recording and encoding, from -12 to +12
                 * dB. Defaults to 0 dB (unchanged). Negative values lower the volume. Positive
                 * values raise it, subject to peak limiting. Cannot change after startup.
                 */
                fun gainDb(gainDb: Double) = gainDb(JsonField.of(gainDb))

                /**
                 * Sets [Builder.gainDb] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gainDb] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gainDb(gainDb: JsonField<Double>) = apply { this.gainDb = gainDb }

                /**
                 * The voice used for Live speech, as a built-in voice name or a custom voice object
                 * containing its ID. Defaults to `marin` and cannot change after startup.
                 */
                fun voice(voice: Voice) = voice(JsonField.of(voice))

                /**
                 * Sets [Builder.voice] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.voice] with a well-typed [Voice] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun voice(voice: JsonField<Voice>) = apply { this.voice = voice }

                /** Alias for calling [voice] with `Voice.ofString(string)`. */
                fun voice(string: String) = voice(Voice.ofString(string))

                /** Alias for calling [voice] with `Voice.ofBuiltIn(builtIn)`. */
                fun voice(builtIn: BuiltInVoice) = voice(Voice.ofBuiltIn(builtIn))

                /** Alias for calling [voice] with `Voice.ofCustom(custom)`. */
                fun voice(custom: CustomVoice) = voice(Voice.ofCustom(custom))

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
                 * Returns an immutable instance of [Output].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Output = Output(gainDb, voice, additionalProperties.toMutableMap())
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
            fun validate(): Output = apply {
                if (validated) {
                    return@apply
                }

                gainDb()
                voice().ifPresent { it.validate() }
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
                (if (gainDb.asKnown().isPresent) 1 else 0) +
                    (voice.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * The voice used for Live speech, as a built-in voice name or a custom voice object
             * containing its ID. Defaults to `marin` and cannot change after startup.
             */
            @JsonDeserialize(using = Voice.Deserializer::class)
            @JsonSerialize(using = Voice.Serializer::class)
            class Voice
            private constructor(
                private val string: String? = null,
                private val builtIn: BuiltInVoice? = null,
                private val custom: CustomVoice? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): Optional<String> = Optional.ofNullable(string)

                /** A built-in voice available for Live speech. */
                fun builtIn(): Optional<BuiltInVoice> = Optional.ofNullable(builtIn)

                fun custom(): Optional<CustomVoice> = Optional.ofNullable(custom)

                fun isString(): Boolean = string != null

                fun isBuiltIn(): Boolean = builtIn != null

                fun isCustom(): Boolean = custom != null

                fun asString(): String = string.getOrThrow("string")

                /** A built-in voice available for Live speech. */
                fun asBuiltIn(): BuiltInVoice = builtIn.getOrThrow("builtIn")

                fun asCustom(): CustomVoice = custom.getOrThrow("custom")

                fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```java
                 * import com.openai.core.JsonValue;
                 * import java.util.Optional;
                 *
                 * Optional<String> result = voice.accept(new Voice.Visitor<Optional<String>>() {
                 *     @Override
                 *     public Optional<String> visitString(String string) {
                 *         return Optional.of(string.toString());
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
                 * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        builtIn != null -> visitor.visitBuiltIn(builtIn)
                        custom != null -> visitor.visitCustom(custom)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Voice = apply {
                    if (validated) {
                        return@apply
                    }

                    when {
                        string != null -> {}
                        builtIn != null -> builtIn.validate()
                        custom != null -> custom.validate()
                        else -> throw OpenAIInvalidDataException("Unknown Voice")
                    }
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
                    when {
                        string != null -> 1
                        builtIn != null -> builtIn.validity()
                        custom != null -> custom.validity()
                        else -> 0
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Voice &&
                        string == other.string &&
                        builtIn == other.builtIn &&
                        custom == other.custom &&
                        (string != null ||
                            builtIn != null ||
                            custom != null ||
                            _json == other._json)
                }

                override fun hashCode(): Int =
                    if (string == null && builtIn == null && custom == null) Objects.hash(_json)
                    else Objects.hash(string, builtIn, custom)

                override fun toString(): String =
                    when {
                        string != null -> "Voice{string=$string}"
                        builtIn != null -> "Voice{builtIn=$builtIn}"
                        custom != null -> "Voice{custom=$custom}"
                        _json != null -> "Voice{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Voice")
                    }

                companion object {

                    @JvmStatic fun ofString(string: String) = Voice(string = string)

                    /** A built-in voice available for Live speech. */
                    @JvmStatic fun ofBuiltIn(builtIn: BuiltInVoice) = Voice(builtIn = builtIn)

                    @JvmStatic fun ofCustom(custom: CustomVoice) = Voice(custom = custom)
                }

                /**
                 * An interface that defines how to map each variant of [Voice] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T = unknown(JsonValue.from(string))

                    /** A built-in voice available for Live speech. */
                    fun visitBuiltIn(builtIn: BuiltInVoice): T = unknown(JsonValue.from(builtIn))

                    fun visitCustom(custom: CustomVoice): T = unknown(JsonValue.from(custom))

                    /**
                     * Maps an unknown variant of [Voice] to a value of type [T].
                     *
                     * An instance of [Voice] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Voice")
                    }
                }

                internal class Deserializer : BaseDeserializer<Voice>(Voice::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Voice {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, BuiltInVoice::class.javaObjectType)?.let {
                                        Voice(builtIn = it, _json = json)
                                    },
                                    tryDeserialize(node, CustomVoice::class.javaObjectType)?.let {
                                        Voice(custom = it, _json = json)
                                    },
                                    tryDeserialize(node, String::class.javaObjectType)?.let {
                                        Voice(string = it, _json = json)
                                    },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants (e.g. deserializing from
                            // boolean).
                            0 -> Voice(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<Voice>(Voice::class) {

                    override fun serialize(
                        value: Voice,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.builtIn != null -> generator.writeObject(value.builtIn)
                            value.custom != null -> generator.writeObject(value.custom)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Voice")
                        }
                    }
                }
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Output &&
                    gainDb == other.gainDb &&
                    voice == other.voice &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(gainDb, voice, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Output{gainDb=$gainDb, voice=$voice, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Audio &&
                format == other.format &&
                output == other.output &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(format, output, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Audio{format=$format, output=$output, additionalProperties=$additionalProperties}"
    }

    /**
     * Who handles tasks delegated by the Live model. Omitted or null selects your application; use
     * `responses` or `decisions` to delegate to the corresponding API.
     */
    @JsonDeserialize(using = Delegation.Deserializer::class)
    @JsonSerialize(using = Delegation.Serializer::class)
    class Delegation
    private constructor(
        private val client: ClientDelegation? = null,
        private val responses: Responses? = null,
        private val decisions: Decisions? = null,
        private val _json: JsonValue? = null,
    ) {

        /**
         * Delegate tasks to your application. The Live session emits delegation events that your
         * backend handles.
         */
        fun client(): Optional<ClientDelegation> = Optional.ofNullable(client)

        /** Delegate tasks to a Responses model managed by the Live session. */
        fun responses(): Optional<Responses> = Optional.ofNullable(responses)

        fun decisions(): Optional<Decisions> = Optional.ofNullable(decisions)

        fun isClient(): Boolean = client != null

        fun isResponses(): Boolean = responses != null

        fun isDecisions(): Boolean = decisions != null

        /**
         * Delegate tasks to your application. The Live session emits delegation events that your
         * backend handles.
         */
        fun asClient(): ClientDelegation = client.getOrThrow("client")

        /** Delegate tasks to a Responses model managed by the Live session. */
        fun asResponses(): Responses = responses.getOrThrow("responses")

        fun asDecisions(): Decisions = decisions.getOrThrow("decisions")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.openai.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = delegation.accept(new Delegation.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitClient(ClientDelegation client) {
         *         return Optional.of(client.toString());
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                client != null -> visitor.visitClient(client)
                responses != null -> visitor.visitResponses(responses)
                decisions != null -> visitor.visitDecisions(decisions)
                else -> visitor.unknown(_json)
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
        fun validate(): Delegation = apply {
            if (validated) {
                return@apply
            }

            when {
                client != null -> client.validate()
                responses != null -> responses.validate()
                decisions != null -> decisions.validate()
                else -> throw OpenAIInvalidDataException("Unknown Delegation")
            }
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
            when {
                client != null -> client.validity()
                responses != null -> responses.validity()
                decisions != null -> decisions.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Delegation &&
                client == other.client &&
                responses == other.responses &&
                decisions == other.decisions &&
                (client != null || responses != null || decisions != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (client == null && responses == null && decisions == null) Objects.hash(_json)
            else Objects.hash(client, responses, decisions)

        override fun toString(): String =
            when {
                client != null -> "Delegation{client=$client}"
                responses != null -> "Delegation{responses=$responses}"
                decisions != null -> "Delegation{decisions=$decisions}"
                _json != null -> "Delegation{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Delegation")
            }

        companion object {

            /**
             * Delegate tasks to your application. The Live session emits delegation events that
             * your backend handles.
             */
            @JvmStatic fun ofClient(client: ClientDelegation) = Delegation(client = client)

            /** Delegate tasks to a Responses model managed by the Live session. */
            @JvmStatic fun ofResponses(responses: Responses) = Delegation(responses = responses)

            @JvmStatic fun ofDecisions(decisions: Decisions) = Delegation(decisions = decisions)
        }

        /**
         * An interface that defines how to map each variant of [Delegation] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * Delegate tasks to your application. The Live session emits delegation events that
             * your backend handles.
             */
            fun visitClient(client: ClientDelegation): T = unknown(JsonValue.from(client))

            /** Delegate tasks to a Responses model managed by the Live session. */
            fun visitResponses(responses: Responses): T = unknown(JsonValue.from(responses))

            fun visitDecisions(decisions: Decisions): T = unknown(JsonValue.from(decisions))

            /**
             * Maps an unknown variant of [Delegation] to a value of type [T].
             *
             * An instance of [Delegation] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Delegation")
            }
        }

        internal class Deserializer : BaseDeserializer<Delegation>(Delegation::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Delegation {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "client" -> {
                        return tryDeserialize(node, ClientDelegation::class.javaObjectType)?.let {
                            Delegation(client = it, _json = json)
                        } ?: Delegation(_json = json)
                    }
                    "responses" -> {
                        return tryDeserialize(node, Responses::class.javaObjectType)?.let {
                            Delegation(responses = it, _json = json)
                        } ?: Delegation(_json = json)
                    }
                    "decisions" -> {
                        return tryDeserialize(node, Decisions::class.javaObjectType)?.let {
                            Delegation(decisions = it, _json = json)
                        } ?: Delegation(_json = json)
                    }
                }

                return Delegation(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Delegation>(Delegation::class) {

            override fun serialize(
                value: Delegation,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.client != null -> generator.writeObject(value.client)
                    value.responses != null -> generator.writeObject(value.responses)
                    value.decisions != null -> generator.writeObject(value.decisions)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Delegation")
                }
            }
        }

        /** Delegate tasks to a Responses model managed by the Live session. */
        class Responses
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val responses: JsonField<ResponsesDelegationConfig>,
            private val type: JsonValue,
            private val acknowledgementDelayMs: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("responses")
                @ExcludeMissing
                responses: JsonField<ResponsesDelegationConfig> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("acknowledgement_delay_ms")
                @ExcludeMissing
                acknowledgementDelayMs: JsonField<Long> = JsonMissing.of(),
            ) : this(responses, type, acknowledgementDelayMs, mutableMapOf())

            /**
             * Backend model, prompt, and tools used when the Live session delegates a task to
             * Responses. The schema requires this property. Returns empty if the JSON property is
             * missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun responses(): java.util.Optional<ResponsesDelegationConfig> =
                responses.getOptional("responses")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun responsesOrThrow(): ResponsesDelegationConfig = responses.getRequired("responses")

            /**
             * The delegation owner. Always `responses` for tasks handled by the Responses API. The
             * schema requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("responses")) ->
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
             * Milliseconds to wait before requesting an automatic spoken acknowledgement for a
             * delegation. The model may still speak before this delay. Any commentary or thinking
             * appended to the session cancels all pending acknowledgements, including those for
             * other delegations. Defaults to 400 for Decisions sessions and 0 (request immediately)
             * for other sessions. Omission in a session update preserves the current value. Updates
             * apply to subsequent delegations. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun acknowledgementDelayMs(): java.util.Optional<Long> =
                acknowledgementDelayMs.getOptional("acknowledgement_delay_ms")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun acknowledgementDelayMsOrThrow(): Long =
                acknowledgementDelayMs.getRequired("acknowledgement_delay_ms")

            /**
             * Returns the raw JSON value of [responses].
             *
             * Unlike [responses], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("responses")
            @ExcludeMissing
            fun _responses(): JsonField<ResponsesDelegationConfig> = responses

            /**
             * Returns the raw JSON value of [acknowledgementDelayMs].
             *
             * Unlike [acknowledgementDelayMs], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("acknowledgement_delay_ms")
            @ExcludeMissing
            fun _acknowledgementDelayMs(): JsonField<Long> = acknowledgementDelayMs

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
                    "responses" to this.responses,
                    "type" to this.type,
                    "acknowledgement_delay_ms" to this.acknowledgementDelayMs,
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
                 * Returns a mutable builder for constructing an instance of [Responses].
                 *
                 * The following fields are required:
                 * ```java
                 * .responses()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Responses]. */
            class Builder internal constructor() {

                private var responses: JsonField<ResponsesDelegationConfig>? = null
                private var type: JsonValue = JsonValue.from("responses")
                private var acknowledgementDelayMs: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(responses: Responses) = apply {
                    this.responses = responses.responses
                    type = responses.type
                    acknowledgementDelayMs = responses.acknowledgementDelayMs
                    additionalProperties = responses.additionalProperties.toMutableMap()
                }

                /**
                 * Backend model, prompt, and tools used when the Live session delegates a task to
                 * Responses.
                 */
                fun responses(responses: ResponsesDelegationConfig) =
                    responses(JsonField.of(responses))

                /**
                 * Sets [Builder.responses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.responses] with a well-typed
                 * [ResponsesDelegationConfig] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun responses(responses: JsonField<ResponsesDelegationConfig>) = apply {
                    this.responses = responses
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("responses")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /**
                 * Milliseconds to wait before requesting an automatic spoken acknowledgement for a
                 * delegation. The model may still speak before this delay. Any commentary or
                 * thinking appended to the session cancels all pending acknowledgements, including
                 * those for other delegations. Defaults to 400 for Decisions sessions and 0
                 * (request immediately) for other sessions. Omission in a session update preserves
                 * the current value. Updates apply to subsequent delegations.
                 */
                fun acknowledgementDelayMs(acknowledgementDelayMs: Long) =
                    acknowledgementDelayMs(JsonField.of(acknowledgementDelayMs))

                /**
                 * Sets [Builder.acknowledgementDelayMs] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.acknowledgementDelayMs] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun acknowledgementDelayMs(acknowledgementDelayMs: JsonField<Long>) = apply {
                    this.acknowledgementDelayMs = acknowledgementDelayMs
                }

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
                 * Returns an immutable instance of [Responses].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .responses()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Responses =
                    Responses(
                        checkRequired("responses", responses),
                        type,
                        acknowledgementDelayMs,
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
            fun validate(): Responses = apply {
                if (validated) {
                    return@apply
                }

                responsesOrThrow().validate()
                typeOrThrow()
                acknowledgementDelayMs()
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
                (responses.asKnown().getOrNull()?.validity() ?: 0) +
                    type.let { if (it == JsonValue.from("responses")) 1 else 0 } +
                    (if (acknowledgementDelayMs.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Responses &&
                    responses == other.responses &&
                    type == other.type &&
                    acknowledgementDelayMs == other.acknowledgementDelayMs &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(responses, type, acknowledgementDelayMs, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Responses{responses=$responses, type=$type, acknowledgementDelayMs=$acknowledgementDelayMs, additionalProperties=$additionalProperties}"
        }

        class Decisions
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val decisions: JsonField<DecisionsDelegationConfig>,
            private val type: JsonValue,
            private val acknowledgementDelayMs: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("decisions")
                @ExcludeMissing
                decisions: JsonField<DecisionsDelegationConfig> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("acknowledgement_delay_ms")
                @ExcludeMissing
                acknowledgementDelayMs: JsonField<Long> = JsonMissing.of(),
            ) : this(decisions, type, acknowledgementDelayMs, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun decisions(): java.util.Optional<DecisionsDelegationConfig> =
                decisions.getOptional("decisions")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun decisionsOrThrow(): DecisionsDelegationConfig = decisions.getRequired("decisions")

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
                    !(raw == JsonValue.from("decisions")) ->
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
             * Milliseconds to wait before requesting an automatic spoken acknowledgement for a
             * delegation. The model may still speak before this delay. Any commentary or thinking
             * appended to the session cancels all pending acknowledgements, including those for
             * other delegations. Defaults to 400. Updates apply to subsequent delegations. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun acknowledgementDelayMs(): java.util.Optional<Long> =
                acknowledgementDelayMs.getOptional("acknowledgement_delay_ms")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun acknowledgementDelayMsOrThrow(): Long =
                acknowledgementDelayMs.getRequired("acknowledgement_delay_ms")

            /**
             * Returns the raw JSON value of [decisions].
             *
             * Unlike [decisions], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("decisions")
            @ExcludeMissing
            fun _decisions(): JsonField<DecisionsDelegationConfig> = decisions

            /**
             * Returns the raw JSON value of [acknowledgementDelayMs].
             *
             * Unlike [acknowledgementDelayMs], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("acknowledgement_delay_ms")
            @ExcludeMissing
            fun _acknowledgementDelayMs(): JsonField<Long> = acknowledgementDelayMs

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
                    "decisions" to this.decisions,
                    "type" to this.type,
                    "acknowledgement_delay_ms" to this.acknowledgementDelayMs,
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
                 * Returns a mutable builder for constructing an instance of [Decisions].
                 *
                 * The following fields are required:
                 * ```java
                 * .decisions()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Decisions]. */
            class Builder internal constructor() {

                private var decisions: JsonField<DecisionsDelegationConfig>? = null
                private var type: JsonValue = JsonValue.from("decisions")
                private var acknowledgementDelayMs: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(decisions: Decisions) = apply {
                    this.decisions = decisions.decisions
                    type = decisions.type
                    acknowledgementDelayMs = decisions.acknowledgementDelayMs
                    additionalProperties = decisions.additionalProperties.toMutableMap()
                }

                fun decisions(decisions: DecisionsDelegationConfig) =
                    decisions(JsonField.of(decisions))

                /**
                 * Sets [Builder.decisions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.decisions] with a well-typed
                 * [DecisionsDelegationConfig] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun decisions(decisions: JsonField<DecisionsDelegationConfig>) = apply {
                    this.decisions = decisions
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("decisions")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /**
                 * Milliseconds to wait before requesting an automatic spoken acknowledgement for a
                 * delegation. The model may still speak before this delay. Any commentary or
                 * thinking appended to the session cancels all pending acknowledgements, including
                 * those for other delegations. Defaults to 400. Updates apply to subsequent
                 * delegations.
                 */
                fun acknowledgementDelayMs(acknowledgementDelayMs: Long) =
                    acknowledgementDelayMs(JsonField.of(acknowledgementDelayMs))

                /**
                 * Sets [Builder.acknowledgementDelayMs] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.acknowledgementDelayMs] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun acknowledgementDelayMs(acknowledgementDelayMs: JsonField<Long>) = apply {
                    this.acknowledgementDelayMs = acknowledgementDelayMs
                }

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
                 * Returns an immutable instance of [Decisions].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .decisions()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Decisions =
                    Decisions(
                        checkRequired("decisions", decisions),
                        type,
                        acknowledgementDelayMs,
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
            fun validate(): Decisions = apply {
                if (validated) {
                    return@apply
                }

                decisionsOrThrow().validate()
                typeOrThrow()
                acknowledgementDelayMs()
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
                (decisions.asKnown().getOrNull()?.validity() ?: 0) +
                    type.let { if (it == JsonValue.from("decisions")) 1 else 0 } +
                    (if (acknowledgementDelayMs.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Decisions &&
                    decisions == other.decisions &&
                    type == other.type &&
                    acknowledgementDelayMs == other.acknowledgementDelayMs &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(decisions, type, acknowledgementDelayMs, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Decisions{decisions=$decisions, type=$type, acknowledgementDelayMs=$acknowledgementDelayMs, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionResource &&
            id == other.id &&
            expiresAt == other.expiresAt &&
            model == other.model &&
            status == other.status &&
            audio == other.audio &&
            client == other.client &&
            delegation == other.delegation &&
            input == other.input &&
            instructions == other.instructions &&
            safetyIdentifier == other.safetyIdentifier &&
            speechEagerness == other.speechEagerness &&
            store == other.store &&
            triggers == other.triggers &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            expiresAt,
            model,
            status,
            audio,
            client,
            delegation,
            input,
            instructions,
            safetyIdentifier,
            speechEagerness,
            store,
            triggers,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SessionResource{id=$id, expiresAt=$expiresAt, model=$model, status=$status, audio=$audio, client=$client, delegation=$delegation, input=$input, instructions=$instructions, safetyIdentifier=$safetyIdentifier, speechEagerness=$speechEagerness, store=$store, triggers=$triggers, additionalProperties=$additionalProperties}"
}
