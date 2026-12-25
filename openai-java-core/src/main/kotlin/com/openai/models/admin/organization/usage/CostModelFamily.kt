// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.usage

import com.fasterxml.jackson.annotation.JsonCreator
import com.openai.core.Enum
import com.openai.core.JsonField
import com.openai.errors.OpenAIInvalidDataException

class CostModelFamily @JsonCreator private constructor(private val value: JsonField<String>) :
    Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val GPT_5_5 = of("gpt-5.5")

        @JvmField val GPT_5_4 = of("gpt-5.4")

        @JvmField val GPT_5_2 = of("gpt-5.2")

        @JvmField val GPT_5_1 = of("gpt-5.1")

        @JvmField val GPT_5 = of("gpt-5")

        @JvmField val GPT_4_1 = of("gpt-4.1")

        @JvmField val GPT_4O = of("gpt-4o")

        @JvmField val O3 = of("o3")

        @JvmField val O4_MINI = of("o4-mini")

        @JvmStatic fun of(value: String) = CostModelFamily(JsonField.of(value))
    }

    /** An enum containing [CostModelFamily]'s known values. */
    enum class Known {
        GPT_5_5,
        GPT_5_4,
        GPT_5_2,
        GPT_5_1,
        GPT_5,
        GPT_4_1,
        GPT_4O,
        O3,
        O4_MINI,
    }

    /**
     * An enum containing [CostModelFamily]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [CostModelFamily] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        GPT_5_5,
        GPT_5_4,
        GPT_5_2,
        GPT_5_1,
        GPT_5,
        GPT_4_1,
        GPT_4O,
        O3,
        O4_MINI,
        /**
         * An enum member indicating that [CostModelFamily] was instantiated with an unknown value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            GPT_5_5 -> Value.GPT_5_5
            GPT_5_4 -> Value.GPT_5_4
            GPT_5_2 -> Value.GPT_5_2
            GPT_5_1 -> Value.GPT_5_1
            GPT_5 -> Value.GPT_5
            GPT_4_1 -> Value.GPT_4_1
            GPT_4O -> Value.GPT_4O
            O3 -> Value.O3
            O4_MINI -> Value.O4_MINI
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws OpenAIInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            GPT_5_5 -> Known.GPT_5_5
            GPT_5_4 -> Known.GPT_5_4
            GPT_5_2 -> Known.GPT_5_2
            GPT_5_1 -> Known.GPT_5_1
            GPT_5 -> Known.GPT_5
            GPT_4_1 -> Known.GPT_4_1
            GPT_4O -> Known.GPT_4O
            O3 -> Known.O3
            O4_MINI -> Known.O4_MINI
            else -> throw OpenAIInvalidDataException("Unknown CostModelFamily: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws OpenAIInvalidDataException if this class instance's value does not have the expected
     *   primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): CostModelFamily = apply {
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CostModelFamily && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
