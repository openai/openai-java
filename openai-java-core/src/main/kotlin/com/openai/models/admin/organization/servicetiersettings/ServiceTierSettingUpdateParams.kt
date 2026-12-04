// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.servicetiersettings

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
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.allMaxBy
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.admin.organization.projects.servicetiersettings.ProjectOptionalServiceTier
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Choose which service tiers requests in this organization can use. Requires organization.read and
 * organization.write. See
 * [`service_tier` in the Responses API](https://developers.openai.com/api/reference/resources/responses/methods/create).
 */
class ServiceTierSettingUpdateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Additional service tiers that requests in this organization can use. Use `"all"` to allow
     * current and future tiers, or `[]` to allow only Standard. Project settings and tier
     * eligibility still apply.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabledTiers(): EnabledTiers = body.enabledTiers()

    /**
     * Returns the raw JSON value of [enabledTiers].
     *
     * Unlike [enabledTiers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabledTiers(): JsonField<EnabledTiers> = body._enabledTiers()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ServiceTierSettingUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .enabledTiers()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ServiceTierSettingUpdateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(serviceTierSettingUpdateParams: ServiceTierSettingUpdateParams) = apply {
            body = serviceTierSettingUpdateParams.body.toBuilder()
            additionalHeaders = serviceTierSettingUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = serviceTierSettingUpdateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [enabledTiers]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Additional service tiers that requests in this organization can use. Use `"all"` to allow
         * current and future tiers, or `[]` to allow only Standard. Project settings and tier
         * eligibility still apply.
         */
        fun enabledTiers(enabledTiers: EnabledTiers) = apply { body.enabledTiers(enabledTiers) }

        /**
         * Sets [Builder.enabledTiers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledTiers] with a well-typed [EnabledTiers] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun enabledTiers(enabledTiers: JsonField<EnabledTiers>) = apply {
            body.enabledTiers(enabledTiers)
        }

        /** Alias for calling [enabledTiers] with `EnabledTiers.ofAll()`. */
        fun enabledTiersAll() = apply { body.enabledTiersAll() }

        /**
         * Alias for calling [enabledTiers] with
         * `EnabledTiers.ofProjectOptionalService(projectOptionalService)`.
         */
        fun enabledTiersOfProjectOptionalService(
            projectOptionalService: List<ProjectOptionalServiceTier>
        ) = apply { body.enabledTiersOfProjectOptionalService(projectOptionalService) }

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
         * Returns an immutable instance of [ServiceTierSettingUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .enabledTiers()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ServiceTierSettingUpdateParams =
            ServiceTierSettingUpdateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabledTiers: JsonField<EnabledTiers>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled_tiers")
            @ExcludeMissing
            enabledTiers: JsonField<EnabledTiers> = JsonMissing.of()
        ) : this(enabledTiers, mutableMapOf())

        /**
         * Additional service tiers that requests in this organization can use. Use `"all"` to allow
         * current and future tiers, or `[]` to allow only Standard. Project settings and tier
         * eligibility still apply.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun enabledTiers(): EnabledTiers = enabledTiers.getRequired("enabled_tiers")

        /**
         * Returns the raw JSON value of [enabledTiers].
         *
         * Unlike [enabledTiers], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("enabled_tiers")
        @ExcludeMissing
        fun _enabledTiers(): JsonField<EnabledTiers> = enabledTiers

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
            collectAllProperties(additionalProperties, "enabled_tiers" to this.enabledTiers)

        /**
         * Returns the legacy additional-properties view.
         *
         * @deprecated Use [_allProperties] to access both declared and additional JSON properties.
         *   This accessor retains its legacy additional-properties behavior.
         */
        @Deprecated("Use _allProperties() to access both declared and additional JSON properties.")
        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .enabledTiers()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var enabledTiers: JsonField<EnabledTiers>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                enabledTiers = body.enabledTiers
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Additional service tiers that requests in this organization can use. Use `"all"` to
             * allow current and future tiers, or `[]` to allow only Standard. Project settings and
             * tier eligibility still apply.
             */
            fun enabledTiers(enabledTiers: EnabledTiers) = enabledTiers(JsonField.of(enabledTiers))

            /**
             * Sets [Builder.enabledTiers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabledTiers] with a well-typed [EnabledTiers] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabledTiers(enabledTiers: JsonField<EnabledTiers>) = apply {
                this.enabledTiers = enabledTiers
            }

            /** Alias for calling [enabledTiers] with `EnabledTiers.ofAll()`. */
            fun enabledTiersAll() = enabledTiers(EnabledTiers.ofAll())

            /**
             * Alias for calling [enabledTiers] with
             * `EnabledTiers.ofProjectOptionalService(projectOptionalService)`.
             */
            fun enabledTiersOfProjectOptionalService(
                projectOptionalService: List<ProjectOptionalServiceTier>
            ) = enabledTiers(EnabledTiers.ofProjectOptionalService(projectOptionalService))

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
             *
             * The following fields are required:
             * ```java
             * .enabledTiers()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("enabledTiers", enabledTiers),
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

            enabledTiers().validate()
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
        internal fun validity(): Int = (enabledTiers.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                enabledTiers == other.enabledTiers &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(enabledTiers, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{enabledTiers=$enabledTiers, additionalProperties=$additionalProperties}"
    }

    /**
     * Additional service tiers that requests in this organization can use. Use `"all"` to allow
     * current and future tiers, or `[]` to allow only Standard. Project settings and tier
     * eligibility still apply.
     */
    @JsonDeserialize(using = EnabledTiers.Deserializer::class)
    @JsonSerialize(using = EnabledTiers.Serializer::class)
    class EnabledTiers
    private constructor(
        private val all: JsonValue? = null,
        private val projectOptionalService: List<ProjectOptionalServiceTier>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun all(): Optional<JsonValue> = Optional.ofNullable(all)

        fun projectOptionalService(): Optional<List<ProjectOptionalServiceTier>> =
            Optional.ofNullable(projectOptionalService)

        fun isAll(): Boolean = all != null

        fun isProjectOptionalService(): Boolean = projectOptionalService != null

        fun asAll(): JsonValue = all.getOrThrow("all")

        fun asProjectOptionalService(): List<ProjectOptionalServiceTier> =
            projectOptionalService.getOrThrow("projectOptionalService")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.openai.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = enabledTiers.accept(new EnabledTiers.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAll(JsonValue all) {
         *         return Optional.of(all.toString());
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                all != null -> visitor.visitAll(all)
                projectOptionalService != null ->
                    visitor.visitProjectOptionalService(projectOptionalService)
                else -> visitor.unknown(_json)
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
        fun validate(): EnabledTiers = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitAll(all: JsonValue) {
                        all.let {
                            if (it != JsonValue.from("all")) {
                                throw OpenAIInvalidDataException("'all' is invalid, received $it")
                            }
                        }
                    }

                    override fun visitProjectOptionalService(
                        projectOptionalService: List<ProjectOptionalServiceTier>
                    ) {
                        projectOptionalService.forEach { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitAll(all: JsonValue) =
                        all.let { if (it == JsonValue.from("all")) 1 else 0 }

                    override fun visitProjectOptionalService(
                        projectOptionalService: List<ProjectOptionalServiceTier>
                    ) = projectOptionalService.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is EnabledTiers &&
                all == other.all &&
                projectOptionalService == other.projectOptionalService &&
                (all != null || projectOptionalService != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (all == null && projectOptionalService == null) Objects.hash(_json)
            else Objects.hash(all, projectOptionalService)

        override fun toString(): String =
            when {
                all != null -> "EnabledTiers{all=$all}"
                projectOptionalService != null ->
                    "EnabledTiers{projectOptionalService=$projectOptionalService}"
                _json != null -> "EnabledTiers{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid EnabledTiers")
            }

        companion object {

            @JvmStatic fun ofAll() = EnabledTiers(all = JsonValue.from("all"))

            @JvmStatic
            fun ofProjectOptionalService(projectOptionalService: List<ProjectOptionalServiceTier>) =
                EnabledTiers(projectOptionalService = projectOptionalService.toImmutable())
        }

        /**
         * An interface that defines how to map each variant of [EnabledTiers] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitAll(all: JsonValue): T

            fun visitProjectOptionalService(
                projectOptionalService: List<ProjectOptionalServiceTier>
            ): T

            /**
             * Maps an unknown variant of [EnabledTiers] to a value of type [T].
             *
             * An instance of [EnabledTiers] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown EnabledTiers")
            }
        }

        internal class Deserializer : BaseDeserializer<EnabledTiers>(EnabledTiers::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): EnabledTiers {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<JsonValue>())
                                ?.let { EnabledTiers(all = it, _json = json) }
                                ?.takeIf { it.isValid() },
                            tryDeserialize(node, jacksonTypeRef<List<ProjectOptionalServiceTier>>())
                                ?.let { EnabledTiers(projectOptionalService = it, _json = json) },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> EnabledTiers(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<EnabledTiers>(EnabledTiers::class) {

            override fun serialize(
                value: EnabledTiers,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.all != null -> generator.writeObject(value.all)
                    value.projectOptionalService != null ->
                        generator.writeObject(value.projectOptionalService)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid EnabledTiers")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ServiceTierSettingUpdateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ServiceTierSettingUpdateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
