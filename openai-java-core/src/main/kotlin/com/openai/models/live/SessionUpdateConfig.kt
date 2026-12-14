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
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Changes to an active Live session's delegation settings and transcript triggers. */
class SessionUpdateConfig
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val delegation: JsonField<Delegation>,
    private val triggers: JsonField<List<DecisionTrigger>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("delegation")
        @ExcludeMissing
        delegation: JsonField<Delegation> = JsonMissing.of(),
        @JsonProperty("triggers")
        @ExcludeMissing
        triggers: JsonField<List<DecisionTrigger>> = JsonMissing.of(),
    ) : this(delegation, triggers.map { it.toImmutable() }, mutableMapOf())

    /**
     * Delegation settings to update. The delegation type must match the current session; omitted
     * settings retain their values. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun delegation(): java.util.Optional<Delegation> = delegation.getOptional("delegation")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun delegationOrThrow(): Delegation = delegation.getRequired("delegation")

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
     * Returns the raw JSON value of [delegation].
     *
     * Unlike [delegation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("delegation")
    @ExcludeMissing
    fun _delegation(): JsonField<Delegation> = delegation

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
            "delegation" to this.delegation,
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

        /** Returns a mutable builder for constructing an instance of [SessionUpdateConfig]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionUpdateConfig]. */
    class Builder internal constructor() {

        private var delegation: JsonField<Delegation> = JsonMissing.of()
        private var triggers: JsonField<MutableList<DecisionTrigger>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sessionUpdateConfig: SessionUpdateConfig) = apply {
            delegation = sessionUpdateConfig.delegation
            triggers = sessionUpdateConfig.triggers.map { it.toMutableList() }
            additionalProperties = sessionUpdateConfig.additionalProperties.toMutableMap()
        }

        /**
         * Delegation settings to update. The delegation type must match the current session;
         * omitted settings retain their values.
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

        /** Alias for calling [delegation] with `Delegation.ofDecisions(decisions)`. */
        fun delegation(decisions: Delegation.Decisions) =
            delegation(Delegation.ofDecisions(decisions))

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
         * Returns an immutable instance of [SessionUpdateConfig].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SessionUpdateConfig =
            SessionUpdateConfig(
                delegation,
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
    fun validate(): SessionUpdateConfig = apply {
        if (validated) {
            return@apply
        }

        delegation().ifPresent { it.validate() }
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
        (delegation.asKnown().getOrNull()?.validity() ?: 0) +
            (triggers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    /**
     * Delegation settings to update. The delegation type must match the current session; omitted
     * settings retain their values.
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

        /**
         * Update the Responses backend for an existing Live session without changing delegation
         * ownership.
         */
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

        /**
         * Update the Responses backend for an existing Live session without changing delegation
         * ownership.
         */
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

            accept(
                object : Visitor<Unit> {
                    override fun visitClient(client: ClientDelegation) {
                        client.validate()
                    }

                    override fun visitResponses(responses: Responses) {
                        responses.validate()
                    }

                    override fun visitDecisions(decisions: Decisions) {
                        decisions.validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitClient(client: ClientDelegation) = client.validity()

                    override fun visitResponses(responses: Responses) = responses.validity()

                    override fun visitDecisions(decisions: Decisions) = decisions.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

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

            /**
             * Update the Responses backend for an existing Live session without changing delegation
             * ownership.
             */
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

            /**
             * Update the Responses backend for an existing Live session without changing delegation
             * ownership.
             */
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
                        return tryDeserialize(node, jacksonTypeRef<ClientDelegation>())?.let {
                            Delegation(client = it, _json = json)
                        } ?: Delegation(_json = json)
                    }
                    "responses" -> {
                        return tryDeserialize(node, jacksonTypeRef<Responses>())?.let {
                            Delegation(responses = it, _json = json)
                        } ?: Delegation(_json = json)
                    }
                    "decisions" -> {
                        return tryDeserialize(node, jacksonTypeRef<Decisions>())?.let {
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

        /**
         * Update the Responses backend for an existing Live session without changing delegation
         * ownership.
         */
        class Responses
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonValue,
            private val acknowledgementDelayMs: JsonField<Long>,
            private val responses: JsonField<ResponsesDelegationUpdateConfig>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("acknowledgement_delay_ms")
                @ExcludeMissing
                acknowledgementDelayMs: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("responses")
                @ExcludeMissing
                responses: JsonField<ResponsesDelegationUpdateConfig> = JsonMissing.of(),
            ) : this(type, acknowledgementDelayMs, responses, mutableMapOf())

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
             * Responses backend settings to update. Omitted settings keep their existing values.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun responses(): java.util.Optional<ResponsesDelegationUpdateConfig> =
                responses.getOptional("responses")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun responsesOrThrow(): ResponsesDelegationUpdateConfig =
                responses.getRequired("responses")

            /**
             * Returns the raw JSON value of [acknowledgementDelayMs].
             *
             * Unlike [acknowledgementDelayMs], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("acknowledgement_delay_ms")
            @ExcludeMissing
            fun _acknowledgementDelayMs(): JsonField<Long> = acknowledgementDelayMs

            /**
             * Returns the raw JSON value of [responses].
             *
             * Unlike [responses], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("responses")
            @ExcludeMissing
            fun _responses(): JsonField<ResponsesDelegationUpdateConfig> = responses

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
                    "type" to this.type,
                    "acknowledgement_delay_ms" to this.acknowledgementDelayMs,
                    "responses" to this.responses,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Responses]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Responses]. */
            class Builder internal constructor() {

                private var type: JsonValue = JsonValue.from("responses")
                private var acknowledgementDelayMs: JsonField<Long> = JsonMissing.of()
                private var responses: JsonField<ResponsesDelegationUpdateConfig> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(responses: Responses) = apply {
                    type = responses.type
                    acknowledgementDelayMs = responses.acknowledgementDelayMs
                    this.responses = responses.responses
                    additionalProperties = responses.additionalProperties.toMutableMap()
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

                /**
                 * Responses backend settings to update. Omitted settings keep their existing
                 * values.
                 */
                fun responses(responses: ResponsesDelegationUpdateConfig) =
                    responses(JsonField.of(responses))

                /**
                 * Sets [Builder.responses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.responses] with a well-typed
                 * [ResponsesDelegationUpdateConfig] value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun responses(responses: JsonField<ResponsesDelegationUpdateConfig>) = apply {
                    this.responses = responses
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
                 */
                fun build(): Responses =
                    Responses(
                        type,
                        acknowledgementDelayMs,
                        responses,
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

                typeOrThrow()
                acknowledgementDelayMs()
                responses().ifPresent { it.validate() }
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
                type.let { if (it == JsonValue.from("responses")) 1 else 0 } +
                    (if (acknowledgementDelayMs.asKnown().isPresent) 1 else 0) +
                    (responses.asKnown().getOrNull()?.validity() ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Responses &&
                    type == other.type &&
                    acknowledgementDelayMs == other.acknowledgementDelayMs &&
                    responses == other.responses &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(type, acknowledgementDelayMs, responses, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Responses{type=$type, acknowledgementDelayMs=$acknowledgementDelayMs, responses=$responses, additionalProperties=$additionalProperties}"
        }

        class Decisions
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonValue,
            private val acknowledgementDelayMs: JsonField<Long>,
            private val decisions: JsonField<DecisionsDelegationUpdateConfig>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("acknowledgement_delay_ms")
                @ExcludeMissing
                acknowledgementDelayMs: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("decisions")
                @ExcludeMissing
                decisions: JsonField<DecisionsDelegationUpdateConfig> = JsonMissing.of(),
            ) : this(type, acknowledgementDelayMs, decisions, mutableMapOf())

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
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun decisions(): java.util.Optional<DecisionsDelegationUpdateConfig> =
                decisions.getOptional("decisions")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun decisionsOrThrow(): DecisionsDelegationUpdateConfig =
                decisions.getRequired("decisions")

            /**
             * Returns the raw JSON value of [acknowledgementDelayMs].
             *
             * Unlike [acknowledgementDelayMs], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("acknowledgement_delay_ms")
            @ExcludeMissing
            fun _acknowledgementDelayMs(): JsonField<Long> = acknowledgementDelayMs

            /**
             * Returns the raw JSON value of [decisions].
             *
             * Unlike [decisions], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("decisions")
            @ExcludeMissing
            fun _decisions(): JsonField<DecisionsDelegationUpdateConfig> = decisions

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
                    "type" to this.type,
                    "acknowledgement_delay_ms" to this.acknowledgementDelayMs,
                    "decisions" to this.decisions,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Decisions]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Decisions]. */
            class Builder internal constructor() {

                private var type: JsonValue = JsonValue.from("decisions")
                private var acknowledgementDelayMs: JsonField<Long> = JsonMissing.of()
                private var decisions: JsonField<DecisionsDelegationUpdateConfig> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(decisions: Decisions) = apply {
                    type = decisions.type
                    acknowledgementDelayMs = decisions.acknowledgementDelayMs
                    this.decisions = decisions.decisions
                    additionalProperties = decisions.additionalProperties.toMutableMap()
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

                fun decisions(decisions: DecisionsDelegationUpdateConfig) =
                    decisions(JsonField.of(decisions))

                /**
                 * Sets [Builder.decisions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.decisions] with a well-typed
                 * [DecisionsDelegationUpdateConfig] value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun decisions(decisions: JsonField<DecisionsDelegationUpdateConfig>) = apply {
                    this.decisions = decisions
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
                 */
                fun build(): Decisions =
                    Decisions(
                        type,
                        acknowledgementDelayMs,
                        decisions,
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

                typeOrThrow()
                acknowledgementDelayMs()
                decisions().ifPresent { it.validate() }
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
                type.let { if (it == JsonValue.from("decisions")) 1 else 0 } +
                    (if (acknowledgementDelayMs.asKnown().isPresent) 1 else 0) +
                    (decisions.asKnown().getOrNull()?.validity() ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Decisions &&
                    type == other.type &&
                    acknowledgementDelayMs == other.acknowledgementDelayMs &&
                    decisions == other.decisions &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(type, acknowledgementDelayMs, decisions, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Decisions{type=$type, acknowledgementDelayMs=$acknowledgementDelayMs, decisions=$decisions, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionUpdateConfig &&
            delegation == other.delegation &&
            triggers == other.triggers &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(delegation, triggers, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SessionUpdateConfig{delegation=$delegation, triggers=$triggers, additionalProperties=$additionalProperties}"
}
