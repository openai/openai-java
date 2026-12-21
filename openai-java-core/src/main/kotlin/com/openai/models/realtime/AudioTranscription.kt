// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.realtime

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class AudioTranscription
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val delay: JsonField<Delay>,
    private val keywords: JsonField<List<String>>,
    private val language: JsonField<String>,
    private val languages: JsonField<List<String>>,
    private val model: JsonField<Model>,
    private val prompt: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("delay") @ExcludeMissing delay: JsonField<Delay> = JsonMissing.of(),
        @JsonProperty("keywords")
        @ExcludeMissing
        keywords: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("languages")
        @ExcludeMissing
        languages: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
        @JsonProperty("prompt") @ExcludeMissing prompt: JsonField<String> = JsonMissing.of(),
    ) : this(
        delay,
        keywords.map { it.toImmutable() },
        language,
        languages.map { it.toImmutable() },
        model,
        prompt,
        mutableMapOf(),
    )

    /**
     * Controls how long the model waits before emitting transcription text. Higher values can
     * improve transcription accuracy at the cost of latency. Only supported with
     * `gpt-realtime-whisper` in GA Realtime sessions. Returns empty if the JSON property is missing
     * or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun delay(): java.util.Optional<Delay> = delay.getOptional("delay")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun delayOrThrow(): Delay = delay.getRequired("delay")

    /**
     * Words or phrases to guide transcription of the input audio. Supported by `gpt-transcribe` and
     * `gpt-live-transcribe`. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun keywords(): java.util.Optional<List<String>> = keywords.getOptional("keywords")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun keywordsOrThrow(): List<String> = keywords.getRequired("keywords")

    /**
     * An ISO-639-1 language code for models that accept a single hint. For `gpt-transcribe` and
     * `gpt-live-transcribe`, use `languages` instead. Do not send both fields. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun language(): java.util.Optional<String> = language.getOptional("language")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun languageOrThrow(): String = language.getRequired("language")

    /**
     * Possible languages of the input audio, in
     * [ISO-639-1](https://en.wikipedia.org/wiki/List_of_ISO_639-1_codes) format. Supported by
     * `gpt-transcribe` and `gpt-live-transcribe`. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun languages(): java.util.Optional<List<String>> = languages.getOptional("languages")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun languagesOrThrow(): List<String> = languages.getRequired("languages")

    /**
     * Use `gpt-live-transcribe` for
     * [live transcription](https://developers.openai.com/api/docs/guides/realtime-transcription).
     * This model does not support voice activity detection (VAD). To update a transcription session
     * over WebSocket, send `session.update` with `session.type` set to `transcription`. Set
     * `session.audio.input.transcription` to the model and language configuration and
     * `session.audio.input.turn_detection` to `null`. If you omit `turn_detection`, models that
     * support VAD keep the current setting. Switching to `gpt-live-transcribe` disables VAD even
     * when you omit the field. Use `gpt-transcribe` for committed audio over WebSocket. The legacy
     * Whisper 1 and GPT-4o transcription models are scheduled to shut down on February 26, 2027.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun model(): java.util.Optional<Model> = model.getOptional("model")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun modelOrThrow(): Model = model.getRequired("model")

    /**
     * Provide context about the recording, such as its topic or setting, for `gpt-live-transcribe`
     * or `gpt-transcribe`. Use `keywords` for specific terms. The `gpt-realtime-whisper` model does
     * not support prompts. For legacy `whisper-1` requests, supply a
     * [list of keywords](https://developers.openai.com/api/docs/guides/speech-to-text#prompting).
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun prompt(): java.util.Optional<String> = prompt.getOptional("prompt")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun promptOrThrow(): String = prompt.getRequired("prompt")

    /**
     * Returns the raw JSON value of [delay].
     *
     * Unlike [delay], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("delay") @ExcludeMissing fun _delay(): JsonField<Delay> = delay

    /**
     * Returns the raw JSON value of [keywords].
     *
     * Unlike [keywords], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("keywords") @ExcludeMissing fun _keywords(): JsonField<List<String>> = keywords

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [languages].
     *
     * Unlike [languages], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("languages") @ExcludeMissing fun _languages(): JsonField<List<String>> = languages

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

    /**
     * Returns the raw JSON value of [prompt].
     *
     * Unlike [prompt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prompt") @ExcludeMissing fun _prompt(): JsonField<String> = prompt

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
            "delay" to this.delay,
            "keywords" to this.keywords,
            "language" to this.language,
            "languages" to this.languages,
            "model" to this.model,
            "prompt" to this.prompt,
        )

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [AudioTranscription]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AudioTranscription]. */
    class Builder internal constructor() {

        private var delay: JsonField<Delay> = JsonMissing.of()
        private var keywords: JsonField<MutableList<String>>? = null
        private var language: JsonField<String> = JsonMissing.of()
        private var languages: JsonField<MutableList<String>>? = null
        private var model: JsonField<Model> = JsonMissing.of()
        private var prompt: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(audioTranscription: AudioTranscription) = apply {
            delay = audioTranscription.delay
            keywords = audioTranscription.keywords.map { it.toMutableList() }
            language = audioTranscription.language
            languages = audioTranscription.languages.map { it.toMutableList() }
            model = audioTranscription.model
            prompt = audioTranscription.prompt
            additionalProperties = audioTranscription.additionalProperties.toMutableMap()
        }

        /**
         * Controls how long the model waits before emitting transcription text. Higher values can
         * improve transcription accuracy at the cost of latency. Only supported with
         * `gpt-realtime-whisper` in GA Realtime sessions.
         */
        fun delay(delay: Delay) = delay(JsonField.of(delay))

        /**
         * Sets [Builder.delay] to an arbitrary JSON value.
         *
         * You should usually call [Builder.delay] with a well-typed [Delay] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun delay(delay: JsonField<Delay>) = apply { this.delay = delay }

        /**
         * Words or phrases to guide transcription of the input audio. Supported by `gpt-transcribe`
         * and `gpt-live-transcribe`.
         */
        fun keywords(keywords: List<String>) = keywords(JsonField.of(keywords))

        /**
         * Sets [Builder.keywords] to an arbitrary JSON value.
         *
         * You should usually call [Builder.keywords] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun keywords(keywords: JsonField<List<String>>) = apply {
            this.keywords = keywords.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [keywords].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addKeyword(keyword: String) = apply {
            keywords =
                (keywords?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("keywords", it).add(keyword)
                }
        }

        /**
         * An ISO-639-1 language code for models that accept a single hint. For `gpt-transcribe` and
         * `gpt-live-transcribe`, use `languages` instead. Do not send both fields.
         */
        fun language(language: String) = language(JsonField.of(language))

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: JsonField<String>) = apply { this.language = language }

        /**
         * Possible languages of the input audio, in
         * [ISO-639-1](https://en.wikipedia.org/wiki/List_of_ISO_639-1_codes) format. Supported by
         * `gpt-transcribe` and `gpt-live-transcribe`.
         */
        fun languages(languages: List<String>) = languages(JsonField.of(languages))

        /**
         * Sets [Builder.languages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.languages] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun languages(languages: JsonField<List<String>>) = apply {
            this.languages = languages.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [languages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLanguage(language: String) = apply {
            languages =
                (languages?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("languages", it).add(language)
                }
        }

        /**
         * Use `gpt-live-transcribe` for
         * [live transcription](https://developers.openai.com/api/docs/guides/realtime-transcription).
         * This model does not support voice activity detection (VAD). To update a transcription
         * session over WebSocket, send `session.update` with `session.type` set to `transcription`.
         * Set `session.audio.input.transcription` to the model and language configuration and
         * `session.audio.input.turn_detection` to `null`. If you omit `turn_detection`, models that
         * support VAD keep the current setting. Switching to `gpt-live-transcribe` disables VAD
         * even when you omit the field. Use `gpt-transcribe` for committed audio over WebSocket.
         * The legacy Whisper 1 and GPT-4o transcription models are scheduled to shut down on
         * February 26, 2027.
         */
        fun model(model: Model) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { this.model = model }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = model(Model.of(value))

        /**
         * Provide context about the recording, such as its topic or setting, for
         * `gpt-live-transcribe` or `gpt-transcribe`. Use `keywords` for specific terms. The
         * `gpt-realtime-whisper` model does not support prompts. For legacy `whisper-1` requests,
         * supply a
         * [list of keywords](https://developers.openai.com/api/docs/guides/speech-to-text#prompting).
         */
        fun prompt(prompt: String) = prompt(JsonField.of(prompt))

        /**
         * Sets [Builder.prompt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prompt] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun prompt(prompt: JsonField<String>) = apply { this.prompt = prompt }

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
         * Returns an immutable instance of [AudioTranscription].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AudioTranscription =
            AudioTranscription(
                delay,
                (keywords ?: JsonMissing.of()).map { it.toImmutable() },
                language,
                (languages ?: JsonMissing.of()).map { it.toImmutable() },
                model,
                prompt,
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
    fun validate(): AudioTranscription = apply {
        if (validated) {
            return@apply
        }

        delay().ifPresent { it.validate() }
        keywords()
        language()
        languages()
        model()
        prompt()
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
        (delay.asKnown().getOrNull()?.validity() ?: 0) +
            (keywords.asKnown().getOrNull()?.size ?: 0) +
            (if (language.asKnown().isPresent) 1 else 0) +
            (languages.asKnown().getOrNull()?.size ?: 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (if (prompt.asKnown().isPresent) 1 else 0)

    /**
     * Controls how long the model waits before emitting transcription text. Higher values can
     * improve transcription accuracy at the cost of latency. Only supported with
     * `gpt-realtime-whisper` in GA Realtime sessions.
     */
    class Delay @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val MINIMAL = of("minimal")

            @JvmField val LOW = of("low")

            @JvmField val MEDIUM = of("medium")

            @JvmField val HIGH = of("high")

            @JvmField val XHIGH = of("xhigh")

            @JvmStatic fun of(value: String) = Delay(JsonField.of(value))
        }

        /** An enum containing [Delay]'s known values. */
        enum class Known {
            MINIMAL,
            LOW,
            MEDIUM,
            HIGH,
            XHIGH,
        }

        /**
         * An enum containing [Delay]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Delay] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MINIMAL,
            LOW,
            MEDIUM,
            HIGH,
            XHIGH,
            /** An enum member indicating that [Delay] was instantiated with an unknown value. */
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
                MINIMAL -> Value.MINIMAL
                LOW -> Value.LOW
                MEDIUM -> Value.MEDIUM
                HIGH -> Value.HIGH
                XHIGH -> Value.XHIGH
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
                MINIMAL -> Known.MINIMAL
                LOW -> Known.LOW
                MEDIUM -> Known.MEDIUM
                HIGH -> Known.HIGH
                XHIGH -> Known.XHIGH
                else -> throw OpenAIInvalidDataException("Unknown Delay: $value")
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
        fun validate(): Delay = apply {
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

            return other is Delay && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Use `gpt-live-transcribe` for
     * [live transcription](https://developers.openai.com/api/docs/guides/realtime-transcription).
     * This model does not support voice activity detection (VAD). To update a transcription session
     * over WebSocket, send `session.update` with `session.type` set to `transcription`. Set
     * `session.audio.input.transcription` to the model and language configuration and
     * `session.audio.input.turn_detection` to `null`. If you omit `turn_detection`, models that
     * support VAD keep the current setting. Switching to `gpt-live-transcribe` disables VAD even
     * when you omit the field. Use `gpt-transcribe` for committed audio over WebSocket. The legacy
     * Whisper 1 and GPT-4o transcription models are scheduled to shut down on February 26, 2027.
     */
    class Model @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val WHISPER_1 = of("whisper-1")

            @JvmField val GPT_TRANSCRIBE = of("gpt-transcribe")

            @JvmField val GPT_LIVE_TRANSCRIBE = of("gpt-live-transcribe")

            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_TRANSCRIBE = of("gpt-4o-mini-transcribe")

            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_MINI_TRANSCRIBE_2025_12_15 = of("gpt-4o-mini-transcribe-2025-12-15")

            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_TRANSCRIBE = of("gpt-4o-transcribe")

            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_4O_TRANSCRIBE_DIARIZE = of("gpt-4o-transcribe-diarize")

            @JvmField val GPT_REALTIME_WHISPER = of("gpt-realtime-whisper")

            @JvmStatic fun of(value: String) = Model(JsonField.of(value))
        }

        /** An enum containing [Model]'s known values. */
        enum class Known {
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            WHISPER_1,
            GPT_TRANSCRIBE,
            GPT_LIVE_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_TRANSCRIBE_2025_12_15,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_TRANSCRIBE_DIARIZE,
            GPT_REALTIME_WHISPER,
        }

        /**
         * An enum containing [Model]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Model] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            WHISPER_1,
            GPT_TRANSCRIBE,
            GPT_LIVE_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_MINI_TRANSCRIBE_2025_12_15,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_TRANSCRIBE,
            @Deprecated(
                "Announced shutdown date: 2027-02-26. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_4O_TRANSCRIBE_DIARIZE,
            GPT_REALTIME_WHISPER,
            /** An enum member indicating that [Model] was instantiated with an unknown value. */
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
                WHISPER_1 -> Value.WHISPER_1
                GPT_TRANSCRIBE -> Value.GPT_TRANSCRIBE
                GPT_LIVE_TRANSCRIBE -> Value.GPT_LIVE_TRANSCRIBE
                GPT_4O_MINI_TRANSCRIBE -> Value.GPT_4O_MINI_TRANSCRIBE
                GPT_4O_MINI_TRANSCRIBE_2025_12_15 -> Value.GPT_4O_MINI_TRANSCRIBE_2025_12_15
                GPT_4O_TRANSCRIBE -> Value.GPT_4O_TRANSCRIBE
                GPT_4O_TRANSCRIBE_DIARIZE -> Value.GPT_4O_TRANSCRIBE_DIARIZE
                GPT_REALTIME_WHISPER -> Value.GPT_REALTIME_WHISPER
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
                WHISPER_1 -> Known.WHISPER_1
                GPT_TRANSCRIBE -> Known.GPT_TRANSCRIBE
                GPT_LIVE_TRANSCRIBE -> Known.GPT_LIVE_TRANSCRIBE
                GPT_4O_MINI_TRANSCRIBE -> Known.GPT_4O_MINI_TRANSCRIBE
                GPT_4O_MINI_TRANSCRIBE_2025_12_15 -> Known.GPT_4O_MINI_TRANSCRIBE_2025_12_15
                GPT_4O_TRANSCRIBE -> Known.GPT_4O_TRANSCRIBE
                GPT_4O_TRANSCRIBE_DIARIZE -> Known.GPT_4O_TRANSCRIBE_DIARIZE
                GPT_REALTIME_WHISPER -> Known.GPT_REALTIME_WHISPER
                else -> throw OpenAIInvalidDataException("Unknown Model: $value")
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
        fun validate(): Model = apply {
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

            return other is Model && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AudioTranscription &&
            delay == other.delay &&
            keywords == other.keywords &&
            language == other.language &&
            languages == other.languages &&
            model == other.model &&
            prompt == other.prompt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(delay, keywords, language, languages, model, prompt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AudioTranscription{delay=$delay, keywords=$keywords, language=$language, languages=$languages, model=$model, prompt=$prompt, additionalProperties=$additionalProperties}"
}
