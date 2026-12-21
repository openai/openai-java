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
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class BetaToolDefinitionEntry
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val definition: JsonField<BetaToolDefinition>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("definition")
        @ExcludeMissing
        definition: JsonField<BetaToolDefinition> = JsonMissing.of()
    ) : this(definition, mutableMapOf())

    /**
     * A tool that can be used to generate a response. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun definition(): java.util.Optional<BetaToolDefinition> =
        if (definition.asUnknown().isPresent && !definition.isMissing() && !definition.isNull())
            throw OpenAIInvalidDataException("`definition` is invalid, received [REDACTED]")
        else definition.getOptional("definition")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun definitionOrThrow(): BetaToolDefinition =
        definition().orElseGet { definition.getRequired("definition") }

    /**
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definition")
    @ExcludeMissing
    fun _definition(): JsonField<BetaToolDefinition> = definition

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
        collectAllProperties(additionalProperties, "definition" to this.definition)

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BetaToolDefinitionEntry].
         *
         * The following fields are required:
         * ```java
         * .definition()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaToolDefinitionEntry]. */
    class Builder internal constructor() {

        private var definition: JsonField<BetaToolDefinition>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaToolDefinitionEntry: BetaToolDefinitionEntry) = apply {
            definition = betaToolDefinitionEntry.definition
            additionalProperties = betaToolDefinitionEntry.additionalProperties.toMutableMap()
        }

        /** A tool that can be used to generate a response. */
        fun definition(definition: BetaToolDefinition) = definition(JsonField.of(definition))

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [BetaToolDefinition] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definition(definition: JsonField<BetaToolDefinition>) = apply {
            this.definition = definition
        }

        /** Alias for calling [definition] with `BetaToolDefinition.ofFunction(function)`. */
        fun definition(function: BetaToolDefinition.Function) =
            definition(BetaToolDefinition.ofFunction(function))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * BetaToolDefinition.Function.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun functionDefinition(name: String) =
            definition(BetaToolDefinition.Function.builder().name(name).build())

        /** Alias for calling [definition] with `BetaToolDefinition.ofFileSearch(fileSearch)`. */
        fun definition(fileSearch: BetaFileSearchTool) =
            definition(BetaToolDefinition.ofFileSearch(fileSearch))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * BetaFileSearchTool.builder()
         *     .vectorStoreIds(vectorStoreIds)
         *     .build()
         * ```
         */
        fun fileSearchDefinition(vectorStoreIds: List<String>) =
            definition(BetaFileSearchTool.builder().vectorStoreIds(vectorStoreIds).build())

        /** Alias for calling [definition] with `BetaToolDefinition.ofComputer(computer)`. */
        fun definition(computer: BetaComputerTool) =
            definition(BetaToolDefinition.ofComputer(computer))

        /**
         * Alias for calling [definition] with
         * `BetaToolDefinition.ofComputerUsePreview(computerUsePreview)`.
         */
        fun definition(computerUsePreview: BetaComputerUsePreviewTool) =
            definition(BetaToolDefinition.ofComputerUsePreview(computerUsePreview))

        /**
         * Alias for calling [definition] with `BetaToolDefinition.ofWebSearchTool(webSearchTool)`.
         */
        fun definition(webSearchTool: BetaWebSearchTool) =
            definition(BetaToolDefinition.ofWebSearchTool(webSearchTool))

        /** Alias for calling [definition] with `BetaToolDefinition.ofMcp(mcp)`. */
        fun definition(mcp: BetaToolDefinition.Mcp) = definition(BetaToolDefinition.ofMcp(mcp))

        /**
         * Alias for calling [definition] with
         * `BetaToolDefinition.ofCodeInterpreter(codeInterpreter)`.
         */
        fun definition(codeInterpreter: BetaToolDefinition.CodeInterpreter) =
            definition(BetaToolDefinition.ofCodeInterpreter(codeInterpreter))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * BetaToolDefinition.CodeInterpreter.builder()
         *     .container(container)
         *     .build()
         * ```
         */
        fun codeInterpreterDefinition(container: BetaToolDefinition.CodeInterpreter.Container) =
            definition(BetaToolDefinition.CodeInterpreter.builder().container(container).build())

        /**
         * Alias for calling [codeInterpreterDefinition] with
         * `BetaToolDefinition.CodeInterpreter.Container.ofString(string)`.
         */
        fun codeInterpreterDefinition(string: String) =
            codeInterpreterDefinition(BetaToolDefinition.CodeInterpreter.Container.ofString(string))

        /**
         * Alias for calling [codeInterpreterDefinition] with
         * `BetaToolDefinition.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
         */
        fun codeInterpreterDefinition(
            codeInterpreterToolAuto:
                BetaToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto
        ) =
            codeInterpreterDefinition(
                BetaToolDefinition.CodeInterpreter.Container.ofCodeInterpreterToolAuto(
                    codeInterpreterToolAuto
                )
            )

        /** Alias for calling [definition] with `BetaToolDefinition.ofClock(clock)`. */
        fun definition(clock: BetaClockTool) = definition(BetaToolDefinition.ofClock(clock))

        /** Alias for calling [definition] with `BetaToolDefinition.ofProgrammaticToolCalling()`. */
        fun definitionProgrammaticToolCalling() =
            definition(BetaToolDefinition.ofProgrammaticToolCalling())

        /**
         * Alias for calling [definition] with
         * `BetaToolDefinition.ofImageGeneration(imageGeneration)`.
         */
        fun definition(imageGeneration: BetaToolDefinition.ImageGeneration) =
            definition(BetaToolDefinition.ofImageGeneration(imageGeneration))

        /** Alias for calling [definition] with `BetaToolDefinition.ofShell(shell)`. */
        fun definition(shell: BetaFunctionShellTool) = definition(BetaToolDefinition.ofShell(shell))

        /** Alias for calling [definition] with `BetaToolDefinition.ofCustom(custom)`. */
        fun definition(custom: BetaCustomTool) = definition(BetaToolDefinition.ofCustom(custom))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * BetaCustomTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun customDefinition(name: String) = definition(BetaCustomTool.builder().name(name).build())

        /** Alias for calling [definition] with `BetaToolDefinition.ofNamespace(namespace)`. */
        fun definition(namespace: BetaNamespaceTool) =
            definition(BetaToolDefinition.ofNamespace(namespace))

        /** Alias for calling [definition] with `BetaToolDefinition.ofToolSearch(toolSearch)`. */
        fun definition(toolSearch: BetaToolSearchTool) =
            definition(BetaToolDefinition.ofToolSearch(toolSearch))

        /**
         * Alias for calling [definition] with
         * `BetaToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool)`.
         */
        fun definition(webSearchPreviewTool: BetaWebSearchPreviewTool) =
            definition(BetaToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool))

        /** Alias for calling [definition] with `BetaToolDefinition.ofApplyPatch(applyPatch)`. */
        fun definition(applyPatch: BetaApplyPatchTool) =
            definition(BetaToolDefinition.ofApplyPatch(applyPatch))

        /** Alias for calling [definition] with `BetaToolDefinition.ofVideoRead(videoRead)`. */
        fun definition(videoRead: BetaResponseVideoReadTool) =
            definition(BetaToolDefinition.ofVideoRead(videoRead))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * BetaResponseVideoReadTool.builder()
         *     .execution(execution)
         *     .build()
         * ```
         */
        fun videoReadDefinition(execution: BetaResponseVideoReadTool.Execution) =
            definition(BetaResponseVideoReadTool.builder().execution(execution).build())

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
         * Returns an immutable instance of [BetaToolDefinitionEntry].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .definition()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaToolDefinitionEntry =
            BetaToolDefinitionEntry(
                checkRequired("definition", definition),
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
    fun validate(): BetaToolDefinitionEntry = apply {
        if (validated) {
            return@apply
        }

        definitionOrThrow().validate()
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
    @JvmSynthetic internal fun validity(): Int = (definition.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaToolDefinitionEntry &&
            definition == other.definition &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(definition, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {

        val definitionDiagnostic =
            if (definition is JsonValue) "[REDACTED]" else definition.toString()
        val diagnosticProperties =
            additionalProperties.mapValues { (key, value) ->
                if (key == "definition" || key == "reference") JsonValue.from("[REDACTED]")
                else value
            }
        return "BetaToolDefinitionEntry{definition=$definitionDiagnostic, additionalProperties=$diagnosticProperties}"
    }
}
