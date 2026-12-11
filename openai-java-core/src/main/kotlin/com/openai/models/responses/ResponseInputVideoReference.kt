// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.JsonValue
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A video source. Match its execution to the video_read tool when introducing it. */
@JsonDeserialize(using = ResponseInputVideoReference.Deserializer::class)
@JsonSerialize(using = ResponseInputVideoReference.Serializer::class)
class ResponseInputVideoReference
private constructor(
    private val client: ResponseClientVideoReference? = null,
    private val server: ResponseHostedVideoReference? = null,
    private val _json: JsonValue? = null,
) {

    /** A video the client reads locally. */
    fun client(): Optional<ResponseClientVideoReference> = Optional.ofNullable(client)

    /** An uploaded video the server reads through the Files API. */
    fun server(): Optional<ResponseHostedVideoReference> = Optional.ofNullable(server)

    fun isClient(): Boolean = client != null

    fun isServer(): Boolean = server != null

    /** A video the client reads locally. */
    fun asClient(): ResponseClientVideoReference = client.getOrThrow("client")

    /** An uploaded video the server reads through the Files API. */
    fun asServer(): ResponseHostedVideoReference = server.getOrThrow("server")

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
     * Optional<String> result = responseInputVideoReference.accept(new ResponseInputVideoReference.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitClient(ResponseClientVideoReference client) {
     *         return Optional.of(client.toString());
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
            client != null -> visitor.visitClient(client)
            server != null -> visitor.visitServer(server)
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
    fun validate(): ResponseInputVideoReference = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitClient(client: ResponseClientVideoReference) {
                    client.validate()
                }

                override fun visitServer(server: ResponseHostedVideoReference) {
                    server.validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitClient(client: ResponseClientVideoReference) = client.validity()

                override fun visitServer(server: ResponseHostedVideoReference) = server.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseInputVideoReference &&
            client == other.client &&
            server == other.server &&
            (client != null || server != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (client == null && server == null) Objects.hash(_json) else Objects.hash(client, server)

    override fun toString(): String =
        when {
            client != null -> "ResponseInputVideoReference{client=$client}"
            server != null -> "ResponseInputVideoReference{server=$server}"
            _json != null -> "ResponseInputVideoReference{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponseInputVideoReference")
        }

    companion object {

        /** A video the client reads locally. */
        @JvmStatic
        fun ofClient(client: ResponseClientVideoReference) =
            ResponseInputVideoReference(client = client)

        /** An uploaded video the server reads through the Files API. */
        @JvmStatic
        fun ofServer(server: ResponseHostedVideoReference) =
            ResponseInputVideoReference(server = server)
    }

    /**
     * An interface that defines how to map each variant of [ResponseInputVideoReference] to a value
     * of type [T].
     */
    interface Visitor<out T> {

        /** A video the client reads locally. */
        fun visitClient(client: ResponseClientVideoReference): T = unknown(JsonValue.from(client))

        /** An uploaded video the server reads through the Files API. */
        fun visitServer(server: ResponseHostedVideoReference): T = unknown(JsonValue.from(server))

        /**
         * Maps an unknown variant of [ResponseInputVideoReference] to a value of type [T].
         *
         * An instance of [ResponseInputVideoReference] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponseInputVideoReference")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponseInputVideoReference>(ResponseInputVideoReference::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponseInputVideoReference {
            val json = JsonValue.fromJsonNode(node)
            val execution = json.asObject().getOrNull()?.get("execution")?.asString()?.getOrNull()

            when (execution) {
                "client" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseClientVideoReference>())
                        ?.let { ResponseInputVideoReference(client = it, _json = json) }
                        ?: ResponseInputVideoReference(_json = json)
                }
                "server" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseHostedVideoReference>())
                        ?.let { ResponseInputVideoReference(server = it, _json = json) }
                        ?: ResponseInputVideoReference(_json = json)
                }
            }

            return ResponseInputVideoReference(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<ResponseInputVideoReference>(ResponseInputVideoReference::class) {

        override fun serialize(
            value: ResponseInputVideoReference,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.client != null -> generator.writeObject(value.client)
                value.server != null -> generator.writeObject(value.server)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ResponseInputVideoReference")
            }
        }
    }
}
