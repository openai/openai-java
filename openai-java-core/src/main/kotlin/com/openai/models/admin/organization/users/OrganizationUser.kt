// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.users

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Represents an individual `user` within an organization. */
class OrganizationUser
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val addedAt: JsonField<Long>,
    private val object_: JsonValue,
    private val apiKeyLastUsedAt: JsonField<Long>,
    private val created: JsonField<Long>,
    private val developerPersona: JsonField<String>,
    private val email: JsonField<String>,
    private val isDefault: JsonField<Boolean>,
    private val isScaleTierAuthorizedPurchaser: JsonField<Boolean>,
    private val isScimManaged: JsonField<Boolean>,
    private val isServiceAccount: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val projects: JsonField<Projects>,
    private val role: JsonField<String>,
    private val technicalLevel: JsonField<String>,
    private val user: JsonField<User>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("added_at") @ExcludeMissing addedAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("api_key_last_used_at")
        @ExcludeMissing
        apiKeyLastUsedAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("created") @ExcludeMissing created: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("developer_persona")
        @ExcludeMissing
        developerPersona: JsonField<String> = JsonMissing.of(),
        @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_default")
        @ExcludeMissing
        isDefault: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_scale_tier_authorized_purchaser")
        @ExcludeMissing
        isScaleTierAuthorizedPurchaser: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_scim_managed")
        @ExcludeMissing
        isScimManaged: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_service_account")
        @ExcludeMissing
        isServiceAccount: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("projects") @ExcludeMissing projects: JsonField<Projects> = JsonMissing.of(),
        @JsonProperty("role") @ExcludeMissing role: JsonField<String> = JsonMissing.of(),
        @JsonProperty("technical_level")
        @ExcludeMissing
        technicalLevel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("user") @ExcludeMissing user: JsonField<User> = JsonMissing.of(),
    ) : this(
        id,
        addedAt,
        object_,
        apiKeyLastUsedAt,
        created,
        developerPersona,
        email,
        isDefault,
        isScaleTierAuthorizedPurchaser,
        isScimManaged,
        isServiceAccount,
        name,
        projects,
        role,
        technicalLevel,
        user,
        mutableMapOf(),
    )

    /**
     * The identifier, which can be referenced in API endpoints The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * The Unix timestamp (in seconds) of when the user was added. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun addedAt(): java.util.Optional<Long> = addedAt.getOptional("added_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun addedAtOrThrow(): Long = addedAt.getRequired("added_at")

    /**
     * The object type, which is always `organization.user` The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("organization.user")) ->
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
     * The Unix timestamp (in seconds) of the user's last API key usage. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun apiKeyLastUsedAt(): java.util.Optional<Long> =
        apiKeyLastUsedAt.getOptional("api_key_last_used_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun apiKeyLastUsedAtOrThrow(): Long = apiKeyLastUsedAt.getRequired("api_key_last_used_at")

    /**
     * The Unix timestamp (in seconds) of when the user was created. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun created(): java.util.Optional<Long> = created.getOptional("created")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdOrThrow(): Long = created.getRequired("created")

    /**
     * The developer persona metadata for the user. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun developerPersona(): java.util.Optional<String> =
        developerPersona.getOptional("developer_persona")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun developerPersonaOrThrow(): String = developerPersona.getRequired("developer_persona")

    /**
     * The email address of the user Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun email(): java.util.Optional<String> = email.getOptional("email")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun emailOrThrow(): String = email.getRequired("email")

    /**
     * Whether this is the organization's default user. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun isDefault(): java.util.Optional<Boolean> = isDefault.getOptional("is_default")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun isDefaultOrThrow(): Boolean = isDefault.getRequired("is_default")

    /**
     * Whether the user is an authorized purchaser for Scale Tier. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun isScaleTierAuthorizedPurchaser(): java.util.Optional<Boolean> =
        isScaleTierAuthorizedPurchaser.getOptional("is_scale_tier_authorized_purchaser")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun isScaleTierAuthorizedPurchaserOrThrow(): Boolean =
        isScaleTierAuthorizedPurchaser.getRequired("is_scale_tier_authorized_purchaser")

    /**
     * Whether the user is managed through SCIM. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun isScimManaged(): java.util.Optional<Boolean> = isScimManaged.getOptional("is_scim_managed")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun isScimManagedOrThrow(): Boolean = isScimManaged.getRequired("is_scim_managed")

    /**
     * Whether the user is a service account. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun isServiceAccount(): java.util.Optional<Boolean> =
        isServiceAccount.getOptional("is_service_account")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun isServiceAccountOrThrow(): Boolean = isServiceAccount.getRequired("is_service_account")

    /**
     * The name of the user Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun name(): java.util.Optional<String> = name.getOptional("name")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun nameOrThrow(): String = name.getRequired("name")

    /**
     * Projects associated with the user, if included. Returns empty if the JSON property is missing
     * or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun projects(): java.util.Optional<Projects> = projects.getOptional("projects")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun projectsOrThrow(): Projects = projects.getRequired("projects")

    /**
     * `owner` or `reader` Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun role(): java.util.Optional<String> = role.getOptional("role")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun roleOrThrow(): String = role.getRequired("role")

    /**
     * The technical level metadata for the user. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun technicalLevel(): java.util.Optional<String> = technicalLevel.getOptional("technical_level")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun technicalLevelOrThrow(): String = technicalLevel.getRequired("technical_level")

    /**
     * Nested user details. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun user(): java.util.Optional<User> = user.getOptional("user")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun userOrThrow(): User = user.getRequired("user")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [addedAt].
     *
     * Unlike [addedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("added_at") @ExcludeMissing fun _addedAt(): JsonField<Long> = addedAt

    /**
     * Returns the raw JSON value of [apiKeyLastUsedAt].
     *
     * Unlike [apiKeyLastUsedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("api_key_last_used_at")
    @ExcludeMissing
    fun _apiKeyLastUsedAt(): JsonField<Long> = apiKeyLastUsedAt

    /**
     * Returns the raw JSON value of [created].
     *
     * Unlike [created], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created") @ExcludeMissing fun _created(): JsonField<Long> = created

    /**
     * Returns the raw JSON value of [developerPersona].
     *
     * Unlike [developerPersona], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("developer_persona")
    @ExcludeMissing
    fun _developerPersona(): JsonField<String> = developerPersona

    /**
     * Returns the raw JSON value of [email].
     *
     * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

    /**
     * Returns the raw JSON value of [isDefault].
     *
     * Unlike [isDefault], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_default") @ExcludeMissing fun _isDefault(): JsonField<Boolean> = isDefault

    /**
     * Returns the raw JSON value of [isScaleTierAuthorizedPurchaser].
     *
     * Unlike [isScaleTierAuthorizedPurchaser], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("is_scale_tier_authorized_purchaser")
    @ExcludeMissing
    fun _isScaleTierAuthorizedPurchaser(): JsonField<Boolean> = isScaleTierAuthorizedPurchaser

    /**
     * Returns the raw JSON value of [isScimManaged].
     *
     * Unlike [isScimManaged], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_scim_managed")
    @ExcludeMissing
    fun _isScimManaged(): JsonField<Boolean> = isScimManaged

    /**
     * Returns the raw JSON value of [isServiceAccount].
     *
     * Unlike [isServiceAccount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("is_service_account")
    @ExcludeMissing
    fun _isServiceAccount(): JsonField<Boolean> = isServiceAccount

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [projects].
     *
     * Unlike [projects], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("projects") @ExcludeMissing fun _projects(): JsonField<Projects> = projects

    /**
     * Returns the raw JSON value of [role].
     *
     * Unlike [role], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<String> = role

    /**
     * Returns the raw JSON value of [technicalLevel].
     *
     * Unlike [technicalLevel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("technical_level")
    @ExcludeMissing
    fun _technicalLevel(): JsonField<String> = technicalLevel

    /**
     * Returns the raw JSON value of [user].
     *
     * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user") @ExcludeMissing fun _user(): JsonField<User> = user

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
            "added_at" to this.addedAt,
            "object" to this.object_,
            "api_key_last_used_at" to this.apiKeyLastUsedAt,
            "created" to this.created,
            "developer_persona" to this.developerPersona,
            "email" to this.email,
            "is_default" to this.isDefault,
            "is_scale_tier_authorized_purchaser" to this.isScaleTierAuthorizedPurchaser,
            "is_scim_managed" to this.isScimManaged,
            "is_service_account" to this.isServiceAccount,
            "name" to this.name,
            "projects" to this.projects,
            "role" to this.role,
            "technical_level" to this.technicalLevel,
            "user" to this.user,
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
         * Returns a mutable builder for constructing an instance of [OrganizationUser].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .addedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OrganizationUser]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var addedAt: JsonField<Long>? = null
        private var object_: JsonValue = JsonValue.from("organization.user")
        private var apiKeyLastUsedAt: JsonField<Long> = JsonMissing.of()
        private var created: JsonField<Long> = JsonMissing.of()
        private var developerPersona: JsonField<String> = JsonMissing.of()
        private var email: JsonField<String> = JsonMissing.of()
        private var isDefault: JsonField<Boolean> = JsonMissing.of()
        private var isScaleTierAuthorizedPurchaser: JsonField<Boolean> = JsonMissing.of()
        private var isScimManaged: JsonField<Boolean> = JsonMissing.of()
        private var isServiceAccount: JsonField<Boolean> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var projects: JsonField<Projects> = JsonMissing.of()
        private var role: JsonField<String> = JsonMissing.of()
        private var technicalLevel: JsonField<String> = JsonMissing.of()
        private var user: JsonField<User> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(organizationUser: OrganizationUser) = apply {
            id = organizationUser.id
            addedAt = organizationUser.addedAt
            object_ = organizationUser.object_
            apiKeyLastUsedAt = organizationUser.apiKeyLastUsedAt
            created = organizationUser.created
            developerPersona = organizationUser.developerPersona
            email = organizationUser.email
            isDefault = organizationUser.isDefault
            isScaleTierAuthorizedPurchaser = organizationUser.isScaleTierAuthorizedPurchaser
            isScimManaged = organizationUser.isScimManaged
            isServiceAccount = organizationUser.isServiceAccount
            name = organizationUser.name
            projects = organizationUser.projects
            role = organizationUser.role
            technicalLevel = organizationUser.technicalLevel
            user = organizationUser.user
            additionalProperties = organizationUser.additionalProperties.toMutableMap()
        }

        /** The identifier, which can be referenced in API endpoints */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The Unix timestamp (in seconds) of when the user was added. */
        fun addedAt(addedAt: Long) = addedAt(JsonField.of(addedAt))

        /**
         * Sets [Builder.addedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addedAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun addedAt(addedAt: JsonField<Long>) = apply { this.addedAt = addedAt }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("organization.user")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        /** The Unix timestamp (in seconds) of the user's last API key usage. */
        fun apiKeyLastUsedAt(apiKeyLastUsedAt: Long?) =
            apiKeyLastUsedAt(JsonField.ofNullable(apiKeyLastUsedAt))

        /**
         * Alias for [Builder.apiKeyLastUsedAt].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun apiKeyLastUsedAt(apiKeyLastUsedAt: Long) = apiKeyLastUsedAt(apiKeyLastUsedAt as Long?)

        /** Alias for calling [Builder.apiKeyLastUsedAt] with `apiKeyLastUsedAt.orElse(null)`. */
        fun apiKeyLastUsedAt(apiKeyLastUsedAt: Optional<Long>) =
            apiKeyLastUsedAt(apiKeyLastUsedAt.getOrNull())

        /**
         * Sets [Builder.apiKeyLastUsedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.apiKeyLastUsedAt] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun apiKeyLastUsedAt(apiKeyLastUsedAt: JsonField<Long>) = apply {
            this.apiKeyLastUsedAt = apiKeyLastUsedAt
        }

        /** The Unix timestamp (in seconds) of when the user was created. */
        fun created(created: Long) = created(JsonField.of(created))

        /**
         * Sets [Builder.created] to an arbitrary JSON value.
         *
         * You should usually call [Builder.created] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun created(created: JsonField<Long>) = apply { this.created = created }

        /** The developer persona metadata for the user. */
        fun developerPersona(developerPersona: String?) =
            developerPersona(JsonField.ofNullable(developerPersona))

        /** Alias for calling [Builder.developerPersona] with `developerPersona.orElse(null)`. */
        fun developerPersona(developerPersona: Optional<String>) =
            developerPersona(developerPersona.getOrNull())

        /**
         * Sets [Builder.developerPersona] to an arbitrary JSON value.
         *
         * You should usually call [Builder.developerPersona] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun developerPersona(developerPersona: JsonField<String>) = apply {
            this.developerPersona = developerPersona
        }

        /** The email address of the user */
        fun email(email: String?) = email(JsonField.ofNullable(email))

        /** Alias for calling [Builder.email] with `email.orElse(null)`. */
        fun email(email: Optional<String>) = email(email.getOrNull())

        /**
         * Sets [Builder.email] to an arbitrary JSON value.
         *
         * You should usually call [Builder.email] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun email(email: JsonField<String>) = apply { this.email = email }

        /** Whether this is the organization's default user. */
        fun isDefault(isDefault: Boolean) = isDefault(JsonField.of(isDefault))

        /**
         * Sets [Builder.isDefault] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isDefault] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isDefault(isDefault: JsonField<Boolean>) = apply { this.isDefault = isDefault }

        /** Whether the user is an authorized purchaser for Scale Tier. */
        fun isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser: Boolean?) =
            isScaleTierAuthorizedPurchaser(JsonField.ofNullable(isScaleTierAuthorizedPurchaser))

        /**
         * Alias for [Builder.isScaleTierAuthorizedPurchaser].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser: Boolean) =
            isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser as Boolean?)

        /**
         * Alias for calling [Builder.isScaleTierAuthorizedPurchaser] with
         * `isScaleTierAuthorizedPurchaser.orElse(null)`.
         */
        fun isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser: Optional<Boolean>) =
            isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser.getOrNull())

        /**
         * Sets [Builder.isScaleTierAuthorizedPurchaser] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isScaleTierAuthorizedPurchaser] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun isScaleTierAuthorizedPurchaser(isScaleTierAuthorizedPurchaser: JsonField<Boolean>) =
            apply {
                this.isScaleTierAuthorizedPurchaser = isScaleTierAuthorizedPurchaser
            }

        /** Whether the user is managed through SCIM. */
        fun isScimManaged(isScimManaged: Boolean) = isScimManaged(JsonField.of(isScimManaged))

        /**
         * Sets [Builder.isScimManaged] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isScimManaged] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isScimManaged(isScimManaged: JsonField<Boolean>) = apply {
            this.isScimManaged = isScimManaged
        }

        /** Whether the user is a service account. */
        fun isServiceAccount(isServiceAccount: Boolean) =
            isServiceAccount(JsonField.of(isServiceAccount))

        /**
         * Sets [Builder.isServiceAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isServiceAccount] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isServiceAccount(isServiceAccount: JsonField<Boolean>) = apply {
            this.isServiceAccount = isServiceAccount
        }

        /** The name of the user */
        fun name(name: String?) = name(JsonField.ofNullable(name))

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Projects associated with the user, if included. */
        fun projects(projects: Projects?) = projects(JsonField.ofNullable(projects))

        /** Alias for calling [Builder.projects] with `projects.orElse(null)`. */
        fun projects(projects: Optional<Projects>) = projects(projects.getOrNull())

        /**
         * Sets [Builder.projects] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projects] with a well-typed [Projects] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projects(projects: JsonField<Projects>) = apply { this.projects = projects }

        /** `owner` or `reader` */
        fun role(role: String?) = role(JsonField.ofNullable(role))

        /** Alias for calling [Builder.role] with `role.orElse(null)`. */
        fun role(role: Optional<String>) = role(role.getOrNull())

        /**
         * Sets [Builder.role] to an arbitrary JSON value.
         *
         * You should usually call [Builder.role] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun role(role: JsonField<String>) = apply { this.role = role }

        /** The technical level metadata for the user. */
        fun technicalLevel(technicalLevel: String?) =
            technicalLevel(JsonField.ofNullable(technicalLevel))

        /** Alias for calling [Builder.technicalLevel] with `technicalLevel.orElse(null)`. */
        fun technicalLevel(technicalLevel: Optional<String>) =
            technicalLevel(technicalLevel.getOrNull())

        /**
         * Sets [Builder.technicalLevel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.technicalLevel] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun technicalLevel(technicalLevel: JsonField<String>) = apply {
            this.technicalLevel = technicalLevel
        }

        /** Nested user details. */
        fun user(user: User) = user(JsonField.of(user))

        /**
         * Sets [Builder.user] to an arbitrary JSON value.
         *
         * You should usually call [Builder.user] with a well-typed [User] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun user(user: JsonField<User>) = apply { this.user = user }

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
         * Returns an immutable instance of [OrganizationUser].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .addedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): OrganizationUser =
            OrganizationUser(
                checkRequired("id", id),
                checkRequired("addedAt", addedAt),
                object_,
                apiKeyLastUsedAt,
                created,
                developerPersona,
                email,
                isDefault,
                isScaleTierAuthorizedPurchaser,
                isScimManaged,
                isServiceAccount,
                name,
                projects,
                role,
                technicalLevel,
                user,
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
    fun validate(): OrganizationUser = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        addedAtOrThrow()
        object_OrThrow()
        apiKeyLastUsedAt()
        created()
        developerPersona()
        email()
        isDefault()
        isScaleTierAuthorizedPurchaser()
        isScimManaged()
        isServiceAccount()
        name()
        projects().ifPresent { it.validate() }
        role()
        technicalLevel()
        user().ifPresent { it.validate() }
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
            (if (addedAt.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("organization.user")) 1 else 0 } +
            (if (apiKeyLastUsedAt.asKnown().isPresent) 1 else 0) +
            (if (created.asKnown().isPresent) 1 else 0) +
            (if (developerPersona.asKnown().isPresent) 1 else 0) +
            (if (email.asKnown().isPresent) 1 else 0) +
            (if (isDefault.asKnown().isPresent) 1 else 0) +
            (if (isScaleTierAuthorizedPurchaser.asKnown().isPresent) 1 else 0) +
            (if (isScimManaged.asKnown().isPresent) 1 else 0) +
            (if (isServiceAccount.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (projects.asKnown().getOrNull()?.validity() ?: 0) +
            (if (role.asKnown().isPresent) 1 else 0) +
            (if (technicalLevel.asKnown().isPresent) 1 else 0) +
            (user.asKnown().getOrNull()?.validity() ?: 0)

    /** Projects associated with the user, if included. */
    class Projects
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val data: JsonField<List<Data>>,
        private val object_: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        ) : this(data.map { it.toImmutable() }, object_, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun data(): java.util.Optional<List<Data>> = data.getOptional("data")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun dataOrThrow(): List<Data> = data.getRequired("data")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun object_(): java.util.Optional<JsonValue> {
            val raw = object_
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("list")) ->
                    throw OpenAIInvalidDataException("`object` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

        /**
         * Returns the raw JSON value of [data].
         *
         * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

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
                "data" to this.data,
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
             * Returns a mutable builder for constructing an instance of [Projects].
             *
             * The following fields are required:
             * ```java
             * .data()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Projects]. */
        class Builder internal constructor() {

            private var data: JsonField<MutableList<Data>>? = null
            private var object_: JsonValue = JsonValue.from("list")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(projects: Projects) = apply {
                data = projects.data.map { it.toMutableList() }
                object_ = projects.object_
                additionalProperties = projects.additionalProperties.toMutableMap()
            }

            fun data(data: List<Data>) = data(JsonField.of(data))

            /**
             * Sets [Builder.data] to an arbitrary JSON value.
             *
             * You should usually call [Builder.data] with a well-typed `List<Data>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun data(data: JsonField<List<Data>>) = apply {
                this.data = data.map { it.toMutableList() }
            }

            /**
             * Adds a single [Data] to [Builder.data].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addData(data: Data) = apply {
                this.data =
                    (this.data ?: JsonField.of(mutableListOf())).also {
                        checkKnown("data", it).add(data)
                    }
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("list")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [Projects].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .data()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Projects =
                Projects(
                    checkRequired("data", data).map { it.toImmutable() },
                    object_,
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
        fun validate(): Projects = apply {
            if (validated) {
                return@apply
            }

            dataOrThrow().forEach { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                object_.let { if (it == JsonValue.from("list")) 1 else 0 }

        class Data
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val name: JsonField<String>,
            private val role: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("role") @ExcludeMissing role: JsonField<String> = JsonMissing.of(),
            ) : this(id, name, role, mutableMapOf())

            /**
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun id(): java.util.Optional<String> = id.getOptional("id")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun idOrThrow(): String = id.getRequired("id")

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
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun role(): java.util.Optional<String> = role.getOptional("role")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun roleOrThrow(): String = role.getRequired("role")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [role].
             *
             * Unlike [role], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<String> = role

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
                    "id" to this.id,
                    "name" to this.name,
                    "role" to this.role,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Data]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Data]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var role: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(data: Data) = apply {
                    id = data.id
                    name = data.name
                    role = data.role
                    additionalProperties = data.additionalProperties.toMutableMap()
                }

                fun id(id: String?) = id(JsonField.ofNullable(id))

                /** Alias for calling [Builder.id] with `id.orElse(null)`. */
                fun id(id: Optional<String>) = id(id.getOrNull())

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun name(name: String?) = name(JsonField.ofNullable(name))

                /** Alias for calling [Builder.name] with `name.orElse(null)`. */
                fun name(name: Optional<String>) = name(name.getOrNull())

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun role(role: String?) = role(JsonField.ofNullable(role))

                /** Alias for calling [Builder.role] with `role.orElse(null)`. */
                fun role(role: Optional<String>) = role(role.getOrNull())

                /**
                 * Sets [Builder.role] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.role] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun role(role: JsonField<String>) = apply { this.role = role }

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
                 * Returns an immutable instance of [Data].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Data = Data(id, name, role, additionalProperties.toMutableMap())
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
            fun validate(): Data = apply {
                if (validated) {
                    return@apply
                }

                id()
                name()
                role()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (role.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Data &&
                    id == other.id &&
                    name == other.name &&
                    role == other.role &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(id, name, role, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Data{id=$id, name=$name, role=$role, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Projects &&
                data == other.data &&
                object_ == other.object_ &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(data, object_, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Projects{data=$data, object_=$object_, additionalProperties=$additionalProperties}"
    }

    /** Nested user details. */
    class User
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val object_: JsonValue,
        private val banned: JsonField<Boolean>,
        private val bannedAt: JsonField<Long>,
        private val email: JsonField<String>,
        private val enabled: JsonField<Boolean>,
        private val name: JsonField<String>,
        private val picture: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
            @JsonProperty("banned") @ExcludeMissing banned: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("banned_at") @ExcludeMissing bannedAt: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("picture") @ExcludeMissing picture: JsonField<String> = JsonMissing.of(),
        ) : this(id, object_, banned, bannedAt, email, enabled, name, picture, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun id(): java.util.Optional<String> = id.getOptional("id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun idOrThrow(): String = id.getRequired("id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun object_(): java.util.Optional<JsonValue> {
            val raw = object_
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("user")) ->
                    throw OpenAIInvalidDataException("`object` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun banned(): java.util.Optional<Boolean> = banned.getOptional("banned")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun bannedOrThrow(): Boolean = banned.getRequired("banned")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun bannedAt(): java.util.Optional<Long> = bannedAt.getOptional("banned_at")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun bannedAtOrThrow(): Long = bannedAt.getRequired("banned_at")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun email(): java.util.Optional<String> = email.getOptional("email")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun emailOrThrow(): String = email.getRequired("email")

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
        fun name(): java.util.Optional<String> = name.getOptional("name")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun nameOrThrow(): String = name.getRequired("name")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun picture(): java.util.Optional<String> = picture.getOptional("picture")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun pictureOrThrow(): String = picture.getRequired("picture")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [banned].
         *
         * Unlike [banned], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("banned") @ExcludeMissing fun _banned(): JsonField<Boolean> = banned

        /**
         * Returns the raw JSON value of [bannedAt].
         *
         * Unlike [bannedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("banned_at") @ExcludeMissing fun _bannedAt(): JsonField<Long> = bannedAt

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [picture].
         *
         * Unlike [picture], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("picture") @ExcludeMissing fun _picture(): JsonField<String> = picture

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
                "object" to this.object_,
                "banned" to this.banned,
                "banned_at" to this.bannedAt,
                "email" to this.email,
                "enabled" to this.enabled,
                "name" to this.name,
                "picture" to this.picture,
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
             * Returns a mutable builder for constructing an instance of [User].
             *
             * The following fields are required:
             * ```java
             * .id()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [User]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var object_: JsonValue = JsonValue.from("user")
            private var banned: JsonField<Boolean> = JsonMissing.of()
            private var bannedAt: JsonField<Long> = JsonMissing.of()
            private var email: JsonField<String> = JsonMissing.of()
            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var picture: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(user: User) = apply {
                id = user.id
                object_ = user.object_
                banned = user.banned
                bannedAt = user.bannedAt
                email = user.email
                enabled = user.enabled
                name = user.name
                picture = user.picture
                additionalProperties = user.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("user")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun object_(object_: JsonValue) = apply { this.object_ = object_ }

            fun banned(banned: Boolean?) = banned(JsonField.ofNullable(banned))

            /**
             * Alias for [Builder.banned].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun banned(banned: Boolean) = banned(banned as Boolean?)

            /** Alias for calling [Builder.banned] with `banned.orElse(null)`. */
            fun banned(banned: Optional<Boolean>) = banned(banned.getOrNull())

            /**
             * Sets [Builder.banned] to an arbitrary JSON value.
             *
             * You should usually call [Builder.banned] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun banned(banned: JsonField<Boolean>) = apply { this.banned = banned }

            fun bannedAt(bannedAt: Long?) = bannedAt(JsonField.ofNullable(bannedAt))

            /**
             * Alias for [Builder.bannedAt].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun bannedAt(bannedAt: Long) = bannedAt(bannedAt as Long?)

            /** Alias for calling [Builder.bannedAt] with `bannedAt.orElse(null)`. */
            fun bannedAt(bannedAt: Optional<Long>) = bannedAt(bannedAt.getOrNull())

            /**
             * Sets [Builder.bannedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bannedAt] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bannedAt(bannedAt: JsonField<Long>) = apply { this.bannedAt = bannedAt }

            fun email(email: String?) = email(JsonField.ofNullable(email))

            /** Alias for calling [Builder.email] with `email.orElse(null)`. */
            fun email(email: Optional<String>) = email(email.getOrNull())

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun email(email: JsonField<String>) = apply { this.email = email }

            fun enabled(enabled: Boolean?) = enabled(JsonField.ofNullable(enabled))

            /**
             * Alias for [Builder.enabled].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun enabled(enabled: Boolean) = enabled(enabled as Boolean?)

            /** Alias for calling [Builder.enabled] with `enabled.orElse(null)`. */
            fun enabled(enabled: Optional<Boolean>) = enabled(enabled.getOrNull())

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun picture(picture: String?) = picture(JsonField.ofNullable(picture))

            /** Alias for calling [Builder.picture] with `picture.orElse(null)`. */
            fun picture(picture: Optional<String>) = picture(picture.getOrNull())

            /**
             * Sets [Builder.picture] to an arbitrary JSON value.
             *
             * You should usually call [Builder.picture] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun picture(picture: JsonField<String>) = apply { this.picture = picture }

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
             * Returns an immutable instance of [User].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): User =
                User(
                    checkRequired("id", id),
                    object_,
                    banned,
                    bannedAt,
                    email,
                    enabled,
                    name,
                    picture,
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
        fun validate(): User = apply {
            if (validated) {
                return@apply
            }

            idOrThrow()
            object_OrThrow()
            banned()
            bannedAt()
            email()
            enabled()
            name()
            picture()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                object_.let { if (it == JsonValue.from("user")) 1 else 0 } +
                (if (banned.asKnown().isPresent) 1 else 0) +
                (if (bannedAt.asKnown().isPresent) 1 else 0) +
                (if (email.asKnown().isPresent) 1 else 0) +
                (if (enabled.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (picture.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is User &&
                id == other.id &&
                object_ == other.object_ &&
                banned == other.banned &&
                bannedAt == other.bannedAt &&
                email == other.email &&
                enabled == other.enabled &&
                name == other.name &&
                picture == other.picture &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                object_,
                banned,
                bannedAt,
                email,
                enabled,
                name,
                picture,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "User{id=$id, object_=$object_, banned=$banned, bannedAt=$bannedAt, email=$email, enabled=$enabled, name=$name, picture=$picture, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OrganizationUser &&
            id == other.id &&
            addedAt == other.addedAt &&
            object_ == other.object_ &&
            apiKeyLastUsedAt == other.apiKeyLastUsedAt &&
            created == other.created &&
            developerPersona == other.developerPersona &&
            email == other.email &&
            isDefault == other.isDefault &&
            isScaleTierAuthorizedPurchaser == other.isScaleTierAuthorizedPurchaser &&
            isScimManaged == other.isScimManaged &&
            isServiceAccount == other.isServiceAccount &&
            name == other.name &&
            projects == other.projects &&
            role == other.role &&
            technicalLevel == other.technicalLevel &&
            user == other.user &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            addedAt,
            object_,
            apiKeyLastUsedAt,
            created,
            developerPersona,
            email,
            isDefault,
            isScaleTierAuthorizedPurchaser,
            isScimManaged,
            isServiceAccount,
            name,
            projects,
            role,
            technicalLevel,
            user,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "OrganizationUser{id=$id, addedAt=$addedAt, object_=$object_, apiKeyLastUsedAt=$apiKeyLastUsedAt, created=$created, developerPersona=$developerPersona, email=$email, isDefault=$isDefault, isScaleTierAuthorizedPurchaser=$isScaleTierAuthorizedPurchaser, isScimManaged=$isScimManaged, isServiceAccount=$isServiceAccount, name=$name, projects=$projects, role=$role, technicalLevel=$technicalLevel, user=$user, additionalProperties=$additionalProperties}"
}
