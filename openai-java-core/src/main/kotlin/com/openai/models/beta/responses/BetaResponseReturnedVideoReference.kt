// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.legacyAdditionalProperties
import com.openai.core.serializableAdditionalProperties
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A stored video reference with its resolved execution mode and source ID. */
class BetaResponseReturnedVideoReference
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val execution: JsonField<Execution>,
    private val type: JsonValue,
    private val fileId: JsonField<String>,
    private val promptCacheBreakpoint: JsonField<PromptCacheBreakpoint>,
    private val videoId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("execution")
        @ExcludeMissing
        execution: JsonField<Execution> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("file_id") @ExcludeMissing fileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("prompt_cache_breakpoint")
        @ExcludeMissing
        promptCacheBreakpoint: JsonField<PromptCacheBreakpoint> = JsonMissing.of(),
        @JsonProperty("video_id") @ExcludeMissing videoId: JsonField<String> = JsonMissing.of(),
    ) : this(execution, type, fileId, promptCacheBreakpoint, videoId, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun execution(): java.util.Optional<Execution> = execution.getOptional("execution")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun executionOrThrow(): Execution = execution.getRequired("execution")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("input_video_reference")) ->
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
     * The uploaded file ID returned for server execution. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun fileId(): java.util.Optional<String> = fileId.getOptional("file_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun fileIdOrThrow(): String = fileId.getRequired("file_id")

    /**
     * Marks the exact end of a reusable prompt prefix. When `ttl` is omitted, the breakpoint
     * inherits the request's `prompt_cache_options.ttl`; the boundary is not rounded to a token
     * block. Returns empty if the JSON property is missing or null.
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
     * The local identifier returned for client execution. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun videoId(): java.util.Optional<String> = videoId.getOptional("video_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun videoIdOrThrow(): String = videoId.getRequired("video_id")

    /**
     * Returns the raw JSON value of [execution].
     *
     * Unlike [execution], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("execution") @ExcludeMissing fun _execution(): JsonField<Execution> = execution

    /**
     * Returns the raw JSON value of [fileId].
     *
     * Unlike [fileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_id") @ExcludeMissing fun _fileId(): JsonField<String> = fileId

    /**
     * Returns the raw JSON value of [promptCacheBreakpoint].
     *
     * Unlike [promptCacheBreakpoint], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prompt_cache_breakpoint")
    @ExcludeMissing
    fun _promptCacheBreakpoint(): JsonField<PromptCacheBreakpoint> = promptCacheBreakpoint

    /**
     * Returns the raw JSON value of [videoId].
     *
     * Unlike [videoId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("video_id") @ExcludeMissing fun _videoId(): JsonField<String> = videoId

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
            "execution" to this.execution,
            "type" to this.type,
            "file_id" to this.fileId,
            "prompt_cache_breakpoint" to this.promptCacheBreakpoint,
            "video_id" to this.videoId,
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
         * [BetaResponseReturnedVideoReference].
         *
         * The following fields are required:
         * ```java
         * .execution()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseReturnedVideoReference]. */
    class Builder internal constructor() {

        private var execution: JsonField<Execution>? = null
        private var type: JsonValue = JsonValue.from("input_video_reference")
        private var fileId: JsonField<String> = JsonMissing.of()
        private var promptCacheBreakpoint: JsonField<PromptCacheBreakpoint> = JsonMissing.of()
        private var videoId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaResponseReturnedVideoReference: BetaResponseReturnedVideoReference) =
            apply {
                execution = betaResponseReturnedVideoReference.execution
                type = betaResponseReturnedVideoReference.type
                fileId = betaResponseReturnedVideoReference.fileId
                promptCacheBreakpoint = betaResponseReturnedVideoReference.promptCacheBreakpoint
                videoId = betaResponseReturnedVideoReference.videoId
                additionalProperties =
                    betaResponseReturnedVideoReference.additionalProperties.toMutableMap()
            }

        fun execution(execution: Execution) = execution(JsonField.of(execution))

        /**
         * Sets [Builder.execution] to an arbitrary JSON value.
         *
         * You should usually call [Builder.execution] with a well-typed [Execution] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun execution(execution: JsonField<Execution>) = apply { this.execution = execution }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("input_video_reference")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** The uploaded file ID returned for server execution. */
        fun fileId(fileId: String) = fileId(JsonField.of(fileId))

        /**
         * Sets [Builder.fileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fileId(fileId: JsonField<String>) = apply { this.fileId = fileId }

        /**
         * Marks the exact end of a reusable prompt prefix. When `ttl` is omitted, the breakpoint
         * inherits the request's `prompt_cache_options.ttl`; the boundary is not rounded to a token
         * block.
         */
        fun promptCacheBreakpoint(promptCacheBreakpoint: PromptCacheBreakpoint) =
            promptCacheBreakpoint(JsonField.of(promptCacheBreakpoint))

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

        /** The local identifier returned for client execution. */
        fun videoId(videoId: String) = videoId(JsonField.of(videoId))

        /**
         * Sets [Builder.videoId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.videoId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun videoId(videoId: JsonField<String>) = apply { this.videoId = videoId }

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
         * Returns an immutable instance of [BetaResponseReturnedVideoReference].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .execution()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseReturnedVideoReference =
            BetaResponseReturnedVideoReference(
                checkRequired("execution", execution),
                type,
                fileId,
                promptCacheBreakpoint,
                videoId,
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
    fun validate(): BetaResponseReturnedVideoReference = apply {
        if (validated) {
            return@apply
        }

        executionOrThrow().validate()
        typeOrThrow()
        fileId()
        promptCacheBreakpoint().ifPresent { it.validate() }
        videoId()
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
        (execution.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("input_video_reference")) 1 else 0 } +
            (if (fileId.asKnown().isPresent) 1 else 0) +
            (promptCacheBreakpoint.asKnown().getOrNull()?.validity() ?: 0) +
            (if (videoId.asKnown().isPresent) 1 else 0)

    /** Where to read the video source. */
    class Execution @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val CLIENT = of("client")

            @JvmField val SERVER = of("server")

            @JvmStatic fun of(value: String) = Execution(JsonField.of(value))
        }

        /** An enum containing [Execution]'s known values. */
        enum class Known {
            CLIENT,
            SERVER,
        }

        /**
         * An enum containing [Execution]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Execution] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CLIENT,
            SERVER,
            /**
             * An enum member indicating that [Execution] was instantiated with an unknown value.
             */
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
                CLIENT -> Value.CLIENT
                SERVER -> Value.SERVER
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
                CLIENT -> Known.CLIENT
                SERVER -> Known.SERVER
                else -> throw OpenAIInvalidDataException("Unknown Execution: $value")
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
        fun validate(): Execution = apply {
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

            return other is Execution && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Marks the exact end of a reusable prompt prefix. When `ttl` is omitted, the breakpoint
     * inherits the request's `prompt_cache_options.ttl`; the boundary is not rounded to a token
     * block.
     */
    class PromptCacheBreakpoint
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val mode: JsonValue,
        private val ttl: JsonField<PromptCacheBreakpointTtl>,
        private val ttlFromAdditionalProperties: Boolean,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("mode") @ExcludeMissing mode: JsonValue = JsonMissing.of(),
            @JsonProperty("ttl")
            @ExcludeMissing
            ttl: JsonField<PromptCacheBreakpointTtl> = JsonMissing.of(),
        ) : this(mode, ttl, true, mutableMapOf())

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
            legacyAdditionalProperties(additionalProperties, mapOf("ttl" to ttl))

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> =
            serializableAdditionalProperties(additionalProperties, mapOf("ttl" to ttl))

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

            private var ttlFromAdditionalProperties = false
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCacheBreakpoint: PromptCacheBreakpoint) = apply {
                mode = promptCacheBreakpoint.mode
                ttl = promptCacheBreakpoint.ttl

                ttlFromAdditionalProperties = promptCacheBreakpoint.ttlFromAdditionalProperties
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
            fun ttl(ttl: JsonField<PromptCacheBreakpointTtl>) = apply {
                this.ttl = ttl
                ttlFromAdditionalProperties = false
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()

                if (ttlFromAdditionalProperties) ttl = JsonMissing.of()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                when (key) {
                    "ttl" -> {
                        ttl =
                            value
                                .asString()
                                .map<JsonField<PromptCacheBreakpointTtl>> {
                                    JsonField.of(PromptCacheBreakpointTtl.of(it))
                                }
                                .orElse(value)
                        ttlFromAdditionalProperties = true
                    }
                    else -> additionalProperties.put(key, value)
                }
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                additionalProperties.forEach { (key, value) -> putAdditionalProperty(key, value) }
            }

            fun removeAdditionalProperty(key: String) = apply {
                if (key == "ttl" && ttlFromAdditionalProperties) ttl = JsonMissing.of()
                additionalProperties.remove(key)
            }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [PromptCacheBreakpoint].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): PromptCacheBreakpoint =
                PromptCacheBreakpoint(
                    mode,
                    ttl,
                    ttlFromAdditionalProperties,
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

        return other is BetaResponseReturnedVideoReference &&
            execution == other.execution &&
            type == other.type &&
            fileId == other.fileId &&
            promptCacheBreakpoint == other.promptCacheBreakpoint &&
            videoId == other.videoId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(execution, type, fileId, promptCacheBreakpoint, videoId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseReturnedVideoReference{execution=$execution, type=$type, fileId=$fileId, promptCacheBreakpoint=$promptCacheBreakpoint, videoId=$videoId, additionalProperties=$additionalProperties}"
}
