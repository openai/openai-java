// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alertrules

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
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class HealthAlertRule
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val condition: JsonField<Condition>,
    private val createdAt: JsonField<Long>,
    private val enabled: JsonField<Boolean>,
    private val filters: JsonField<Filters>,
    private val name: JsonField<String>,
    private val notifications: JsonField<Notifications>,
    private val object_: JsonValue,
    private val organizationId: JsonField<String>,
    private val updatedAt: JsonField<Long>,
    private val version: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("condition")
        @ExcludeMissing
        condition: JsonField<Condition> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("filters") @ExcludeMissing filters: JsonField<Filters> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("notifications")
        @ExcludeMissing
        notifications: JsonField<Notifications> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<Long> = JsonMissing.of(),
    ) : this(
        id,
        condition,
        createdAt,
        enabled,
        filters,
        name,
        notifications,
        object_,
        organizationId,
        updatedAt,
        version,
        mutableMapOf(),
    )

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun condition(): java.util.Optional<Condition> = condition.getOptional("condition")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun conditionOrThrow(): Condition = condition.getRequired("condition")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun filters(): java.util.Optional<Filters> = filters.getOptional("filters")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun filtersOrThrow(): Filters = filters.getRequired("filters")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun name(): java.util.Optional<String> = name.getOptional("name")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun nameOrThrow(): String = name.getRequired("name")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun notifications(): java.util.Optional<Notifications> =
        notifications.getOptional("notifications")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun notificationsOrThrow(): Notifications = notifications.getRequired("notifications")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("health.alert_rule")) ->
                throw OpenAIInvalidDataException("`object` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun organizationId(): java.util.Optional<String> = organizationId.getOptional("organization_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun organizationIdOrThrow(): String = organizationId.getRequired("organization_id")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun updatedAt(): java.util.Optional<Long> = updatedAt.getOptional("updated_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun updatedAtOrThrow(): Long = updatedAt.getRequired("updated_at")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun version(): java.util.Optional<Long> = version.getOptional("version")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun versionOrThrow(): Long = version.getRequired("version")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("condition") @ExcludeMissing fun _condition(): JsonField<Condition> = condition

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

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
     * Unlike [notifications], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("notifications")
    @ExcludeMissing
    fun _notifications(): JsonField<Notifications> = notifications

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<Long> = updatedAt

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<Long> = version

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
            "id" to this.id,
            "condition" to this.condition,
            "created_at" to this.createdAt,
            "enabled" to this.enabled,
            "filters" to this.filters,
            "name" to this.name,
            "notifications" to this.notifications,
            "object" to this.object_,
            "organization_id" to this.organizationId,
            "updated_at" to this.updatedAt,
            "version" to this.version,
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
         * Returns a mutable builder for constructing an instance of [HealthAlertRule].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .condition()
         * .createdAt()
         * .enabled()
         * .filters()
         * .name()
         * .notifications()
         * .organizationId()
         * .updatedAt()
         * .version()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [HealthAlertRule]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var condition: JsonField<Condition>? = null
        private var createdAt: JsonField<Long>? = null
        private var enabled: JsonField<Boolean>? = null
        private var filters: JsonField<Filters>? = null
        private var name: JsonField<String>? = null
        private var notifications: JsonField<Notifications>? = null
        private var object_: JsonValue = JsonValue.from("health.alert_rule")
        private var organizationId: JsonField<String>? = null
        private var updatedAt: JsonField<Long>? = null
        private var version: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(healthAlertRule: HealthAlertRule) = apply {
            id = healthAlertRule.id
            condition = healthAlertRule.condition
            createdAt = healthAlertRule.createdAt
            enabled = healthAlertRule.enabled
            filters = healthAlertRule.filters
            name = healthAlertRule.name
            notifications = healthAlertRule.notifications
            object_ = healthAlertRule.object_
            organizationId = healthAlertRule.organizationId
            updatedAt = healthAlertRule.updatedAt
            version = healthAlertRule.version
            additionalProperties = healthAlertRule.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun condition(condition: Condition) = condition(JsonField.of(condition))

        /**
         * Sets [Builder.condition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.condition] with a well-typed [Condition] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun condition(condition: JsonField<Condition>) = apply { this.condition = condition }

        /** Alias for calling [condition] with `Condition.ofErrorRate(errorRate)`. */
        fun condition(errorRate: Condition.ErrorRate) = condition(Condition.ofErrorRate(errorRate))

        /**
         * Alias for calling [condition] with `Condition.ofPromptCacheHitRate(promptCacheHitRate)`.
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
         * Alias for calling [condition] with
         * `Condition.ofServiceTierFallbackRate(serviceTierFallbackRate)`.
         */
        fun condition(serviceTierFallbackRate: Condition.ServiceTierFallbackRate) =
            condition(Condition.ofServiceTierFallbackRate(serviceTierFallbackRate))

        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

        fun filters(filters: Filters) = filters(JsonField.of(filters))

        /**
         * Sets [Builder.filters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filters] with a well-typed [Filters] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filters(filters: JsonField<Filters>) = apply { this.filters = filters }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun notifications(notifications: Notifications) = notifications(JsonField.of(notifications))

        /**
         * Sets [Builder.notifications] to an arbitrary JSON value.
         *
         * You should usually call [Builder.notifications] with a well-typed [Notifications] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun notifications(notifications: JsonField<Notifications>) = apply {
            this.notifications = notifications
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("health.alert_rule")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        fun updatedAt(updatedAt: Long) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun updatedAt(updatedAt: JsonField<Long>) = apply { this.updatedAt = updatedAt }

        fun version(version: Long) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun version(version: JsonField<Long>) = apply { this.version = version }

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
         * Returns an immutable instance of [HealthAlertRule].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .condition()
         * .createdAt()
         * .enabled()
         * .filters()
         * .name()
         * .notifications()
         * .organizationId()
         * .updatedAt()
         * .version()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): HealthAlertRule =
            HealthAlertRule(
                checkRequired("id", id),
                checkRequired("condition", condition),
                checkRequired("createdAt", createdAt),
                checkRequired("enabled", enabled),
                checkRequired("filters", filters),
                checkRequired("name", name),
                checkRequired("notifications", notifications),
                object_,
                checkRequired("organizationId", organizationId),
                checkRequired("updatedAt", updatedAt),
                checkRequired("version", version),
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
    fun validate(): HealthAlertRule = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        conditionOrThrow().validate()
        createdAtOrThrow()
        enabledOrThrow()
        filtersOrThrow().validate()
        nameOrThrow()
        notificationsOrThrow().validate()
        object_OrThrow()
        organizationIdOrThrow()
        updatedAtOrThrow()
        versionOrThrow()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (condition.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (enabled.asKnown().isPresent) 1 else 0) +
            (filters.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (notifications.asKnown().getOrNull()?.validity() ?: 0) +
            object_.let { if (it == JsonValue.from("health.alert_rule")) 1 else 0 } +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (version.asKnown().isPresent) 1 else 0)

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
            private val statusClass: JsonField<StatusClass>,
            private val statusCodes: JsonField<List<Long>>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val windowSeconds: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("status_class")
                @ExcludeMissing
                statusClass: JsonField<StatusClass> = JsonMissing.of(),
                @JsonProperty("status_codes")
                @ExcludeMissing
                statusCodes: JsonField<List<Long>> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("window_seconds")
                @ExcludeMissing
                windowSeconds: JsonField<Long> = JsonMissing.of(),
            ) : this(
                statusClass,
                statusCodes.map { it.toImmutable() },
                threshold,
                type,
                windowSeconds,
                mutableMapOf(),
            )

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
                    "status_class" to this.statusClass,
                    "status_codes" to this.statusCodes,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "window_seconds" to this.windowSeconds,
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
                 * .statusClass()
                 * .threshold()
                 * .windowSeconds()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ErrorRate]. */
            class Builder internal constructor() {

                private var statusClass: JsonField<StatusClass>? = null
                private var statusCodes: JsonField<MutableList<Long>>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("error_rate")
                private var windowSeconds: JsonField<Long>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(errorRate: ErrorRate) = apply {
                    statusClass = errorRate.statusClass
                    statusCodes = errorRate.statusCodes.map { it.toMutableList() }
                    threshold = errorRate.threshold
                    type = errorRate.type
                    windowSeconds = errorRate.windowSeconds
                    additionalProperties = errorRate.additionalProperties.toMutableMap()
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
                        (statusCodes ?: JsonField.of(mutableListOf())).also {
                            checkKnown("statusCodes", it).add(statusCode)
                        }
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
                 * .statusClass()
                 * .threshold()
                 * .windowSeconds()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ErrorRate =
                    ErrorRate(
                        checkRequired("statusClass", statusClass),
                        checkRequired("statusCodes", statusCodes ?: JsonNull.of()).map {
                            it.toImmutable()
                        },
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("windowSeconds", windowSeconds),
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

                statusClassOrThrow().validate()
                statusCodes()
                thresholdOrThrow()
                typeOrThrow()
                windowSecondsOrThrow()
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
                (statusClass.asKnown().getOrNull()?.validity() ?: 0) +
                    (statusCodes.asKnown().getOrNull()?.size ?: 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("error_rate")) 1 else 0 } +
                    (if (windowSeconds.asKnown().isPresent) 1 else 0)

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
                    statusClass == other.statusClass &&
                    statusCodes == other.statusCodes &&
                    threshold == other.threshold &&
                    type == other.type &&
                    windowSeconds == other.windowSeconds &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    statusClass,
                    statusCodes,
                    threshold,
                    type,
                    windowSeconds,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ErrorRate{statusClass=$statusClass, statusCodes=$statusCodes, threshold=$threshold, type=$type, windowSeconds=$windowSeconds, additionalProperties=$additionalProperties}"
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
            private val consecutiveMinutes: JsonField<Long>,
            private val metric: JsonField<Metric>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("consecutive_minutes")
                @ExcludeMissing
                consecutiveMinutes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("metric")
                @ExcludeMissing
                metric: JsonField<Metric> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(consecutiveMinutes, metric, threshold, type, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * Returns the raw JSON value of [consecutiveMinutes].
             *
             * Unlike [consecutiveMinutes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("consecutive_minutes")
            @ExcludeMissing
            fun _consecutiveMinutes(): JsonField<Long> = consecutiveMinutes

            /**
             * Returns the raw JSON value of [metric].
             *
             * Unlike [metric], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("metric") @ExcludeMissing fun _metric(): JsonField<Metric> = metric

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
                    "consecutive_minutes" to this.consecutiveMinutes,
                    "metric" to this.metric,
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
                 * Returns a mutable builder for constructing an instance of [RateLimitUtilization].
                 *
                 * The following fields are required:
                 * ```java
                 * .consecutiveMinutes()
                 * .metric()
                 * .threshold()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [RateLimitUtilization]. */
            class Builder internal constructor() {

                private var consecutiveMinutes: JsonField<Long>? = null
                private var metric: JsonField<Metric>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("rate_limit_utilization")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(rateLimitUtilization: RateLimitUtilization) = apply {
                    consecutiveMinutes = rateLimitUtilization.consecutiveMinutes
                    metric = rateLimitUtilization.metric
                    threshold = rateLimitUtilization.threshold
                    type = rateLimitUtilization.type
                    additionalProperties = rateLimitUtilization.additionalProperties.toMutableMap()
                }

                fun consecutiveMinutes(consecutiveMinutes: Long) =
                    consecutiveMinutes(JsonField.of(consecutiveMinutes))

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

                fun metric(metric: Metric) = metric(JsonField.of(metric))

                /**
                 * Sets [Builder.metric] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metric] with a well-typed [Metric] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metric(metric: JsonField<Metric>) = apply { this.metric = metric }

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
                 * JsonValue.from("rate_limit_utilization")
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
                 * Returns an immutable instance of [RateLimitUtilization].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .consecutiveMinutes()
                 * .metric()
                 * .threshold()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): RateLimitUtilization =
                    RateLimitUtilization(
                        checkRequired("consecutiveMinutes", consecutiveMinutes),
                        checkRequired("metric", metric),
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
            fun validate(): RateLimitUtilization = apply {
                if (validated) {
                    return@apply
                }

                consecutiveMinutesOrThrow()
                metricOrThrow().validate()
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
                (if (consecutiveMinutes.asKnown().isPresent) 1 else 0) +
                    (metric.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("rate_limit_utilization")) 1 else 0 }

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
                    consecutiveMinutes == other.consecutiveMinutes &&
                    metric == other.metric &&
                    threshold == other.threshold &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(consecutiveMinutes, metric, threshold, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "RateLimitUtilization{consecutiveMinutes=$consecutiveMinutes, metric=$metric, threshold=$threshold, type=$type, additionalProperties=$additionalProperties}"
        }

        class ServiceTierFallbackRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val sourceTier: JsonField<SourceTier>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("source_tier")
                @ExcludeMissing
                sourceTier: JsonField<SourceTier> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(sourceTier, threshold, type, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * Returns the raw JSON value of [sourceTier].
             *
             * Unlike [sourceTier], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("source_tier")
            @ExcludeMissing
            fun _sourceTier(): JsonField<SourceTier> = sourceTier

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
                    "source_tier" to this.sourceTier,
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
                 * Returns a mutable builder for constructing an instance of
                 * [ServiceTierFallbackRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .sourceTier()
                 * .threshold()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ServiceTierFallbackRate]. */
            class Builder internal constructor() {

                private var sourceTier: JsonField<SourceTier>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("service_tier_fallback_rate")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(serviceTierFallbackRate: ServiceTierFallbackRate) = apply {
                    sourceTier = serviceTierFallbackRate.sourceTier
                    threshold = serviceTierFallbackRate.threshold
                    type = serviceTierFallbackRate.type
                    additionalProperties =
                        serviceTierFallbackRate.additionalProperties.toMutableMap()
                }

                fun sourceTier(sourceTier: SourceTier) = sourceTier(JsonField.of(sourceTier))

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
                 * .sourceTier()
                 * .threshold()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ServiceTierFallbackRate =
                    ServiceTierFallbackRate(
                        checkRequired("sourceTier", sourceTier),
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
            fun validate(): ServiceTierFallbackRate = apply {
                if (validated) {
                    return@apply
                }

                sourceTierOrThrow().validate()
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
                (sourceTier.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("service_tier_fallback_rate")) 1 else 0 }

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
                    sourceTier == other.sourceTier &&
                    threshold == other.threshold &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(sourceTier, threshold, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ServiceTierFallbackRate{sourceTier=$sourceTier, threshold=$threshold, type=$type, additionalProperties=$additionalProperties}"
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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

            /**
             * Returns a mutable builder for constructing an instance of [Filters].
             *
             * The following fields are required:
             * ```java
             * .models()
             * .observabilityTags()
             * .projectIds()
             * .serviceTiers()
             * ```
             */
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

            fun models(models: List<String>) = models(JsonField.of(models))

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
                    (models ?: JsonField.of(mutableListOf())).also {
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
                    (observabilityTags ?: JsonField.of(mutableListOf())).also {
                        checkKnown("observabilityTags", it).add(observabilityTag)
                    }
            }

            fun projectIds(projectIds: List<String>) = projectIds(JsonField.of(projectIds))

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
                    (projectIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("projectIds", it).add(projectId)
                    }
            }

            fun serviceTiers(serviceTiers: List<ServiceTier>) =
                serviceTiers(JsonField.of(serviceTiers))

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
                    (serviceTiers ?: JsonField.of(mutableListOf())).also {
                        checkKnown("serviceTiers", it).add(serviceTier)
                    }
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
             *
             * The following fields are required:
             * ```java
             * .models()
             * .observabilityTags()
             * .projectIds()
             * .serviceTiers()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Filters =
                Filters(
                    checkRequired("models", models).map { it.toImmutable() },
                    checkRequired("observabilityTags", observabilityTags).map { it.toImmutable() },
                    checkRequired("projectIds", projectIds).map { it.toImmutable() },
                    checkRequired("serviceTiers", serviceTiers).map { it.toImmutable() },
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

            modelsOrThrow()
            observabilityTagsOrThrow()
            projectIdsOrThrow()
            serviceTiersOrThrow().forEach { it.validate() }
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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

            /**
             * Returns a mutable builder for constructing an instance of [Notifications].
             *
             * The following fields are required:
             * ```java
             * .email()
             * .webhook()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Notifications]. */
        class Builder internal constructor() {

            private var email: JsonField<Email>? = null
            private var webhook: JsonField<Webhook>? = null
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
             *
             * The following fields are required:
             * ```java
             * .email()
             * .webhook()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Notifications =
                Notifications(
                    checkRequired("email", email),
                    checkRequired("webhook", webhook),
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
        fun validate(): Notifications = apply {
            if (validated) {
                return@apply
            }

            emailOrThrow().validate()
            webhookOrThrow().validate()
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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

                /**
                 * Returns a mutable builder for constructing an instance of [Email].
                 *
                 * The following fields are required:
                 * ```java
                 * .addresses()
                 * .enabled()
                 * .orgOwners()
                 * .projectOwners()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Email]. */
            class Builder internal constructor() {

                private var addresses: JsonField<MutableList<String>>? = null
                private var enabled: JsonField<Boolean>? = null
                private var orgOwners: JsonField<Boolean>? = null
                private var projectOwners: JsonField<Boolean>? = null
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
                        (addresses ?: JsonField.of(mutableListOf())).also {
                            checkKnown("addresses", it).add(address)
                        }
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
                 *
                 * The following fields are required:
                 * ```java
                 * .addresses()
                 * .enabled()
                 * .orgOwners()
                 * .projectOwners()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Email =
                    Email(
                        checkRequired("addresses", addresses).map { it.toImmutable() },
                        checkRequired("enabled", enabled),
                        checkRequired("orgOwners", orgOwners),
                        checkRequired("projectOwners", projectOwners),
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

                addressesOrThrow()
                enabledOrThrow()
                orgOwnersOrThrow()
                projectOwnersOrThrow()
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
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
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

                /**
                 * Returns a mutable builder for constructing an instance of [Webhook].
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Webhook]. */
            class Builder internal constructor() {

                private var enabled: JsonField<Boolean>? = null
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
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Webhook =
                    Webhook(checkRequired("enabled", enabled), additionalProperties.toMutableMap())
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

                enabledOrThrow()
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

        return other is HealthAlertRule &&
            id == other.id &&
            condition == other.condition &&
            createdAt == other.createdAt &&
            enabled == other.enabled &&
            filters == other.filters &&
            name == other.name &&
            notifications == other.notifications &&
            object_ == other.object_ &&
            organizationId == other.organizationId &&
            updatedAt == other.updatedAt &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            condition,
            createdAt,
            enabled,
            filters,
            name,
            notifications,
            object_,
            organizationId,
            updatedAt,
            version,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "HealthAlertRule{id=$id, condition=$condition, createdAt=$createdAt, enabled=$enabled, filters=$filters, name=$name, notifications=$notifications, object_=$object_, organizationId=$organizationId, updatedAt=$updatedAt, version=$version, additionalProperties=$additionalProperties}"
}
