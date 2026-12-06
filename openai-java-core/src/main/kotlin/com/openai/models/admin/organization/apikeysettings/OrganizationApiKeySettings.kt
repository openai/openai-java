// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeysettings

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class OrganizationApiKeySettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val creation: JsonField<Creation>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("creation") @ExcludeMissing creation: JsonField<Creation> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(creation, object_, mutableMapOf())

    /**
     * Null when governance is unavailable. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun creation(): java.util.Optional<Creation> = creation.getOptional("creation")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun creationOrThrow(): Creation = creation.getRequired("creation")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("organization.api_key_settings")) ->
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
        collectAllProperties(
            additionalProperties,
            "creation" to this.creation,
            "object" to this.object_,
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
         * Returns a mutable builder for constructing an instance of [OrganizationApiKeySettings].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OrganizationApiKeySettings]. */
    class Builder internal constructor() {

        private var creation: JsonField<Creation>? = JsonNull.of()
        private var object_: JsonValue = JsonValue.from("organization.api_key_settings")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(organizationApiKeySettings: OrganizationApiKeySettings) = apply {
            creation = organizationApiKeySettings.creation
            object_ = organizationApiKeySettings.object_
            additionalProperties = organizationApiKeySettings.additionalProperties.toMutableMap()
        }

        /** Null when governance is unavailable. */
        fun creation(creation: Creation?) = creation(JsonField.ofNullable(creation))

        /** Alias for calling [Builder.creation] with `creation.orElse(null)`. */
        fun creation(creation: Optional<Creation>) = creation(creation.getOrNull())

        /**
         * Sets [Builder.creation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creation] with a well-typed [Creation] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun creation(creation: JsonField<Creation>) = apply { this.creation = creation }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("organization.api_key_settings")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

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
         * Returns an immutable instance of [OrganizationApiKeySettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): OrganizationApiKeySettings =
            OrganizationApiKeySettings(
                checkRequired("creation", creation),
                object_,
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
    fun validate(): OrganizationApiKeySettings = apply {
        if (validated) {
            return@apply
        }

        creation().ifPresent { it.validate() }
        object_OrThrow()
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
        (creation.asKnown().getOrNull()?.validity() ?: 0) +
            object_.let { if (it == JsonValue.from("organization.api_key_settings")) 1 else 0 }

    /** Null when governance is unavailable. */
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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
         * The schema requires this property. Returns empty if the JSON property is missing or null.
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

            /**
             * Returns a mutable builder for constructing an instance of [Creation].
             *
             * The following fields are required:
             * ```java
             * .serviceAccountKeys()
             * .userOwnedProjectKeys()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Creation]. */
        class Builder internal constructor() {

            private var serviceAccountKeys: JsonField<ServiceAccountKeys>? = null
            private var userOwnedProjectKeys: JsonField<UserOwnedProjectKeys>? = null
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
             *
             * The following fields are required:
             * ```java
             * .serviceAccountKeys()
             * .userOwnedProjectKeys()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Creation =
                Creation(
                    checkRequired("serviceAccountKeys", serviceAccountKeys),
                    checkRequired("userOwnedProjectKeys", userOwnedProjectKeys),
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
        fun validate(): Creation = apply {
            if (validated) {
                return@apply
            }

            serviceAccountKeysOrThrow().validate()
            userOwnedProjectKeysOrThrow().validate()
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

        return other is OrganizationApiKeySettings &&
            creation == other.creation &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(creation, object_, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "OrganizationApiKeySettings{creation=$creation, object_=$object_, additionalProperties=$additionalProperties}"
}
