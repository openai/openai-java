// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.externalstorage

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
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ExternalStorageConfiguration
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<Long>,
    private val geography: JsonField<String>,
    private val object_: JsonValue,
    private val projectId: JsonField<String>,
    private val provider: JsonField<Provider>,
    private val status: JsonField<Status>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("geography") @ExcludeMissing geography: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("project_id") @ExcludeMissing projectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("provider") @ExcludeMissing provider: JsonField<Provider> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
    ) : this(id, createdAt, geography, object_, projectId, provider, status, mutableMapOf())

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
    fun geography(): java.util.Optional<String> = geography.getOptional("geography")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun geographyOrThrow(): String = geography.getRequired("geography")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("organization.external_storage")) ->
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
    fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun projectIdOrThrow(): String = projectId.getRequired("project_id")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun provider(): java.util.Optional<Provider> = provider.getOptional("provider")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun providerOrThrow(): Provider = provider.getRequired("provider")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun status(): java.util.Optional<Status> = status.getOptional("status")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun statusOrThrow(): Status = status.getRequired("status")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

    /**
     * Returns the raw JSON value of [geography].
     *
     * Unlike [geography], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("geography") @ExcludeMissing fun _geography(): JsonField<String> = geography

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

    /**
     * Returns the raw JSON value of [provider].
     *
     * Unlike [provider], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<Provider> = provider

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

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
            "created_at" to this.createdAt,
            "geography" to this.geography,
            "object" to this.object_,
            "project_id" to this.projectId,
            "provider" to this.provider,
            "status" to this.status,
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
         * Returns a mutable builder for constructing an instance of [ExternalStorageConfiguration].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .geography()
         * .projectId()
         * .provider()
         * .status()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExternalStorageConfiguration]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<Long>? = null
        private var geography: JsonField<String>? = null
        private var object_: JsonValue = JsonValue.from("organization.external_storage")
        private var projectId: JsonField<String>? = null
        private var provider: JsonField<Provider>? = null
        private var status: JsonField<Status>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(externalStorageConfiguration: ExternalStorageConfiguration) = apply {
            id = externalStorageConfiguration.id
            createdAt = externalStorageConfiguration.createdAt
            geography = externalStorageConfiguration.geography
            object_ = externalStorageConfiguration.object_
            projectId = externalStorageConfiguration.projectId
            provider = externalStorageConfiguration.provider
            status = externalStorageConfiguration.status
            additionalProperties = externalStorageConfiguration.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        fun geography(geography: String) = geography(JsonField.of(geography))

        /**
         * Sets [Builder.geography] to an arbitrary JSON value.
         *
         * You should usually call [Builder.geography] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun geography(geography: JsonField<String>) = apply { this.geography = geography }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("organization.external_storage")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

        fun provider(provider: Provider) = provider(JsonField.of(provider))

        /**
         * Sets [Builder.provider] to an arbitrary JSON value.
         *
         * You should usually call [Builder.provider] with a well-typed [Provider] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun provider(provider: JsonField<Provider>) = apply { this.provider = provider }

        /** Alias for calling [provider] with `Provider.ofAws(aws)`. */
        fun provider(aws: AwsExternalStorageProvider) = provider(Provider.ofAws(aws))

        /** Alias for calling [provider] with `Provider.ofAzure(azure)`. */
        fun provider(azure: AzureExternalStorageProvider) = provider(Provider.ofAzure(azure))

        /** Alias for calling [provider] with `Provider.ofGcp(gcp)`. */
        fun provider(gcp: GcpExternalStorageProvider) = provider(Provider.ofGcp(gcp))

        /** Alias for calling [provider] with `Provider.ofOci(oci)`. */
        fun provider(oci: OciExternalStorageProvider) = provider(Provider.ofOci(oci))

        /** Alias for calling [provider] with `Provider.ofCustomEndpoint(customEndpoint)`. */
        fun provider(customEndpoint: CustomEndpointProvider) =
            provider(Provider.ofCustomEndpoint(customEndpoint))

        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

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
         * Returns an immutable instance of [ExternalStorageConfiguration].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .geography()
         * .projectId()
         * .provider()
         * .status()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ExternalStorageConfiguration =
            ExternalStorageConfiguration(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("geography", geography),
                object_,
                checkRequired("projectId", projectId),
                checkRequired("provider", provider),
                checkRequired("status", status),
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
    fun validate(): ExternalStorageConfiguration = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        createdAtOrThrow()
        geographyOrThrow()
        object_OrThrow()
        projectIdOrThrow()
        providerOrThrow().validate()
        statusOrThrow().validate()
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
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (geography.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("organization.external_storage")) 1 else 0 } +
            (if (projectId.asKnown().isPresent) 1 else 0) +
            (provider.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0)

    @JsonDeserialize(using = Provider.Deserializer::class)
    @JsonSerialize(using = Provider.Serializer::class)
    class Provider
    private constructor(
        private val aws: AwsExternalStorageProvider? = null,
        private val azure: AzureExternalStorageProvider? = null,
        private val gcp: GcpExternalStorageProvider? = null,
        private val oci: OciExternalStorageProvider? = null,
        private val customEndpoint: CustomEndpointProvider? = null,
        private val _json: JsonValue? = null,
    ) {

        fun aws(): Optional<AwsExternalStorageProvider> = Optional.ofNullable(aws)

        fun azure(): Optional<AzureExternalStorageProvider> = Optional.ofNullable(azure)

        fun gcp(): Optional<GcpExternalStorageProvider> = Optional.ofNullable(gcp)

        fun oci(): Optional<OciExternalStorageProvider> = Optional.ofNullable(oci)

        fun customEndpoint(): Optional<CustomEndpointProvider> = Optional.ofNullable(customEndpoint)

        fun isAws(): Boolean = aws != null

        fun isAzure(): Boolean = azure != null

        fun isGcp(): Boolean = gcp != null

        fun isOci(): Boolean = oci != null

        fun isCustomEndpoint(): Boolean = customEndpoint != null

        fun asAws(): AwsExternalStorageProvider = aws.getOrThrow("aws")

        fun asAzure(): AzureExternalStorageProvider = azure.getOrThrow("azure")

        fun asGcp(): GcpExternalStorageProvider = gcp.getOrThrow("gcp")

        fun asOci(): OciExternalStorageProvider = oci.getOrThrow("oci")

        fun asCustomEndpoint(): CustomEndpointProvider = customEndpoint.getOrThrow("customEndpoint")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /** Maps this value using an immutable callback registration snapshot. */
        fun <T> match(handler: Handler<T>): T = handler.apply(this)

        /**
         * SDK-owned dispatch. Omitted callbacks use [Builder.onDefault], or throw a payload-free
         * error. Callback return values (including null) and exceptions are propagated unchanged.
         * Immutable registration does not make callbacks or their captured state thread-safe.
         */
        class Handler<T>
        private constructor(
            private val callbacks: Map<String, (Provider) -> T>,
            private val onDefault: java.util.function.Function<in Provider, out T>?,
        ) {
            fun apply(value: Provider): T {
                val callback =
                    when {
                        value.aws != null -> callbacks["aws"]
                        value.azure != null -> callbacks["azure"]
                        value.gcp != null -> callbacks["gcp"]
                        value.oci != null -> callbacks["oci"]
                        value.customEndpoint != null -> callbacks["customEndpoint"]
                        else -> null
                    }
                if (callback != null) return callback(value)
                if (onDefault != null) return onDefault.apply(value)
                throw OpenAIInvalidDataException("Unhandled Provider")
            }

            companion object {
                @JvmStatic fun <T> builder(): Builder<T> = Builder()
            }

            /** Repeated setters replace earlier registrations. [build] copies the registrations. */
            class Builder<T> internal constructor() {
                private val callbacks = mutableMapOf<String, (Provider) -> T>()
                private var onDefault: java.util.function.Function<in Provider, out T>? = null

                fun onAws(
                    callback: java.util.function.Function<in AwsExternalStorageProvider, out T>
                ) = apply { callbacks["aws"] = { value -> callback.apply(value.aws!!) } }

                fun onAzure(
                    callback: java.util.function.Function<in AzureExternalStorageProvider, out T>
                ) = apply { callbacks["azure"] = { value -> callback.apply(value.azure!!) } }

                fun onGcp(
                    callback: java.util.function.Function<in GcpExternalStorageProvider, out T>
                ) = apply { callbacks["gcp"] = { value -> callback.apply(value.gcp!!) } }

                fun onOci(
                    callback: java.util.function.Function<in OciExternalStorageProvider, out T>
                ) = apply { callbacks["oci"] = { value -> callback.apply(value.oci!!) } }

                fun onCustomEndpoint(
                    callback: java.util.function.Function<in CustomEndpointProvider, out T>
                ) = apply {
                    callbacks["customEndpoint"] = { value ->
                        callback.apply(value.customEndpoint!!)
                    }
                }

                /**
                 * Receives this union for both unknown and recognized-but-unregistered variants.
                 */
                fun onDefault(callback: java.util.function.Function<in Provider, out T>) = apply {
                    onDefault = callback
                }

                /** Builds a snapshot; registration of every variant is intentionally optional. */
                fun build(): Handler<T> = Handler(callbacks.toMap(), onDefault)
            }
        }

        private fun <T> dispatchCurrent(visitor: CurrentVisitor<T>): T =
            when {
                aws != null -> visitor.visitAws(aws)
                azure != null -> visitor.visitAzure(azure)
                gcp != null -> visitor.visitGcp(gcp)
                oci != null -> visitor.visitOci(oci)
                customEndpoint != null -> visitor.visitCustomEndpoint(customEndpoint)
                else -> visitor.unknown(_json)
            }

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
         * Optional<String> result = provider.accept(new Provider.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAws(AwsExternalStorageProvider aws) {
         *         return Optional.of(aws.toString());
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
        @Deprecated("Use match with Handler.builder(); removed in 5.0")
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                aws != null -> visitor.visitAws(aws)
                azure != null -> visitor.visitAzure(azure)
                else -> visitor.unknown(_json ?: JsonValue.from(this))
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
        fun validate(): Provider = apply {
            if (validated) {
                return@apply
            }

            dispatchCurrent(
                object : CurrentVisitor<Unit> {
                    override fun visitAws(aws: AwsExternalStorageProvider) {
                        aws.validate()
                    }

                    override fun visitAzure(azure: AzureExternalStorageProvider) {
                        azure.validate()
                    }

                    override fun visitGcp(gcp: GcpExternalStorageProvider) {
                        gcp.validate()
                    }

                    override fun visitOci(oci: OciExternalStorageProvider) {
                        oci.validate()
                    }

                    override fun visitCustomEndpoint(customEndpoint: CustomEndpointProvider) {
                        customEndpoint.validate()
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
            dispatchCurrent(
                object : CurrentVisitor<Int> {
                    override fun visitAws(aws: AwsExternalStorageProvider) = aws.validity()

                    override fun visitAzure(azure: AzureExternalStorageProvider) = azure.validity()

                    override fun visitGcp(gcp: GcpExternalStorageProvider) = gcp.validity()

                    override fun visitOci(oci: OciExternalStorageProvider) = oci.validity()

                    override fun visitCustomEndpoint(customEndpoint: CustomEndpointProvider) =
                        customEndpoint.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Provider &&
                aws == other.aws &&
                azure == other.azure &&
                gcp == other.gcp &&
                oci == other.oci &&
                customEndpoint == other.customEndpoint &&
                (aws != null ||
                    azure != null ||
                    gcp != null ||
                    oci != null ||
                    customEndpoint != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (
                aws == null && azure == null && gcp == null && oci == null && customEndpoint == null
            )
                Objects.hash(_json)
            else Objects.hash(aws, azure, gcp, oci, customEndpoint)

        override fun toString(): String =
            when {
                aws != null -> "Provider{aws=$aws}"
                azure != null -> "Provider{azure=$azure}"
                gcp != null -> "Provider{gcp=$gcp}"
                oci != null -> "Provider{oci=$oci}"
                customEndpoint != null -> "Provider{customEndpoint=$customEndpoint}"
                _json != null -> "Provider{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Provider")
            }

        companion object {

            @JvmStatic fun ofAws(aws: AwsExternalStorageProvider) = Provider(aws = aws)

            @JvmStatic fun ofAzure(azure: AzureExternalStorageProvider) = Provider(azure = azure)

            @JvmStatic fun ofGcp(gcp: GcpExternalStorageProvider) = Provider(gcp = gcp)

            @JvmStatic fun ofOci(oci: OciExternalStorageProvider) = Provider(oci = oci)

            @JvmStatic
            fun ofCustomEndpoint(customEndpoint: CustomEndpointProvider) =
                Provider(customEndpoint = customEndpoint)
        }

        /**
         * An interface that defines how to map each variant of [Provider] to a value of type [T].
         */
        @Deprecated("Use Handler.builder(); removed in 5.0")
        interface Visitor<out T> {

            fun visitAws(aws: AwsExternalStorageProvider): T

            fun visitAzure(azure: AzureExternalStorageProvider): T

            /**
             * Maps an unknown variant of [Provider] to a value of type [T].
             *
             * An instance of [Provider] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Provider")
            }
        }

        /**
         * An interface that defines how to map each variant of [Provider] to a value of type [T].
         */
        private interface CurrentVisitor<out T> {

            fun visitAws(aws: AwsExternalStorageProvider): T

            fun visitAzure(azure: AzureExternalStorageProvider): T

            fun visitGcp(gcp: GcpExternalStorageProvider): T

            fun visitOci(oci: OciExternalStorageProvider): T

            fun visitCustomEndpoint(customEndpoint: CustomEndpointProvider): T

            /**
             * Maps an unknown variant of [Provider] to a value of type [T].
             *
             * An instance of [Provider] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Provider")
            }
        }

        internal class Deserializer : BaseDeserializer<Provider>(Provider::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Provider {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "aws" -> {
                        return tryDeserialize(
                                node,
                                AwsExternalStorageProvider::class.javaObjectType,
                            )
                            ?.let { Provider(aws = it, _json = json) } ?: Provider(_json = json)
                    }
                    "azure" -> {
                        return tryDeserialize(
                                node,
                                AzureExternalStorageProvider::class.javaObjectType,
                            )
                            ?.let { Provider(azure = it, _json = json) } ?: Provider(_json = json)
                    }
                    "gcp" -> {
                        return tryDeserialize(
                                node,
                                GcpExternalStorageProvider::class.javaObjectType,
                            )
                            ?.let { Provider(gcp = it, _json = json) } ?: Provider(_json = json)
                    }
                    "oci" -> {
                        return tryDeserialize(
                                node,
                                OciExternalStorageProvider::class.javaObjectType,
                            )
                            ?.let { Provider(oci = it, _json = json) } ?: Provider(_json = json)
                    }
                    "custom_endpoint" -> {
                        return tryDeserialize(node, CustomEndpointProvider::class.javaObjectType)
                            ?.let { Provider(customEndpoint = it, _json = json) }
                            ?: Provider(_json = json)
                    }
                }

                return Provider(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Provider>(Provider::class) {

            override fun serialize(
                value: Provider,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.aws != null -> generator.writeObject(value.aws)
                    value.azure != null -> generator.writeObject(value.azure)
                    value.gcp != null -> generator.writeObject(value.gcp)
                    value.oci != null -> generator.writeObject(value.oci)
                    value.customEndpoint != null -> generator.writeObject(value.customEndpoint)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Provider")
                }
            }
        }
    }

    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val PENDING = of("pending")

            @JvmField val VALIDATED = of("validated")

            @JvmField val DEGRADED = of("degraded")

            @JvmField val UNHEALTHY = of("unhealthy")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            VALIDATED,
            DEGRADED,
            UNHEALTHY,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            VALIDATED,
            DEGRADED,
            UNHEALTHY,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                PENDING -> Value.PENDING
                VALIDATED -> Value.VALIDATED
                DEGRADED -> Value.DEGRADED
                UNHEALTHY -> Value.UNHEALTHY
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
                PENDING -> Known.PENDING
                VALIDATED -> Known.VALIDATED
                DEGRADED -> Known.DEGRADED
                UNHEALTHY -> Known.UNHEALTHY
                else -> throw OpenAIInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExternalStorageConfiguration &&
            id == other.id &&
            createdAt == other.createdAt &&
            geography == other.geography &&
            object_ == other.object_ &&
            projectId == other.projectId &&
            provider == other.provider &&
            status == other.status &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            geography,
            object_,
            projectId,
            provider,
            status,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ExternalStorageConfiguration{id=$id, createdAt=$createdAt, geography=$geography, object_=$object_, projectId=$projectId, provider=$provider, status=$status, additionalProperties=$additionalProperties}"
}
