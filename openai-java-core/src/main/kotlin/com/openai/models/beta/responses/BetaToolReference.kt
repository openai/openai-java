// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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

@JsonDeserialize(using = BetaToolReference.Deserializer::class)
@JsonSerialize(using = BetaToolReference.Serializer::class)
class BetaToolReference
private constructor(
    private val function: BetaFunctionToolReference? = null,
    private val custom: BetaCustomToolReference? = null,
    private val namespace: BetaNamespaceToolReference? = null,
    private val mcp: BetaMcpToolReference? = null,
    private val hostedTool: BetaHostedToolReference? = null,
    private val _json: JsonValue? = null,
) {

    fun function(): Optional<BetaFunctionToolReference> = Optional.ofNullable(function)

    fun custom(): Optional<BetaCustomToolReference> = Optional.ofNullable(custom)

    fun namespace(): Optional<BetaNamespaceToolReference> = Optional.ofNullable(namespace)

    fun mcp(): Optional<BetaMcpToolReference> = Optional.ofNullable(mcp)

    fun hostedTool(): Optional<BetaHostedToolReference> = Optional.ofNullable(hostedTool)

    fun isFunction(): Boolean = function != null

    fun isCustom(): Boolean = custom != null

    fun isNamespace(): Boolean = namespace != null

    fun isMcp(): Boolean = mcp != null

    fun isHostedTool(): Boolean = hostedTool != null

    fun asFunction(): BetaFunctionToolReference = function.getOrThrow("function")

    fun asCustom(): BetaCustomToolReference = custom.getOrThrow("custom")

    fun asNamespace(): BetaNamespaceToolReference = namespace.getOrThrow("namespace")

    fun asMcp(): BetaMcpToolReference = mcp.getOrThrow("mcp")

    fun asHostedTool(): BetaHostedToolReference = hostedTool.getOrThrow("hostedTool")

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
     * Optional<String> result = betaToolReference.accept(new BetaToolReference.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitFunction(BetaFunctionToolReference function) {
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
            hostedTool != null -> visitor.visitHostedTool(hostedTool)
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
    fun validate(): BetaToolReference = apply {
        if (validated) {
            return@apply
        }

        when {
            function != null -> function.validate()
            custom != null -> custom.validate()
            namespace != null -> namespace.validate()
            mcp != null -> mcp.validate()
            hostedTool != null -> hostedTool.validate()
            else -> throw OpenAIInvalidDataException("Unknown BetaToolReference")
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
            hostedTool != null -> hostedTool.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaToolReference &&
            function == other.function &&
            custom == other.custom &&
            namespace == other.namespace &&
            mcp == other.mcp &&
            hostedTool == other.hostedTool &&
            (function != null ||
                custom != null ||
                namespace != null ||
                mcp != null ||
                hostedTool != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            function == null &&
                custom == null &&
                namespace == null &&
                mcp == null &&
                hostedTool == null
        )
            Objects.hash(_json)
        else Objects.hash(function, custom, namespace, mcp, hostedTool)

    override fun toString(): String =
        when {
            function != null -> "BetaToolReference{function=$function}"
            custom != null -> "BetaToolReference{custom=$custom}"
            namespace != null -> "BetaToolReference{namespace=$namespace}"
            mcp != null -> "BetaToolReference{mcp=$mcp}"
            hostedTool != null -> "BetaToolReference{hostedTool=$hostedTool}"
            _json != null -> "BetaToolReference{_unknown=<redacted>}"
            else -> throw IllegalStateException("Invalid BetaToolReference")
        }

    companion object {

        @JvmStatic
        fun ofFunction(function: BetaFunctionToolReference) = BetaToolReference(function = function)

        @JvmStatic
        fun ofCustom(custom: BetaCustomToolReference) = BetaToolReference(custom = custom)

        @JvmStatic
        fun ofNamespace(namespace: BetaNamespaceToolReference) =
            BetaToolReference(namespace = namespace)

        @JvmStatic fun ofMcp(mcp: BetaMcpToolReference) = BetaToolReference(mcp = mcp)

        @JvmStatic
        fun ofHostedTool(hostedTool: BetaHostedToolReference) =
            BetaToolReference(hostedTool = hostedTool)
    }

    /**
     * An interface that defines how to map each variant of [BetaToolReference] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        fun visitFunction(function: BetaFunctionToolReference): T =
            unknown(JsonValue.from(function))

        fun visitCustom(custom: BetaCustomToolReference): T = unknown(JsonValue.from(custom))

        fun visitNamespace(namespace: BetaNamespaceToolReference): T =
            unknown(JsonValue.from(namespace))

        fun visitMcp(mcp: BetaMcpToolReference): T = unknown(JsonValue.from(mcp))

        fun visitHostedTool(hostedTool: BetaHostedToolReference): T =
            unknown(JsonValue.from(hostedTool))

        /**
         * Maps an unknown variant of [BetaToolReference] to a value of type [T].
         *
         * An instance of [BetaToolReference] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaToolReference")
        }
    }

    internal class Deserializer : BaseDeserializer<BetaToolReference>(BetaToolReference::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaToolReference {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "function" -> {
                    return tryDeserialize(node, BetaFunctionToolReference::class.javaObjectType)
                        ?.let { BetaToolReference(function = it, _json = json) }
                        ?: BetaToolReference(_json = json)
                }
                "custom" -> {
                    return tryDeserialize(node, BetaCustomToolReference::class.javaObjectType)
                        ?.let { BetaToolReference(custom = it, _json = json) }
                        ?: BetaToolReference(_json = json)
                }
                "namespace" -> {
                    return tryDeserialize(node, BetaNamespaceToolReference::class.javaObjectType)
                        ?.let { BetaToolReference(namespace = it, _json = json) }
                        ?: BetaToolReference(_json = json)
                }
                "mcp" -> {
                    return tryDeserialize(node, BetaMcpToolReference::class.javaObjectType)?.let {
                        BetaToolReference(mcp = it, _json = json)
                    } ?: BetaToolReference(_json = json)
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
                    return tryDeserialize(node, BetaHostedToolReference::class.javaObjectType)
                        ?.let { BetaToolReference(hostedTool = it, _json = json) }
                        ?: BetaToolReference(_json = json)
                }
            }

            return BetaToolReference(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<BetaToolReference>(BetaToolReference::class) {

        override fun serialize(
            value: BetaToolReference,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.function != null -> generator.writeObject(value.function)
                value.custom != null -> generator.writeObject(value.custom)
                value.namespace != null -> generator.writeObject(value.namespace)
                value.mcp != null -> generator.writeObject(value.mcp)
                value.hostedTool != null -> generator.writeObject(value.hostedTool)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaToolReference")
            }
        }
    }
}
