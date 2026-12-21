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

/** Emitted when a new output item is added. */
class ResponseOutputItemAddedEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val item: JsonField<ResponseOutputItem>,
    private val outputIndex: JsonField<Long>,
    private val sequenceNumber: JsonField<Long>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("item")
        @ExcludeMissing
        item: JsonField<ResponseOutputItem> = JsonMissing.of(),
        @JsonProperty("output_index")
        @ExcludeMissing
        outputIndex: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("sequence_number")
        @ExcludeMissing
        sequenceNumber: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(item, outputIndex, sequenceNumber, type, mutableMapOf())

    /**
     * The output item that was added. For reasoning items, `encrypted_content` may be incomplete
     * while the item is in progress. Use the reasoning item from the corresponding
     * `response.output_item.done` event when passing it as input to a subsequent request. The
     * schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun item(): java.util.Optional<ResponseOutputItem> = item.getOptional("item")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun itemOrThrow(): ResponseOutputItem = item.getRequired("item")

    /**
     * The index of the output item that was added. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun outputIndex(): java.util.Optional<Long> = outputIndex.getOptional("output_index")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun outputIndexOrThrow(): Long = outputIndex.getRequired("output_index")

    /**
     * The sequence number of this event. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun sequenceNumber(): java.util.Optional<Long> = sequenceNumber.getOptional("sequence_number")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun sequenceNumberOrThrow(): Long = sequenceNumber.getRequired("sequence_number")

    /**
     * The type of the event. Always `response.output_item.added`. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("response.output_item.added")) ->
                throw OpenAIInvalidDataException("`type` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

    /**
     * Returns the raw JSON value of [item].
     *
     * Unlike [item], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("item") @ExcludeMissing fun _item(): JsonField<ResponseOutputItem> = item

    /**
     * Returns the raw JSON value of [outputIndex].
     *
     * Unlike [outputIndex], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("output_index") @ExcludeMissing fun _outputIndex(): JsonField<Long> = outputIndex

    /**
     * Returns the raw JSON value of [sequenceNumber].
     *
     * Unlike [sequenceNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sequence_number")
    @ExcludeMissing
    fun _sequenceNumber(): JsonField<Long> = sequenceNumber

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
            "item" to this.item,
            "output_index" to this.outputIndex,
            "sequence_number" to this.sequenceNumber,
            "type" to this.type,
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
         * Returns a mutable builder for constructing an instance of [ResponseOutputItemAddedEvent].
         *
         * The following fields are required:
         * ```java
         * .item()
         * .outputIndex()
         * .sequenceNumber()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResponseOutputItemAddedEvent]. */
    class Builder internal constructor() {

        private var item: JsonField<ResponseOutputItem>? = null
        private var outputIndex: JsonField<Long>? = null
        private var sequenceNumber: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("response.output_item.added")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(responseOutputItemAddedEvent: ResponseOutputItemAddedEvent) = apply {
            item = responseOutputItemAddedEvent.item
            outputIndex = responseOutputItemAddedEvent.outputIndex
            sequenceNumber = responseOutputItemAddedEvent.sequenceNumber
            type = responseOutputItemAddedEvent.type
            additionalProperties = responseOutputItemAddedEvent.additionalProperties.toMutableMap()
        }

        /**
         * The output item that was added. For reasoning items, `encrypted_content` may be
         * incomplete while the item is in progress. Use the reasoning item from the corresponding
         * `response.output_item.done` event when passing it as input to a subsequent request.
         */
        fun item(item: ResponseOutputItem) = item(JsonField.of(item))

        /**
         * Sets [Builder.item] to an arbitrary JSON value.
         *
         * You should usually call [Builder.item] with a well-typed [ResponseOutputItem] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun item(item: JsonField<ResponseOutputItem>) = apply { this.item = item }

        /** Alias for calling [item] with `ResponseOutputItem.ofMessage(message)`. */
        fun item(message: ResponseOutputMessage) = item(ResponseOutputItem.ofMessage(message))

        /** Alias for calling [item] with `ResponseOutputItem.ofFileSearchCall(fileSearchCall)`. */
        fun item(fileSearchCall: ResponseFileSearchToolCall) =
            item(ResponseOutputItem.ofFileSearchCall(fileSearchCall))

        /** Alias for calling [item] with `ResponseOutputItem.ofFunctionCall(functionCall)`. */
        fun item(functionCall: ResponseFunctionToolCall) =
            item(ResponseOutputItem.ofFunctionCall(functionCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofFunctionCallOutput(functionCallOutput)`.
         */
        fun item(functionCallOutput: ResponseFunctionToolCallOutputItem) =
            item(ResponseOutputItem.ofFunctionCallOutput(functionCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofWebSearchCall(webSearchCall)`. */
        fun item(webSearchCall: ResponseFunctionWebSearch) =
            item(ResponseOutputItem.ofWebSearchCall(webSearchCall))

        /** Alias for calling [item] with `ResponseOutputItem.ofComputerCall(computerCall)`. */
        fun item(computerCall: ResponseComputerToolCall) =
            item(ResponseOutputItem.ofComputerCall(computerCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofComputerCallOutput(computerCallOutput)`.
         */
        fun item(computerCallOutput: ResponseComputerToolCallOutputItem) =
            item(ResponseOutputItem.ofComputerCallOutput(computerCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofReasoning(reasoning)`. */
        fun item(reasoning: ResponseReasoningItem) = item(ResponseOutputItem.ofReasoning(reasoning))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofReasoningDeadline(reasoningDeadline)`.
         */
        fun item(reasoningDeadline: ResponseReasoningDeadline) =
            item(ResponseOutputItem.ofReasoningDeadline(reasoningDeadline))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofCurrentTimeReminder(currentTimeReminder)`.
         */
        fun item(currentTimeReminder: ResponseCurrentTimeReminder) =
            item(ResponseOutputItem.ofCurrentTimeReminder(currentTimeReminder))

        /** Alias for calling [item] with `ResponseOutputItem.ofClockCall(clockCall)`. */
        fun item(clockCall: ResponseClockCall) = item(ResponseOutputItem.ofClockCall(clockCall))

        /**
         * Alias for calling [item] with `ResponseOutputItem.ofClockCallOutput(clockCallOutput)`.
         */
        fun item(clockCallOutput: ResponseClockCallOutput) =
            item(ResponseOutputItem.ofClockCallOutput(clockCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofProgram(program)`. */
        fun item(program: ResponseOutputItem.Program) = item(ResponseOutputItem.ofProgram(program))

        /** Alias for calling [item] with `ResponseOutputItem.ofProgramOutput(programOutput)`. */
        fun item(programOutput: ResponseOutputItem.ProgramOutput) =
            item(ResponseOutputItem.ofProgramOutput(programOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofToolSearchCall(toolSearchCall)`. */
        fun item(toolSearchCall: ResponseToolSearchCall) =
            item(ResponseOutputItem.ofToolSearchCall(toolSearchCall))

        /**
         * Alias for calling [item] with `ResponseOutputItem.ofToolSearchOutput(toolSearchOutput)`.
         */
        fun item(toolSearchOutput: ResponseToolSearchOutputItem) =
            item(ResponseOutputItem.ofToolSearchOutput(toolSearchOutput))

        /**
         * Alias for calling [item] with `ResponseOutputItem.ofAdditionalTools(additionalTools)`.
         */
        fun item(additionalTools: ResponseOutputItem.AdditionalTools) =
            item(ResponseOutputItem.ofAdditionalTools(additionalTools))

        /** Alias for calling [item] with `ResponseOutputItem.ofCompaction(compaction)`. */
        fun item(compaction: ResponseCompactionItem) =
            item(ResponseOutputItem.ofCompaction(compaction))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofImageGenerationCall(imageGenerationCall)`.
         */
        fun item(imageGenerationCall: ResponseOutputItem.ImageGenerationCall) =
            item(ResponseOutputItem.ofImageGenerationCall(imageGenerationCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofCodeInterpreterCall(codeInterpreterCall)`.
         */
        fun item(codeInterpreterCall: ResponseCodeInterpreterToolCall) =
            item(ResponseOutputItem.ofCodeInterpreterCall(codeInterpreterCall))

        /** Alias for calling [item] with `ResponseOutputItem.ofLocalShellCall(localShellCall)`. */
        fun item(localShellCall: ResponseOutputItem.LocalShellCall) =
            item(ResponseOutputItem.ofLocalShellCall(localShellCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofLocalShellCallOutput(localShellCallOutput)`.
         */
        fun item(localShellCallOutput: ResponseOutputItem.LocalShellCallOutput) =
            item(ResponseOutputItem.ofLocalShellCallOutput(localShellCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofShellCall(shellCall)`. */
        fun item(shellCall: ResponseFunctionShellToolCall) =
            item(ResponseOutputItem.ofShellCall(shellCall))

        /**
         * Alias for calling [item] with `ResponseOutputItem.ofShellCallOutput(shellCallOutput)`.
         */
        fun item(shellCallOutput: ResponseFunctionShellToolCallOutput) =
            item(ResponseOutputItem.ofShellCallOutput(shellCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofApplyPatchCall(applyPatchCall)`. */
        fun item(applyPatchCall: ResponseApplyPatchToolCall) =
            item(ResponseOutputItem.ofApplyPatchCall(applyPatchCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofApplyPatchCallOutput(applyPatchCallOutput)`.
         */
        fun item(applyPatchCallOutput: ResponseApplyPatchToolCallOutput) =
            item(ResponseOutputItem.ofApplyPatchCallOutput(applyPatchCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofMcpCall(mcpCall)`. */
        fun item(mcpCall: ResponseOutputItem.McpCall) = item(ResponseOutputItem.ofMcpCall(mcpCall))

        /** Alias for calling [item] with `ResponseOutputItem.ofMcpListTools(mcpListTools)`. */
        fun item(mcpListTools: ResponseOutputItem.McpListTools) =
            item(ResponseOutputItem.ofMcpListTools(mcpListTools))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofMcpApprovalRequest(mcpApprovalRequest)`.
         */
        fun item(mcpApprovalRequest: ResponseOutputItem.McpApprovalRequest) =
            item(ResponseOutputItem.ofMcpApprovalRequest(mcpApprovalRequest))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofMcpApprovalResponse(mcpApprovalResponse)`.
         */
        fun item(mcpApprovalResponse: ResponseOutputItem.McpApprovalResponse) =
            item(ResponseOutputItem.ofMcpApprovalResponse(mcpApprovalResponse))

        /** Alias for calling [item] with `ResponseOutputItem.ofCustomToolCall(customToolCall)`. */
        fun item(customToolCall: ResponseCustomToolCall) =
            item(ResponseOutputItem.ofCustomToolCall(customToolCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofCustomToolCallOutput(customToolCallOutput)`.
         */
        fun item(customToolCallOutput: ResponseCustomToolCallOutputItem) =
            item(ResponseOutputItem.ofCustomToolCallOutput(customToolCallOutput))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofVideoMetadataCall(videoMetadataCall)`.
         */
        fun item(videoMetadataCall: ResponseVideoMetadataCall) =
            item(ResponseOutputItem.ofVideoMetadataCall(videoMetadataCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofVideoMetadataCallOutput(videoMetadataCallOutput)`.
         */
        fun item(videoMetadataCallOutput: ResponseVideoMetadataCallOutput) =
            item(ResponseOutputItem.ofVideoMetadataCallOutput(videoMetadataCallOutput))

        /** Alias for calling [item] with `ResponseOutputItem.ofVideoReadCall(videoReadCall)`. */
        fun item(videoReadCall: ResponseVideoReadCall) =
            item(ResponseOutputItem.ofVideoReadCall(videoReadCall))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofVideoReadCallOutput(videoReadCallOutput)`.
         */
        fun item(videoReadCallOutput: ResponseVideoReadCallOutput) =
            item(ResponseOutputItem.ofVideoReadCallOutput(videoReadCallOutput))

        /**
         * Alias for calling [item] with
         * `ResponseOutputItem.ofConfigurationUpdate(configurationUpdate)`.
         */
        fun item(configurationUpdate: ResponseConfigurationUpdateItem) =
            item(ResponseOutputItem.ofConfigurationUpdate(configurationUpdate))

        /**
         * Alias for calling [item] with the following:
         * ```java
         * ResponseConfigurationUpdateItem.builder()
         *     .id(id)
         *     .build()
         * ```
         */
        fun configurationUpdateItem(id: String) =
            item(ResponseConfigurationUpdateItem.builder().id(id).build())

        /** The index of the output item that was added. */
        fun outputIndex(outputIndex: Long) = outputIndex(JsonField.of(outputIndex))

        /**
         * Sets [Builder.outputIndex] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputIndex] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun outputIndex(outputIndex: JsonField<Long>) = apply { this.outputIndex = outputIndex }

        /** The sequence number of this event. */
        fun sequenceNumber(sequenceNumber: Long) = sequenceNumber(JsonField.of(sequenceNumber))

        /**
         * Sets [Builder.sequenceNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceNumber] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sequenceNumber(sequenceNumber: JsonField<Long>) = apply {
            this.sequenceNumber = sequenceNumber
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("response.output_item.added")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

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
         * Returns an immutable instance of [ResponseOutputItemAddedEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .item()
         * .outputIndex()
         * .sequenceNumber()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ResponseOutputItemAddedEvent =
            ResponseOutputItemAddedEvent(
                checkRequired("item", item),
                checkRequired("outputIndex", outputIndex),
                checkRequired("sequenceNumber", sequenceNumber),
                type,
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
    fun validate(): ResponseOutputItemAddedEvent = apply {
        if (validated) {
            return@apply
        }

        itemOrThrow().validate()
        outputIndexOrThrow()
        sequenceNumberOrThrow()
        typeOrThrow()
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
        (item.asKnown().getOrNull()?.validity() ?: 0) +
            (if (outputIndex.asKnown().isPresent) 1 else 0) +
            (if (sequenceNumber.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("response.output_item.added")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseOutputItemAddedEvent &&
            item == other.item &&
            outputIndex == other.outputIndex &&
            sequenceNumber == other.sequenceNumber &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(item, outputIndex, sequenceNumber, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ResponseOutputItemAddedEvent{item=$item, outputIndex=$outputIndex, sequenceNumber=$sequenceNumber, type=$type, additionalProperties=$additionalProperties}"
}
