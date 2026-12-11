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

/** A piece of user-message content, including audio and video references. */
@JsonDeserialize(using = ResponseUserInputContent.Deserializer::class)
@JsonSerialize(using = ResponseUserInputContent.Serializer::class)
class ResponseUserInputContent
private constructor(
    private val inputText: ResponseInputTextContent? = null,
    private val inputImage: ResponseInputImageContent? = null,
    private val inputFile: ResponseInputFileContent? = null,
    private val inputAudioUrl: ResponseInputAudioUrl? = null,
    private val inputAudioFile: ResponseInputAudioFile? = null,
    private val clientVideoReference: ResponseClientVideoReference? = null,
    private val hostedVideoReference: ResponseHostedVideoReference? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input to the model. */
    fun inputText(): Optional<ResponseInputTextContent> = Optional.ofNullable(inputText)

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun inputImage(): Optional<ResponseInputImageContent> = Optional.ofNullable(inputImage)

    /** A file input to the model. */
    fun inputFile(): Optional<ResponseInputFileContent> = Optional.ofNullable(inputFile)

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun inputAudioUrl(): Optional<ResponseInputAudioUrl> = Optional.ofNullable(inputAudioUrl)

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun inputAudioFile(): Optional<ResponseInputAudioFile> = Optional.ofNullable(inputAudioFile)

    /** A video the client reads locally. */
    fun clientVideoReference(): Optional<ResponseClientVideoReference> =
        Optional.ofNullable(clientVideoReference)

    /** An uploaded video the server reads through the Files API. */
    fun hostedVideoReference(): Optional<ResponseHostedVideoReference> =
        Optional.ofNullable(hostedVideoReference)

    fun isInputText(): Boolean = inputText != null

    fun isInputImage(): Boolean = inputImage != null

    fun isInputFile(): Boolean = inputFile != null

    fun isInputAudioUrl(): Boolean = inputAudioUrl != null

    fun isInputAudioFile(): Boolean = inputAudioFile != null

    fun isClientVideoReference(): Boolean = clientVideoReference != null

    fun isHostedVideoReference(): Boolean = hostedVideoReference != null

    /** A text input to the model. */
    fun asInputText(): ResponseInputTextContent = inputText.getOrThrow("inputText")

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun asInputImage(): ResponseInputImageContent = inputImage.getOrThrow("inputImage")

    /** A file input to the model. */
    fun asInputFile(): ResponseInputFileContent = inputFile.getOrThrow("inputFile")

    /**
     * An audio input in a user message, supplied as a base64 data URL. The complete clip must be at
     * most 20 minutes and its data URL at most 50 MiB, including the prefix and base64 payload.
     * Remote URLs are not supported. Container formats may omit `format`; raw PCM requires it.
     */
    fun asInputAudioUrl(): ResponseInputAudioUrl = inputAudioUrl.getOrThrow("inputAudioUrl")

    /**
     * An audio input in a user message, supplied through the Files API. The uploaded file must be
     * at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a, .webm,
     * .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM requires it.
     */
    fun asInputAudioFile(): ResponseInputAudioFile = inputAudioFile.getOrThrow("inputAudioFile")

    /** A video the client reads locally. */
    fun asClientVideoReference(): ResponseClientVideoReference =
        clientVideoReference.getOrThrow("clientVideoReference")

    /** An uploaded video the server reads through the Files API. */
    fun asHostedVideoReference(): ResponseHostedVideoReference =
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
     * Optional<String> result = responseUserInputContent.accept(new ResponseUserInputContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitInputText(ResponseInputTextContent inputText) {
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
    fun validate(): ResponseUserInputContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitInputText(inputText: ResponseInputTextContent) {
                    inputText.validate()
                }

                override fun visitInputImage(inputImage: ResponseInputImageContent) {
                    inputImage.validate()
                }

                override fun visitInputFile(inputFile: ResponseInputFileContent) {
                    inputFile.validate()
                }

                override fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) {
                    inputAudioUrl.validate()
                }

                override fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile) {
                    inputAudioFile.validate()
                }

                override fun visitClientVideoReference(
                    clientVideoReference: ResponseClientVideoReference
                ) {
                    clientVideoReference.validate()
                }

                override fun visitHostedVideoReference(
                    hostedVideoReference: ResponseHostedVideoReference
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
                override fun visitInputText(inputText: ResponseInputTextContent) =
                    inputText.validity()

                override fun visitInputImage(inputImage: ResponseInputImageContent) =
                    inputImage.validity()

                override fun visitInputFile(inputFile: ResponseInputFileContent) =
                    inputFile.validity()

                override fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) =
                    inputAudioUrl.validity()

                override fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile) =
                    inputAudioFile.validity()

                override fun visitClientVideoReference(
                    clientVideoReference: ResponseClientVideoReference
                ) = clientVideoReference.validity()

                override fun visitHostedVideoReference(
                    hostedVideoReference: ResponseHostedVideoReference
                ) = hostedVideoReference.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseUserInputContent &&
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
            inputText != null -> "ResponseUserInputContent{inputText=$inputText}"
            inputImage != null -> "ResponseUserInputContent{inputImage=$inputImage}"
            inputFile != null -> "ResponseUserInputContent{inputFile=$inputFile}"
            inputAudioUrl != null -> "ResponseUserInputContent{inputAudioUrl=$inputAudioUrl}"
            inputAudioFile != null -> "ResponseUserInputContent{inputAudioFile=$inputAudioFile}"
            clientVideoReference != null ->
                "ResponseUserInputContent{clientVideoReference=$clientVideoReference}"
            hostedVideoReference != null ->
                "ResponseUserInputContent{hostedVideoReference=$hostedVideoReference}"
            _json != null -> "ResponseUserInputContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponseUserInputContent")
        }

    companion object {

        /** A text input to the model. */
        @JvmStatic
        fun ofInputText(inputText: ResponseInputTextContent) =
            ResponseUserInputContent(inputText = inputText)

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        @JvmStatic
        fun ofInputImage(inputImage: ResponseInputImageContent) =
            ResponseUserInputContent(inputImage = inputImage)

        /** A file input to the model. */
        @JvmStatic
        fun ofInputFile(inputFile: ResponseInputFileContent) =
            ResponseUserInputContent(inputFile = inputFile)

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl) =
            ResponseUserInputContent(inputAudioUrl = inputAudioUrl)

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        @JvmStatic
        fun ofInputAudioFile(inputAudioFile: ResponseInputAudioFile) =
            ResponseUserInputContent(inputAudioFile = inputAudioFile)

        /** A video the client reads locally. */
        @JvmStatic
        fun ofClientVideoReference(clientVideoReference: ResponseClientVideoReference) =
            ResponseUserInputContent(clientVideoReference = clientVideoReference)

        /** An uploaded video the server reads through the Files API. */
        @JvmStatic
        fun ofHostedVideoReference(hostedVideoReference: ResponseHostedVideoReference) =
            ResponseUserInputContent(hostedVideoReference = hostedVideoReference)
    }

    /**
     * An interface that defines how to map each variant of [ResponseUserInputContent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** A text input to the model. */
        fun visitInputText(inputText: ResponseInputTextContent): T =
            unknown(JsonValue.from(inputText))

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        fun visitInputImage(inputImage: ResponseInputImageContent): T =
            unknown(JsonValue.from(inputImage))

        /** A file input to the model. */
        fun visitInputFile(inputFile: ResponseInputFileContent): T =
            unknown(JsonValue.from(inputFile))

        /**
         * An audio input in a user message, supplied as a base64 data URL. The complete clip must
         * be at most 20 minutes and its data URL at most 50 MiB, including the prefix and base64
         * payload. Remote URLs are not supported. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitInputAudioUrl(inputAudioUrl: ResponseInputAudioUrl): T =
            unknown(JsonValue.from(inputAudioUrl))

        /**
         * An audio input in a user message, supplied through the Files API. The uploaded file must
         * be at most 100 MiB and the complete clip at most 20 minutes. Use a .wav, .mp3, .m4a,
         * .webm, .ogg, or .pcm filename extension. Container formats may omit `format`; raw PCM
         * requires it.
         */
        fun visitInputAudioFile(inputAudioFile: ResponseInputAudioFile): T =
            unknown(JsonValue.from(inputAudioFile))

        /** A video the client reads locally. */
        fun visitClientVideoReference(clientVideoReference: ResponseClientVideoReference): T =
            unknown(JsonValue.from(clientVideoReference))

        /** An uploaded video the server reads through the Files API. */
        fun visitHostedVideoReference(hostedVideoReference: ResponseHostedVideoReference): T =
            unknown(JsonValue.from(hostedVideoReference))

        /**
         * Maps an unknown variant of [ResponseUserInputContent] to a value of type [T].
         *
         * An instance of [ResponseUserInputContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponseUserInputContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponseUserInputContent>(ResponseUserInputContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponseUserInputContent {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<ResponseInputTextContent>())?.let {
                            ResponseUserInputContent(inputText = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseInputImageContent>())?.let {
                            ResponseUserInputContent(inputImage = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseInputFileContent>())?.let {
                            ResponseUserInputContent(inputFile = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseInputAudioUrl>())?.let {
                            ResponseUserInputContent(inputAudioUrl = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseInputAudioFile>())?.let {
                            ResponseUserInputContent(inputAudioFile = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseClientVideoReference>())?.let {
                            ResponseUserInputContent(clientVideoReference = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponseHostedVideoReference>())?.let {
                            ResponseUserInputContent(hostedVideoReference = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> ResponseUserInputContent(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<ResponseUserInputContent>(ResponseUserInputContent::class) {

        override fun serialize(
            value: ResponseUserInputContent,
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
                else -> throw IllegalStateException("Invalid ResponseUserInputContent")
            }
        }
    }
}
