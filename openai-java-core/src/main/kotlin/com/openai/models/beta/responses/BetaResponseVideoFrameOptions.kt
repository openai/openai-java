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

/** Frame sampling, resizing, and crop options for a video read. */
class BetaResponseVideoFrameOptions
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val fps: JsonField<Double>,
    private val crop: JsonField<Crop>,
    private val size: JsonField<Size>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("fps") @ExcludeMissing fps: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("crop") @ExcludeMissing crop: JsonField<Crop> = JsonMissing.of(),
        @JsonProperty("size") @ExcludeMissing size: JsonField<Size> = JsonMissing.of(),
    ) : this(fps, crop, size, mutableMapOf())

    /**
     * The requested frame sampling rate in frames per second. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun fps(): java.util.Optional<Double> = fps.getOptional("fps")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun fpsOrThrow(): Double = fps.getRequired("fps")

    /**
     * A rectangle in full-resolution display pixels measured from the top-left corner of the
     * source. Apply the crop before resizing. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun crop(): java.util.Optional<Crop> = crop.getOptional("crop")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun cropOrThrow(): Crop = crop.getRequired("crop")

    /**
     * The output frame dimensions in pixels after cropping. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun size(): java.util.Optional<Size> = size.getOptional("size")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun sizeOrThrow(): Size = size.getRequired("size")

    /**
     * Returns the raw JSON value of [fps].
     *
     * Unlike [fps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fps") @ExcludeMissing fun _fps(): JsonField<Double> = fps

    /**
     * Returns the raw JSON value of [crop].
     *
     * Unlike [crop], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("crop") @ExcludeMissing fun _crop(): JsonField<Crop> = crop

    /**
     * Returns the raw JSON value of [size].
     *
     * Unlike [size], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<Size> = size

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
            "fps" to this.fps,
            "crop" to this.crop,
            "size" to this.size,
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
         * [BetaResponseVideoFrameOptions].
         *
         * The following fields are required:
         * ```java
         * .fps()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseVideoFrameOptions]. */
    class Builder internal constructor() {

        private var fps: JsonField<Double>? = null
        private var crop: JsonField<Crop> = JsonMissing.of()
        private var size: JsonField<Size> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaResponseVideoFrameOptions: BetaResponseVideoFrameOptions) = apply {
            fps = betaResponseVideoFrameOptions.fps
            crop = betaResponseVideoFrameOptions.crop
            size = betaResponseVideoFrameOptions.size
            additionalProperties = betaResponseVideoFrameOptions.additionalProperties.toMutableMap()
        }

        /** The requested frame sampling rate in frames per second. */
        fun fps(fps: Double) = fps(JsonField.of(fps))

        /**
         * Sets [Builder.fps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fps] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fps(fps: JsonField<Double>) = apply { this.fps = fps }

        /**
         * A rectangle in full-resolution display pixels measured from the top-left corner of the
         * source. Apply the crop before resizing.
         */
        fun crop(crop: Crop?) = crop(JsonField.ofNullable(crop))

        /** Alias for calling [Builder.crop] with `crop.orElse(null)`. */
        fun crop(crop: Optional<Crop>) = crop(crop.getOrNull())

        /**
         * Sets [Builder.crop] to an arbitrary JSON value.
         *
         * You should usually call [Builder.crop] with a well-typed [Crop] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun crop(crop: JsonField<Crop>) = apply { this.crop = crop }

        /** The output frame dimensions in pixels after cropping. */
        fun size(size: Size?) = size(JsonField.ofNullable(size))

        /** Alias for calling [Builder.size] with `size.orElse(null)`. */
        fun size(size: Optional<Size>) = size(size.getOrNull())

        /**
         * Sets [Builder.size] to an arbitrary JSON value.
         *
         * You should usually call [Builder.size] with a well-typed [Size] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun size(size: JsonField<Size>) = apply { this.size = size }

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
         * Returns an immutable instance of [BetaResponseVideoFrameOptions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .fps()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseVideoFrameOptions =
            BetaResponseVideoFrameOptions(
                checkRequired("fps", fps),
                crop,
                size,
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
    fun validate(): BetaResponseVideoFrameOptions = apply {
        if (validated) {
            return@apply
        }

        fpsOrThrow()
        crop().ifPresent { it.validate() }
        size().ifPresent { it.validate() }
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
        (if (fps.asKnown().isPresent) 1 else 0) +
            (crop.asKnown().getOrNull()?.validity() ?: 0) +
            (size.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * A rectangle in full-resolution display pixels measured from the top-left corner of the
     * source. Apply the crop before resizing.
     */
    class Crop
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val height: JsonField<Long>,
        private val width: JsonField<Long>,
        private val x: JsonField<Long>,
        private val y: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("height") @ExcludeMissing height: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("width") @ExcludeMissing width: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("x") @ExcludeMissing x: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("y") @ExcludeMissing y: JsonField<Long> = JsonMissing.of(),
        ) : this(height, width, x, y, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun height(): java.util.Optional<Long> = height.getOptional("height")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun heightOrThrow(): Long = height.getRequired("height")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun width(): java.util.Optional<Long> = width.getOptional("width")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun widthOrThrow(): Long = width.getRequired("width")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun x(): java.util.Optional<Long> = x.getOptional("x")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun xOrThrow(): Long = x.getRequired("x")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun y(): java.util.Optional<Long> = y.getOptional("y")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun yOrThrow(): Long = y.getRequired("y")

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
         * Returns the raw JSON value of [x].
         *
         * Unlike [x], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("x") @ExcludeMissing fun _x(): JsonField<Long> = x

        /**
         * Returns the raw JSON value of [y].
         *
         * Unlike [y], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("y") @ExcludeMissing fun _y(): JsonField<Long> = y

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
                "height" to this.height,
                "width" to this.width,
                "x" to this.x,
                "y" to this.y,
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
             * Returns a mutable builder for constructing an instance of [Crop].
             *
             * The following fields are required:
             * ```java
             * .height()
             * .width()
             * .x()
             * .y()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Crop]. */
        class Builder internal constructor() {

            private var height: JsonField<Long>? = null
            private var width: JsonField<Long>? = null
            private var x: JsonField<Long>? = null
            private var y: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(crop: Crop) = apply {
                height = crop.height
                width = crop.width
                x = crop.x
                y = crop.y
                additionalProperties = crop.additionalProperties.toMutableMap()
            }

            fun height(height: Long) = height(JsonField.of(height))

            /**
             * Sets [Builder.height] to an arbitrary JSON value.
             *
             * You should usually call [Builder.height] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun height(height: JsonField<Long>) = apply { this.height = height }

            fun width(width: Long) = width(JsonField.of(width))

            /**
             * Sets [Builder.width] to an arbitrary JSON value.
             *
             * You should usually call [Builder.width] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun width(width: JsonField<Long>) = apply { this.width = width }

            fun x(x: Long) = x(JsonField.of(x))

            /**
             * Sets [Builder.x] to an arbitrary JSON value.
             *
             * You should usually call [Builder.x] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun x(x: JsonField<Long>) = apply { this.x = x }

            fun y(y: Long) = y(JsonField.of(y))

            /**
             * Sets [Builder.y] to an arbitrary JSON value.
             *
             * You should usually call [Builder.y] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun y(y: JsonField<Long>) = apply { this.y = y }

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
             * Returns an immutable instance of [Crop].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .height()
             * .width()
             * .x()
             * .y()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Crop =
                Crop(
                    checkRequired("height", height),
                    checkRequired("width", width),
                    checkRequired("x", x),
                    checkRequired("y", y),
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
        fun validate(): Crop = apply {
            if (validated) {
                return@apply
            }

            heightOrThrow()
            widthOrThrow()
            xOrThrow()
            yOrThrow()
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
            (if (height.asKnown().isPresent) 1 else 0) +
                (if (width.asKnown().isPresent) 1 else 0) +
                (if (x.asKnown().isPresent) 1 else 0) +
                (if (y.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Crop &&
                height == other.height &&
                width == other.width &&
                x == other.x &&
                y == other.y &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(height, width, x, y, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Crop{height=$height, width=$width, x=$x, y=$y, additionalProperties=$additionalProperties}"
    }

    /** The output frame dimensions in pixels after cropping. */
    class Size
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val height: JsonField<Long>,
        private val width: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("height") @ExcludeMissing height: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("width") @ExcludeMissing width: JsonField<Long> = JsonMissing.of(),
        ) : this(height, width, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun height(): java.util.Optional<Long> = height.getOptional("height")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun heightOrThrow(): Long = height.getRequired("height")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun width(): java.util.Optional<Long> = width.getOptional("width")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun widthOrThrow(): Long = width.getRequired("width")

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
                "height" to this.height,
                "width" to this.width,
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
             * Returns a mutable builder for constructing an instance of [Size].
             *
             * The following fields are required:
             * ```java
             * .height()
             * .width()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Size]. */
        class Builder internal constructor() {

            private var height: JsonField<Long>? = null
            private var width: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(size: Size) = apply {
                height = size.height
                width = size.width
                additionalProperties = size.additionalProperties.toMutableMap()
            }

            fun height(height: Long) = height(JsonField.of(height))

            /**
             * Sets [Builder.height] to an arbitrary JSON value.
             *
             * You should usually call [Builder.height] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun height(height: JsonField<Long>) = apply { this.height = height }

            fun width(width: Long) = width(JsonField.of(width))

            /**
             * Sets [Builder.width] to an arbitrary JSON value.
             *
             * You should usually call [Builder.width] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun width(width: JsonField<Long>) = apply { this.width = width }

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
             * Returns an immutable instance of [Size].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .height()
             * .width()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Size =
                Size(
                    checkRequired("height", height),
                    checkRequired("width", width),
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
        fun validate(): Size = apply {
            if (validated) {
                return@apply
            }

            heightOrThrow()
            widthOrThrow()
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
            (if (height.asKnown().isPresent) 1 else 0) + (if (width.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Size &&
                height == other.height &&
                width == other.width &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(height, width, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Size{height=$height, width=$width, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseVideoFrameOptions &&
            fps == other.fps &&
            crop == other.crop &&
            size == other.size &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(fps, crop, size, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseVideoFrameOptions{fps=$fps, crop=$crop, size=$size, additionalProperties=$additionalProperties}"
}
