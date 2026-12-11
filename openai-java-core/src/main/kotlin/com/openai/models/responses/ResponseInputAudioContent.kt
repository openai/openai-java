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
import com.openai.core.allMaxBy
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional

/**
 * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
 * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload. Remote
 * URLs are not supported. Container formats may omit `format`; raw PCM requires it.
 */
@JsonDeserialize(using = ResponseInputAudioContent.Deserializer::class)
@JsonSerialize(using = ResponseInputAudioContent.Serializer::class)
class ResponseInputAudioContent
private constructor(
    private val responseInputAudioUrl: ResponseInputAudioUrl? = null,
    private val responseInputAudioFile: ResponseInputAudioFile? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun responseInputAudioUrl(): Optional<ResponseInputAudioUrl> =
        Optional.ofNullable(responseInputAudioUrl)

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun responseInputAudioFile(): Optional<ResponseInputAudioFile> =
        Optional.ofNullable(responseInputAudioFile)

    fun isResponseInputAudioUrl(): Boolean = responseInputAudioUrl != null

    fun isResponseInputAudioFile(): Boolean = responseInputAudioFile != null

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun asResponseInputAudioUrl(): ResponseInputAudioUrl =
        responseInputAudioUrl.getOrThrow("responseInputAudioUrl")

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun asResponseInputAudioFile(): ResponseInputAudioFile =
        responseInputAudioFile.getOrThrow("responseInputAudioFile")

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
     * Optional<String> result = responseInputAudioContent.accept(new ResponseInputAudioContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitResponseInputAudioUrl(ResponseInputAudioUrl responseInputAudioUrl) {
     *         return Optional.of(responseInputAudioUrl.toString());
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
            responseInputAudioUrl != null ->
                visitor.visitResponseInputAudioUrl(responseInputAudioUrl)
            responseInputAudioFile != null ->
                visitor.visitResponseInputAudioFile(responseInputAudioFile)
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
    fun validate(): ResponseInputAudioContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitResponseInputAudioUrl(
                    responseInputAudioUrl: ResponseInputAudioUrl
                ) {
                    responseInputAudioUrl.validate()
                }

                override fun visitResponseInputAudioFile(
                    responseInputAudioFile: ResponseInputAudioFile
                ) {
                    responseInputAudioFile.validate()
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
                override fun visitResponseInputAudioUrl(
                    responseInputAudioUrl: ResponseInputAudioUrl
                ) = responseInputAudioUrl.validity()

                override fun visitResponseInputAudioFile(
                    responseInputAudioFile: ResponseInputAudioFile
                ) = responseInputAudioFile.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseInputAudioContent &&
            responseInputAudioUrl == other.responseInputAudioUrl &&
            responseInputAudioFile == other.responseInputAudioFile &&
            (responseInputAudioUrl != null ||
                responseInputAudioFile != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (responseInputAudioUrl == null && responseInputAudioFile == null) Objects.hash(_json)
        else Objects.hash(responseInputAudioUrl, responseInputAudioFile)

    override fun toString(): String =
        when {
            responseInputAudioUrl != null ->
                "ResponseInputAudioContent{responseInputAudioUrl=$responseInputAudioUrl}"
            responseInputAudioFile != null ->
                "ResponseInputAudioContent{responseInputAudioFile=$responseInputAudioFile}"
            _json != null -> "ResponseInputAudioContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponseInputAudioContent")
        }

    companion object {

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofResponseInputAudioUrl(responseInputAudioUrl: ResponseInputAudioUrl) =
            ResponseInputAudioContent(responseInputAudioUrl = responseInputAudioUrl)

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofResponseInputAudioFile(responseInputAudioFile: ResponseInputAudioFile) =
            ResponseInputAudioContent(responseInputAudioFile = responseInputAudioFile)
    }

    /**
     * An interface that defines how to map each variant of [ResponseInputAudioContent] to a value
     * of type [T].
     */
    interface Visitor<out T> {

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitResponseInputAudioUrl(responseInputAudioUrl: ResponseInputAudioUrl): T =
            unknown(JsonValue.from(responseInputAudioUrl))

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitResponseInputAudioFile(responseInputAudioFile: ResponseInputAudioFile): T =
            unknown(JsonValue.from(responseInputAudioFile))

        /**
         * Maps an unknown variant of [ResponseInputAudioContent] to a value of type [T].
         *
         * An instance of [ResponseInputAudioContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponseInputAudioContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponseInputAudioContent>(ResponseInputAudioContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponseInputAudioContent {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<ResponseInputAudioUrl>())?.let {
                            ResponseInputAudioContent(responseInputAudioUrl = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseInputAudioFile>())?.let {
                            ResponseInputAudioContent(responseInputAudioFile = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> ResponseInputAudioContent(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<ResponseInputAudioContent>(ResponseInputAudioContent::class) {

        override fun serialize(
            value: ResponseInputAudioContent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.responseInputAudioUrl != null ->
                    generator.writeObject(value.responseInputAudioUrl)
                value.responseInputAudioFile != null ->
                    generator.writeObject(value.responseInputAudioFile)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ResponseInputAudioContent")
            }
        }
    }
}
