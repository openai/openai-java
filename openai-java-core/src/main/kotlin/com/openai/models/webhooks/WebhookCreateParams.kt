// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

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
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** Creates a webhook endpoint for the authenticated project. */
class WebhookCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** @see Body.eventTypes */
    fun eventTypes(): java.util.Optional<List<EventType>> = body.eventTypes()

    /** @see Body.eventTypesOrThrow */
    fun eventTypesOrThrow(): List<EventType> = body.eventTypesOrThrow()

    /** @see Body.name */
    fun name(): java.util.Optional<String> = body.name()

    /** @see Body.nameOrThrow */
    fun nameOrThrow(): String = body.nameOrThrow()

    /** @see Body.url */
    fun url(): java.util.Optional<String> = body.url()

    /** @see Body.urlOrThrow */
    fun urlOrThrow(): String = body.urlOrThrow()

    /**
     * Returns the raw JSON value of [eventTypes].
     *
     * Unlike [eventTypes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _eventTypes(): JsonField<List<EventType>> = body._eventTypes()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _url(): JsonField<String> = body._url()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WebhookCreateParams].
         *
         * The following fields are required:
         * ```java
         * .eventTypes()
         * .name()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WebhookCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(webhookCreateParams: WebhookCreateParams) = apply {
            body = webhookCreateParams.body.toBuilder()
            additionalHeaders = webhookCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = webhookCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [eventTypes]
         * - [name]
         * - [url]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The event types that trigger deliveries to this endpoint. */
        fun eventTypes(eventTypes: List<EventType>) = apply { body.eventTypes(eventTypes) }

        /**
         * Sets [Builder.eventTypes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventTypes] with a well-typed `List<EventType>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventTypes(eventTypes: JsonField<List<EventType>>) = apply {
            body.eventTypes(eventTypes)
        }

        /**
         * Adds a single [EventType] to [eventTypes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEventType(eventType: EventType) = apply { body.addEventType(eventType) }

        /** A human-readable name for the webhook endpoint. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** The HTTPS URL that receives webhook deliveries. */
        fun url(url: String) = apply { body.url(url) }

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { body.url(url) }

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
         * Returns an immutable instance of [WebhookCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .eventTypes()
         * .name()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookCreateParams =
            WebhookCreateParams(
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
        private val eventTypes: JsonField<List<EventType>>,
        private val name: JsonField<String>,
        private val url: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("event_types")
            @ExcludeMissing
            eventTypes: JsonField<List<EventType>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        ) : this(eventTypes, name, url, mutableMapOf())

        /**
         * The event types that trigger deliveries to this endpoint. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun eventTypes(): java.util.Optional<List<EventType>> =
            eventTypes.getOptional("event_types")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun eventTypesOrThrow(): List<EventType> = eventTypes.getRequired("event_types")

        /**
         * A human-readable name for the webhook endpoint. The schema requires this property.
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
         * The HTTPS URL that receives webhook deliveries. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun url(): java.util.Optional<String> = url.getOptional("url")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun urlOrThrow(): String = url.getRequired("url")

        /**
         * Returns the raw JSON value of [eventTypes].
         *
         * Unlike [eventTypes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_types")
        @ExcludeMissing
        fun _eventTypes(): JsonField<List<EventType>> = eventTypes

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [url].
         *
         * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
                "event_types" to this.eventTypes,
                "name" to this.name,
                "url" to this.url,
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
             * .eventTypes()
             * .name()
             * .url()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var eventTypes: JsonField<MutableList<EventType>>? = null
            private var name: JsonField<String>? = null
            private var url: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                eventTypes = body.eventTypes.map { it.toMutableList() }
                name = body.name
                url = body.url
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The event types that trigger deliveries to this endpoint. */
            fun eventTypes(eventTypes: List<EventType>) = eventTypes(JsonField.of(eventTypes))

            /**
             * Sets [Builder.eventTypes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventTypes] with a well-typed `List<EventType>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun eventTypes(eventTypes: JsonField<List<EventType>>) = apply {
                this.eventTypes = eventTypes.map { it.toMutableList() }
            }

            /**
             * Adds a single [EventType] to [eventTypes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEventType(eventType: EventType) = apply {
                eventTypes =
                    (eventTypes?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("eventTypes", it).add(eventType) }
            }

            /** A human-readable name for the webhook endpoint. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** The HTTPS URL that receives webhook deliveries. */
            fun url(url: String) = url(JsonField.of(url))

            /**
             * Sets [Builder.url] to an arbitrary JSON value.
             *
             * You should usually call [Builder.url] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun url(url: JsonField<String>) = apply { this.url = url }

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
             * .eventTypes()
             * .name()
             * .url()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("eventTypes", eventTypes).map { it.toImmutable() },
                    checkRequired("name", name),
                    checkRequired("url", url),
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

            eventTypesOrThrow().forEach { it.validate() }
            nameOrThrow()
            urlOrThrow()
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
            (eventTypes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (url.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                eventTypes == other.eventTypes &&
                name == other.name &&
                url == other.url &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(eventTypes, name, url, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{eventTypes=$eventTypes, name=$name, url=$url, additionalProperties=$additionalProperties}"
    }

    class EventType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val HEALTH_ALERT_TRIGGERED = of("health.alert.triggered")

            @JvmField val HEALTH_ALERT_RESOLVED = of("health.alert.resolved")

            @JvmField val BATCH_COMPLETED = of("batch.completed")

            @JvmField val BATCH_FAILED = of("batch.failed")

            @JvmField val BATCH_EXPIRED = of("batch.expired")

            @JvmField val BATCH_CANCELLED = of("batch.cancelled")

            @JvmField val RESPONSE_COMPLETED = of("response.completed")

            @JvmField val RESPONSE_FAILED = of("response.failed")

            @JvmField val RESPONSE_CANCELLED = of("response.cancelled")

            @JvmField val RESPONSE_INCOMPLETE = of("response.incomplete")

            @JvmField val EVAL_RUN_SUCCEEDED = of("eval.run.succeeded")

            @JvmField val EVAL_RUN_FAILED = of("eval.run.failed")

            @JvmField val EVAL_RUN_CANCELED = of("eval.run.canceled")

            @JvmField val FINE_TUNING_JOB_SUCCEEDED = of("fine_tuning.job.succeeded")

            @JvmField val FINE_TUNING_JOB_FAILED = of("fine_tuning.job.failed")

            @JvmField val FINE_TUNING_JOB_CANCELLED = of("fine_tuning.job.cancelled")

            @JvmField val REALTIME_CALL_INCOMING = of("realtime.call.incoming")

            @JvmField val VIDEO_COMPLETED = of("video.completed")

            @JvmField val VIDEO_FAILED = of("video.failed")

            @JvmField val AGENT_ENVIRONMENT_READY = of("agent.environment.ready")

            @JvmField val AGENT_ENVIRONMENT_FAILED = of("agent.environment.failed")

            @JvmField val AGENT_ENVIRONMENT_SUSPENDED = of("agent.environment.suspended")

            @JvmField val AGENT_ENVIRONMENT_EXPIRED = of("agent.environment.expired")

            @JvmField val AGENT_SESSION_CREATED = of("agent.session.created")

            @JvmField val AGENT_SESSION_ACTION_REQUIRED = of("agent.session.action_required")

            @JvmField
            val AGENT_SESSION_ASYNC_ACTION_REQUESTED = of("agent.session.async_action_requested")

            @JvmField val AGENT_SESSION_IN_PROGRESS = of("agent.session.in_progress")

            @JvmField val AGENT_SESSION_IDLE = of("agent.session.idle")

            @JvmField val AGENT_SESSION_FAILED = of("agent.session.failed")

            @JvmField val SAFETY_ALERT_CREATED = of("safety.alert.created")

            @JvmStatic fun of(value: String) = EventType(JsonField.of(value))
        }

        /** An enum containing [EventType]'s known values. */
        enum class Known {
            HEALTH_ALERT_TRIGGERED,
            HEALTH_ALERT_RESOLVED,
            BATCH_COMPLETED,
            BATCH_FAILED,
            BATCH_EXPIRED,
            BATCH_CANCELLED,
            RESPONSE_COMPLETED,
            RESPONSE_FAILED,
            RESPONSE_CANCELLED,
            RESPONSE_INCOMPLETE,
            EVAL_RUN_SUCCEEDED,
            EVAL_RUN_FAILED,
            EVAL_RUN_CANCELED,
            FINE_TUNING_JOB_SUCCEEDED,
            FINE_TUNING_JOB_FAILED,
            FINE_TUNING_JOB_CANCELLED,
            REALTIME_CALL_INCOMING,
            VIDEO_COMPLETED,
            VIDEO_FAILED,
            AGENT_ENVIRONMENT_READY,
            AGENT_ENVIRONMENT_FAILED,
            AGENT_ENVIRONMENT_SUSPENDED,
            AGENT_ENVIRONMENT_EXPIRED,
            AGENT_SESSION_CREATED,
            AGENT_SESSION_ACTION_REQUIRED,
            AGENT_SESSION_ASYNC_ACTION_REQUESTED,
            AGENT_SESSION_IN_PROGRESS,
            AGENT_SESSION_IDLE,
            AGENT_SESSION_FAILED,
            SAFETY_ALERT_CREATED,
        }

        /**
         * An enum containing [EventType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EventType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HEALTH_ALERT_TRIGGERED,
            HEALTH_ALERT_RESOLVED,
            BATCH_COMPLETED,
            BATCH_FAILED,
            BATCH_EXPIRED,
            BATCH_CANCELLED,
            RESPONSE_COMPLETED,
            RESPONSE_FAILED,
            RESPONSE_CANCELLED,
            RESPONSE_INCOMPLETE,
            EVAL_RUN_SUCCEEDED,
            EVAL_RUN_FAILED,
            EVAL_RUN_CANCELED,
            FINE_TUNING_JOB_SUCCEEDED,
            FINE_TUNING_JOB_FAILED,
            FINE_TUNING_JOB_CANCELLED,
            REALTIME_CALL_INCOMING,
            VIDEO_COMPLETED,
            VIDEO_FAILED,
            AGENT_ENVIRONMENT_READY,
            AGENT_ENVIRONMENT_FAILED,
            AGENT_ENVIRONMENT_SUSPENDED,
            AGENT_ENVIRONMENT_EXPIRED,
            AGENT_SESSION_CREATED,
            AGENT_SESSION_ACTION_REQUIRED,
            AGENT_SESSION_ASYNC_ACTION_REQUESTED,
            AGENT_SESSION_IN_PROGRESS,
            AGENT_SESSION_IDLE,
            AGENT_SESSION_FAILED,
            SAFETY_ALERT_CREATED,
            /**
             * An enum member indicating that [EventType] was instantiated with an unknown value.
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
                HEALTH_ALERT_TRIGGERED -> Value.HEALTH_ALERT_TRIGGERED
                HEALTH_ALERT_RESOLVED -> Value.HEALTH_ALERT_RESOLVED
                BATCH_COMPLETED -> Value.BATCH_COMPLETED
                BATCH_FAILED -> Value.BATCH_FAILED
                BATCH_EXPIRED -> Value.BATCH_EXPIRED
                BATCH_CANCELLED -> Value.BATCH_CANCELLED
                RESPONSE_COMPLETED -> Value.RESPONSE_COMPLETED
                RESPONSE_FAILED -> Value.RESPONSE_FAILED
                RESPONSE_CANCELLED -> Value.RESPONSE_CANCELLED
                RESPONSE_INCOMPLETE -> Value.RESPONSE_INCOMPLETE
                EVAL_RUN_SUCCEEDED -> Value.EVAL_RUN_SUCCEEDED
                EVAL_RUN_FAILED -> Value.EVAL_RUN_FAILED
                EVAL_RUN_CANCELED -> Value.EVAL_RUN_CANCELED
                FINE_TUNING_JOB_SUCCEEDED -> Value.FINE_TUNING_JOB_SUCCEEDED
                FINE_TUNING_JOB_FAILED -> Value.FINE_TUNING_JOB_FAILED
                FINE_TUNING_JOB_CANCELLED -> Value.FINE_TUNING_JOB_CANCELLED
                REALTIME_CALL_INCOMING -> Value.REALTIME_CALL_INCOMING
                VIDEO_COMPLETED -> Value.VIDEO_COMPLETED
                VIDEO_FAILED -> Value.VIDEO_FAILED
                AGENT_ENVIRONMENT_READY -> Value.AGENT_ENVIRONMENT_READY
                AGENT_ENVIRONMENT_FAILED -> Value.AGENT_ENVIRONMENT_FAILED
                AGENT_ENVIRONMENT_SUSPENDED -> Value.AGENT_ENVIRONMENT_SUSPENDED
                AGENT_ENVIRONMENT_EXPIRED -> Value.AGENT_ENVIRONMENT_EXPIRED
                AGENT_SESSION_CREATED -> Value.AGENT_SESSION_CREATED
                AGENT_SESSION_ACTION_REQUIRED -> Value.AGENT_SESSION_ACTION_REQUIRED
                AGENT_SESSION_ASYNC_ACTION_REQUESTED -> Value.AGENT_SESSION_ASYNC_ACTION_REQUESTED
                AGENT_SESSION_IN_PROGRESS -> Value.AGENT_SESSION_IN_PROGRESS
                AGENT_SESSION_IDLE -> Value.AGENT_SESSION_IDLE
                AGENT_SESSION_FAILED -> Value.AGENT_SESSION_FAILED
                SAFETY_ALERT_CREATED -> Value.SAFETY_ALERT_CREATED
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
                HEALTH_ALERT_TRIGGERED -> Known.HEALTH_ALERT_TRIGGERED
                HEALTH_ALERT_RESOLVED -> Known.HEALTH_ALERT_RESOLVED
                BATCH_COMPLETED -> Known.BATCH_COMPLETED
                BATCH_FAILED -> Known.BATCH_FAILED
                BATCH_EXPIRED -> Known.BATCH_EXPIRED
                BATCH_CANCELLED -> Known.BATCH_CANCELLED
                RESPONSE_COMPLETED -> Known.RESPONSE_COMPLETED
                RESPONSE_FAILED -> Known.RESPONSE_FAILED
                RESPONSE_CANCELLED -> Known.RESPONSE_CANCELLED
                RESPONSE_INCOMPLETE -> Known.RESPONSE_INCOMPLETE
                EVAL_RUN_SUCCEEDED -> Known.EVAL_RUN_SUCCEEDED
                EVAL_RUN_FAILED -> Known.EVAL_RUN_FAILED
                EVAL_RUN_CANCELED -> Known.EVAL_RUN_CANCELED
                FINE_TUNING_JOB_SUCCEEDED -> Known.FINE_TUNING_JOB_SUCCEEDED
                FINE_TUNING_JOB_FAILED -> Known.FINE_TUNING_JOB_FAILED
                FINE_TUNING_JOB_CANCELLED -> Known.FINE_TUNING_JOB_CANCELLED
                REALTIME_CALL_INCOMING -> Known.REALTIME_CALL_INCOMING
                VIDEO_COMPLETED -> Known.VIDEO_COMPLETED
                VIDEO_FAILED -> Known.VIDEO_FAILED
                AGENT_ENVIRONMENT_READY -> Known.AGENT_ENVIRONMENT_READY
                AGENT_ENVIRONMENT_FAILED -> Known.AGENT_ENVIRONMENT_FAILED
                AGENT_ENVIRONMENT_SUSPENDED -> Known.AGENT_ENVIRONMENT_SUSPENDED
                AGENT_ENVIRONMENT_EXPIRED -> Known.AGENT_ENVIRONMENT_EXPIRED
                AGENT_SESSION_CREATED -> Known.AGENT_SESSION_CREATED
                AGENT_SESSION_ACTION_REQUIRED -> Known.AGENT_SESSION_ACTION_REQUIRED
                AGENT_SESSION_ASYNC_ACTION_REQUESTED -> Known.AGENT_SESSION_ASYNC_ACTION_REQUESTED
                AGENT_SESSION_IN_PROGRESS -> Known.AGENT_SESSION_IN_PROGRESS
                AGENT_SESSION_IDLE -> Known.AGENT_SESSION_IDLE
                AGENT_SESSION_FAILED -> Known.AGENT_SESSION_FAILED
                SAFETY_ALERT_CREATED -> Known.SAFETY_ALERT_CREATED
                else -> throw OpenAIInvalidDataException("Unknown EventType: $value")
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
        fun validate(): EventType = apply {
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

            return other is EventType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WebhookCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "WebhookCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
