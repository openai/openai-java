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

/** Properties of the source video. */
class BetaResponseVideoMetadataInput
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val durationSeconds: JsonField<Double>,
    private val hasAudio: JsonField<Boolean>,
    private val height: JsonField<Long>,
    private val width: JsonField<Long>,
    private val sourceFps: JsonField<Double>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("duration_seconds")
        @ExcludeMissing
        durationSeconds: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("has_audio") @ExcludeMissing hasAudio: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("height") @ExcludeMissing height: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("width") @ExcludeMissing width: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("source_fps") @ExcludeMissing sourceFps: JsonField<Double> = JsonMissing.of(),
    ) : this(durationSeconds, hasAudio, height, width, sourceFps, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun durationSeconds(): java.util.Optional<Double> =
        durationSeconds.getOptional("duration_seconds")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun durationSecondsOrThrow(): Double = durationSeconds.getRequired("duration_seconds")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun hasAudio(): java.util.Optional<Boolean> = hasAudio.getOptional("has_audio")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun hasAudioOrThrow(): Boolean = hasAudio.getRequired("has_audio")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun height(): java.util.Optional<Long> = height.getOptional("height")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun heightOrThrow(): Long = height.getRequired("height")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun width(): java.util.Optional<Long> = width.getOptional("width")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun widthOrThrow(): Long = width.getRequired("width")

    /**
     * The source frame rate. Required for client-executed metadata calls. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun sourceFps(): java.util.Optional<Double> = sourceFps.getOptional("source_fps")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun sourceFpsOrThrow(): Double = sourceFps.getRequired("source_fps")

    /**
     * Returns the raw JSON value of [durationSeconds].
     *
     * Unlike [durationSeconds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("duration_seconds")
    @ExcludeMissing
    fun _durationSeconds(): JsonField<Double> = durationSeconds

    /**
     * Returns the raw JSON value of [hasAudio].
     *
     * Unlike [hasAudio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_audio") @ExcludeMissing fun _hasAudio(): JsonField<Boolean> = hasAudio

    /**
     * Returns the raw JSON value of [height].
     *
     * Unlike [height], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("height") @ExcludeMissing fun _height(): JsonField<Long> = height

    /**
     * Returns the raw JSON value of [width].
     *
     * Unlike [width], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("width") @ExcludeMissing fun _width(): JsonField<Long> = width

    /**
     * Returns the raw JSON value of [sourceFps].
     *
     * Unlike [sourceFps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source_fps") @ExcludeMissing fun _sourceFps(): JsonField<Double> = sourceFps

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
            "duration_seconds" to this.durationSeconds,
            "has_audio" to this.hasAudio,
            "height" to this.height,
            "width" to this.width,
            "source_fps" to this.sourceFps,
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
         * [BetaResponseVideoMetadataInput].
         *
         * The following fields are required:
         * ```java
         * .durationSeconds()
         * .hasAudio()
         * .height()
         * .width()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseVideoMetadataInput]. */
    class Builder internal constructor() {

        private var durationSeconds: JsonField<Double>? = null
        private var hasAudio: JsonField<Boolean>? = null
        private var height: JsonField<Long>? = null
        private var width: JsonField<Long>? = null
        private var sourceFps: JsonField<Double> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaResponseVideoMetadataInput: BetaResponseVideoMetadataInput) = apply {
            durationSeconds = betaResponseVideoMetadataInput.durationSeconds
            hasAudio = betaResponseVideoMetadataInput.hasAudio
            height = betaResponseVideoMetadataInput.height
            width = betaResponseVideoMetadataInput.width
            sourceFps = betaResponseVideoMetadataInput.sourceFps
            additionalProperties =
                betaResponseVideoMetadataInput.additionalProperties.toMutableMap()
        }

        fun durationSeconds(durationSeconds: Double) =
            durationSeconds(JsonField.of(durationSeconds))

        /**
         * Sets [Builder.durationSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.durationSeconds] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun durationSeconds(durationSeconds: JsonField<Double>) = apply {
            this.durationSeconds = durationSeconds
        }

        fun hasAudio(hasAudio: Boolean) = hasAudio(JsonField.of(hasAudio))

        /**
         * Sets [Builder.hasAudio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasAudio] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun hasAudio(hasAudio: JsonField<Boolean>) = apply { this.hasAudio = hasAudio }

        fun height(height: Long) = height(JsonField.of(height))

        /**
         * Sets [Builder.height] to an arbitrary JSON value.
         *
         * You should usually call [Builder.height] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun height(height: JsonField<Long>) = apply { this.height = height }

        fun width(width: Long) = width(JsonField.of(width))

        /**
         * Sets [Builder.width] to an arbitrary JSON value.
         *
         * You should usually call [Builder.width] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun width(width: JsonField<Long>) = apply { this.width = width }

        /** The source frame rate. Required for client-executed metadata calls. */
        fun sourceFps(sourceFps: Double?) = sourceFps(JsonField.ofNullable(sourceFps))

        /**
         * Alias for [Builder.sourceFps].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun sourceFps(sourceFps: Double) = sourceFps(sourceFps as Double?)

        /** Alias for calling [Builder.sourceFps] with `sourceFps.orElse(null)`. */
        fun sourceFps(sourceFps: Optional<Double>) = sourceFps(sourceFps.getOrNull())

        /**
         * Sets [Builder.sourceFps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceFps] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sourceFps(sourceFps: JsonField<Double>) = apply { this.sourceFps = sourceFps }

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
         * Returns an immutable instance of [BetaResponseVideoMetadataInput].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .durationSeconds()
         * .hasAudio()
         * .height()
         * .width()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseVideoMetadataInput =
            BetaResponseVideoMetadataInput(
                checkRequired("durationSeconds", durationSeconds),
                checkRequired("hasAudio", hasAudio),
                checkRequired("height", height),
                checkRequired("width", width),
                sourceFps,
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
    fun validate(): BetaResponseVideoMetadataInput = apply {
        if (validated) {
            return@apply
        }

        durationSecondsOrThrow()
        hasAudioOrThrow()
        heightOrThrow()
        widthOrThrow()
        sourceFps()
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
        (if (durationSeconds.asKnown().isPresent) 1 else 0) +
            (if (hasAudio.asKnown().isPresent) 1 else 0) +
            (if (height.asKnown().isPresent) 1 else 0) +
            (if (width.asKnown().isPresent) 1 else 0) +
            (if (sourceFps.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseVideoMetadataInput &&
            durationSeconds == other.durationSeconds &&
            hasAudio == other.hasAudio &&
            height == other.height &&
            width == other.width &&
            sourceFps == other.sourceFps &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(durationSeconds, hasAudio, height, width, sourceFps, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseVideoMetadataInput{durationSeconds=$durationSeconds, hasAudio=$hasAudio, height=$height, width=$width, sourceFps=$sourceFps, additionalProperties=$additionalProperties}"
}
