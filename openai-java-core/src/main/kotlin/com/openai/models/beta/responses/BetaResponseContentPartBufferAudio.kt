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
import kotlin.jvm.optionals.getOrNull

/**
 * Declares the format of the audio that will be appended to a buffer. Encoded chunks must
 * concatenate into a single valid file; raw chunks must concatenate into valid samples in the
 * declared format.
 */
class BetaResponseContentPartBufferAudio
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val format: JsonField<BetaResponseInputAudioFormat>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("format")
        @ExcludeMissing
        format: JsonField<BetaResponseInputAudioFormat> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(format, type, mutableMapOf())

    /**
     * Audio format. For WAV, MP3, M4A, WebM, and Ogg, omit `sample_rate`. For raw PCM, use
     * `audio/pcm` with an integer `sample_rate` from 8,000 to 48,000 Hz. Raw PCM must be mono,
     * signed 16-bit little-endian. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun format(): java.util.Optional<BetaResponseInputAudioFormat> = format.getOptional("format")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun formatOrThrow(): BetaResponseInputAudioFormat = format.getRequired("format")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("input_audio")) ->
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
     * Returns the raw JSON value of [format].
     *
     * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("format")
    @ExcludeMissing
    fun _format(): JsonField<BetaResponseInputAudioFormat> = format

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
        collectAllProperties(additionalProperties, "format" to this.format, "type" to this.type)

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
         * [BetaResponseContentPartBufferAudio].
         *
         * The following fields are required:
         * ```java
         * .format()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseContentPartBufferAudio]. */
    class Builder internal constructor() {

        private var format: JsonField<BetaResponseInputAudioFormat>? = null
        private var type: JsonValue = JsonValue.from("input_audio")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaResponseContentPartBufferAudio: BetaResponseContentPartBufferAudio) =
            apply {
                format = betaResponseContentPartBufferAudio.format
                type = betaResponseContentPartBufferAudio.type
                additionalProperties =
                    betaResponseContentPartBufferAudio.additionalProperties.toMutableMap()
            }

        /**
         * Audio format. For WAV, MP3, M4A, WebM, and Ogg, omit `sample_rate`. For raw PCM, use
         * `audio/pcm` with an integer `sample_rate` from 8,000 to 48,000 Hz. Raw PCM must be mono,
         * signed 16-bit little-endian.
         */
        fun format(format: BetaResponseInputAudioFormat) = format(JsonField.of(format))

        /**
         * Sets [Builder.format] to an arbitrary JSON value.
         *
         * You should usually call [Builder.format] with a well-typed [BetaResponseInputAudioFormat]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun format(format: JsonField<BetaResponseInputAudioFormat>) = apply { this.format = format }

        /**
         * Alias for calling [format] with
         * `BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(encodedAudioFormatParam)`.
         */
        fun format(
            encodedAudioFormatParam: BetaResponseInputAudioFormat.BetaEncodedAudioFormatParam
        ) = format(BetaResponseInputAudioFormat.ofEncodedAudioFormatParam(encodedAudioFormatParam))

        /** Alias for calling [format] with `BetaResponseInputAudioFormat.ofAudioPcm(audioPcm)`. */
        fun format(audioPcm: BetaResponseInputAudioFormat.BetaRawAudioFormatParam) =
            format(BetaResponseInputAudioFormat.ofAudioPcm(audioPcm))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("input_audio")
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
         * Returns an immutable instance of [BetaResponseContentPartBufferAudio].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .format()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseContentPartBufferAudio =
            BetaResponseContentPartBufferAudio(
                checkRequired("format", format),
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
    fun validate(): BetaResponseContentPartBufferAudio = apply {
        if (validated) {
            return@apply
        }

        formatOrThrow().validate()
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
        (format.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("input_audio")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseContentPartBufferAudio &&
            format == other.format &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(format, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseContentPartBufferAudio{format=$format, type=$type, additionalProperties=$additionalProperties}"
}
