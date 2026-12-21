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
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaIncrementalToolUpdate
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val add: JsonField<List<BetaToolUpdateEntry>>,
    private val remove: JsonField<List<BetaToolReference>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("add")
        @ExcludeMissing
        add: JsonField<List<BetaToolUpdateEntry>> = JsonMissing.of(),
        @JsonProperty("remove")
        @ExcludeMissing
        remove: JsonField<List<BetaToolReference>> = JsonMissing.of(),
    ) : this(add.map { it.toImmutable() }, remove.map { it.toImmutable() }, mutableMapOf())

    /**
     * Add or update tool definitions, or restore tools by reference. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun add(): java.util.Optional<List<BetaToolUpdateEntry>> =
        if (add.asUnknown().isPresent && !add.isMissing() && !add.isNull())
            throw OpenAIInvalidDataException("`add` is invalid, received [REDACTED]")
        else add.getOptional("add")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun addOrThrow(): List<BetaToolUpdateEntry> = add().orElseGet { add.getRequired("add") }

    /**
     * Disable the tools selected by these references. Returns empty if the JSON property is missing
     * or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun remove(): java.util.Optional<List<BetaToolReference>> =
        if (remove.asUnknown().isPresent && !remove.isMissing() && !remove.isNull())
            throw OpenAIInvalidDataException("`remove` is invalid, received [REDACTED]")
        else remove.getOptional("remove")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun removeOrThrow(): List<BetaToolReference> =
        remove().orElseGet { remove.getRequired("remove") }

    /**
     * Returns the raw JSON value of [add].
     *
     * Unlike [add], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("add") @ExcludeMissing fun _add(): JsonField<List<BetaToolUpdateEntry>> = add

    /**
     * Returns the raw JSON value of [remove].
     *
     * Unlike [remove], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("remove")
    @ExcludeMissing
    fun _remove(): JsonField<List<BetaToolReference>> = remove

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
        collectAllProperties(additionalProperties, "add" to this.add, "remove" to this.remove)

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BetaIncrementalToolUpdate].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaIncrementalToolUpdate]. */
    class Builder internal constructor() {

        private var add: JsonField<MutableList<BetaToolUpdateEntry>>? = null
        private var remove: JsonField<MutableList<BetaToolReference>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaIncrementalToolUpdate: BetaIncrementalToolUpdate) = apply {
            add = betaIncrementalToolUpdate.add.map { it.toMutableList() }
            remove = betaIncrementalToolUpdate.remove.map { it.toMutableList() }
            additionalProperties = betaIncrementalToolUpdate.additionalProperties.toMutableMap()
        }

        /** Add or update tool definitions, or restore tools by reference. */
        fun add(add: List<BetaToolUpdateEntry>) = add(JsonField.of(add))

        /**
         * Sets [Builder.add] to an arbitrary JSON value.
         *
         * You should usually call [Builder.add] with a well-typed `List<BetaToolUpdateEntry>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun add(add: JsonField<List<BetaToolUpdateEntry>>) = apply {
            this.add = add.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaToolUpdateEntry] to [Builder.add].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAdd(add: BetaToolUpdateEntry) = apply {
            this.add =
                (this.add?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("add", it).add(add)
                }
        }

        /** Alias for calling [addAdd] with `BetaToolUpdateEntry.ofDefinition(definition)`. */
        fun addAdd(definition: BetaToolDefinitionEntry) =
            addAdd(BetaToolUpdateEntry.ofDefinition(definition))

        /** Alias for calling [addAdd] with `BetaToolUpdateEntry.ofReference(reference)`. */
        fun addAdd(reference: BetaToolReferenceEntry) =
            addAdd(BetaToolUpdateEntry.ofReference(reference))

        /** Disable the tools selected by these references. */
        fun remove(remove: List<BetaToolReference>) = remove(JsonField.of(remove))

        /**
         * Sets [Builder.remove] to an arbitrary JSON value.
         *
         * You should usually call [Builder.remove] with a well-typed `List<BetaToolReference>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun remove(remove: JsonField<List<BetaToolReference>>) = apply {
            this.remove = remove.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaToolReference] to [Builder.remove].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRemove(remove: BetaToolReference) = apply {
            this.remove =
                (this.remove?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("remove", it).add(remove)
                }
        }

        /** Alias for calling [addRemove] with `BetaToolReference.ofFunction(function)`. */
        fun addRemove(function: BetaFunctionToolReference) =
            addRemove(BetaToolReference.ofFunction(function))

        /**
         * Alias for calling [addRemove] with the following:
         * ```java
         * BetaFunctionToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun addFunctionRemove(name: String) =
            addRemove(BetaFunctionToolReference.builder().name(name).build())

        /** Alias for calling [addRemove] with `BetaToolReference.ofCustom(custom)`. */
        fun addRemove(custom: BetaCustomToolReference) =
            addRemove(BetaToolReference.ofCustom(custom))

        /**
         * Alias for calling [addRemove] with the following:
         * ```java
         * BetaCustomToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun addCustomRemove(name: String) =
            addRemove(BetaCustomToolReference.builder().name(name).build())

        /** Alias for calling [addRemove] with `BetaToolReference.ofNamespace(namespace)`. */
        fun addRemove(namespace: BetaNamespaceToolReference) =
            addRemove(BetaToolReference.ofNamespace(namespace))

        /**
         * Alias for calling [addRemove] with the following:
         * ```java
         * BetaNamespaceToolReference.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun addNamespaceRemove(name: String) =
            addRemove(BetaNamespaceToolReference.builder().name(name).build())

        /** Alias for calling [addRemove] with `BetaToolReference.ofMcp(mcp)`. */
        fun addRemove(mcp: BetaMcpToolReference) = addRemove(BetaToolReference.ofMcp(mcp))

        /**
         * Alias for calling [addRemove] with the following:
         * ```java
         * BetaMcpToolReference.builder()
         *     .serverLabel(serverLabel)
         *     .build()
         * ```
         */
        fun addMcpRemove(serverLabel: String) =
            addRemove(BetaMcpToolReference.builder().serverLabel(serverLabel).build())

        /** Alias for calling [addRemove] with `BetaToolReference.ofHostedTool(hostedTool)`. */
        fun addRemove(hostedTool: BetaHostedToolReference) =
            addRemove(BetaToolReference.ofHostedTool(hostedTool))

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
         * Returns an immutable instance of [BetaIncrementalToolUpdate].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaIncrementalToolUpdate =
            BetaIncrementalToolUpdate(
                (add ?: JsonMissing.of()).map { it.toImmutable() },
                (remove ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BetaIncrementalToolUpdate = apply {
        if (validated) {
            return@apply
        }

        add().ifPresent {
            it.forEachIndexed { index, item: BetaToolUpdateEntry? ->
                if (item == null) throw OpenAIInvalidDataException("'add' contains a null element")
                if (!item.isValid())
                    throw OpenAIInvalidDataException(
                        "'add' contains an invalid element at index $index"
                    )
            }
        }
        remove().ifPresent {
            it.forEachIndexed { index, item: BetaToolReference? ->
                if (item == null)
                    throw OpenAIInvalidDataException("'remove' contains a null element")
                if (!item.isValid())
                    throw OpenAIInvalidDataException(
                        "'remove' contains an invalid element at index $index"
                    )
            }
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
        (add.asKnown().getOrNull()?.sumOf { item: BetaToolUpdateEntry? ->
            (item?.validity() ?: 0).toInt()
        } ?: 0) +
            (remove.asKnown().getOrNull()?.sumOf { item: BetaToolReference? ->
                (item?.validity() ?: 0).toInt()
            } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIncrementalToolUpdate &&
            add == other.add &&
            remove == other.remove &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(add, remove, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {
        val diagnosticProperties = additionalProperties.mapValues { JsonValue.from("[REDACTED]") }
        return "BetaIncrementalToolUpdate{add=[REDACTED], remove=[REDACTED], additionalProperties=$diagnosticProperties}"
    }
}
