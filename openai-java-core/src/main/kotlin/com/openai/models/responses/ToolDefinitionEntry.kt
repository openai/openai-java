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

class ToolDefinitionEntry
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val definition: JsonField<ToolDefinition>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("definition")
        @ExcludeMissing
        definition: JsonField<ToolDefinition> = JsonMissing.of()
    ) : this(definition, mutableMapOf())

    /**
     * A tool that can be used to generate a response. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun definition(): java.util.Optional<ToolDefinition> =
        if (definition.asUnknown().isPresent && !definition.isMissing() && !definition.isNull())
            throw OpenAIInvalidDataException("`definition` is invalid, received [REDACTED]")
        else definition.getOptional("definition")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun definitionOrThrow(): ToolDefinition =
        definition().orElseGet { definition.getRequired("definition") }

    /**
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definition")
    @ExcludeMissing
    fun _definition(): JsonField<ToolDefinition> = definition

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
         * Returns a mutable builder for constructing an instance of [ToolDefinitionEntry].
         *
         * The following fields are required:
         * ```java
         * .definition()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ToolDefinitionEntry]. */
    class Builder internal constructor() {

        private var definition: JsonField<ToolDefinition>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(toolDefinitionEntry: ToolDefinitionEntry) = apply {
            definition = toolDefinitionEntry.definition
            additionalProperties = toolDefinitionEntry.additionalProperties.toMutableMap()
        }

        /** A tool that can be used to generate a response. */
        fun definition(definition: ToolDefinition) = definition(JsonField.of(definition))

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [ToolDefinition] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definition(definition: JsonField<ToolDefinition>) = apply {
            this.definition = definition
        }

        /** Alias for calling [definition] with `ToolDefinition.ofFunction(function)`. */
        fun definition(function: ToolDefinition.Function) =
            definition(ToolDefinition.ofFunction(function))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * ToolDefinition.Function.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun functionDefinition(name: String) =
            definition(ToolDefinition.Function.builder().name(name).build())

        /** Alias for calling [definition] with `ToolDefinition.ofFileSearch(fileSearch)`. */
        fun definition(fileSearch: FileSearchTool) =
            definition(ToolDefinition.ofFileSearch(fileSearch))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * FileSearchTool.builder()
         *     .vectorStoreIds(vectorStoreIds)
         *     .build()
         * ```
         */
        fun fileSearchDefinition(vectorStoreIds: List<String>) =
            definition(FileSearchTool.builder().vectorStoreIds(vectorStoreIds).build())

        /** Alias for calling [definition] with `ToolDefinition.ofComputer(computer)`. */
        fun definition(computer: ComputerTool) = definition(ToolDefinition.ofComputer(computer))

        /**
         * Alias for calling [definition] with
         * `ToolDefinition.ofComputerUsePreview(computerUsePreview)`.
         */
        fun definition(computerUsePreview: ComputerUsePreviewTool) =
            definition(ToolDefinition.ofComputerUsePreview(computerUsePreview))

        /** Alias for calling [definition] with `ToolDefinition.ofWebSearchTool(webSearchTool)`. */
        fun definition(webSearchTool: WebSearchTool) =
            definition(ToolDefinition.ofWebSearchTool(webSearchTool))

        /** Alias for calling [definition] with `ToolDefinition.ofMcp(mcp)`. */
        fun definition(mcp: ToolDefinition.Mcp) = definition(ToolDefinition.ofMcp(mcp))

        /**
         * Alias for calling [definition] with `ToolDefinition.ofCodeInterpreter(codeInterpreter)`.
         */
        fun definition(codeInterpreter: ToolDefinition.CodeInterpreter) =
            definition(ToolDefinition.ofCodeInterpreter(codeInterpreter))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * ToolDefinition.CodeInterpreter.builder()
         *     .container(container)
         *     .build()
         * ```
         */
        fun codeInterpreterDefinition(container: ToolDefinition.CodeInterpreter.Container) =
            definition(ToolDefinition.CodeInterpreter.builder().container(container).build())

        /**
         * Alias for calling [codeInterpreterDefinition] with
         * `ToolDefinition.CodeInterpreter.Container.ofString(string)`.
         */
        fun codeInterpreterDefinition(string: String) =
            codeInterpreterDefinition(ToolDefinition.CodeInterpreter.Container.ofString(string))

        /**
         * Alias for calling [codeInterpreterDefinition] with
         * `ToolDefinition.CodeInterpreter.Container.ofCodeInterpreterToolAuto(codeInterpreterToolAuto)`.
         */
        fun codeInterpreterDefinition(
            codeInterpreterToolAuto:
                ToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto
        ) =
            codeInterpreterDefinition(
                ToolDefinition.CodeInterpreter.Container.ofCodeInterpreterToolAuto(
                    codeInterpreterToolAuto
                )
            )

        /** Alias for calling [definition] with `ToolDefinition.ofClock(clock)`. */
        fun definition(clock: ClockTool) = definition(ToolDefinition.ofClock(clock))

        /** Alias for calling [definition] with `ToolDefinition.ofProgrammaticToolCalling()`. */
        fun definitionProgrammaticToolCalling() =
            definition(ToolDefinition.ofProgrammaticToolCalling())

        /**
         * Alias for calling [definition] with `ToolDefinition.ofImageGeneration(imageGeneration)`.
         */
        fun definition(imageGeneration: ToolDefinition.ImageGeneration) =
            definition(ToolDefinition.ofImageGeneration(imageGeneration))

        /** Alias for calling [definition] with `ToolDefinition.ofShell(shell)`. */
        fun definition(shell: FunctionShellTool) = definition(ToolDefinition.ofShell(shell))

        /** Alias for calling [definition] with `ToolDefinition.ofCustom(custom)`. */
        fun definition(custom: CustomTool) = definition(ToolDefinition.ofCustom(custom))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * CustomTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun customDefinition(name: String) = definition(CustomTool.builder().name(name).build())

        /** Alias for calling [definition] with `ToolDefinition.ofNamespace(namespace)`. */
        fun definition(namespace: NamespaceTool) = definition(ToolDefinition.ofNamespace(namespace))

        /** Alias for calling [definition] with `ToolDefinition.ofToolSearch(toolSearch)`. */
        fun definition(toolSearch: ToolSearchTool) =
            definition(ToolDefinition.ofToolSearch(toolSearch))

        /**
         * Alias for calling [definition] with
         * `ToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool)`.
         */
        fun definition(webSearchPreviewTool: WebSearchPreviewTool) =
            definition(ToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool))

        /** Alias for calling [definition] with `ToolDefinition.ofApplyPatch(applyPatch)`. */
        fun definition(applyPatch: ApplyPatchTool) =
            definition(ToolDefinition.ofApplyPatch(applyPatch))

        /** Alias for calling [definition] with `ToolDefinition.ofVideoRead(videoRead)`. */
        fun definition(videoRead: ResponseVideoReadTool) =
            definition(ToolDefinition.ofVideoRead(videoRead))

        /**
         * Alias for calling [definition] with the following:
         * ```java
         * ResponseVideoReadTool.builder()
         *     .execution(execution)
         *     .build()
         * ```
         */
        fun videoReadDefinition(execution: ResponseVideoReadTool.Execution) =
            definition(ResponseVideoReadTool.builder().execution(execution).build())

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
         * Returns an immutable instance of [ToolDefinitionEntry].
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
        fun build(): ToolDefinitionEntry =
            ToolDefinitionEntry(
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
    fun validate(): ToolDefinitionEntry = apply {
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

        return other is ToolDefinitionEntry &&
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
        return "ToolDefinitionEntry{definition=$definitionDiagnostic, additionalProperties=$diagnosticProperties}"
    }
}
