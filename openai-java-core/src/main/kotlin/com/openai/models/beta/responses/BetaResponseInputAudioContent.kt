// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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
@JsonDeserialize(using = BetaResponseInputAudioContent.Deserializer::class)
@JsonSerialize(using = BetaResponseInputAudioContent.Serializer::class)
class BetaResponseInputAudioContent
private constructor(
    private val betaResponseInputAudioUrl: BetaResponseInputAudioUrl? = null,
    private val betaResponseInputAudioFile: BetaResponseInputAudioFile? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun betaResponseInputAudioUrl(): Optional<BetaResponseInputAudioUrl> =
        Optional.ofNullable(betaResponseInputAudioUrl)

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun betaResponseInputAudioFile(): Optional<BetaResponseInputAudioFile> =
        Optional.ofNullable(betaResponseInputAudioFile)

    fun isBetaResponseInputAudioUrl(): Boolean = betaResponseInputAudioUrl != null

    fun isBetaResponseInputAudioFile(): Boolean = betaResponseInputAudioFile != null

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun asBetaResponseInputAudioUrl(): BetaResponseInputAudioUrl =
        betaResponseInputAudioUrl.getOrThrow("betaResponseInputAudioUrl")

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun asBetaResponseInputAudioFile(): BetaResponseInputAudioFile =
        betaResponseInputAudioFile.getOrThrow("betaResponseInputAudioFile")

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
     * Optional<String> result = betaResponseInputAudioContent.accept(new BetaResponseInputAudioContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitBetaResponseInputAudioUrl(BetaResponseInputAudioUrl betaResponseInputAudioUrl) {
     *         return Optional.of(betaResponseInputAudioUrl.toString());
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
            betaResponseInputAudioUrl != null ->
                visitor.visitBetaResponseInputAudioUrl(betaResponseInputAudioUrl)
            betaResponseInputAudioFile != null ->
                visitor.visitBetaResponseInputAudioFile(betaResponseInputAudioFile)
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
    fun validate(): BetaResponseInputAudioContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitBetaResponseInputAudioUrl(
                    betaResponseInputAudioUrl: BetaResponseInputAudioUrl
                ) {
                    betaResponseInputAudioUrl.validate()
                }

                override fun visitBetaResponseInputAudioFile(
                    betaResponseInputAudioFile: BetaResponseInputAudioFile
                ) {
                    betaResponseInputAudioFile.validate()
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
                override fun visitBetaResponseInputAudioUrl(
                    betaResponseInputAudioUrl: BetaResponseInputAudioUrl
                ) = betaResponseInputAudioUrl.validity()

                override fun visitBetaResponseInputAudioFile(
                    betaResponseInputAudioFile: BetaResponseInputAudioFile
                ) = betaResponseInputAudioFile.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseInputAudioContent &&
            betaResponseInputAudioUrl == other.betaResponseInputAudioUrl &&
            betaResponseInputAudioFile == other.betaResponseInputAudioFile &&
            (betaResponseInputAudioUrl != null ||
                betaResponseInputAudioFile != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (betaResponseInputAudioUrl == null && betaResponseInputAudioFile == null)
            Objects.hash(_json)
        else Objects.hash(betaResponseInputAudioUrl, betaResponseInputAudioFile)

    override fun toString(): String =
        when {
            betaResponseInputAudioUrl != null ->
                "BetaResponseInputAudioContent{betaResponseInputAudioUrl=$betaResponseInputAudioUrl}"
            betaResponseInputAudioFile != null ->
                "BetaResponseInputAudioContent{betaResponseInputAudioFile=$betaResponseInputAudioFile}"
            _json != null -> "BetaResponseInputAudioContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponseInputAudioContent")
        }

    companion object {

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofBetaResponseInputAudioUrl(betaResponseInputAudioUrl: BetaResponseInputAudioUrl) =
            BetaResponseInputAudioContent(betaResponseInputAudioUrl = betaResponseInputAudioUrl)

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofBetaResponseInputAudioFile(betaResponseInputAudioFile: BetaResponseInputAudioFile) =
            BetaResponseInputAudioContent(betaResponseInputAudioFile = betaResponseInputAudioFile)
    }

    /**
     * An interface that defines how to map each variant of [BetaResponseInputAudioContent] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitBetaResponseInputAudioUrl(
            betaResponseInputAudioUrl: BetaResponseInputAudioUrl
        ): T = unknown(JsonValue.from(betaResponseInputAudioUrl))

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitBetaResponseInputAudioFile(
            betaResponseInputAudioFile: BetaResponseInputAudioFile
        ): T = unknown(JsonValue.from(betaResponseInputAudioFile))

        /**
         * Maps an unknown variant of [BetaResponseInputAudioContent] to a value of type [T].
         *
         * An instance of [BetaResponseInputAudioContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponseInputAudioContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponseInputAudioContent>(BetaResponseInputAudioContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponseInputAudioContent {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputAudioUrl>())?.let {
                            BetaResponseInputAudioContent(
                                betaResponseInputAudioUrl = it,
                                _json = json,
                            )
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputAudioFile>())?.let {
                            BetaResponseInputAudioContent(
                                betaResponseInputAudioFile = it,
                                _json = json,
                            )
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> BetaResponseInputAudioContent(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponseInputAudioContent>(BetaResponseInputAudioContent::class) {

        override fun serialize(
            value: BetaResponseInputAudioContent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.betaResponseInputAudioUrl != null ->
                    generator.writeObject(value.betaResponseInputAudioUrl)
                value.betaResponseInputAudioFile != null ->
                    generator.writeObject(value.betaResponseInputAudioFile)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponseInputAudioContent")
            }
        }
    }
}
