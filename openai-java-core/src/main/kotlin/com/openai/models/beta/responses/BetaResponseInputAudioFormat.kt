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
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Audio format. For WAV, MP3, M4A, WebM, and Ogg, omit `sample_rate`. For raw PCM, use `audio/pcm`
 * with an integer `sample_rate` from 8,000 to 48,000 Hz. Raw PCM must be mono, signed 16-bit
 * little-endian.
 */
@JsonDeserialize(using = BetaResponseInputAudioFormat.Deserializer::class)
@JsonSerialize(using = BetaResponseInputAudioFormat.Serializer::class)
class BetaResponseInputAudioFormat
private constructor(
    private val encodedAudioFormatParam: BetaEncodedAudioFormatParam? = null,
    private val audioPcm: BetaRawAudioFormatParam? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * A WAV, MP3, M4A, WebM, or Ogg container. Omit `sample_rate`; the container carries its audio
     * metadata.
     */
    fun encodedAudioFormatParam(): Optional<BetaEncodedAudioFormatParam> =
        Optional.ofNullable(encodedAudioFormatParam)

    /** Headerless mono, signed 16-bit little-endian PCM. Declare the actual source sample rate. */
    fun audioPcm(): Optional<BetaRawAudioFormatParam> = Optional.ofNullable(audioPcm)

    fun isEncodedAudioFormatParam(): Boolean = encodedAudioFormatParam != null

    fun isAudioPcm(): Boolean = audioPcm != null

    /**
     * A WAV, MP3, M4A, WebM, or Ogg container. Omit `sample_rate`; the container carries its audio
     * metadata.
     */
    fun asEncodedAudioFormatParam(): BetaEncodedAudioFormatParam =
        encodedAudioFormatParam.getOrThrow("encodedAudioFormatParam")

    /** Headerless mono, signed 16-bit little-endian PCM. Declare the actual source sample rate. */
    fun asAudioPcm(): BetaRawAudioFormatParam = audioPcm.getOrThrow("audioPcm")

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
     * Optional<String> result = betaResponseInputAudioFormat.accept(new BetaResponseInputAudioFormat.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitEncodedAudioFormatParam(BetaEncodedAudioFormatParam encodedAudioFormatParam) {
     *         return Optional.of(encodedAudioFormatParam.toString());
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
            encodedAudioFormatParam != null ->
                visitor.visitEncodedAudioFormatParam(encodedAudioFormatParam)
            audioPcm != null -> visitor.visitAudioPcm(audioPcm)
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
    fun validate(): BetaResponseInputAudioFormat = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitEncodedAudioFormatParam(
                    encodedAudioFormatParam: BetaEncodedAudioFormatParam
                ) {
                    encodedAudioFormatParam.validate()
                }

                override fun visitAudioPcm(audioPcm: BetaRawAudioFormatParam) {
                    audioPcm.validate()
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
                override fun visitEncodedAudioFormatParam(
                    encodedAudioFormatParam: BetaEncodedAudioFormatParam
                ) = encodedAudioFormatParam.validity()

                override fun visitAudioPcm(audioPcm: BetaRawAudioFormatParam) = audioPcm.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseInputAudioFormat &&
            encodedAudioFormatParam == other.encodedAudioFormatParam &&
            audioPcm == other.audioPcm &&
            (encodedAudioFormatParam != null || audioPcm != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (encodedAudioFormatParam == null && audioPcm == null) Objects.hash(_json)
        else Objects.hash(encodedAudioFormatParam, audioPcm)

    override fun toString(): String =
        when {
            encodedAudioFormatParam != null ->
                "BetaResponseInputAudioFormat{encodedAudioFormatParam=$encodedAudioFormatParam}"
            audioPcm != null -> "BetaResponseInputAudioFormat{audioPcm=$audioPcm}"
            _json != null -> "BetaResponseInputAudioFormat{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponseInputAudioFormat")
        }

    companion object {

        /**
         * A WAV, MP3, M4A, WebM, or Ogg container. Omit `sample_rate`; the container carries its
         * audio metadata.
         */
        @JvmStatic
        fun ofEncodedAudioFormatParam(encodedAudioFormatParam: BetaEncodedAudioFormatParam) =
            BetaResponseInputAudioFormat(encodedAudioFormatParam = encodedAudioFormatParam)

        /**
         * Headerless mono, signed 16-bit little-endian PCM. Declare the actual source sample rate.
         */
        @JvmStatic
        fun ofAudioPcm(audioPcm: BetaRawAudioFormatParam) =
            BetaResponseInputAudioFormat(audioPcm = audioPcm)
    }

    /**
     * An interface that defines how to map each variant of [BetaResponseInputAudioFormat] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /**
         * A WAV, MP3, M4A, WebM, or Ogg container. Omit `sample_rate`; the container carries its
         * audio metadata.
         */
        fun visitEncodedAudioFormatParam(encodedAudioFormatParam: BetaEncodedAudioFormatParam): T =
            unknown(JsonValue.from(encodedAudioFormatParam))

        /**
         * Headerless mono, signed 16-bit little-endian PCM. Declare the actual source sample rate.
         */
        fun visitAudioPcm(audioPcm: BetaRawAudioFormatParam): T = unknown(JsonValue.from(audioPcm))

        /**
         * Maps an unknown variant of [BetaResponseInputAudioFormat] to a value of type [T].
         *
         * An instance of [BetaResponseInputAudioFormat] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponseInputAudioFormat")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponseInputAudioFormat>(BetaResponseInputAudioFormat::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponseInputAudioFormat {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<BetaEncodedAudioFormatParam>())?.let {
                            BetaResponseInputAudioFormat(encodedAudioFormatParam = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaRawAudioFormatParam>())?.let {
                            BetaResponseInputAudioFormat(audioPcm = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> BetaResponseInputAudioFormat(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponseInputAudioFormat>(BetaResponseInputAudioFormat::class) {

        override fun serialize(
            value: BetaResponseInputAudioFormat,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.encodedAudioFormatParam != null ->
                    generator.writeObject(value.encodedAudioFormatParam)
                value.audioPcm != null -> generator.writeObject(value.audioPcm)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponseInputAudioFormat")
            }
        }
    }

    /**
     * A WAV, MP3, M4A, WebM, or Ogg container. Omit `sample_rate`; the container carries its audio
     * metadata.
     */
    class BetaEncodedAudioFormatParam
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val type: JsonField<Type>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of()
        ) : this(type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<Type> = type.getOptional("type")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): Type = type.getRequired("type")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
            collectAllProperties(additionalProperties, "type" to this.type)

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
             * [BetaEncodedAudioFormatParam].
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [BetaEncodedAudioFormatParam]. */
        class Builder internal constructor() {

            private var type: JsonField<Type>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(betaEncodedAudioFormatParam: BetaEncodedAudioFormatParam) = apply {
                type = betaEncodedAudioFormatParam.type
                additionalProperties =
                    betaEncodedAudioFormatParam.additionalProperties.toMutableMap()
            }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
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
             * Returns an immutable instance of [BetaEncodedAudioFormatParam].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): BetaEncodedAudioFormatParam =
                BetaEncodedAudioFormatParam(
                    checkRequired("type", type),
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
        fun validate(): BetaEncodedAudioFormatParam = apply {
            if (validated) {
                return@apply
            }

            typeOrThrow().validate()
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
        @JvmSynthetic internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0)

        class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val AUDIO_WAV = of("audio/wav")

                @JvmField val AUDIO_MPEG = of("audio/mpeg")

                @JvmField val AUDIO_MP4 = of("audio/mp4")

                @JvmField val AUDIO_WEBM = of("audio/webm")

                @JvmField val AUDIO_OGG = of("audio/ogg")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                AUDIO_WAV,
                AUDIO_MPEG,
                AUDIO_MP4,
                AUDIO_WEBM,
                AUDIO_OGG,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUDIO_WAV,
                AUDIO_MPEG,
                AUDIO_MP4,
                AUDIO_WEBM,
                AUDIO_OGG,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    AUDIO_WAV -> Value.AUDIO_WAV
                    AUDIO_MPEG -> Value.AUDIO_MPEG
                    AUDIO_MP4 -> Value.AUDIO_MP4
                    AUDIO_WEBM -> Value.AUDIO_WEBM
                    AUDIO_OGG -> Value.AUDIO_OGG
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
                    AUDIO_WAV -> Known.AUDIO_WAV
                    AUDIO_MPEG -> Known.AUDIO_MPEG
                    AUDIO_MP4 -> Known.AUDIO_MP4
                    AUDIO_WEBM -> Known.AUDIO_WEBM
                    AUDIO_OGG -> Known.AUDIO_OGG
                    else -> throw OpenAIInvalidDataException("Unknown Type: $value")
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

            return other is BetaEncodedAudioFormatParam &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "BetaEncodedAudioFormatParam{type=$type, additionalProperties=$additionalProperties}"
    }

    /** Headerless mono, signed 16-bit little-endian PCM. Declare the actual source sample rate. */
    class BetaRawAudioFormatParam
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val sampleRate: JsonField<Long>,
        private val type: JsonField<Type>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sample_rate")
            @ExcludeMissing
            sampleRate: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        ) : this(sampleRate, type, mutableMapOf())

        /**
         * Source sample rate in Hz, as an integer from 8,000 through 48,000. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun sampleRate(): java.util.Optional<Long> = sampleRate.getOptional("sample_rate")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sampleRateOrThrow(): Long = sampleRate.getRequired("sample_rate")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<Type> = type.getOptional("type")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun typeOrThrow(): Type = type.getRequired("type")

        /**
         * Returns the raw JSON value of [sampleRate].
         *
         * Unlike [sampleRate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sample_rate") @ExcludeMissing fun _sampleRate(): JsonField<Long> = sampleRate

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
                "sample_rate" to this.sampleRate,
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
             * Returns a mutable builder for constructing an instance of [BetaRawAudioFormatParam].
             *
             * The following fields are required:
             * ```java
             * .sampleRate()
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [BetaRawAudioFormatParam]. */
        class Builder internal constructor() {

            private var sampleRate: JsonField<Long>? = null
            private var type: JsonField<Type>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(betaRawAudioFormatParam: BetaRawAudioFormatParam) = apply {
                sampleRate = betaRawAudioFormatParam.sampleRate
                type = betaRawAudioFormatParam.type
                additionalProperties = betaRawAudioFormatParam.additionalProperties.toMutableMap()
            }

            /** Source sample rate in Hz, as an integer from 8,000 through 48,000. */
            fun sampleRate(sampleRate: Long) = sampleRate(JsonField.of(sampleRate))

            /**
             * Sets [Builder.sampleRate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sampleRate] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sampleRate(sampleRate: JsonField<Long>) = apply { this.sampleRate = sampleRate }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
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
             * Returns an immutable instance of [BetaRawAudioFormatParam].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .sampleRate()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): BetaRawAudioFormatParam =
                BetaRawAudioFormatParam(
                    checkRequired("sampleRate", sampleRate),
                    checkRequired("type", type),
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
        fun validate(): BetaRawAudioFormatParam = apply {
            if (validated) {
                return@apply
            }

            sampleRateOrThrow()
            typeOrThrow().validate()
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
            (if (sampleRate.asKnown().isPresent) 1 else 0) +
                (type.asKnown().getOrNull()?.validity() ?: 0)

        class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val AUDIO_PCM = of("audio/pcm")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                AUDIO_PCM
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUDIO_PCM,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    AUDIO_PCM -> Value.AUDIO_PCM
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
                    AUDIO_PCM -> Known.AUDIO_PCM
                    else -> throw OpenAIInvalidDataException("Unknown Type: $value")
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

            return other is BetaRawAudioFormatParam &&
                sampleRate == other.sampleRate &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(sampleRate, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "BetaRawAudioFormatParam{sampleRate=$sampleRate, type=$type, additionalProperties=$additionalProperties}"
    }
}
