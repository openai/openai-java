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

/** A piece of user-message content, including audio and video references. */
@JsonDeserialize(using = BetaResponseUserInputContent.Deserializer::class)
@JsonSerialize(using = BetaResponseUserInputContent.Serializer::class)
class BetaResponseUserInputContent
private constructor(
    private val inputText: BetaResponseInputTextContent? = null,
    private val inputImage: BetaResponseInputImageContent? = null,
    private val inputFile: BetaResponseInputFileContent? = null,
    private val inputAudioUrl: BetaResponseInputAudioUrl? = null,
    private val inputAudioFile: BetaResponseInputAudioFile? = null,
    private val clientVideoReference: BetaResponseClientVideoReference? = null,
    private val hostedVideoReference: BetaResponseHostedVideoReference? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input to the model. */
    fun inputText(): Optional<BetaResponseInputTextContent> = Optional.ofNullable(inputText)

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun inputImage(): Optional<BetaResponseInputImageContent> = Optional.ofNullable(inputImage)

    /** A file input to the model. */
    fun inputFile(): Optional<BetaResponseInputFileContent> = Optional.ofNullable(inputFile)

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun inputAudioUrl(): Optional<BetaResponseInputAudioUrl> = Optional.ofNullable(inputAudioUrl)

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun inputAudioFile(): Optional<BetaResponseInputAudioFile> = Optional.ofNullable(inputAudioFile)

    /** A video the client reads locally. */
    fun clientVideoReference(): Optional<BetaResponseClientVideoReference> =
        Optional.ofNullable(clientVideoReference)

    /** An uploaded video the server reads through the Files API. */
    fun hostedVideoReference(): Optional<BetaResponseHostedVideoReference> =
        Optional.ofNullable(hostedVideoReference)

    fun isInputText(): Boolean = inputText != null

    fun isInputImage(): Boolean = inputImage != null

    fun isInputFile(): Boolean = inputFile != null

    fun isInputAudioUrl(): Boolean = inputAudioUrl != null

    fun isInputAudioFile(): Boolean = inputAudioFile != null

    fun isClientVideoReference(): Boolean = clientVideoReference != null

    fun isHostedVideoReference(): Boolean = hostedVideoReference != null

    /** A text input to the model. */
    fun asInputText(): BetaResponseInputTextContent = inputText.getOrThrow("inputText")

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun asInputImage(): BetaResponseInputImageContent = inputImage.getOrThrow("inputImage")

    /** A file input to the model. */
    fun asInputFile(): BetaResponseInputFileContent = inputFile.getOrThrow("inputFile")

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun asInputAudioUrl(): BetaResponseInputAudioUrl = inputAudioUrl.getOrThrow("inputAudioUrl")

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun asInputAudioFile(): BetaResponseInputAudioFile = inputAudioFile.getOrThrow("inputAudioFile")

    /** A video the client reads locally. */
    fun asClientVideoReference(): BetaResponseClientVideoReference =
        clientVideoReference.getOrThrow("clientVideoReference")

    /** An uploaded video the server reads through the Files API. */
    fun asHostedVideoReference(): BetaResponseHostedVideoReference =
        hostedVideoReference.getOrThrow("hostedVideoReference")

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
     * Optional<String> result = betaResponseUserInputContent.accept(new BetaResponseUserInputContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitInputText(BetaResponseInputTextContent inputText) {
     *         return Optional.of(inputText.toString());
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
            inputText != null -> visitor.visitInputText(inputText)
            inputImage != null -> visitor.visitInputImage(inputImage)
            inputFile != null -> visitor.visitInputFile(inputFile)
            inputAudioUrl != null -> visitor.visitInputAudioUrl(inputAudioUrl)
            inputAudioFile != null -> visitor.visitInputAudioFile(inputAudioFile)
            clientVideoReference != null -> visitor.visitClientVideoReference(clientVideoReference)
            hostedVideoReference != null -> visitor.visitHostedVideoReference(hostedVideoReference)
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
    fun validate(): BetaResponseUserInputContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitInputText(inputText: BetaResponseInputTextContent) {
                    inputText.validate()
                }

                override fun visitInputImage(inputImage: BetaResponseInputImageContent) {
                    inputImage.validate()
                }

                override fun visitInputFile(inputFile: BetaResponseInputFileContent) {
                    inputFile.validate()
                }

                override fun visitInputAudioUrl(inputAudioUrl: BetaResponseInputAudioUrl) {
                    inputAudioUrl.validate()
                }

                override fun visitInputAudioFile(inputAudioFile: BetaResponseInputAudioFile) {
                    inputAudioFile.validate()
                }

                override fun visitClientVideoReference(
                    clientVideoReference: BetaResponseClientVideoReference
                ) {
                    clientVideoReference.validate()
                }

                override fun visitHostedVideoReference(
                    hostedVideoReference: BetaResponseHostedVideoReference
                ) {
                    hostedVideoReference.validate()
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
                override fun visitInputText(inputText: BetaResponseInputTextContent) =
                    inputText.validity()

                override fun visitInputImage(inputImage: BetaResponseInputImageContent) =
                    inputImage.validity()

                override fun visitInputFile(inputFile: BetaResponseInputFileContent) =
                    inputFile.validity()

                override fun visitInputAudioUrl(inputAudioUrl: BetaResponseInputAudioUrl) =
                    inputAudioUrl.validity()

                override fun visitInputAudioFile(inputAudioFile: BetaResponseInputAudioFile) =
                    inputAudioFile.validity()

                override fun visitClientVideoReference(
                    clientVideoReference: BetaResponseClientVideoReference
                ) = clientVideoReference.validity()

                override fun visitHostedVideoReference(
                    hostedVideoReference: BetaResponseHostedVideoReference
                ) = hostedVideoReference.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseUserInputContent &&
            inputText == other.inputText &&
            inputImage == other.inputImage &&
            inputFile == other.inputFile &&
            inputAudioUrl == other.inputAudioUrl &&
            inputAudioFile == other.inputAudioFile &&
            clientVideoReference == other.clientVideoReference &&
            hostedVideoReference == other.hostedVideoReference &&
            (inputText != null ||
                inputImage != null ||
                inputFile != null ||
                inputAudioUrl != null ||
                inputAudioFile != null ||
                clientVideoReference != null ||
                hostedVideoReference != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            inputText == null &&
                inputImage == null &&
                inputFile == null &&
                inputAudioUrl == null &&
                inputAudioFile == null &&
                clientVideoReference == null &&
                hostedVideoReference == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                inputText,
                inputImage,
                inputFile,
                inputAudioUrl,
                inputAudioFile,
                clientVideoReference,
                hostedVideoReference,
            )

    override fun toString(): String =
        when {
            inputText != null -> "BetaResponseUserInputContent{inputText=$inputText}"
            inputImage != null -> "BetaResponseUserInputContent{inputImage=$inputImage}"
            inputFile != null -> "BetaResponseUserInputContent{inputFile=$inputFile}"
            inputAudioUrl != null -> "BetaResponseUserInputContent{inputAudioUrl=$inputAudioUrl}"
            inputAudioFile != null -> "BetaResponseUserInputContent{inputAudioFile=$inputAudioFile}"
            clientVideoReference != null ->
                "BetaResponseUserInputContent{clientVideoReference=$clientVideoReference}"
            hostedVideoReference != null ->
                "BetaResponseUserInputContent{hostedVideoReference=$hostedVideoReference}"
            _json != null -> "BetaResponseUserInputContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponseUserInputContent")
        }

    companion object {

        /** A text input to the model. */
        @JvmStatic
        fun ofInputText(inputText: BetaResponseInputTextContent) =
            BetaResponseUserInputContent(inputText = inputText)

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        @JvmStatic
        fun ofInputImage(inputImage: BetaResponseInputImageContent) =
            BetaResponseUserInputContent(inputImage = inputImage)

        /** A file input to the model. */
        @JvmStatic
        fun ofInputFile(inputFile: BetaResponseInputFileContent) =
            BetaResponseUserInputContent(inputFile = inputFile)

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofInputAudioUrl(inputAudioUrl: BetaResponseInputAudioUrl) =
            BetaResponseUserInputContent(inputAudioUrl = inputAudioUrl)

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofInputAudioFile(inputAudioFile: BetaResponseInputAudioFile) =
            BetaResponseUserInputContent(inputAudioFile = inputAudioFile)

        /** A video the client reads locally. */
        @JvmStatic
        fun ofClientVideoReference(clientVideoReference: BetaResponseClientVideoReference) =
            BetaResponseUserInputContent(clientVideoReference = clientVideoReference)

        /** An uploaded video the server reads through the Files API. */
        @JvmStatic
        fun ofHostedVideoReference(hostedVideoReference: BetaResponseHostedVideoReference) =
            BetaResponseUserInputContent(hostedVideoReference = hostedVideoReference)
    }

    /**
     * An interface that defines how to map each variant of [BetaResponseUserInputContent] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** A text input to the model. */
        fun visitInputText(inputText: BetaResponseInputTextContent): T =
            unknown(JsonValue.from(inputText))

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        fun visitInputImage(inputImage: BetaResponseInputImageContent): T =
            unknown(JsonValue.from(inputImage))

        /** A file input to the model. */
        fun visitInputFile(inputFile: BetaResponseInputFileContent): T =
            unknown(JsonValue.from(inputFile))

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitInputAudioUrl(inputAudioUrl: BetaResponseInputAudioUrl): T =
            unknown(JsonValue.from(inputAudioUrl))

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitInputAudioFile(inputAudioFile: BetaResponseInputAudioFile): T =
            unknown(JsonValue.from(inputAudioFile))

        /** A video the client reads locally. */
        fun visitClientVideoReference(clientVideoReference: BetaResponseClientVideoReference): T =
            unknown(JsonValue.from(clientVideoReference))

        /** An uploaded video the server reads through the Files API. */
        fun visitHostedVideoReference(hostedVideoReference: BetaResponseHostedVideoReference): T =
            unknown(JsonValue.from(hostedVideoReference))

        /**
         * Maps an unknown variant of [BetaResponseUserInputContent] to a value of type [T].
         *
         * An instance of [BetaResponseUserInputContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponseUserInputContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponseUserInputContent>(BetaResponseUserInputContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponseUserInputContent {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputTextContent>())?.let {
                            BetaResponseUserInputContent(inputText = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputImageContent>())?.let {
                            BetaResponseUserInputContent(inputImage = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputFileContent>())?.let {
                            BetaResponseUserInputContent(inputFile = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputAudioUrl>())?.let {
                            BetaResponseUserInputContent(inputAudioUrl = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseInputAudioFile>())?.let {
                            BetaResponseUserInputContent(inputAudioFile = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseClientVideoReference>())
                            ?.let {
                                BetaResponseUserInputContent(
                                    clientVideoReference = it,
                                    _json = json,
                                )
                            },
                        tryDeserialize(node, jacksonTypeRef<BetaResponseHostedVideoReference>())
                            ?.let {
                                BetaResponseUserInputContent(
                                    hostedVideoReference = it,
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
                0 -> BetaResponseUserInputContent(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponseUserInputContent>(BetaResponseUserInputContent::class) {

        override fun serialize(
            value: BetaResponseUserInputContent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.inputText != null -> generator.writeObject(value.inputText)
                value.inputImage != null -> generator.writeObject(value.inputImage)
                value.inputFile != null -> generator.writeObject(value.inputFile)
                value.inputAudioUrl != null -> generator.writeObject(value.inputAudioUrl)
                value.inputAudioFile != null -> generator.writeObject(value.inputAudioFile)
                value.clientVideoReference != null ->
                    generator.writeObject(value.clientVideoReference)
                value.hostedVideoReference != null ->
                    generator.writeObject(value.hostedVideoReference)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponseUserInputContent")
            }
        }
    }
}
