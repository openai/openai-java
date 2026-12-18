// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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
import kotlin.jvm.optionals.getOrNull

class ToolReferenceEntry
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val reference: JsonField<ToolReference>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("reference")
        @ExcludeMissing
        reference: JsonField<ToolReference> = JsonMissing.of()
    ) : this(reference, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun reference(): java.util.Optional<ToolReference> =
        if (reference.asUnknown().isPresent && !reference.isMissing() && !reference.isNull())
            throw OpenAIInvalidDataException("`reference` is invalid, received [REDACTED]")
        else reference.getOptional("reference")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun referenceOrThrow(): ToolReference =
        reference().orElseGet { reference.getRequired("reference") }

    /**
     * Returns the raw JSON value of [reference].
     *
     * Unlike [reference], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reference")
    @ExcludeMissing
    fun _reference(): JsonField<ToolReference> = reference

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
        collectAllProperties(additionalProperties, "reference" to this.reference)

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ToolReferenceEntry].
         *
         * The following fields are required:
         * ```java
         * .reference()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ToolReferenceEntry]. */
    class Builder internal constructor() {

        private var reference: JsonField<ToolReference>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(toolReferenceEntry: ToolReferenceEntry) = apply {
            reference = toolReferenceEntry.reference
            additionalProperties = toolReferenceEntry.additionalProperties.toMutableMap()
        }

        fun reference(reference: ToolReference) = reference(JsonField.of(reference))

        /**
         * Sets [Builder.reference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reference] with a well-typed [ToolReference] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reference(reference: JsonField<ToolReference>) = apply { this.reference = reference }

        /** Alias for calling [reference] with `ToolReference.ofFunction(function)`. */
        fun reference(function: FunctionToolReference) =
            reference(ToolReference.ofFunction(function))

        /**
         * Alias for calling [reference] with the following:
         * ```java
         * FunctionToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun functionReference(name: String) =
            reference(FunctionToolReference.builder().name(name).build())

        /** Alias for calling [reference] with `ToolReference.ofCustom(custom)`. */
        fun reference(custom: CustomToolReference) = reference(ToolReference.ofCustom(custom))

        /**
         * Alias for calling [reference] with the following:
         * ```java
         * CustomToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun customReference(name: String) =
            reference(CustomToolReference.builder().name(name).build())

        /** Alias for calling [reference] with `ToolReference.ofNamespace(namespace)`. */
        fun reference(namespace: NamespaceToolReference) =
            reference(ToolReference.ofNamespace(namespace))

        /**
         * Alias for calling [reference] with the following:
         * ```java
         * NamespaceToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun namespaceReference(name: String) =
            reference(NamespaceToolReference.builder().name(name).build())

        /** Alias for calling [reference] with `ToolReference.ofMcp(mcp)`. */
        fun reference(mcp: McpToolReference) = reference(ToolReference.ofMcp(mcp))

        /**
         * Alias for calling [reference] with the following:
         * ```java
         * McpToolReference.builder()
         *     .serverLabel(serverLabel)
         *     .build()
         * ```
         */
        fun mcpReference(serverLabel: String) =
            reference(McpToolReference.builder().serverLabel(serverLabel).build())

        /** Alias for calling [reference] with `ToolReference.ofHosted(hosted)`. */
        fun reference(hosted: HostedToolReference) = reference(ToolReference.ofHosted(hosted))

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
         * Returns an immutable instance of [ToolReferenceEntry].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .reference()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ToolReferenceEntry =
            ToolReferenceEntry(
                checkRequired("reference", reference),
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
    fun validate(): ToolReferenceEntry = apply {
        if (validated) {
            return@apply
        }

        referenceOrThrow().validate()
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
    @JvmSynthetic internal fun validity(): Int = (reference.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ToolReferenceEntry &&
            reference == other.reference &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(reference, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {

        val referenceDiagnostic = if (reference is JsonValue) "[REDACTED]" else reference.toString()
        val diagnosticProperties =
            additionalProperties.mapValues { (key, value) ->
                if (key == "definition" || key == "reference") JsonValue.from("[REDACTED]")
                else value
            }
        return "ToolReferenceEntry{reference=$referenceDiagnostic, additionalProperties=$diagnosticProperties}"
    }
}
