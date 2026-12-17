// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Input to queue for a continuation of the response. Uses the same string or input-item shape as
 * `response.create.input`, with a non-empty array when supplying input items.
 *
 * Steering accepts only messages with the `user` role. Each message may contain only `type`,
 * `role`, and `content`, with `content` as a string or an array of `input_text`, `input_image`, and
 * `input_file` parts. The optional `type` must be `message`. Other roles, tool outputs, and item
 * types are not supported for steering.
 */
@JsonDeserialize(using = BetaResponseSteerInput.Deserializer::class)
@JsonSerialize(using = BetaResponseSteerInput.Serializer::class)
class BetaResponseSteerInput
private constructor(
    private val text: String? = null,
    private val responseSteerInputItemList: List<ResponseSteerInputItem>? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input, equivalent to a message with the `user` role. */
    fun text(): Optional<String> = Optional.ofNullable(text)

    /** A non-empty list of message inputs to queue for the response. */
    fun responseSteerInputItemList(): Optional<List<ResponseSteerInputItem>> =
        Optional.ofNullable(responseSteerInputItemList)

    fun isText(): Boolean = text != null

    fun isResponseSteerInputItemList(): Boolean = responseSteerInputItemList != null

    /** A text input, equivalent to a message with the `user` role. */
    fun asText(): String = text.getOrThrow("text")

    /** A non-empty list of message inputs to queue for the response. */
    fun asResponseSteerInputItemList(): List<ResponseSteerInputItem> =
        responseSteerInputItemList.getOrThrow("responseSteerInputItemList")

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
     * Optional<String> result = betaResponseSteerInput.accept(new BetaResponseSteerInput.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitText(String text) {
     *         return Optional.of(text.toString());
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
            text != null -> visitor.visitText(text)
            responseSteerInputItemList != null ->
                visitor.visitResponseSteerInputItemList(responseSteerInputItemList)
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
    fun validate(): BetaResponseSteerInput = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitText(text: String) {}

                override fun visitResponseSteerInputItemList(
                    responseSteerInputItemList: List<ResponseSteerInputItem>
                ) {
                    responseSteerInputItemList.forEach { it.validate() }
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
                override fun visitText(text: String) = 1

                override fun visitResponseSteerInputItemList(
                    responseSteerInputItemList: List<ResponseSteerInputItem>
                ) = responseSteerInputItemList.sumOf { it.validity().toInt() }

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseSteerInput &&
            text == other.text &&
            responseSteerInputItemList == other.responseSteerInputItemList &&
            (text != null || responseSteerInputItemList != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (text == null && responseSteerInputItemList == null) Objects.hash(_json)
        else Objects.hash(text, responseSteerInputItemList)

    override fun toString(): String =
        when {
            text != null -> "BetaResponseSteerInput{text=$text}"
            responseSteerInputItemList != null ->
                "BetaResponseSteerInput{responseSteerInputItemList=$responseSteerInputItemList}"
            _json != null -> "BetaResponseSteerInput{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponseSteerInput")
        }

    companion object {

        /** A text input, equivalent to a message with the `user` role. */
        @JvmStatic fun ofText(text: String) = BetaResponseSteerInput(text = text)

        /** A non-empty list of message inputs to queue for the response. */
        @JvmStatic
        fun ofResponseSteerInputItemList(responseSteerInputItemList: List<ResponseSteerInputItem>) =
            BetaResponseSteerInput(
                responseSteerInputItemList = responseSteerInputItemList.toImmutable()
            )
    }

    /**
     * An interface that defines how to map each variant of [BetaResponseSteerInput] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** A text input, equivalent to a message with the `user` role. */
        fun visitText(text: String): T = unknown(JsonValue.from(text))

        /** A non-empty list of message inputs to queue for the response. */
        fun visitResponseSteerInputItemList(
            responseSteerInputItemList: List<ResponseSteerInputItem>
        ): T = unknown(JsonValue.from(responseSteerInputItemList))

        /**
         * Maps an unknown variant of [BetaResponseSteerInput] to a value of type [T].
         *
         * An instance of [BetaResponseSteerInput] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponseSteerInput")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponseSteerInput>(BetaResponseSteerInput::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponseSteerInput {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, String::class.javaObjectType)?.let {
                            BetaResponseSteerInput(text = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<List<ResponseSteerInputItem>>())?.let {
                            BetaResponseSteerInput(responseSteerInputItemList = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> BetaResponseSteerInput(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponseSteerInput>(BetaResponseSteerInput::class) {

        override fun serialize(
            value: BetaResponseSteerInput,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.text != null -> generator.writeObject(value.text)
                value.responseSteerInputItemList != null ->
                    generator.writeObject(value.responseSteerInputItemList)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponseSteerInput")
            }
        }
    }

    /**
     * `response.steer` currently accepts only user messages. The function output variant is
     * reserved for future use. Send tool results, including audio, with `response.create`.
     */
    @JsonDeserialize(using = ResponseSteerInputItem.Deserializer::class)
    @JsonSerialize(using = ResponseSteerInputItem.Serializer::class)
    class ResponseSteerInputItem
    private constructor(
        private val message: Message? = null,
        private val functionCallOutput: FunctionCallOutput? = null,
        private val _json: JsonValue? = null,
    ) {

        fun message(): Optional<Message> = Optional.ofNullable(message)

        /** The output of a function tool call. */
        fun functionCallOutput(): Optional<FunctionCallOutput> =
            Optional.ofNullable(functionCallOutput)

        fun isMessage(): Boolean = message != null

        fun isFunctionCallOutput(): Boolean = functionCallOutput != null

        fun asMessage(): Message = message.getOrThrow("message")

        /** The output of a function tool call. */
        fun asFunctionCallOutput(): FunctionCallOutput =
            functionCallOutput.getOrThrow("functionCallOutput")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.openai.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = responseSteerInputItem.accept(new ResponseSteerInputItem.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitMessage(Message message) {
         *         return Optional.of(message.toString());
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                message != null -> visitor.visitMessage(message)
                functionCallOutput != null -> visitor.visitFunctionCallOutput(functionCallOutput)
                else -> visitor.unknown(_json)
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
        fun validate(): ResponseSteerInputItem = apply {
            if (validated) {
                return@apply
            }

            when {
                message != null -> message.validate()
                functionCallOutput != null -> functionCallOutput.validate()
                else -> throw OpenAIInvalidDataException("Unknown ResponseSteerInputItem")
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
                message != null -> message.validity()
                functionCallOutput != null -> functionCallOutput.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ResponseSteerInputItem &&
                message == other.message &&
                functionCallOutput == other.functionCallOutput &&
                (message != null || functionCallOutput != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (message == null && functionCallOutput == null) Objects.hash(_json)
            else Objects.hash(message, functionCallOutput)

        override fun toString(): String =
            when {
                message != null -> "ResponseSteerInputItem{message=$message}"
                functionCallOutput != null ->
                    "ResponseSteerInputItem{functionCallOutput=$functionCallOutput}"
                _json != null -> "ResponseSteerInputItem{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid ResponseSteerInputItem")
            }

        companion object {

            @JvmStatic fun ofMessage(message: Message) = ResponseSteerInputItem(message = message)

            /** The output of a function tool call. */
            @JvmStatic
            fun ofFunctionCallOutput(functionCallOutput: FunctionCallOutput) =
                ResponseSteerInputItem(functionCallOutput = functionCallOutput)
        }

        /**
         * An interface that defines how to map each variant of [ResponseSteerInputItem] to a value
         * of type [T].
         */
        interface Visitor<out T> {

            fun visitMessage(message: Message): T = unknown(JsonValue.from(message))

            /** The output of a function tool call. */
            fun visitFunctionCallOutput(functionCallOutput: FunctionCallOutput): T =
                unknown(JsonValue.from(functionCallOutput))

            /**
             * Maps an unknown variant of [ResponseSteerInputItem] to a value of type [T].
             *
             * An instance of [ResponseSteerInputItem] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown ResponseSteerInputItem")
            }
        }

        internal class Deserializer :
            BaseDeserializer<ResponseSteerInputItem>(ResponseSteerInputItem::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): ResponseSteerInputItem {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "message" -> {
                        return tryDeserialize(node, Message::class.javaObjectType)?.let {
                            ResponseSteerInputItem(message = it, _json = json)
                        } ?: ResponseSteerInputItem(_json = json)
                    }
                    "function_call_output" -> {
                        return tryDeserialize(node, FunctionCallOutput::class.javaObjectType)?.let {
                            ResponseSteerInputItem(functionCallOutput = it, _json = json)
                        } ?: ResponseSteerInputItem(_json = json)
                    }
                }

                return ResponseSteerInputItem(_json = json)
            }
        }

        internal class Serializer :
            BaseSerializer<ResponseSteerInputItem>(ResponseSteerInputItem::class) {

            override fun serialize(
                value: ResponseSteerInputItem,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.message != null -> generator.writeObject(value.message)
                    value.functionCallOutput != null ->
                        generator.writeObject(value.functionCallOutput)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid ResponseSteerInputItem")
                }
            }
        }

        class Message
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val content: JsonField<Content>,
            private val role: JsonValue,
            private val type: JsonValue,
            private val id: JsonField<String>,
            private val agent: JsonField<Agent>,
            private val status: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("content")
                @ExcludeMissing
                content: JsonField<Content> = JsonMissing.of(),
                @JsonProperty("role") @ExcludeMissing role: JsonValue = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
                @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
            ) : this(content, role, type, id, agent, status, mutableMapOf())

            /**
             * The message content, as an array of content parts. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun content(): java.util.Optional<Content> = content.getOptional("content")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun contentOrThrow(): Content = content.getRequired("content")

            /**
             * The message role. Always `user`. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun role(): java.util.Optional<JsonValue> {
                val raw = role
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("user")) ->
                        throw OpenAIInvalidDataException("`role` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun roleOrThrow(): JsonValue = role().orElseGet { role.getRequired("role") }

            @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<JsonValue> = role

            /**
             * The item type. Always `message`. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("message")) ->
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
             * The unique ID of this message item. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun id(): java.util.Optional<String> = id.getOptional("id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun idOrThrow(): String = id.getRequired("id")

            /**
             * The agent that produced this item. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun agent(): java.util.Optional<Agent> = agent.getOptional("agent")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun agentOrThrow(): Agent = agent.getRequired("agent")

            /**
             * The status of the message item. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun status(): java.util.Optional<String> = status.getOptional("status")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun statusOrThrow(): String = status.getRequired("status")

            /**
             * Returns the raw JSON value of [content].
             *
             * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<Content> = content

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [agent].
             *
             * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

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
                    "content" to this.content,
                    "role" to this.role,
                    "type" to this.type,
                    "id" to this.id,
                    "agent" to this.agent,
                    "status" to this.status,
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
                 * Returns a mutable builder for constructing an instance of [Message].
                 *
                 * The following fields are required:
                 * ```java
                 * .content()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Message]. */
            class Builder internal constructor() {

                private var content: JsonField<Content>? = null
                private var role: JsonValue = JsonValue.from("user")
                private var type: JsonValue = JsonValue.from("message")
                private var id: JsonField<String> = JsonMissing.of()
                private var agent: JsonField<Agent> = JsonMissing.of()
                private var status: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(message: Message) = apply {
                    content = message.content
                    role = message.role
                    type = message.type
                    id = message.id
                    agent = message.agent
                    status = message.status
                    additionalProperties = message.additionalProperties.toMutableMap()
                }

                /** The message content, as an array of content parts. */
                fun content(content: Content) = content(JsonField.of(content))

                /**
                 * Sets [Builder.content] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.content] with a well-typed [Content] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun content(content: JsonField<Content>) = apply { this.content = content }

                /**
                 * Alias for calling [content] with
                 * `Content.ofBetaResponseSteerInputContents(betaResponseSteerInputContents)`.
                 */
                fun contentOfBetaResponseSteerInputContents(
                    betaResponseSteerInputContents: List<BetaResponseSteerInputContent>
                ) =
                    content(
                        Content.ofBetaResponseSteerInputContents(betaResponseSteerInputContents)
                    )

                /** Alias for calling [content] with `Content.ofString(string)`. */
                fun content(string: String) = content(Content.ofString(string))

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("user")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun role(role: JsonValue) = apply { this.role = role }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("message")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /** The unique ID of this message item. */
                fun id(id: String?) = id(JsonField.ofNullable(id))

                /** Alias for calling [Builder.id] with `id.orElse(null)`. */
                fun id(id: Optional<String>) = id(id.getOrNull())

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** The agent that produced this item. */
                fun agent(agent: Agent?) = agent(JsonField.ofNullable(agent))

                /** Alias for calling [Builder.agent] with `agent.orElse(null)`. */
                fun agent(agent: Optional<Agent>) = agent(agent.getOrNull())

                /**
                 * Sets [Builder.agent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.agent] with a well-typed [Agent] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

                /** The status of the message item. */
                fun status(status: String?) = status(JsonField.ofNullable(status))

                /** Alias for calling [Builder.status] with `status.orElse(null)`. */
                fun status(status: Optional<String>) = status(status.getOrNull())

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<String>) = apply { this.status = status }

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
                 * Returns an immutable instance of [Message].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .content()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Message =
                    Message(
                        checkRequired("content", content),
                        role,
                        type,
                        id,
                        agent,
                        status,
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
            fun validate(): Message = apply {
                if (validated) {
                    return@apply
                }

                contentOrThrow().validate()
                roleOrThrow()
                typeOrThrow()
                id()
                agent().ifPresent { it.validate() }
                status()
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
                (content.asKnown().getOrNull()?.validity() ?: 0) +
                    role.let { if (it == JsonValue.from("user")) 1 else 0 } +
                    type.let { if (it == JsonValue.from("message")) 1 else 0 } +
                    (if (id.asKnown().isPresent) 1 else 0) +
                    (agent.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (status.asKnown().isPresent) 1 else 0)

            /** The message content, as an array of content parts. */
            @JsonDeserialize(using = Content.Deserializer::class)
            @JsonSerialize(using = Content.Serializer::class)
            class Content
            private constructor(
                private val betaResponseSteerInputContents: List<BetaResponseSteerInputContent>? =
                    null,
                private val string: String? = null,
                private val _json: JsonValue? = null,
            ) {

                fun betaResponseSteerInputContents():
                    Optional<List<BetaResponseSteerInputContent>> =
                    Optional.ofNullable(betaResponseSteerInputContents)

                /** The message content, as a single string. */
                fun string(): Optional<String> = Optional.ofNullable(string)

                fun isBetaResponseSteerInputContents(): Boolean =
                    betaResponseSteerInputContents != null

                fun isString(): Boolean = string != null

                fun asBetaResponseSteerInputContents(): List<BetaResponseSteerInputContent> =
                    betaResponseSteerInputContents.getOrThrow("betaResponseSteerInputContents")

                /** The message content, as a single string. */
                fun asString(): String = string.getOrThrow("string")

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
                 * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
                 *     @Override
                 *     public Optional<String> visitBetaResponseSteerInputContents(List<BetaResponseSteerInputContent> betaResponseSteerInputContents) {
                 *         return Optional.of(betaResponseSteerInputContents.toString());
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
                        betaResponseSteerInputContents != null ->
                            visitor.visitBetaResponseSteerInputContents(
                                betaResponseSteerInputContents
                            )
                        string != null -> visitor.visitString(string)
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
                fun validate(): Content = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitBetaResponseSteerInputContents(
                                betaResponseSteerInputContents: List<BetaResponseSteerInputContent>
                            ) {
                                betaResponseSteerInputContents.forEach { it.validate() }
                            }

                            override fun visitString(string: String) {}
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
                            override fun visitBetaResponseSteerInputContents(
                                betaResponseSteerInputContents: List<BetaResponseSteerInputContent>
                            ) = betaResponseSteerInputContents.sumOf { it.validity().toInt() }

                            override fun visitString(string: String) = 1

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Content &&
                        betaResponseSteerInputContents == other.betaResponseSteerInputContents &&
                        string == other.string &&
                        (betaResponseSteerInputContents != null ||
                            string != null ||
                            _json == other._json)
                }

                override fun hashCode(): Int =
                    if (betaResponseSteerInputContents == null && string == null)
                        Objects.hash(_json)
                    else Objects.hash(betaResponseSteerInputContents, string)

                override fun toString(): String =
                    when {
                        betaResponseSteerInputContents != null ->
                            "Content{betaResponseSteerInputContents=$betaResponseSteerInputContents}"
                        string != null -> "Content{string=$string}"
                        _json != null -> "Content{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Content")
                    }

                companion object {

                    @JvmStatic
                    fun ofBetaResponseSteerInputContents(
                        betaResponseSteerInputContents: List<BetaResponseSteerInputContent>
                    ) =
                        Content(
                            betaResponseSteerInputContents =
                                betaResponseSteerInputContents.toImmutable()
                        )

                    /** The message content, as a single string. */
                    @JvmStatic fun ofString(string: String) = Content(string = string)
                }

                /**
                 * An interface that defines how to map each variant of [Content] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitBetaResponseSteerInputContents(
                        betaResponseSteerInputContents: List<BetaResponseSteerInputContent>
                    ): T = unknown(JsonValue.from(betaResponseSteerInputContents))

                    /** The message content, as a single string. */
                    fun visitString(string: String): T = unknown(JsonValue.from(string))

                    /**
                     * Maps an unknown variant of [Content] to a value of type [T].
                     *
                     * An instance of [Content] can contain an unknown variant if it was
                     * deserialized from data that doesn't match any known variant. For example, if
                     * the SDK is on an older version than the API, then the API may respond with
                     * new variants that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Content")
                    }
                }

                internal class Deserializer : BaseDeserializer<Content>(Content::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Content {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, String::class.javaObjectType)?.let {
                                        Content(string = it, _json = json)
                                    },
                                    tryDeserialize(
                                            node,
                                            jacksonTypeRef<List<BetaResponseSteerInputContent>>(),
                                        )
                                        ?.let {
                                            Content(
                                                betaResponseSteerInputContents = it,
                                                _json = json,
                                            )
                                        },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants (e.g. deserializing from
                            // boolean).
                            0 -> Content(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<Content>(Content::class) {

                    override fun serialize(
                        value: Content,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.betaResponseSteerInputContents != null ->
                                generator.writeObject(value.betaResponseSteerInputContents)
                            value.string != null -> generator.writeObject(value.string)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Content")
                        }
                    }
                }
            }

            /** The agent that produced this item. */
            class Agent
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val agentName: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("agent_name")
                    @ExcludeMissing
                    agentName: JsonField<String> = JsonMissing.of()
                ) : this(agentName, mutableMapOf())

                /**
                 * The canonical name of the agent that produced this item. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun agentName(): java.util.Optional<String> = agentName.getOptional("agent_name")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun agentNameOrThrow(): String = agentName.getRequired("agent_name")

                /**
                 * Returns the raw JSON value of [agentName].
                 *
                 * Unlike [agentName], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("agent_name")
                @ExcludeMissing
                fun _agentName(): JsonField<String> = agentName

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(additionalProperties, "agent_name" to this.agentName)

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Agent].
                     *
                     * The following fields are required:
                     * ```java
                     * .agentName()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Agent]. */
                class Builder internal constructor() {

                    private var agentName: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(agent: Agent) = apply {
                        agentName = agent.agentName
                        additionalProperties = agent.additionalProperties.toMutableMap()
                    }

                    /** The canonical name of the agent that produced this item. */
                    fun agentName(agentName: String) = agentName(JsonField.of(agentName))

                    /**
                     * Sets [Builder.agentName] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.agentName] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun agentName(agentName: JsonField<String>) = apply {
                        this.agentName = agentName
                    }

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
                     * Returns an immutable instance of [Agent].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .agentName()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Agent =
                        Agent(
                            checkRequired("agentName", agentName),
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Agent = apply {
                    if (validated) {
                        return@apply
                    }

                    agentNameOrThrow()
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
                internal fun validity(): Int = (if (agentName.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Agent &&
                        agentName == other.agentName &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(agentName, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Agent{agentName=$agentName, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Message &&
                    content == other.content &&
                    role == other.role &&
                    type == other.type &&
                    id == other.id &&
                    agent == other.agent &&
                    status == other.status &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(content, role, type, id, agent, status, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Message{content=$content, role=$role, type=$type, id=$id, agent=$agent, status=$status, additionalProperties=$additionalProperties}"
        }

        /** The output of a function tool call. */
        class FunctionCallOutput
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val output: JsonField<Output>,
            private val type: JsonValue,
            private val id: JsonField<String>,
            private val agent: JsonField<Agent>,
            private val callId: JsonField<String>,
            private val caller: JsonField<Caller>,
            private val name: JsonField<String>,
            private val namespace: JsonField<String>,
            private val status: JsonField<Status>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("output")
                @ExcludeMissing
                output: JsonField<Output> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
                @JsonProperty("call_id")
                @ExcludeMissing
                callId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("caller")
                @ExcludeMissing
                caller: JsonField<Caller> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("namespace")
                @ExcludeMissing
                namespace: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            ) : this(
                output,
                type,
                id,
                agent,
                callId,
                caller,
                name,
                namespace,
                status,
                mutableMapOf(),
            )

            /**
             * Tool output can mix text, images, files, and audio. Each audio part requires either
             * an uploaded file ID in `file_id` or a base64 data URL in `audio_url`, never both.
             * Submit tool audio when creating a response over HTTP or WebSocket
             * (`response.create`), counting input tokens, or compacting. `response.steer` and
             * direct Conversations writes do not support tool audio. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun output(): java.util.Optional<Output> = output.getOptional("output")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun outputOrThrow(): Output = output.getRequired("output")

            /**
             * The type of the function tool call output. Always `function_call_output`. The schema
             * requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("function_call_output")) ->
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
             * The unique ID of the function tool call output. Populated when this item is returned
             * via API. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun id(): java.util.Optional<String> = id.getOptional("id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun idOrThrow(): String = id.getRequired("id")

            /**
             * The agent that produced this item. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun agent(): java.util.Optional<Agent> = agent.getOptional("agent")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun agentOrThrow(): Agent = agent.getRequired("agent")

            /**
             * The unique ID of the function tool call generated by the model. Returns empty if the
             * JSON property is missing or null.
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
             * The execution context that produced this tool call. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun caller(): java.util.Optional<Caller> = caller.getOptional("caller")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun callerOrThrow(): Caller = caller.getRequired("caller")

            /**
             * The name of the tool that produced the output. Returns empty if the JSON property is
             * missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun name(): java.util.Optional<String> = name.getOptional("name")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun nameOrThrow(): String = name.getRequired("name")

            /**
             * The namespace of the tool that produced the output. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun namespace(): java.util.Optional<String> = namespace.getOptional("namespace")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun namespaceOrThrow(): String = namespace.getRequired("namespace")

            /**
             * The status of the item. One of `in_progress`, `completed`, or `incomplete`. Populated
             * when items are returned via API. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun status(): java.util.Optional<Status> = status.getOptional("status")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun statusOrThrow(): Status = status.getRequired("status")

            /**
             * Returns the raw JSON value of [output].
             *
             * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("output") @ExcludeMissing fun _output(): JsonField<Output> = output

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [agent].
             *
             * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

            /**
             * Returns the raw JSON value of [callId].
             *
             * Unlike [callId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("call_id") @ExcludeMissing fun _callId(): JsonField<String> = callId

            /**
             * Returns the raw JSON value of [caller].
             *
             * Unlike [caller], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("caller") @ExcludeMissing fun _caller(): JsonField<Caller> = caller

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [namespace].
             *
             * Unlike [namespace], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("namespace")
            @ExcludeMissing
            fun _namespace(): JsonField<String> = namespace

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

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
                    "output" to this.output,
                    "type" to this.type,
                    "id" to this.id,
                    "agent" to this.agent,
                    "call_id" to this.callId,
                    "caller" to this.caller,
                    "name" to this.name,
                    "namespace" to this.namespace,
                    "status" to this.status,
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
                 * Returns a mutable builder for constructing an instance of [FunctionCallOutput].
                 *
                 * The following fields are required:
                 * ```java
                 * .output()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [FunctionCallOutput]. */
            class Builder internal constructor() {

                private var output: JsonField<Output>? = null
                private var type: JsonValue = JsonValue.from("function_call_output")
                private var id: JsonField<String> = JsonMissing.of()
                private var agent: JsonField<Agent> = JsonMissing.of()
                private var callId: JsonField<String> = JsonMissing.of()
                private var caller: JsonField<Caller> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var namespace: JsonField<String> = JsonMissing.of()
                private var status: JsonField<Status> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(functionCallOutput: FunctionCallOutput) = apply {
                    output = functionCallOutput.output
                    type = functionCallOutput.type
                    id = functionCallOutput.id
                    agent = functionCallOutput.agent
                    callId = functionCallOutput.callId
                    caller = functionCallOutput.caller
                    name = functionCallOutput.name
                    namespace = functionCallOutput.namespace
                    status = functionCallOutput.status
                    additionalProperties = functionCallOutput.additionalProperties.toMutableMap()
                }

                /**
                 * Tool output can mix text, images, files, and audio. Each audio part requires
                 * either an uploaded file ID in `file_id` or a base64 data URL in `audio_url`,
                 * never both. Submit tool audio when creating a response over HTTP or WebSocket
                 * (`response.create`), counting input tokens, or compacting. `response.steer` and
                 * direct Conversations writes do not support tool audio.
                 */
                fun output(output: Output) = output(JsonField.of(output))

                /**
                 * Sets [Builder.output] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.output] with a well-typed [Output] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun output(output: JsonField<Output>) = apply { this.output = output }

                /** Alias for calling [output] with `Output.ofString(string)`. */
                fun output(string: String) = output(Output.ofString(string))

                /**
                 * Alias for calling [output] with
                 * `Output.ofBetaResponseFunctionCallOutputItemList(betaResponseFunctionCallOutputItemList)`.
                 */
                fun outputOfBetaResponseFunctionCallOutputItemList(
                    betaResponseFunctionCallOutputItemList: List<BetaResponseFunctionCallOutputItem>
                ) =
                    output(
                        Output.ofBetaResponseFunctionCallOutputItemList(
                            betaResponseFunctionCallOutputItemList
                        )
                    )

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("function_call_output")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /**
                 * The unique ID of the function tool call output. Populated when this item is
                 * returned via API.
                 */
                fun id(id: String?) = id(JsonField.ofNullable(id))

                /** Alias for calling [Builder.id] with `id.orElse(null)`. */
                fun id(id: Optional<String>) = id(id.getOrNull())

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** The agent that produced this item. */
                fun agent(agent: Agent?) = agent(JsonField.ofNullable(agent))

                /** Alias for calling [Builder.agent] with `agent.orElse(null)`. */
                fun agent(agent: Optional<Agent>) = agent(agent.getOrNull())

                /**
                 * Sets [Builder.agent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.agent] with a well-typed [Agent] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

                /** The unique ID of the function tool call generated by the model. */
                fun callId(callId: String?) = callId(JsonField.ofNullable(callId))

                /** Alias for calling [Builder.callId] with `callId.orElse(null)`. */
                fun callId(callId: Optional<String>) = callId(callId.getOrNull())

                /**
                 * Sets [Builder.callId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.callId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun callId(callId: JsonField<String>) = apply { this.callId = callId }

                /** The execution context that produced this tool call. */
                fun caller(caller: Caller?) = caller(JsonField.ofNullable(caller))

                /** Alias for calling [Builder.caller] with `caller.orElse(null)`. */
                fun caller(caller: Optional<Caller>) = caller(caller.getOrNull())

                /**
                 * Sets [Builder.caller] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.caller] with a well-typed [Caller] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun caller(caller: JsonField<Caller>) = apply { this.caller = caller }

                /** Alias for calling [caller] with `Caller.ofDirect()`. */
                fun callerDirect() = caller(Caller.ofDirect())

                /** Alias for calling [caller] with `Caller.ofProgram(program)`. */
                fun caller(program: Caller.Program) = caller(Caller.ofProgram(program))

                /**
                 * Alias for calling [caller] with the following:
                 * ```java
                 * Caller.Program.builder()
                 *     .callerId(callerId)
                 *     .build()
                 * ```
                 */
                fun programCaller(callerId: String) =
                    caller(Caller.Program.builder().callerId(callerId).build())

                /** The name of the tool that produced the output. */
                fun name(name: String?) = name(JsonField.ofNullable(name))

                /** Alias for calling [Builder.name] with `name.orElse(null)`. */
                fun name(name: Optional<String>) = name(name.getOrNull())

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /** The namespace of the tool that produced the output. */
                fun namespace(namespace: String?) = namespace(JsonField.ofNullable(namespace))

                /** Alias for calling [Builder.namespace] with `namespace.orElse(null)`. */
                fun namespace(namespace: Optional<String>) = namespace(namespace.getOrNull())

                /**
                 * Sets [Builder.namespace] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.namespace] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun namespace(namespace: JsonField<String>) = apply { this.namespace = namespace }

                /**
                 * The status of the item. One of `in_progress`, `completed`, or `incomplete`.
                 * Populated when items are returned via API.
                 */
                fun status(status: Status?) = status(JsonField.ofNullable(status))

                /** Alias for calling [Builder.status] with `status.orElse(null)`. */
                fun status(status: Optional<Status>) = status(status.getOrNull())

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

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
                 * Returns an immutable instance of [FunctionCallOutput].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .output()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): FunctionCallOutput =
                    FunctionCallOutput(
                        checkRequired("output", output),
                        type,
                        id,
                        agent,
                        callId,
                        caller,
                        name,
                        namespace,
                        status,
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
            fun validate(): FunctionCallOutput = apply {
                if (validated) {
                    return@apply
                }

                outputOrThrow().validate()
                typeOrThrow()
                id()
                agent().ifPresent { it.validate() }
                callId()
                caller().ifPresent { it.validate() }
                name()
                namespace()
                status().ifPresent { it.validate() }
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
                (output.asKnown().getOrNull()?.validity() ?: 0) +
                    type.let { if (it == JsonValue.from("function_call_output")) 1 else 0 } +
                    (if (id.asKnown().isPresent) 1 else 0) +
                    (agent.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (callId.asKnown().isPresent) 1 else 0) +
                    (caller.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (namespace.asKnown().isPresent) 1 else 0) +
                    (status.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * Tool output can mix text, images, files, and audio. Each audio part requires either
             * an uploaded file ID in `file_id` or a base64 data URL in `audio_url`, never both.
             * Submit tool audio when creating a response over HTTP or WebSocket
             * (`response.create`), counting input tokens, or compacting. `response.steer` and
             * direct Conversations writes do not support tool audio.
             */
            @JsonDeserialize(using = Output.Deserializer::class)
            @JsonSerialize(using = Output.Serializer::class)
            class Output
            private constructor(
                private val string: String? = null,
                private val betaResponseFunctionCallOutputItemList:
                    List<BetaResponseFunctionCallOutputItem>? =
                    null,
                private val _json: JsonValue? = null,
            ) {

                /** A JSON string of the output of the function tool call. */
                fun string(): Optional<String> = Optional.ofNullable(string)

                /**
                 * Tool output can mix text, images, files, and audio. Each audio part requires
                 * either an uploaded file ID in `file_id` or a base64 data URL in `audio_url`,
                 * never both. Submit tool audio when creating a response over HTTP or WebSocket
                 * (`response.create`), counting input tokens, or compacting. `response.steer` and
                 * direct Conversations writes do not support tool audio.
                 */
                fun betaResponseFunctionCallOutputItemList():
                    Optional<List<BetaResponseFunctionCallOutputItem>> =
                    Optional.ofNullable(betaResponseFunctionCallOutputItemList)

                fun isString(): Boolean = string != null

                fun isBetaResponseFunctionCallOutputItemList(): Boolean =
                    betaResponseFunctionCallOutputItemList != null

                /** A JSON string of the output of the function tool call. */
                fun asString(): String = string.getOrThrow("string")

                /**
                 * Tool output can mix text, images, files, and audio. Each audio part requires
                 * either an uploaded file ID in `file_id` or a base64 data URL in `audio_url`,
                 * never both. Submit tool audio when creating a response over HTTP or WebSocket
                 * (`response.create`), counting input tokens, or compacting. `response.steer` and
                 * direct Conversations writes do not support tool audio.
                 */
                fun asBetaResponseFunctionCallOutputItemList():
                    List<BetaResponseFunctionCallOutputItem> =
                    betaResponseFunctionCallOutputItemList.getOrThrow(
                        "betaResponseFunctionCallOutputItemList"
                    )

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
                 * Optional<String> result = output.accept(new Output.Visitor<Optional<String>>() {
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
                        betaResponseFunctionCallOutputItemList != null ->
                            visitor.visitBetaResponseFunctionCallOutputItemList(
                                betaResponseFunctionCallOutputItemList
                            )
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
                fun validate(): Output = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitBetaResponseFunctionCallOutputItemList(
                                betaResponseFunctionCallOutputItemList:
                                    List<BetaResponseFunctionCallOutputItem>
                            ) {
                                betaResponseFunctionCallOutputItemList.forEach { it.validate() }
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

                            override fun visitBetaResponseFunctionCallOutputItemList(
                                betaResponseFunctionCallOutputItemList:
                                    List<BetaResponseFunctionCallOutputItem>
                            ) =
                                betaResponseFunctionCallOutputItemList.sumOf {
                                    it.validity().toInt()
                                }

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Output &&
                        string == other.string &&
                        betaResponseFunctionCallOutputItemList ==
                            other.betaResponseFunctionCallOutputItemList &&
                        (string != null ||
                            betaResponseFunctionCallOutputItemList != null ||
                            _json == other._json)
                }

                override fun hashCode(): Int =
                    if (string == null && betaResponseFunctionCallOutputItemList == null)
                        Objects.hash(_json)
                    else Objects.hash(string, betaResponseFunctionCallOutputItemList)

                override fun toString(): String =
                    when {
                        string != null -> "Output{string=$string}"
                        betaResponseFunctionCallOutputItemList != null ->
                            "Output{betaResponseFunctionCallOutputItemList=$betaResponseFunctionCallOutputItemList}"
                        _json != null -> "Output{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Output")
                    }

                companion object {

                    /** A JSON string of the output of the function tool call. */
                    @JvmStatic fun ofString(string: String) = Output(string = string)

                    /**
                     * Tool output can mix text, images, files, and audio. Each audio part requires
                     * either an uploaded file ID in `file_id` or a base64 data URL in `audio_url`,
                     * never both. Submit tool audio when creating a response over HTTP or WebSocket
                     * (`response.create`), counting input tokens, or compacting. `response.steer`
                     * and direct Conversations writes do not support tool audio.
                     */
                    @JvmStatic
                    fun ofBetaResponseFunctionCallOutputItemList(
                        betaResponseFunctionCallOutputItemList:
                            List<BetaResponseFunctionCallOutputItem>
                    ) =
                        Output(
                            betaResponseFunctionCallOutputItemList =
                                betaResponseFunctionCallOutputItemList.toImmutable()
                        )
                }

                /**
                 * An interface that defines how to map each variant of [Output] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    /** A JSON string of the output of the function tool call. */
                    fun visitString(string: String): T = unknown(JsonValue.from(string))

                    /**
                     * Tool output can mix text, images, files, and audio. Each audio part requires
                     * either an uploaded file ID in `file_id` or a base64 data URL in `audio_url`,
                     * never both. Submit tool audio when creating a response over HTTP or WebSocket
                     * (`response.create`), counting input tokens, or compacting. `response.steer`
                     * and direct Conversations writes do not support tool audio.
                     */
                    fun visitBetaResponseFunctionCallOutputItemList(
                        betaResponseFunctionCallOutputItemList:
                            List<BetaResponseFunctionCallOutputItem>
                    ): T = unknown(JsonValue.from(betaResponseFunctionCallOutputItemList))

                    /**
                     * Maps an unknown variant of [Output] to a value of type [T].
                     *
                     * An instance of [Output] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Output")
                    }
                }

                internal class Deserializer : BaseDeserializer<Output>(Output::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Output {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, String::class.javaObjectType)?.let {
                                        Output(string = it, _json = json)
                                    },
                                    tryDeserialize(
                                            node,
                                            jacksonTypeRef<
                                                List<BetaResponseFunctionCallOutputItem>
                                            >(),
                                        )
                                        ?.let {
                                            Output(
                                                betaResponseFunctionCallOutputItemList = it,
                                                _json = json,
                                            )
                                        },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants (e.g. deserializing from
                            // boolean).
                            0 -> Output(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<Output>(Output::class) {

                    override fun serialize(
                        value: Output,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.betaResponseFunctionCallOutputItemList != null ->
                                generator.writeObject(value.betaResponseFunctionCallOutputItemList)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Output")
                        }
                    }
                }
            }

            /** The agent that produced this item. */
            class Agent
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val agentName: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("agent_name")
                    @ExcludeMissing
                    agentName: JsonField<String> = JsonMissing.of()
                ) : this(agentName, mutableMapOf())

                /**
                 * The canonical name of the agent that produced this item. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun agentName(): java.util.Optional<String> = agentName.getOptional("agent_name")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun agentNameOrThrow(): String = agentName.getRequired("agent_name")

                /**
                 * Returns the raw JSON value of [agentName].
                 *
                 * Unlike [agentName], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("agent_name")
                @ExcludeMissing
                fun _agentName(): JsonField<String> = agentName

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(additionalProperties, "agent_name" to this.agentName)

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Agent].
                     *
                     * The following fields are required:
                     * ```java
                     * .agentName()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Agent]. */
                class Builder internal constructor() {

                    private var agentName: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(agent: Agent) = apply {
                        agentName = agent.agentName
                        additionalProperties = agent.additionalProperties.toMutableMap()
                    }

                    /** The canonical name of the agent that produced this item. */
                    fun agentName(agentName: String) = agentName(JsonField.of(agentName))

                    /**
                     * Sets [Builder.agentName] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.agentName] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun agentName(agentName: JsonField<String>) = apply {
                        this.agentName = agentName
                    }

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
                     * Returns an immutable instance of [Agent].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .agentName()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Agent =
                        Agent(
                            checkRequired("agentName", agentName),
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Agent = apply {
                    if (validated) {
                        return@apply
                    }

                    agentNameOrThrow()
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
                internal fun validity(): Int = (if (agentName.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Agent &&
                        agentName == other.agentName &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(agentName, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Agent{agentName=$agentName, additionalProperties=$additionalProperties}"
            }

            /** The execution context that produced this tool call. */
            @JsonDeserialize(using = Caller.Deserializer::class)
            @JsonSerialize(using = Caller.Serializer::class)
            class Caller
            private constructor(
                private val direct: JsonValue? = null,
                private val program: Program? = null,
                private val _json: JsonValue? = null,
            ) {

                fun direct(): Optional<JsonValue> = Optional.ofNullable(direct)

                fun program(): Optional<Program> = Optional.ofNullable(program)

                fun isDirect(): Boolean = direct != null

                fun isProgram(): Boolean = program != null

                fun asDirect(): JsonValue = direct.getOrThrow("direct")

                fun asProgram(): Program = program.getOrThrow("program")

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
                 * Optional<String> result = caller.accept(new Caller.Visitor<Optional<String>>() {
                 *     @Override
                 *     public Optional<String> visitDirect(JsonValue direct) {
                 *         return Optional.of(direct.toString());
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
                        direct != null -> visitor.visitDirect(direct)
                        program != null -> visitor.visitProgram(program)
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
                fun validate(): Caller = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitDirect(direct: JsonValue) {
                                direct.let {
                                    if (it != JsonValue.from(mapOf("type" to "direct"))) {
                                        throw OpenAIInvalidDataException(
                                            "'direct' is invalid, received $it"
                                        )
                                    }
                                }
                            }

                            override fun visitProgram(program: Program) {
                                program.validate()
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
                            override fun visitDirect(direct: JsonValue) =
                                direct.let {
                                    if (it == JsonValue.from(mapOf("type" to "direct"))) 1 else 0
                                }

                            override fun visitProgram(program: Program) = program.validity()

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Caller &&
                        direct == other.direct &&
                        program == other.program &&
                        (direct != null || program != null || _json == other._json)
                }

                override fun hashCode(): Int =
                    if (direct == null && program == null) Objects.hash(_json)
                    else Objects.hash(direct, program)

                override fun toString(): String =
                    when {
                        direct != null -> "Caller{direct=$direct}"
                        program != null -> "Caller{program=$program}"
                        _json != null -> "Caller{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Caller")
                    }

                companion object {

                    @JvmStatic
                    fun ofDirect() = Caller(direct = JsonValue.from(mapOf("type" to "direct")))

                    @JvmStatic fun ofProgram(program: Program) = Caller(program = program)
                }

                /**
                 * An interface that defines how to map each variant of [Caller] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitDirect(direct: JsonValue): T = unknown(JsonValue.from(direct))

                    fun visitProgram(program: Program): T = unknown(JsonValue.from(program))

                    /**
                     * Maps an unknown variant of [Caller] to a value of type [T].
                     *
                     * An instance of [Caller] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * Unhandled known JSON variants reach this method as JSON values.
                     *
                     * @throws OpenAIInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OpenAIInvalidDataException("Unknown Caller")
                    }
                }

                internal class Deserializer : BaseDeserializer<Caller>(Caller::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Caller {
                        val json = JsonValue.fromJsonNode(node)
                        val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                        when (type) {
                            "direct" -> {
                                return tryDeserialize(node, JsonValue::class.javaObjectType)
                                    ?.let { Caller(direct = it, _json = json) }
                                    ?.takeIf { it.isValid() } ?: Caller(_json = json)
                            }
                            "program" -> {
                                return tryDeserialize(node, Program::class.javaObjectType)?.let {
                                    Caller(program = it, _json = json)
                                } ?: Caller(_json = json)
                            }
                        }

                        return Caller(_json = json)
                    }
                }

                internal class Serializer : BaseSerializer<Caller>(Caller::class) {

                    override fun serialize(
                        value: Caller,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.direct != null -> generator.writeObject(value.direct)
                            value.program != null -> generator.writeObject(value.program)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Caller")
                        }
                    }
                }

                class Program
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val callerId: JsonField<String>,
                    private val type: JsonValue,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("caller_id")
                        @ExcludeMissing
                        callerId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                    ) : this(callerId, type, mutableMapOf())

                    /**
                     * The call ID of the program item that produced this tool call. The schema
                     * requires this property. Returns empty if the JSON property is missing or
                     * null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun callerId(): java.util.Optional<String> = callerId.getOptional("caller_id")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun callerIdOrThrow(): String = callerId.getRequired("caller_id")

                    /**
                     * The caller type. Always `program`. The schema requires this property. Returns
                     * empty if the JSON property is missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun type(): java.util.Optional<JsonValue> {
                        val raw = type
                        return when {
                            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                            !(raw == JsonValue.from("program")) ->
                                throw OpenAIInvalidDataException("`type` is invalid")
                            else -> java.util.Optional.of(raw)
                        }
                    }

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                    /**
                     * Returns the raw JSON value of [callerId].
                     *
                     * Unlike [callerId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("caller_id")
                    @ExcludeMissing
                    fun _callerId(): JsonField<String> = callerId

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(
                            additionalProperties,
                            "caller_id" to this.callerId,
                            "type" to this.type,
                        )

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [Program].
                         *
                         * The following fields are required:
                         * ```java
                         * .callerId()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Program]. */
                    class Builder internal constructor() {

                        private var callerId: JsonField<String>? = null
                        private var type: JsonValue = JsonValue.from("program")
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(program: Program) = apply {
                            callerId = program.callerId
                            type = program.type
                            additionalProperties = program.additionalProperties.toMutableMap()
                        }

                        /** The call ID of the program item that produced this tool call. */
                        fun callerId(callerId: String) = callerId(JsonField.of(callerId))

                        /**
                         * Sets [Builder.callerId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.callerId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun callerId(callerId: JsonField<String>) = apply {
                            this.callerId = callerId
                        }

                        /**
                         * Sets the field to an arbitrary JSON value.
                         *
                         * It is usually unnecessary to call this method because the field defaults
                         * to the following:
                         * ```java
                         * JsonValue.from("program")
                         * ```
                         *
                         * This method is primarily for setting the field to an undocumented or not
                         * yet supported value.
                         */
                        fun type(type: JsonValue) = apply { this.type = type }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Program].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .callerId()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Program =
                            Program(
                                checkRequired("callerId", callerId),
                                type,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Program = apply {
                        if (validated) {
                            return@apply
                        }

                        callerIdOrThrow()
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
                        (if (callerId.asKnown().isPresent) 1 else 0) +
                            type.let { if (it == JsonValue.from("program")) 1 else 0 }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Program &&
                            callerId == other.callerId &&
                            type == other.type &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(callerId, type, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Program{callerId=$callerId, type=$type, additionalProperties=$additionalProperties}"
                }
            }

            /**
             * The status of the item. One of `in_progress`, `completed`, or `incomplete`. Populated
             * when items are returned via API.
             */
            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val IN_PROGRESS = of("in_progress")

                    @JvmField val COMPLETED = of("completed")

                    @JvmField val INCOMPLETE = of("incomplete")

                    @JvmStatic fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    IN_PROGRESS,
                    COMPLETED,
                    INCOMPLETE,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    IN_PROGRESS,
                    COMPLETED,
                    INCOMPLETE,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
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
                        IN_PROGRESS -> Value.IN_PROGRESS
                        COMPLETED -> Value.COMPLETED
                        INCOMPLETE -> Value.INCOMPLETE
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
                        IN_PROGRESS -> Known.IN_PROGRESS
                        COMPLETED -> Known.COMPLETED
                        INCOMPLETE -> Known.INCOMPLETE
                        else -> throw OpenAIInvalidDataException("Unknown Status: $value")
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
                fun validate(): Status = apply {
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

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is FunctionCallOutput &&
                    output == other.output &&
                    type == other.type &&
                    id == other.id &&
                    agent == other.agent &&
                    callId == other.callId &&
                    caller == other.caller &&
                    name == other.name &&
                    namespace == other.namespace &&
                    status == other.status &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    output,
                    type,
                    id,
                    agent,
                    callId,
                    caller,
                    name,
                    namespace,
                    status,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "FunctionCallOutput{output=$output, type=$type, id=$id, agent=$agent, callId=$callId, caller=$caller, name=$name, namespace=$namespace, status=$status, additionalProperties=$additionalProperties}"
        }
    }
}
