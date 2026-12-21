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

class AgentSessionExpirationParam
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val anchor: JsonValue,
    private val minutes: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("anchor") @ExcludeMissing anchor: JsonValue = JsonMissing.of(),
        @JsonProperty("minutes") @ExcludeMissing minutes: JsonField<Long> = JsonMissing.of(),
    ) : this(anchor, minutes, mutableMapOf())

    /**
     * Session timestamp from which to measure inactivity. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun anchor(): java.util.Optional<JsonValue> {
        val raw = anchor
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("last_active_at")) ->
                throw OpenAIInvalidDataException("`anchor` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun anchorOrThrow(): JsonValue = anchor().orElseGet { anchor.getRequired("anchor") }

    @JsonProperty("anchor") @ExcludeMissing fun _anchor(): JsonField<JsonValue> = anchor

    /**
     * Minutes of inactivity before the session expires. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun minutes(): java.util.Optional<Long> = minutes.getOptional("minutes")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun minutesOrThrow(): Long = minutes.getRequired("minutes")

    /**
     * Returns the raw JSON value of [minutes].
     *
     * Unlike [minutes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("minutes") @ExcludeMissing fun _minutes(): JsonField<Long> = minutes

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
            "anchor" to this.anchor,
            "minutes" to this.minutes,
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
         * Returns a mutable builder for constructing an instance of [AgentSessionExpirationParam].
         *
         * The following fields are required:
         * ```java
         * .minutes()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AgentSessionExpirationParam]. */
    class Builder internal constructor() {

        private var anchor: JsonValue = JsonValue.from("last_active_at")
        private var minutes: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(agentSessionExpirationParam: AgentSessionExpirationParam) = apply {
            anchor = agentSessionExpirationParam.anchor
            minutes = agentSessionExpirationParam.minutes
            additionalProperties = agentSessionExpirationParam.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("last_active_at")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun anchor(anchor: JsonValue) = apply { this.anchor = anchor }

        /** Minutes of inactivity before the session expires. */
        fun minutes(minutes: Long) = minutes(JsonField.of(minutes))

        /**
         * Sets [Builder.minutes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minutes] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun minutes(minutes: JsonField<Long>) = apply { this.minutes = minutes }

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
         * Returns an immutable instance of [AgentSessionExpirationParam].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .minutes()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AgentSessionExpirationParam =
            AgentSessionExpirationParam(
                anchor,
                checkRequired("minutes", minutes),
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
    fun validate(): AgentSessionExpirationParam = apply {
        if (validated) {
            return@apply
        }

        anchorOrThrow()
        minutesOrThrow()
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
        anchor.let { if (it == JsonValue.from("last_active_at")) 1 else 0 } +
            (if (minutes.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentSessionExpirationParam &&
            anchor == other.anchor &&
            minutes == other.minutes &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(anchor, minutes, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AgentSessionExpirationParam{anchor=$anchor, minutes=$minutes, additionalProperties=$additionalProperties}"
}
