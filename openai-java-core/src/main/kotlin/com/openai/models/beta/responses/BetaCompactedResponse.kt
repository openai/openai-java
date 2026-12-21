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
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaCompactedResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<Long>,
    private val object_: JsonValue,
    private val output: JsonField<List<BetaResponseItem>>,
    private val usage: JsonField<BetaResponseUsage>,
    private val image: JsonField<Image>,
    private val safetyIdentifier: JsonField<String>,
    private val serviceTier: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("output")
        @ExcludeMissing
        output: JsonField<List<BetaResponseItem>> = JsonMissing.of(),
        @JsonProperty("usage")
        @ExcludeMissing
        usage: JsonField<BetaResponseUsage> = JsonMissing.of(),
        @JsonProperty("image") @ExcludeMissing image: JsonField<Image> = JsonMissing.of(),
        @JsonProperty("safety_identifier")
        @ExcludeMissing
        safetyIdentifier: JsonField<String> = JsonMissing.of(),
        @JsonProperty("service_tier")
        @ExcludeMissing
        serviceTier: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        object_,
        output.map { it.toImmutable() },
        usage,
        image,
        safetyIdentifier,
        serviceTier,
        mutableMapOf(),
    )

    /**
     * The unique identifier for the compacted response. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * Unix timestamp (in seconds) when the compacted conversation was created. The schema requires
     * this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * The object type. Always `response.compaction`. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("response.compaction")) ->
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
     * The compacted list of output items. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun output(): java.util.Optional<List<BetaResponseItem>> = output.getOptional("output")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun outputOrThrow(): List<BetaResponseItem> = output.getRequired("output")

    /**
     * Token accounting for the compaction pass, including cached, reasoning, and total tokens. The
     * schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun usage(): java.util.Optional<BetaResponseUsage> = usage.getOptional("usage")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun usageOrThrow(): BetaResponseUsage = usage.getRequired("usage")

    /**
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun image(): java.util.Optional<Image> = image.getOptional("image")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun imageOrThrow(): Image = image.getRequired("image")

    /**
     * A stable identifier that was used for safety monitoring and abuse detection. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun safetyIdentifier(): java.util.Optional<String> =
        safetyIdentifier.getOptional("safety_identifier")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun safetyIdentifierOrThrow(): String = safetyIdentifier.getRequired("safety_identifier")

    /**
     * The service tier used for compaction, when reported. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun serviceTier(): java.util.Optional<String> = serviceTier.getOptional("service_tier")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun serviceTierOrThrow(): String = serviceTier.getRequired("service_tier")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

    /**
     * Returns the raw JSON value of [output].
     *
     * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("output")
    @ExcludeMissing
    fun _output(): JsonField<List<BetaResponseItem>> = output

    /**
     * Returns the raw JSON value of [usage].
     *
     * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("usage") @ExcludeMissing fun _usage(): JsonField<BetaResponseUsage> = usage

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<Image> = image

    /**
     * Returns the raw JSON value of [safetyIdentifier].
     *
     * Unlike [safetyIdentifier], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("safety_identifier")
    @ExcludeMissing
    fun _safetyIdentifier(): JsonField<String> = safetyIdentifier

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service_tier")
    @ExcludeMissing
    fun _serviceTier(): JsonField<String> = serviceTier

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
            "id" to this.id,
            "created_at" to this.createdAt,
            "object" to this.object_,
            "output" to this.output,
            "usage" to this.usage,
            "image" to this.image,
            "safety_identifier" to this.safetyIdentifier,
            "service_tier" to this.serviceTier,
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
         * Returns a mutable builder for constructing an instance of [BetaCompactedResponse].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .output()
         * .usage()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaCompactedResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<Long>? = null
        private var object_: JsonValue = JsonValue.from("response.compaction")
        private var output: JsonField<MutableList<BetaResponseItem>>? = null
        private var usage: JsonField<BetaResponseUsage>? = null
        private var image: JsonField<Image> = JsonMissing.of()
        private var safetyIdentifier: JsonField<String> = JsonMissing.of()
        private var serviceTier: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaCompactedResponse: BetaCompactedResponse) = apply {
            id = betaCompactedResponse.id
            createdAt = betaCompactedResponse.createdAt
            object_ = betaCompactedResponse.object_
            output = betaCompactedResponse.output.map { it.toMutableList() }
            usage = betaCompactedResponse.usage
            image = betaCompactedResponse.image
            safetyIdentifier = betaCompactedResponse.safetyIdentifier
            serviceTier = betaCompactedResponse.serviceTier
            additionalProperties = betaCompactedResponse.additionalProperties.toMutableMap()
        }

        /** The unique identifier for the compacted response. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Unix timestamp (in seconds) when the compacted conversation was created. */
        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("response.compaction")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        /** The compacted list of output items. */
        fun output(output: List<BetaResponseItem>) = output(JsonField.of(output))

        /**
         * Sets [Builder.output] to an arbitrary JSON value.
         *
         * You should usually call [Builder.output] with a well-typed `List<BetaResponseItem>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun output(output: JsonField<List<BetaResponseItem>>) = apply {
            this.output = output.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaResponseItem] to [Builder.output].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOutput(output: BetaResponseItem) = apply {
            this.output =
                (this.output ?: JsonField.of(mutableListOf())).also {
                    checkKnown("output", it).add(output)
                }
        }

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofBetaResponseInputMessageItem(betaResponseInputMessageItem)`.
         */
        fun addOutput(betaResponseInputMessageItem: BetaResponseInputMessageItem) =
            addOutput(BetaResponseItem.ofBetaResponseInputMessageItem(betaResponseInputMessageItem))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofBetaResponseOutputMessage(betaResponseOutputMessage)`.
         */
        fun addOutput(betaResponseOutputMessage: BetaResponseOutputMessage) =
            addOutput(BetaResponseItem.ofBetaResponseOutputMessage(betaResponseOutputMessage))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofFileSearchCall(fileSearchCall)`.
         */
        fun addOutput(fileSearchCall: BetaResponseFileSearchToolCall) =
            addOutput(BetaResponseItem.ofFileSearchCall(fileSearchCall))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofComputerCall(computerCall)`. */
        fun addOutput(computerCall: BetaResponseComputerToolCall) =
            addOutput(BetaResponseItem.ofComputerCall(computerCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofComputerCallOutput(computerCallOutput)`.
         */
        fun addOutput(computerCallOutput: BetaResponseComputerToolCallOutputItem) =
            addOutput(BetaResponseItem.ofComputerCallOutput(computerCallOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofWebSearchCall(webSearchCall)`. */
        fun addOutput(webSearchCall: BetaResponseFunctionWebSearch) =
            addOutput(BetaResponseItem.ofWebSearchCall(webSearchCall))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofFunctionCall(functionCall)`. */
        fun addOutput(functionCall: BetaResponseFunctionToolCallItem) =
            addOutput(BetaResponseItem.ofFunctionCall(functionCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofFunctionCallOutput(functionCallOutput)`.
         */
        fun addOutput(functionCallOutput: BetaResponseFunctionToolCallOutputItem) =
            addOutput(BetaResponseItem.ofFunctionCallOutput(functionCallOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofAgentMessage(agentMessage)`. */
        fun addOutput(agentMessage: BetaResponseItem.AgentMessage) =
            addOutput(BetaResponseItem.ofAgentMessage(agentMessage))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofMultiAgentCall(multiAgentCall)`.
         */
        fun addOutput(multiAgentCall: BetaResponseItem.MultiAgentCall) =
            addOutput(BetaResponseItem.ofMultiAgentCall(multiAgentCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofMultiAgentCallOutput(multiAgentCallOutput)`.
         */
        fun addOutput(multiAgentCallOutput: BetaResponseItem.MultiAgentCallOutput) =
            addOutput(BetaResponseItem.ofMultiAgentCallOutput(multiAgentCallOutput))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofToolSearchCall(toolSearchCall)`.
         */
        fun addOutput(toolSearchCall: BetaResponseToolSearchCall) =
            addOutput(BetaResponseItem.ofToolSearchCall(toolSearchCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofToolSearchOutput(toolSearchOutput)`.
         */
        fun addOutput(toolSearchOutput: BetaResponseToolSearchOutputItem) =
            addOutput(BetaResponseItem.ofToolSearchOutput(toolSearchOutput))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofAdditionalTools(additionalTools)`.
         */
        fun addOutput(additionalTools: BetaResponseItem.AdditionalTools) =
            addOutput(BetaResponseItem.ofAdditionalTools(additionalTools))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofConfigurationUpdate(configurationUpdate)`.
         */
        fun addOutput(configurationUpdate: BetaResponseConfigurationUpdateItem) =
            addOutput(BetaResponseItem.ofConfigurationUpdate(configurationUpdate))

        /**
         * Alias for calling [addOutput] with the following:
         * ```java
         * BetaResponseConfigurationUpdateItem.builder()
         *     .id(id)
         *     .build()
         * ```
         */
        fun addConfigurationUpdateOutput(id: String) =
            addOutput(BetaResponseConfigurationUpdateItem.builder().id(id).build())

        /** Alias for calling [addOutput] with `BetaResponseItem.ofReasoning(reasoning)`. */
        fun addOutput(reasoning: BetaResponseReasoningItem) =
            addOutput(BetaResponseItem.ofReasoning(reasoning))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofReasoningDeadline(reasoningDeadline)`.
         */
        fun addOutput(reasoningDeadline: BetaResponseReasoningDeadline) =
            addOutput(BetaResponseItem.ofReasoningDeadline(reasoningDeadline))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofCurrentTimeReminder(currentTimeReminder)`.
         */
        fun addOutput(currentTimeReminder: BetaResponseCurrentTimeReminder) =
            addOutput(BetaResponseItem.ofCurrentTimeReminder(currentTimeReminder))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofClockCall(clockCall)`. */
        fun addOutput(clockCall: BetaResponseClockCall) =
            addOutput(BetaResponseItem.ofClockCall(clockCall))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofClockCallOutput(clockCallOutput)`.
         */
        fun addOutput(clockCallOutput: BetaResponseClockCallOutput) =
            addOutput(BetaResponseItem.ofClockCallOutput(clockCallOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofProgram(program)`. */
        fun addOutput(program: BetaResponseItem.Program) =
            addOutput(BetaResponseItem.ofProgram(program))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofProgramOutput(programOutput)`. */
        fun addOutput(programOutput: BetaResponseItem.ProgramOutput) =
            addOutput(BetaResponseItem.ofProgramOutput(programOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofCompaction(compaction)`. */
        fun addOutput(compaction: BetaResponseCompactionItem) =
            addOutput(BetaResponseItem.ofCompaction(compaction))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofImageGenerationCall(imageGenerationCall)`.
         */
        fun addOutput(imageGenerationCall: BetaResponseItem.ImageGenerationCall) =
            addOutput(BetaResponseItem.ofImageGenerationCall(imageGenerationCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofCodeInterpreterCall(codeInterpreterCall)`.
         */
        fun addOutput(codeInterpreterCall: BetaResponseCodeInterpreterToolCall) =
            addOutput(BetaResponseItem.ofCodeInterpreterCall(codeInterpreterCall))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofLocalShellCall(localShellCall)`.
         */
        fun addOutput(localShellCall: BetaResponseItem.LocalShellCall) =
            addOutput(BetaResponseItem.ofLocalShellCall(localShellCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofLocalShellCallOutput(localShellCallOutput)`.
         */
        fun addOutput(localShellCallOutput: BetaResponseItem.LocalShellCallOutput) =
            addOutput(BetaResponseItem.ofLocalShellCallOutput(localShellCallOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofShellCall(shellCall)`. */
        fun addOutput(shellCall: BetaResponseFunctionShellToolCall) =
            addOutput(BetaResponseItem.ofShellCall(shellCall))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofShellCallOutput(shellCallOutput)`.
         */
        fun addOutput(shellCallOutput: BetaResponseFunctionShellToolCallOutput) =
            addOutput(BetaResponseItem.ofShellCallOutput(shellCallOutput))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofApplyPatchCall(applyPatchCall)`.
         */
        fun addOutput(applyPatchCall: BetaResponseApplyPatchToolCall) =
            addOutput(BetaResponseItem.ofApplyPatchCall(applyPatchCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofApplyPatchCallOutput(applyPatchCallOutput)`.
         */
        fun addOutput(applyPatchCallOutput: BetaResponseApplyPatchToolCallOutput) =
            addOutput(BetaResponseItem.ofApplyPatchCallOutput(applyPatchCallOutput))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofMcpListTools(mcpListTools)`. */
        fun addOutput(mcpListTools: BetaResponseItem.McpListTools) =
            addOutput(BetaResponseItem.ofMcpListTools(mcpListTools))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofMcpApprovalRequest(mcpApprovalRequest)`.
         */
        fun addOutput(mcpApprovalRequest: BetaResponseItem.McpApprovalRequest) =
            addOutput(BetaResponseItem.ofMcpApprovalRequest(mcpApprovalRequest))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofMcpApprovalResponse(mcpApprovalResponse)`.
         */
        fun addOutput(mcpApprovalResponse: BetaResponseItem.McpApprovalResponse) =
            addOutput(BetaResponseItem.ofMcpApprovalResponse(mcpApprovalResponse))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofMcpCall(mcpCall)`. */
        fun addOutput(mcpCall: BetaResponseItem.McpCall) =
            addOutput(BetaResponseItem.ofMcpCall(mcpCall))

        /**
         * Alias for calling [addOutput] with `BetaResponseItem.ofCustomToolCall(customToolCall)`.
         */
        fun addOutput(customToolCall: BetaResponseCustomToolCallItem) =
            addOutput(BetaResponseItem.ofCustomToolCall(customToolCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofCustomToolCallOutput(customToolCallOutput)`.
         */
        fun addOutput(customToolCallOutput: BetaResponseCustomToolCallOutputItem) =
            addOutput(BetaResponseItem.ofCustomToolCallOutput(customToolCallOutput))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofVideoMetadataCall(videoMetadataCall)`.
         */
        fun addOutput(videoMetadataCall: BetaResponseVideoMetadataCall) =
            addOutput(BetaResponseItem.ofVideoMetadataCall(videoMetadataCall))

        /** Alias for calling [addOutput] with `BetaResponseItem.ofVideoReadCall(videoReadCall)`. */
        fun addOutput(videoReadCall: BetaResponseVideoReadCall) =
            addOutput(BetaResponseItem.ofVideoReadCall(videoReadCall))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofVideoMetadataCallOutput(videoMetadataCallOutput)`.
         */
        fun addOutput(videoMetadataCallOutput: BetaResponseVideoMetadataCallOutput) =
            addOutput(BetaResponseItem.ofVideoMetadataCallOutput(videoMetadataCallOutput))

        /**
         * Alias for calling [addOutput] with
         * `BetaResponseItem.ofVideoReadCallOutput(videoReadCallOutput)`.
         */
        fun addOutput(videoReadCallOutput: BetaResponseVideoReadCallOutput) =
            addOutput(BetaResponseItem.ofVideoReadCallOutput(videoReadCallOutput))

        /**
         * Token accounting for the compaction pass, including cached, reasoning, and total tokens.
         */
        fun usage(usage: BetaResponseUsage) = usage(JsonField.of(usage))

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed [BetaResponseUsage] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun usage(usage: JsonField<BetaResponseUsage>) = apply { this.usage = usage }

        fun image(image: Image) = image(JsonField.of(image))

        /**
         * Sets [Builder.image] to an arbitrary JSON value.
         *
         * You should usually call [Builder.image] with a well-typed [Image] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: JsonField<Image>) = apply { this.image = image }

        /** A stable identifier that was used for safety monitoring and abuse detection. */
        fun safetyIdentifier(safetyIdentifier: String?) =
            safetyIdentifier(JsonField.ofNullable(safetyIdentifier))

        /** Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`. */
        fun safetyIdentifier(safetyIdentifier: Optional<String>) =
            safetyIdentifier(safetyIdentifier.getOrNull())

        /**
         * Sets [Builder.safetyIdentifier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safetyIdentifier(safetyIdentifier: JsonField<String>) = apply {
            this.safetyIdentifier = safetyIdentifier
        }

        /** The service tier used for compaction, when reported. */
        fun serviceTier(serviceTier: String) = serviceTier(JsonField.of(serviceTier))

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun serviceTier(serviceTier: JsonField<String>) = apply { this.serviceTier = serviceTier }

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
         * Returns an immutable instance of [BetaCompactedResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .output()
         * .usage()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaCompactedResponse =
            BetaCompactedResponse(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                object_,
                checkRequired("output", output).map { it.toImmutable() },
                checkRequired("usage", usage),
                image,
                safetyIdentifier,
                serviceTier,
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
    fun validate(): BetaCompactedResponse = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        createdAtOrThrow()
        object_OrThrow()
        outputOrThrow().forEach { it.validate() }
        usageOrThrow().validate()
        image().ifPresent { it.validate() }
        safetyIdentifier()
        serviceTier()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("response.compaction")) 1 else 0 } +
            (output.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (usage.asKnown().getOrNull()?.validity() ?: 0) +
            (image.asKnown().getOrNull()?.validity() ?: 0) +
            (if (safetyIdentifier.asKnown().isPresent) 1 else 0) +
            (if (serviceTier.asKnown().isPresent) 1 else 0)

    class Image
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val contextCompression: JsonField<ContextCompression>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("context_compression")
            @ExcludeMissing
            contextCompression: JsonField<ContextCompression> = JsonMissing.of()
        ) : this(contextCompression, mutableMapOf())

        /**
         * Effective image context optimization policy. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun contextCompression(): java.util.Optional<ContextCompression> =
            contextCompression.getOptional("context_compression")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun contextCompressionOrThrow(): ContextCompression =
            contextCompression.getRequired("context_compression")

        /**
         * Returns the raw JSON value of [contextCompression].
         *
         * Unlike [contextCompression], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("context_compression")
        @ExcludeMissing
        fun _contextCompression(): JsonField<ContextCompression> = contextCompression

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
                "context_compression" to this.contextCompression,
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
             * Returns a mutable builder for constructing an instance of [Image].
             *
             * The following fields are required:
             * ```java
             * .contextCompression()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Image]. */
        class Builder internal constructor() {

            private var contextCompression: JsonField<ContextCompression>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(image: Image) = apply {
                contextCompression = image.contextCompression
                additionalProperties = image.additionalProperties.toMutableMap()
            }

            /** Effective image context optimization policy. */
            fun contextCompression(contextCompression: ContextCompression) =
                contextCompression(JsonField.of(contextCompression))

            /**
             * Sets [Builder.contextCompression] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contextCompression] with a well-typed
             * [ContextCompression] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun contextCompression(contextCompression: JsonField<ContextCompression>) = apply {
                this.contextCompression = contextCompression
            }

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
             * Returns an immutable instance of [Image].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .contextCompression()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Image =
                Image(
                    checkRequired("contextCompression", contextCompression),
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
        fun validate(): Image = apply {
            if (validated) {
                return@apply
            }

            contextCompressionOrThrow().validate()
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
        internal fun validity(): Int = (contextCompression.asKnown().getOrNull()?.validity() ?: 0)

        /** Effective image context optimization policy. */
        class ContextCompression
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val ENABLED = of("enabled")

                @JvmField val DISABLED = of("disabled")

                @JvmStatic fun of(value: String) = ContextCompression(JsonField.of(value))
            }

            /** An enum containing [ContextCompression]'s known values. */
            enum class Known {
                ENABLED,
                DISABLED,
            }

            /**
             * An enum containing [ContextCompression]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [ContextCompression] can contain an unknown value in a couple of
             * cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ENABLED,
                DISABLED,
                /**
                 * An enum member indicating that [ContextCompression] was instantiated with an
                 * unknown value.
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
                    ENABLED -> Value.ENABLED
                    DISABLED -> Value.DISABLED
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
                    ENABLED -> Known.ENABLED
                    DISABLED -> Known.DISABLED
                    else -> throw OpenAIInvalidDataException("Unknown ContextCompression: $value")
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
            fun validate(): ContextCompression = apply {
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

                return other is ContextCompression && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Image &&
                contextCompression == other.contextCompression &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(contextCompression, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Image{contextCompression=$contextCompression, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaCompactedResponse &&
            id == other.id &&
            createdAt == other.createdAt &&
            object_ == other.object_ &&
            output == other.output &&
            usage == other.usage &&
            image == other.image &&
            safetyIdentifier == other.safetyIdentifier &&
            serviceTier == other.serviceTier &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            object_,
            output,
            usage,
            image,
            safetyIdentifier,
            serviceTier,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaCompactedResponse{id=$id, createdAt=$createdAt, object_=$object_, output=$output, usage=$usage, image=$image, safetyIdentifier=$safetyIdentifier, serviceTier=$serviceTier, additionalProperties=$additionalProperties}"
}
