// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.subagents.turns.items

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
import com.openai.models.beta.agents.AgentCloseSubagentCallItem
import com.openai.models.beta.agents.AgentCommandExecutionItem
import com.openai.models.beta.agents.AgentCreateSubagentCallItem
import com.openai.models.beta.agents.AgentFunctionCallItem
import com.openai.models.beta.agents.AgentInterruptSubagentCallItem
import com.openai.models.beta.agents.AgentMcpCallItem
import com.openai.models.beta.agents.AgentReasoningItem
import com.openai.models.beta.agents.AgentResumeSubagentCallItem
import com.openai.models.beta.agents.AgentSendSubagentInputCallItem
import com.openai.models.beta.agents.AgentSessionItem
import com.openai.models.beta.agents.AgentSessionMessage
import com.openai.models.beta.agents.AgentWaitForSubagentsCallItem
import com.openai.models.beta.agents.AgentWebSearchCallItem
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A page of messages, reasoning, and tool calls from a session's item history. */
class ItemListPageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<AgentSessionItem>>,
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
        data: JsonField<List<AgentSessionItem>> = JsonMissing.of(),
        @JsonProperty("first_id") @ExcludeMissing firstId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("last_id") @ExcludeMissing lastId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(data.map { it.toImmutable() }, firstId, hasMore, lastId, object_, mutableMapOf())

    /**
     * The resources returned in this page, in the requested sort order. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun data(): java.util.Optional<List<AgentSessionItem>> = data.getOptional("data")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun dataOrThrow(): List<AgentSessionItem> = data.getRequired("data")

    /**
     * The ID of the first resource in `data`, or `null` if the page is empty. The schema requires
     * this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun firstId(): java.util.Optional<String> = firstId.getOptional("first_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun firstIdOrThrow(): String = firstId.getRequired("first_id")

    /**
     * Whether there are more resources to retrieve after this page. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun hasMore(): java.util.Optional<Boolean> = hasMore.getOptional("has_more")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun hasMoreOrThrow(): Boolean = hasMore.getRequired("has_more")

    /**
     * The ID of the last resource in `data`, or `null` if the page is empty. Pass this as `after`
     * with the same order and filters. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun lastId(): java.util.Optional<String> = lastId.getOptional("last_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun lastIdOrThrow(): String = lastId.getRequired("last_id")

    /**
     * The object type, which is always `list`. The schema requires this property. Returns empty if
     * the JSON property is missing or null.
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
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<AgentSessionItem>> = data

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
         * Returns a mutable builder for constructing an instance of [ItemListPageResponse].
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

    /** A builder for [ItemListPageResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<AgentSessionItem>>? = null
        private var firstId: JsonField<String>? = null
        private var hasMore: JsonField<Boolean>? = null
        private var lastId: JsonField<String>? = null
        private var object_: JsonValue = JsonValue.from("list")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(itemListPageResponse: ItemListPageResponse) = apply {
            data = itemListPageResponse.data.map { it.toMutableList() }
            firstId = itemListPageResponse.firstId
            hasMore = itemListPageResponse.hasMore
            lastId = itemListPageResponse.lastId
            object_ = itemListPageResponse.object_
            additionalProperties = itemListPageResponse.additionalProperties.toMutableMap()
        }

        /** The resources returned in this page, in the requested sort order. */
        fun data(data: List<AgentSessionItem>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<AgentSessionItem>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun data(data: JsonField<List<AgentSessionItem>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [AgentSessionItem] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: AgentSessionItem) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /** Alias for calling [addData] with `AgentSessionItem.ofMessage(message)`. */
        fun addData(message: AgentSessionMessage) = addData(AgentSessionItem.ofMessage(message))

        /** Alias for calling [addData] with `AgentSessionItem.ofReasoning(reasoning)`. */
        fun addData(reasoning: AgentReasoningItem) =
            addData(AgentSessionItem.ofReasoning(reasoning))

        /** Alias for calling [addData] with `AgentSessionItem.ofFunctionCall(functionCall)`. */
        fun addData(functionCall: AgentFunctionCallItem) =
            addData(AgentSessionItem.ofFunctionCall(functionCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofFunctionCallOutput(functionCallOutput)`.
         */
        fun addData(functionCallOutput: AgentSessionItem.FunctionCallOutput) =
            addData(AgentSessionItem.ofFunctionCallOutput(functionCallOutput))

        /** Alias for calling [addData] with `AgentSessionItem.ofAgentMessage(agentMessage)`. */
        fun addData(agentMessage: AgentSessionItem.AgentMessage) =
            addData(AgentSessionItem.ofAgentMessage(agentMessage))

        /** Alias for calling [addData] with `AgentSessionItem.ofMcpCall(mcpCall)`. */
        fun addData(mcpCall: AgentMcpCallItem) = addData(AgentSessionItem.ofMcpCall(mcpCall))

        /**
         * Alias for calling [addData] with `AgentSessionItem.ofComputerUseCall(computerUseCall)`.
         */
        fun addData(computerUseCall: AgentSessionItem.ComputerUseCall) =
            addData(AgentSessionItem.ofComputerUseCall(computerUseCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofComputerUseApprovalRequest(computerUseApprovalRequest)`.
         */
        fun addData(computerUseApprovalRequest: AgentSessionItem.ComputerUseApprovalRequest) =
            addData(AgentSessionItem.ofComputerUseApprovalRequest(computerUseApprovalRequest))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofComputerUseApprovalRequestResult(computerUseApprovalRequestResult)`.
         */
        fun addData(
            computerUseApprovalRequestResult: AgentSessionItem.ComputerUseApprovalRequestResult
        ) =
            addData(
                AgentSessionItem.ofComputerUseApprovalRequestResult(
                    computerUseApprovalRequestResult
                )
            )

        /** Alias for calling [addData] with `AgentSessionItem.ofWebSearchCall(webSearchCall)`. */
        fun addData(webSearchCall: AgentWebSearchCallItem) =
            addData(AgentSessionItem.ofWebSearchCall(webSearchCall))

        /**
         * Alias for calling [addData] with `AgentSessionItem.ofCommandExecution(commandExecution)`.
         */
        fun addData(commandExecution: AgentCommandExecutionItem) =
            addData(AgentSessionItem.ofCommandExecution(commandExecution))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofCreateSubagentCall(createSubagentCall)`.
         */
        fun addData(createSubagentCall: AgentCreateSubagentCallItem) =
            addData(AgentSessionItem.ofCreateSubagentCall(createSubagentCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofSendSubagentInputCall(sendSubagentInputCall)`.
         */
        fun addData(sendSubagentInputCall: AgentSendSubagentInputCallItem) =
            addData(AgentSessionItem.ofSendSubagentInputCall(sendSubagentInputCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofResumeSubagentCall(resumeSubagentCall)`.
         */
        fun addData(resumeSubagentCall: AgentResumeSubagentCallItem) =
            addData(AgentSessionItem.ofResumeSubagentCall(resumeSubagentCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofWaitForSubagentsCall(waitForSubagentsCall)`.
         */
        fun addData(waitForSubagentsCall: AgentWaitForSubagentsCallItem) =
            addData(AgentSessionItem.ofWaitForSubagentsCall(waitForSubagentsCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofInterruptSubagentCall(interruptSubagentCall)`.
         */
        fun addData(interruptSubagentCall: AgentInterruptSubagentCallItem) =
            addData(AgentSessionItem.ofInterruptSubagentCall(interruptSubagentCall))

        /**
         * Alias for calling [addData] with
         * `AgentSessionItem.ofCloseSubagentCall(closeSubagentCall)`.
         */
        fun addData(closeSubagentCall: AgentCloseSubagentCallItem) =
            addData(AgentSessionItem.ofCloseSubagentCall(closeSubagentCall))

        /** The ID of the first resource in `data`, or `null` if the page is empty. */
        fun firstId(firstId: String?) = firstId(JsonField.ofNullable(firstId))

        /** Alias for calling [Builder.firstId] with `firstId.orElse(null)`. */
        fun firstId(firstId: Optional<String>) = firstId(firstId.getOrNull())

        /**
         * Sets [Builder.firstId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun firstId(firstId: JsonField<String>) = apply { this.firstId = firstId }

        /** Whether there are more resources to retrieve after this page. */
        fun hasMore(hasMore: Boolean) = hasMore(JsonField.of(hasMore))

        /**
         * Sets [Builder.hasMore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasMore] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun hasMore(hasMore: JsonField<Boolean>) = apply { this.hasMore = hasMore }

        /**
         * The ID of the last resource in `data`, or `null` if the page is empty. Pass this as
         * `after` with the same order and filters.
         */
        fun lastId(lastId: String?) = lastId(JsonField.ofNullable(lastId))

        /** Alias for calling [Builder.lastId] with `lastId.orElse(null)`. */
        fun lastId(lastId: Optional<String>) = lastId(lastId.getOrNull())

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
         * Returns an immutable instance of [ItemListPageResponse].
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
        fun build(): ItemListPageResponse =
            ItemListPageResponse(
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
    fun validate(): ItemListPageResponse = apply {
        if (validated) {
            return@apply
        }

        dataOrThrow().forEach { it.validate() }
        firstId()
        hasMoreOrThrow()
        lastId()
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

        return other is ItemListPageResponse &&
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
        "ItemListPageResponse{data=$data, firstId=$firstId, hasMore=$hasMore, lastId=$lastId, object_=$object_, additionalProperties=$additionalProperties}"
}
