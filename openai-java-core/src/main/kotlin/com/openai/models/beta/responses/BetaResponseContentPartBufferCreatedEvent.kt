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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Acknowledges buffer creation and reports its expiration time. */
class BetaResponseContentPartBufferCreatedEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bufferId: JsonField<String>,
    private val content: JsonField<BetaResponseContentPartBufferAudio>,
    private val expiresAt: JsonField<Long>,
    private val type: JsonValue,
    private val streamId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("buffer_id") @ExcludeMissing bufferId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content")
        @ExcludeMissing
        content: JsonField<BetaResponseContentPartBufferAudio> = JsonMissing.of(),
        @JsonProperty("expires_at") @ExcludeMissing expiresAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("stream_id") @ExcludeMissing streamId: JsonField<String> = JsonMissing.of(),
    ) : this(bufferId, content, expiresAt, type, streamId, mutableMapOf())

    /**
     * The buffer identifier, scoped to this WebSocket connection and lane. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun bufferId(): java.util.Optional<String> = bufferId.getOptional("buffer_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun bufferIdOrThrow(): String = bufferId.getRequired("buffer_id")

    /**
     * Declares the format of the audio that will be appended to a buffer. Encoded chunks must
     * concatenate into a single valid file; raw chunks must concatenate into valid samples in the
     * declared format. The schema requires this property. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun content(): java.util.Optional<BetaResponseContentPartBufferAudio> =
        content.getOptional("content")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun contentOrThrow(): BetaResponseContentPartBufferAudio = content.getRequired("content")

    /**
     * Unix timestamp in seconds when this unused buffer expires. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun expiresAt(): java.util.Optional<Long> = expiresAt.getOptional("expires_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun expiresAtOrThrow(): Long = expiresAt.getRequired("expires_at")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("content_part_buffer.created")) ->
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
     * The WebSocket lane. Omit this field to use the default lane. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun streamId(): java.util.Optional<String> = streamId.getOptional("stream_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun streamIdOrThrow(): String = streamId.getRequired("stream_id")

    /**
     * Returns the raw JSON value of [bufferId].
     *
     * Unlike [bufferId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("buffer_id") @ExcludeMissing fun _bufferId(): JsonField<String> = bufferId

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content")
    @ExcludeMissing
    fun _content(): JsonField<BetaResponseContentPartBufferAudio> = content

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_at") @ExcludeMissing fun _expiresAt(): JsonField<Long> = expiresAt

    /**
     * Returns the raw JSON value of [streamId].
     *
     * Unlike [streamId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stream_id") @ExcludeMissing fun _streamId(): JsonField<String> = streamId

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
            "buffer_id" to this.bufferId,
            "content" to this.content,
            "expires_at" to this.expiresAt,
            "type" to this.type,
            "stream_id" to this.streamId,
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
         * [BetaResponseContentPartBufferCreatedEvent].
         *
         * The following fields are required:
         * ```java
         * .bufferId()
         * .content()
         * .expiresAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseContentPartBufferCreatedEvent]. */
    class Builder internal constructor() {

        private var bufferId: JsonField<String>? = null
        private var content: JsonField<BetaResponseContentPartBufferAudio>? = null
        private var expiresAt: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("content_part_buffer.created")
        private var streamId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaResponseContentPartBufferCreatedEvent: BetaResponseContentPartBufferCreatedEvent
        ) = apply {
            bufferId = betaResponseContentPartBufferCreatedEvent.bufferId
            content = betaResponseContentPartBufferCreatedEvent.content
            expiresAt = betaResponseContentPartBufferCreatedEvent.expiresAt
            type = betaResponseContentPartBufferCreatedEvent.type
            streamId = betaResponseContentPartBufferCreatedEvent.streamId
            additionalProperties =
                betaResponseContentPartBufferCreatedEvent.additionalProperties.toMutableMap()
        }

        /** The buffer identifier, scoped to this WebSocket connection and lane. */
        fun bufferId(bufferId: String) = bufferId(JsonField.of(bufferId))

        /**
         * Sets [Builder.bufferId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bufferId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bufferId(bufferId: JsonField<String>) = apply { this.bufferId = bufferId }

        /**
         * Declares the format of the audio that will be appended to a buffer. Encoded chunks must
         * concatenate into a single valid file; raw chunks must concatenate into valid samples in
         * the declared format.
         */
        fun content(content: BetaResponseContentPartBufferAudio) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed
         * [BetaResponseContentPartBufferAudio] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<BetaResponseContentPartBufferAudio>) = apply {
            this.content = content
        }

        /** Unix timestamp in seconds when this unused buffer expires. */
        fun expiresAt(expiresAt: Long) = expiresAt(JsonField.of(expiresAt))

        /**
         * Sets [Builder.expiresAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun expiresAt(expiresAt: JsonField<Long>) = apply { this.expiresAt = expiresAt }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("content_part_buffer.created")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** The WebSocket lane. Omit this field to use the default lane. */
        fun streamId(streamId: String) = streamId(JsonField.of(streamId))

        /**
         * Sets [Builder.streamId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.streamId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun streamId(streamId: JsonField<String>) = apply { this.streamId = streamId }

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
         * Returns an immutable instance of [BetaResponseContentPartBufferCreatedEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bufferId()
         * .content()
         * .expiresAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseContentPartBufferCreatedEvent =
            BetaResponseContentPartBufferCreatedEvent(
                checkRequired("bufferId", bufferId),
                checkRequired("content", content),
                checkRequired("expiresAt", expiresAt),
                type,
                streamId,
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
    fun validate(): BetaResponseContentPartBufferCreatedEvent = apply {
        if (validated) {
            return@apply
        }

        bufferIdOrThrow()
        contentOrThrow().validate()
        expiresAtOrThrow()
        typeOrThrow()
        streamId()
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
        (if (bufferId.asKnown().isPresent) 1 else 0) +
            (content.asKnown().getOrNull()?.validity() ?: 0) +
            (if (expiresAt.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("content_part_buffer.created")) 1 else 0 } +
            (if (streamId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseContentPartBufferCreatedEvent &&
            bufferId == other.bufferId &&
            content == other.content &&
            expiresAt == other.expiresAt &&
            type == other.type &&
            streamId == other.streamId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(bufferId, content, expiresAt, type, streamId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseContentPartBufferCreatedEvent{bufferId=$bufferId, content=$content, expiresAt=$expiresAt, type=$type, streamId=$streamId, additionalProperties=$additionalProperties}"
}
