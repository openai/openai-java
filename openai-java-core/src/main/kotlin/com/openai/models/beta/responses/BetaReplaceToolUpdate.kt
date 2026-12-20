// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class BetaReplaceToolUpdate
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val replace: JsonField<List<BetaToolUpdateEntry>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("replace")
        @ExcludeMissing
        replace: JsonField<List<BetaToolUpdateEntry>> = JsonMissing.of()
    ) : this(replace.map { it.toImmutable() }, mutableMapOf())

    /**
     * Replace the active tools with these entries. An empty array clears all tools. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun replace(): java.util.Optional<List<BetaToolUpdateEntry>> =
        if (replace.asUnknown().isPresent && !replace.isMissing() && !replace.isNull())
            throw OpenAIInvalidDataException("`replace` is invalid, received [REDACTED]")
        else replace.getOptional("replace")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun replaceOrThrow(): List<BetaToolUpdateEntry> =
        replace().orElseGet { replace.getRequired("replace") }

    /**
     * Returns the raw JSON value of [replace].
     *
     * Unlike [replace], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("replace")
    @ExcludeMissing
    fun _replace(): JsonField<List<BetaToolUpdateEntry>> = replace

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
        collectAllProperties(additionalProperties, "replace" to this.replace)

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BetaReplaceToolUpdate].
         *
         * The following fields are required:
         * ```java
         * .replace()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaReplaceToolUpdate]. */
    class Builder internal constructor() {

        private var replace: JsonField<MutableList<BetaToolUpdateEntry>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaReplaceToolUpdate: BetaReplaceToolUpdate) = apply {
            replace = betaReplaceToolUpdate.replace.map { it.toMutableList() }
            additionalProperties = betaReplaceToolUpdate.additionalProperties.toMutableMap()
        }

        /** Replace the active tools with these entries. An empty array clears all tools. */
        fun replace(replace: List<BetaToolUpdateEntry>) = replace(JsonField.of(replace))

        /**
         * Sets [Builder.replace] to an arbitrary JSON value.
         *
         * You should usually call [Builder.replace] with a well-typed `List<BetaToolUpdateEntry>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun replace(replace: JsonField<List<BetaToolUpdateEntry>>) = apply {
            this.replace = replace.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaToolUpdateEntry] to [Builder.replace].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReplace(replace: BetaToolUpdateEntry) = apply {
            this.replace =
                (this.replace ?: JsonField.of(mutableListOf())).also {
                    checkKnown("replace", it).add(replace)
                }
        }

        /** Alias for calling [addReplace] with `BetaToolUpdateEntry.ofDefinition(definition)`. */
        fun addReplace(definition: BetaToolDefinitionEntry) =
            addReplace(BetaToolUpdateEntry.ofDefinition(definition))

        /** Alias for calling [addReplace] with `BetaToolUpdateEntry.ofReference(reference)`. */
        fun addReplace(reference: BetaToolReferenceEntry) =
            addReplace(BetaToolUpdateEntry.ofReference(reference))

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
         * Returns an immutable instance of [BetaReplaceToolUpdate].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .replace()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaReplaceToolUpdate =
            BetaReplaceToolUpdate(
                checkRequired("replace", replace).map { it.toImmutable() },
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
    fun validate(): BetaReplaceToolUpdate = apply {
        if (validated) {
            return@apply
        }

        replaceOrThrow().forEach { item: BetaToolUpdateEntry? ->
            if (item == null) throw OpenAIInvalidDataException("'replace' contains a null element")
            item.validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (replace.asKnown().getOrNull()?.sumOf { item: BetaToolUpdateEntry? ->
            (item?.validity() ?: 0).toInt()
        } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaReplaceToolUpdate &&
            replace == other.replace &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(replace, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {

        val replaceDiagnostic = if (replace is JsonValue) "[REDACTED]" else replace.toString()
        val diagnosticProperties = additionalProperties.mapValues { JsonValue.from("[REDACTED]") }
        return "BetaReplaceToolUpdate{replace=$replaceDiagnostic, additionalProperties=$diagnosticProperties}"
    }
}
