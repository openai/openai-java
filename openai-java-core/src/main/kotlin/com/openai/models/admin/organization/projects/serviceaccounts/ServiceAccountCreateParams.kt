// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.serviceaccounts

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a new service account in the project. By default, this also returns an unredacted API key
 * for the service account.
 */
class ServiceAccountCreateParams
private constructor(
    private val projectId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun projectId(): Optional<String> = Optional.ofNullable(projectId)

    /** @see Body.name */
    fun name(): java.util.Optional<String> = body.name()

    /** @see Body.nameOrThrow */
    fun nameOrThrow(): String = body.nameOrThrow()

    /** @see Body.createServiceAccountOnly */
    fun createServiceAccountOnly(): java.util.Optional<Boolean> = body.createServiceAccountOnly()

    /** @see Body.createServiceAccountOnlyOrThrow */
    fun createServiceAccountOnlyOrThrow(): Boolean = body.createServiceAccountOnlyOrThrow()

    /** @see Body.expiresInSeconds */
    fun expiresInSeconds(): java.util.Optional<Long> = body.expiresInSeconds()

    /** @see Body.expiresInSecondsOrThrow */
    fun expiresInSecondsOrThrow(): Long = body.expiresInSecondsOrThrow()

    /** @see Body.spendLimit */
    fun spendLimit(): java.util.Optional<SpendLimit> = body.spendLimit()

    /** @see Body.spendLimitOrThrow */
    fun spendLimitOrThrow(): SpendLimit = body.spendLimitOrThrow()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [createServiceAccountOnly].
     *
     * Unlike [createServiceAccountOnly], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _createServiceAccountOnly(): JsonField<Boolean> = body._createServiceAccountOnly()

    /**
     * Returns the raw JSON value of [expiresInSeconds].
     *
     * Unlike [expiresInSeconds], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _expiresInSeconds(): JsonField<Long> = body._expiresInSeconds()

    /**
     * Returns the raw JSON value of [spendLimit].
     *
     * Unlike [spendLimit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _spendLimit(): JsonField<SpendLimit> = body._spendLimit()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ServiceAccountCreateParams].
         *
         * The following fields are required:
         * ```java
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ServiceAccountCreateParams]. */
    class Builder internal constructor() {

        private var projectId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(serviceAccountCreateParams: ServiceAccountCreateParams) = apply {
            projectId = serviceAccountCreateParams.projectId
            body = serviceAccountCreateParams.body.toBuilder()
            additionalHeaders = serviceAccountCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = serviceAccountCreateParams.additionalQueryParams.toBuilder()
        }

        fun projectId(projectId: String?) = apply { this.projectId = projectId }

        /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
        fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [name]
         * - [createServiceAccountOnly]
         * - [expiresInSeconds]
         * - [spendLimit]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The name of the service account being created. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** Create the service account without default roles or an API key. */
        fun createServiceAccountOnly(createServiceAccountOnly: Boolean?) = apply {
            body.createServiceAccountOnly(createServiceAccountOnly)
        }

        /**
         * Alias for [Builder.createServiceAccountOnly].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun createServiceAccountOnly(createServiceAccountOnly: Boolean) =
            createServiceAccountOnly(createServiceAccountOnly as Boolean?)

        /**
         * Alias for calling [Builder.createServiceAccountOnly] with
         * `createServiceAccountOnly.orElse(null)`.
         */
        fun createServiceAccountOnly(createServiceAccountOnly: Optional<Boolean>) =
            createServiceAccountOnly(createServiceAccountOnly.getOrNull())

        /**
         * Sets [Builder.createServiceAccountOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createServiceAccountOnly] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun createServiceAccountOnly(createServiceAccountOnly: JsonField<Boolean>) = apply {
            body.createServiceAccountOnly(createServiceAccountOnly)
        }

        /**
         * Number of seconds until the initial API key expires. If omitted or null, the key does not
         * expire unless the effective organization or project policy requires an expiration. When a
         * policy sets a maximum lifetime, this value must be provided and must not exceed that
         * limit. A non-null value cannot be used when `create_service_account_only` is true.
         */
        fun expiresInSeconds(expiresInSeconds: Long?) = apply {
            body.expiresInSeconds(expiresInSeconds)
        }

        /**
         * Alias for [Builder.expiresInSeconds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun expiresInSeconds(expiresInSeconds: Long) = expiresInSeconds(expiresInSeconds as Long?)

        /** Alias for calling [Builder.expiresInSeconds] with `expiresInSeconds.orElse(null)`. */
        fun expiresInSeconds(expiresInSeconds: Optional<Long>) =
            expiresInSeconds(expiresInSeconds.getOrNull())

        /**
         * Sets [Builder.expiresInSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresInSeconds] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expiresInSeconds(expiresInSeconds: JsonField<Long>) = apply {
            body.expiresInSeconds(expiresInSeconds)
        }

        /** The monthly hard spend limit to set on the API key. */
        fun spendLimit(spendLimit: SpendLimit?) = apply { body.spendLimit(spendLimit) }

        /** Alias for calling [Builder.spendLimit] with `spendLimit.orElse(null)`. */
        fun spendLimit(spendLimit: Optional<SpendLimit>) = spendLimit(spendLimit.getOrNull())

        /**
         * Sets [Builder.spendLimit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendLimit] with a well-typed [SpendLimit] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spendLimit(spendLimit: JsonField<SpendLimit>) = apply { body.spendLimit(spendLimit) }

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
         * Returns an immutable instance of [ServiceAccountCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ServiceAccountCreateParams =
            ServiceAccountCreateParams(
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
        private val name: JsonField<String>,
        private val createServiceAccountOnly: JsonField<Boolean>,
        private val expiresInSeconds: JsonField<Long>,
        private val spendLimit: JsonField<SpendLimit>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("create_service_account_only")
            @ExcludeMissing
            createServiceAccountOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("expires_in_seconds")
            @ExcludeMissing
            expiresInSeconds: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("spend_limit")
            @ExcludeMissing
            spendLimit: JsonField<SpendLimit> = JsonMissing.of(),
        ) : this(name, createServiceAccountOnly, expiresInSeconds, spendLimit, mutableMapOf())

        /**
         * The name of the service account being created. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun name(): java.util.Optional<String> = name.getOptional("name")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun nameOrThrow(): String = name.getRequired("name")

        /**
         * Create the service account without default roles or an API key. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun createServiceAccountOnly(): java.util.Optional<Boolean> =
            createServiceAccountOnly.getOptional("create_service_account_only")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun createServiceAccountOnlyOrThrow(): Boolean =
            createServiceAccountOnly.getRequired("create_service_account_only")

        /**
         * Number of seconds until the initial API key expires. If omitted or null, the key does not
         * expire unless the effective organization or project policy requires an expiration. When a
         * policy sets a maximum lifetime, this value must be provided and must not exceed that
         * limit. A non-null value cannot be used when `create_service_account_only` is true.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun expiresInSeconds(): java.util.Optional<Long> =
            expiresInSeconds.getOptional("expires_in_seconds")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun expiresInSecondsOrThrow(): Long = expiresInSeconds.getRequired("expires_in_seconds")

        /**
         * The monthly hard spend limit to set on the API key. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun spendLimit(): java.util.Optional<SpendLimit> = spendLimit.getOptional("spend_limit")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun spendLimitOrThrow(): SpendLimit = spendLimit.getRequired("spend_limit")

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [createServiceAccountOnly].
         *
         * Unlike [createServiceAccountOnly], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("create_service_account_only")
        @ExcludeMissing
        fun _createServiceAccountOnly(): JsonField<Boolean> = createServiceAccountOnly

        /**
         * Returns the raw JSON value of [expiresInSeconds].
         *
         * Unlike [expiresInSeconds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expires_in_seconds")
        @ExcludeMissing
        fun _expiresInSeconds(): JsonField<Long> = expiresInSeconds

        /**
         * Returns the raw JSON value of [spendLimit].
         *
         * Unlike [spendLimit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("spend_limit")
        @ExcludeMissing
        fun _spendLimit(): JsonField<SpendLimit> = spendLimit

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
                "name" to this.name,
                "create_service_account_only" to this.createServiceAccountOnly,
                "expires_in_seconds" to this.expiresInSeconds,
                "spend_limit" to this.spendLimit,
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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .name()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var name: JsonField<String>? = null
            private var createServiceAccountOnly: JsonField<Boolean> = JsonMissing.of()
            private var expiresInSeconds: JsonField<Long> = JsonMissing.of()
            private var spendLimit: JsonField<SpendLimit> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                name = body.name
                createServiceAccountOnly = body.createServiceAccountOnly
                expiresInSeconds = body.expiresInSeconds
                spendLimit = body.spendLimit
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The name of the service account being created. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Create the service account without default roles or an API key. */
            fun createServiceAccountOnly(createServiceAccountOnly: Boolean?) =
                createServiceAccountOnly(JsonField.ofNullable(createServiceAccountOnly))

            /**
             * Alias for [Builder.createServiceAccountOnly].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun createServiceAccountOnly(createServiceAccountOnly: Boolean) =
                createServiceAccountOnly(createServiceAccountOnly as Boolean?)

            /**
             * Alias for calling [Builder.createServiceAccountOnly] with
             * `createServiceAccountOnly.orElse(null)`.
             */
            fun createServiceAccountOnly(createServiceAccountOnly: Optional<Boolean>) =
                createServiceAccountOnly(createServiceAccountOnly.getOrNull())

            /**
             * Sets [Builder.createServiceAccountOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createServiceAccountOnly] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun createServiceAccountOnly(createServiceAccountOnly: JsonField<Boolean>) = apply {
                this.createServiceAccountOnly = createServiceAccountOnly
            }

            /**
             * Number of seconds until the initial API key expires. If omitted or null, the key does
             * not expire unless the effective organization or project policy requires an
             * expiration. When a policy sets a maximum lifetime, this value must be provided and
             * must not exceed that limit. A non-null value cannot be used when
             * `create_service_account_only` is true.
             */
            fun expiresInSeconds(expiresInSeconds: Long?) =
                expiresInSeconds(JsonField.ofNullable(expiresInSeconds))

            /**
             * Alias for [Builder.expiresInSeconds].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun expiresInSeconds(expiresInSeconds: Long) =
                expiresInSeconds(expiresInSeconds as Long?)

            /**
             * Alias for calling [Builder.expiresInSeconds] with `expiresInSeconds.orElse(null)`.
             */
            fun expiresInSeconds(expiresInSeconds: Optional<Long>) =
                expiresInSeconds(expiresInSeconds.getOrNull())

            /**
             * Sets [Builder.expiresInSeconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expiresInSeconds] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun expiresInSeconds(expiresInSeconds: JsonField<Long>) = apply {
                this.expiresInSeconds = expiresInSeconds
            }

            /** The monthly hard spend limit to set on the API key. */
            fun spendLimit(spendLimit: SpendLimit?) = spendLimit(JsonField.ofNullable(spendLimit))

            /** Alias for calling [Builder.spendLimit] with `spendLimit.orElse(null)`. */
            fun spendLimit(spendLimit: Optional<SpendLimit>) = spendLimit(spendLimit.getOrNull())

            /**
             * Sets [Builder.spendLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.spendLimit] with a well-typed [SpendLimit] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun spendLimit(spendLimit: JsonField<SpendLimit>) = apply {
                this.spendLimit = spendLimit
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .name()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("name", name),
                    createServiceAccountOnly,
                    expiresInSeconds,
                    spendLimit,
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

            nameOrThrow()
            createServiceAccountOnly()
            expiresInSeconds()
            spendLimit().ifPresent { it.validate() }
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
            (if (name.asKnown().isPresent) 1 else 0) +
                (if (createServiceAccountOnly.asKnown().isPresent) 1 else 0) +
                (if (expiresInSeconds.asKnown().isPresent) 1 else 0) +
                (spendLimit.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                name == other.name &&
                createServiceAccountOnly == other.createServiceAccountOnly &&
                expiresInSeconds == other.expiresInSeconds &&
                spendLimit == other.spendLimit &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                name,
                createServiceAccountOnly,
                expiresInSeconds,
                spendLimit,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{name=$name, createServiceAccountOnly=$createServiceAccountOnly, expiresInSeconds=$expiresInSeconds, spendLimit=$spendLimit, additionalProperties=$additionalProperties}"
    }

    /** The monthly hard spend limit to set on the API key. */
    class SpendLimit
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val currency: JsonValue,
        private val interval: JsonValue,
        private val thresholdAmount: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("currency") @ExcludeMissing currency: JsonValue = JsonMissing.of(),
            @JsonProperty("interval") @ExcludeMissing interval: JsonValue = JsonMissing.of(),
            @JsonProperty("threshold_amount")
            @ExcludeMissing
            thresholdAmount: JsonField<Long> = JsonMissing.of(),
        ) : this(currency, interval, thresholdAmount, mutableMapOf())

        /**
         * The currency for the threshold amount. Currently, only `USD` is supported. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun currency(): java.util.Optional<JsonValue> {
            val raw = currency
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("USD")) ->
                    throw OpenAIInvalidDataException("`currency` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun currencyOrThrow(): JsonValue = currency().orElseGet { currency.getRequired("currency") }

        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<JsonValue> = currency

        /**
         * The time interval for evaluating spend against the threshold. Currently, only `month` is
         * supported. The schema requires this property. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun interval(): java.util.Optional<JsonValue> {
            val raw = interval
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("month")) ->
                    throw OpenAIInvalidDataException("`interval` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun intervalOrThrow(): JsonValue = interval().orElseGet { interval.getRequired("interval") }

        @JsonProperty("interval") @ExcludeMissing fun _interval(): JsonField<JsonValue> = interval

        /**
         * The monthly hard spend limit amount, in USD cents. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun thresholdAmount(): java.util.Optional<Long> =
            thresholdAmount.getOptional("threshold_amount")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun thresholdAmountOrThrow(): Long = thresholdAmount.getRequired("threshold_amount")

        /**
         * Returns the raw JSON value of [thresholdAmount].
         *
         * Unlike [thresholdAmount], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("threshold_amount")
        @ExcludeMissing
        fun _thresholdAmount(): JsonField<Long> = thresholdAmount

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
                "currency" to this.currency,
                "interval" to this.interval,
                "threshold_amount" to this.thresholdAmount,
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
             * Returns a mutable builder for constructing an instance of [SpendLimit].
             *
             * The following fields are required:
             * ```java
             * .thresholdAmount()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SpendLimit]. */
        class Builder internal constructor() {

            private var currency: JsonValue = JsonValue.from("USD")
            private var interval: JsonValue = JsonValue.from("month")
            private var thresholdAmount: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(spendLimit: SpendLimit) = apply {
                currency = spendLimit.currency
                interval = spendLimit.interval
                thresholdAmount = spendLimit.thresholdAmount
                additionalProperties = spendLimit.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("USD")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonValue) = apply { this.currency = currency }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("month")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun interval(interval: JsonValue) = apply { this.interval = interval }

            /** The monthly hard spend limit amount, in USD cents. */
            fun thresholdAmount(thresholdAmount: Long) =
                thresholdAmount(JsonField.of(thresholdAmount))

            /**
             * Sets [Builder.thresholdAmount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.thresholdAmount] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun thresholdAmount(thresholdAmount: JsonField<Long>) = apply {
                this.thresholdAmount = thresholdAmount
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
             * Returns an immutable instance of [SpendLimit].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .thresholdAmount()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SpendLimit =
                SpendLimit(
                    currency,
                    interval,
                    checkRequired("thresholdAmount", thresholdAmount),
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
        fun validate(): SpendLimit = apply {
            if (validated) {
                return@apply
            }

            currencyOrThrow()
            intervalOrThrow()
            thresholdAmountOrThrow()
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
            currency.let { if (it == JsonValue.from("USD")) 1 else 0 } +
                interval.let { if (it == JsonValue.from("month")) 1 else 0 } +
                (if (thresholdAmount.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SpendLimit &&
                currency == other.currency &&
                interval == other.interval &&
                thresholdAmount == other.thresholdAmount &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(currency, interval, thresholdAmount, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SpendLimit{currency=$currency, interval=$interval, thresholdAmount=$thresholdAmount, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ServiceAccountCreateParams &&
            projectId == other.projectId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(projectId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ServiceAccountCreateParams{projectId=$projectId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
