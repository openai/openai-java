// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeyexpirypolicy

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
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

class ProjectApiKeyExpiryPolicy
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val effectiveMaxExpirySeconds: JsonField<EffectiveMaxExpirySeconds>,
    private val maxExpirySeconds: JsonField<Long>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("effective_max_expiry_seconds")
        @ExcludeMissing
        effectiveMaxExpirySeconds: JsonField<EffectiveMaxExpirySeconds> = JsonMissing.of(),
        @JsonProperty("max_expiry_seconds")
        @ExcludeMissing
        maxExpirySeconds: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(effectiveMaxExpirySeconds, maxExpirySeconds, object_, mutableMapOf())

    /**
     * The shortest configured limit and its source. Null when expiration is optional. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun effectiveMaxExpirySeconds(): java.util.Optional<EffectiveMaxExpirySeconds> =
        effectiveMaxExpirySeconds.getOptional("effective_max_expiry_seconds")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun effectiveMaxExpirySecondsOrThrow(): EffectiveMaxExpirySeconds =
        effectiveMaxExpirySeconds.getRequired("effective_max_expiry_seconds")

    /**
     * The project's saved limit in seconds, even if the organization sets a shorter limit. This
     * value is null if the project has no limit or expiry policies are disabled. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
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
            !(raw == JsonValue.from("project.api_key_expiry_policy")) ->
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
     * Returns the raw JSON value of [effectiveMaxExpirySeconds].
     *
     * Unlike [effectiveMaxExpirySeconds], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("effective_max_expiry_seconds")
    @ExcludeMissing
    fun _effectiveMaxExpirySeconds(): JsonField<EffectiveMaxExpirySeconds> =
        effectiveMaxExpirySeconds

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
            "effective_max_expiry_seconds" to this.effectiveMaxExpirySeconds,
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
         * Returns a mutable builder for constructing an instance of [ProjectApiKeyExpiryPolicy].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ProjectApiKeyExpiryPolicy]. */
    class Builder internal constructor() {

        private var effectiveMaxExpirySeconds: JsonField<EffectiveMaxExpirySeconds>? = JsonNull.of()
        private var maxExpirySeconds: JsonField<Long>? = JsonNull.of()
        private var object_: JsonValue = JsonValue.from("project.api_key_expiry_policy")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(projectApiKeyExpiryPolicy: ProjectApiKeyExpiryPolicy) = apply {
            effectiveMaxExpirySeconds = projectApiKeyExpiryPolicy.effectiveMaxExpirySeconds
            maxExpirySeconds = projectApiKeyExpiryPolicy.maxExpirySeconds
            object_ = projectApiKeyExpiryPolicy.object_
            additionalProperties = projectApiKeyExpiryPolicy.additionalProperties.toMutableMap()
        }

        /** The shortest configured limit and its source. Null when expiration is optional. */
        fun effectiveMaxExpirySeconds(effectiveMaxExpirySeconds: EffectiveMaxExpirySeconds?) =
            effectiveMaxExpirySeconds(JsonField.ofNullable(effectiveMaxExpirySeconds))

        /**
         * Alias for calling [Builder.effectiveMaxExpirySeconds] with
         * `effectiveMaxExpirySeconds.orElse(null)`.
         */
        fun effectiveMaxExpirySeconds(
            effectiveMaxExpirySeconds: Optional<EffectiveMaxExpirySeconds>
        ) = effectiveMaxExpirySeconds(effectiveMaxExpirySeconds.getOrNull())

        /**
         * Sets [Builder.effectiveMaxExpirySeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.effectiveMaxExpirySeconds] with a well-typed
         * [EffectiveMaxExpirySeconds] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun effectiveMaxExpirySeconds(
            effectiveMaxExpirySeconds: JsonField<EffectiveMaxExpirySeconds>
        ) = apply { this.effectiveMaxExpirySeconds = effectiveMaxExpirySeconds }

        /**
         * The project's saved limit in seconds, even if the organization sets a shorter limit. This
         * value is null if the project has no limit or expiry policies are disabled.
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
         * JsonValue.from("project.api_key_expiry_policy")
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
         * Returns an immutable instance of [ProjectApiKeyExpiryPolicy].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ProjectApiKeyExpiryPolicy =
            ProjectApiKeyExpiryPolicy(
                checkRequired("effectiveMaxExpirySeconds", effectiveMaxExpirySeconds),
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
    fun validate(): ProjectApiKeyExpiryPolicy = apply {
        if (validated) {
            return@apply
        }

        effectiveMaxExpirySeconds().ifPresent { it.validate() }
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
        (effectiveMaxExpirySeconds.asKnown().getOrNull()?.validity() ?: 0) +
            (if (maxExpirySeconds.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("project.api_key_expiry_policy")) 1 else 0 }

    /** The shortest configured limit and its source. Null when expiration is optional. */
    class EffectiveMaxExpirySeconds
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val source: JsonField<Source>,
        private val value: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("source") @ExcludeMissing source: JsonField<Source> = JsonMissing.of(),
            @JsonProperty("value") @ExcludeMissing value: JsonField<Long> = JsonMissing.of(),
        ) : this(source, value, mutableMapOf())

        /**
         * The scope that sets the effective limit. If the limits are equal, the source is
         * `project`. The schema requires this property. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun source(): java.util.Optional<Source> = source.getOptional("source")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sourceOrThrow(): Source = source.getRequired("source")

        /**
         * A key must expire within this many seconds of creation or its latest expiration update.
         * Changing the limit leaves existing expiration dates unchanged. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun value(): java.util.Optional<Long> = value.getOptional("value")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun valueOrThrow(): Long = value.getRequired("value")

        /**
         * Returns the raw JSON value of [source].
         *
         * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<Source> = source

        /**
         * Returns the raw JSON value of [value].
         *
         * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Long> = value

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
                "source" to this.source,
                "value" to this.value,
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
             * [EffectiveMaxExpirySeconds].
             *
             * The following fields are required:
             * ```java
             * .source()
             * .value()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [EffectiveMaxExpirySeconds]. */
        class Builder internal constructor() {

            private var source: JsonField<Source>? = null
            private var value: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(effectiveMaxExpirySeconds: EffectiveMaxExpirySeconds) = apply {
                source = effectiveMaxExpirySeconds.source
                value = effectiveMaxExpirySeconds.value
                additionalProperties = effectiveMaxExpirySeconds.additionalProperties.toMutableMap()
            }

            /**
             * The scope that sets the effective limit. If the limits are equal, the source is
             * `project`.
             */
            fun source(source: Source) = source(JsonField.of(source))

            /**
             * Sets [Builder.source] to an arbitrary JSON value.
             *
             * You should usually call [Builder.source] with a well-typed [Source] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun source(source: JsonField<Source>) = apply { this.source = source }

            /**
             * A key must expire within this many seconds of creation or its latest expiration
             * update. Changing the limit leaves existing expiration dates unchanged.
             */
            fun value(value: Long) = value(JsonField.of(value))

            /**
             * Sets [Builder.value] to an arbitrary JSON value.
             *
             * You should usually call [Builder.value] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun value(value: JsonField<Long>) = apply { this.value = value }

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
             * Returns an immutable instance of [EffectiveMaxExpirySeconds].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .source()
             * .value()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): EffectiveMaxExpirySeconds =
                EffectiveMaxExpirySeconds(
                    checkRequired("source", source),
                    checkRequired("value", value),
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
        fun validate(): EffectiveMaxExpirySeconds = apply {
            if (validated) {
                return@apply
            }

            sourceOrThrow().validate()
            valueOrThrow()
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
            (source.asKnown().getOrNull()?.validity() ?: 0) +
                (if (value.asKnown().isPresent) 1 else 0)

        /**
         * The scope that sets the effective limit. If the limits are equal, the source is
         * `project`.
         */
        class Source @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ORGANIZATION = of("organization")

                @JvmField val PROJECT = of("project")

                @JvmStatic fun of(value: String) = Source(JsonField.of(value))
            }

            /** An enum containing [Source]'s known values. */
            enum class Known {
                ORGANIZATION,
                PROJECT,
            }

            /**
             * An enum containing [Source]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Source] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ORGANIZATION,
                PROJECT,
                /**
                 * An enum member indicating that [Source] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ORGANIZATION -> Value.ORGANIZATION
                    PROJECT -> Value.PROJECT
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ORGANIZATION -> Known.ORGANIZATION
                    PROJECT -> Known.PROJECT
                    else -> throw OpenAIInvalidDataException("Unknown Source: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    OpenAIInvalidDataException("Value is not a String")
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
            fun validate(): Source = apply {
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

                return other is Source && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is EffectiveMaxExpirySeconds &&
                source == other.source &&
                value == other.value &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(source, value, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "EffectiveMaxExpirySeconds{source=$source, value=$value, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ProjectApiKeyExpiryPolicy &&
            effectiveMaxExpirySeconds == other.effectiveMaxExpirySeconds &&
            maxExpirySeconds == other.maxExpirySeconds &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(effectiveMaxExpirySeconds, maxExpirySeconds, object_, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ProjectApiKeyExpiryPolicy{effectiveMaxExpirySeconds=$effectiveMaxExpirySeconds, maxExpirySeconds=$maxExpirySeconds, object_=$object_, additionalProperties=$additionalProperties}"
}
