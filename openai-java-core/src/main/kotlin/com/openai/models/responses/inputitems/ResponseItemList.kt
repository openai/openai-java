// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses.inputitems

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
import com.openai.models.responses.ResponseApplyPatchToolCall
import com.openai.models.responses.ResponseApplyPatchToolCallOutput
import com.openai.models.responses.ResponseClockCall
import com.openai.models.responses.ResponseClockCallOutput
import com.openai.models.responses.ResponseCodeInterpreterToolCall
import com.openai.models.responses.ResponseCompactionItem
import com.openai.models.responses.ResponseComputerToolCall
import com.openai.models.responses.ResponseComputerToolCallOutputItem
import com.openai.models.responses.ResponseConfigurationUpdateItem
import com.openai.models.responses.ResponseCurrentTimeReminder
import com.openai.models.responses.ResponseCustomToolCallItem
import com.openai.models.responses.ResponseCustomToolCallOutputItem
import com.openai.models.responses.ResponseFileSearchToolCall
import com.openai.models.responses.ResponseFunctionShellToolCall
import com.openai.models.responses.ResponseFunctionShellToolCallOutput
import com.openai.models.responses.ResponseFunctionToolCallItem
import com.openai.models.responses.ResponseFunctionToolCallOutputItem
import com.openai.models.responses.ResponseFunctionWebSearch
import com.openai.models.responses.ResponseInputMessageItem
import com.openai.models.responses.ResponseItem
import com.openai.models.responses.ResponseOutputMessage
import com.openai.models.responses.ResponseReasoningDeadline
import com.openai.models.responses.ResponseReasoningItem
import com.openai.models.responses.ResponseToolSearchCall
import com.openai.models.responses.ResponseToolSearchOutputItem
import com.openai.models.responses.ResponseVideoMetadataCall
import com.openai.models.responses.ResponseVideoMetadataCallOutput
import com.openai.models.responses.ResponseVideoReadCall
import com.openai.models.responses.ResponseVideoReadCallOutput
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** A list of Response items. */
class ResponseItemList
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<ResponseItem>>,
    private val firstId: JsonField<String>,
    private val hasMore: JsonField<Boolean>,
    private val lastId: JsonField<String>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<ResponseItem>> = JsonMissing.of(),
        @JsonProperty("first_id") @ExcludeMissing firstId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("last_id") @ExcludeMissing lastId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(data.map { it.toImmutable() }, firstId, hasMore, lastId, object_, mutableMapOf())

    /**
     * A list of items used to generate this response. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun data(): java.util.Optional<List<ResponseItem>> = data.getOptional("data")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun dataOrThrow(): List<ResponseItem> = data.getRequired("data")

    /**
     * The ID of the first item in the list. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun firstId(): java.util.Optional<String> = firstId.getOptional("first_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun firstIdOrThrow(): String = firstId.getRequired("first_id")

    /**
     * Whether there are more items available. The schema requires this property. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun hasMore(): java.util.Optional<Boolean> = hasMore.getOptional("has_more")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun hasMoreOrThrow(): Boolean = hasMore.getRequired("has_more")

    /**
     * The ID of the last item in the list. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun lastId(): java.util.Optional<String> = lastId.getOptional("last_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun lastIdOrThrow(): String = lastId.getRequired("last_id")

    /**
     * The type of object returned, must be `list`. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("list")) ->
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
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<ResponseItem>> = data

    /**
     * Returns the raw JSON value of [firstId].
     *
     * Unlike [firstId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("first_id") @ExcludeMissing fun _firstId(): JsonField<String> = firstId

    /**
     * Returns the raw JSON value of [hasMore].
     *
     * Unlike [hasMore], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_more") @ExcludeMissing fun _hasMore(): JsonField<Boolean> = hasMore

    /**
     * Returns the raw JSON value of [lastId].
     *
     * Unlike [lastId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("last_id") @ExcludeMissing fun _lastId(): JsonField<String> = lastId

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
            "data" to this.data,
            "first_id" to this.firstId,
            "has_more" to this.hasMore,
            "last_id" to this.lastId,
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
         * Returns a mutable builder for constructing an instance of [ResponseItemList].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .firstId()
         * .hasMore()
         * .lastId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResponseItemList]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<ResponseItem>>? = null
        private var firstId: JsonField<String>? = null
        private var hasMore: JsonField<Boolean>? = null
        private var lastId: JsonField<String>? = null
        private var object_: JsonValue = JsonValue.from("list")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(responseItemList: ResponseItemList) = apply {
            data = responseItemList.data.map { it.toMutableList() }
            firstId = responseItemList.firstId
            hasMore = responseItemList.hasMore
            lastId = responseItemList.lastId
            object_ = responseItemList.object_
            additionalProperties = responseItemList.additionalProperties.toMutableMap()
        }

        /** A list of items used to generate this response. */
        fun data(data: List<ResponseItem>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<ResponseItem>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun data(data: JsonField<List<ResponseItem>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [ResponseItem] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: ResponseItem) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofResponseInputMessageItem(responseInputMessageItem)`.
         */
        fun addData(responseInputMessageItem: ResponseInputMessageItem) =
            addData(ResponseItem.ofResponseInputMessageItem(responseInputMessageItem))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofResponseOutputMessage(responseOutputMessage)`.
         */
        fun addData(responseOutputMessage: ResponseOutputMessage) =
            addData(ResponseItem.ofResponseOutputMessage(responseOutputMessage))

        /** Alias for calling [addData] with `ResponseItem.ofFileSearchCall(fileSearchCall)`. */
        fun addData(fileSearchCall: ResponseFileSearchToolCall) =
            addData(ResponseItem.ofFileSearchCall(fileSearchCall))

        /** Alias for calling [addData] with `ResponseItem.ofComputerCall(computerCall)`. */
        fun addData(computerCall: ResponseComputerToolCall) =
            addData(ResponseItem.ofComputerCall(computerCall))

        /**
         * Alias for calling [addData] with `ResponseItem.ofComputerCallOutput(computerCallOutput)`.
         */
        fun addData(computerCallOutput: ResponseComputerToolCallOutputItem) =
            addData(ResponseItem.ofComputerCallOutput(computerCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofWebSearchCall(webSearchCall)`. */
        fun addData(webSearchCall: ResponseFunctionWebSearch) =
            addData(ResponseItem.ofWebSearchCall(webSearchCall))

        /** Alias for calling [addData] with `ResponseItem.ofFunctionCall(functionCall)`. */
        fun addData(functionCall: ResponseFunctionToolCallItem) =
            addData(ResponseItem.ofFunctionCall(functionCall))

        /**
         * Alias for calling [addData] with `ResponseItem.ofFunctionCallOutput(functionCallOutput)`.
         */
        fun addData(functionCallOutput: ResponseFunctionToolCallOutputItem) =
            addData(ResponseItem.ofFunctionCallOutput(functionCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofToolSearchCall(toolSearchCall)`. */
        fun addData(toolSearchCall: ResponseToolSearchCall) =
            addData(ResponseItem.ofToolSearchCall(toolSearchCall))

        /** Alias for calling [addData] with `ResponseItem.ofToolSearchOutput(toolSearchOutput)`. */
        fun addData(toolSearchOutput: ResponseToolSearchOutputItem) =
            addData(ResponseItem.ofToolSearchOutput(toolSearchOutput))

        /** Alias for calling [addData] with `ResponseItem.ofAdditionalTools(additionalTools)`. */
        fun addData(additionalTools: ResponseItem.AdditionalTools) =
            addData(ResponseItem.ofAdditionalTools(additionalTools))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofConfigurationUpdate(configurationUpdate)`.
         */
        fun addData(configurationUpdate: ResponseConfigurationUpdateItem) =
            addData(ResponseItem.ofConfigurationUpdate(configurationUpdate))

        /**
         * Alias for calling [addData] with the following:
         * ```java
         * ResponseConfigurationUpdateItem.builder()
         *     .id(id)
         *     .build()
         * ```
         */
        fun addConfigurationUpdateData(id: String) =
            addData(ResponseConfigurationUpdateItem.builder().id(id).build())

        /** Alias for calling [addData] with `ResponseItem.ofReasoning(reasoning)`. */
        fun addData(reasoning: ResponseReasoningItem) = addData(ResponseItem.ofReasoning(reasoning))

        /**
         * Alias for calling [addData] with `ResponseItem.ofReasoningDeadline(reasoningDeadline)`.
         */
        fun addData(reasoningDeadline: ResponseReasoningDeadline) =
            addData(ResponseItem.ofReasoningDeadline(reasoningDeadline))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofCurrentTimeReminder(currentTimeReminder)`.
         */
        fun addData(currentTimeReminder: ResponseCurrentTimeReminder) =
            addData(ResponseItem.ofCurrentTimeReminder(currentTimeReminder))

        /** Alias for calling [addData] with `ResponseItem.ofClockCall(clockCall)`. */
        fun addData(clockCall: ResponseClockCall) = addData(ResponseItem.ofClockCall(clockCall))

        /** Alias for calling [addData] with `ResponseItem.ofClockCallOutput(clockCallOutput)`. */
        fun addData(clockCallOutput: ResponseClockCallOutput) =
            addData(ResponseItem.ofClockCallOutput(clockCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofProgram(program)`. */
        fun addData(program: ResponseItem.Program) = addData(ResponseItem.ofProgram(program))

        /** Alias for calling [addData] with `ResponseItem.ofProgramOutput(programOutput)`. */
        fun addData(programOutput: ResponseItem.ProgramOutput) =
            addData(ResponseItem.ofProgramOutput(programOutput))

        /** Alias for calling [addData] with `ResponseItem.ofCompaction(compaction)`. */
        fun addData(compaction: ResponseCompactionItem) =
            addData(ResponseItem.ofCompaction(compaction))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofImageGenerationCall(imageGenerationCall)`.
         */
        fun addData(imageGenerationCall: ResponseItem.ImageGenerationCall) =
            addData(ResponseItem.ofImageGenerationCall(imageGenerationCall))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofCodeInterpreterCall(codeInterpreterCall)`.
         */
        fun addData(codeInterpreterCall: ResponseCodeInterpreterToolCall) =
            addData(ResponseItem.ofCodeInterpreterCall(codeInterpreterCall))

        /** Alias for calling [addData] with `ResponseItem.ofLocalShellCall(localShellCall)`. */
        fun addData(localShellCall: ResponseItem.LocalShellCall) =
            addData(ResponseItem.ofLocalShellCall(localShellCall))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofLocalShellCallOutput(localShellCallOutput)`.
         */
        fun addData(localShellCallOutput: ResponseItem.LocalShellCallOutput) =
            addData(ResponseItem.ofLocalShellCallOutput(localShellCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofShellCall(shellCall)`. */
        fun addData(shellCall: ResponseFunctionShellToolCall) =
            addData(ResponseItem.ofShellCall(shellCall))

        /** Alias for calling [addData] with `ResponseItem.ofShellCallOutput(shellCallOutput)`. */
        fun addData(shellCallOutput: ResponseFunctionShellToolCallOutput) =
            addData(ResponseItem.ofShellCallOutput(shellCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofApplyPatchCall(applyPatchCall)`. */
        fun addData(applyPatchCall: ResponseApplyPatchToolCall) =
            addData(ResponseItem.ofApplyPatchCall(applyPatchCall))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofApplyPatchCallOutput(applyPatchCallOutput)`.
         */
        fun addData(applyPatchCallOutput: ResponseApplyPatchToolCallOutput) =
            addData(ResponseItem.ofApplyPatchCallOutput(applyPatchCallOutput))

        /** Alias for calling [addData] with `ResponseItem.ofMcpListTools(mcpListTools)`. */
        fun addData(mcpListTools: ResponseItem.McpListTools) =
            addData(ResponseItem.ofMcpListTools(mcpListTools))

        /**
         * Alias for calling [addData] with `ResponseItem.ofMcpApprovalRequest(mcpApprovalRequest)`.
         */
        fun addData(mcpApprovalRequest: ResponseItem.McpApprovalRequest) =
            addData(ResponseItem.ofMcpApprovalRequest(mcpApprovalRequest))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofMcpApprovalResponse(mcpApprovalResponse)`.
         */
        fun addData(mcpApprovalResponse: ResponseItem.McpApprovalResponse) =
            addData(ResponseItem.ofMcpApprovalResponse(mcpApprovalResponse))

        /** Alias for calling [addData] with `ResponseItem.ofMcpCall(mcpCall)`. */
        fun addData(mcpCall: ResponseItem.McpCall) = addData(ResponseItem.ofMcpCall(mcpCall))

        /** Alias for calling [addData] with `ResponseItem.ofCustomToolCall(customToolCall)`. */
        fun addData(customToolCall: ResponseCustomToolCallItem) =
            addData(ResponseItem.ofCustomToolCall(customToolCall))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofCustomToolCallOutput(customToolCallOutput)`.
         */
        fun addData(customToolCallOutput: ResponseCustomToolCallOutputItem) =
            addData(ResponseItem.ofCustomToolCallOutput(customToolCallOutput))

        /**
         * Alias for calling [addData] with `ResponseItem.ofVideoMetadataCall(videoMetadataCall)`.
         */
        fun addData(videoMetadataCall: ResponseVideoMetadataCall) =
            addData(ResponseItem.ofVideoMetadataCall(videoMetadataCall))

        /** Alias for calling [addData] with `ResponseItem.ofVideoReadCall(videoReadCall)`. */
        fun addData(videoReadCall: ResponseVideoReadCall) =
            addData(ResponseItem.ofVideoReadCall(videoReadCall))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofVideoMetadataCallOutput(videoMetadataCallOutput)`.
         */
        fun addData(videoMetadataCallOutput: ResponseVideoMetadataCallOutput) =
            addData(ResponseItem.ofVideoMetadataCallOutput(videoMetadataCallOutput))

        /**
         * Alias for calling [addData] with
         * `ResponseItem.ofVideoReadCallOutput(videoReadCallOutput)`.
         */
        fun addData(videoReadCallOutput: ResponseVideoReadCallOutput) =
            addData(ResponseItem.ofVideoReadCallOutput(videoReadCallOutput))

        /** The ID of the first item in the list. */
        fun firstId(firstId: String) = firstId(JsonField.of(firstId))

        /**
         * Sets [Builder.firstId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun firstId(firstId: JsonField<String>) = apply { this.firstId = firstId }

        /** Whether there are more items available. */
        fun hasMore(hasMore: Boolean) = hasMore(JsonField.of(hasMore))

        /**
         * Sets [Builder.hasMore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasMore] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun hasMore(hasMore: JsonField<Boolean>) = apply { this.hasMore = hasMore }

        /** The ID of the last item in the list. */
        fun lastId(lastId: String) = lastId(JsonField.of(lastId))

        /**
         * Sets [Builder.lastId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun lastId(lastId: JsonField<String>) = apply { this.lastId = lastId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("list")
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
         * Returns an immutable instance of [ResponseItemList].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .firstId()
         * .hasMore()
         * .lastId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ResponseItemList =
            ResponseItemList(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("firstId", firstId),
                checkRequired("hasMore", hasMore),
                checkRequired("lastId", lastId),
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
    fun validate(): ResponseItemList = apply {
        if (validated) {
            return@apply
        }

        dataOrThrow().forEach { it.validate() }
        firstIdOrThrow()
        hasMoreOrThrow()
        lastIdOrThrow()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (firstId.asKnown().isPresent) 1 else 0) +
            (if (hasMore.asKnown().isPresent) 1 else 0) +
            (if (lastId.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("list")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseItemList &&
            data == other.data &&
            firstId == other.firstId &&
            hasMore == other.hasMore &&
            lastId == other.lastId &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(data, firstId, hasMore, lastId, object_, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ResponseItemList{data=$data, firstId=$firstId, hasMore=$hasMore, lastId=$lastId, object_=$object_, additionalProperties=$additionalProperties}"
}
