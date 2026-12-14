// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.textwatermarking

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.checkKnown
import com.openai.core.collectAllProperties
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Replace a project's text watermarking selection or restore the organization default. The bare
 * model ID covers every `service_tier` except `ultrafast`, including `default`, `flex`, `fast`, and
 * `priority`. For `auto`, the resolved tier determines the selection. To enable both regular and
 * ultrafast requests where supported, send `{"enabled_model_ids":
 * ["gpt-5.6-sol", "gpt-5.6-sol (ultrafast)"]}`. Use the suffix only in watermarking settings. Keep
 * the bare model ID in generation requests. An empty object reads the current settings without
 * changing them. If the project cannot see all selected fine-tuned models, the read fails with HTTP
 * 409 and `error.code` set to `text_watermarking_selection_incomplete`. Restore access to read the
 * full list. The saved selection stays intact. A concurrent write can also return HTTP 409 with a
 * null error code. In that case, read the latest settings and retry. Available only to
 * organizations enabled for text watermarking. Otherwise, returns HTTP 403 with code
 * text_watermarking_unavailable, even with a valid Admin API key.
 */
class TextWatermarkingUpdateParams
private constructor(
    private val projectId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun projectId(): Optional<String> = Optional.ofNullable(projectId)

    /** @see Body.enabledModelIds */
    fun enabledModelIds(): java.util.Optional<List<String>> = body.enabledModelIds()

    /** @see Body.enabledModelIdsOrThrow */
    fun enabledModelIdsOrThrow(): List<String> = body.enabledModelIdsOrThrow()

    /** @see Body.source */
    fun source(): java.util.Optional<Source> = body.source()

    /** @see Body.sourceOrThrow */
    fun sourceOrThrow(): Source = body.sourceOrThrow()

    /**
     * Returns the raw JSON value of [enabledModelIds].
     *
     * Unlike [enabledModelIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabledModelIds(): JsonField<List<String>> = body._enabledModelIds()

    /**
     * Returns the raw JSON value of [source].
     *
     * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _source(): JsonField<Source> = body._source()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): TextWatermarkingUpdateParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [TextWatermarkingUpdateParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TextWatermarkingUpdateParams]. */
    class Builder internal constructor() {

        private var projectId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(textWatermarkingUpdateParams: TextWatermarkingUpdateParams) = apply {
            projectId = textWatermarkingUpdateParams.projectId
            body = textWatermarkingUpdateParams.body.toBuilder()
            additionalHeaders = textWatermarkingUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = textWatermarkingUpdateParams.additionalQueryParams.toBuilder()
        }

        fun projectId(projectId: String?) = apply { this.projectId = projectId }

        /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
        fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [enabledModelIds]
         * - [source]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Replace the selected model IDs. An empty list disables watermarking. Accepts at most 100
         * distinct model IDs; duplicates are ignored.
         */
        fun enabledModelIds(enabledModelIds: List<String>) = apply {
            body.enabledModelIds(enabledModelIds)
        }

        /**
         * Sets [Builder.enabledModelIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledModelIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun enabledModelIds(enabledModelIds: JsonField<List<String>>) = apply {
            body.enabledModelIds(enabledModelIds)
        }

        /**
         * Adds a single [String] to [enabledModelIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnabledModelId(enabledModelId: String) = apply {
            body.addEnabledModelId(enabledModelId)
        }

        /**
         * Use organization_default to restore inheritance without enabled_model_ids. Use
         * project_override with enabled_model_ids to create an override. A model list without
         * source also creates an override.
         */
        fun source(source: Source) = apply { body.source(source) }

        /**
         * Sets [Builder.source] to an arbitrary JSON value.
         *
         * You should usually call [Builder.source] with a well-typed [Source] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun source(source: JsonField<Source>) = apply { body.source(source) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [TextWatermarkingUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TextWatermarkingUpdateParams =
            TextWatermarkingUpdateParams(
                projectId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> projectId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabledModelIds: JsonField<List<String>>,
        private val source: JsonField<Source>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled_model_ids")
            @ExcludeMissing
            enabledModelIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("source") @ExcludeMissing source: JsonField<Source> = JsonMissing.of(),
        ) : this(enabledModelIds, source, mutableMapOf())

        /**
         * Replace the selected model IDs. An empty list disables watermarking. Accepts at most 100
         * distinct model IDs; duplicates are ignored. Returns empty if the JSON property is missing
         * or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun enabledModelIds(): java.util.Optional<List<String>> =
            enabledModelIds.getOptional("enabled_model_ids")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun enabledModelIdsOrThrow(): List<String> =
            enabledModelIds.getRequired("enabled_model_ids")

        /**
         * Use organization_default to restore inheritance without enabled_model_ids. Use
         * project_override with enabled_model_ids to create an override. A model list without
         * source also creates an override. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun source(): java.util.Optional<Source> = source.getOptional("source")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun sourceOrThrow(): Source = source.getRequired("source")

        /**
         * Returns the raw JSON value of [enabledModelIds].
         *
         * Unlike [enabledModelIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("enabled_model_ids")
        @ExcludeMissing
        fun _enabledModelIds(): JsonField<List<String>> = enabledModelIds

        /**
         * Returns the raw JSON value of [source].
         *
         * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<Source> = source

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
                "enabled_model_ids" to this.enabledModelIds,
                "source" to this.source,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var enabledModelIds: JsonField<MutableList<String>>? = null
            private var source: JsonField<Source> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                enabledModelIds = body.enabledModelIds.map { it.toMutableList() }
                source = body.source
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Replace the selected model IDs. An empty list disables watermarking. Accepts at most
             * 100 distinct model IDs; duplicates are ignored.
             */
            fun enabledModelIds(enabledModelIds: List<String>) =
                enabledModelIds(JsonField.of(enabledModelIds))

            /**
             * Sets [Builder.enabledModelIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabledModelIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun enabledModelIds(enabledModelIds: JsonField<List<String>>) = apply {
                this.enabledModelIds = enabledModelIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [enabledModelIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEnabledModelId(enabledModelId: String) = apply {
                enabledModelIds =
                    (enabledModelIds?.takeUnless { it.isMissing() }
                            ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("enabledModelIds", it).add(enabledModelId) }
            }

            /**
             * Use organization_default to restore inheritance without enabled_model_ids. Use
             * project_override with enabled_model_ids to create an override. A model list without
             * source also creates an override.
             */
            fun source(source: Source) = source(JsonField.of(source))

            /**
             * Sets [Builder.source] to an arbitrary JSON value.
             *
             * You should usually call [Builder.source] with a well-typed [Source] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun source(source: JsonField<Source>) = apply { this.source = source }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    (enabledModelIds ?: JsonMissing.of()).map { it.toImmutable() },
                    source,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            enabledModelIds()
            source().ifPresent { it.validate() }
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
            (enabledModelIds.asKnown().getOrNull()?.size ?: 0) +
                (source.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                enabledModelIds == other.enabledModelIds &&
                source == other.source &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(enabledModelIds, source, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{enabledModelIds=$enabledModelIds, source=$source, additionalProperties=$additionalProperties}"
    }

    /**
     * Use organization_default to restore inheritance without enabled_model_ids. Use
     * project_override with enabled_model_ids to create an override. A model list without source
     * also creates an override.
     */
    class Source @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ORGANIZATION_DEFAULT = of("organization_default")

            @JvmField val PROJECT_OVERRIDE = of("project_override")

            @JvmStatic fun of(value: String) = Source(JsonField.of(value))
        }

        /** An enum containing [Source]'s known values. */
        enum class Known {
            ORGANIZATION_DEFAULT,
            PROJECT_OVERRIDE,
        }

        /**
         * An enum containing [Source]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Source] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ORGANIZATION_DEFAULT,
            PROJECT_OVERRIDE,
            /** An enum member indicating that [Source] was instantiated with an unknown value. */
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
                ORGANIZATION_DEFAULT -> Value.ORGANIZATION_DEFAULT
                PROJECT_OVERRIDE -> Value.PROJECT_OVERRIDE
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
                ORGANIZATION_DEFAULT -> Known.ORGANIZATION_DEFAULT
                PROJECT_OVERRIDE -> Known.PROJECT_OVERRIDE
                else -> throw OpenAIInvalidDataException("Unknown Source: $value")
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
        fun validate(): Source = apply {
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

            return other is Source && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TextWatermarkingUpdateParams &&
            projectId == other.projectId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(projectId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "TextWatermarkingUpdateParams{projectId=$projectId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
