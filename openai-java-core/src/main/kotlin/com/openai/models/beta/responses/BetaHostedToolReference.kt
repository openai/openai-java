// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class BetaHostedToolReference
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of()
    ) : this(type, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<Type> = type.getOptional("type")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): Type = type.getRequired("type")

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
        collectAllProperties(additionalProperties, "type" to this.type)

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BetaHostedToolReference].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaHostedToolReference]. */
    class Builder internal constructor() {

        private var type: JsonField<Type>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaHostedToolReference: BetaHostedToolReference) = apply {
            type = betaHostedToolReference.type
            additionalProperties = betaHostedToolReference.additionalProperties.toMutableMap()
        }

        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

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
         * Returns an immutable instance of [BetaHostedToolReference].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaHostedToolReference =
            BetaHostedToolReference(
                checkRequired("type", type),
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
    fun validate(): BetaHostedToolReference = apply {
        if (validated) {
            return@apply
        }

        typeOrThrow().validate()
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
    @JvmSynthetic internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0)

    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val CODE_INTERPRETER = of("code_interpreter")

            @JvmField val PROGRAMMATIC_TOOL_CALLING = of("programmatic_tool_calling")

            @JvmField val CLOCK = of("clock")

            @JvmField val TOOL_SEARCH = of("tool_search")

            @JvmField val FILE_SEARCH = of("file_search")

            @JvmField val WEB_SEARCH = of("web_search")

            @JvmField val WEB_SEARCH_PREVIEW = of("web_search_preview")

            @JvmField val WEB_SEARCH_PREVIEW_2025_03_11 = of("web_search_preview_2025_03_11")

            @JvmField val WEB_SEARCH_2025_08_26 = of("web_search_2025_08_26")

            @JvmField val IMAGE_GENERATION = of("image_generation")

            @JvmField val COMPUTER = of("computer")

            @JvmField val COMPUTER_USE_PREVIEW = of("computer_use_preview")

            @JvmField val SHELL = of("shell")

            @JvmField val APPLY_PATCH = of("apply_patch")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            CODE_INTERPRETER,
            PROGRAMMATIC_TOOL_CALLING,
            CLOCK,
            TOOL_SEARCH,
            FILE_SEARCH,
            WEB_SEARCH,
            WEB_SEARCH_PREVIEW,
            WEB_SEARCH_PREVIEW_2025_03_11,
            WEB_SEARCH_2025_08_26,
            IMAGE_GENERATION,
            COMPUTER,
            COMPUTER_USE_PREVIEW,
            SHELL,
            APPLY_PATCH,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CODE_INTERPRETER,
            PROGRAMMATIC_TOOL_CALLING,
            CLOCK,
            TOOL_SEARCH,
            FILE_SEARCH,
            WEB_SEARCH,
            WEB_SEARCH_PREVIEW,
            WEB_SEARCH_PREVIEW_2025_03_11,
            WEB_SEARCH_2025_08_26,
            IMAGE_GENERATION,
            COMPUTER,
            COMPUTER_USE_PREVIEW,
            SHELL,
            APPLY_PATCH,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                CODE_INTERPRETER -> Value.CODE_INTERPRETER
                PROGRAMMATIC_TOOL_CALLING -> Value.PROGRAMMATIC_TOOL_CALLING
                CLOCK -> Value.CLOCK
                TOOL_SEARCH -> Value.TOOL_SEARCH
                FILE_SEARCH -> Value.FILE_SEARCH
                WEB_SEARCH -> Value.WEB_SEARCH
                WEB_SEARCH_PREVIEW -> Value.WEB_SEARCH_PREVIEW
                WEB_SEARCH_PREVIEW_2025_03_11 -> Value.WEB_SEARCH_PREVIEW_2025_03_11
                WEB_SEARCH_2025_08_26 -> Value.WEB_SEARCH_2025_08_26
                IMAGE_GENERATION -> Value.IMAGE_GENERATION
                COMPUTER -> Value.COMPUTER
                COMPUTER_USE_PREVIEW -> Value.COMPUTER_USE_PREVIEW
                SHELL -> Value.SHELL
                APPLY_PATCH -> Value.APPLY_PATCH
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
                CODE_INTERPRETER -> Known.CODE_INTERPRETER
                PROGRAMMATIC_TOOL_CALLING -> Known.PROGRAMMATIC_TOOL_CALLING
                CLOCK -> Known.CLOCK
                TOOL_SEARCH -> Known.TOOL_SEARCH
                FILE_SEARCH -> Known.FILE_SEARCH
                WEB_SEARCH -> Known.WEB_SEARCH
                WEB_SEARCH_PREVIEW -> Known.WEB_SEARCH_PREVIEW
                WEB_SEARCH_PREVIEW_2025_03_11 -> Known.WEB_SEARCH_PREVIEW_2025_03_11
                WEB_SEARCH_2025_08_26 -> Known.WEB_SEARCH_2025_08_26
                IMAGE_GENERATION -> Known.IMAGE_GENERATION
                COMPUTER -> Known.COMPUTER
                COMPUTER_USE_PREVIEW -> Known.COMPUTER_USE_PREVIEW
                SHELL -> Known.SHELL
                APPLY_PATCH -> Known.APPLY_PATCH
                else -> throw OpenAIInvalidDataException("Unknown Type: $value")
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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaHostedToolReference &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {
        val diagnosticProperties = additionalProperties.mapValues { JsonValue.from("[REDACTED]") }
        return "BetaHostedToolReference{type=$type, additionalProperties=$diagnosticProperties}"
    }
}
