// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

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

/** A reusable agent saved in your project or published by OpenAI. */
class Agent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<Long>,
    private val instructions: JsonField<String>,
    private val metadata: JsonField<Metadata>,
    private val model: JsonField<String>,
    private val multiAgent: JsonField<MultiAgentConfig>,
    private val name: JsonField<String>,
    private val object_: JsonValue,
    private val reasoning: JsonField<AgentReasoning>,
    private val serviceTier: JsonField<ServiceTier>,
    private val text: JsonField<AgentText>,
    private val tools: JsonField<List<PersistedAgentTool>>,
    private val updatedAt: JsonField<Long>,
    private val compaction: JsonField<Compaction>,
    private val defaultEnvironment: JsonField<DefaultEnvironment>,
    private val experimental: JsonField<Experimental>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
        @JsonProperty("multi_agent")
        @ExcludeMissing
        multiAgent: JsonField<MultiAgentConfig> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
        @JsonProperty("reasoning")
        @ExcludeMissing
        reasoning: JsonField<AgentReasoning> = JsonMissing.of(),
        @JsonProperty("service_tier")
        @ExcludeMissing
        serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
        @JsonProperty("text") @ExcludeMissing text: JsonField<AgentText> = JsonMissing.of(),
        @JsonProperty("tools")
        @ExcludeMissing
        tools: JsonField<List<PersistedAgentTool>> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("compaction")
        @ExcludeMissing
        compaction: JsonField<Compaction> = JsonMissing.of(),
        @JsonProperty("default_environment")
        @ExcludeMissing
        defaultEnvironment: JsonField<DefaultEnvironment> = JsonMissing.of(),
        @JsonProperty("experimental")
        @ExcludeMissing
        experimental: JsonField<Experimental> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        instructions,
        metadata,
        model,
        multiAgent,
        name,
        object_,
        reasoning,
        serviceTier,
        text,
        tools.map { it.toImmutable() },
        updatedAt,
        compaction,
        defaultEnvironment,
        experimental,
        mutableMapOf(),
    )

    /**
     * The ID of the reusable agent. The schema requires this property. Returns empty if the JSON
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
     * The Unix timestamp, in seconds, when the agent was created. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * Custom instructions appended to the agent's default base instructions. The schema requires
     * this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun instructions(): java.util.Optional<String> = instructions.getOptional("instructions")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun instructionsOrThrow(): String = instructions.getRequired("instructions")

    /**
     * Custom string key-value pairs attached to the agent. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun metadata(): java.util.Optional<Metadata> = metadata.getOptional("metadata")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun metadataOrThrow(): Metadata = metadata.getRequired("metadata")

    /**
     * The requested model name used for inference. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun model(): java.util.Optional<String> = model.getOptional("model")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun modelOrThrow(): String = model.getRequired("model")

    /**
     * The resolved configuration for creating and coordinating subagents. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun multiAgent(): java.util.Optional<MultiAgentConfig> = multiAgent.getOptional("multi_agent")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun multiAgentOrThrow(): MultiAgentConfig = multiAgent.getRequired("multi_agent")

    /**
     * A human-readable name for the agent, or null if it is unnamed. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun name(): java.util.Optional<String> = name.getOptional("name")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun nameOrThrow(): String = name.getRequired("name")

    /**
     * The object type. Always `agent`. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("agent")) ->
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
     * The resolved reasoning configuration, including the model default for an omitted effort. The
     * schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun reasoning(): java.util.Optional<AgentReasoning> = reasoning.getOptional("reasoning")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun reasoningOrThrow(): AgentReasoning = reasoning.getRequired("reasoning")

    /**
     * The resolved service-tier policy used for model requests. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun serviceTier(): java.util.Optional<ServiceTier> = serviceTier.getOptional("service_tier")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun serviceTierOrThrow(): ServiceTier = serviceTier.getRequired("service_tier")

    /**
     * The resolved configuration for text generated by the agent. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun text(): java.util.Optional<AgentText> = text.getOptional("text")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun textOrThrow(): AgentText = text.getRequired("text")

    /**
     * Tools available to the agent. The schema requires this property. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun tools(): java.util.Optional<List<PersistedAgentTool>> = tools.getOptional("tools")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun toolsOrThrow(): List<PersistedAgentTool> = tools.getRequired("tools")

    /**
     * The Unix timestamp, in seconds, when the agent was last updated. The schema requires this
     * property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun updatedAt(): java.util.Optional<Long> = updatedAt.getOptional("updated_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun updatedAtOrThrow(): Long = updatedAt.getRequired("updated_at")

    /**
     * The effective context compaction settings. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun compaction(): java.util.Optional<Compaction> = compaction.getOptional("compaction")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun compactionOrThrow(): Compaction = compaction.getRequired("compaction")

    /**
     * The agent's default environment, or null if no default is saved. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun defaultEnvironment(): java.util.Optional<DefaultEnvironment> =
        defaultEnvironment.getOptional("default_environment")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun defaultEnvironmentOrThrow(): DefaultEnvironment =
        defaultEnvironment.getRequired("default_environment")

    /**
     * The effective experimental settings for the agent. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun experimental(): java.util.Optional<Experimental> = experimental.getOptional("experimental")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun experimentalOrThrow(): Experimental = experimental.getRequired("experimental")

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
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

    /**
     * Returns the raw JSON value of [multiAgent].
     *
     * Unlike [multiAgent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("multi_agent")
    @ExcludeMissing
    fun _multiAgent(): JsonField<MultiAgentConfig> = multiAgent

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [reasoning].
     *
     * Unlike [reasoning], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reasoning")
    @ExcludeMissing
    fun _reasoning(): JsonField<AgentReasoning> = reasoning

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service_tier")
    @ExcludeMissing
    fun _serviceTier(): JsonField<ServiceTier> = serviceTier

    /**
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<AgentText> = text

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<PersistedAgentTool>> = tools

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<Long> = updatedAt

    /**
     * Returns the raw JSON value of [compaction].
     *
     * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("compaction")
    @ExcludeMissing
    fun _compaction(): JsonField<Compaction> = compaction

    /**
     * Returns the raw JSON value of [defaultEnvironment].
     *
     * Unlike [defaultEnvironment], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("default_environment")
    @ExcludeMissing
    fun _defaultEnvironment(): JsonField<DefaultEnvironment> = defaultEnvironment

    /**
     * Returns the raw JSON value of [experimental].
     *
     * Unlike [experimental], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("experimental")
    @ExcludeMissing
    fun _experimental(): JsonField<Experimental> = experimental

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
            "instructions" to this.instructions,
            "metadata" to this.metadata,
            "model" to this.model,
            "multi_agent" to this.multiAgent,
            "name" to this.name,
            "object" to this.object_,
            "reasoning" to this.reasoning,
            "service_tier" to this.serviceTier,
            "text" to this.text,
            "tools" to this.tools,
            "updated_at" to this.updatedAt,
            "compaction" to this.compaction,
            "default_environment" to this.defaultEnvironment,
            "experimental" to this.experimental,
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
         * Returns a mutable builder for constructing an instance of [Agent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .metadata()
         * .model()
         * .multiAgent()
         * .reasoning()
         * .serviceTier()
         * .text()
         * .tools()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Agent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<Long>? = null
        private var instructions: JsonField<String>? = JsonNull.of()
        private var metadata: JsonField<Metadata>? = null
        private var model: JsonField<String>? = null
        private var multiAgent: JsonField<MultiAgentConfig>? = null
        private var name: JsonField<String>? = JsonNull.of()
        private var object_: JsonValue = JsonValue.from("agent")
        private var reasoning: JsonField<AgentReasoning>? = null
        private var serviceTier: JsonField<ServiceTier>? = null
        private var text: JsonField<AgentText>? = null
        private var tools: JsonField<MutableList<PersistedAgentTool>>? = null
        private var updatedAt: JsonField<Long>? = null
        private var compaction: JsonField<Compaction> = JsonMissing.of()
        private var defaultEnvironment: JsonField<DefaultEnvironment> = JsonMissing.of()
        private var experimental: JsonField<Experimental> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(agent: Agent) = apply {
            id = agent.id
            createdAt = agent.createdAt
            instructions = agent.instructions
            metadata = agent.metadata
            model = agent.model
            multiAgent = agent.multiAgent
            name = agent.name
            object_ = agent.object_
            reasoning = agent.reasoning
            serviceTier = agent.serviceTier
            text = agent.text
            tools = agent.tools.map { it.toMutableList() }
            updatedAt = agent.updatedAt
            compaction = agent.compaction
            defaultEnvironment = agent.defaultEnvironment
            experimental = agent.experimental
            additionalProperties = agent.additionalProperties.toMutableMap()
        }

        /** The ID of the reusable agent. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The Unix timestamp, in seconds, when the agent was created. */
        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        /** Custom instructions appended to the agent's default base instructions. */
        fun instructions(instructions: String?) = instructions(JsonField.ofNullable(instructions))

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /** Custom string key-value pairs attached to the agent. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /** The requested model name used for inference. */
        fun model(model: String) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<String>) = apply { this.model = model }

        /** The resolved configuration for creating and coordinating subagents. */
        fun multiAgent(multiAgent: MultiAgentConfig) = multiAgent(JsonField.of(multiAgent))

        /**
         * Sets [Builder.multiAgent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiAgent] with a well-typed [MultiAgentConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun multiAgent(multiAgent: JsonField<MultiAgentConfig>) = apply {
            this.multiAgent = multiAgent
        }

        /** A human-readable name for the agent, or null if it is unnamed. */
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

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        /**
         * The resolved reasoning configuration, including the model default for an omitted effort.
         */
        fun reasoning(reasoning: AgentReasoning) = reasoning(JsonField.of(reasoning))

        /**
         * Sets [Builder.reasoning] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasoning] with a well-typed [AgentReasoning] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reasoning(reasoning: JsonField<AgentReasoning>) = apply { this.reasoning = reasoning }

        /** The resolved service-tier policy used for model requests. */
        fun serviceTier(serviceTier: ServiceTier) = serviceTier(JsonField.of(serviceTier))

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed [ServiceTier] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun serviceTier(serviceTier: JsonField<ServiceTier>) = apply {
            this.serviceTier = serviceTier
        }

        /** The resolved configuration for text generated by the agent. */
        fun text(text: AgentText) = text(JsonField.of(text))

        /**
         * Sets [Builder.text] to an arbitrary JSON value.
         *
         * You should usually call [Builder.text] with a well-typed [AgentText] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun text(text: JsonField<AgentText>) = apply { this.text = text }

        /** Tools available to the agent. */
        fun tools(tools: List<PersistedAgentTool>) = tools(JsonField.of(tools))

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<PersistedAgentTool>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun tools(tools: JsonField<List<PersistedAgentTool>>) = apply {
            this.tools = tools.map { it.toMutableList() }
        }

        /**
         * Adds a single [PersistedAgentTool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: PersistedAgentTool) = apply {
            tools =
                (tools ?: JsonField.of(mutableListOf())).also { checkKnown("tools", it).add(tool) }
        }

        /** Alias for calling [addTool] with `PersistedAgentTool.ofFunction(function)`. */
        fun addTool(function: PersistedAgentTool.Function) =
            addTool(PersistedAgentTool.ofFunction(function))

        /** Alias for calling [addTool] with `PersistedAgentTool.ofToolSearch()`. */
        fun addToolToolSearch() = addTool(PersistedAgentTool.ofToolSearch())

        /**
         * Alias for calling [addTool] with
         * `PersistedAgentTool.ofProgrammaticToolCalling(programmaticToolCalling)`.
         */
        fun addTool(programmaticToolCalling: PersistedAgentTool.ProgrammaticToolCalling) =
            addTool(PersistedAgentTool.ofProgrammaticToolCalling(programmaticToolCalling))

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * PersistedAgentTool.ProgrammaticToolCalling.builder()
         *     .enabled(enabled)
         *     .build()
         * ```
         */
        fun addProgrammaticToolCallingTool(enabled: Boolean) =
            addTool(PersistedAgentTool.ProgrammaticToolCalling.builder().enabled(enabled).build())

        /** Alias for calling [addTool] with `PersistedAgentTool.ofMcp(mcp)`. */
        fun addTool(mcp: PersistedAgentTool.Mcp) = addTool(PersistedAgentTool.ofMcp(mcp))

        /** Alias for calling [addTool] with `PersistedAgentTool.ofWebSearch(webSearch)`. */
        fun addTool(webSearch: PersistedAgentTool.WebSearch) =
            addTool(PersistedAgentTool.ofWebSearch(webSearch))

        /** Alias for calling [addTool] with `PersistedAgentTool.ofComputerUse(computerUse)`. */
        fun addTool(computerUse: PersistedAgentTool.ComputerUse) =
            addTool(PersistedAgentTool.ofComputerUse(computerUse))

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * PersistedAgentTool.ComputerUse.builder()
         *     .includeScreenshots(includeScreenshots)
         *     .build()
         * ```
         */
        fun addComputerUseTool(includeScreenshots: Boolean) =
            addTool(
                PersistedAgentTool.ComputerUse.builder()
                    .includeScreenshots(includeScreenshots)
                    .build()
            )

        /** Alias for calling [addTool] with `PersistedAgentTool.ofAutomations()`. */
        fun addToolAutomations() = addTool(PersistedAgentTool.ofAutomations())

        /** Alias for calling [addTool] with `PersistedAgentTool.ofMemory(memory)`. */
        fun addTool(memory: PersistedAgentTool.Memory) =
            addTool(PersistedAgentTool.ofMemory(memory))

        /** Alias for calling [addTool] with `PersistedAgentTool.ofHistory(history)`. */
        fun addTool(history: PersistedAgentTool.History) =
            addTool(PersistedAgentTool.ofHistory(history))

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * PersistedAgentTool.History.builder()
         *     .storeId(storeId)
         *     .build()
         * ```
         */
        fun addHistoryTool(storeId: String?) =
            addTool(PersistedAgentTool.History.builder().storeId(storeId).build())

        /** Alias for calling [addHistoryTool] with `storeId.orElse(null)`. */
        fun addHistoryTool(storeId: Optional<String>) = addHistoryTool(storeId.getOrNull())

        /** The Unix timestamp, in seconds, when the agent was last updated. */
        fun updatedAt(updatedAt: Long) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun updatedAt(updatedAt: JsonField<Long>) = apply { this.updatedAt = updatedAt }

        /** The effective context compaction settings. */
        fun compaction(compaction: Compaction) = compaction(JsonField.of(compaction))

        /**
         * Sets [Builder.compaction] to an arbitrary JSON value.
         *
         * You should usually call [Builder.compaction] with a well-typed [Compaction] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun compaction(compaction: JsonField<Compaction>) = apply { this.compaction = compaction }

        /** The agent's default environment, or null if no default is saved. */
        fun defaultEnvironment(defaultEnvironment: DefaultEnvironment?) =
            defaultEnvironment(JsonField.ofNullable(defaultEnvironment))

        /**
         * Alias for calling [Builder.defaultEnvironment] with `defaultEnvironment.orElse(null)`.
         */
        fun defaultEnvironment(defaultEnvironment: Optional<DefaultEnvironment>) =
            defaultEnvironment(defaultEnvironment.getOrNull())

        /**
         * Sets [Builder.defaultEnvironment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultEnvironment] with a well-typed
         * [DefaultEnvironment] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun defaultEnvironment(defaultEnvironment: JsonField<DefaultEnvironment>) = apply {
            this.defaultEnvironment = defaultEnvironment
        }

        /** Alias for calling [defaultEnvironment] with `DefaultEnvironment.ofNone()`. */
        fun defaultEnvironmentNone() = defaultEnvironment(DefaultEnvironment.ofNone())

        /**
         * Alias for calling [defaultEnvironment] with
         * `DefaultEnvironment.ofOpenAIHosted(openaiHosted)`.
         */
        fun defaultEnvironment(openaiHosted: DefaultEnvironment.OpenAIHosted) =
            defaultEnvironment(DefaultEnvironment.ofOpenAIHosted(openaiHosted))

        /** The effective experimental settings for the agent. */
        fun experimental(experimental: Experimental) = experimental(JsonField.of(experimental))

        /**
         * Sets [Builder.experimental] to an arbitrary JSON value.
         *
         * You should usually call [Builder.experimental] with a well-typed [Experimental] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun experimental(experimental: JsonField<Experimental>) = apply {
            this.experimental = experimental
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
         * Returns an immutable instance of [Agent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .metadata()
         * .model()
         * .multiAgent()
         * .reasoning()
         * .serviceTier()
         * .text()
         * .tools()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Agent =
            Agent(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("instructions", instructions),
                checkRequired("metadata", metadata),
                checkRequired("model", model),
                checkRequired("multiAgent", multiAgent),
                checkRequired("name", name),
                object_,
                checkRequired("reasoning", reasoning),
                checkRequired("serviceTier", serviceTier),
                checkRequired("text", text),
                checkRequired("tools", tools).map { it.toImmutable() },
                checkRequired("updatedAt", updatedAt),
                compaction,
                defaultEnvironment,
                experimental,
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
    fun validate(): Agent = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        createdAtOrThrow()
        instructions()
        metadataOrThrow().validate()
        modelOrThrow()
        multiAgentOrThrow().validate()
        name()
        object_OrThrow()
        reasoningOrThrow().validate()
        serviceTierOrThrow().validate()
        textOrThrow().validate()
        toolsOrThrow().forEach { it.validate() }
        updatedAtOrThrow()
        compaction().ifPresent { it.validate() }
        defaultEnvironment().ifPresent { it.validate() }
        experimental().ifPresent { it.validate() }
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
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (multiAgent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("agent")) 1 else 0 } +
            (reasoning.asKnown().getOrNull()?.validity() ?: 0) +
            (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
            (text.asKnown().getOrNull()?.validity() ?: 0) +
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (compaction.asKnown().getOrNull()?.validity() ?: 0) +
            (defaultEnvironment.asKnown().getOrNull()?.validity() ?: 0) +
            (experimental.asKnown().getOrNull()?.validity() ?: 0)

    /** Custom string key-value pairs attached to the agent. */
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

            /** Adds a string-valued property. */
            fun putProperty(key: String, value: String) = apply {
                putAdditionalProperty(key, JsonValue.from(value))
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

    /** The resolved service-tier policy used for model requests. */
    class ServiceTier @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val AUTO = of("auto")

            @JvmField val DEFAULT = of("default")

            @JvmField val FLEX = of("flex")

            @JvmField val PRIORITY = of("priority")

            @JvmField val FAST = of("fast")

            @JvmField val ULTRAFAST = of("ultrafast")

            @JvmStatic fun of(value: String) = ServiceTier(JsonField.of(value))
        }

        /** An enum containing [ServiceTier]'s known values. */
        enum class Known {
            AUTO,
            DEFAULT,
            FLEX,
            PRIORITY,
            FAST,
            ULTRAFAST,
        }

        /**
         * An enum containing [ServiceTier]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ServiceTier] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            DEFAULT,
            FLEX,
            PRIORITY,
            FAST,
            ULTRAFAST,
            /**
             * An enum member indicating that [ServiceTier] was instantiated with an unknown value.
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
                AUTO -> Value.AUTO
                DEFAULT -> Value.DEFAULT
                FLEX -> Value.FLEX
                PRIORITY -> Value.PRIORITY
                FAST -> Value.FAST
                ULTRAFAST -> Value.ULTRAFAST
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
                AUTO -> Known.AUTO
                DEFAULT -> Known.DEFAULT
                FLEX -> Known.FLEX
                PRIORITY -> Known.PRIORITY
                FAST -> Known.FAST
                ULTRAFAST -> Known.ULTRAFAST
                else -> throw OpenAIInvalidDataException("Unknown ServiceTier: $value")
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

    /** The effective context compaction settings. */
    class Compaction
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val async: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("async") @ExcludeMissing async: JsonField<Boolean> = JsonMissing.of()
        ) : this(async, mutableMapOf())

        /**
         * Always false. Context compaction is blocking. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun async(): java.util.Optional<Boolean> = async.getOptional("async")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun asyncOrThrow(): Boolean = async.getRequired("async")

        /**
         * Returns the raw JSON value of [async].
         *
         * Unlike [async], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("async") @ExcludeMissing fun _async(): JsonField<Boolean> = async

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
            collectAllProperties(additionalProperties, "async" to this.async)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Compaction].
             *
             * The following fields are required:
             * ```java
             * .async()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Compaction]. */
        class Builder internal constructor() {

            private var async: JsonField<Boolean>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(compaction: Compaction) = apply {
                async = compaction.async
                additionalProperties = compaction.additionalProperties.toMutableMap()
            }

            /** Always false. Context compaction is blocking. */
            fun async(async: Boolean) = async(JsonField.of(async))

            /**
             * Sets [Builder.async] to an arbitrary JSON value.
             *
             * You should usually call [Builder.async] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun async(async: JsonField<Boolean>) = apply { this.async = async }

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
             * Returns an immutable instance of [Compaction].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .async()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Compaction =
                Compaction(checkRequired("async", async), additionalProperties.toMutableMap())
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
        fun validate(): Compaction = apply {
            if (validated) {
                return@apply
            }

            asyncOrThrow()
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
        @JvmSynthetic internal fun validity(): Int = (if (async.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Compaction &&
                async == other.async &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(async, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Compaction{async=$async, additionalProperties=$additionalProperties}"
    }

    /** The agent's default environment, or null if no default is saved. */
    @JsonDeserialize(using = DefaultEnvironment.Deserializer::class)
    @JsonSerialize(using = DefaultEnvironment.Serializer::class)
    class DefaultEnvironment
    private constructor(
        private val none: JsonValue? = null,
        private val openaiHosted: OpenAIHosted? = null,
        private val _json: JsonValue? = null,
    ) {

        /** Sessions run without a sandbox. */
        fun none(): Optional<JsonValue> = Optional.ofNullable(none)

        /** Sessions start in a fresh OpenAI-hosted sandbox. */
        fun openaiHosted(): Optional<OpenAIHosted> = Optional.ofNullable(openaiHosted)

        fun isNone(): Boolean = none != null

        fun isOpenAIHosted(): Boolean = openaiHosted != null

        /** Sessions run without a sandbox. */
        fun asNone(): JsonValue = none.getOrThrow("none")

        /** Sessions start in a fresh OpenAI-hosted sandbox. */
        fun asOpenAIHosted(): OpenAIHosted = openaiHosted.getOrThrow("openaiHosted")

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
         * Optional<String> result = defaultEnvironment.accept(new DefaultEnvironment.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitNone(JsonValue none) {
         *         return Optional.of(none.toString());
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
                none != null -> visitor.visitNone(none)
                openaiHosted != null -> visitor.visitOpenAIHosted(openaiHosted)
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
        fun validate(): DefaultEnvironment = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitNone(none: JsonValue) {
                        none.let {
                            if (it != JsonValue.from(mapOf("type" to "none"))) {
                                throw OpenAIInvalidDataException("'none' is invalid, received $it")
                            }
                        }
                    }

                    override fun visitOpenAIHosted(openaiHosted: OpenAIHosted) {
                        openaiHosted.validate()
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
                    override fun visitNone(none: JsonValue) =
                        none.let { if (it == JsonValue.from(mapOf("type" to "none"))) 1 else 0 }

                    override fun visitOpenAIHosted(openaiHosted: OpenAIHosted) =
                        openaiHosted.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is DefaultEnvironment &&
                none == other.none &&
                openaiHosted == other.openaiHosted &&
                (none != null || openaiHosted != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (none == null && openaiHosted == null) Objects.hash(_json)
            else Objects.hash(none, openaiHosted)

        override fun toString(): String =
            when {
                none != null -> "DefaultEnvironment{none=$none}"
                openaiHosted != null -> "DefaultEnvironment{openaiHosted=$openaiHosted}"
                _json != null -> "DefaultEnvironment{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid DefaultEnvironment")
            }

        companion object {

            /** Sessions run without a sandbox. */
            @JvmStatic
            fun ofNone() = DefaultEnvironment(none = JsonValue.from(mapOf("type" to "none")))

            /** Sessions start in a fresh OpenAI-hosted sandbox. */
            @JvmStatic
            fun ofOpenAIHosted(openaiHosted: OpenAIHosted) =
                DefaultEnvironment(openaiHosted = openaiHosted)
        }

        /**
         * An interface that defines how to map each variant of [DefaultEnvironment] to a value of
         * type [T].
         */
        interface Visitor<out T> {

            /** Sessions run without a sandbox. */
            fun visitNone(none: JsonValue): T = unknown(JsonValue.from(none))

            /** Sessions start in a fresh OpenAI-hosted sandbox. */
            fun visitOpenAIHosted(openaiHosted: OpenAIHosted): T =
                unknown(JsonValue.from(openaiHosted))

            /**
             * Maps an unknown variant of [DefaultEnvironment] to a value of type [T].
             *
             * An instance of [DefaultEnvironment] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown DefaultEnvironment")
            }
        }

        internal class Deserializer :
            BaseDeserializer<DefaultEnvironment>(DefaultEnvironment::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): DefaultEnvironment {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "none" -> {
                        return tryDeserialize(node, JsonValue::class.javaObjectType)
                            ?.let { DefaultEnvironment(none = it, _json = json) }
                            ?.takeIf { it.isValid() } ?: DefaultEnvironment(_json = json)
                    }
                    "openai_hosted" -> {
                        return tryDeserialize(node, OpenAIHosted::class.javaObjectType)?.let {
                            DefaultEnvironment(openaiHosted = it, _json = json)
                        } ?: DefaultEnvironment(_json = json)
                    }
                }

                return DefaultEnvironment(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<DefaultEnvironment>(DefaultEnvironment::class) {

            override fun serialize(
                value: DefaultEnvironment,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.none != null -> generator.writeObject(value.none)
                    value.openaiHosted != null -> generator.writeObject(value.openaiHosted)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid DefaultEnvironment")
                }
            }
        }

        /** Sessions start in a fresh OpenAI-hosted sandbox. */
        class OpenAIHosted
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val containerSize: JsonField<ContainerSize>,
            private val desktop: JsonField<Desktop>,
            private val network: JsonField<Network>,
            private val packages: JsonField<Packages>,
            private val setupCommands: JsonField<List<SetupCommand>>,
            private val type: JsonValue,
            private val skills: JsonField<List<Skill>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("container_size")
                @ExcludeMissing
                containerSize: JsonField<ContainerSize> = JsonMissing.of(),
                @JsonProperty("desktop")
                @ExcludeMissing
                desktop: JsonField<Desktop> = JsonMissing.of(),
                @JsonProperty("network")
                @ExcludeMissing
                network: JsonField<Network> = JsonMissing.of(),
                @JsonProperty("packages")
                @ExcludeMissing
                packages: JsonField<Packages> = JsonMissing.of(),
                @JsonProperty("setup_commands")
                @ExcludeMissing
                setupCommands: JsonField<List<SetupCommand>> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("skills")
                @ExcludeMissing
                skills: JsonField<List<Skill>> = JsonMissing.of(),
            ) : this(
                containerSize,
                desktop,
                network,
                packages,
                setupCommands.map { it.toImmutable() },
                type,
                skills.map { it.toImmutable() },
                mutableMapOf(),
            )

            /**
             * The CPU and memory tier, or null to use the project default. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun containerSize(): java.util.Optional<ContainerSize> =
                containerSize.getOptional("container_size")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun containerSizeOrThrow(): ContainerSize = containerSize.getRequired("container_size")

            /**
             * Desktop provisioning, when configured. The schema requires this property. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun desktop(): java.util.Optional<Desktop> = desktop.getOptional("desktop")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun desktopOrThrow(): Desktop = desktop.getRequired("desktop")

            /**
             * Network access after setup, or null to use the session default. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun network(): java.util.Optional<Network> = network.getOptional("network")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun networkOrThrow(): Network = network.getRequired("network")

            /**
             * Packages installed before setup commands run. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun packages(): java.util.Optional<Packages> = packages.getOptional("packages")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun packagesOrThrow(): Packages = packages.getRequired("packages")

            /**
             * All setup commands for an agent published by OpenAI, or null for a project agent. The
             * schema requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun setupCommands(): java.util.Optional<List<SetupCommand>> =
                setupCommands.getOptional("setup_commands")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun setupCommandsOrThrow(): List<SetupCommand> =
                setupCommands.getRequired("setup_commands")

            /**
             * The type of the object. Always `openai_hosted`. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("openai_hosted")) ->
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
             * Skill references in order, or null if any skill uses a private inline archive.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun skills(): java.util.Optional<List<Skill>> = skills.getOptional("skills")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun skillsOrThrow(): List<Skill> = skills.getRequired("skills")

            /**
             * Returns the raw JSON value of [containerSize].
             *
             * Unlike [containerSize], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("container_size")
            @ExcludeMissing
            fun _containerSize(): JsonField<ContainerSize> = containerSize

            /**
             * Returns the raw JSON value of [desktop].
             *
             * Unlike [desktop], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("desktop") @ExcludeMissing fun _desktop(): JsonField<Desktop> = desktop

            /**
             * Returns the raw JSON value of [network].
             *
             * Unlike [network], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("network") @ExcludeMissing fun _network(): JsonField<Network> = network

            /**
             * Returns the raw JSON value of [packages].
             *
             * Unlike [packages], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("packages")
            @ExcludeMissing
            fun _packages(): JsonField<Packages> = packages

            /**
             * Returns the raw JSON value of [setupCommands].
             *
             * Unlike [setupCommands], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("setup_commands")
            @ExcludeMissing
            fun _setupCommands(): JsonField<List<SetupCommand>> = setupCommands

            /**
             * Returns the raw JSON value of [skills].
             *
             * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("skills") @ExcludeMissing fun _skills(): JsonField<List<Skill>> = skills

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
                    "container_size" to this.containerSize,
                    "desktop" to this.desktop,
                    "network" to this.network,
                    "packages" to this.packages,
                    "setup_commands" to this.setupCommands,
                    "type" to this.type,
                    "skills" to this.skills,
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
                 * Returns a mutable builder for constructing an instance of [OpenAIHosted].
                 *
                 * The following fields are required:
                 * ```java
                 * .packages()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [OpenAIHosted]. */
            class Builder internal constructor() {

                private var containerSize: JsonField<ContainerSize>? = JsonNull.of()
                private var desktop: JsonField<Desktop>? = JsonNull.of()
                private var network: JsonField<Network>? = JsonNull.of()
                private var packages: JsonField<Packages>? = null
                private var setupCommands: JsonField<MutableList<SetupCommand>>? = null
                private var type: JsonValue = JsonValue.from("openai_hosted")
                private var skills: JsonField<MutableList<Skill>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(openaiHosted: OpenAIHosted) = apply {
                    containerSize = openaiHosted.containerSize
                    desktop = openaiHosted.desktop
                    network = openaiHosted.network
                    packages = openaiHosted.packages
                    setupCommands = openaiHosted.setupCommands.map { it.toMutableList() }
                    type = openaiHosted.type
                    skills = openaiHosted.skills.map { it.toMutableList() }
                    additionalProperties = openaiHosted.additionalProperties.toMutableMap()
                }

                /** The CPU and memory tier, or null to use the project default. */
                fun containerSize(containerSize: ContainerSize?) =
                    containerSize(JsonField.ofNullable(containerSize))

                /** Alias for calling [Builder.containerSize] with `containerSize.orElse(null)`. */
                fun containerSize(containerSize: Optional<ContainerSize>) =
                    containerSize(containerSize.getOrNull())

                /**
                 * Sets [Builder.containerSize] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.containerSize] with a well-typed [ContainerSize]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun containerSize(containerSize: JsonField<ContainerSize>) = apply {
                    this.containerSize = containerSize
                }

                /** Desktop provisioning, when configured. */
                fun desktop(desktop: Desktop?) = desktop(JsonField.ofNullable(desktop))

                /** Alias for calling [Builder.desktop] with `desktop.orElse(null)`. */
                fun desktop(desktop: Optional<Desktop>) = desktop(desktop.getOrNull())

                /**
                 * Sets [Builder.desktop] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.desktop] with a well-typed [Desktop] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun desktop(desktop: JsonField<Desktop>) = apply { this.desktop = desktop }

                /** Network access after setup, or null to use the session default. */
                fun network(network: Network?) = network(JsonField.ofNullable(network))

                /** Alias for calling [Builder.network] with `network.orElse(null)`. */
                fun network(network: Optional<Network>) = network(network.getOrNull())

                /**
                 * Sets [Builder.network] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.network] with a well-typed [Network] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun network(network: JsonField<Network>) = apply { this.network = network }

                /** Packages installed before setup commands run. */
                fun packages(packages: Packages) = packages(JsonField.of(packages))

                /**
                 * Sets [Builder.packages] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.packages] with a well-typed [Packages] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun packages(packages: JsonField<Packages>) = apply { this.packages = packages }

                /**
                 * All setup commands for an agent published by OpenAI, or null for a project agent.
                 */
                fun setupCommands(setupCommands: List<SetupCommand>?) =
                    setupCommands(JsonField.ofNullable(setupCommands))

                /** Alias for calling [Builder.setupCommands] with `setupCommands.orElse(null)`. */
                fun setupCommands(setupCommands: Optional<List<SetupCommand>>) =
                    setupCommands(setupCommands.getOrNull())

                /**
                 * Sets [Builder.setupCommands] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.setupCommands] with a well-typed
                 * `List<SetupCommand>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun setupCommands(setupCommands: JsonField<List<SetupCommand>>) = apply {
                    this.setupCommands = setupCommands.map { it.toMutableList() }
                }

                /**
                 * Adds a single [SetupCommand] to [setupCommands].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSetupCommand(setupCommand: SetupCommand) = apply {
                    setupCommands =
                        (setupCommands ?: JsonField.of(mutableListOf())).also {
                            checkKnown("setupCommands", it).add(setupCommand)
                        }
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("openai_hosted")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /**
                 * Skill references in order, or null if any skill uses a private inline archive.
                 */
                fun skills(skills: List<Skill>?) = skills(JsonField.ofNullable(skills))

                /** Alias for calling [Builder.skills] with `skills.orElse(null)`. */
                fun skills(skills: Optional<List<Skill>>) = skills(skills.getOrNull())

                /**
                 * Sets [Builder.skills] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.skills] with a well-typed `List<Skill>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun skills(skills: JsonField<List<Skill>>) = apply {
                    this.skills = skills.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Skill] to [skills].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSkill(skill: Skill) = apply {
                    skills =
                        (skills?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("skills", it).add(skill) }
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
                 * Returns an immutable instance of [OpenAIHosted].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .packages()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): OpenAIHosted =
                    OpenAIHosted(
                        checkRequired("containerSize", containerSize),
                        checkRequired("desktop", desktop),
                        checkRequired("network", network),
                        checkRequired("packages", packages),
                        checkRequired("setupCommands", setupCommands ?: JsonNull.of()).map {
                            it.toImmutable()
                        },
                        type,
                        (skills ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): OpenAIHosted = apply {
                if (validated) {
                    return@apply
                }

                containerSize().ifPresent { it.validate() }
                desktop().ifPresent { it.validate() }
                network().ifPresent { it.validate() }
                packagesOrThrow().validate()
                setupCommands().ifPresent { it.forEach { it.validate() } }
                typeOrThrow()
                skills().ifPresent { it.forEach { it.validate() } }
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
                (containerSize.asKnown().getOrNull()?.validity() ?: 0) +
                    (desktop.asKnown().getOrNull()?.validity() ?: 0) +
                    (network.asKnown().getOrNull()?.validity() ?: 0) +
                    (packages.asKnown().getOrNull()?.validity() ?: 0) +
                    (setupCommands.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    type.let { if (it == JsonValue.from("openai_hosted")) 1 else 0 } +
                    (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

            /** The CPU and memory tier, or null to use the project default. */
            class ContainerSize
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

                    @JvmField val SMALL = of("small")

                    @JvmField val MEDIUM = of("medium")

                    @JvmField val LARGE = of("large")

                    @JvmStatic fun of(value: String) = ContainerSize(JsonField.of(value))
                }

                /** An enum containing [ContainerSize]'s known values. */
                enum class Known {
                    SMALL,
                    MEDIUM,
                    LARGE,
                }

                /**
                 * An enum containing [ContainerSize]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [ContainerSize] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    SMALL,
                    MEDIUM,
                    LARGE,
                    /**
                     * An enum member indicating that [ContainerSize] was instantiated with an
                     * unknown value.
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
                        SMALL -> Value.SMALL
                        MEDIUM -> Value.MEDIUM
                        LARGE -> Value.LARGE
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
                        SMALL -> Known.SMALL
                        MEDIUM -> Known.MEDIUM
                        LARGE -> Known.LARGE
                        else -> throw OpenAIInvalidDataException("Unknown ContainerSize: $value")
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
                fun validate(): ContainerSize = apply {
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

                    return other is ContainerSize && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /** Desktop provisioning, when configured. */
            class Desktop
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
                 * Whether the environment provisions a desktop and browser proxy. The schema
                 * requires this property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

                /**
                 * Returns the raw JSON value of [enabled].
                 *
                 * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("enabled")
                @ExcludeMissing
                fun _enabled(): JsonField<Boolean> = enabled

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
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
                     * Returns a mutable builder for constructing an instance of [Desktop].
                     *
                     * The following fields are required:
                     * ```java
                     * .enabled()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Desktop]. */
                class Builder internal constructor() {

                    private var enabled: JsonField<Boolean>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(desktop: Desktop) = apply {
                        enabled = desktop.enabled
                        additionalProperties = desktop.additionalProperties.toMutableMap()
                    }

                    /** Whether the environment provisions a desktop and browser proxy. */
                    fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

                    /**
                     * Sets [Builder.enabled] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.enabled] with a well-typed [Boolean] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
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
                     * Returns an immutable instance of [Desktop].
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
                    fun build(): Desktop =
                        Desktop(
                            checkRequired("enabled", enabled),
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Desktop = apply {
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
                @JvmSynthetic
                internal fun validity(): Int = (if (enabled.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Desktop &&
                        enabled == other.enabled &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(enabled, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Desktop{enabled=$enabled, additionalProperties=$additionalProperties}"
            }

            /** Network access after setup, or null to use the session default. */
            class Network
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val access: JsonField<Access>,
                private val allowedDomains: JsonField<List<String>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("access")
                    @ExcludeMissing
                    access: JsonField<Access> = JsonMissing.of(),
                    @JsonProperty("allowed_domains")
                    @ExcludeMissing
                    allowedDomains: JsonField<List<String>> = JsonMissing.of(),
                ) : this(access, allowedDomains.map { it.toImmutable() }, mutableMapOf())

                /**
                 * The environment's network access mode. The schema requires this property. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun access(): java.util.Optional<Access> = access.getOptional("access")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun accessOrThrow(): Access = access.getRequired("access")

                /**
                 * Domains the environment may access when network access is restricted. The schema
                 * requires this property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun allowedDomains(): java.util.Optional<List<String>> =
                    allowedDomains.getOptional("allowed_domains")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun allowedDomainsOrThrow(): List<String> =
                    allowedDomains.getRequired("allowed_domains")

                /**
                 * Returns the raw JSON value of [access].
                 *
                 * Unlike [access], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("access") @ExcludeMissing fun _access(): JsonField<Access> = access

                /**
                 * Returns the raw JSON value of [allowedDomains].
                 *
                 * Unlike [allowedDomains], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("allowed_domains")
                @ExcludeMissing
                fun _allowedDomains(): JsonField<List<String>> = allowedDomains

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "access" to this.access,
                        "allowed_domains" to this.allowedDomains,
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
                     * Returns a mutable builder for constructing an instance of [Network].
                     *
                     * The following fields are required:
                     * ```java
                     * .access()
                     * .allowedDomains()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Network]. */
                class Builder internal constructor() {

                    private var access: JsonField<Access>? = null
                    private var allowedDomains: JsonField<MutableList<String>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(network: Network) = apply {
                        access = network.access
                        allowedDomains = network.allowedDomains.map { it.toMutableList() }
                        additionalProperties = network.additionalProperties.toMutableMap()
                    }

                    /** The environment's network access mode. */
                    fun access(access: Access) = access(JsonField.of(access))

                    /**
                     * Sets [Builder.access] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.access] with a well-typed [Access] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun access(access: JsonField<Access>) = apply { this.access = access }

                    /** Domains the environment may access when network access is restricted. */
                    fun allowedDomains(allowedDomains: List<String>) =
                        allowedDomains(JsonField.of(allowedDomains))

                    /**
                     * Sets [Builder.allowedDomains] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.allowedDomains] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun allowedDomains(allowedDomains: JsonField<List<String>>) = apply {
                        this.allowedDomains = allowedDomains.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [allowedDomains].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addAllowedDomain(allowedDomain: String) = apply {
                        allowedDomains =
                            (allowedDomains ?: JsonField.of(mutableListOf())).also {
                                checkKnown("allowedDomains", it).add(allowedDomain)
                            }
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
                     * Returns an immutable instance of [Network].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .access()
                     * .allowedDomains()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Network =
                        Network(
                            checkRequired("access", access),
                            checkRequired("allowedDomains", allowedDomains).map {
                                it.toImmutable()
                            },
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Network = apply {
                    if (validated) {
                        return@apply
                    }

                    accessOrThrow().validate()
                    allowedDomainsOrThrow()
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
                    (access.asKnown().getOrNull()?.validity() ?: 0) +
                        (allowedDomains.asKnown().getOrNull()?.size ?: 0)

                /** The environment's network access mode. */
                class Access
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        /** Allows unrestricted network access. */
                        @JvmField val ENABLED = of("enabled")

                        /** Disables network access. */
                        @JvmField val DISABLED = of("disabled")

                        /** Applies the configured domain restrictions. */
                        @JvmField val RESTRICTED = of("restricted")

                        @JvmStatic fun of(value: String) = Access(JsonField.of(value))
                    }

                    /** An enum containing [Access]'s known values. */
                    enum class Known {
                        /** Allows unrestricted network access. */
                        ENABLED,
                        /** Disables network access. */
                        DISABLED,
                        /** Applies the configured domain restrictions. */
                        RESTRICTED,
                    }

                    /**
                     * An enum containing [Access]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Access] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        /** Allows unrestricted network access. */
                        ENABLED,
                        /** Disables network access. */
                        DISABLED,
                        /** Applies the configured domain restrictions. */
                        RESTRICTED,
                        /**
                         * An enum member indicating that [Access] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            ENABLED -> Value.ENABLED
                            DISABLED -> Value.DISABLED
                            RESTRICTED -> Value.RESTRICTED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            ENABLED -> Known.ENABLED
                            DISABLED -> Known.DISABLED
                            RESTRICTED -> Known.RESTRICTED
                            else -> throw OpenAIInvalidDataException("Unknown Access: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Access = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Access && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Network &&
                        access == other.access &&
                        allowedDomains == other.allowedDomains &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(access, allowedDomains, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Network{access=$access, allowedDomains=$allowedDomains, additionalProperties=$additionalProperties}"
            }

            /** Packages installed before setup commands run. */
            class Packages
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val npm: JsonField<List<String>>,
                private val python: JsonField<List<String>>,
                private val system: JsonField<List<String>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("npm")
                    @ExcludeMissing
                    npm: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("python")
                    @ExcludeMissing
                    python: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("system")
                    @ExcludeMissing
                    system: JsonField<List<String>> = JsonMissing.of(),
                ) : this(
                    npm.map { it.toImmutable() },
                    python.map { it.toImmutable() },
                    system.map { it.toImmutable() },
                    mutableMapOf(),
                )

                /**
                 * npm packages installed globally in the environment. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun npm(): java.util.Optional<List<String>> = npm.getOptional("npm")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun npmOrThrow(): List<String> = npm.getRequired("npm")

                /**
                 * Python packages installed in the environment. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun python(): java.util.Optional<List<String>> = python.getOptional("python")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun pythonOrThrow(): List<String> = python.getRequired("python")

                /**
                 * System packages installed in the environment. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun system(): java.util.Optional<List<String>> = system.getOptional("system")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun systemOrThrow(): List<String> = system.getRequired("system")

                /**
                 * Returns the raw JSON value of [npm].
                 *
                 * Unlike [npm], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("npm") @ExcludeMissing fun _npm(): JsonField<List<String>> = npm

                /**
                 * Returns the raw JSON value of [python].
                 *
                 * Unlike [python], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("python")
                @ExcludeMissing
                fun _python(): JsonField<List<String>> = python

                /**
                 * Returns the raw JSON value of [system].
                 *
                 * Unlike [system], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("system")
                @ExcludeMissing
                fun _system(): JsonField<List<String>> = system

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "npm" to this.npm,
                        "python" to this.python,
                        "system" to this.system,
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
                     * Returns a mutable builder for constructing an instance of [Packages].
                     *
                     * The following fields are required:
                     * ```java
                     * .npm()
                     * .python()
                     * .system()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Packages]. */
                class Builder internal constructor() {

                    private var npm: JsonField<MutableList<String>>? = null
                    private var python: JsonField<MutableList<String>>? = null
                    private var system: JsonField<MutableList<String>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(packages: Packages) = apply {
                        npm = packages.npm.map { it.toMutableList() }
                        python = packages.python.map { it.toMutableList() }
                        system = packages.system.map { it.toMutableList() }
                        additionalProperties = packages.additionalProperties.toMutableMap()
                    }

                    /** npm packages installed globally in the environment. */
                    fun npm(npm: List<String>) = npm(JsonField.of(npm))

                    /**
                     * Sets [Builder.npm] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.npm] with a well-typed `List<String>` value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun npm(npm: JsonField<List<String>>) = apply {
                        this.npm = npm.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [Builder.npm].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addNpm(npm: String) = apply {
                        this.npm =
                            (this.npm ?: JsonField.of(mutableListOf())).also {
                                checkKnown("npm", it).add(npm)
                            }
                    }

                    /** Python packages installed in the environment. */
                    fun python(python: List<String>) = python(JsonField.of(python))

                    /**
                     * Sets [Builder.python] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.python] with a well-typed `List<String>`
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun python(python: JsonField<List<String>>) = apply {
                        this.python = python.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [Builder.python].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addPython(python: String) = apply {
                        this.python =
                            (this.python ?: JsonField.of(mutableListOf())).also {
                                checkKnown("python", it).add(python)
                            }
                    }

                    /** System packages installed in the environment. */
                    fun system(system: List<String>) = system(JsonField.of(system))

                    /**
                     * Sets [Builder.system] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.system] with a well-typed `List<String>`
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun system(system: JsonField<List<String>>) = apply {
                        this.system = system.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [Builder.system].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSystem(system: String) = apply {
                        this.system =
                            (this.system ?: JsonField.of(mutableListOf())).also {
                                checkKnown("system", it).add(system)
                            }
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
                     * Returns an immutable instance of [Packages].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .npm()
                     * .python()
                     * .system()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Packages =
                        Packages(
                            checkRequired("npm", npm).map { it.toImmutable() },
                            checkRequired("python", python).map { it.toImmutable() },
                            checkRequired("system", system).map { it.toImmutable() },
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Packages = apply {
                    if (validated) {
                        return@apply
                    }

                    npmOrThrow()
                    pythonOrThrow()
                    systemOrThrow()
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
                    (npm.asKnown().getOrNull()?.size ?: 0) +
                        (python.asKnown().getOrNull()?.size ?: 0) +
                        (system.asKnown().getOrNull()?.size ?: 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Packages &&
                        npm == other.npm &&
                        python == other.python &&
                        system == other.system &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(npm, python, system, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Packages{npm=$npm, python=$python, system=$system, additionalProperties=$additionalProperties}"
            }

            /** A setup command published by OpenAI. */
            class SetupCommand
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val command: JsonField<String>,
                private val cwd: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("command")
                    @ExcludeMissing
                    command: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("cwd") @ExcludeMissing cwd: JsonField<String> = JsonMissing.of(),
                ) : this(command, cwd, mutableMapOf())

                /**
                 * The shell command to execute. The schema requires this property. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun command(): java.util.Optional<String> = command.getOptional("command")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun commandOrThrow(): String = command.getRequired("command")

                /**
                 * The working directory, or null to use the default of `/workspace`. The schema
                 * requires this property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun cwd(): java.util.Optional<String> = cwd.getOptional("cwd")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun cwdOrThrow(): String = cwd.getRequired("cwd")

                /**
                 * Returns the raw JSON value of [command].
                 *
                 * Unlike [command], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<String> = command

                /**
                 * Returns the raw JSON value of [cwd].
                 *
                 * Unlike [cwd], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("cwd") @ExcludeMissing fun _cwd(): JsonField<String> = cwd

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "command" to this.command,
                        "cwd" to this.cwd,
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
                     * Returns a mutable builder for constructing an instance of [SetupCommand].
                     *
                     * The following fields are required:
                     * ```java
                     * .command()
                     * .cwd()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [SetupCommand]. */
                class Builder internal constructor() {

                    private var command: JsonField<String>? = null
                    private var cwd: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(setupCommand: SetupCommand) = apply {
                        command = setupCommand.command
                        cwd = setupCommand.cwd
                        additionalProperties = setupCommand.additionalProperties.toMutableMap()
                    }

                    /** The shell command to execute. */
                    fun command(command: String) = command(JsonField.of(command))

                    /**
                     * Sets [Builder.command] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.command] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun command(command: JsonField<String>) = apply { this.command = command }

                    /** The working directory, or null to use the default of `/workspace`. */
                    fun cwd(cwd: String?) = cwd(JsonField.ofNullable(cwd))

                    /** Alias for calling [Builder.cwd] with `cwd.orElse(null)`. */
                    fun cwd(cwd: Optional<String>) = cwd(cwd.getOrNull())

                    /**
                     * Sets [Builder.cwd] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.cwd] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun cwd(cwd: JsonField<String>) = apply { this.cwd = cwd }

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
                     * Returns an immutable instance of [SetupCommand].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .command()
                     * .cwd()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): SetupCommand =
                        SetupCommand(
                            checkRequired("command", command),
                            checkRequired("cwd", cwd),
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): SetupCommand = apply {
                    if (validated) {
                        return@apply
                    }

                    commandOrThrow()
                    cwd()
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
                    (if (command.asKnown().isPresent) 1 else 0) +
                        (if (cwd.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SetupCommand &&
                        command == other.command &&
                        cwd == other.cwd &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(command, cwd, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "SetupCommand{command=$command, cwd=$cwd, additionalProperties=$additionalProperties}"
            }

            /** A project skill or a skill published by OpenAI. */
            class Skill
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val skillId: JsonField<String>,
                private val type: JsonValue,
                private val version: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("skill_id")
                    @ExcludeMissing
                    skillId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                    @JsonProperty("version")
                    @ExcludeMissing
                    version: JsonField<String> = JsonMissing.of(),
                ) : this(skillId, type, version, mutableMapOf())

                /**
                 * The referenced skill ID. The schema requires this property. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun skillId(): java.util.Optional<String> = skillId.getOptional("skill_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun skillIdOrThrow(): String = skillId.getRequired("skill_id")

                /**
                 * The type of the object. Always `skill_reference`. The schema requires this
                 * property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = type
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("skill_reference")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                /**
                 * A version number, `latest`, or null to use the default version. The schema
                 * requires this property. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun version(): java.util.Optional<String> = version.getOptional("version")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun versionOrThrow(): String = version.getRequired("version")

                /**
                 * Returns the raw JSON value of [skillId].
                 *
                 * Unlike [skillId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("skill_id")
                @ExcludeMissing
                fun _skillId(): JsonField<String> = skillId

                /**
                 * Returns the raw JSON value of [version].
                 *
                 * Unlike [version], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<String> = version

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "skill_id" to this.skillId,
                        "type" to this.type,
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
                     * Returns a mutable builder for constructing an instance of [Skill].
                     *
                     * The following fields are required:
                     * ```java
                     * .skillId()
                     * .version()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Skill]. */
                class Builder internal constructor() {

                    private var skillId: JsonField<String>? = null
                    private var type: JsonValue = JsonValue.from("skill_reference")
                    private var version: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(skill: Skill) = apply {
                        skillId = skill.skillId
                        type = skill.type
                        version = skill.version
                        additionalProperties = skill.additionalProperties.toMutableMap()
                    }

                    /** The referenced skill ID. */
                    fun skillId(skillId: String) = skillId(JsonField.of(skillId))

                    /**
                     * Sets [Builder.skillId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.skillId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun skillId(skillId: JsonField<String>) = apply { this.skillId = skillId }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("skill_reference")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun type(type: JsonValue) = apply { this.type = type }

                    /** A version number, `latest`, or null to use the default version. */
                    fun version(version: String?) = version(JsonField.ofNullable(version))

                    /** Alias for calling [Builder.version] with `version.orElse(null)`. */
                    fun version(version: Optional<String>) = version(version.getOrNull())

                    /**
                     * Sets [Builder.version] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.version] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun version(version: JsonField<String>) = apply { this.version = version }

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
                     * Returns an immutable instance of [Skill].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .skillId()
                     * .version()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Skill =
                        Skill(
                            checkRequired("skillId", skillId),
                            type,
                            checkRequired("version", version),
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
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Skill = apply {
                    if (validated) {
                        return@apply
                    }

                    skillIdOrThrow()
                    typeOrThrow()
                    version()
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
                    (if (skillId.asKnown().isPresent) 1 else 0) +
                        type.let { if (it == JsonValue.from("skill_reference")) 1 else 0 } +
                        (if (version.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Skill &&
                        skillId == other.skillId &&
                        type == other.type &&
                        version == other.version &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(skillId, type, version, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Skill{skillId=$skillId, type=$type, version=$version, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is OpenAIHosted &&
                    containerSize == other.containerSize &&
                    desktop == other.desktop &&
                    network == other.network &&
                    packages == other.packages &&
                    setupCommands == other.setupCommands &&
                    type == other.type &&
                    skills == other.skills &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    containerSize,
                    desktop,
                    network,
                    packages,
                    setupCommands,
                    type,
                    skills,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "OpenAIHosted{containerSize=$containerSize, desktop=$desktop, network=$network, packages=$packages, setupCommands=$setupCommands, type=$type, skills=$skills, additionalProperties=$additionalProperties}"
        }
    }

    /** The effective experimental settings for the agent. */
    class Experimental
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val timeAwareness: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("time_awareness")
            @ExcludeMissing
            timeAwareness: JsonField<Boolean> = JsonMissing.of()
        ) : this(timeAwareness, mutableMapOf())

        /**
         * Whether the model receives periodic current-time reminders. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun timeAwareness(): java.util.Optional<Boolean> =
            timeAwareness.getOptional("time_awareness")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun timeAwarenessOrThrow(): Boolean = timeAwareness.getRequired("time_awareness")

        /**
         * Returns the raw JSON value of [timeAwareness].
         *
         * Unlike [timeAwareness], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("time_awareness")
        @ExcludeMissing
        fun _timeAwareness(): JsonField<Boolean> = timeAwareness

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
            collectAllProperties(additionalProperties, "time_awareness" to this.timeAwareness)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Experimental].
             *
             * The following fields are required:
             * ```java
             * .timeAwareness()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Experimental]. */
        class Builder internal constructor() {

            private var timeAwareness: JsonField<Boolean>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(experimental: Experimental) = apply {
                timeAwareness = experimental.timeAwareness
                additionalProperties = experimental.additionalProperties.toMutableMap()
            }

            /** Whether the model receives periodic current-time reminders. */
            fun timeAwareness(timeAwareness: Boolean) = timeAwareness(JsonField.of(timeAwareness))

            /**
             * Sets [Builder.timeAwareness] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeAwareness] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeAwareness(timeAwareness: JsonField<Boolean>) = apply {
                this.timeAwareness = timeAwareness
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
             * Returns an immutable instance of [Experimental].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .timeAwareness()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Experimental =
                Experimental(
                    checkRequired("timeAwareness", timeAwareness),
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
        fun validate(): Experimental = apply {
            if (validated) {
                return@apply
            }

            timeAwarenessOrThrow()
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
        internal fun validity(): Int = (if (timeAwareness.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Experimental &&
                timeAwareness == other.timeAwareness &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(timeAwareness, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Experimental{timeAwareness=$timeAwareness, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Agent &&
            id == other.id &&
            createdAt == other.createdAt &&
            instructions == other.instructions &&
            metadata == other.metadata &&
            model == other.model &&
            multiAgent == other.multiAgent &&
            name == other.name &&
            object_ == other.object_ &&
            reasoning == other.reasoning &&
            serviceTier == other.serviceTier &&
            text == other.text &&
            tools == other.tools &&
            updatedAt == other.updatedAt &&
            compaction == other.compaction &&
            defaultEnvironment == other.defaultEnvironment &&
            experimental == other.experimental &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            instructions,
            metadata,
            model,
            multiAgent,
            name,
            object_,
            reasoning,
            serviceTier,
            text,
            tools,
            updatedAt,
            compaction,
            defaultEnvironment,
            experimental,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Agent{id=$id, createdAt=$createdAt, instructions=$instructions, metadata=$metadata, model=$model, multiAgent=$multiAgent, name=$name, object_=$object_, reasoning=$reasoning, serviceTier=$serviceTier, text=$text, tools=$tools, updatedAt=$updatedAt, compaction=$compaction, defaultEnvironment=$defaultEnvironment, experimental=$experimental, additionalProperties=$additionalProperties}"
}
