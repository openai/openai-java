// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.allMaxBy
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Input submitted to an existing session. */
@JsonDeserialize(using = AgentSessionInputParam.Deserializer::class)
@JsonSerialize(using = AgentSessionInputParam.Serializer::class)
class AgentSessionInputParam
private constructor(
    private val agentSessionInputSetOutcome: AgentSessionInputSetOutcome? = null,
    private val clearOutcome: JsonValue? = null,
    private val agentSessionInputMcpApprovalRequestResult:
        AgentSessionInputMcpApprovalRequestResult? =
        null,
    private val agentSessionInputComputerUseApprovalRequestResult:
        AgentSessionInputComputerUseApprovalRequestResult? =
        null,
    private val agentSessionInputMessage: AgentSessionInputMessage? = null,
    private val agentSessionInputCancel: JsonValue? = null,
    private val agentSessionInputToolResult: AgentSessionInputToolResult? = null,
    private val _json: JsonValue? = null,
) {

    /** Install an outcome for the current and subsequent turns, replacing any previous outcome. */
    fun agentSessionInputSetOutcome(): Optional<AgentSessionInputSetOutcome> =
        Optional.ofNullable(agentSessionInputSetOutcome)

    /** Stop pending evaluations and leave the writer running. */
    fun clearOutcome(): Optional<JsonValue> = Optional.ofNullable(clearOutcome)

    /** Responds to a pending MCP tool-call approval request. */
    fun agentSessionInputMcpApprovalRequestResult():
        Optional<AgentSessionInputMcpApprovalRequestResult> =
        Optional.ofNullable(agentSessionInputMcpApprovalRequestResult)

    /** Responds to a pending Computer Use approval request. */
    fun agentSessionInputComputerUseApprovalRequestResult():
        Optional<AgentSessionInputComputerUseApprovalRequestResult> =
        Optional.ofNullable(agentSessionInputComputerUseApprovalRequestResult)

    /** Adds one or more user messages and starts a turn. */
    fun agentSessionInputMessage(): Optional<AgentSessionInputMessage> =
        Optional.ofNullable(agentSessionInputMessage)

    /** Cancels the session's active turn. */
    fun agentSessionInputCancel(): Optional<JsonValue> =
        Optional.ofNullable(agentSessionInputCancel)

    /** Submits the result of a function call. */
    fun agentSessionInputToolResult(): Optional<AgentSessionInputToolResult> =
        Optional.ofNullable(agentSessionInputToolResult)

    fun isAgentSessionInputSetOutcome(): Boolean = agentSessionInputSetOutcome != null

    fun isClearOutcome(): Boolean = clearOutcome != null

    fun isAgentSessionInputMcpApprovalRequestResult(): Boolean =
        agentSessionInputMcpApprovalRequestResult != null

    fun isAgentSessionInputComputerUseApprovalRequestResult(): Boolean =
        agentSessionInputComputerUseApprovalRequestResult != null

    fun isAgentSessionInputMessage(): Boolean = agentSessionInputMessage != null

    fun isAgentSessionInputCancel(): Boolean = agentSessionInputCancel != null

    fun isAgentSessionInputToolResult(): Boolean = agentSessionInputToolResult != null

    /** Install an outcome for the current and subsequent turns, replacing any previous outcome. */
    fun asAgentSessionInputSetOutcome(): AgentSessionInputSetOutcome =
        agentSessionInputSetOutcome.getOrThrow("agentSessionInputSetOutcome")

    /** Stop pending evaluations and leave the writer running. */
    fun asClearOutcome(): JsonValue = clearOutcome.getOrThrow("clearOutcome")

    /** Responds to a pending MCP tool-call approval request. */
    fun asAgentSessionInputMcpApprovalRequestResult(): AgentSessionInputMcpApprovalRequestResult =
        agentSessionInputMcpApprovalRequestResult.getOrThrow(
            "agentSessionInputMcpApprovalRequestResult"
        )

    /** Responds to a pending Computer Use approval request. */
    fun asAgentSessionInputComputerUseApprovalRequestResult():
        AgentSessionInputComputerUseApprovalRequestResult =
        agentSessionInputComputerUseApprovalRequestResult.getOrThrow(
            "agentSessionInputComputerUseApprovalRequestResult"
        )

    /** Adds one or more user messages and starts a turn. */
    fun asAgentSessionInputMessage(): AgentSessionInputMessage =
        agentSessionInputMessage.getOrThrow("agentSessionInputMessage")

    /** Cancels the session's active turn. */
    fun asAgentSessionInputCancel(): JsonValue =
        agentSessionInputCancel.getOrThrow("agentSessionInputCancel")

    /** Submits the result of a function call. */
    fun asAgentSessionInputToolResult(): AgentSessionInputToolResult =
        agentSessionInputToolResult.getOrThrow("agentSessionInputToolResult")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.openai.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = agentSessionInputParam.accept(new AgentSessionInputParam.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAgentSessionInputSetOutcome(AgentSessionInputSetOutcome agentSessionInputSetOutcome) {
     *         return Optional.of(agentSessionInputSetOutcome.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            agentSessionInputSetOutcome != null ->
                visitor.visitAgentSessionInputSetOutcome(agentSessionInputSetOutcome)
            clearOutcome != null -> visitor.visitClearOutcome(clearOutcome)
            agentSessionInputMcpApprovalRequestResult != null ->
                visitor.visitAgentSessionInputMcpApprovalRequestResult(
                    agentSessionInputMcpApprovalRequestResult
                )
            agentSessionInputComputerUseApprovalRequestResult != null ->
                visitor.visitAgentSessionInputComputerUseApprovalRequestResult(
                    agentSessionInputComputerUseApprovalRequestResult
                )
            agentSessionInputMessage != null ->
                visitor.visitAgentSessionInputMessage(agentSessionInputMessage)
            agentSessionInputCancel != null ->
                visitor.visitAgentSessionInputCancel(agentSessionInputCancel)
            agentSessionInputToolResult != null ->
                visitor.visitAgentSessionInputToolResult(agentSessionInputToolResult)
            else -> visitor.unknown(_json)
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
    fun validate(): AgentSessionInputParam = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitAgentSessionInputSetOutcome(
                    agentSessionInputSetOutcome: AgentSessionInputSetOutcome
                ) {
                    agentSessionInputSetOutcome.validate()
                }

                override fun visitClearOutcome(clearOutcome: JsonValue) {
                    clearOutcome.let {
                        if (
                            it !=
                                JsonValue.from(mapOf("type" to "agent.session.input.clear_outcome"))
                        ) {
                            throw OpenAIInvalidDataException(
                                "'clearOutcome' is invalid, received $it"
                            )
                        }
                    }
                }

                override fun visitAgentSessionInputMcpApprovalRequestResult(
                    agentSessionInputMcpApprovalRequestResult:
                        AgentSessionInputMcpApprovalRequestResult
                ) {
                    agentSessionInputMcpApprovalRequestResult.validate()
                }

                override fun visitAgentSessionInputComputerUseApprovalRequestResult(
                    agentSessionInputComputerUseApprovalRequestResult:
                        AgentSessionInputComputerUseApprovalRequestResult
                ) {
                    agentSessionInputComputerUseApprovalRequestResult.validate()
                }

                override fun visitAgentSessionInputMessage(
                    agentSessionInputMessage: AgentSessionInputMessage
                ) {
                    agentSessionInputMessage.validate()
                }

                override fun visitAgentSessionInputCancel(agentSessionInputCancel: JsonValue) {
                    agentSessionInputCancel.let {
                        if (it != JsonValue.from(mapOf("type" to "agent.session.input.cancel"))) {
                            throw OpenAIInvalidDataException(
                                "'agentSessionInputCancel' is invalid, received $it"
                            )
                        }
                    }
                }

                override fun visitAgentSessionInputToolResult(
                    agentSessionInputToolResult: AgentSessionInputToolResult
                ) {
                    agentSessionInputToolResult.validate()
                }
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitAgentSessionInputSetOutcome(
                    agentSessionInputSetOutcome: AgentSessionInputSetOutcome
                ) = agentSessionInputSetOutcome.validity()

                override fun visitClearOutcome(clearOutcome: JsonValue) =
                    clearOutcome.let {
                        if (
                            it ==
                                JsonValue.from(mapOf("type" to "agent.session.input.clear_outcome"))
                        )
                            1
                        else 0
                    }

                override fun visitAgentSessionInputMcpApprovalRequestResult(
                    agentSessionInputMcpApprovalRequestResult:
                        AgentSessionInputMcpApprovalRequestResult
                ) = agentSessionInputMcpApprovalRequestResult.validity()

                override fun visitAgentSessionInputComputerUseApprovalRequestResult(
                    agentSessionInputComputerUseApprovalRequestResult:
                        AgentSessionInputComputerUseApprovalRequestResult
                ) = agentSessionInputComputerUseApprovalRequestResult.validity()

                override fun visitAgentSessionInputMessage(
                    agentSessionInputMessage: AgentSessionInputMessage
                ) = agentSessionInputMessage.validity()

                override fun visitAgentSessionInputCancel(agentSessionInputCancel: JsonValue) =
                    agentSessionInputCancel.let {
                        if (it == JsonValue.from(mapOf("type" to "agent.session.input.cancel"))) 1
                        else 0
                    }

                override fun visitAgentSessionInputToolResult(
                    agentSessionInputToolResult: AgentSessionInputToolResult
                ) = agentSessionInputToolResult.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentSessionInputParam &&
            agentSessionInputSetOutcome == other.agentSessionInputSetOutcome &&
            clearOutcome == other.clearOutcome &&
            agentSessionInputMcpApprovalRequestResult ==
                other.agentSessionInputMcpApprovalRequestResult &&
            agentSessionInputComputerUseApprovalRequestResult ==
                other.agentSessionInputComputerUseApprovalRequestResult &&
            agentSessionInputMessage == other.agentSessionInputMessage &&
            agentSessionInputCancel == other.agentSessionInputCancel &&
            agentSessionInputToolResult == other.agentSessionInputToolResult &&
            (agentSessionInputSetOutcome != null ||
                clearOutcome != null ||
                agentSessionInputMcpApprovalRequestResult != null ||
                agentSessionInputComputerUseApprovalRequestResult != null ||
                agentSessionInputMessage != null ||
                agentSessionInputCancel != null ||
                agentSessionInputToolResult != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            agentSessionInputSetOutcome == null &&
                clearOutcome == null &&
                agentSessionInputMcpApprovalRequestResult == null &&
                agentSessionInputComputerUseApprovalRequestResult == null &&
                agentSessionInputMessage == null &&
                agentSessionInputCancel == null &&
                agentSessionInputToolResult == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                agentSessionInputSetOutcome,
                clearOutcome,
                agentSessionInputMcpApprovalRequestResult,
                agentSessionInputComputerUseApprovalRequestResult,
                agentSessionInputMessage,
                agentSessionInputCancel,
                agentSessionInputToolResult,
            )

    override fun toString(): String =
        when {
            agentSessionInputSetOutcome != null ->
                "AgentSessionInputParam{agentSessionInputSetOutcome=$agentSessionInputSetOutcome}"
            clearOutcome != null -> "AgentSessionInputParam{clearOutcome=$clearOutcome}"
            agentSessionInputMcpApprovalRequestResult != null ->
                "AgentSessionInputParam{agentSessionInputMcpApprovalRequestResult=$agentSessionInputMcpApprovalRequestResult}"
            agentSessionInputComputerUseApprovalRequestResult != null ->
                "AgentSessionInputParam{agentSessionInputComputerUseApprovalRequestResult=$agentSessionInputComputerUseApprovalRequestResult}"
            agentSessionInputMessage != null ->
                "AgentSessionInputParam{agentSessionInputMessage=$agentSessionInputMessage}"
            agentSessionInputCancel != null ->
                "AgentSessionInputParam{agentSessionInputCancel=$agentSessionInputCancel}"
            agentSessionInputToolResult != null ->
                "AgentSessionInputParam{agentSessionInputToolResult=$agentSessionInputToolResult}"
            _json != null -> "AgentSessionInputParam{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid AgentSessionInputParam")
        }

    companion object {

        /**
         * Install an outcome for the current and subsequent turns, replacing any previous outcome.
         */
        @JvmStatic
        fun ofAgentSessionInputSetOutcome(
            agentSessionInputSetOutcome: AgentSessionInputSetOutcome
        ) = AgentSessionInputParam(agentSessionInputSetOutcome = agentSessionInputSetOutcome)

        /** Stop pending evaluations and leave the writer running. */
        @JvmStatic
        fun ofClearOutcome() =
            AgentSessionInputParam(
                clearOutcome = JsonValue.from(mapOf("type" to "agent.session.input.clear_outcome"))
            )

        /** Responds to a pending MCP tool-call approval request. */
        @JvmStatic
        fun ofAgentSessionInputMcpApprovalRequestResult(
            agentSessionInputMcpApprovalRequestResult: AgentSessionInputMcpApprovalRequestResult
        ) =
            AgentSessionInputParam(
                agentSessionInputMcpApprovalRequestResult =
                    agentSessionInputMcpApprovalRequestResult
            )

        /** Responds to a pending Computer Use approval request. */
        @JvmStatic
        fun ofAgentSessionInputComputerUseApprovalRequestResult(
            agentSessionInputComputerUseApprovalRequestResult:
                AgentSessionInputComputerUseApprovalRequestResult
        ) =
            AgentSessionInputParam(
                agentSessionInputComputerUseApprovalRequestResult =
                    agentSessionInputComputerUseApprovalRequestResult
            )

        /** Adds one or more user messages and starts a turn. */
        @JvmStatic
        fun ofAgentSessionInputMessage(agentSessionInputMessage: AgentSessionInputMessage) =
            AgentSessionInputParam(agentSessionInputMessage = agentSessionInputMessage)

        /** Cancels the session's active turn. */
        @JvmStatic
        fun ofAgentSessionInputCancel() =
            AgentSessionInputParam(
                agentSessionInputCancel =
                    JsonValue.from(mapOf("type" to "agent.session.input.cancel"))
            )

        /** Submits the result of a function call. */
        @JvmStatic
        fun ofAgentSessionInputToolResult(
            agentSessionInputToolResult: AgentSessionInputToolResult
        ) = AgentSessionInputParam(agentSessionInputToolResult = agentSessionInputToolResult)
    }

    /**
     * An interface that defines how to map each variant of [AgentSessionInputParam] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /**
         * Install an outcome for the current and subsequent turns, replacing any previous outcome.
         */
        fun visitAgentSessionInputSetOutcome(
            agentSessionInputSetOutcome: AgentSessionInputSetOutcome
        ): T = unknown(JsonValue.from(agentSessionInputSetOutcome))

        /** Stop pending evaluations and leave the writer running. */
        fun visitClearOutcome(clearOutcome: JsonValue): T = unknown(JsonValue.from(clearOutcome))

        /** Responds to a pending MCP tool-call approval request. */
        fun visitAgentSessionInputMcpApprovalRequestResult(
            agentSessionInputMcpApprovalRequestResult: AgentSessionInputMcpApprovalRequestResult
        ): T = unknown(JsonValue.from(agentSessionInputMcpApprovalRequestResult))

        /** Responds to a pending Computer Use approval request. */
        fun visitAgentSessionInputComputerUseApprovalRequestResult(
            agentSessionInputComputerUseApprovalRequestResult:
                AgentSessionInputComputerUseApprovalRequestResult
        ): T = unknown(JsonValue.from(agentSessionInputComputerUseApprovalRequestResult))

        /** Adds one or more user messages and starts a turn. */
        fun visitAgentSessionInputMessage(agentSessionInputMessage: AgentSessionInputMessage): T =
            unknown(JsonValue.from(agentSessionInputMessage))

        /** Cancels the session's active turn. */
        fun visitAgentSessionInputCancel(agentSessionInputCancel: JsonValue): T =
            unknown(JsonValue.from(agentSessionInputCancel))

        /** Submits the result of a function call. */
        fun visitAgentSessionInputToolResult(
            agentSessionInputToolResult: AgentSessionInputToolResult
        ): T = unknown(JsonValue.from(agentSessionInputToolResult))

        /**
         * Maps an unknown variant of [AgentSessionInputParam] to a value of type [T].
         *
         * An instance of [AgentSessionInputParam] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown AgentSessionInputParam")
        }
    }

    internal class Deserializer :
        BaseDeserializer<AgentSessionInputParam>(AgentSessionInputParam::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): AgentSessionInputParam {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "agent.session.input.set_outcome" -> {
                    return tryDeserialize(node, AgentSessionInputSetOutcome::class.javaObjectType)
                        ?.let {
                            AgentSessionInputParam(agentSessionInputSetOutcome = it, _json = json)
                        } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.clear_outcome" -> {
                    return tryDeserialize(node, JsonValue::class.javaObjectType)
                        ?.let { AgentSessionInputParam(clearOutcome = it, _json = json) }
                        ?.takeIf { it.isValid() } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.mcp_approval_request_result" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionInputMcpApprovalRequestResult::class.javaObjectType,
                        )
                        ?.let {
                            AgentSessionInputParam(
                                agentSessionInputMcpApprovalRequestResult = it,
                                _json = json,
                            )
                        } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.computer_use_approval_request_result" -> {
                    return tryDeserialize(
                            node,
                            AgentSessionInputComputerUseApprovalRequestResult::class.javaObjectType,
                        )
                        ?.let {
                            AgentSessionInputParam(
                                agentSessionInputComputerUseApprovalRequestResult = it,
                                _json = json,
                            )
                        } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.message" -> {
                    return tryDeserialize(node, AgentSessionInputMessage::class.javaObjectType)
                        ?.let {
                            AgentSessionInputParam(agentSessionInputMessage = it, _json = json)
                        } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.cancel" -> {
                    return tryDeserialize(node, JsonValue::class.javaObjectType)
                        ?.let { AgentSessionInputParam(agentSessionInputCancel = it, _json = json) }
                        ?.takeIf { it.isValid() } ?: AgentSessionInputParam(_json = json)
                }
                "agent.session.input.tool_result" -> {
                    return tryDeserialize(node, AgentSessionInputToolResult::class.javaObjectType)
                        ?.let {
                            AgentSessionInputParam(agentSessionInputToolResult = it, _json = json)
                        } ?: AgentSessionInputParam(_json = json)
                }
            }

            return AgentSessionInputParam(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<AgentSessionInputParam>(AgentSessionInputParam::class) {

        override fun serialize(
            value: AgentSessionInputParam,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.agentSessionInputSetOutcome != null ->
                    generator.writeObject(value.agentSessionInputSetOutcome)
                value.clearOutcome != null -> generator.writeObject(value.clearOutcome)
                value.agentSessionInputMcpApprovalRequestResult != null ->
                    generator.writeObject(value.agentSessionInputMcpApprovalRequestResult)
                value.agentSessionInputComputerUseApprovalRequestResult != null ->
                    generator.writeObject(value.agentSessionInputComputerUseApprovalRequestResult)
                value.agentSessionInputMessage != null ->
                    generator.writeObject(value.agentSessionInputMessage)
                value.agentSessionInputCancel != null ->
                    generator.writeObject(value.agentSessionInputCancel)
                value.agentSessionInputToolResult != null ->
                    generator.writeObject(value.agentSessionInputToolResult)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid AgentSessionInputParam")
            }
        }
    }

    /** Install an outcome for the current and subsequent turns, replacing any previous outcome. */
    class AgentSessionInputSetOutcome
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val outcome: JsonField<Outcome>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("outcome") @ExcludeMissing outcome: JsonField<Outcome> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(outcome, type, mutableMapOf())

        /**
         * An outcome is evaluated after successful root turns until its iteration limit is reached.
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun outcome(): java.util.Optional<Outcome> = outcome.getOptional("outcome")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outcomeOrThrow(): Outcome = outcome.getRequired("outcome")

        /**
         * The type of the object. Always `agent.session.input.set_outcome`. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.input.set_outcome")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [outcome].
         *
         * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outcome") @ExcludeMissing fun _outcome(): JsonField<Outcome> = outcome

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
                "outcome" to this.outcome,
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
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionInputSetOutcome].
             *
             * The following fields are required:
             * ```java
             * .outcome()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionInputSetOutcome]. */
        class Builder internal constructor() {

            private var outcome: JsonField<Outcome>? = null
            private var type: JsonValue = JsonValue.from("agent.session.input.set_outcome")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agentSessionInputSetOutcome: AgentSessionInputSetOutcome) = apply {
                outcome = agentSessionInputSetOutcome.outcome
                type = agentSessionInputSetOutcome.type
                additionalProperties =
                    agentSessionInputSetOutcome.additionalProperties.toMutableMap()
            }

            /**
             * An outcome is evaluated after successful root turns until its iteration limit is
             * reached.
             */
            fun outcome(outcome: Outcome) = outcome(JsonField.of(outcome))

            /**
             * Sets [Builder.outcome] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outcome] with a well-typed [Outcome] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outcome(outcome: JsonField<Outcome>) = apply { this.outcome = outcome }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.input.set_outcome")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [AgentSessionInputSetOutcome].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .outcome()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionInputSetOutcome =
                AgentSessionInputSetOutcome(
                    checkRequired("outcome", outcome),
                    type,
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
        fun validate(): AgentSessionInputSetOutcome = apply {
            if (validated) {
                return@apply
            }

            outcomeOrThrow().validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (outcome.asKnown().getOrNull()?.validity() ?: 0) +
                type.let { if (it == JsonValue.from("agent.session.input.set_outcome")) 1 else 0 }

        /**
         * An outcome is evaluated after successful root turns until its iteration limit is reached.
         */
        class Outcome
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val input: JsonField<Input>,
            private val maxIterations: JsonField<Long>,
            private val model: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
                @JsonProperty("max_iterations")
                @ExcludeMissing
                maxIterations: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            ) : this(input, maxIterations, model, mutableMapOf())

            /**
             * The evaluation criteria, optionally accompanied by reference images. The schema
             * requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun input(): java.util.Optional<Input> = input.getOptional("input")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun inputOrThrow(): Input = input.getRequired("input")

            /**
             * Maximum number of evaluations, from 1 to 10. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun maxIterations(): java.util.Optional<Long> =
                maxIterations.getOptional("max_iterations")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun maxIterationsOrThrow(): Long = maxIterations.getRequired("max_iterations")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun model(): java.util.Optional<String> = model.getOptional("model")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun modelOrThrow(): String = model.getRequired("model")

            /**
             * Returns the raw JSON value of [input].
             *
             * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

            /**
             * Returns the raw JSON value of [maxIterations].
             *
             * Unlike [maxIterations], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("max_iterations")
            @ExcludeMissing
            fun _maxIterations(): JsonField<Long> = maxIterations

            /**
             * Returns the raw JSON value of [model].
             *
             * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "input" to this.input,
                    "max_iterations" to this.maxIterations,
                    "model" to this.model,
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
                 * Returns a mutable builder for constructing an instance of [Outcome].
                 *
                 * The following fields are required:
                 * ```java
                 * .input()
                 * .maxIterations()
                 * .model()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Outcome]. */
            class Builder internal constructor() {

                private var input: JsonField<Input>? = null
                private var maxIterations: JsonField<Long>? = null
                private var model: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(outcome: Outcome) = apply {
                    input = outcome.input
                    maxIterations = outcome.maxIterations
                    model = outcome.model
                    additionalProperties = outcome.additionalProperties.toMutableMap()
                }

                /** The evaluation criteria, optionally accompanied by reference images. */
                fun input(input: Input) = input(JsonField.of(input))

                /**
                 * Sets [Builder.input] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.input] with a well-typed [Input] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun input(input: JsonField<Input>) = apply { this.input = input }

                /** Alias for calling [input] with `Input.ofString(string)`. */
                fun input(string: String) = input(Input.ofString(string))

                /** Alias for calling [input] with `Input.ofContentParams(contentParams)`. */
                fun inputOfContentParams(contentParams: List<InputContentParam>) =
                    input(Input.ofContentParams(contentParams))

                /** Maximum number of evaluations, from 1 to 10. */
                fun maxIterations(maxIterations: Long) = maxIterations(JsonField.of(maxIterations))

                /**
                 * Sets [Builder.maxIterations] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.maxIterations] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun maxIterations(maxIterations: JsonField<Long>) = apply {
                    this.maxIterations = maxIterations
                }

                fun model(model: String) = model(JsonField.of(model))

                /**
                 * Sets [Builder.model] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.model] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun model(model: JsonField<String>) = apply { this.model = model }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Outcome].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .input()
                 * .maxIterations()
                 * .model()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Outcome =
                    Outcome(
                        checkRequired("input", input),
                        checkRequired("maxIterations", maxIterations),
                        checkRequired("model", model),
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Outcome = apply {
                if (validated) {
                    return@apply
                }

                inputOrThrow().validate()
                maxIterationsOrThrow()
                modelOrThrow()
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
            internal fun validity(): Int =
                (input.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (maxIterations.asKnown().isPresent) 1 else 0) +
                    (if (model.asKnown().isPresent) 1 else 0)

            /** The evaluation criteria, optionally accompanied by reference images. */
            @JsonDeserialize(using = Input.Deserializer::class)
            @JsonSerialize(using = Input.Serializer::class)
            class Input
            private constructor(
                private val string: String? = null,
                private val contentParams: List<InputContentParam>? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): Optional<String> = Optional.ofNullable(string)

                fun contentParams(): Optional<List<InputContentParam>> =
                    Optional.ofNullable(contentParams)

                fun isString(): Boolean = string != null

                fun isContentParams(): Boolean = contentParams != null

                fun asString(): String = string.getOrThrow("string")

                fun asContentParams(): List<InputContentParam> =
                    contentParams.getOrThrow("contentParams")

                fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```java
                 * import com.openai.core.JsonValue;
                 * import java.util.Optional;
                 *
                 * Optional<String> result = input.accept(new Input.Visitor<Optional<String>>() {
                 *     @Override
                 *     public Optional<String> visitString(String string) {
                 *         return Optional.of(string.toString());
                 *     }
                 *
                 *     // ...
                 *
                 *     @Override
                 *     public Optional<String> unknown(JsonValue json) {
                 *         // Or inspect the `json`.
                 *         return Optional.empty();
                 *     }
                 * });
                 * ```
                 *
                 * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        contentParams != null -> visitor.visitContentParams(contentParams)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Input = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitContentParams(
                                contentParams: List<InputContentParam>
                            ) {
                                contentParams.forEach { it.validate() }
                            }
                        }
                    )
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
                internal fun validity(): Int =
                    accept(
                        object : Visitor<Int> {
                            override fun visitString(string: String) = 1

                            override fun visitContentParams(
                                contentParams: List<InputContentParam>
                            ) = contentParams.sumOf { it.validity().toInt() }

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Input &&
                        string == other.string &&
                        contentParams == other.contentParams &&
                        (string != null || contentParams != null || _json == other._json)
                }

                override fun hashCode(): Int =
                    if (string == null && contentParams == null) Objects.hash(_json)
                    else Objects.hash(string, contentParams)

                override fun toString(): String =
                    when {
                        string != null -> "Input{string=$string}"
                        contentParams != null -> "Input{contentParams=$contentParams}"
                        _json != null -> "Input{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Input")
                    }

                companion object {

                    @JvmStatic fun ofString(string: String) = Input(string = string)

                    @JvmStatic
                    fun ofContentParams(contentParams: List<InputContentParam>) =
                        Input(contentParams = contentParams.toImmutable())
                }

                /**
                 * An interface that defines how to map each variant of [Input] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T = unknown(JsonValue.from(string))

                    fun visitContentParams(contentParams: List<InputContentParam>): T =
                        unknown(JsonValue.from(contentParams))

                    /**
                     * Maps an unknown variant of [Input] to a value of type [T].
                     *
                     * An instance of [Input] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Input")
                    }
                }

                internal class Deserializer : BaseDeserializer<Input>(Input::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Input {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, String::class.javaObjectType)?.let {
                                        Input(string = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<List<InputContentParam>>())
                                        ?.let { Input(contentParams = it, _json = json) },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants (e.g. deserializing from
                            // boolean).
                            0 -> Input(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<Input>(Input::class) {

                    override fun serialize(
                        value: Input,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.contentParams != null ->
                                generator.writeObject(value.contentParams)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Input")
                        }
                    }
                }
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Outcome &&
                    input == other.input &&
                    maxIterations == other.maxIterations &&
                    model == other.model &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(input, maxIterations, model, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Outcome{input=$input, maxIterations=$maxIterations, model=$model, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionInputSetOutcome &&
                outcome == other.outcome &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(outcome, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionInputSetOutcome{outcome=$outcome, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Responds to a pending MCP tool-call approval request. */
    class AgentSessionInputMcpApprovalRequestResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val requestId: JsonField<String>,
        private val response: JsonField<Response>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("request_id")
            @ExcludeMissing
            requestId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("response")
            @ExcludeMissing
            response: JsonField<Response> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(requestId, response, type, mutableMapOf())

        /**
         * The opaque approval ID from the required action. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun requestId(): java.util.Optional<String> = requestId.getOptional("request_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun requestIdOrThrow(): String = requestId.getRequired("request_id")

        /**
         * The user's decision for a pending MCP tool call. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun response(): java.util.Optional<Response> = response.getOptional("response")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun responseOrThrow(): Response = response.getRequired("response")

        /**
         * The type of the object. Always `agent.session.input.mcp_approval_request_result`. The
         * schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.input.mcp_approval_request_result")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [requestId].
         *
         * Unlike [requestId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("request_id") @ExcludeMissing fun _requestId(): JsonField<String> = requestId

        /**
         * Returns the raw JSON value of [response].
         *
         * Unlike [response], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("response") @ExcludeMissing fun _response(): JsonField<Response> = response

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
                "request_id" to this.requestId,
                "response" to this.response,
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
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionInputMcpApprovalRequestResult].
             *
             * The following fields are required:
             * ```java
             * .requestId()
             * .response()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionInputMcpApprovalRequestResult]. */
        class Builder internal constructor() {

            private var requestId: JsonField<String>? = null
            private var response: JsonField<Response>? = null
            private var type: JsonValue =
                JsonValue.from("agent.session.input.mcp_approval_request_result")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionInputMcpApprovalRequestResult: AgentSessionInputMcpApprovalRequestResult
            ) = apply {
                requestId = agentSessionInputMcpApprovalRequestResult.requestId
                response = agentSessionInputMcpApprovalRequestResult.response
                type = agentSessionInputMcpApprovalRequestResult.type
                additionalProperties =
                    agentSessionInputMcpApprovalRequestResult.additionalProperties.toMutableMap()
            }

            /** The opaque approval ID from the required action. */
            fun requestId(requestId: String) = requestId(JsonField.of(requestId))

            /**
             * Sets [Builder.requestId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun requestId(requestId: JsonField<String>) = apply { this.requestId = requestId }

            /** The user's decision for a pending MCP tool call. */
            fun response(response: Response) = response(JsonField.of(response))

            /**
             * Sets [Builder.response] to an arbitrary JSON value.
             *
             * You should usually call [Builder.response] with a well-typed [Response] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun response(response: JsonField<Response>) = apply { this.response = response }

            /**
             * Alias for calling [response] with the following:
             * ```java
             * Response.builder()
             *     .decision(decision)
             *     .build()
             * ```
             */
            fun mcpToolCallResponse(decision: Response.Decision) =
                response(Response.builder().decision(decision).build())

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.input.mcp_approval_request_result")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [AgentSessionInputMcpApprovalRequestResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .requestId()
             * .response()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionInputMcpApprovalRequestResult =
                AgentSessionInputMcpApprovalRequestResult(
                    checkRequired("requestId", requestId),
                    checkRequired("response", response),
                    type,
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
        fun validate(): AgentSessionInputMcpApprovalRequestResult = apply {
            if (validated) {
                return@apply
            }

            requestIdOrThrow()
            responseOrThrow().validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (requestId.asKnown().isPresent) 1 else 0) +
                (response.asKnown().getOrNull()?.validity() ?: 0) +
                type.let {
                    if (it == JsonValue.from("agent.session.input.mcp_approval_request_result")) 1
                    else 0
                }

        /** The user's decision for a pending MCP tool call. */
        class Response
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val decision: JsonField<Decision>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("decision")
                @ExcludeMissing
                decision: JsonField<Decision> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(decision, type, mutableMapOf())

            /**
             * Cancel dismisses this request without cancelling the session or turn. The schema
             * requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun decision(): java.util.Optional<Decision> = decision.getOptional("decision")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun decisionOrThrow(): Decision = decision.getRequired("decision")

            /**
             * The type of the object. Always `mcp_tool_call`. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("mcp_tool_call")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Returns the raw JSON value of [decision].
             *
             * Unlike [decision], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("decision")
            @ExcludeMissing
            fun _decision(): JsonField<Decision> = decision

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "decision" to this.decision,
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
                 * Returns a mutable builder for constructing an instance of [Response].
                 *
                 * The following fields are required:
                 * ```java
                 * .decision()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Response]. */
            class Builder internal constructor() {

                private var decision: JsonField<Decision>? = null
                private var type: JsonValue = JsonValue.from("mcp_tool_call")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(response: Response) = apply {
                    decision = response.decision
                    type = response.type
                    additionalProperties = response.additionalProperties.toMutableMap()
                }

                /** Cancel dismisses this request without cancelling the session or turn. */
                fun decision(decision: Decision) = decision(JsonField.of(decision))

                /**
                 * Sets [Builder.decision] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.decision] with a well-typed [Decision] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun decision(decision: JsonField<Decision>) = apply { this.decision = decision }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("mcp_tool_call")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Response].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .decision()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Response =
                    Response(
                        checkRequired("decision", decision),
                        type,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Response = apply {
                if (validated) {
                    return@apply
                }

                decisionOrThrow().validate()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (decision.asKnown().getOrNull()?.validity() ?: 0) +
                    type.let { if (it == JsonValue.from("mcp_tool_call")) 1 else 0 }

            /** Cancel dismisses this request without cancelling the session or turn. */
            class Decision @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val APPROVE = of("approve")

                    @JvmField val DENY = of("deny")

                    @JvmField val CANCEL = of("cancel")

                    @JvmStatic fun of(value: String) = Decision(JsonField.of(value))
                }

                /** An enum containing [Decision]'s known values. */
                enum class Known {
                    APPROVE,
                    DENY,
                    CANCEL,
                }

                /**
                 * An enum containing [Decision]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Decision] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    APPROVE,
                    DENY,
                    CANCEL,
                    /**
                     * An enum member indicating that [Decision] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        APPROVE -> Value.APPROVE
                        DENY -> Value.DENY
                        CANCEL -> Value.CANCEL
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        APPROVE -> Known.APPROVE
                        DENY -> Known.DENY
                        CANCEL -> Known.CANCEL
                        else -> throw OpenAIInvalidDataException("Unknown Decision: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Decision = apply {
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

                    return other is Decision && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Response &&
                    decision == other.decision &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(decision, type, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Response{decision=$decision, type=$type, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionInputMcpApprovalRequestResult &&
                requestId == other.requestId &&
                response == other.response &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(requestId, response, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionInputMcpApprovalRequestResult{requestId=$requestId, response=$response, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Responds to a pending Computer Use approval request. */
    class AgentSessionInputComputerUseApprovalRequestResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val requestId: JsonField<String>,
        private val response: JsonField<Response>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("request_id")
            @ExcludeMissing
            requestId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("response")
            @ExcludeMissing
            response: JsonField<Response> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(requestId, response, type, mutableMapOf())

        /**
         * The registered request ID from the required action. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun requestId(): java.util.Optional<String> = requestId.getOptional("request_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun requestIdOrThrow(): String = requestId.getRequired("request_id")

        /**
         * The response for this request type. The schema requires this property. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun response(): java.util.Optional<Response> = response.getOptional("response")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun responseOrThrow(): Response = response.getRequired("response")

        /**
         * The type of the object. Always
         * `agent.session.input.computer_use_approval_request_result`. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw ==
                    JsonValue.from("agent.session.input.computer_use_approval_request_result")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [requestId].
         *
         * Unlike [requestId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("request_id") @ExcludeMissing fun _requestId(): JsonField<String> = requestId

        /**
         * Returns the raw JSON value of [response].
         *
         * Unlike [response], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("response") @ExcludeMissing fun _response(): JsonField<Response> = response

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
                "request_id" to this.requestId,
                "response" to this.response,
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
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionInputComputerUseApprovalRequestResult].
             *
             * The following fields are required:
             * ```java
             * .requestId()
             * .response()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionInputComputerUseApprovalRequestResult]. */
        class Builder internal constructor() {

            private var requestId: JsonField<String>? = null
            private var response: JsonField<Response>? = null
            private var type: JsonValue =
                JsonValue.from("agent.session.input.computer_use_approval_request_result")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(
                agentSessionInputComputerUseApprovalRequestResult:
                    AgentSessionInputComputerUseApprovalRequestResult
            ) = apply {
                requestId = agentSessionInputComputerUseApprovalRequestResult.requestId
                response = agentSessionInputComputerUseApprovalRequestResult.response
                type = agentSessionInputComputerUseApprovalRequestResult.type
                additionalProperties =
                    agentSessionInputComputerUseApprovalRequestResult.additionalProperties
                        .toMutableMap()
            }

            /** The registered request ID from the required action. */
            fun requestId(requestId: String) = requestId(JsonField.of(requestId))

            /**
             * Sets [Builder.requestId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun requestId(requestId: JsonField<String>) = apply { this.requestId = requestId }

            /** The response for this request type. */
            fun response(response: Response) = response(JsonField.of(response))

            /**
             * Sets [Builder.response] to an arbitrary JSON value.
             *
             * You should usually call [Builder.response] with a well-typed [Response] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun response(response: JsonField<Response>) = apply { this.response = response }

            /**
             * Alias for calling [response] with
             * `Response.ofAgentBrowserAuthenticationSubmitParam(agentBrowserAuthenticationSubmitParam)`.
             */
            fun response(
                agentBrowserAuthenticationSubmitParam: AgentBrowserAuthenticationSubmitParam
            ) =
                response(
                    Response.ofAgentBrowserAuthenticationSubmitParam(
                        agentBrowserAuthenticationSubmitParam
                    )
                )

            /**
             * Alias for calling [response] with the following:
             * ```java
             * AgentBrowserAuthenticationSubmitParam.builder()
             *     .fields(fields)
             *     .build()
             * ```
             */
            fun agentBrowserAuthenticationSubmitParamResponse(
                fields: List<AgentBrowserAuthenticationSubmitParam.Field>
            ) = response(AgentBrowserAuthenticationSubmitParam.builder().fields(fields).build())

            /**
             * Alias for calling [response] with
             * `Response.ofAgentBrowserAuthenticationCancelParam(agentBrowserAuthenticationCancelParam)`.
             */
            fun response(
                agentBrowserAuthenticationCancelParam: AgentBrowserAuthenticationCancelParam
            ) =
                response(
                    Response.ofAgentBrowserAuthenticationCancelParam(
                        agentBrowserAuthenticationCancelParam
                    )
                )

            /**
             * Alias for calling [response] with
             * `Response.ofBrowserOriginAccess(browserOriginAccess)`.
             */
            fun response(browserOriginAccess: AgentBrowserOriginAccessParam) =
                response(Response.ofBrowserOriginAccess(browserOriginAccess))

            /**
             * Alias for calling [response] with the following:
             * ```java
             * AgentBrowserOriginAccessParam.builder()
             *     .decision(decision)
             *     .build()
             * ```
             */
            fun browserOriginAccessResponse(decision: AgentBrowserOriginAccessParam.Decision) =
                response(AgentBrowserOriginAccessParam.builder().decision(decision).build())

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.input.computer_use_approval_request_result")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [AgentSessionInputComputerUseApprovalRequestResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .requestId()
             * .response()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionInputComputerUseApprovalRequestResult =
                AgentSessionInputComputerUseApprovalRequestResult(
                    checkRequired("requestId", requestId),
                    checkRequired("response", response),
                    type,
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
        fun validate(): AgentSessionInputComputerUseApprovalRequestResult = apply {
            if (validated) {
                return@apply
            }

            requestIdOrThrow()
            responseOrThrow().validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (requestId.asKnown().isPresent) 1 else 0) +
                (response.asKnown().getOrNull()?.validity() ?: 0) +
                type.let {
                    if (
                        it ==
                            JsonValue.from(
                                "agent.session.input.computer_use_approval_request_result"
                            )
                    )
                        1
                    else 0
                }

        /** The response for this request type. */
        @JsonDeserialize(using = Response.Deserializer::class)
        @JsonSerialize(using = Response.Serializer::class)
        class Response
        private constructor(
            private val agentBrowserAuthenticationSubmitParam:
                AgentBrowserAuthenticationSubmitParam? =
                null,
            private val agentBrowserAuthenticationCancelParam:
                AgentBrowserAuthenticationCancelParam? =
                null,
            private val browserOriginAccess: AgentBrowserOriginAccessParam? = null,
            private val _json: JsonValue? = null,
        ) {

            fun agentBrowserAuthenticationSubmitParam():
                Optional<AgentBrowserAuthenticationSubmitParam> =
                Optional.ofNullable(agentBrowserAuthenticationSubmitParam)

            fun agentBrowserAuthenticationCancelParam():
                Optional<AgentBrowserAuthenticationCancelParam> =
                Optional.ofNullable(agentBrowserAuthenticationCancelParam)

            fun browserOriginAccess(): Optional<AgentBrowserOriginAccessParam> =
                Optional.ofNullable(browserOriginAccess)

            fun isAgentBrowserAuthenticationSubmitParam(): Boolean =
                agentBrowserAuthenticationSubmitParam != null

            fun isAgentBrowserAuthenticationCancelParam(): Boolean =
                agentBrowserAuthenticationCancelParam != null

            fun isBrowserOriginAccess(): Boolean = browserOriginAccess != null

            fun asAgentBrowserAuthenticationSubmitParam(): AgentBrowserAuthenticationSubmitParam =
                agentBrowserAuthenticationSubmitParam.getOrThrow(
                    "agentBrowserAuthenticationSubmitParam"
                )

            fun asAgentBrowserAuthenticationCancelParam(): AgentBrowserAuthenticationCancelParam =
                agentBrowserAuthenticationCancelParam.getOrThrow(
                    "agentBrowserAuthenticationCancelParam"
                )

            fun asBrowserOriginAccess(): AgentBrowserOriginAccessParam =
                browserOriginAccess.getOrThrow("browserOriginAccess")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.openai.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = response.accept(new Response.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitAgentBrowserAuthenticationSubmitParam(AgentBrowserAuthenticationSubmitParam agentBrowserAuthenticationSubmitParam) {
             *         return Optional.of(agentBrowserAuthenticationSubmitParam.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    agentBrowserAuthenticationSubmitParam != null ->
                        visitor.visitAgentBrowserAuthenticationSubmitParam(
                            agentBrowserAuthenticationSubmitParam
                        )
                    agentBrowserAuthenticationCancelParam != null ->
                        visitor.visitAgentBrowserAuthenticationCancelParam(
                            agentBrowserAuthenticationCancelParam
                        )
                    browserOriginAccess != null ->
                        visitor.visitBrowserOriginAccess(browserOriginAccess)
                    else -> visitor.unknown(_json)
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
            fun validate(): Response = apply {
                if (validated) {
                    return@apply
                }

                when {
                    agentBrowserAuthenticationSubmitParam != null ->
                        agentBrowserAuthenticationSubmitParam.validate()
                    agentBrowserAuthenticationCancelParam != null ->
                        agentBrowserAuthenticationCancelParam.validate()
                    browserOriginAccess != null -> browserOriginAccess.validate()
                    else -> throw OpenAIInvalidDataException("Unknown Response")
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                when {
                    agentBrowserAuthenticationSubmitParam != null ->
                        agentBrowserAuthenticationSubmitParam.validity()
                    agentBrowserAuthenticationCancelParam != null ->
                        agentBrowserAuthenticationCancelParam.validity()
                    browserOriginAccess != null -> browserOriginAccess.validity()
                    else -> 0
                }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Response &&
                    agentBrowserAuthenticationSubmitParam ==
                        other.agentBrowserAuthenticationSubmitParam &&
                    agentBrowserAuthenticationCancelParam ==
                        other.agentBrowserAuthenticationCancelParam &&
                    browserOriginAccess == other.browserOriginAccess &&
                    (agentBrowserAuthenticationSubmitParam != null ||
                        agentBrowserAuthenticationCancelParam != null ||
                        browserOriginAccess != null ||
                        _json == other._json)
            }

            override fun hashCode(): Int =
                if (
                    agentBrowserAuthenticationSubmitParam == null &&
                        agentBrowserAuthenticationCancelParam == null &&
                        browserOriginAccess == null
                )
                    Objects.hash(_json)
                else
                    Objects.hash(
                        agentBrowserAuthenticationSubmitParam,
                        agentBrowserAuthenticationCancelParam,
                        browserOriginAccess,
                    )

            override fun toString(): String =
                when {
                    agentBrowserAuthenticationSubmitParam != null ->
                        "Response{agentBrowserAuthenticationSubmitParam=$agentBrowserAuthenticationSubmitParam}"
                    agentBrowserAuthenticationCancelParam != null ->
                        "Response{agentBrowserAuthenticationCancelParam=$agentBrowserAuthenticationCancelParam}"
                    browserOriginAccess != null ->
                        "Response{browserOriginAccess=$browserOriginAccess}"
                    _json != null -> "Response{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Response")
                }

            companion object {

                @JvmStatic
                fun ofAgentBrowserAuthenticationSubmitParam(
                    agentBrowserAuthenticationSubmitParam: AgentBrowserAuthenticationSubmitParam
                ) =
                    Response(
                        agentBrowserAuthenticationSubmitParam =
                            agentBrowserAuthenticationSubmitParam
                    )

                @JvmStatic
                fun ofAgentBrowserAuthenticationCancelParam(
                    agentBrowserAuthenticationCancelParam: AgentBrowserAuthenticationCancelParam
                ) =
                    Response(
                        agentBrowserAuthenticationCancelParam =
                            agentBrowserAuthenticationCancelParam
                    )

                @JvmStatic
                fun ofBrowserOriginAccess(browserOriginAccess: AgentBrowserOriginAccessParam) =
                    Response(browserOriginAccess = browserOriginAccess)
            }

            /**
             * An interface that defines how to map each variant of [Response] to a value of type
             * [T].
             */
            interface Visitor<out T> {

                fun visitAgentBrowserAuthenticationSubmitParam(
                    agentBrowserAuthenticationSubmitParam: AgentBrowserAuthenticationSubmitParam
                ): T = unknown(JsonValue.from(agentBrowserAuthenticationSubmitParam))

                fun visitAgentBrowserAuthenticationCancelParam(
                    agentBrowserAuthenticationCancelParam: AgentBrowserAuthenticationCancelParam
                ): T = unknown(JsonValue.from(agentBrowserAuthenticationCancelParam))

                fun visitBrowserOriginAccess(
                    browserOriginAccess: AgentBrowserOriginAccessParam
                ): T = unknown(JsonValue.from(browserOriginAccess))

                /**
                 * Maps an unknown variant of [Response] to a value of type [T].
                 *
                 * An instance of [Response] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown Response")
                }
            }

            internal class Deserializer : BaseDeserializer<Response>(Response::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Response {
                    val json = JsonValue.fromJsonNode(node)
                    val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                    when (type) {
                        "browser_authentication" -> {
                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(
                                                node,
                                                AgentBrowserAuthenticationSubmitParam::class
                                                    .javaObjectType,
                                            )
                                            ?.let {
                                                Response(
                                                    agentBrowserAuthenticationSubmitParam = it,
                                                    _json = json,
                                                )
                                            },
                                        tryDeserialize(
                                                node,
                                                AgentBrowserAuthenticationCancelParam::class
                                                    .javaObjectType,
                                            )
                                            ?.let {
                                                Response(
                                                    agentBrowserAuthenticationCancelParam = it,
                                                    _json = json,
                                                )
                                            },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Response(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                        "browser_origin_access" -> {
                            return tryDeserialize(
                                    node,
                                    AgentBrowserOriginAccessParam::class.javaObjectType,
                                )
                                ?.let { Response(browserOriginAccess = it, _json = json) }
                                ?: Response(_json = json)
                        }
                    }

                    return Response(_json = json)
                }
            }

            internal class Serializer : BaseSerializer<Response>(Response::class) {

                override fun serialize(
                    value: Response,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.agentBrowserAuthenticationSubmitParam != null ->
                            generator.writeObject(value.agentBrowserAuthenticationSubmitParam)
                        value.agentBrowserAuthenticationCancelParam != null ->
                            generator.writeObject(value.agentBrowserAuthenticationCancelParam)
                        value.browserOriginAccess != null ->
                            generator.writeObject(value.browserOriginAccess)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Response")
                    }
                }
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionInputComputerUseApprovalRequestResult &&
                requestId == other.requestId &&
                response == other.response &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(requestId, response, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionInputComputerUseApprovalRequestResult{requestId=$requestId, response=$response, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Adds one or more user messages and starts a turn. */
    class AgentSessionInputMessage
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val input: JsonField<List<AgentSessionInputMessageParam>>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("input")
            @ExcludeMissing
            input: JsonField<List<AgentSessionInputMessageParam>> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(input.map { it.toImmutable() }, type, mutableMapOf())

        /**
         * The user messages to add to the session. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun input(): java.util.Optional<List<AgentSessionInputMessageParam>> =
            input.getOptional("input")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun inputOrThrow(): List<AgentSessionInputMessageParam> = input.getRequired("input")

        /**
         * The type of the object. Always `agent.session.input.message`. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.input.message")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * Returns the raw JSON value of [input].
         *
         * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("input")
        @ExcludeMissing
        fun _input(): JsonField<List<AgentSessionInputMessageParam>> = input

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
            collectAllProperties(additionalProperties, "input" to this.input, "type" to this.type)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AgentSessionInputMessage].
             *
             * The following fields are required:
             * ```java
             * .input()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionInputMessage]. */
        class Builder internal constructor() {

            private var input: JsonField<MutableList<AgentSessionInputMessageParam>>? = null
            private var type: JsonValue = JsonValue.from("agent.session.input.message")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agentSessionInputMessage: AgentSessionInputMessage) = apply {
                input = agentSessionInputMessage.input.map { it.toMutableList() }
                type = agentSessionInputMessage.type
                additionalProperties = agentSessionInputMessage.additionalProperties.toMutableMap()
            }

            /** The user messages to add to the session. */
            fun input(input: List<AgentSessionInputMessageParam>) = input(JsonField.of(input))

            /**
             * Sets [Builder.input] to an arbitrary JSON value.
             *
             * You should usually call [Builder.input] with a well-typed
             * `List<AgentSessionInputMessageParam>` value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun input(input: JsonField<List<AgentSessionInputMessageParam>>) = apply {
                this.input = input.map { it.toMutableList() }
            }

            /**
             * Adds a single [AgentSessionInputMessageParam] to [Builder.input].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInput(input: AgentSessionInputMessageParam) = apply {
                this.input =
                    (this.input ?: JsonField.of(mutableListOf())).also {
                        checkKnown("input", it).add(input)
                    }
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.input.message")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [AgentSessionInputMessage].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .input()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionInputMessage =
                AgentSessionInputMessage(
                    checkRequired("input", input).map { it.toImmutable() },
                    type,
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
        fun validate(): AgentSessionInputMessage = apply {
            if (validated) {
                return@apply
            }

            inputOrThrow().forEach { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (input.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                type.let { if (it == JsonValue.from("agent.session.input.message")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionInputMessage &&
                input == other.input &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(input, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionInputMessage{input=$input, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Submits the result of a function call. */
    class AgentSessionInputToolResult
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val callId: JsonField<String>,
        private val success: JsonField<Boolean>,
        private val turnId: JsonField<String>,
        private val type: JsonValue,
        private val error: JsonField<String>,
        private val output: JsonField<AgentFunctionCallOutputParam>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("call_id") @ExcludeMissing callId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("error") @ExcludeMissing error: JsonField<String> = JsonMissing.of(),
            @JsonProperty("output")
            @ExcludeMissing
            output: JsonField<AgentFunctionCallOutputParam> = JsonMissing.of(),
        ) : this(callId, success, turnId, type, error, output, mutableMapOf())

        /**
         * The ID of the function call. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun callId(): java.util.Optional<String> = callId.getOptional("call_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun callIdOrThrow(): String = callId.getRequired("call_id")

        /**
         * Whether the function call succeeded. The schema requires this property. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun success(): java.util.Optional<Boolean> = success.getOptional("success")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun successOrThrow(): Boolean = success.getRequired("success")

        /**
         * The ID of the turn that requested the function call. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun turnId(): java.util.Optional<String> = turnId.getOptional("turn_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun turnIdOrThrow(): String = turnId.getRequired("turn_id")

        /**
         * The type of the object. Always `agent.session.input.tool_result`. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("agent.session.input.tool_result")) ->
                    throw OpenAIInvalidDataException("`type` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

        /**
         * The error message when the call failed. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun error(): java.util.Optional<String> = error.getOptional("error")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun errorOrThrow(): String = error.getRequired("error")

        /**
         * The function result when the call succeeded. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun output(): java.util.Optional<AgentFunctionCallOutputParam> =
            output.getOptional("output")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outputOrThrow(): AgentFunctionCallOutputParam = output.getRequired("output")

        /**
         * Returns the raw JSON value of [callId].
         *
         * Unlike [callId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("call_id") @ExcludeMissing fun _callId(): JsonField<String> = callId

        /**
         * Returns the raw JSON value of [success].
         *
         * Unlike [success], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("success") @ExcludeMissing fun _success(): JsonField<Boolean> = success

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [error].
         *
         * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<String> = error

        /**
         * Returns the raw JSON value of [output].
         *
         * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("output")
        @ExcludeMissing
        fun _output(): JsonField<AgentFunctionCallOutputParam> = output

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
                "call_id" to this.callId,
                "success" to this.success,
                "turn_id" to this.turnId,
                "type" to this.type,
                "error" to this.error,
                "output" to this.output,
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
             * Returns a mutable builder for constructing an instance of
             * [AgentSessionInputToolResult].
             *
             * The following fields are required:
             * ```java
             * .callId()
             * .success()
             * .turnId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AgentSessionInputToolResult]. */
        class Builder internal constructor() {

            private var callId: JsonField<String>? = null
            private var success: JsonField<Boolean>? = null
            private var turnId: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("agent.session.input.tool_result")
            private var error: JsonField<String> = JsonMissing.of()
            private var output: JsonField<AgentFunctionCallOutputParam> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agentSessionInputToolResult: AgentSessionInputToolResult) = apply {
                callId = agentSessionInputToolResult.callId
                success = agentSessionInputToolResult.success
                turnId = agentSessionInputToolResult.turnId
                type = agentSessionInputToolResult.type
                error = agentSessionInputToolResult.error
                output = agentSessionInputToolResult.output
                additionalProperties =
                    agentSessionInputToolResult.additionalProperties.toMutableMap()
            }

            /** The ID of the function call. */
            fun callId(callId: String) = callId(JsonField.of(callId))

            /**
             * Sets [Builder.callId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.callId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun callId(callId: JsonField<String>) = apply { this.callId = callId }

            /** Whether the function call succeeded. */
            fun success(success: Boolean) = success(JsonField.of(success))

            /**
             * Sets [Builder.success] to an arbitrary JSON value.
             *
             * You should usually call [Builder.success] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun success(success: JsonField<Boolean>) = apply { this.success = success }

            /** The ID of the turn that requested the function call. */
            fun turnId(turnId: String) = turnId(JsonField.of(turnId))

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("agent.session.input.tool_result")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** The error message when the call failed. */
            fun error(error: String?) = error(JsonField.ofNullable(error))

            /** Alias for calling [Builder.error] with `error.orElse(null)`. */
            fun error(error: Optional<String>) = error(error.getOrNull())

            /**
             * Sets [Builder.error] to an arbitrary JSON value.
             *
             * You should usually call [Builder.error] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun error(error: JsonField<String>) = apply { this.error = error }

            /** The function result when the call succeeded. */
            fun output(output: AgentFunctionCallOutputParam?) = output(JsonField.ofNullable(output))

            /** Alias for calling [Builder.output] with `output.orElse(null)`. */
            fun output(output: Optional<AgentFunctionCallOutputParam>) = output(output.getOrNull())

            /**
             * Sets [Builder.output] to an arbitrary JSON value.
             *
             * You should usually call [Builder.output] with a well-typed
             * [AgentFunctionCallOutputParam] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun output(output: JsonField<AgentFunctionCallOutputParam>) = apply {
                this.output = output
            }

            /** Alias for calling [output] with `AgentFunctionCallOutputParam.ofString(string)`. */
            fun output(string: String) = output(AgentFunctionCallOutputParam.ofString(string))

            /**
             * Alias for calling [output] with
             * `AgentFunctionCallOutputParam.ofInputContentParams(inputContentParams)`.
             */
            fun outputOfInputContentParams(inputContentParams: List<InputContentParam>) =
                output(AgentFunctionCallOutputParam.ofInputContentParams(inputContentParams))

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
             * Returns an immutable instance of [AgentSessionInputToolResult].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .callId()
             * .success()
             * .turnId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AgentSessionInputToolResult =
                AgentSessionInputToolResult(
                    checkRequired("callId", callId),
                    checkRequired("success", success),
                    checkRequired("turnId", turnId),
                    type,
                    error,
                    output,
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
        fun validate(): AgentSessionInputToolResult = apply {
            if (validated) {
                return@apply
            }

            callIdOrThrow()
            successOrThrow()
            turnIdOrThrow()
            typeOrThrow()
            error()
            output().ifPresent { it.validate() }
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
        internal fun validity(): Int =
            (if (callId.asKnown().isPresent) 1 else 0) +
                (if (success.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("agent.session.input.tool_result")) 1 else 0 } +
                (if (error.asKnown().isPresent) 1 else 0) +
                (output.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AgentSessionInputToolResult &&
                callId == other.callId &&
                success == other.success &&
                turnId == other.turnId &&
                type == other.type &&
                error == other.error &&
                output == other.output &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(callId, success, turnId, type, error, output, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AgentSessionInputToolResult{callId=$callId, success=$success, turnId=$turnId, type=$type, error=$error, output=$output, additionalProperties=$additionalProperties}"
    }
}
