// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Emitted when recorded spend crosses an OpenAI-defined percentage of the session limit. A jump
 * across several thresholds emits only the highest newly crossed threshold.
 */
class AgentSessionBudgetConsumedPercentageEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val eventId: JsonField<String>,
    private val sessionId: JsonField<String>,
    private val spendControl: JsonField<SpendControl>,
    private val thresholdPercentage: JsonField<Long>,
    private val type: JsonValue,
    private val obfuscation: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("session_id") @ExcludeMissing sessionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("spend_control")
        @ExcludeMissing
        spendControl: JsonField<SpendControl> = JsonMissing.of(),
        @JsonProperty("threshold_percentage")
        @ExcludeMissing
        thresholdPercentage: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("obfuscation")
        @ExcludeMissing
        obfuscation: JsonField<String> = JsonMissing.of(),
    ) : this(
        eventId,
        sessionId,
        spendControl,
        thresholdPercentage,
        type,
        obfuscation,
        mutableMapOf(),
    )

    /**
     * The unique event ID. Retries of this crossing retain the same ID. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun eventId(): java.util.Optional<String> = eventId.getOptional("event_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun eventIdOrThrow(): String = eventId.getRequired("event_id")

    /**
     * The session whose spending crossed the threshold. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun sessionId(): java.util.Optional<String> = sessionId.getOptional("session_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun sessionIdOrThrow(): String = sessionId.getRequired("session_id")

    /**
     * The limit used for this crossing, unaffected by later budget edits. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun spendControl(): java.util.Optional<SpendControl> = spendControl.getOptional("spend_control")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun spendControlOrThrow(): SpendControl = spendControl.getRequired("spend_control")

    /**
     * The highest newly crossed integer percentage. Additional values may be enabled. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun thresholdPercentage(): java.util.Optional<Long> =
        thresholdPercentage.getOptional("threshold_percentage")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun thresholdPercentageOrThrow(): Long = thresholdPercentage.getRequired("threshold_percentage")

    /**
     * The type of the object. Always `agent.session.budget_consumed_percentage`. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("agent.session.budget_consumed_percentage")) ->
                throw OpenAIInvalidDataException("`type` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

    /**
     * Random alphanumeric padding. Present when stream obfuscation is enabled. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun obfuscation(): java.util.Optional<String> = obfuscation.getOptional("obfuscation")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun obfuscationOrThrow(): String = obfuscation.getRequired("obfuscation")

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

    /**
     * Returns the raw JSON value of [spendControl].
     *
     * Unlike [spendControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("spend_control")
    @ExcludeMissing
    fun _spendControl(): JsonField<SpendControl> = spendControl

    /**
     * Returns the raw JSON value of [thresholdPercentage].
     *
     * Unlike [thresholdPercentage], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("threshold_percentage")
    @ExcludeMissing
    fun _thresholdPercentage(): JsonField<Long> = thresholdPercentage

    /**
     * Returns the raw JSON value of [obfuscation].
     *
     * Unlike [obfuscation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("obfuscation") @ExcludeMissing fun _obfuscation(): JsonField<String> = obfuscation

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
            "spend_control" to this.spendControl,
            "threshold_percentage" to this.thresholdPercentage,
            "type" to this.type,
            "obfuscation" to this.obfuscation,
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
         * Returns a mutable builder for constructing an instance of
         * [AgentSessionBudgetConsumedPercentageEvent].
         *
         * The following fields are required:
         * ```java
         * .eventId()
         * .sessionId()
         * .spendControl()
         * .thresholdPercentage()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AgentSessionBudgetConsumedPercentageEvent]. */
    class Builder internal constructor() {

        private var eventId: JsonField<String>? = null
        private var sessionId: JsonField<String>? = null
        private var spendControl: JsonField<SpendControl>? = null
        private var thresholdPercentage: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("agent.session.budget_consumed_percentage")
        private var obfuscation: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            agentSessionBudgetConsumedPercentageEvent: AgentSessionBudgetConsumedPercentageEvent
        ) = apply {
            eventId = agentSessionBudgetConsumedPercentageEvent.eventId
            sessionId = agentSessionBudgetConsumedPercentageEvent.sessionId
            spendControl = agentSessionBudgetConsumedPercentageEvent.spendControl
            thresholdPercentage = agentSessionBudgetConsumedPercentageEvent.thresholdPercentage
            type = agentSessionBudgetConsumedPercentageEvent.type
            obfuscation = agentSessionBudgetConsumedPercentageEvent.obfuscation
            additionalProperties =
                agentSessionBudgetConsumedPercentageEvent.additionalProperties.toMutableMap()
        }

        /** The unique event ID. Retries of this crossing retain the same ID. */
        fun eventId(eventId: String) = eventId(JsonField.of(eventId))

        /**
         * Sets [Builder.eventId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

        /** The session whose spending crossed the threshold. */
        fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

        /**
         * Sets [Builder.sessionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

        /** The limit used for this crossing, unaffected by later budget edits. */
        fun spendControl(spendControl: SpendControl) = spendControl(JsonField.of(spendControl))

        /**
         * Sets [Builder.spendControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendControl] with a well-typed [SpendControl] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spendControl(spendControl: JsonField<SpendControl>) = apply {
            this.spendControl = spendControl
        }

        /** The highest newly crossed integer percentage. Additional values may be enabled. */
        fun thresholdPercentage(thresholdPercentage: Long) =
            thresholdPercentage(JsonField.of(thresholdPercentage))

        /**
         * Sets [Builder.thresholdPercentage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.thresholdPercentage] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun thresholdPercentage(thresholdPercentage: JsonField<Long>) = apply {
            this.thresholdPercentage = thresholdPercentage
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent.session.budget_consumed_percentage")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Random alphanumeric padding. Present when stream obfuscation is enabled. */
        fun obfuscation(obfuscation: String) = obfuscation(JsonField.of(obfuscation))

        /**
         * Sets [Builder.obfuscation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.obfuscation] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun obfuscation(obfuscation: JsonField<String>) = apply { this.obfuscation = obfuscation }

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
         * Returns an immutable instance of [AgentSessionBudgetConsumedPercentageEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .eventId()
         * .sessionId()
         * .spendControl()
         * .thresholdPercentage()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AgentSessionBudgetConsumedPercentageEvent =
            AgentSessionBudgetConsumedPercentageEvent(
                checkRequired("eventId", eventId),
                checkRequired("sessionId", sessionId),
                checkRequired("spendControl", spendControl),
                checkRequired("thresholdPercentage", thresholdPercentage),
                type,
                obfuscation,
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
    fun validate(): AgentSessionBudgetConsumedPercentageEvent = apply {
        if (validated) {
            return@apply
        }

        eventIdOrThrow()
        sessionIdOrThrow()
        spendControlOrThrow().validate()
        thresholdPercentageOrThrow()
        typeOrThrow()
        obfuscation()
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
        (if (eventId.asKnown().isPresent) 1 else 0) +
            (if (sessionId.asKnown().isPresent) 1 else 0) +
            (spendControl.asKnown().getOrNull()?.validity() ?: 0) +
            (if (thresholdPercentage.asKnown().isPresent) 1 else 0) +
            type.let {
                if (it == JsonValue.from("agent.session.budget_consumed_percentage")) 1 else 0
            } +
            (if (obfuscation.asKnown().isPresent) 1 else 0)

    /** The limit used for this crossing, unaffected by later budget edits. */
    class SpendControl
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val currency: JsonValue,
        private val limit: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("currency") @ExcludeMissing currency: JsonValue = JsonMissing.of(),
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of(),
        ) : this(currency, limit, mutableMapOf())

        /**
         * The currency of the limit, always USD. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun currency(): java.util.Optional<JsonValue> {
            val raw = currency
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("usd")) ->
                    throw OpenAIInvalidDataException("`currency` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun currencyOrThrow(): JsonValue = currency().orElseGet { currency.getRequired("currency") }

        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<JsonValue> = currency

        /**
         * The positive limit in USD cents at the time of this event. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun limit(): java.util.Optional<Long> = limit.getOptional("limit")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun limitOrThrow(): Long = limit.getRequired("limit")

        /**
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<Long> = limit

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
                "currency" to this.currency,
                "limit" to this.limit,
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
             * Returns a mutable builder for constructing an instance of [SpendControl].
             *
             * The following fields are required:
             * ```java
             * .limit()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SpendControl]. */
        class Builder internal constructor() {

            private var currency: JsonValue = JsonValue.from("usd")
            private var limit: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(spendControl: SpendControl) = apply {
                currency = spendControl.currency
                limit = spendControl.limit
                additionalProperties = spendControl.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("usd")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonValue) = apply { this.currency = currency }

            /** The positive limit in USD cents at the time of this event. */
            fun limit(limit: Long) = limit(JsonField.of(limit))

            /**
             * Sets [Builder.limit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limit] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun limit(limit: JsonField<Long>) = apply { this.limit = limit }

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
             * Returns an immutable instance of [SpendControl].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .limit()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SpendControl =
                SpendControl(
                    currency,
                    checkRequired("limit", limit),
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
        fun validate(): SpendControl = apply {
            if (validated) {
                return@apply
            }

            currencyOrThrow()
            limitOrThrow()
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
            currency.let { if (it == JsonValue.from("usd")) 1 else 0 } +
                (if (limit.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SpendControl &&
                currency == other.currency &&
                limit == other.limit &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(currency, limit, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SpendControl{currency=$currency, limit=$limit, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentSessionBudgetConsumedPercentageEvent &&
            eventId == other.eventId &&
            sessionId == other.sessionId &&
            spendControl == other.spendControl &&
            thresholdPercentage == other.thresholdPercentage &&
            type == other.type &&
            obfuscation == other.obfuscation &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            eventId,
            sessionId,
            spendControl,
            thresholdPercentage,
            type,
            obfuscation,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AgentSessionBudgetConsumedPercentageEvent{eventId=$eventId, sessionId=$sessionId, spendControl=$spendControl, thresholdPercentage=$thresholdPercentage, type=$type, obfuscation=$obfuscation, additionalProperties=$additionalProperties}"
}
