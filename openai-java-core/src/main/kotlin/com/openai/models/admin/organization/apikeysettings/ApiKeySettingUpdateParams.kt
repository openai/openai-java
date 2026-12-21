// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeysettings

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
 * Update which project-attached keys can be created. Requires organization.read and
 * organization.write. Omitted key types retain their current policy.
 */
class ApiKeySettingUpdateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** @see Body.creation */
    fun creation(): java.util.Optional<Creation> = body.creation()

    /** @see Body.creationOrThrow */
    fun creationOrThrow(): Creation = body.creationOrThrow()

    /**
     * Returns the raw JSON value of [creation].
     *
     * Unlike [creation], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _creation(): JsonField<Creation> = body._creation()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ApiKeySettingUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .creation()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ApiKeySettingUpdateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(apiKeySettingUpdateParams: ApiKeySettingUpdateParams) = apply {
            body = apiKeySettingUpdateParams.body.toBuilder()
            additionalHeaders = apiKeySettingUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = apiKeySettingUpdateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [creation]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun creation(creation: Creation) = apply { body.creation(creation) }

        /**
         * Sets [Builder.creation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creation] with a well-typed [Creation] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun creation(creation: JsonField<Creation>) = apply { body.creation(creation) }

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
         * Returns an immutable instance of [ApiKeySettingUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .creation()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ApiKeySettingUpdateParams =
            ApiKeySettingUpdateParams(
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
        private val creation: JsonField<Creation>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("creation")
            @ExcludeMissing
            creation: JsonField<Creation> = JsonMissing.of()
        ) : this(creation, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun creation(): java.util.Optional<Creation> = creation.getOptional("creation")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun creationOrThrow(): Creation = creation.getRequired("creation")

        /**
         * Returns the raw JSON value of [creation].
         *
         * Unlike [creation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("creation") @ExcludeMissing fun _creation(): JsonField<Creation> = creation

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
            collectAllProperties(additionalProperties, "creation" to this.creation)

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
             * .creation()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var creation: JsonField<Creation>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                creation = body.creation
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun creation(creation: Creation) = creation(JsonField.of(creation))

            /**
             * Sets [Builder.creation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creation] with a well-typed [Creation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun creation(creation: JsonField<Creation>) = apply { this.creation = creation }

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
             * .creation()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(checkRequired("creation", creation), additionalProperties.toMutableMap())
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

            creationOrThrow().validate()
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
        internal fun validity(): Int = (creation.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                creation == other.creation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(creation, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{creation=$creation, additionalProperties=$additionalProperties}"
    }

    class Creation
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val serviceAccountKeys: JsonField<ServiceAccountKeys>,
        private val userOwnedProjectKeys: JsonField<UserOwnedProjectKeys>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("service_account_keys")
            @ExcludeMissing
            serviceAccountKeys: JsonField<ServiceAccountKeys> = JsonMissing.of(),
            @JsonProperty("user_owned_project_keys")
            @ExcludeMissing
            userOwnedProjectKeys: JsonField<UserOwnedProjectKeys> = JsonMissing.of(),
        ) : this(serviceAccountKeys, userOwnedProjectKeys, mutableMapOf())

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serviceAccountKeys(): java.util.Optional<ServiceAccountKeys> =
            serviceAccountKeys.getOptional("service_account_keys")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serviceAccountKeysOrThrow(): ServiceAccountKeys =
            serviceAccountKeys.getRequired("service_account_keys")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun userOwnedProjectKeys(): java.util.Optional<UserOwnedProjectKeys> =
            userOwnedProjectKeys.getOptional("user_owned_project_keys")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun userOwnedProjectKeysOrThrow(): UserOwnedProjectKeys =
            userOwnedProjectKeys.getRequired("user_owned_project_keys")

        /**
         * Returns the raw JSON value of [serviceAccountKeys].
         *
         * Unlike [serviceAccountKeys], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("service_account_keys")
        @ExcludeMissing
        fun _serviceAccountKeys(): JsonField<ServiceAccountKeys> = serviceAccountKeys

        /**
         * Returns the raw JSON value of [userOwnedProjectKeys].
         *
         * Unlike [userOwnedProjectKeys], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("user_owned_project_keys")
        @ExcludeMissing
        fun _userOwnedProjectKeys(): JsonField<UserOwnedProjectKeys> = userOwnedProjectKeys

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
                "service_account_keys" to this.serviceAccountKeys,
                "user_owned_project_keys" to this.userOwnedProjectKeys,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Creation]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Creation]. */
        class Builder internal constructor() {

            private var serviceAccountKeys: JsonField<ServiceAccountKeys> = JsonMissing.of()
            private var userOwnedProjectKeys: JsonField<UserOwnedProjectKeys> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(creation: Creation) = apply {
                serviceAccountKeys = creation.serviceAccountKeys
                userOwnedProjectKeys = creation.userOwnedProjectKeys
                additionalProperties = creation.additionalProperties.toMutableMap()
            }

            fun serviceAccountKeys(serviceAccountKeys: ServiceAccountKeys) =
                serviceAccountKeys(JsonField.of(serviceAccountKeys))

            /**
             * Sets [Builder.serviceAccountKeys] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceAccountKeys] with a well-typed
             * [ServiceAccountKeys] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun serviceAccountKeys(serviceAccountKeys: JsonField<ServiceAccountKeys>) = apply {
                this.serviceAccountKeys = serviceAccountKeys
            }

            fun userOwnedProjectKeys(userOwnedProjectKeys: UserOwnedProjectKeys) =
                userOwnedProjectKeys(JsonField.of(userOwnedProjectKeys))

            /**
             * Sets [Builder.userOwnedProjectKeys] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userOwnedProjectKeys] with a well-typed
             * [UserOwnedProjectKeys] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun userOwnedProjectKeys(userOwnedProjectKeys: JsonField<UserOwnedProjectKeys>) =
                apply {
                    this.userOwnedProjectKeys = userOwnedProjectKeys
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
             * Returns an immutable instance of [Creation].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Creation =
                Creation(
                        serviceAccountKeys,
                        userOwnedProjectKeys,
                        additionalProperties.toMutableMap(),
                    )
                    .also {
                        val properties = it._allProperties()
                        check(
                            (properties["user_owned_project_keys"]?.let {
                                !it.isMissing() && !it.isNull()
                            } == true) ||
                                (properties["service_account_keys"]?.let {
                                    !it.isMissing() && !it.isNull()
                                } == true)
                        ) {
                            "The request body requires user_owned_project_keys or service_account_keys"
                        }
                    }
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
        fun validate(): Creation = apply {
            if (validated) {
                return@apply
            }

            serviceAccountKeys().ifPresent { it.validate() }
            userOwnedProjectKeys().ifPresent { it.validate() }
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
            (serviceAccountKeys.asKnown().getOrNull()?.validity() ?: 0) +
                (userOwnedProjectKeys.asKnown().getOrNull()?.validity() ?: 0)

        class ServiceAccountKeys
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowed: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed")
                @ExcludeMissing
                allowed: JsonField<Boolean> = JsonMissing.of()
            ) : this(allowed, mutableMapOf())

            /**
             * Whether new keys of this type can be created. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun allowed(): java.util.Optional<Boolean> = allowed.getOptional("allowed")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun allowedOrThrow(): Boolean = allowed.getRequired("allowed")

            /**
             * Returns the raw JSON value of [allowed].
             *
             * Unlike [allowed], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("allowed") @ExcludeMissing fun _allowed(): JsonField<Boolean> = allowed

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
                collectAllProperties(additionalProperties, "allowed" to this.allowed)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [ServiceAccountKeys].
                 *
                 * The following fields are required:
                 * ```java
                 * .allowed()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ServiceAccountKeys]. */
            class Builder internal constructor() {

                private var allowed: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(serviceAccountKeys: ServiceAccountKeys) = apply {
                    allowed = serviceAccountKeys.allowed
                    additionalProperties = serviceAccountKeys.additionalProperties.toMutableMap()
                }

                /** Whether new keys of this type can be created. */
                fun allowed(allowed: Boolean) = allowed(JsonField.of(allowed))

                /**
                 * Sets [Builder.allowed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowed] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun allowed(allowed: JsonField<Boolean>) = apply { this.allowed = allowed }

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
                 * Returns an immutable instance of [ServiceAccountKeys].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .allowed()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ServiceAccountKeys =
                    ServiceAccountKeys(
                        checkRequired("allowed", allowed),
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
            fun validate(): ServiceAccountKeys = apply {
                if (validated) {
                    return@apply
                }

                allowedOrThrow()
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
            @JvmSynthetic internal fun validity(): Int = (if (allowed.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ServiceAccountKeys &&
                    allowed == other.allowed &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(allowed, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ServiceAccountKeys{allowed=$allowed, additionalProperties=$additionalProperties}"
        }

        class UserOwnedProjectKeys
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowed: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed")
                @ExcludeMissing
                allowed: JsonField<Boolean> = JsonMissing.of()
            ) : this(allowed, mutableMapOf())

            /**
             * Whether new keys of this type can be created. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun allowed(): java.util.Optional<Boolean> = allowed.getOptional("allowed")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun allowedOrThrow(): Boolean = allowed.getRequired("allowed")

            /**
             * Returns the raw JSON value of [allowed].
             *
             * Unlike [allowed], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("allowed") @ExcludeMissing fun _allowed(): JsonField<Boolean> = allowed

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
                collectAllProperties(additionalProperties, "allowed" to this.allowed)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [UserOwnedProjectKeys].
                 *
                 * The following fields are required:
                 * ```java
                 * .allowed()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UserOwnedProjectKeys]. */
            class Builder internal constructor() {

                private var allowed: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(userOwnedProjectKeys: UserOwnedProjectKeys) = apply {
                    allowed = userOwnedProjectKeys.allowed
                    additionalProperties = userOwnedProjectKeys.additionalProperties.toMutableMap()
                }

                /** Whether new keys of this type can be created. */
                fun allowed(allowed: Boolean) = allowed(JsonField.of(allowed))

                /**
                 * Sets [Builder.allowed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowed] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun allowed(allowed: JsonField<Boolean>) = apply { this.allowed = allowed }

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
                 * Returns an immutable instance of [UserOwnedProjectKeys].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .allowed()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UserOwnedProjectKeys =
                    UserOwnedProjectKeys(
                        checkRequired("allowed", allowed),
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
            fun validate(): UserOwnedProjectKeys = apply {
                if (validated) {
                    return@apply
                }

                allowedOrThrow()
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
            @JvmSynthetic internal fun validity(): Int = (if (allowed.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UserOwnedProjectKeys &&
                    allowed == other.allowed &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(allowed, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UserOwnedProjectKeys{allowed=$allowed, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Creation &&
                serviceAccountKeys == other.serviceAccountKeys &&
                userOwnedProjectKeys == other.userOwnedProjectKeys &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(serviceAccountKeys, userOwnedProjectKeys, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Creation{serviceAccountKeys=$serviceAccountKeys, userOwnedProjectKeys=$userOwnedProjectKeys, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ApiKeySettingUpdateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ApiKeySettingUpdateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
