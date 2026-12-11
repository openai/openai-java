// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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
 * A user message with text, images, files, audio, video references, or temporary content buffers.
 * Buffer references are only accepted over WebSocket, in the content of a user message.
 */
class ResponseWebsocketUserMessage
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val content: JsonField<Content>,
    private val role: JsonField<Role>,
    private val status: JsonField<Status>,
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("content") @ExcludeMissing content: JsonField<Content> = JsonMissing.of(),
        @JsonProperty("role") @ExcludeMissing role: JsonField<Role> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
    ) : this(content, role, status, type, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun content(): java.util.Optional<Content> = content.getOptional("content")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun contentOrThrow(): Content = content.getRequired("content")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun role(): java.util.Optional<Role> = role.getOptional("role")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun roleOrThrow(): Role = role.getRequired("role")

    /**
     * The status of the item, populated when items are returned via API. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun status(): java.util.Optional<Status> = status.getOptional("status")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun statusOrThrow(): Status = status.getRequired("status")

    /**
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = JsonValue.from(type)
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("message")) ->
                throw OpenAIInvalidDataException("`type` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): JsonValue = type().orElseGet { JsonValue.from(type).getRequired("type") }

    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = JsonValue.from(type)

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<Content> = content

    /**
     * Returns the raw JSON value of [role].
     *
     * Unlike [role], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<Role> = role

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
     * Keys use their JSON names. Declared properties take precedence over additional properties
     * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
     * values are preserved.
     */
    fun _allProperties(): Map<String, JsonValue> =
        collectAllProperties(
            additionalProperties,
            "content" to this.content,
            "role" to this.role,
            "status" to this.status,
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
         * Returns a mutable builder for constructing an instance of [ResponseWebsocketUserMessage].
         *
         * The following fields are required:
         * ```java
         * .content()
         * .role()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResponseWebsocketUserMessage]. */
    class Builder internal constructor() {

        private var content: JsonField<Content>? = null
        private var role: JsonField<Role>? = null
        private var status: JsonField<Status> = JsonMissing.of()
        private var type: JsonField<Type> = JsonField.of(Type.MESSAGE)
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(responseWebsocketUserMessage: ResponseWebsocketUserMessage) = apply {
            content = responseWebsocketUserMessage.content
            role = responseWebsocketUserMessage.role
            status = responseWebsocketUserMessage.status
            type = responseWebsocketUserMessage.type
            additionalProperties = responseWebsocketUserMessage.additionalProperties.toMutableMap()
        }

        fun content(content: Content) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed [Content] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<Content>) = apply { this.content = content }

        /** Alias for calling [content] with `Content.ofString(string)`. */
        fun content(string: String) = content(Content.ofString(string))

        /** Alias for calling [content] with `Content.ofParts(parts)`. */
        fun contentOfParts(parts: List<Content.ResponseWebsocketUserMessageContentItem>) =
            content(Content.ofParts(parts))

        fun role(role: Role) = role(JsonField.of(role))

        /**
         * Sets [Builder.role] to an arbitrary JSON value.
         *
         * You should usually call [Builder.role] with a well-typed [Role] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun role(role: JsonField<Role>) = apply { this.role = role }

        /** The status of the item, populated when items are returned via API. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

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
         * Returns an immutable instance of [ResponseWebsocketUserMessage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .content()
         * .role()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ResponseWebsocketUserMessage =
            ResponseWebsocketUserMessage(
                checkRequired("content", content),
                checkRequired("role", role),
                status,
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
    fun validate(): ResponseWebsocketUserMessage = apply {
        if (validated) {
            return@apply
        }

        contentOrThrow().validate()
        roleOrThrow().validate()
        status().ifPresent { it.validate() }
        type()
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
        (content.asKnown().getOrNull()?.validity() ?: 0) +
            (role.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0)

    @JsonDeserialize(using = Content.Deserializer::class)
    @JsonSerialize(using = Content.Serializer::class)
    class Content
    private constructor(
        private val string: String? = null,
        private val parts: List<ResponseWebsocketUserMessageContentItem>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun parts(): Optional<List<ResponseWebsocketUserMessageContentItem>> =
            Optional.ofNullable(parts)

        fun isString(): Boolean = string != null

        fun isParts(): Boolean = parts != null

        fun asString(): String = string.getOrThrow("string")

        fun asParts(): List<ResponseWebsocketUserMessageContentItem> = parts.getOrThrow("parts")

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
         * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                parts != null -> visitor.visitParts(parts)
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
        fun validate(): Content = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitString(string: String) {}

                    override fun visitParts(parts: List<ResponseWebsocketUserMessageContentItem>) {
                        parts.forEach { it.validate() }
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

                    override fun visitParts(parts: List<ResponseWebsocketUserMessageContentItem>) =
                        parts.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Content &&
                string == other.string &&
                parts == other.parts &&
                (string != null || parts != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (string == null && parts == null) Objects.hash(_json)
            else Objects.hash(string, parts)

        override fun toString(): String =
            when {
                string != null -> "Content{string=$string}"
                parts != null -> "Content{parts=$parts}"
                _json != null -> "Content{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Content")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Content(string = string)

            @JvmStatic
            fun ofParts(parts: List<ResponseWebsocketUserMessageContentItem>) =
                Content(parts = parts.toImmutable())
        }

        /**
         * An interface that defines how to map each variant of [Content] to a value of type [T].
         */
        interface Visitor<out T> {

            fun visitString(string: String): T = unknown(JsonValue.from(string))

            fun visitParts(parts: List<ResponseWebsocketUserMessageContentItem>): T =
                unknown(JsonValue.from(parts))

            /**
             * Maps an unknown variant of [Content] to a value of type [T].
             *
             * An instance of [Content] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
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
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Content(string = it, _json = json)
                            },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<List<ResponseWebsocketUserMessageContentItem>>(),
                                )
                                ?.let { Content(parts = it, _json = json) },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Content(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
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
                    value.string != null -> generator.writeObject(value.string)
                    value.parts != null -> generator.writeObject(value.parts)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Content")
                }
            }
        }

        /** A piece of user-message content, including audio and video references. */
        @JsonDeserialize(using = ResponseWebsocketUserMessageContentItem.Deserializer::class)
        @JsonSerialize(using = ResponseWebsocketUserMessageContentItem.Serializer::class)
        class ResponseWebsocketUserMessageContentItem
        private constructor(
            private val inputTextContent: ResponseInputTextContent? = null,
            private val inputImageContent: ResponseInputImageContent? = null,
            private val inputFileContent: ResponseInputFileContent? = null,
            private val inputAudioUrl: ResponseInputAudioUrl? = null,
            private val inputAudioFile: ResponseInputAudioFile? = null,
            private val clientVideoReference: ResponseClientVideoReference? = null,
            private val hostedVideoReference: ResponseHostedVideoReference? = null,
            private val contentPartBufferReference: ResponseContentPartBufferReference? = null,
            private val _json: JsonValue? = null,
        ) {

            /** A text input to the model. */
            fun inputTextContent(): Optional<ResponseInputTextContent> =
                Optional.ofNullable(inputTextContent)

            /**
             * An image input to the model. Learn about
             * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
             */
            fun inputImageContent(): Optional<ResponseInputImageContent> =
                Optional.ofNullable(inputImageContent)

            /** A file input to the model. */
            fun inputFileContent(): Optional<ResponseInputFileContent> =
                Optional.ofNullable(inputFileContent)

            /**
             * An audio input in a user message, supplied as a base64 data URL. The complete clip
             * must be at most 20 minutes and its data URL at most 50 MiB, including the prefix and
             * base64 payload. Remote URLs are not supported. Container formats may omit `format`;
             * raw PCM requires it.
             */
            fun inputAudioUrl(): Optional<ResponseInputAudioUrl> =
                Optional.ofNullable(inputAudioUrl)

            /**
             * An audio input in a user message, supplied through the Files API. The uploaded file
             * must be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3,
             * .m4a, .webm, .ogg, or .pcm filename extension. Container formats may omit `format`;
             * raw PCM requires it.
             */
            fun inputAudioFile(): Optional<ResponseInputAudioFile> =
                Optional.ofNullable(inputAudioFile)

            /** A video the client reads locally. */
            fun clientVideoReference(): Optional<ResponseClientVideoReference> =
                Optional.ofNullable(clientVideoReference)

            /** An uploaded video the server reads through the Files API. */
            fun hostedVideoReference(): Optional<ResponseHostedVideoReference> =
                Optional.ofNullable(hostedVideoReference)

            /**
             * A reference to one temporary content buffer on this WebSocket connection and lane.
             * Only valid inside user-message content in `response.create`. Acceptance consumes the
             * buffer once. A connection accepts at most 16 in-flight buffered responses. The
             * reference contains exactly `type` and `buffer_id`; it is not a stored item or output
             * content.
             */
            fun contentPartBufferReference(): Optional<ResponseContentPartBufferReference> =
                Optional.ofNullable(contentPartBufferReference)

            fun isInputTextContent(): Boolean = inputTextContent != null

            fun isInputImageContent(): Boolean = inputImageContent != null

            fun isInputFileContent(): Boolean = inputFileContent != null

            fun isInputAudioUrl(): Boolean = inputAudioUrl != null

            fun isInputAudioFile(): Boolean = inputAudioFile != null

            fun isClientVideoReference(): Boolean = clientVideoReference != null

            fun isHostedVideoReference(): Boolean = hostedVideoReference != null

            fun isContentPartBufferReference(): Boolean = contentPartBufferReference != null

            /** A text input to the model. */
            fun asInputTextContent(): ResponseInputTextContent =
                inputTextContent.getOrThrow("inputTextContent")

            /**
             * An image input to the model. Learn about
             * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
             */
            fun asInputImageContent(): ResponseInputImageContent =
                inputImageContent.getOrThrow("inputImageContent")

            /** A file input to the model. */
            fun asInputFileContent(): ResponseInputFileContent =
                inputFileContent.getOrThrow("inputFileContent")

            /**
             * An audio input in a user message, supplied as a base64 data URL. The complete clip
             * must be at most 20 minutes and its data URL at most 50 MiB, including the prefix and
             * base64 payload. Remote URLs are not supported. Container formats may omit `format`;
             * raw PCM requires it.
             */
            fun asInputAudioUrl(): ResponseInputAudioUrl = inputAudioUrl.getOrThrow("inputAudioUrl")

            /**
             * An audio input in a user message, supplied through the Files API. The uploaded file
             * must be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3,
             * .m4a, .webm, .ogg, or .pcm filename extension. Container formats may omit `format`;
             * raw PCM requires it.
             */
            fun asInputAudioFile(): ResponseInputAudioFile =
                inputAudioFile.getOrThrow("inputAudioFile")

            /** A video the client reads locally. */
            fun asClientVideoReference(): ResponseClientVideoReference =
                clientVideoReference.getOrThrow("clientVideoReference")

            /** An uploaded video the server reads through the Files API. */
            fun asHostedVideoReference(): ResponseHostedVideoReference =
                hostedVideoReference.getOrThrow("hostedVideoReference")

            /**
             * A reference to one temporary content buffer on this WebSocket connection and lane.
             * Only valid inside user-message content in `response.create`. Acceptance consumes the
             * buffer once. A connection accepts at most 16 in-flight buffered responses. The
             * reference contains exactly `type` and `buffer_id`; it is not a stored item or output
             * content.
             */
            fun asContentPartBufferReference(): ResponseContentPartBufferReference =
                contentPartBufferReference.getOrThrow("contentPartBufferReference")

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
             * Optional<String> result = responseWebsocketUserMessageContentItem.accept(new ResponseWebsocketUserMessageContentItem.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitInputTextContent(ResponseInputTextContent inputTextContent) {
             *         return Optional.of(inputTextContent.toString());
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
                    inputTextContent != null -> visitor.visitInputTextContent(inputTextContent)
                    inputImageContent != null -> visitor.visitInputImageContent(inputImageContent)
                    inputFileContent != null -> visitor.visitInputFileContent(inputFileContent)
                    inputAudioUrl != null -> visitor.visitInputAudioUrl(inputAudioUrl)
                    inputAudioFile != null -> visitor.visitInputAudioFile(inputAudioFile)
                    clientVideoReference != null ->
                        visitor.visitClientVideoReference(clientVideoReference)
                    hostedVideoReference != null ->
                        visitor.visitHostedVideoReference(hostedVideoReference)
                    contentPartBufferReference != null ->
                        visitor.visitContentPartBufferReference(contentPartBufferReference)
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
            fun validate(): ResponseWebsocketUserMessageContentItem = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitInputTextContent(
                            inputTextContent: ResponseInputTextContent
                        ) {
                            inputTextContent.validate()
                        }

                        override fun visitInputImageContent(
                            inputImageContent: ResponseInputImageContent
                        ) {
                            inputImageContent.validate()
                        }

                        override fun visitInputFileContent(
                            inputFileContent: ResponseInputFileContent
                        ) {
                            inputFileContent.validate()
                        }

                        override fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) {
                            inputAudioUrl.validate()
                        }

                        override fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile) {
                            inputAudioFile.validate()
                        }

                        override fun visitClientVideoReference(
                            clientVideoReference: ResponseClientVideoReference
                        ) {
                            clientVideoReference.validate()
                        }

                        override fun visitHostedVideoReference(
                            hostedVideoReference: ResponseHostedVideoReference
                        ) {
                            hostedVideoReference.validate()
                        }

                        override fun visitContentPartBufferReference(
                            contentPartBufferReference: ResponseContentPartBufferReference
                        ) {
                            contentPartBufferReference.validate()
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
                        override fun visitInputTextContent(
                            inputTextContent: ResponseInputTextContent
                        ) = inputTextContent.validity()

                        override fun visitInputImageContent(
                            inputImageContent: ResponseInputImageContent
                        ) = inputImageContent.validity()

                        override fun visitInputFileContent(
                            inputFileContent: ResponseInputFileContent
                        ) = inputFileContent.validity()

                        override fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) =
                            inputAudioUrl.validity()

                        override fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile) =
                            inputAudioFile.validity()

                        override fun visitClientVideoReference(
                            clientVideoReference: ResponseClientVideoReference
                        ) = clientVideoReference.validity()

                        override fun visitHostedVideoReference(
                            hostedVideoReference: ResponseHostedVideoReference
                        ) = hostedVideoReference.validity()

                        override fun visitContentPartBufferReference(
                            contentPartBufferReference: ResponseContentPartBufferReference
                        ) = contentPartBufferReference.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ResponseWebsocketUserMessageContentItem &&
                    inputTextContent == other.inputTextContent &&
                    inputImageContent == other.inputImageContent &&
                    inputFileContent == other.inputFileContent &&
                    inputAudioUrl == other.inputAudioUrl &&
                    inputAudioFile == other.inputAudioFile &&
                    clientVideoReference == other.clientVideoReference &&
                    hostedVideoReference == other.hostedVideoReference &&
                    contentPartBufferReference == other.contentPartBufferReference &&
                    (inputTextContent != null ||
                        inputImageContent != null ||
                        inputFileContent != null ||
                        inputAudioUrl != null ||
                        inputAudioFile != null ||
                        clientVideoReference != null ||
                        hostedVideoReference != null ||
                        contentPartBufferReference != null ||
                        _json == other._json)
            }

            override fun hashCode(): Int =
                if (
                    inputTextContent == null &&
                        inputImageContent == null &&
                        inputFileContent == null &&
                        inputAudioUrl == null &&
                        inputAudioFile == null &&
                        clientVideoReference == null &&
                        hostedVideoReference == null &&
                        contentPartBufferReference == null
                )
                    Objects.hash(_json)
                else
                    Objects.hash(
                        inputTextContent,
                        inputImageContent,
                        inputFileContent,
                        inputAudioUrl,
                        inputAudioFile,
                        clientVideoReference,
                        hostedVideoReference,
                        contentPartBufferReference,
                    )

            override fun toString(): String =
                when {
                    inputTextContent != null ->
                        "ResponseWebsocketUserMessageContentItem{inputTextContent=$inputTextContent}"
                    inputImageContent != null ->
                        "ResponseWebsocketUserMessageContentItem{inputImageContent=$inputImageContent}"
                    inputFileContent != null ->
                        "ResponseWebsocketUserMessageContentItem{inputFileContent=$inputFileContent}"
                    inputAudioUrl != null ->
                        "ResponseWebsocketUserMessageContentItem{inputAudioUrl=$inputAudioUrl}"
                    inputAudioFile != null ->
                        "ResponseWebsocketUserMessageContentItem{inputAudioFile=$inputAudioFile}"
                    clientVideoReference != null ->
                        "ResponseWebsocketUserMessageContentItem{clientVideoReference=$clientVideoReference}"
                    hostedVideoReference != null ->
                        "ResponseWebsocketUserMessageContentItem{hostedVideoReference=$hostedVideoReference}"
                    contentPartBufferReference != null ->
                        "ResponseWebsocketUserMessageContentItem{contentPartBufferReference=$contentPartBufferReference}"
                    _json != null -> "ResponseWebsocketUserMessageContentItem{_unknown=$_json}"
                    else ->
                        throw IllegalStateException(
                            "Invalid ResponseWebsocketUserMessageContentItem"
                        )
                }

            companion object {

                /** A text input to the model. */
                @JvmStatic
                fun ofInputTextContent(inputTextContent: ResponseInputTextContent) =
                    ResponseWebsocketUserMessageContentItem(inputTextContent = inputTextContent)

                /**
                 * An image input to the model. Learn about
                 * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
                 */
                @JvmStatic
                fun ofInputImageContent(inputImageContent: ResponseInputImageContent) =
                    ResponseWebsocketUserMessageContentItem(inputImageContent = inputImageContent)

                /** A file input to the model. */
                @JvmStatic
                fun ofInputFileContent(inputFileContent: ResponseInputFileContent) =
                    ResponseWebsocketUserMessageContentItem(inputFileContent = inputFileContent)

                /**
                 * An audio input in a user message, supplied as a base64 data URL. The complete
                 * clip must be at most 20 minutes and its data URL at most 50 MiB, including the
                 * prefix and base64 payload. Remote URLs are not supported. Container formats may
                 * omit `format`; raw PCM requires it.
                 */
                @JvmStatic
                fun ofInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) =
                    ResponseWebsocketUserMessageContentItem(inputAudioUrl = inputAudioUrl)

                /**
                 * An audio input in a user message, supplied through the Files API. The uploaded
                 * file must be at most 100 MiB and the complete clip at most 20 minutes. Use a
                 * .wav, .mp3, .m4a, .webm, .ogg, or .pcm filename extension. Container formats may
                 * omit `format`; raw PCM requires it.
                 */
                @JvmStatic
                fun ofInputAudioFile(inputAudioFile: ResponseInputAudioFile) =
                    ResponseWebsocketUserMessageContentItem(inputAudioFile = inputAudioFile)

                /** A video the client reads locally. */
                @JvmStatic
                fun ofClientVideoReference(clientVideoReference: ResponseClientVideoReference) =
                    ResponseWebsocketUserMessageContentItem(
                        clientVideoReference = clientVideoReference
                    )

                /** An uploaded video the server reads through the Files API. */
                @JvmStatic
                fun ofHostedVideoReference(hostedVideoReference: ResponseHostedVideoReference) =
                    ResponseWebsocketUserMessageContentItem(
                        hostedVideoReference = hostedVideoReference
                    )

                /**
                 * A reference to one temporary content buffer on this WebSocket connection and
                 * lane. Only valid inside user-message content in `response.create`. Acceptance
                 * consumes the buffer once. A connection accepts at most 16 in-flight buffered
                 * responses. The reference contains exactly `type` and `buffer_id`; it is not a
                 * stored item or output content.
                 */
                @JvmStatic
                fun ofContentPartBufferReference(
                    contentPartBufferReference: ResponseContentPartBufferReference
                ) =
                    ResponseWebsocketUserMessageContentItem(
                        contentPartBufferReference = contentPartBufferReference
                    )
            }

            /**
             * An interface that defines how to map each variant of
             * [ResponseWebsocketUserMessageContentItem] to a value of type [T].
             */
            interface Visitor<out T> {

                /** A text input to the model. */
                fun visitInputTextContent(inputTextContent: ResponseInputTextContent): T =
                    unknown(JsonValue.from(inputTextContent))

                /**
                 * An image input to the model. Learn about
                 * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
                 */
                fun visitInputImageContent(inputImageContent: ResponseInputImageContent): T =
                    unknown(JsonValue.from(inputImageContent))

                /** A file input to the model. */
                fun visitInputFileContent(inputFileContent: ResponseInputFileContent): T =
                    unknown(JsonValue.from(inputFileContent))

                /**
                 * An audio input in a user message, supplied as a base64 data URL. The complete
                 * clip must be at most 20 minutes and its data URL at most 50 MiB, including the
                 * prefix and base64 payload. Remote URLs are not supported. Container formats may
                 * omit `format`; raw PCM requires it.
                 */
                fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl): T =
                    unknown(JsonValue.from(inputAudioUrl))

                /**
                 * An audio input in a user message, supplied through the Files API. The uploaded
                 * file must be at most 100 MiB and the complete clip at most 20 minutes. Use a
                 * .wav, .mp3, .m4a, .webm, .ogg, or .pcm filename extension. Container formats may
                 * omit `format`; raw PCM requires it.
                 */
                fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile): T =
                    unknown(JsonValue.from(inputAudioFile))

                /** A video the client reads locally. */
                fun visitClientVideoReference(
                    clientVideoReference: ResponseClientVideoReference
                ): T = unknown(JsonValue.from(clientVideoReference))

                /** An uploaded video the server reads through the Files API. */
                fun visitHostedVideoReference(
                    hostedVideoReference: ResponseHostedVideoReference
                ): T = unknown(JsonValue.from(hostedVideoReference))

                /**
                 * A reference to one temporary content buffer on this WebSocket connection and
                 * lane. Only valid inside user-message content in `response.create`. Acceptance
                 * consumes the buffer once. A connection accepts at most 16 in-flight buffered
                 * responses. The reference contains exactly `type` and `buffer_id`; it is not a
                 * stored item or output content.
                 */
                fun visitContentPartBufferReference(
                    contentPartBufferReference: ResponseContentPartBufferReference
                ): T = unknown(JsonValue.from(contentPartBufferReference))

                /**
                 * Maps an unknown variant of [ResponseWebsocketUserMessageContentItem] to a value
                 * of type [T].
                 *
                 * An instance of [ResponseWebsocketUserMessageContentItem] can contain an unknown
                 * variant if it was deserialized from data that doesn't match any known variant.
                 * For example, if the SDK is on an older version than the API, then the API may
                 * respond with new variants that the SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException(
                        "Unknown ResponseWebsocketUserMessageContentItem"
                    )
                }
            }

            internal class Deserializer :
                BaseDeserializer<ResponseWebsocketUserMessageContentItem>(
                    ResponseWebsocketUserMessageContentItem::class
                ) {

                override fun ObjectCodec.deserialize(
                    node: JsonNode
                ): ResponseWebsocketUserMessageContentItem {
                    val json = JsonValue.fromJsonNode(node)
                    val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                    when (type) {
                        "input_text" -> {
                            return tryDeserialize(node, jacksonTypeRef<ResponseInputTextContent>())
                                ?.let {
                                    ResponseWebsocketUserMessageContentItem(
                                        inputTextContent = it,
                                        _json = json,
                                    )
                                } ?: ResponseWebsocketUserMessageContentItem(_json = json)
                        }
                        "input_image" -> {
                            return tryDeserialize(node, jacksonTypeRef<ResponseInputImageContent>())
                                ?.let {
                                    ResponseWebsocketUserMessageContentItem(
                                        inputImageContent = it,
                                        _json = json,
                                    )
                                } ?: ResponseWebsocketUserMessageContentItem(_json = json)
                        }
                        "input_file" -> {
                            return tryDeserialize(node, jacksonTypeRef<ResponseInputFileContent>())
                                ?.let {
                                    ResponseWebsocketUserMessageContentItem(
                                        inputFileContent = it,
                                        _json = json,
                                    )
                                } ?: ResponseWebsocketUserMessageContentItem(_json = json)
                        }
                        "input_audio" -> {
                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<ResponseInputAudioUrl>(),
                                            )
                                            ?.let {
                                                ResponseWebsocketUserMessageContentItem(
                                                    inputAudioUrl = it,
                                                    _json = json,
                                                )
                                            },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<ResponseInputAudioFile>(),
                                            )
                                            ?.let {
                                                ResponseWebsocketUserMessageContentItem(
                                                    inputAudioFile = it,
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
                                0 -> ResponseWebsocketUserMessageContentItem(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                        "input_video_reference" -> {
                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<ResponseClientVideoReference>(),
                                            )
                                            ?.let {
                                                ResponseWebsocketUserMessageContentItem(
                                                    clientVideoReference = it,
                                                    _json = json,
                                                )
                                            },
                                        tryDeserialize(
                                                node,
                                                jacksonTypeRef<ResponseHostedVideoReference>(),
                                            )
                                            ?.let {
                                                ResponseWebsocketUserMessageContentItem(
                                                    hostedVideoReference = it,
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
                                0 -> ResponseWebsocketUserMessageContentItem(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                        "content_part_buffer_reference" -> {
                            return tryDeserialize(
                                    node,
                                    jacksonTypeRef<ResponseContentPartBufferReference>(),
                                )
                                ?.let {
                                    ResponseWebsocketUserMessageContentItem(
                                        contentPartBufferReference = it,
                                        _json = json,
                                    )
                                } ?: ResponseWebsocketUserMessageContentItem(_json = json)
                        }
                    }

                    return ResponseWebsocketUserMessageContentItem(_json = json)
                }
            }

            internal class Serializer :
                BaseSerializer<ResponseWebsocketUserMessageContentItem>(
                    ResponseWebsocketUserMessageContentItem::class
                ) {

                override fun serialize(
                    value: ResponseWebsocketUserMessageContentItem,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.inputTextContent != null ->
                            generator.writeObject(value.inputTextContent)
                        value.inputImageContent != null ->
                            generator.writeObject(value.inputImageContent)
                        value.inputFileContent != null ->
                            generator.writeObject(value.inputFileContent)
                        value.inputAudioUrl != null -> generator.writeObject(value.inputAudioUrl)
                        value.inputAudioFile != null -> generator.writeObject(value.inputAudioFile)
                        value.clientVideoReference != null ->
                            generator.writeObject(value.clientVideoReference)
                        value.hostedVideoReference != null ->
                            generator.writeObject(value.hostedVideoReference)
                        value.contentPartBufferReference != null ->
                            generator.writeObject(value.contentPartBufferReference)
                        value._json != null -> generator.writeObject(value._json)
                        else ->
                            throw IllegalStateException(
                                "Invalid ResponseWebsocketUserMessageContentItem"
                            )
                    }
                }
            }
        }
    }

    class Role @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val USER = of("user")

            @JvmStatic fun of(value: String) = Role(JsonField.of(value))
        }

        /** An enum containing [Role]'s known values. */
        enum class Known {
            USER
        }

        /**
         * An enum containing [Role]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Role] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER,
            /** An enum member indicating that [Role] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                USER -> Value.USER
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                USER -> Known.USER
                else -> throw OpenAIInvalidDataException("Unknown Role: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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
        fun validate(): Role = apply {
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

            return other is Role && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The status of the item, populated when items are returned via API. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IN_PROGRESS,
            COMPLETED,
            INCOMPLETE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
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
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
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
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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

    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val MESSAGE = of("message")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            MESSAGE
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MESSAGE,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                MESSAGE -> Value.MESSAGE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                MESSAGE -> Known.MESSAGE
                else -> throw OpenAIInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseWebsocketUserMessage &&
            content == other.content &&
            role == other.role &&
            status == other.status &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(content, role, status, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ResponseWebsocketUserMessage{content=$content, role=$role, status=$status, type=$type, additionalProperties=$additionalProperties}"
}
