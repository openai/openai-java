// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeyexpirypolicy

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class OrganizationApiKeyExpiryPolicy
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val maxExpirySeconds: JsonField<Long>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("max_expiry_seconds")
        @ExcludeMissing
        maxExpirySeconds: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(maxExpirySeconds, object_, mutableMapOf())

    /**
     * When you create a key or update its expiration, the key must expire within this many seconds.
     * If null, this policy does not require expiration. Changing the limit does not change existing
     * expiration dates. The schema requires this property. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun maxExpirySeconds(): java.util.Optional<Long> =
        maxExpirySeconds.getOptional("max_expiry_seconds")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun maxExpirySecondsOrThrow(): Long = maxExpirySeconds.getRequired("max_expiry_seconds")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("organization.api_key_expiry_policy")) ->
                throw OpenAIInvalidDataException("`object` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

    /**
     * Returns the raw JSON value of [maxExpirySeconds].
     *
     * Unlike [maxExpirySeconds], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("max_expiry_seconds")
    @ExcludeMissing
    fun _maxExpirySeconds(): JsonField<Long> = maxExpirySeconds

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
            "max_expiry_seconds" to this.maxExpirySeconds,
            "object" to this.object_,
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
         * [OrganizationApiKeyExpiryPolicy].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OrganizationApiKeyExpiryPolicy]. */
    class Builder internal constructor() {

        private var maxExpirySeconds: JsonField<Long>? = JsonNull.of()
        private var object_: JsonValue = JsonValue.from("organization.api_key_expiry_policy")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(organizationApiKeyExpiryPolicy: OrganizationApiKeyExpiryPolicy) = apply {
            maxExpirySeconds = organizationApiKeyExpiryPolicy.maxExpirySeconds
            object_ = organizationApiKeyExpiryPolicy.object_
            additionalProperties =
                organizationApiKeyExpiryPolicy.additionalProperties.toMutableMap()
        }

        /**
         * When you create a key or update its expiration, the key must expire within this many
         * seconds. If null, this policy does not require expiration. Changing the limit does not
         * change existing expiration dates.
         */
        fun maxExpirySeconds(maxExpirySeconds: Long?) =
            maxExpirySeconds(JsonField.ofNullable(maxExpirySeconds))

        /**
         * Alias for [Builder.maxExpirySeconds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxExpirySeconds(maxExpirySeconds: Long) = maxExpirySeconds(maxExpirySeconds as Long?)

        /** Alias for calling [Builder.maxExpirySeconds] with `maxExpirySeconds.orElse(null)`. */
        fun maxExpirySeconds(maxExpirySeconds: Optional<Long>) =
            maxExpirySeconds(maxExpirySeconds.getOrNull())

        /**
         * Sets [Builder.maxExpirySeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxExpirySeconds] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxExpirySeconds(maxExpirySeconds: JsonField<Long>) = apply {
            this.maxExpirySeconds = maxExpirySeconds
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("organization.api_key_expiry_policy")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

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
         * Returns an immutable instance of [OrganizationApiKeyExpiryPolicy].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): OrganizationApiKeyExpiryPolicy =
            OrganizationApiKeyExpiryPolicy(
                checkRequired("maxExpirySeconds", maxExpirySeconds),
                object_,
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
    fun validate(): OrganizationApiKeyExpiryPolicy = apply {
        if (validated) {
            return@apply
        }

        maxExpirySeconds()
        object_OrThrow()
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
        (if (maxExpirySeconds.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("organization.api_key_expiry_policy")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OrganizationApiKeyExpiryPolicy &&
            maxExpirySeconds == other.maxExpirySeconds &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(maxExpirySeconds, object_, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "OrganizationApiKeyExpiryPolicy{maxExpirySeconds=$maxExpirySeconds, object_=$object_, additionalProperties=$additionalProperties}"
}
