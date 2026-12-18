// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.JsonValue
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

@JsonDeserialize(using = ToolReference.Deserializer::class)
@JsonSerialize(using = ToolReference.Serializer::class)
class ToolReference
private constructor(
    private val function: FunctionToolReference? = null,
    private val custom: CustomToolReference? = null,
    private val namespace: NamespaceToolReference? = null,
    private val mcp: McpToolReference? = null,
    private val hosted: HostedToolReference? = null,
    private val _json: JsonValue? = null,
) {

    fun function(): Optional<FunctionToolReference> = Optional.ofNullable(function)

    fun custom(): Optional<CustomToolReference> = Optional.ofNullable(custom)

    fun namespace(): Optional<NamespaceToolReference> = Optional.ofNullable(namespace)

    fun mcp(): Optional<McpToolReference> = Optional.ofNullable(mcp)

    fun hosted(): Optional<HostedToolReference> = Optional.ofNullable(hosted)

    fun isFunction(): Boolean = function != null

    fun isCustom(): Boolean = custom != null

    fun isNamespace(): Boolean = namespace != null

    fun isMcp(): Boolean = mcp != null

    fun isHosted(): Boolean = hosted != null

    fun asFunction(): FunctionToolReference = function.getOrThrow("function")

    fun asCustom(): CustomToolReference = custom.getOrThrow("custom")

    fun asNamespace(): NamespaceToolReference = namespace.getOrThrow("namespace")

    fun asMcp(): McpToolReference = mcp.getOrThrow("mcp")

    fun asHosted(): HostedToolReference = hosted.getOrThrow("hosted")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.openai.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = toolReference.accept(new ToolReference.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitFunction(FunctionToolReference function) {
     *         return Optional.of(function.toString());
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
     * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            function != null -> visitor.visitFunction(function)
            custom != null -> visitor.visitCustom(custom)
            namespace != null -> visitor.visitNamespace(namespace)
            mcp != null -> visitor.visitMcp(mcp)
            hosted != null -> visitor.visitHosted(hosted)
            else -> visitor.unknown(_json)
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
    fun validate(): ToolReference = apply {
        if (validated) {
            return@apply
        }

        when {
            function != null -> function.validate()
            custom != null -> custom.validate()
            namespace != null -> namespace.validate()
            mcp != null -> mcp.validate()
            hosted != null -> hosted.validate()
            else -> throw OpenAIInvalidDataException("Unknown ToolReference")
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        when {
            function != null -> function.validity()
            custom != null -> custom.validity()
            namespace != null -> namespace.validity()
            mcp != null -> mcp.validity()
            hosted != null -> hosted.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ToolReference &&
            function == other.function &&
            custom == other.custom &&
            namespace == other.namespace &&
            mcp == other.mcp &&
            hosted == other.hosted &&
            (function != null ||
                custom != null ||
                namespace != null ||
                mcp != null ||
                hosted != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            function == null && custom == null && namespace == null && mcp == null && hosted == null
        )
            Objects.hash(_json)
        else Objects.hash(function, custom, namespace, mcp, hosted)

    override fun toString(): String =
        when {
            function != null -> "ToolReference{function=$function}"
            custom != null -> "ToolReference{custom=$custom}"
            namespace != null -> "ToolReference{namespace=$namespace}"
            mcp != null -> "ToolReference{mcp=$mcp}"
            hosted != null -> "ToolReference{hosted=$hosted}"
            _json != null -> "ToolReference{_unknown=<redacted>}"
            else -> throw IllegalStateException("Invalid ToolReference")
        }

    companion object {

        @JvmStatic
        fun ofFunction(function: FunctionToolReference) = ToolReference(function = function)

        @JvmStatic fun ofCustom(custom: CustomToolReference) = ToolReference(custom = custom)

        @JvmStatic
        fun ofNamespace(namespace: NamespaceToolReference) = ToolReference(namespace = namespace)

        @JvmStatic fun ofMcp(mcp: McpToolReference) = ToolReference(mcp = mcp)

        @JvmStatic fun ofHosted(hosted: HostedToolReference) = ToolReference(hosted = hosted)
    }

    /**
     * An interface that defines how to map each variant of [ToolReference] to a value of type [T].
     */
    interface Visitor<out T> {

        fun visitFunction(function: FunctionToolReference): T = unknown(JsonValue.from(function))

        fun visitCustom(custom: CustomToolReference): T = unknown(JsonValue.from(custom))

        fun visitNamespace(namespace: NamespaceToolReference): T =
            unknown(JsonValue.from(namespace))

        fun visitMcp(mcp: McpToolReference): T = unknown(JsonValue.from(mcp))

        fun visitHosted(hosted: HostedToolReference): T = unknown(JsonValue.from(hosted))

        /**
         * Maps an unknown variant of [ToolReference] to a value of type [T].
         *
         * An instance of [ToolReference] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ToolReference")
        }
    }

    internal class Deserializer : BaseDeserializer<ToolReference>(ToolReference::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ToolReference {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "function" -> {
                    return tryDeserialize(node, FunctionToolReference::class.javaObjectType)?.let {
                        ToolReference(function = it, _json = json)
                    } ?: ToolReference(_json = json)
                }
                "custom" -> {
                    return tryDeserialize(node, CustomToolReference::class.javaObjectType)?.let {
                        ToolReference(custom = it, _json = json)
                    } ?: ToolReference(_json = json)
                }
                "namespace" -> {
                    return tryDeserialize(node, NamespaceToolReference::class.javaObjectType)?.let {
                        ToolReference(namespace = it, _json = json)
                    } ?: ToolReference(_json = json)
                }
                "mcp" -> {
                    return tryDeserialize(node, McpToolReference::class.javaObjectType)?.let {
                        ToolReference(mcp = it, _json = json)
                    } ?: ToolReference(_json = json)
                }
                "code_interpreter",
                "programmatic_tool_calling",
                "clock",
                "tool_search",
                "file_search",
                "web_search",
                "web_search_preview",
                "web_search_preview_2025_03_11",
                "web_search_2025_08_26",
                "image_generation",
                "computer",
                "computer_use_preview",
                "shell",
                "apply_patch" -> {
                    return tryDeserialize(node, HostedToolReference::class.javaObjectType)?.let {
                        ToolReference(hosted = it, _json = json)
                    } ?: ToolReference(_json = json)
                }
            }

            return ToolReference(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<ToolReference>(ToolReference::class) {

        override fun serialize(
            value: ToolReference,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.function != null -> generator.writeObject(value.function)
                value.custom != null -> generator.writeObject(value.custom)
                value.namespace != null -> generator.writeObject(value.namespace)
                value.mcp != null -> generator.writeObject(value.mcp)
                value.hosted != null -> generator.writeObject(value.hosted)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ToolReference")
            }
        }
    }
}
