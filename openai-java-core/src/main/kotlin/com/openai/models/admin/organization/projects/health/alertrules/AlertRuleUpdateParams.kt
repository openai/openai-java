// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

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
import com.openai.core.Params
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Update a project-owned health alert rule using its current version. Omitted fields are preserved.
 */
class AlertRuleUpdateParams
private constructor(
    private val projectId: String,
    private val alertRuleId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun projectId(): String = projectId

    fun alertRuleId(): Optional<String> = Optional.ofNullable(alertRuleId)

    /** @see Body.expectedVersion */
    fun expectedVersion(): java.util.Optional<Long> = body.expectedVersion()

    /** @see Body.expectedVersionOrThrow */
    fun expectedVersionOrThrow(): Long = body.expectedVersionOrThrow()

    /** @see Body.condition */
    fun condition(): java.util.Optional<Condition> = body.condition()

    /** @see Body.conditionOrThrow */
    fun conditionOrThrow(): Condition = body.conditionOrThrow()

    /** @see Body.enabled */
    fun enabled(): java.util.Optional<Boolean> = body.enabled()

    /** @see Body.enabledOrThrow */
    fun enabledOrThrow(): Boolean = body.enabledOrThrow()

    /** @see Body.filters */
    fun filters(): java.util.Optional<Filters> = body.filters()

    /** @see Body.filtersOrThrow */
    fun filtersOrThrow(): Filters = body.filtersOrThrow()

    /** @see Body.name */
    fun name(): java.util.Optional<String> = body.name()

    /** @see Body.nameOrThrow */
    fun nameOrThrow(): String = body.nameOrThrow()

    /** @see Body.notifications */
    fun notifications(): java.util.Optional<Notifications> = body.notifications()

    /** @see Body.notificationsOrThrow */
    fun notificationsOrThrow(): Notifications = body.notificationsOrThrow()

    /**
     * Returns the raw JSON value of [expectedVersion].
     *
     * Unlike [expectedVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _expectedVersion(): JsonField<Long> = body._expectedVersion()

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _condition(): JsonField<Condition> = body._condition()

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabled(): JsonField<Boolean> = body._enabled()

    /**
     * Returns the raw JSON value of [filters].
     *
     * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filters(): JsonField<Filters> = body._filters()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [notifications].
     *
     * Unlike [notifications], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _notifications(): JsonField<Notifications> = body._notifications()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AlertRuleUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * .expectedVersion()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AlertRuleUpdateParams]. */
    class Builder internal constructor() {

        private var projectId: String? = null
        private var alertRuleId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(alertRuleUpdateParams: AlertRuleUpdateParams) = apply {
            projectId = alertRuleUpdateParams.projectId
            alertRuleId = alertRuleUpdateParams.alertRuleId
            body = alertRuleUpdateParams.body.toBuilder()
            additionalHeaders = alertRuleUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = alertRuleUpdateParams.additionalQueryParams.toBuilder()
        }

        fun projectId(projectId: String) = apply { this.projectId = projectId }

        fun alertRuleId(alertRuleId: String?) = apply { this.alertRuleId = alertRuleId }

        /** Alias for calling [Builder.alertRuleId] with `alertRuleId.orElse(null)`. */
        fun alertRuleId(alertRuleId: Optional<String>) = alertRuleId(alertRuleId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [expectedVersion]
         * - [condition]
         * - [enabled]
         * - [filters]
         * - [name]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun expectedVersion(expectedVersion: Long) = apply { body.expectedVersion(expectedVersion) }

        /**
         * Sets [Builder.expectedVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expectedVersion] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun expectedVersion(expectedVersion: JsonField<Long>) = apply {
            body.expectedVersion(expectedVersion)
        }

        /**
         * Update settings for the current condition type. To change the type, create a new alert
         * rule.
         */
        fun condition(condition: Condition) = apply { body.condition(condition) }

        /**
         * Sets [Builder.condition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.condition] with a well-typed [Condition] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun condition(condition: JsonField<Condition>) = apply { body.condition(condition) }

        /** Alias for calling [condition] with `Condition.ofErrorRate(errorRate)`. */
        fun condition(errorRate: Condition.ErrorRate) = apply { body.condition(errorRate) }

        /**
         * Alias for calling [condition] with `Condition.ofPromptCacheHitRate(promptCacheHitRate)`.
         */
        fun condition(promptCacheHitRate: Condition.PromptCacheHitRate) = apply {
            body.condition(promptCacheHitRate)
        }

        /**
         * Alias for calling [condition] with the following:
         * ```java
         * Condition.PromptCacheHitRate.builder()
         *     .threshold(threshold)
         *     .build()
         * ```
         */
        fun promptCacheHitRateCondition(threshold: Double) = apply {
            body.promptCacheHitRateCondition(threshold)
        }

        /**
         * Alias for calling [condition] with
         * `Condition.ofRateLimitUtilization(rateLimitUtilization)`.
         */
        fun condition(rateLimitUtilization: Condition.RateLimitUtilization) = apply {
            body.condition(rateLimitUtilization)
        }

        /**
         * Alias for calling [condition] with the following:
         * ```java
         * Condition.RateLimitUtilization.builder()
         *     .metric(metric)
         *     .build()
         * ```
         */
        fun rateLimitUtilizationCondition(metric: Condition.RateLimitUtilization.Metric) = apply {
            body.rateLimitUtilizationCondition(metric)
        }

        /**
         * Alias for calling [condition] with
         * `Condition.ofServiceTierFallbackRate(serviceTierFallbackRate)`.
         */
        fun condition(serviceTierFallbackRate: Condition.ServiceTierFallbackRate) = apply {
            body.condition(serviceTierFallbackRate)
        }

        /**
         * Alias for calling [condition] with the following:
         * ```java
         * Condition.ServiceTierFallbackRate.builder()
         *     .threshold(threshold)
         *     .build()
         * ```
         */
        fun serviceTierFallbackRateCondition(threshold: Double) = apply {
            body.serviceTierFallbackRateCondition(threshold)
        }

        fun enabled(enabled: Boolean) = apply { body.enabled(enabled) }

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { body.enabled(enabled) }

        fun filters(filters: Filters) = apply { body.filters(filters) }

        /**
         * Sets [Builder.filters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filters] with a well-typed [Filters] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filters(filters: JsonField<Filters>) = apply { body.filters(filters) }

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * Partially update notification settings. Omitted channels and fields retain their current
         * values. An empty object resets both channels to disabled.
         */
        fun notifications(notifications: Notifications) = apply {
            body.notifications(notifications)
        }

        /**
         * Sets [Builder.notifications] to an arbitrary JSON value.
         *
         * You should usually call [Builder.notifications] with a well-typed [Notifications] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun notifications(notifications: JsonField<Notifications>) = apply {
            body.notifications(notifications)
        }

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
         * Returns an immutable instance of [AlertRuleUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * .expectedVersion()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AlertRuleUpdateParams =
            AlertRuleUpdateParams(
                checkRequired("projectId", projectId),
                alertRuleId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> projectId
            1 -> alertRuleId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val expectedVersion: JsonField<Long>,
        private val condition: JsonField<Condition>,
        private val enabled: JsonField<Boolean>,
        private val filters: JsonField<Filters>,
        private val name: JsonField<String>,
        private val notifications: JsonField<Notifications>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("expected_version")
            @ExcludeMissing
            expectedVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("condition")
            @ExcludeMissing
            condition: JsonField<Condition> = JsonMissing.of(),
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("filters") @ExcludeMissing filters: JsonField<Filters> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("notifications")
            @ExcludeMissing
            notifications: JsonField<Notifications> = JsonMissing.of(),
        ) : this(expectedVersion, condition, enabled, filters, name, notifications, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun expectedVersion(): java.util.Optional<Long> =
            expectedVersion.getOptional("expected_version")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun expectedVersionOrThrow(): Long = expectedVersion.getRequired("expected_version")

        /**
         * Update settings for the current condition type. To change the type, create a new alert
         * rule. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun condition(): java.util.Optional<Condition> = condition.getOptional("condition")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun conditionOrThrow(): Condition = condition.getRequired("condition")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun filters(): java.util.Optional<Filters> = filters.getOptional("filters")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun filtersOrThrow(): Filters = filters.getRequired("filters")

        /**
         * Returns empty if the JSON property is missing or null.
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
         * Partially update notification settings. Omitted channels and fields retain their current
         * values. An empty object resets both channels to disabled. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun notifications(): java.util.Optional<Notifications> =
            notifications.getOptional("notifications")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun notificationsOrThrow(): Notifications = notifications.getRequired("notifications")

        /**
         * Returns the raw JSON value of [expectedVersion].
         *
         * Unlike [expectedVersion], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expected_version")
        @ExcludeMissing
        fun _expectedVersion(): JsonField<Long> = expectedVersion

        /**
         * Returns the raw JSON value of [condition].
         *
         * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("condition")
        @ExcludeMissing
        fun _condition(): JsonField<Condition> = condition

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

        /**
         * Returns the raw JSON value of [filters].
         *
         * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filters") @ExcludeMissing fun _filters(): JsonField<Filters> = filters

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [notifications].
         *
         * Unlike [notifications], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("notifications")
        @ExcludeMissing
        fun _notifications(): JsonField<Notifications> = notifications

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
                "expected_version" to this.expectedVersion,
                "condition" to this.condition,
                "enabled" to this.enabled,
                "filters" to this.filters,
                "name" to this.name,
                "notifications" to this.notifications,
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
             * .expectedVersion()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var expectedVersion: JsonField<Long>? = null
            private var condition: JsonField<Condition> = JsonMissing.of()
            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var filters: JsonField<Filters> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var notifications: JsonField<Notifications> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                expectedVersion = body.expectedVersion
                condition = body.condition
                enabled = body.enabled
                filters = body.filters
                name = body.name
                notifications = body.notifications
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun expectedVersion(expectedVersion: Long) =
                expectedVersion(JsonField.of(expectedVersion))

            /**
             * Sets [Builder.expectedVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expectedVersion] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun expectedVersion(expectedVersion: JsonField<Long>) = apply {
                this.expectedVersion = expectedVersion
            }

            /**
             * Update settings for the current condition type. To change the type, create a new
             * alert rule.
             */
            fun condition(condition: Condition) = condition(JsonField.of(condition))

            /**
             * Sets [Builder.condition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.condition] with a well-typed [Condition] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun condition(condition: JsonField<Condition>) = apply { this.condition = condition }

            /** Alias for calling [condition] with `Condition.ofErrorRate(errorRate)`. */
            fun condition(errorRate: Condition.ErrorRate) =
                condition(Condition.ofErrorRate(errorRate))

            /**
             * Alias for calling [condition] with
             * `Condition.ofPromptCacheHitRate(promptCacheHitRate)`.
             */
            fun condition(promptCacheHitRate: Condition.PromptCacheHitRate) =
                condition(Condition.ofPromptCacheHitRate(promptCacheHitRate))

            /**
             * Alias for calling [condition] with the following:
             * ```java
             * Condition.PromptCacheHitRate.builder()
             *     .threshold(threshold)
             *     .build()
             * ```
             */
            fun promptCacheHitRateCondition(threshold: Double) =
                condition(Condition.PromptCacheHitRate.builder().threshold(threshold).build())

            /**
             * Alias for calling [condition] with
             * `Condition.ofRateLimitUtilization(rateLimitUtilization)`.
             */
            fun condition(rateLimitUtilization: Condition.RateLimitUtilization) =
                condition(Condition.ofRateLimitUtilization(rateLimitUtilization))

            /**
             * Alias for calling [condition] with the following:
             * ```java
             * Condition.RateLimitUtilization.builder()
             *     .metric(metric)
             *     .build()
             * ```
             */
            fun rateLimitUtilizationCondition(metric: Condition.RateLimitUtilization.Metric) =
                condition(Condition.RateLimitUtilization.builder().metric(metric).build())

            /**
             * Alias for calling [condition] with
             * `Condition.ofServiceTierFallbackRate(serviceTierFallbackRate)`.
             */
            fun condition(serviceTierFallbackRate: Condition.ServiceTierFallbackRate) =
                condition(Condition.ofServiceTierFallbackRate(serviceTierFallbackRate))

            /**
             * Alias for calling [condition] with the following:
             * ```java
             * Condition.ServiceTierFallbackRate.builder()
             *     .threshold(threshold)
             *     .build()
             * ```
             */
            fun serviceTierFallbackRateCondition(threshold: Double) =
                condition(Condition.ServiceTierFallbackRate.builder().threshold(threshold).build())

            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            fun filters(filters: Filters) = filters(JsonField.of(filters))

            /**
             * Sets [Builder.filters] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filters] with a well-typed [Filters] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filters(filters: JsonField<Filters>) = apply { this.filters = filters }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * Partially update notification settings. Omitted channels and fields retain their
             * current values. An empty object resets both channels to disabled.
             */
            fun notifications(notifications: Notifications) =
                notifications(JsonField.of(notifications))

            /**
             * Sets [Builder.notifications] to an arbitrary JSON value.
             *
             * You should usually call [Builder.notifications] with a well-typed [Notifications]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun notifications(notifications: JsonField<Notifications>) = apply {
                this.notifications = notifications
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
             * .expectedVersion()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("expectedVersion", expectedVersion),
                    condition,
                    enabled,
                    filters,
                    name,
                    notifications,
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

            expectedVersionOrThrow()
            condition().ifPresent { it.validate() }
            enabled()
            filters().ifPresent { it.validate() }
            name()
            notifications().ifPresent { it.validate() }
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
            (if (expectedVersion.asKnown().isPresent) 1 else 0) +
                (condition.asKnown().getOrNull()?.validity() ?: 0) +
                (if (enabled.asKnown().isPresent) 1 else 0) +
                (filters.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (notifications.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                expectedVersion == other.expectedVersion &&
                condition == other.condition &&
                enabled == other.enabled &&
                filters == other.filters &&
                name == other.name &&
                notifications == other.notifications &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                expectedVersion,
                condition,
                enabled,
                filters,
                name,
                notifications,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{expectedVersion=$expectedVersion, condition=$condition, enabled=$enabled, filters=$filters, name=$name, notifications=$notifications, additionalProperties=$additionalProperties}"
    }

    /**
     * Update settings for the current condition type. To change the type, create a new alert rule.
     */
    @JsonDeserialize(using = Condition.Deserializer::class)
    @JsonSerialize(using = Condition.Serializer::class)
    class Condition
    private constructor(
        private val errorRate: ErrorRate? = null,
        private val promptCacheHitRate: PromptCacheHitRate? = null,
        private val rateLimitUtilization: RateLimitUtilization? = null,
        private val serviceTierFallbackRate: ServiceTierFallbackRate? = null,
        private val _json: JsonValue? = null,
    ) {

        fun errorRate(): Optional<ErrorRate> = Optional.ofNullable(errorRate)

        fun promptCacheHitRate(): Optional<PromptCacheHitRate> =
            Optional.ofNullable(promptCacheHitRate)

        fun rateLimitUtilization(): Optional<RateLimitUtilization> =
            Optional.ofNullable(rateLimitUtilization)

        fun serviceTierFallbackRate(): Optional<ServiceTierFallbackRate> =
            Optional.ofNullable(serviceTierFallbackRate)

        fun isErrorRate(): Boolean = errorRate != null

        fun isPromptCacheHitRate(): Boolean = promptCacheHitRate != null

        fun isRateLimitUtilization(): Boolean = rateLimitUtilization != null

        fun isServiceTierFallbackRate(): Boolean = serviceTierFallbackRate != null

        fun asErrorRate(): ErrorRate = errorRate.getOrThrow("errorRate")

        fun asPromptCacheHitRate(): PromptCacheHitRate =
            promptCacheHitRate.getOrThrow("promptCacheHitRate")

        fun asRateLimitUtilization(): RateLimitUtilization =
            rateLimitUtilization.getOrThrow("rateLimitUtilization")

        fun asServiceTierFallbackRate(): ServiceTierFallbackRate =
            serviceTierFallbackRate.getOrThrow("serviceTierFallbackRate")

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
         * Optional<String> result = condition.accept(new Condition.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitErrorRate(ErrorRate errorRate) {
         *         return Optional.of(errorRate.toString());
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
                errorRate != null -> visitor.visitErrorRate(errorRate)
                promptCacheHitRate != null -> visitor.visitPromptCacheHitRate(promptCacheHitRate)
                rateLimitUtilization != null ->
                    visitor.visitRateLimitUtilization(rateLimitUtilization)
                serviceTierFallbackRate != null ->
                    visitor.visitServiceTierFallbackRate(serviceTierFallbackRate)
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
        fun validate(): Condition = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitErrorRate(errorRate: ErrorRate) {
                        errorRate.validate()
                    }

                    override fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) {
                        promptCacheHitRate.validate()
                    }

                    override fun visitRateLimitUtilization(
                        rateLimitUtilization: RateLimitUtilization
                    ) {
                        rateLimitUtilization.validate()
                    }

                    override fun visitServiceTierFallbackRate(
                        serviceTierFallbackRate: ServiceTierFallbackRate
                    ) {
                        serviceTierFallbackRate.validate()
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
                    override fun visitErrorRate(errorRate: ErrorRate) = errorRate.validity()

                    override fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) =
                        promptCacheHitRate.validity()

                    override fun visitRateLimitUtilization(
                        rateLimitUtilization: RateLimitUtilization
                    ) = rateLimitUtilization.validity()

                    override fun visitServiceTierFallbackRate(
                        serviceTierFallbackRate: ServiceTierFallbackRate
                    ) = serviceTierFallbackRate.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Condition &&
                errorRate == other.errorRate &&
                promptCacheHitRate == other.promptCacheHitRate &&
                rateLimitUtilization == other.rateLimitUtilization &&
                serviceTierFallbackRate == other.serviceTierFallbackRate &&
                (errorRate != null ||
                    promptCacheHitRate != null ||
                    rateLimitUtilization != null ||
                    serviceTierFallbackRate != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (
                errorRate == null &&
                    promptCacheHitRate == null &&
                    rateLimitUtilization == null &&
                    serviceTierFallbackRate == null
            )
                Objects.hash(_json)
            else
                Objects.hash(
                    errorRate,
                    promptCacheHitRate,
                    rateLimitUtilization,
                    serviceTierFallbackRate,
                )

        override fun toString(): String =
            when {
                errorRate != null -> "Condition{errorRate=$errorRate}"
                promptCacheHitRate != null -> "Condition{promptCacheHitRate=$promptCacheHitRate}"
                rateLimitUtilization != null ->
                    "Condition{rateLimitUtilization=$rateLimitUtilization}"
                serviceTierFallbackRate != null ->
                    "Condition{serviceTierFallbackRate=$serviceTierFallbackRate}"
                _json != null -> "Condition{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Condition")
            }

        companion object {

            @JvmStatic fun ofErrorRate(errorRate: ErrorRate) = Condition(errorRate = errorRate)

            @JvmStatic
            fun ofPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) =
                Condition(promptCacheHitRate = promptCacheHitRate)

            @JvmStatic
            fun ofRateLimitUtilization(rateLimitUtilization: RateLimitUtilization) =
                Condition(rateLimitUtilization = rateLimitUtilization)

            @JvmStatic
            fun ofServiceTierFallbackRate(serviceTierFallbackRate: ServiceTierFallbackRate) =
                Condition(serviceTierFallbackRate = serviceTierFallbackRate)
        }

        /**
         * An interface that defines how to map each variant of [Condition] to a value of type [T].
         */
        interface Visitor<out T> {

            fun visitErrorRate(errorRate: ErrorRate): T = unknown(JsonValue.from(errorRate))

            fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate): T =
                unknown(JsonValue.from(promptCacheHitRate))

            fun visitRateLimitUtilization(rateLimitUtilization: RateLimitUtilization): T =
                unknown(JsonValue.from(rateLimitUtilization))

            fun visitServiceTierFallbackRate(serviceTierFallbackRate: ServiceTierFallbackRate): T =
                unknown(JsonValue.from(serviceTierFallbackRate))

            /**
             * Maps an unknown variant of [Condition] to a value of type [T].
             *
             * An instance of [Condition] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Condition")
            }
        }

        internal class Deserializer : BaseDeserializer<Condition>(Condition::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Condition {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "error_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<ErrorRate>())?.let {
                            Condition(errorRate = it, _json = json)
                        } ?: Condition(_json = json)
                    }
                    "prompt_cache_hit_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<PromptCacheHitRate>())?.let {
                            Condition(promptCacheHitRate = it, _json = json)
                        } ?: Condition(_json = json)
                    }
                    "rate_limit_utilization" -> {
                        return tryDeserialize(node, jacksonTypeRef<RateLimitUtilization>())?.let {
                            Condition(rateLimitUtilization = it, _json = json)
                        } ?: Condition(_json = json)
                    }
                    "service_tier_fallback_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<ServiceTierFallbackRate>())
                            ?.let { Condition(serviceTierFallbackRate = it, _json = json) }
                            ?: Condition(_json = json)
                    }
                }

                return Condition(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Condition>(Condition::class) {

            override fun serialize(
                value: Condition,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.errorRate != null -> generator.writeObject(value.errorRate)
                    value.promptCacheHitRate != null ->
                        generator.writeObject(value.promptCacheHitRate)
                    value.rateLimitUtilization != null ->
                        generator.writeObject(value.rateLimitUtilization)
                    value.serviceTierFallbackRate != null ->
                        generator.writeObject(value.serviceTierFallbackRate)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Condition")
                }
            }
        }

        class ErrorRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val windowSeconds: JsonField<Long>,
            private val statusClass: JsonField<StatusClass>,
            private val statusCodes: JsonField<List<Long>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("window_seconds")
                @ExcludeMissing
                windowSeconds: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("status_class")
                @ExcludeMissing
                statusClass: JsonField<StatusClass> = JsonMissing.of(),
                @JsonProperty("status_codes")
                @ExcludeMissing
                statusCodes: JsonField<List<Long>> = JsonMissing.of(),
            ) : this(
                threshold,
                type,
                windowSeconds,
                statusClass,
                statusCodes.map { it.toImmutable() },
                mutableMapOf(),
            )

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("error_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Evaluation window in seconds. Must be 300, 900, or 1800 (5, 15, or 30 minutes). The
             * schema requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun windowSeconds(): java.util.Optional<Long> =
                windowSeconds.getOptional("window_seconds")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun windowSecondsOrThrow(): Long = windowSeconds.getRequired("window_seconds")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun statusClass(): java.util.Optional<StatusClass> =
                statusClass.getOptional("status_class")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun statusClassOrThrow(): StatusClass = statusClass.getRequired("status_class")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun statusCodes(): java.util.Optional<List<Long>> =
                statusCodes.getOptional("status_codes")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun statusCodesOrThrow(): List<Long> = statusCodes.getRequired("status_codes")

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [windowSeconds].
             *
             * Unlike [windowSeconds], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("window_seconds")
            @ExcludeMissing
            fun _windowSeconds(): JsonField<Long> = windowSeconds

            /**
             * Returns the raw JSON value of [statusClass].
             *
             * Unlike [statusClass], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("status_class")
            @ExcludeMissing
            fun _statusClass(): JsonField<StatusClass> = statusClass

            /**
             * Returns the raw JSON value of [statusCodes].
             *
             * Unlike [statusCodes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("status_codes")
            @ExcludeMissing
            fun _statusCodes(): JsonField<List<Long>> = statusCodes

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "window_seconds" to this.windowSeconds,
                    "status_class" to this.statusClass,
                    "status_codes" to this.statusCodes,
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
                 * Returns a mutable builder for constructing an instance of [ErrorRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * .windowSeconds()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ErrorRate]. */
            class Builder internal constructor() {

                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("error_rate")
                private var windowSeconds: JsonField<Long>? = null
                private var statusClass: JsonField<StatusClass> = JsonMissing.of()
                private var statusCodes: JsonField<MutableList<Long>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(errorRate: ErrorRate) = apply {
                    threshold = errorRate.threshold
                    type = errorRate.type
                    windowSeconds = errorRate.windowSeconds
                    statusClass = errorRate.statusClass
                    statusCodes = errorRate.statusCodes.map { it.toMutableList() }
                    additionalProperties = errorRate.additionalProperties.toMutableMap()
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("error_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /**
                 * Evaluation window in seconds. Must be 300, 900, or 1800 (5, 15, or 30 minutes).
                 */
                fun windowSeconds(windowSeconds: Long) = windowSeconds(JsonField.of(windowSeconds))

                /**
                 * Sets [Builder.windowSeconds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.windowSeconds] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun windowSeconds(windowSeconds: JsonField<Long>) = apply {
                    this.windowSeconds = windowSeconds
                }

                fun statusClass(statusClass: StatusClass) = statusClass(JsonField.of(statusClass))

                /**
                 * Sets [Builder.statusClass] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.statusClass] with a well-typed [StatusClass]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun statusClass(statusClass: JsonField<StatusClass>) = apply {
                    this.statusClass = statusClass
                }

                fun statusCodes(statusCodes: List<Long>?) =
                    statusCodes(JsonField.ofNullable(statusCodes))

                /** Alias for calling [Builder.statusCodes] with `statusCodes.orElse(null)`. */
                fun statusCodes(statusCodes: Optional<List<Long>>) =
                    statusCodes(statusCodes.getOrNull())

                /**
                 * Sets [Builder.statusCodes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.statusCodes] with a well-typed `List<Long>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun statusCodes(statusCodes: JsonField<List<Long>>) = apply {
                    this.statusCodes = statusCodes.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Long] to [statusCodes].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addStatusCode(statusCode: Long) = apply {
                    statusCodes =
                        (statusCodes?.takeUnless { it.isMissing() }
                                ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("statusCodes", it).add(statusCode) }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [ErrorRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * .windowSeconds()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ErrorRate =
                    ErrorRate(
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("windowSeconds", windowSeconds),
                        statusClass,
                        (statusCodes ?: JsonMissing.of()).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): ErrorRate = apply {
                if (validated) {
                    return@apply
                }

                thresholdOrThrow()
                typeOrThrow()
                windowSecondsOrThrow()
                statusClass().ifPresent { it.validate() }
                statusCodes()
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
                (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("error_rate")) 1 else 0 } +
                    (if (windowSeconds.asKnown().isPresent) 1 else 0) +
                    (statusClass.asKnown().getOrNull()?.validity() ?: 0) +
                    (statusCodes.asKnown().getOrNull()?.size ?: 0)

            class StatusClass
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val ALL = of("all")

                    @JvmField val _4XX = of("4xx")

                    @JvmField val _5XX = of("5xx")

                    @JvmStatic fun of(value: String) = StatusClass(JsonField.of(value))
                }

                /** An enum containing [StatusClass]'s known values. */
                enum class Known {
                    ALL,
                    _4XX,
                    _5XX,
                }

                /**
                 * An enum containing [StatusClass]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [StatusClass] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    ALL,
                    _4XX,
                    _5XX,
                    /**
                     * An enum member indicating that [StatusClass] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        ALL -> Value.ALL
                        _4XX -> Value._4XX
                        _5XX -> Value._5XX
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        ALL -> Known.ALL
                        _4XX -> Known._4XX
                        _5XX -> Known._5XX
                        else -> throw OpenAIInvalidDataException("Unknown StatusClass: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): StatusClass = apply {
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

                    return other is StatusClass && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ErrorRate &&
                    threshold == other.threshold &&
                    type == other.type &&
                    windowSeconds == other.windowSeconds &&
                    statusClass == other.statusClass &&
                    statusCodes == other.statusCodes &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    threshold,
                    type,
                    windowSeconds,
                    statusClass,
                    statusCodes,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ErrorRate{threshold=$threshold, type=$type, windowSeconds=$windowSeconds, statusClass=$statusClass, statusCodes=$statusCodes, additionalProperties=$additionalProperties}"
        }

        class PromptCacheHitRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(threshold, type, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("prompt_cache_hit_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "threshold" to this.threshold,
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
                 * Returns a mutable builder for constructing an instance of [PromptCacheHitRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PromptCacheHitRate]. */
            class Builder internal constructor() {

                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("prompt_cache_hit_rate")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(promptCacheHitRate: PromptCacheHitRate) = apply {
                    threshold = promptCacheHitRate.threshold
                    type = promptCacheHitRate.type
                    additionalProperties = promptCacheHitRate.additionalProperties.toMutableMap()
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("prompt_cache_hit_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [PromptCacheHitRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): PromptCacheHitRate =
                    PromptCacheHitRate(
                        checkRequired("threshold", threshold),
                        type,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): PromptCacheHitRate = apply {
                if (validated) {
                    return@apply
                }

                thresholdOrThrow()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("prompt_cache_hit_rate")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is PromptCacheHitRate &&
                    threshold == other.threshold &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(threshold, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PromptCacheHitRate{threshold=$threshold, type=$type, additionalProperties=$additionalProperties}"
        }

        class RateLimitUtilization
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val metric: JsonField<Metric>,
            private val type: JsonValue,
            private val consecutiveMinutes: JsonField<Long>,
            private val threshold: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("metric")
                @ExcludeMissing
                metric: JsonField<Metric> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("consecutive_minutes")
                @ExcludeMissing
                consecutiveMinutes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
            ) : this(metric, type, consecutiveMinutes, threshold, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun metric(): java.util.Optional<Metric> = metric.getOptional("metric")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun metricOrThrow(): Metric = metric.getRequired("metric")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("rate_limit_utilization")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun consecutiveMinutes(): java.util.Optional<Long> =
                consecutiveMinutes.getOptional("consecutive_minutes")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun consecutiveMinutesOrThrow(): Long =
                consecutiveMinutes.getRequired("consecutive_minutes")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * Returns the raw JSON value of [metric].
             *
             * Unlike [metric], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("metric") @ExcludeMissing fun _metric(): JsonField<Metric> = metric

            /**
             * Returns the raw JSON value of [consecutiveMinutes].
             *
             * Unlike [consecutiveMinutes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("consecutive_minutes")
            @ExcludeMissing
            fun _consecutiveMinutes(): JsonField<Long> = consecutiveMinutes

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "metric" to this.metric,
                    "type" to this.type,
                    "consecutive_minutes" to this.consecutiveMinutes,
                    "threshold" to this.threshold,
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
                 * Returns a mutable builder for constructing an instance of [RateLimitUtilization].
                 *
                 * The following fields are required:
                 * ```java
                 * .metric()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [RateLimitUtilization]. */
            class Builder internal constructor() {

                private var metric: JsonField<Metric>? = null
                private var type: JsonValue = JsonValue.from("rate_limit_utilization")
                private var consecutiveMinutes: JsonField<Long> = JsonMissing.of()
                private var threshold: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(rateLimitUtilization: RateLimitUtilization) = apply {
                    metric = rateLimitUtilization.metric
                    type = rateLimitUtilization.type
                    consecutiveMinutes = rateLimitUtilization.consecutiveMinutes
                    threshold = rateLimitUtilization.threshold
                    additionalProperties = rateLimitUtilization.additionalProperties.toMutableMap()
                }

                fun metric(metric: Metric) = metric(JsonField.of(metric))

                /**
                 * Sets [Builder.metric] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metric] with a well-typed [Metric] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metric(metric: JsonField<Metric>) = apply { this.metric = metric }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("rate_limit_utilization")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun consecutiveMinutes(consecutiveMinutes: Long?) =
                    consecutiveMinutes(JsonField.ofNullable(consecutiveMinutes))

                /**
                 * Alias for [Builder.consecutiveMinutes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun consecutiveMinutes(consecutiveMinutes: Long) =
                    consecutiveMinutes(consecutiveMinutes as Long?)

                /**
                 * Alias for calling [Builder.consecutiveMinutes] with
                 * `consecutiveMinutes.orElse(null)`.
                 */
                fun consecutiveMinutes(consecutiveMinutes: Optional<Long>) =
                    consecutiveMinutes(consecutiveMinutes.getOrNull())

                /**
                 * Sets [Builder.consecutiveMinutes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.consecutiveMinutes] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun consecutiveMinutes(consecutiveMinutes: JsonField<Long>) = apply {
                    this.consecutiveMinutes = consecutiveMinutes
                }

                fun threshold(threshold: Double?) = threshold(JsonField.ofNullable(threshold))

                /**
                 * Alias for [Builder.threshold].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun threshold(threshold: Double) = threshold(threshold as Double?)

                /** Alias for calling [Builder.threshold] with `threshold.orElse(null)`. */
                fun threshold(threshold: Optional<Double>) = threshold(threshold.getOrNull())

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [RateLimitUtilization].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .metric()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): RateLimitUtilization =
                    RateLimitUtilization(
                        checkRequired("metric", metric),
                        type,
                        consecutiveMinutes,
                        threshold,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): RateLimitUtilization = apply {
                if (validated) {
                    return@apply
                }

                metricOrThrow().validate()
                typeOrThrow()
                consecutiveMinutes()
                threshold()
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
                (metric.asKnown().getOrNull()?.validity() ?: 0) +
                    type.let { if (it == JsonValue.from("rate_limit_utilization")) 1 else 0 } +
                    (if (consecutiveMinutes.asKnown().isPresent) 1 else 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0)

            class Metric @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val RPM = of("rpm")

                    @JvmField val TPM = of("tpm")

                    @JvmStatic fun of(value: String) = Metric(JsonField.of(value))
                }

                /** An enum containing [Metric]'s known values. */
                enum class Known {
                    RPM,
                    TPM,
                }

                /**
                 * An enum containing [Metric]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Metric] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    RPM,
                    TPM,
                    /**
                     * An enum member indicating that [Metric] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        RPM -> Value.RPM
                        TPM -> Value.TPM
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        RPM -> Known.RPM
                        TPM -> Known.TPM
                        else -> throw OpenAIInvalidDataException("Unknown Metric: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metric = apply {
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

                    return other is Metric && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is RateLimitUtilization &&
                    metric == other.metric &&
                    type == other.type &&
                    consecutiveMinutes == other.consecutiveMinutes &&
                    threshold == other.threshold &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(metric, type, consecutiveMinutes, threshold, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "RateLimitUtilization{metric=$metric, type=$type, consecutiveMinutes=$consecutiveMinutes, threshold=$threshold, additionalProperties=$additionalProperties}"
        }

        class ServiceTierFallbackRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val sourceTier: JsonField<SourceTier>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("source_tier")
                @ExcludeMissing
                sourceTier: JsonField<SourceTier> = JsonMissing.of(),
            ) : this(threshold, type, sourceTier, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("service_tier_fallback_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun sourceTier(): java.util.Optional<SourceTier> = sourceTier.getOptional("source_tier")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun sourceTierOrThrow(): SourceTier = sourceTier.getRequired("source_tier")

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [sourceTier].
             *
             * Unlike [sourceTier], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("source_tier")
            @ExcludeMissing
            fun _sourceTier(): JsonField<SourceTier> = sourceTier

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "source_tier" to this.sourceTier,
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
                 * [ServiceTierFallbackRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ServiceTierFallbackRate]. */
            class Builder internal constructor() {

                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("service_tier_fallback_rate")
                private var sourceTier: JsonField<SourceTier> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(serviceTierFallbackRate: ServiceTierFallbackRate) = apply {
                    threshold = serviceTierFallbackRate.threshold
                    type = serviceTierFallbackRate.type
                    sourceTier = serviceTierFallbackRate.sourceTier
                    additionalProperties =
                        serviceTierFallbackRate.additionalProperties.toMutableMap()
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("service_tier_fallback_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun sourceTier(sourceTier: SourceTier?) =
                    sourceTier(JsonField.ofNullable(sourceTier))

                /** Alias for calling [Builder.sourceTier] with `sourceTier.orElse(null)`. */
                fun sourceTier(sourceTier: Optional<SourceTier>) =
                    sourceTier(sourceTier.getOrNull())

                /**
                 * Sets [Builder.sourceTier] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sourceTier] with a well-typed [SourceTier] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sourceTier(sourceTier: JsonField<SourceTier>) = apply {
                    this.sourceTier = sourceTier
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [ServiceTierFallbackRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .threshold()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ServiceTierFallbackRate =
                    ServiceTierFallbackRate(
                        checkRequired("threshold", threshold),
                        type,
                        sourceTier,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): ServiceTierFallbackRate = apply {
                if (validated) {
                    return@apply
                }

                thresholdOrThrow()
                typeOrThrow()
                sourceTier().ifPresent { it.validate() }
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
                (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("service_tier_fallback_rate")) 1 else 0 } +
                    (sourceTier.asKnown().getOrNull()?.validity() ?: 0)

            class SourceTier
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val FAST = of("fast")

                    @JvmStatic fun of(value: String) = SourceTier(JsonField.of(value))
                }

                /** An enum containing [SourceTier]'s known values. */
                enum class Known {
                    FAST
                }

                /**
                 * An enum containing [SourceTier]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [SourceTier] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    FAST,
                    /**
                     * An enum member indicating that [SourceTier] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        FAST -> Value.FAST
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        FAST -> Known.FAST
                        else -> throw OpenAIInvalidDataException("Unknown SourceTier: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): SourceTier = apply {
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

                    return other is SourceTier && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ServiceTierFallbackRate &&
                    threshold == other.threshold &&
                    type == other.type &&
                    sourceTier == other.sourceTier &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(threshold, type, sourceTier, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ServiceTierFallbackRate{threshold=$threshold, type=$type, sourceTier=$sourceTier, additionalProperties=$additionalProperties}"
        }
    }

    class Filters
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val models: JsonField<List<String>>,
        private val observabilityTags: JsonField<List<String>>,
        private val projectIds: JsonField<List<String>>,
        private val serviceTiers: JsonField<List<ServiceTier>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("models")
            @ExcludeMissing
            models: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("observability_tags")
            @ExcludeMissing
            observabilityTags: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("project_ids")
            @ExcludeMissing
            projectIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("service_tiers")
            @ExcludeMissing
            serviceTiers: JsonField<List<ServiceTier>> = JsonMissing.of(),
        ) : this(
            models.map { it.toImmutable() },
            observabilityTags.map { it.toImmutable() },
            projectIds.map { it.toImmutable() },
            serviceTiers.map { it.toImmutable() },
            mutableMapOf(),
        )

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun models(): java.util.Optional<List<String>> = models.getOptional("models")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelsOrThrow(): List<String> = models.getRequired("models")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun observabilityTags(): java.util.Optional<List<String>> =
            observabilityTags.getOptional("observability_tags")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun observabilityTagsOrThrow(): List<String> =
            observabilityTags.getRequired("observability_tags")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun projectIds(): java.util.Optional<List<String>> = projectIds.getOptional("project_ids")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun projectIdsOrThrow(): List<String> = projectIds.getRequired("project_ids")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serviceTiers(): java.util.Optional<List<ServiceTier>> =
            serviceTiers.getOptional("service_tiers")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serviceTiersOrThrow(): List<ServiceTier> = serviceTiers.getRequired("service_tiers")

        /**
         * Returns the raw JSON value of [models].
         *
         * Unlike [models], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("models") @ExcludeMissing fun _models(): JsonField<List<String>> = models

        /**
         * Returns the raw JSON value of [observabilityTags].
         *
         * Unlike [observabilityTags], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("observability_tags")
        @ExcludeMissing
        fun _observabilityTags(): JsonField<List<String>> = observabilityTags

        /**
         * Returns the raw JSON value of [projectIds].
         *
         * Unlike [projectIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_ids")
        @ExcludeMissing
        fun _projectIds(): JsonField<List<String>> = projectIds

        /**
         * Returns the raw JSON value of [serviceTiers].
         *
         * Unlike [serviceTiers], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("service_tiers")
        @ExcludeMissing
        fun _serviceTiers(): JsonField<List<ServiceTier>> = serviceTiers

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
                "models" to this.models,
                "observability_tags" to this.observabilityTags,
                "project_ids" to this.projectIds,
                "service_tiers" to this.serviceTiers,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Filters]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Filters]. */
        class Builder internal constructor() {

            private var models: JsonField<MutableList<String>>? = null
            private var observabilityTags: JsonField<MutableList<String>>? = null
            private var projectIds: JsonField<MutableList<String>>? = null
            private var serviceTiers: JsonField<MutableList<ServiceTier>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(filters: Filters) = apply {
                models = filters.models.map { it.toMutableList() }
                observabilityTags = filters.observabilityTags.map { it.toMutableList() }
                projectIds = filters.projectIds.map { it.toMutableList() }
                serviceTiers = filters.serviceTiers.map { it.toMutableList() }
                additionalProperties = filters.additionalProperties.toMutableMap()
            }

            fun models(models: List<String>?) = models(JsonField.ofNullable(models))

            /** Alias for calling [Builder.models] with `models.orElse(null)`. */
            fun models(models: Optional<List<String>>) = models(models.getOrNull())

            /**
             * Sets [Builder.models] to an arbitrary JSON value.
             *
             * You should usually call [Builder.models] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun models(models: JsonField<List<String>>) = apply {
                this.models = models.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [models].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addModel(model: String) = apply {
                models =
                    (models?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("models", it).add(model)
                    }
            }

            fun observabilityTags(observabilityTags: List<String>) =
                observabilityTags(JsonField.of(observabilityTags))

            /**
             * Sets [Builder.observabilityTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.observabilityTags] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun observabilityTags(observabilityTags: JsonField<List<String>>) = apply {
                this.observabilityTags = observabilityTags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [observabilityTags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addObservabilityTag(observabilityTag: String) = apply {
                observabilityTags =
                    (observabilityTags?.takeUnless { it.isMissing() }
                            ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("observabilityTags", it).add(observabilityTag) }
            }

            fun projectIds(projectIds: List<String>?) = projectIds(JsonField.ofNullable(projectIds))

            /** Alias for calling [Builder.projectIds] with `projectIds.orElse(null)`. */
            fun projectIds(projectIds: Optional<List<String>>) = projectIds(projectIds.getOrNull())

            /**
             * Sets [Builder.projectIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectIds(projectIds: JsonField<List<String>>) = apply {
                this.projectIds = projectIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [projectIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProjectId(projectId: String) = apply {
                projectIds =
                    (projectIds?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("projectIds", it).add(projectId) }
            }

            fun serviceTiers(serviceTiers: List<ServiceTier>?) =
                serviceTiers(JsonField.ofNullable(serviceTiers))

            /** Alias for calling [Builder.serviceTiers] with `serviceTiers.orElse(null)`. */
            fun serviceTiers(serviceTiers: Optional<List<ServiceTier>>) =
                serviceTiers(serviceTiers.getOrNull())

            /**
             * Sets [Builder.serviceTiers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceTiers] with a well-typed `List<ServiceTier>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun serviceTiers(serviceTiers: JsonField<List<ServiceTier>>) = apply {
                this.serviceTiers = serviceTiers.map { it.toMutableList() }
            }

            /**
             * Adds a single [ServiceTier] to [serviceTiers].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addServiceTier(serviceTier: ServiceTier) = apply {
                serviceTiers =
                    (serviceTiers?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("serviceTiers", it).add(serviceTier) }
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
             * Returns an immutable instance of [Filters].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Filters =
                Filters(
                    (models ?: JsonMissing.of()).map { it.toImmutable() },
                    (observabilityTags ?: JsonMissing.of()).map { it.toImmutable() },
                    (projectIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (serviceTiers ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Filters = apply {
            if (validated) {
                return@apply
            }

            models()
            observabilityTags()
            projectIds()
            serviceTiers().ifPresent { it.forEach { it.validate() } }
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
            (models.asKnown().getOrNull()?.size ?: 0) +
                (observabilityTags.asKnown().getOrNull()?.size ?: 0) +
                (projectIds.asKnown().getOrNull()?.size ?: 0) +
                (serviceTiers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class ServiceTier @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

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

                @JvmField val DEFAULT = of("default")

                @JvmField val PRIORITY = of("priority")

                @JvmField val FLEX = of("flex")

                @JvmField val SCALE = of("scale")

                @JvmStatic fun of(value: String) = ServiceTier(JsonField.of(value))
            }

            /** An enum containing [ServiceTier]'s known values. */
            enum class Known {
                DEFAULT,
                PRIORITY,
                FLEX,
                SCALE,
            }

            /**
             * An enum containing [ServiceTier]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ServiceTier] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                DEFAULT,
                PRIORITY,
                FLEX,
                SCALE,
                /**
                 * An enum member indicating that [ServiceTier] was instantiated with an unknown
                 * value.
                 */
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
                    DEFAULT -> Value.DEFAULT
                    PRIORITY -> Value.PRIORITY
                    FLEX -> Value.FLEX
                    SCALE -> Value.SCALE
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
                    DEFAULT -> Known.DEFAULT
                    PRIORITY -> Known.PRIORITY
                    FLEX -> Known.FLEX
                    SCALE -> Known.SCALE
                    else -> throw OpenAIInvalidDataException("Unknown ServiceTier: $value")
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
            fun validate(): ServiceTier = apply {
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

                return other is ServiceTier && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Filters &&
                models == other.models &&
                observabilityTags == other.observabilityTags &&
                projectIds == other.projectIds &&
                serviceTiers == other.serviceTiers &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(models, observabilityTags, projectIds, serviceTiers, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Filters{models=$models, observabilityTags=$observabilityTags, projectIds=$projectIds, serviceTiers=$serviceTiers, additionalProperties=$additionalProperties}"
    }

    /**
     * Partially update notification settings. Omitted channels and fields retain their current
     * values. An empty object resets both channels to disabled.
     */
    class Notifications
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val email: JsonField<Email>,
        private val webhook: JsonField<Webhook>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("email") @ExcludeMissing email: JsonField<Email> = JsonMissing.of(),
            @JsonProperty("webhook") @ExcludeMissing webhook: JsonField<Webhook> = JsonMissing.of(),
        ) : this(email, webhook, mutableMapOf())

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun email(): java.util.Optional<Email> = email.getOptional("email")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun emailOrThrow(): Email = email.getRequired("email")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun webhook(): java.util.Optional<Webhook> = webhook.getOptional("webhook")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun webhookOrThrow(): Webhook = webhook.getRequired("webhook")

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<Email> = email

        /**
         * Returns the raw JSON value of [webhook].
         *
         * Unlike [webhook], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webhook") @ExcludeMissing fun _webhook(): JsonField<Webhook> = webhook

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
                "email" to this.email,
                "webhook" to this.webhook,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Notifications]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Notifications]. */
        class Builder internal constructor() {

            private var email: JsonField<Email> = JsonMissing.of()
            private var webhook: JsonField<Webhook> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(notifications: Notifications) = apply {
                email = notifications.email
                webhook = notifications.webhook
                additionalProperties = notifications.additionalProperties.toMutableMap()
            }

            fun email(email: Email) = email(JsonField.of(email))

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [Email] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun email(email: JsonField<Email>) = apply { this.email = email }

            fun webhook(webhook: Webhook) = webhook(JsonField.of(webhook))

            /**
             * Sets [Builder.webhook] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhook] with a well-typed [Webhook] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webhook(webhook: JsonField<Webhook>) = apply { this.webhook = webhook }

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
             * Returns an immutable instance of [Notifications].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Notifications =
                Notifications(email, webhook, additionalProperties.toMutableMap())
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
        fun validate(): Notifications = apply {
            if (validated) {
                return@apply
            }

            email().ifPresent { it.validate() }
            webhook().ifPresent { it.validate() }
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
            (email.asKnown().getOrNull()?.validity() ?: 0) +
                (webhook.asKnown().getOrNull()?.validity() ?: 0)

        class Email
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val addresses: JsonField<List<String>>,
            private val enabled: JsonField<Boolean>,
            private val orgOwners: JsonField<Boolean>,
            private val projectOwners: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("addresses")
                @ExcludeMissing
                addresses: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("enabled")
                @ExcludeMissing
                enabled: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("org_owners")
                @ExcludeMissing
                orgOwners: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("project_owners")
                @ExcludeMissing
                projectOwners: JsonField<Boolean> = JsonMissing.of(),
            ) : this(
                addresses.map { it.toImmutable() },
                enabled,
                orgOwners,
                projectOwners,
                mutableMapOf(),
            )

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun addresses(): java.util.Optional<List<String>> = addresses.getOptional("addresses")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun addressesOrThrow(): List<String> = addresses.getRequired("addresses")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun orgOwners(): java.util.Optional<Boolean> = orgOwners.getOptional("org_owners")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun orgOwnersOrThrow(): Boolean = orgOwners.getRequired("org_owners")

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun projectOwners(): java.util.Optional<Boolean> =
                projectOwners.getOptional("project_owners")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun projectOwnersOrThrow(): Boolean = projectOwners.getRequired("project_owners")

            /**
             * Returns the raw JSON value of [addresses].
             *
             * Unlike [addresses], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("addresses")
            @ExcludeMissing
            fun _addresses(): JsonField<List<String>> = addresses

            /**
             * Returns the raw JSON value of [enabled].
             *
             * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

            /**
             * Returns the raw JSON value of [orgOwners].
             *
             * Unlike [orgOwners], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("org_owners")
            @ExcludeMissing
            fun _orgOwners(): JsonField<Boolean> = orgOwners

            /**
             * Returns the raw JSON value of [projectOwners].
             *
             * Unlike [projectOwners], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("project_owners")
            @ExcludeMissing
            fun _projectOwners(): JsonField<Boolean> = projectOwners

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "addresses" to this.addresses,
                    "enabled" to this.enabled,
                    "org_owners" to this.orgOwners,
                    "project_owners" to this.projectOwners,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Email]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Email]. */
            class Builder internal constructor() {

                private var addresses: JsonField<MutableList<String>>? = null
                private var enabled: JsonField<Boolean> = JsonMissing.of()
                private var orgOwners: JsonField<Boolean> = JsonMissing.of()
                private var projectOwners: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(email: Email) = apply {
                    addresses = email.addresses.map { it.toMutableList() }
                    enabled = email.enabled
                    orgOwners = email.orgOwners
                    projectOwners = email.projectOwners
                    additionalProperties = email.additionalProperties.toMutableMap()
                }

                fun addresses(addresses: List<String>) = addresses(JsonField.of(addresses))

                /**
                 * Sets [Builder.addresses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.addresses] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun addresses(addresses: JsonField<List<String>>) = apply {
                    this.addresses = addresses.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [addresses].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAddress(address: String) = apply {
                    addresses =
                        (addresses?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("addresses", it).add(address) }
                }

                fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

                /**
                 * Sets [Builder.enabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.enabled] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

                fun orgOwners(orgOwners: Boolean) = orgOwners(JsonField.of(orgOwners))

                /**
                 * Sets [Builder.orgOwners] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.orgOwners] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun orgOwners(orgOwners: JsonField<Boolean>) = apply { this.orgOwners = orgOwners }

                fun projectOwners(projectOwners: Boolean) =
                    projectOwners(JsonField.of(projectOwners))

                /**
                 * Sets [Builder.projectOwners] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.projectOwners] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun projectOwners(projectOwners: JsonField<Boolean>) = apply {
                    this.projectOwners = projectOwners
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Email].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Email =
                    Email(
                        (addresses ?: JsonMissing.of()).map { it.toImmutable() },
                        enabled,
                        orgOwners,
                        projectOwners,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Email = apply {
                if (validated) {
                    return@apply
                }

                addresses()
                enabled()
                orgOwners()
                projectOwners()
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
                (addresses.asKnown().getOrNull()?.size ?: 0) +
                    (if (enabled.asKnown().isPresent) 1 else 0) +
                    (if (orgOwners.asKnown().isPresent) 1 else 0) +
                    (if (projectOwners.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Email &&
                    addresses == other.addresses &&
                    enabled == other.enabled &&
                    orgOwners == other.orgOwners &&
                    projectOwners == other.projectOwners &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(addresses, enabled, orgOwners, projectOwners, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Email{addresses=$addresses, enabled=$enabled, orgOwners=$orgOwners, projectOwners=$projectOwners, additionalProperties=$additionalProperties}"
        }

        class Webhook
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val enabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("enabled")
                @ExcludeMissing
                enabled: JsonField<Boolean> = JsonMissing.of()
            ) : this(enabled, mutableMapOf())

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

            /**
             * Returns the raw JSON value of [enabled].
             *
             * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(additionalProperties, "enabled" to this.enabled)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Webhook]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Webhook]. */
            class Builder internal constructor() {

                private var enabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(webhook: Webhook) = apply {
                    enabled = webhook.enabled
                    additionalProperties = webhook.additionalProperties.toMutableMap()
                }

                fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

                /**
                 * Sets [Builder.enabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.enabled] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Webhook].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Webhook = Webhook(enabled, additionalProperties.toMutableMap())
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
            fun validate(): Webhook = apply {
                if (validated) {
                    return@apply
                }

                enabled()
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
            @JvmSynthetic internal fun validity(): Int = (if (enabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Webhook &&
                    enabled == other.enabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(enabled, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Webhook{enabled=$enabled, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Notifications &&
                email == other.email &&
                webhook == other.webhook &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(email, webhook, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Notifications{email=$email, webhook=$webhook, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AlertRuleUpdateParams &&
            projectId == other.projectId &&
            alertRuleId == other.alertRuleId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(projectId, alertRuleId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "AlertRuleUpdateParams{projectId=$projectId, alertRuleId=$alertRuleId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
