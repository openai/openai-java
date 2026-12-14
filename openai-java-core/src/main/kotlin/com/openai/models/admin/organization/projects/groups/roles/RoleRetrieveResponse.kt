// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.groups.roles

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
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

/** Detailed information about a role assignment entry returned when listing assignments. */
class RoleRetrieveResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val assignmentSources: JsonField<List<AssignmentSource>>,
    private val createdAt: JsonField<Long>,
    private val createdBy: JsonField<String>,
    private val createdByUserObj: JsonField<CreatedByUserObj>,
    private val description: JsonField<String>,
    private val metadata: JsonField<Metadata>,
    private val name: JsonField<String>,
    private val permissions: JsonField<List<String>>,
    private val predefinedRole: JsonField<Boolean>,
    private val resourceType: JsonField<String>,
    private val updatedAt: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("assignment_sources")
        @ExcludeMissing
        assignmentSources: JsonField<List<AssignmentSource>> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("created_by") @ExcludeMissing createdBy: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_by_user_obj")
        @ExcludeMissing
        createdByUserObj: JsonField<CreatedByUserObj> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("permissions")
        @ExcludeMissing
        permissions: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("predefined_role")
        @ExcludeMissing
        predefinedRole: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("resource_type")
        @ExcludeMissing
        resourceType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<Long> = JsonMissing.of(),
    ) : this(
        id,
        assignmentSources.map { it.toImmutable() },
        createdAt,
        createdBy,
        createdByUserObj,
        description,
        metadata,
        name,
        permissions.map { it.toImmutable() },
        predefinedRole,
        resourceType,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * Identifier for the role. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * Principals from which the role assignment is inherited, when available. The schema requires
     * this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun assignmentSources(): java.util.Optional<List<AssignmentSource>> =
        assignmentSources.getOptional("assignment_sources")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun assignmentSourcesOrThrow(): List<AssignmentSource> =
        assignmentSources.getRequired("assignment_sources")

    /**
     * When the role was created. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * Identifier of the actor who created the role. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdBy(): java.util.Optional<String> = createdBy.getOptional("created_by")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdByOrThrow(): String = createdBy.getRequired("created_by")

    /**
     * User details for the actor that created the role, when available. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdByUserObj(): java.util.Optional<CreatedByUserObj> =
        createdByUserObj.getOptional("created_by_user_obj")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdByUserObjOrThrow(): CreatedByUserObj =
        createdByUserObj.getRequired("created_by_user_obj")

    /**
     * Description of the role. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun description(): java.util.Optional<String> = description.getOptional("description")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun descriptionOrThrow(): String = description.getRequired("description")

    /**
     * Arbitrary metadata stored on the role. The schema requires this property. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun metadata(): java.util.Optional<Metadata> = metadata.getOptional("metadata")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun metadataOrThrow(): Metadata = metadata.getRequired("metadata")

    /**
     * Name of the role. The schema requires this property. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun name(): java.util.Optional<String> = name.getOptional("name")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun nameOrThrow(): String = name.getRequired("name")

    /**
     * Permissions associated with the role. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun permissions(): java.util.Optional<List<String>> = permissions.getOptional("permissions")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun permissionsOrThrow(): List<String> = permissions.getRequired("permissions")

    /**
     * Whether the role is predefined by OpenAI. The schema requires this property. Returns empty if
     * the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun predefinedRole(): java.util.Optional<Boolean> =
        predefinedRole.getOptional("predefined_role")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun predefinedRoleOrThrow(): Boolean = predefinedRole.getRequired("predefined_role")

    /**
     * Resource type the role applies to. The schema requires this property. Returns empty if the
     * JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun resourceType(): java.util.Optional<String> = resourceType.getOptional("resource_type")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun resourceTypeOrThrow(): String = resourceType.getRequired("resource_type")

    /**
     * When the role was last updated. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun updatedAt(): java.util.Optional<Long> = updatedAt.getOptional("updated_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun updatedAtOrThrow(): Long = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [assignmentSources].
     *
     * Unlike [assignmentSources], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("assignment_sources")
    @ExcludeMissing
    fun _assignmentSources(): JsonField<List<AssignmentSource>> = assignmentSources

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by") @ExcludeMissing fun _createdBy(): JsonField<String> = createdBy

    /**
     * Returns the raw JSON value of [createdByUserObj].
     *
     * Unlike [createdByUserObj], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("created_by_user_obj")
    @ExcludeMissing
    fun _createdByUserObj(): JsonField<CreatedByUserObj> = createdByUserObj

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [permissions].
     *
     * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("permissions")
    @ExcludeMissing
    fun _permissions(): JsonField<List<String>> = permissions

    /**
     * Returns the raw JSON value of [predefinedRole].
     *
     * Unlike [predefinedRole], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("predefined_role")
    @ExcludeMissing
    fun _predefinedRole(): JsonField<Boolean> = predefinedRole

    /**
     * Returns the raw JSON value of [resourceType].
     *
     * Unlike [resourceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_type")
    @ExcludeMissing
    fun _resourceType(): JsonField<String> = resourceType

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<Long> = updatedAt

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
            "assignment_sources" to this.assignmentSources,
            "created_at" to this.createdAt,
            "created_by" to this.createdBy,
            "created_by_user_obj" to this.createdByUserObj,
            "description" to this.description,
            "metadata" to this.metadata,
            "name" to this.name,
            "permissions" to this.permissions,
            "predefined_role" to this.predefinedRole,
            "resource_type" to this.resourceType,
            "updated_at" to this.updatedAt,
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
         * Returns a mutable builder for constructing an instance of [RoleRetrieveResponse].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .name()
         * .permissions()
         * .predefinedRole()
         * .resourceType()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RoleRetrieveResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var assignmentSources: JsonField<MutableList<AssignmentSource>>? = null
        private var createdAt: JsonField<Long>? = JsonNull.of()
        private var createdBy: JsonField<String>? = JsonNull.of()
        private var createdByUserObj: JsonField<CreatedByUserObj>? = JsonNull.of()
        private var description: JsonField<String>? = JsonNull.of()
        private var metadata: JsonField<Metadata>? = JsonNull.of()
        private var name: JsonField<String>? = null
        private var permissions: JsonField<MutableList<String>>? = null
        private var predefinedRole: JsonField<Boolean>? = null
        private var resourceType: JsonField<String>? = null
        private var updatedAt: JsonField<Long>? = JsonNull.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(roleRetrieveResponse: RoleRetrieveResponse) = apply {
            id = roleRetrieveResponse.id
            assignmentSources = roleRetrieveResponse.assignmentSources.map { it.toMutableList() }
            createdAt = roleRetrieveResponse.createdAt
            createdBy = roleRetrieveResponse.createdBy
            createdByUserObj = roleRetrieveResponse.createdByUserObj
            description = roleRetrieveResponse.description
            metadata = roleRetrieveResponse.metadata
            name = roleRetrieveResponse.name
            permissions = roleRetrieveResponse.permissions.map { it.toMutableList() }
            predefinedRole = roleRetrieveResponse.predefinedRole
            resourceType = roleRetrieveResponse.resourceType
            updatedAt = roleRetrieveResponse.updatedAt
            additionalProperties = roleRetrieveResponse.additionalProperties.toMutableMap()
        }

        /** Identifier for the role. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Principals from which the role assignment is inherited, when available. */
        fun assignmentSources(assignmentSources: List<AssignmentSource>?) =
            assignmentSources(JsonField.ofNullable(assignmentSources))

        /** Alias for calling [Builder.assignmentSources] with `assignmentSources.orElse(null)`. */
        fun assignmentSources(assignmentSources: Optional<List<AssignmentSource>>) =
            assignmentSources(assignmentSources.getOrNull())

        /**
         * Sets [Builder.assignmentSources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assignmentSources] with a well-typed
         * `List<AssignmentSource>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun assignmentSources(assignmentSources: JsonField<List<AssignmentSource>>) = apply {
            this.assignmentSources = assignmentSources.map { it.toMutableList() }
        }

        /**
         * Adds a single [AssignmentSource] to [assignmentSources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAssignmentSource(assignmentSource: AssignmentSource) = apply {
            assignmentSources =
                (assignmentSources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("assignmentSources", it).add(assignmentSource)
                }
        }

        /** When the role was created. */
        fun createdAt(createdAt: Long?) = createdAt(JsonField.ofNullable(createdAt))

        /**
         * Alias for [Builder.createdAt].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun createdAt(createdAt: Long) = createdAt(createdAt as Long?)

        /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
        fun createdAt(createdAt: Optional<Long>) = createdAt(createdAt.getOrNull())

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        /** Identifier of the actor who created the role. */
        fun createdBy(createdBy: String?) = createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<String>) = createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdBy(createdBy: JsonField<String>) = apply { this.createdBy = createdBy }

        /** User details for the actor that created the role, when available. */
        fun createdByUserObj(createdByUserObj: CreatedByUserObj?) =
            createdByUserObj(JsonField.ofNullable(createdByUserObj))

        /** Alias for calling [Builder.createdByUserObj] with `createdByUserObj.orElse(null)`. */
        fun createdByUserObj(createdByUserObj: Optional<CreatedByUserObj>) =
            createdByUserObj(createdByUserObj.getOrNull())

        /**
         * Sets [Builder.createdByUserObj] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdByUserObj] with a well-typed [CreatedByUserObj]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun createdByUserObj(createdByUserObj: JsonField<CreatedByUserObj>) = apply {
            this.createdByUserObj = createdByUserObj
        }

        /** Description of the role. */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** Arbitrary metadata stored on the role. */
        fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /** Name of the role. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Permissions associated with the role. */
        fun permissions(permissions: List<String>) = permissions(JsonField.of(permissions))

        /**
         * Sets [Builder.permissions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissions] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun permissions(permissions: JsonField<List<String>>) = apply {
            this.permissions = permissions.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [permissions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPermission(permission: String) = apply {
            permissions =
                (permissions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("permissions", it).add(permission)
                }
        }

        /** Whether the role is predefined by OpenAI. */
        fun predefinedRole(predefinedRole: Boolean) = predefinedRole(JsonField.of(predefinedRole))

        /**
         * Sets [Builder.predefinedRole] to an arbitrary JSON value.
         *
         * You should usually call [Builder.predefinedRole] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun predefinedRole(predefinedRole: JsonField<Boolean>) = apply {
            this.predefinedRole = predefinedRole
        }

        /** Resource type the role applies to. */
        fun resourceType(resourceType: String) = resourceType(JsonField.of(resourceType))

        /**
         * Sets [Builder.resourceType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resourceType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun resourceType(resourceType: JsonField<String>) = apply {
            this.resourceType = resourceType
        }

        /** When the role was last updated. */
        fun updatedAt(updatedAt: Long?) = updatedAt(JsonField.ofNullable(updatedAt))

        /**
         * Alias for [Builder.updatedAt].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun updatedAt(updatedAt: Long) = updatedAt(updatedAt as Long?)

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<Long>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun updatedAt(updatedAt: JsonField<Long>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [RoleRetrieveResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .name()
         * .permissions()
         * .predefinedRole()
         * .resourceType()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RoleRetrieveResponse =
            RoleRetrieveResponse(
                checkRequired("id", id),
                checkRequired("assignmentSources", assignmentSources ?: JsonNull.of()).map {
                    it.toImmutable()
                },
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("createdByUserObj", createdByUserObj),
                checkRequired("description", description),
                checkRequired("metadata", metadata),
                checkRequired("name", name),
                checkRequired("permissions", permissions).map { it.toImmutable() },
                checkRequired("predefinedRole", predefinedRole),
                checkRequired("resourceType", resourceType),
                checkRequired("updatedAt", updatedAt),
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
    fun validate(): RoleRetrieveResponse = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        assignmentSources().ifPresent { it.forEach { it.validate() } }
        createdAt()
        createdBy()
        createdByUserObj().ifPresent { it.validate() }
        description()
        metadata().ifPresent { it.validate() }
        nameOrThrow()
        permissionsOrThrow()
        predefinedRoleOrThrow()
        resourceTypeOrThrow()
        updatedAt()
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
            (assignmentSources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (createdBy.asKnown().isPresent) 1 else 0) +
            (createdByUserObj.asKnown().getOrNull()?.validity() ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (permissions.asKnown().getOrNull()?.size ?: 0) +
            (if (predefinedRole.asKnown().isPresent) 1 else 0) +
            (if (resourceType.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    class AssignmentSource
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val principalId: JsonField<String>,
        private val principalType: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("principal_id")
            @ExcludeMissing
            principalId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("principal_type")
            @ExcludeMissing
            principalType: JsonField<String> = JsonMissing.of(),
        ) : this(principalId, principalType, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun principalId(): java.util.Optional<String> = principalId.getOptional("principal_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun principalIdOrThrow(): String = principalId.getRequired("principal_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun principalType(): java.util.Optional<String> =
            principalType.getOptional("principal_type")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun principalTypeOrThrow(): String = principalType.getRequired("principal_type")

        /**
         * Returns the raw JSON value of [principalId].
         *
         * Unlike [principalId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("principal_id")
        @ExcludeMissing
        fun _principalId(): JsonField<String> = principalId

        /**
         * Returns the raw JSON value of [principalType].
         *
         * Unlike [principalType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("principal_type")
        @ExcludeMissing
        fun _principalType(): JsonField<String> = principalType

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
                "principal_id" to this.principalId,
                "principal_type" to this.principalType,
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
             * Returns a mutable builder for constructing an instance of [AssignmentSource].
             *
             * The following fields are required:
             * ```java
             * .principalId()
             * .principalType()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AssignmentSource]. */
        class Builder internal constructor() {

            private var principalId: JsonField<String>? = null
            private var principalType: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(assignmentSource: AssignmentSource) = apply {
                principalId = assignmentSource.principalId
                principalType = assignmentSource.principalType
                additionalProperties = assignmentSource.additionalProperties.toMutableMap()
            }

            fun principalId(principalId: String) = principalId(JsonField.of(principalId))

            /**
             * Sets [Builder.principalId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.principalId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun principalId(principalId: JsonField<String>) = apply {
                this.principalId = principalId
            }

            fun principalType(principalType: String) = principalType(JsonField.of(principalType))

            /**
             * Sets [Builder.principalType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.principalType] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun principalType(principalType: JsonField<String>) = apply {
                this.principalType = principalType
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
             * Returns an immutable instance of [AssignmentSource].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .principalId()
             * .principalType()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AssignmentSource =
                AssignmentSource(
                    checkRequired("principalId", principalId),
                    checkRequired("principalType", principalType),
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
        fun validate(): AssignmentSource = apply {
            if (validated) {
                return@apply
            }

            principalIdOrThrow()
            principalTypeOrThrow()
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
            (if (principalId.asKnown().isPresent) 1 else 0) +
                (if (principalType.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AssignmentSource &&
                principalId == other.principalId &&
                principalType == other.principalType &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(principalId, principalType, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AssignmentSource{principalId=$principalId, principalType=$principalType, additionalProperties=$additionalProperties}"
    }

    /** User details for the actor that created the role, when available. */
    class CreatedByUserObj
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> = collectAllProperties(additionalProperties)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [CreatedByUserObj]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CreatedByUserObj]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(createdByUserObj: CreatedByUserObj) = apply {
                additionalProperties = createdByUserObj.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [CreatedByUserObj].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CreatedByUserObj = CreatedByUserObj(additionalProperties.toImmutable())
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
        fun validate(): CreatedByUserObj = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CreatedByUserObj && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "CreatedByUserObj{additionalProperties=$additionalProperties}"
    }

    /** Arbitrary metadata stored on the role. */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> = collectAllProperties(additionalProperties)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RoleRetrieveResponse &&
            id == other.id &&
            assignmentSources == other.assignmentSources &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            createdByUserObj == other.createdByUserObj &&
            description == other.description &&
            metadata == other.metadata &&
            name == other.name &&
            permissions == other.permissions &&
            predefinedRole == other.predefinedRole &&
            resourceType == other.resourceType &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            assignmentSources,
            createdAt,
            createdBy,
            createdByUserObj,
            description,
            metadata,
            name,
            permissions,
            predefinedRole,
            resourceType,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RoleRetrieveResponse{id=$id, assignmentSources=$assignmentSources, createdAt=$createdAt, createdBy=$createdBy, createdByUserObj=$createdByUserObj, description=$description, metadata=$metadata, name=$name, permissions=$permissions, predefinedRole=$predefinedRole, resourceType=$resourceType, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
