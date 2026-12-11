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

/**
 * Append successive chunks of one recording in order. Encode each chunk independently as standard
 * base64, without a data URL prefix, and wait for `content_part_buffer.appended` before appending
 * again or creating a response. Each append is limited to 256 KiB of decoded audio and 512 KiB of
 * control-event JSON. The complete clip must be at most 20 minutes and fit within the 50 MiB data
 * URL limit after base64 encoding, including its prefix. Do not replay an append after an error or
 * connection loss when acceptance is uncertain.
 */
class BetaResponseContentPartBufferAppendEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bufferId: JsonField<String>,
    private val data: JsonField<String>,
    private val type: JsonValue,
    private val streamId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("buffer_id") @ExcludeMissing bufferId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data") @ExcludeMissing data: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("stream_id") @ExcludeMissing streamId: JsonField<String> = JsonMissing.of(),
    ) : this(bufferId, data, type, streamId, mutableMapOf())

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
     * Independently encoded standard base64 audio bytes, without a data URL prefix. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun data(): java.util.Optional<String> = data.getOptional("data")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun dataOrThrow(): String = data.getRequired("data")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("content_part_buffer.append")) ->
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
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<String> = data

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
            "data" to this.data,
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
         * [BetaResponseContentPartBufferAppendEvent].
         *
         * The following fields are required:
         * ```java
         * .bufferId()
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseContentPartBufferAppendEvent]. */
    class Builder internal constructor() {

        private var bufferId: JsonField<String>? = null
        private var data: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("content_part_buffer.append")
        private var streamId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaResponseContentPartBufferAppendEvent: BetaResponseContentPartBufferAppendEvent
        ) = apply {
            bufferId = betaResponseContentPartBufferAppendEvent.bufferId
            data = betaResponseContentPartBufferAppendEvent.data
            type = betaResponseContentPartBufferAppendEvent.type
            streamId = betaResponseContentPartBufferAppendEvent.streamId
            additionalProperties =
                betaResponseContentPartBufferAppendEvent.additionalProperties.toMutableMap()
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

        /** Independently encoded standard base64 audio bytes, without a data URL prefix. */
        fun data(data: String) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<String>) = apply { this.data = data }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("content_part_buffer.append")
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
         * Returns an immutable instance of [BetaResponseContentPartBufferAppendEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bufferId()
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseContentPartBufferAppendEvent =
            BetaResponseContentPartBufferAppendEvent(
                checkRequired("bufferId", bufferId),
                checkRequired("data", data),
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
    fun validate(): BetaResponseContentPartBufferAppendEvent = apply {
        if (validated) {
            return@apply
        }

        bufferIdOrThrow()
        dataOrThrow()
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
            (if (data.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("content_part_buffer.append")) 1 else 0 } +
            (if (streamId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseContentPartBufferAppendEvent &&
            bufferId == other.bufferId &&
            data == other.data &&
            type == other.type &&
            streamId == other.streamId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(bufferId, data, type, streamId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseContentPartBufferAppendEvent{bufferId=$bufferId, data=$data, type=$type, streamId=$streamId, additionalProperties=$additionalProperties}"
}
