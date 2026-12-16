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
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Timestamped frames and audio for a requested video interval. */
class BetaResponseVideoMediaInput
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val audio: JsonField<Audio>,
    private val frames: JsonField<List<Frame>>,
    private val promptCacheBreakpoint: JsonField<PromptCacheBreakpoint>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("audio") @ExcludeMissing audio: JsonField<Audio> = JsonMissing.of(),
        @JsonProperty("frames") @ExcludeMissing frames: JsonField<List<Frame>> = JsonMissing.of(),
        @JsonProperty("prompt_cache_breakpoint")
        @ExcludeMissing
        promptCacheBreakpoint: JsonField<PromptCacheBreakpoint> = JsonMissing.of(),
    ) : this(audio, frames.map { it.toImmutable() }, promptCacheBreakpoint, mutableMapOf())

    /**
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun audio(): java.util.Optional<Audio> = audio.getOptional("audio")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun audioOrThrow(): Audio = audio.getRequired("audio")

    /**
     * Frames in strictly increasing timestamp order. For a client read, supply at least one frame
     * if frames were requested. For a server read, replay the returned media unchanged. The
     * requested interval may contain only audio or only frames, even when both were requested.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun frames(): java.util.Optional<List<Frame>> = frames.getOptional("frames")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun framesOrThrow(): List<Frame> = frames.getRequired("frames")

    /**
     * Marks the end of the prompt prefix through all frames and audio in this read. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun promptCacheBreakpoint(): java.util.Optional<PromptCacheBreakpoint> =
        promptCacheBreakpoint.getOptional("prompt_cache_breakpoint")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun promptCacheBreakpointOrThrow(): PromptCacheBreakpoint =
        promptCacheBreakpoint.getRequired("prompt_cache_breakpoint")

    /**
     * Returns the raw JSON value of [audio].
     *
     * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("audio") @ExcludeMissing fun _audio(): JsonField<Audio> = audio

    /**
     * Returns the raw JSON value of [frames].
     *
     * Unlike [frames], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("frames") @ExcludeMissing fun _frames(): JsonField<List<Frame>> = frames

    /**
     * Returns the raw JSON value of [promptCacheBreakpoint].
     *
     * Unlike [promptCacheBreakpoint], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prompt_cache_breakpoint")
    @ExcludeMissing
    fun _promptCacheBreakpoint(): JsonField<PromptCacheBreakpoint> = promptCacheBreakpoint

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
            "audio" to this.audio,
            "frames" to this.frames,
            "prompt_cache_breakpoint" to this.promptCacheBreakpoint,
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
         * Returns a mutable builder for constructing an instance of [BetaResponseVideoMediaInput].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseVideoMediaInput]. */
    class Builder internal constructor() {

        private var audio: JsonField<Audio> = JsonMissing.of()
        private var frames: JsonField<MutableList<Frame>>? = null
        private var promptCacheBreakpoint: JsonField<PromptCacheBreakpoint> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaResponseVideoMediaInput: BetaResponseVideoMediaInput) = apply {
            audio = betaResponseVideoMediaInput.audio
            frames = betaResponseVideoMediaInput.frames.map { it.toMutableList() }
            promptCacheBreakpoint = betaResponseVideoMediaInput.promptCacheBreakpoint
            additionalProperties = betaResponseVideoMediaInput.additionalProperties.toMutableMap()
        }

        fun audio(audio: Audio?) = audio(JsonField.ofNullable(audio))

        /** Alias for calling [Builder.audio] with `audio.orElse(null)`. */
        fun audio(audio: Optional<Audio>) = audio(audio.getOrNull())

        /**
         * Sets [Builder.audio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.audio] with a well-typed [Audio] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun audio(audio: JsonField<Audio>) = apply { this.audio = audio }

        /**
         * Frames in strictly increasing timestamp order. For a client read, supply at least one
         * frame if frames were requested. For a server read, replay the returned media unchanged.
         * The requested interval may contain only audio or only frames, even when both were
         * requested.
         */
        fun frames(frames: List<Frame>?) = frames(JsonField.ofNullable(frames))

        /** Alias for calling [Builder.frames] with `frames.orElse(null)`. */
        fun frames(frames: Optional<List<Frame>>) = frames(frames.getOrNull())

        /**
         * Sets [Builder.frames] to an arbitrary JSON value.
         *
         * You should usually call [Builder.frames] with a well-typed `List<Frame>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun frames(frames: JsonField<List<Frame>>) = apply {
            this.frames = frames.map { it.toMutableList() }
        }

        /**
         * Adds a single [Frame] to [frames].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFrame(frame: Frame) = apply {
            frames =
                (frames?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("frames", it).add(frame)
                }
        }

        /** Marks the end of the prompt prefix through all frames and audio in this read. */
        fun promptCacheBreakpoint(promptCacheBreakpoint: PromptCacheBreakpoint?) =
            promptCacheBreakpoint(JsonField.ofNullable(promptCacheBreakpoint))

        /**
         * Alias for calling [Builder.promptCacheBreakpoint] with
         * `promptCacheBreakpoint.orElse(null)`.
         */
        fun promptCacheBreakpoint(promptCacheBreakpoint: Optional<PromptCacheBreakpoint>) =
            promptCacheBreakpoint(promptCacheBreakpoint.getOrNull())

        /**
         * Sets [Builder.promptCacheBreakpoint] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCacheBreakpoint] with a well-typed
         * [PromptCacheBreakpoint] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun promptCacheBreakpoint(promptCacheBreakpoint: JsonField<PromptCacheBreakpoint>) = apply {
            this.promptCacheBreakpoint = promptCacheBreakpoint
        }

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
         * Returns an immutable instance of [BetaResponseVideoMediaInput].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaResponseVideoMediaInput =
            BetaResponseVideoMediaInput(
                audio,
                (frames ?: JsonMissing.of()).map { it.toImmutable() },
                promptCacheBreakpoint,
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
    fun validate(): BetaResponseVideoMediaInput = apply {
        if (validated) {
            return@apply
        }

        audio().ifPresent { it.validate() }
        frames().ifPresent { it.forEach { it.validate() } }
        promptCacheBreakpoint().ifPresent { it.validate() }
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
        (audio.asKnown().getOrNull()?.validity() ?: 0) +
            (frames.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (promptCacheBreakpoint.asKnown().getOrNull()?.validity() ?: 0)

    class Audio
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val audioUrl: JsonField<String>,
        private val startSeconds: JsonField<Double>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("audio_url")
            @ExcludeMissing
            audioUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("start_seconds")
            @ExcludeMissing
            startSeconds: JsonField<Double> = JsonMissing.of(),
        ) : this(audioUrl, startSeconds, mutableMapOf())

        /**
         * For a client read, supply one WAV or M4A recording at least 12.5 milliseconds long as an
         * inline base64 data URL. When replaying a server read, pass back the original `audio/pcm`
         * data URL unchanged. It contains mono 24 kHz PCM16 audio. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun audioUrl(): java.util.Optional<String> = audioUrl.getOptional("audio_url")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun audioUrlOrThrow(): String = audioUrl.getRequired("audio_url")

        /**
         * The recording's start time in source seconds. For a client-executed read, match the
         * requested start. A server read may start at the first available sample. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun startSeconds(): java.util.Optional<Double> = startSeconds.getOptional("start_seconds")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun startSecondsOrThrow(): Double = startSeconds.getRequired("start_seconds")

        /**
         * Returns the raw JSON value of [audioUrl].
         *
         * Unlike [audioUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audio_url") @ExcludeMissing fun _audioUrl(): JsonField<String> = audioUrl

        /**
         * Returns the raw JSON value of [startSeconds].
         *
         * Unlike [startSeconds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("start_seconds")
        @ExcludeMissing
        fun _startSeconds(): JsonField<Double> = startSeconds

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
                "audio_url" to this.audioUrl,
                "start_seconds" to this.startSeconds,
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
             * Returns a mutable builder for constructing an instance of [Audio].
             *
             * The following fields are required:
             * ```java
             * .audioUrl()
             * .startSeconds()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Audio]. */
        class Builder internal constructor() {

            private var audioUrl: JsonField<String>? = null
            private var startSeconds: JsonField<Double>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(audio: Audio) = apply {
                audioUrl = audio.audioUrl
                startSeconds = audio.startSeconds
                additionalProperties = audio.additionalProperties.toMutableMap()
            }

            /**
             * For a client read, supply one WAV or M4A recording at least 12.5 milliseconds long as
             * an inline base64 data URL. When replaying a server read, pass back the original
             * `audio/pcm` data URL unchanged. It contains mono 24 kHz PCM16 audio.
             */
            fun audioUrl(audioUrl: String) = audioUrl(JsonField.of(audioUrl))

            /**
             * Sets [Builder.audioUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audioUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audioUrl(audioUrl: JsonField<String>) = apply { this.audioUrl = audioUrl }

            /**
             * The recording's start time in source seconds. For a client-executed read, match the
             * requested start. A server read may start at the first available sample.
             */
            fun startSeconds(startSeconds: Double) = startSeconds(JsonField.of(startSeconds))

            /**
             * Sets [Builder.startSeconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startSeconds] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startSeconds(startSeconds: JsonField<Double>) = apply {
                this.startSeconds = startSeconds
            }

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
             * Returns an immutable instance of [Audio].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .audioUrl()
             * .startSeconds()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Audio =
                Audio(
                    checkRequired("audioUrl", audioUrl),
                    checkRequired("startSeconds", startSeconds),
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
        fun validate(): Audio = apply {
            if (validated) {
                return@apply
            }

            audioUrlOrThrow()
            startSecondsOrThrow()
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
            (if (audioUrl.asKnown().isPresent) 1 else 0) +
                (if (startSeconds.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Audio &&
                audioUrl == other.audioUrl &&
                startSeconds == other.startSeconds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(audioUrl, startSeconds, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Audio{audioUrl=$audioUrl, startSeconds=$startSeconds, additionalProperties=$additionalProperties}"
    }

    class Frame
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val imageUrl: JsonField<String>,
        private val timestampSeconds: JsonField<Double>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("image_url")
            @ExcludeMissing
            imageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timestamp_seconds")
            @ExcludeMissing
            timestampSeconds: JsonField<Double> = JsonMissing.of(),
        ) : this(imageUrl, timestampSeconds, mutableMapOf())

        /**
         * A PNG or JPEG frame as an inline base64 data URL. Each image may be up to 50 MiB before
         * base64 encoding. The schema requires this property. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun imageUrl(): java.util.Optional<String> = imageUrl.getOptional("image_url")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun imageUrlOrThrow(): String = imageUrl.getRequired("image_url")

        /**
         * The decoded frame's timestamp in source seconds. It must fall in the requested interval,
         * inclusive of the start and exclusive of the end, with the end capped at the source
         * duration. The schema requires this property. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun timestampSeconds(): java.util.Optional<Double> =
            timestampSeconds.getOptional("timestamp_seconds")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun timestampSecondsOrThrow(): Double = timestampSeconds.getRequired("timestamp_seconds")

        /**
         * Returns the raw JSON value of [imageUrl].
         *
         * Unlike [imageUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image_url") @ExcludeMissing fun _imageUrl(): JsonField<String> = imageUrl

        /**
         * Returns the raw JSON value of [timestampSeconds].
         *
         * Unlike [timestampSeconds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("timestamp_seconds")
        @ExcludeMissing
        fun _timestampSeconds(): JsonField<Double> = timestampSeconds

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
                "image_url" to this.imageUrl,
                "timestamp_seconds" to this.timestampSeconds,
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
             * Returns a mutable builder for constructing an instance of [Frame].
             *
             * The following fields are required:
             * ```java
             * .imageUrl()
             * .timestampSeconds()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Frame]. */
        class Builder internal constructor() {

            private var imageUrl: JsonField<String>? = null
            private var timestampSeconds: JsonField<Double>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(frame: Frame) = apply {
                imageUrl = frame.imageUrl
                timestampSeconds = frame.timestampSeconds
                additionalProperties = frame.additionalProperties.toMutableMap()
            }

            /**
             * A PNG or JPEG frame as an inline base64 data URL. Each image may be up to 50 MiB
             * before base64 encoding.
             */
            fun imageUrl(imageUrl: String) = imageUrl(JsonField.of(imageUrl))

            /**
             * Sets [Builder.imageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.imageUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun imageUrl(imageUrl: JsonField<String>) = apply { this.imageUrl = imageUrl }

            /**
             * The decoded frame's timestamp in source seconds. It must fall in the requested
             * interval, inclusive of the start and exclusive of the end, with the end capped at the
             * source duration.
             */
            fun timestampSeconds(timestampSeconds: Double) =
                timestampSeconds(JsonField.of(timestampSeconds))

            /**
             * Sets [Builder.timestampSeconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timestampSeconds] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timestampSeconds(timestampSeconds: JsonField<Double>) = apply {
                this.timestampSeconds = timestampSeconds
            }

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
             * Returns an immutable instance of [Frame].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .imageUrl()
             * .timestampSeconds()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Frame =
                Frame(
                    checkRequired("imageUrl", imageUrl),
                    checkRequired("timestampSeconds", timestampSeconds),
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
        fun validate(): Frame = apply {
            if (validated) {
                return@apply
            }

            imageUrlOrThrow()
            timestampSecondsOrThrow()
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
            (if (imageUrl.asKnown().isPresent) 1 else 0) +
                (if (timestampSeconds.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Frame &&
                imageUrl == other.imageUrl &&
                timestampSeconds == other.timestampSeconds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(imageUrl, timestampSeconds, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Frame{imageUrl=$imageUrl, timestampSeconds=$timestampSeconds, additionalProperties=$additionalProperties}"
    }

    /** Marks the end of the prompt prefix through all frames and audio in this read. */
    class PromptCacheBreakpoint
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val mode: JsonValue,
        private val ttl: JsonField<PromptCacheBreakpointTtl>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("mode") @ExcludeMissing mode: JsonValue = JsonMissing.of(),
            @JsonProperty("ttl")
            @ExcludeMissing
            ttl: JsonField<PromptCacheBreakpointTtl> = JsonMissing.of(),
        ) : this(mode, ttl, mutableMapOf())

        /**
         * The breakpoint mode. Always `explicit`. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun mode(): java.util.Optional<JsonValue> {
            val raw = mode
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("explicit")) ->
                    throw OpenAIInvalidDataException("`mode` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modeOrThrow(): JsonValue = mode().orElseGet { mode.getRequired("mode") }

        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<JsonValue> = mode

        /**
         * The minimum lifetime of this cache breakpoint. Defaults to the request TTL. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun ttl(): java.util.Optional<PromptCacheBreakpointTtl> = ttl.getOptional("ttl")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun ttlOrThrow(): PromptCacheBreakpointTtl = ttl.getRequired("ttl")

        /**
         * Returns the raw JSON value of [ttl].
         *
         * Unlike [ttl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ttl") @ExcludeMissing fun _ttl(): JsonField<PromptCacheBreakpointTtl> = ttl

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
            collectAllProperties(additionalProperties, "mode" to this.mode, "ttl" to this.ttl)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [PromptCacheBreakpoint].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PromptCacheBreakpoint]. */
        class Builder internal constructor() {

            private var mode: JsonValue = JsonValue.from("explicit")
            private var ttl: JsonField<PromptCacheBreakpointTtl> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheBreakpoint: PromptCacheBreakpoint) = apply {
                mode = promptCacheBreakpoint.mode
                ttl = promptCacheBreakpoint.ttl
                additionalProperties = promptCacheBreakpoint.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("explicit")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mode(mode: JsonValue) = apply { this.mode = mode }

            /** The minimum lifetime of this cache breakpoint. Defaults to the request TTL. */
            fun ttl(ttl: PromptCacheBreakpointTtl) = ttl(JsonField.of(ttl))

            /**
             * Sets [Builder.ttl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ttl] with a well-typed [PromptCacheBreakpointTtl]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun ttl(ttl: JsonField<PromptCacheBreakpointTtl>) = apply { this.ttl = ttl }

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
             * Returns an immutable instance of [PromptCacheBreakpoint].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): PromptCacheBreakpoint =
                PromptCacheBreakpoint(mode, ttl, additionalProperties.toMutableMap())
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
        fun validate(): PromptCacheBreakpoint = apply {
            if (validated) {
                return@apply
            }

            modeOrThrow()
            ttl().ifPresent { it.validate() }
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
            mode.let { if (it == JsonValue.from("explicit")) 1 else 0 } +
                (ttl.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PromptCacheBreakpoint &&
                mode == other.mode &&
                ttl == other.ttl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(mode, ttl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PromptCacheBreakpoint{mode=$mode, ttl=$ttl, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseVideoMediaInput &&
            audio == other.audio &&
            frames == other.frames &&
            promptCacheBreakpoint == other.promptCacheBreakpoint &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(audio, frames, promptCacheBreakpoint, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseVideoMediaInput{audio=$audio, frames=$frames, promptCacheBreakpoint=$promptCacheBreakpoint, additionalProperties=$additionalProperties}"
}
