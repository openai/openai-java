// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.images

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonValue
import com.openai.core.MultipartField
import com.openai.core.Params
import com.openai.core.checkRequired
import com.openai.core.getOrThrow
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.io.InputStream
import java.nio.file.Path
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.io.path.inputStream
import kotlin.io.path.name
import kotlin.jvm.optionals.getOrNull

/**
 * Creates an edited or extended image given one or more source images and a prompt. This endpoint
 * supports GPT Image models.
 */
class ImageEditParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The image(s) to edit. Must be a supported image file or an array of images.
     *
     * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
     * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
     * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a `png`,
     * `webp`, or `jpg` file less than 50MB. You can provide up to 16 images. `chatgpt-image-latest`
     * follows the same input constraints as GPT image models.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun image(): Image = body.image()

    /**
     * A text description of the desired image(s). The maximum length is 32000 characters for the
     * GPT image models.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun prompt(): String = body.prompt()

    /**
     * Allows to set transparency for the background of the generated image(s). Must be one of
     * `transparent`, `opaque`, or `auto` (default value). When `auto` is used, the model will
     * automatically determine the best background for the image.
     *
     * `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`, including their `2026-09-08` snapshots,
     * support `opaque` and `transparent` backgrounds. Transparent backgrounds are available for
     * supported GPT Image models. For `gpt-image-2` and `gpt-image-2-2026-04-21`, this support is
     * in preview. When using `transparent`, set the output format to `png` or `webp`.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun background(): Optional<Background> = body.background()

    /**
     * Computation spent planning the image, independently of rendering quality. Uses the image
     * model's configured default when omitted. For SVG output, controls the reference image,
     * independently of the SVG author's reasoning.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun complexity(): Optional<Complexity> = body.complexity()

    /**
     * Number of frames for GIF output. Accepts integers from 2 through 16. Defaults to 9 when
     * omitted. Only supported with output_format=gif. The requested size must satisfy the selected
     * model's GIF size limits. GIF output does not support streaming, partial images, masks, or
     * custom output compression. Requires access to the GIF preview for the selected model.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun frameCount(): Optional<Long> = body.frameCount()

    /**
     * Requested delay per GIF frame, in milliseconds. Defaults to 200 when omitted. GIF output
     * rounds to the nearest 10 ms and caps the encoded delay at 655,350 ms per frame. Only
     * supported with output_format=gif.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun frameDurationMs(): Optional<Long> = body.frameDurationMs()

    /**
     * Control how much effort the model will exert to match the style and features, especially
     * facial features, of input images. Supports `high` and `low` on `gpt-image-1.5`;
     * `gpt-image-1-mini` supports only `low`. For `gpt-image-2`, omit this parameter. Defaults to
     * `low` on supported models.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inputFidelity(): Optional<InputFidelity> = body.inputFidelity()

    /**
     * A transparent PNG overlaid on the first image to guide the edit. Must match that image's
     * dimensions after orientation and contain transparent pixels. Supports GPT Image 2.5. Cannot
     * be combined with mask.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun markup(): Optional<InputStream> = body.markup()

    /**
     * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate where
     * `image` should be edited. If there are multiple images provided, the mask will be applied on
     * the first image. Must be a valid PNG file, less than 4MB, and have the same dimensions as
     * `image`.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mask(): Optional<InputStream> = body.mask()

    /**
     * The GPT image model to use for image editing (`gpt-image-1-mini`, `gpt-image-1.5`,
     * `gpt-image-2`, `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
     * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`, `gpt-image-2.5-flare-2026-09-08`,
     * `gpt-image-2.6-sunburst`, `gpt-image-2.6-flare`, or `chatgpt-image-latest`).
     *
     * `gpt-image-1` was shut down on October 23, 2026. Use `gpt-image-2.5-sunburst` or
     * `gpt-image-2.5-flare` instead.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<ImageModel> = body.model()

    /**
     * Controls content filtering for GPT Image edits. Use `auto` for standard filtering or `low`
     * for less restrictive filtering.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun moderation(): Optional<Moderation> = body.moderation()

    /**
     * The number of images to generate. Must be between 1 and 10.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun n(): Optional<Long> = body.n()

    /**
     * The compression level (0-100%) for the generated images. This parameter is only supported for
     * the GPT image models with the `webp` or `jpeg` output formats, and defaults to 100.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outputCompression(): Optional<Long> = body.outputCompression()

    /**
     * The format in which the generated images are returned. This parameter is only supported for
     * the GPT image models. The default value is `png`. SVG output requires a supported image model
     * and project access.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outputFormat(): Optional<OutputFormat> = body.outputFormat()

    /**
     * The number of partial images to generate. This parameter is used for streaming responses that
     * return partial images. Value must be between 0 and 3. When set to 0, the response will be a
     * single image sent in one streaming event.
     *
     * Note that the final image may be sent before the full number of partial images are generated
     * if the full image is generated more quickly.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun partialImages(): Optional<Long> = body.partialImages()

    /**
     * The quality of the image that will be generated for GPT image models. The GPT image models
     * support `low`, `medium`, and `high`. `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`,
     * including their `2026-09-08` snapshots, also support `xhigh` and `max`. Defaults to `auto`.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun quality(): Optional<Quality> = body.quality()

    /**
     * Legacy response format parameter for retired image models. Unsupported for GPT image models,
     * which always return base64-encoded images.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    @Deprecated("deprecated") fun responseFormat(): Optional<ResponseFormat> = body.responseFormat()

    /**
     * A stable identifier for an end user in your organization, used for safety monitoring and
     * abuse detection. Hash a username or email address to avoid sending identifying information. A
     * non-empty value takes precedence over the deprecated `user` parameter. If omitted, null, or
     * empty, the API uses `user` when available.
     * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun safetyIdentifier(): Optional<String> = body.safetyIdentifier()

    /**
     * The size of the generated images. Defaults to `auto`. For `gpt-image-2`,
     * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
     * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`, arbitrary resolutions are
     * supported as `WIDTHxHEIGHT` strings, for example `1536x864`. Width and height must both be
     * divisible by 16 and the requested aspect ratio must be between 1:3 and 3:1. Resolutions above
     * `2560x1440` are experimental, and the maximum supported resolution is `3840x2160`. The
     * requested size must also satisfy the model's current pixel and edge limits. The standard
     * sizes `1024x1024`, `1536x1024`, and `1024x1536` are supported by the GPT image models; `auto`
     * is supported for models that allow automatic sizing.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun size(): Optional<Size> = body.size()

    /**
     * Selects the author model and reasoning effort for `output_format=svg`. Supply `svg.model`
     * when SVG model selection is enabled. Otherwise, omit this object. SVG output requires `n=1`
     * and cannot use streaming, partial images, or output compression. Use multipart fields such as
     * `svg[model]`.
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun svg(): Optional<Svg> = body.svg()

    /**
     * Deprecated: use `safety_identifier` instead. This parameter remains accepted for backward
     * compatibility and is used when `safety_identifier` is omitted, null, or empty.
     * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
     *
     * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    @Deprecated("deprecated") fun user(): Optional<String> = body.user()

    /**
     * Returns the raw multipart value of [image].
     *
     * Unlike [image], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _image(): MultipartField<Image> = body._image()

    /**
     * Returns the raw multipart value of [prompt].
     *
     * Unlike [prompt], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _prompt(): MultipartField<String> = body._prompt()

    /**
     * Returns the raw multipart value of [background].
     *
     * Unlike [background], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _background(): MultipartField<Background> = body._background()

    /**
     * Returns the raw multipart value of [complexity].
     *
     * Unlike [complexity], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _complexity(): MultipartField<Complexity> = body._complexity()

    /**
     * Returns the raw multipart value of [frameCount].
     *
     * Unlike [frameCount], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _frameCount(): MultipartField<Long> = body._frameCount()

    /**
     * Returns the raw multipart value of [frameDurationMs].
     *
     * Unlike [frameDurationMs], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _frameDurationMs(): MultipartField<Long> = body._frameDurationMs()

    /**
     * Returns the raw multipart value of [inputFidelity].
     *
     * Unlike [inputFidelity], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _inputFidelity(): MultipartField<InputFidelity> = body._inputFidelity()

    /**
     * Returns the raw multipart value of [markup].
     *
     * Unlike [markup], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _markup(): MultipartField<InputStream> = body._markup()

    /**
     * Returns the raw multipart value of [mask].
     *
     * Unlike [mask], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _mask(): MultipartField<InputStream> = body._mask()

    /**
     * Returns the raw multipart value of [model].
     *
     * Unlike [model], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _model(): MultipartField<ImageModel> = body._model()

    /**
     * Returns the raw multipart value of [moderation].
     *
     * Unlike [moderation], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _moderation(): MultipartField<Moderation> = body._moderation()

    /**
     * Returns the raw multipart value of [n].
     *
     * Unlike [n], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _n(): MultipartField<Long> = body._n()

    /**
     * Returns the raw multipart value of [outputCompression].
     *
     * Unlike [outputCompression], this method doesn't throw if the multipart field has an
     * unexpected type.
     */
    fun _outputCompression(): MultipartField<Long> = body._outputCompression()

    /**
     * Returns the raw multipart value of [outputFormat].
     *
     * Unlike [outputFormat], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _outputFormat(): MultipartField<OutputFormat> = body._outputFormat()

    /**
     * Returns the raw multipart value of [partialImages].
     *
     * Unlike [partialImages], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _partialImages(): MultipartField<Long> = body._partialImages()

    /**
     * Returns the raw multipart value of [quality].
     *
     * Unlike [quality], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _quality(): MultipartField<Quality> = body._quality()

    /**
     * Returns the raw multipart value of [responseFormat].
     *
     * Unlike [responseFormat], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    @Deprecated("deprecated")
    fun _responseFormat(): MultipartField<ResponseFormat> = body._responseFormat()

    /**
     * Returns the raw multipart value of [safetyIdentifier].
     *
     * Unlike [safetyIdentifier], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _safetyIdentifier(): MultipartField<String> = body._safetyIdentifier()

    /**
     * Returns the raw multipart value of [size].
     *
     * Unlike [size], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _size(): MultipartField<Size> = body._size()

    /**
     * Returns the raw multipart value of [svg].
     *
     * Unlike [svg], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _svg(): MultipartField<Svg> = body._svg()

    /**
     * Returns the raw multipart value of [user].
     *
     * Unlike [user], this method doesn't throw if the multipart field has an unexpected type.
     */
    @Deprecated("deprecated") fun _user(): MultipartField<String> = body._user()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ImageEditParams].
         *
         * The following fields are required:
         * ```java
         * .image()
         * .prompt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ImageEditParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(imageEditParams: ImageEditParams) = apply {
            body = imageEditParams.body.toBuilder()
            additionalHeaders = imageEditParams.additionalHeaders.toBuilder()
            additionalQueryParams = imageEditParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [image]
         * - [prompt]
         * - [background]
         * - [complexity]
         * - [frameCount]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The image(s) to edit. Must be a supported image file or an array of images.
         *
         * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a
         * `png`, `webp`, or `jpg` file less than 50MB. You can provide up to 16 images.
         * `chatgpt-image-latest` follows the same input constraints as GPT image models.
         */
        fun image(image: Image) = apply { body.image(image) }

        /**
         * Sets [Builder.image] to an arbitrary multipart value.
         *
         * You should usually call [Builder.image] with a well-typed [Image] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: MultipartField<Image>) = apply { body.image(image) }

        /** Alias for calling [image] with `Image.ofInputStream(inputStream)`. */
        fun image(inputStream: InputStream) = apply { body.image(inputStream) }

        /**
         * The image(s) to edit. Must be a supported image file or an array of images.
         *
         * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a
         * `png`, `webp`, or `jpg` file less than 50MB. You can provide up to 16 images.
         * `chatgpt-image-latest` follows the same input constraints as GPT image models.
         */
        fun image(inputStream: ByteArray) = apply { body.image(inputStream) }

        /**
         * The image(s) to edit. Must be a supported image file or an array of images.
         *
         * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a
         * `png`, `webp`, or `jpg` file less than 50MB. You can provide up to 16 images.
         * `chatgpt-image-latest` follows the same input constraints as GPT image models.
         */
        fun image(path: Path) = apply { body.image(path) }

        /** Alias for calling [image] with `Image.ofInputStreams(inputStreams)`. */
        fun imageOfInputStreams(inputStreams: List<InputStream>) = apply {
            body.imageOfInputStreams(inputStreams)
        }

        /**
         * A text description of the desired image(s). The maximum length is 32000 characters for
         * the GPT image models.
         */
        fun prompt(prompt: String) = apply { body.prompt(prompt) }

        /**
         * Sets [Builder.prompt] to an arbitrary multipart value.
         *
         * You should usually call [Builder.prompt] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun prompt(prompt: MultipartField<String>) = apply { body.prompt(prompt) }

        /**
         * Allows to set transparency for the background of the generated image(s). Must be one of
         * `transparent`, `opaque`, or `auto` (default value). When `auto` is used, the model will
         * automatically determine the best background for the image.
         *
         * `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`, including their `2026-09-08`
         * snapshots, support `opaque` and `transparent` backgrounds. Transparent backgrounds are
         * available for supported GPT Image models. For `gpt-image-2` and `gpt-image-2-2026-04-21`,
         * this support is in preview. When using `transparent`, set the output format to `png` or
         * `webp`.
         */
        fun background(background: Background?) = apply { body.background(background) }

        /** Alias for calling [Builder.background] with `background.orElse(null)`. */
        fun background(background: Optional<Background>) = background(background.getOrNull())

        /**
         * Sets [Builder.background] to an arbitrary multipart value.
         *
         * You should usually call [Builder.background] with a well-typed [Background] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun background(background: MultipartField<Background>) = apply {
            body.background(background)
        }

        /**
         * Computation spent planning the image, independently of rendering quality. Uses the image
         * model's configured default when omitted. For SVG output, controls the reference image,
         * independently of the SVG author's reasoning.
         */
        fun complexity(complexity: Complexity?) = apply { body.complexity(complexity) }

        /** Alias for calling [Builder.complexity] with `complexity.orElse(null)`. */
        fun complexity(complexity: Optional<Complexity>) = complexity(complexity.getOrNull())

        /**
         * Sets [Builder.complexity] to an arbitrary multipart value.
         *
         * You should usually call [Builder.complexity] with a well-typed [Complexity] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun complexity(complexity: MultipartField<Complexity>) = apply {
            body.complexity(complexity)
        }

        /**
         * Number of frames for GIF output. Accepts integers from 2 through 16. Defaults to 9 when
         * omitted. Only supported with output_format=gif. The requested size must satisfy the
         * selected model's GIF size limits. GIF output does not support streaming, partial images,
         * masks, or custom output compression. Requires access to the GIF preview for the selected
         * model.
         */
        fun frameCount(frameCount: Long?) = apply { body.frameCount(frameCount) }

        /**
         * Alias for [Builder.frameCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun frameCount(frameCount: Long) = frameCount(frameCount as Long?)

        /** Alias for calling [Builder.frameCount] with `frameCount.orElse(null)`. */
        fun frameCount(frameCount: Optional<Long>) = frameCount(frameCount.getOrNull())

        /**
         * Sets [Builder.frameCount] to an arbitrary multipart value.
         *
         * You should usually call [Builder.frameCount] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun frameCount(frameCount: MultipartField<Long>) = apply { body.frameCount(frameCount) }

        /**
         * Requested delay per GIF frame, in milliseconds. Defaults to 200 when omitted. GIF output
         * rounds to the nearest 10 ms and caps the encoded delay at 655,350 ms per frame. Only
         * supported with output_format=gif.
         */
        fun frameDurationMs(frameDurationMs: Long?) = apply {
            body.frameDurationMs(frameDurationMs)
        }

        /**
         * Alias for [Builder.frameDurationMs].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun frameDurationMs(frameDurationMs: Long) = frameDurationMs(frameDurationMs as Long?)

        /** Alias for calling [Builder.frameDurationMs] with `frameDurationMs.orElse(null)`. */
        fun frameDurationMs(frameDurationMs: Optional<Long>) =
            frameDurationMs(frameDurationMs.getOrNull())

        /**
         * Sets [Builder.frameDurationMs] to an arbitrary multipart value.
         *
         * You should usually call [Builder.frameDurationMs] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun frameDurationMs(frameDurationMs: MultipartField<Long>) = apply {
            body.frameDurationMs(frameDurationMs)
        }

        /**
         * Control how much effort the model will exert to match the style and features, especially
         * facial features, of input images. Supports `high` and `low` on `gpt-image-1.5`;
         * `gpt-image-1-mini` supports only `low`. For `gpt-image-2`, omit this parameter. Defaults
         * to `low` on supported models.
         */
        fun inputFidelity(inputFidelity: InputFidelity?) = apply {
            body.inputFidelity(inputFidelity)
        }

        /** Alias for calling [Builder.inputFidelity] with `inputFidelity.orElse(null)`. */
        fun inputFidelity(inputFidelity: Optional<InputFidelity>) =
            inputFidelity(inputFidelity.getOrNull())

        /**
         * Sets [Builder.inputFidelity] to an arbitrary multipart value.
         *
         * You should usually call [Builder.inputFidelity] with a well-typed [InputFidelity] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inputFidelity(inputFidelity: MultipartField<InputFidelity>) = apply {
            body.inputFidelity(inputFidelity)
        }

        /**
         * A transparent PNG overlaid on the first image to guide the edit. Must match that image's
         * dimensions after orientation and contain transparent pixels. Supports GPT Image 2.5.
         * Cannot be combined with mask.
         */
        fun markup(markup: InputStream) = apply { body.markup(markup) }

        /**
         * Sets [Builder.markup] to an arbitrary multipart value.
         *
         * You should usually call [Builder.markup] with a well-typed [InputStream] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun markup(markup: MultipartField<InputStream>) = apply { body.markup(markup) }

        /**
         * A transparent PNG overlaid on the first image to guide the edit. Must match that image's
         * dimensions after orientation and contain transparent pixels. Supports GPT Image 2.5.
         * Cannot be combined with mask.
         */
        fun markup(markup: ByteArray) = apply { body.markup(markup) }

        /**
         * A transparent PNG overlaid on the first image to guide the edit. Must match that image's
         * dimensions after orientation and contain transparent pixels. Supports GPT Image 2.5.
         * Cannot be combined with mask.
         */
        fun markup(path: Path) = apply { body.markup(path) }

        /**
         * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
         * where `image` should be edited. If there are multiple images provided, the mask will be
         * applied on the first image. Must be a valid PNG file, less than 4MB, and have the same
         * dimensions as `image`.
         */
        fun mask(mask: InputStream) = apply { body.mask(mask) }

        /**
         * Sets [Builder.mask] to an arbitrary multipart value.
         *
         * You should usually call [Builder.mask] with a well-typed [InputStream] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mask(mask: MultipartField<InputStream>) = apply { body.mask(mask) }

        /**
         * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
         * where `image` should be edited. If there are multiple images provided, the mask will be
         * applied on the first image. Must be a valid PNG file, less than 4MB, and have the same
         * dimensions as `image`.
         */
        fun mask(mask: ByteArray) = apply { body.mask(mask) }

        /**
         * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
         * where `image` should be edited. If there are multiple images provided, the mask will be
         * applied on the first image. Must be a valid PNG file, less than 4MB, and have the same
         * dimensions as `image`.
         */
        fun mask(path: Path) = apply { body.mask(path) }

        /**
         * The GPT image model to use for image editing (`gpt-image-1-mini`, `gpt-image-1.5`,
         * `gpt-image-2`, `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
         * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`,
         * `gpt-image-2.5-flare-2026-09-08`, `gpt-image-2.6-sunburst`, `gpt-image-2.6-flare`, or
         * `chatgpt-image-latest`).
         *
         * `gpt-image-1` was shut down on October 23, 2026. Use `gpt-image-2.5-sunburst` or
         * `gpt-image-2.5-flare` instead.
         */
        fun model(model: ImageModel?) = apply { body.model(model) }

        /** Alias for calling [Builder.model] with `model.orElse(null)`. */
        fun model(model: Optional<ImageModel>) = model(model.getOrNull())

        /**
         * Sets [Builder.model] to an arbitrary multipart value.
         *
         * You should usually call [Builder.model] with a well-typed [ImageModel] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun model(model: MultipartField<ImageModel>) = apply { body.model(model) }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [ImageModel] constant instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = apply { body.model(value) }

        /**
         * Controls content filtering for GPT Image edits. Use `auto` for standard filtering or
         * `low` for less restrictive filtering.
         */
        fun moderation(moderation: Moderation) = apply { body.moderation(moderation) }

        /**
         * Sets [Builder.moderation] to an arbitrary multipart value.
         *
         * You should usually call [Builder.moderation] with a well-typed [Moderation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun moderation(moderation: MultipartField<Moderation>) = apply {
            body.moderation(moderation)
        }

        /** The number of images to generate. Must be between 1 and 10. */
        fun n(n: Long?) = apply { body.n(n) }

        /**
         * Alias for [Builder.n].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun n(n: Long) = n(n as Long?)

        /** Alias for calling [Builder.n] with `n.orElse(null)`. */
        fun n(n: Optional<Long>) = n(n.getOrNull())

        /**
         * Sets [Builder.n] to an arbitrary multipart value.
         *
         * You should usually call [Builder.n] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun n(n: MultipartField<Long>) = apply { body.n(n) }

        /**
         * The compression level (0-100%) for the generated images. This parameter is only supported
         * for the GPT image models with the `webp` or `jpeg` output formats, and defaults to 100.
         */
        fun outputCompression(outputCompression: Long?) = apply {
            body.outputCompression(outputCompression)
        }

        /**
         * Alias for [Builder.outputCompression].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun outputCompression(outputCompression: Long) =
            outputCompression(outputCompression as Long?)

        /** Alias for calling [Builder.outputCompression] with `outputCompression.orElse(null)`. */
        fun outputCompression(outputCompression: Optional<Long>) =
            outputCompression(outputCompression.getOrNull())

        /**
         * Sets [Builder.outputCompression] to an arbitrary multipart value.
         *
         * You should usually call [Builder.outputCompression] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputCompression(outputCompression: MultipartField<Long>) = apply {
            body.outputCompression(outputCompression)
        }

        /**
         * The format in which the generated images are returned. This parameter is only supported
         * for the GPT image models. The default value is `png`. SVG output requires a supported
         * image model and project access.
         */
        fun outputFormat(outputFormat: OutputFormat?) = apply { body.outputFormat(outputFormat) }

        /** Alias for calling [Builder.outputFormat] with `outputFormat.orElse(null)`. */
        fun outputFormat(outputFormat: Optional<OutputFormat>) =
            outputFormat(outputFormat.getOrNull())

        /**
         * Sets [Builder.outputFormat] to an arbitrary multipart value.
         *
         * You should usually call [Builder.outputFormat] with a well-typed [OutputFormat] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputFormat(outputFormat: MultipartField<OutputFormat>) = apply {
            body.outputFormat(outputFormat)
        }

        /**
         * The number of partial images to generate. This parameter is used for streaming responses
         * that return partial images. Value must be between 0 and 3. When set to 0, the response
         * will be a single image sent in one streaming event.
         *
         * Note that the final image may be sent before the full number of partial images are
         * generated if the full image is generated more quickly.
         */
        fun partialImages(partialImages: Long?) = apply { body.partialImages(partialImages) }

        /**
         * Alias for [Builder.partialImages].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun partialImages(partialImages: Long) = partialImages(partialImages as Long?)

        /** Alias for calling [Builder.partialImages] with `partialImages.orElse(null)`. */
        fun partialImages(partialImages: Optional<Long>) = partialImages(partialImages.getOrNull())

        /**
         * Sets [Builder.partialImages] to an arbitrary multipart value.
         *
         * You should usually call [Builder.partialImages] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun partialImages(partialImages: MultipartField<Long>) = apply {
            body.partialImages(partialImages)
        }

        /**
         * The quality of the image that will be generated for GPT image models. The GPT image
         * models support `low`, `medium`, and `high`. `gpt-image-2.5-sunburst` and
         * `gpt-image-2.5-flare`, including their `2026-09-08` snapshots, also support `xhigh` and
         * `max`. Defaults to `auto`.
         */
        fun quality(quality: Quality?) = apply { body.quality(quality) }

        /** Alias for calling [Builder.quality] with `quality.orElse(null)`. */
        fun quality(quality: Optional<Quality>) = quality(quality.getOrNull())

        /**
         * Sets [Builder.quality] to an arbitrary multipart value.
         *
         * You should usually call [Builder.quality] with a well-typed [Quality] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun quality(quality: MultipartField<Quality>) = apply { body.quality(quality) }

        /**
         * Legacy response format parameter for retired image models. Unsupported for GPT image
         * models, which always return base64-encoded images.
         */
        @Deprecated("deprecated")
        fun responseFormat(responseFormat: ResponseFormat?) = apply {
            body.responseFormat(responseFormat)
        }

        /** Alias for calling [Builder.responseFormat] with `responseFormat.orElse(null)`. */
        @Deprecated("deprecated")
        fun responseFormat(responseFormat: Optional<ResponseFormat>) =
            responseFormat(responseFormat.getOrNull())

        /**
         * Sets [Builder.responseFormat] to an arbitrary multipart value.
         *
         * You should usually call [Builder.responseFormat] with a well-typed [ResponseFormat] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun responseFormat(responseFormat: MultipartField<ResponseFormat>) = apply {
            body.responseFormat(responseFormat)
        }

        /**
         * A stable identifier for an end user in your organization, used for safety monitoring and
         * abuse detection. Hash a username or email address to avoid sending identifying
         * information. A non-empty value takes precedence over the deprecated `user` parameter. If
         * omitted, null, or empty, the API uses `user` when available.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         */
        fun safetyIdentifier(safetyIdentifier: String?) = apply {
            body.safetyIdentifier(safetyIdentifier)
        }

        /** Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`. */
        fun safetyIdentifier(safetyIdentifier: Optional<String>) =
            safetyIdentifier(safetyIdentifier.getOrNull())

        /**
         * Sets [Builder.safetyIdentifier] to an arbitrary multipart value.
         *
         * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safetyIdentifier(safetyIdentifier: MultipartField<String>) = apply {
            body.safetyIdentifier(safetyIdentifier)
        }

        /**
         * The size of the generated images. Defaults to `auto`. For `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`, arbitrary resolutions are
         * supported as `WIDTHxHEIGHT` strings, for example `1536x864`. Width and height must both
         * be divisible by 16 and the requested aspect ratio must be between 1:3 and 3:1.
         * Resolutions above `2560x1440` are experimental, and the maximum supported resolution is
         * `3840x2160`. The requested size must also satisfy the model's current pixel and edge
         * limits. The standard sizes `1024x1024`, `1536x1024`, and `1024x1536` are supported by the
         * GPT image models; `auto` is supported for models that allow automatic sizing.
         */
        fun size(size: Size?) = apply { body.size(size) }

        /** Alias for calling [Builder.size] with `size.orElse(null)`. */
        fun size(size: Optional<Size>) = size(size.getOrNull())

        /**
         * Sets [Builder.size] to an arbitrary multipart value.
         *
         * You should usually call [Builder.size] with a well-typed [Size] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun size(size: MultipartField<Size>) = apply { body.size(size) }

        /**
         * Sets [size] to an arbitrary [String].
         *
         * You should usually call [size] with a well-typed [Size] constant instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun size(value: String) = apply { body.size(value) }

        /**
         * Selects the author model and reasoning effort for `output_format=svg`. Supply `svg.model`
         * when SVG model selection is enabled. Otherwise, omit this object. SVG output requires
         * `n=1` and cannot use streaming, partial images, or output compression. Use multipart
         * fields such as `svg[model]`.
         */
        fun svg(svg: Svg?) = apply { body.svg(svg) }

        /** Alias for calling [Builder.svg] with `svg.orElse(null)`. */
        fun svg(svg: Optional<Svg>) = svg(svg.getOrNull())

        /**
         * Sets [Builder.svg] to an arbitrary multipart value.
         *
         * You should usually call [Builder.svg] with a well-typed [Svg] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun svg(svg: MultipartField<Svg>) = apply { body.svg(svg) }

        /**
         * Deprecated: use `safety_identifier` instead. This parameter remains accepted for backward
         * compatibility and is used when `safety_identifier` is omitted, null, or empty.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         */
        @Deprecated("deprecated") fun user(user: String) = apply { body.user(user) }

        /**
         * Sets [Builder.user] to an arbitrary multipart value.
         *
         * You should usually call [Builder.user] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("deprecated") fun user(user: MultipartField<String>) = apply { body.user(user) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [ImageEditParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .image()
         * .prompt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ImageEditParams =
            ImageEditParams(body.build(), additionalHeaders.build(), additionalQueryParams.build())
    }

    fun _body(): Map<String, MultipartField<*>> =
        (mapOf(
                "image" to _image(),
                "prompt" to _prompt(),
                "background" to _background(),
                "complexity" to _complexity(),
                "frame_count" to _frameCount(),
                "frame_duration_ms" to _frameDurationMs(),
                "input_fidelity" to _inputFidelity(),
                "markup" to _markup(),
                "mask" to _mask(),
                "model" to _model(),
                "moderation" to _moderation(),
                "n" to _n(),
                "output_compression" to _outputCompression(),
                "output_format" to _outputFormat(),
                "partial_images" to _partialImages(),
                "quality" to _quality(),
                "response_format" to _responseFormat(),
                "safety_identifier" to _safetyIdentifier(),
                "size" to _size(),
                "svg" to _svg(),
                "user" to _user(),
            ) + _additionalBodyProperties().mapValues { (_, value) -> MultipartField.of(value) })
            .toImmutable()

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    private constructor(
        private val image: MultipartField<Image>,
        private val prompt: MultipartField<String>,
        private val background: MultipartField<Background>,
        private val complexity: MultipartField<Complexity>,
        private val frameCount: MultipartField<Long>,
        private val frameDurationMs: MultipartField<Long>,
        private val inputFidelity: MultipartField<InputFidelity>,
        private val markup: MultipartField<InputStream>,
        private val mask: MultipartField<InputStream>,
        private val model: MultipartField<ImageModel>,
        private val moderation: MultipartField<Moderation>,
        private val n: MultipartField<Long>,
        private val outputCompression: MultipartField<Long>,
        private val outputFormat: MultipartField<OutputFormat>,
        private val partialImages: MultipartField<Long>,
        private val quality: MultipartField<Quality>,
        private val responseFormat: MultipartField<ResponseFormat>,
        private val safetyIdentifier: MultipartField<String>,
        private val size: MultipartField<Size>,
        private val svg: MultipartField<Svg>,
        private val user: MultipartField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        /**
         * The image(s) to edit. Must be a supported image file or an array of images.
         *
         * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a
         * `png`, `webp`, or `jpg` file less than 50MB. You can provide up to 16 images.
         * `chatgpt-image-latest` follows the same input constraints as GPT image models.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun image(): Image = image.value.getRequired("image")

        /**
         * A text description of the desired image(s). The maximum length is 32000 characters for
         * the GPT image models.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun prompt(): String = prompt.value.getRequired("prompt")

        /**
         * Allows to set transparency for the background of the generated image(s). Must be one of
         * `transparent`, `opaque`, or `auto` (default value). When `auto` is used, the model will
         * automatically determine the best background for the image.
         *
         * `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`, including their `2026-09-08`
         * snapshots, support `opaque` and `transparent` backgrounds. Transparent backgrounds are
         * available for supported GPT Image models. For `gpt-image-2` and `gpt-image-2-2026-04-21`,
         * this support is in preview. When using `transparent`, set the output format to `png` or
         * `webp`.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun background(): Optional<Background> = background.value.getOptional("background")

        /**
         * Computation spent planning the image, independently of rendering quality. Uses the image
         * model's configured default when omitted. For SVG output, controls the reference image,
         * independently of the SVG author's reasoning.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun complexity(): Optional<Complexity> = complexity.value.getOptional("complexity")

        /**
         * Number of frames for GIF output. Accepts integers from 2 through 16. Defaults to 9 when
         * omitted. Only supported with output_format=gif. The requested size must satisfy the
         * selected model's GIF size limits. GIF output does not support streaming, partial images,
         * masks, or custom output compression. Requires access to the GIF preview for the selected
         * model.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun frameCount(): Optional<Long> = frameCount.value.getOptional("frame_count")

        /**
         * Requested delay per GIF frame, in milliseconds. Defaults to 200 when omitted. GIF output
         * rounds to the nearest 10 ms and caps the encoded delay at 655,350 ms per frame. Only
         * supported with output_format=gif.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun frameDurationMs(): Optional<Long> =
            frameDurationMs.value.getOptional("frame_duration_ms")

        /**
         * Control how much effort the model will exert to match the style and features, especially
         * facial features, of input images. Supports `high` and `low` on `gpt-image-1.5`;
         * `gpt-image-1-mini` supports only `low`. For `gpt-image-2`, omit this parameter. Defaults
         * to `low` on supported models.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun inputFidelity(): Optional<InputFidelity> =
            inputFidelity.value.getOptional("input_fidelity")

        /**
         * A transparent PNG overlaid on the first image to guide the edit. Must match that image's
         * dimensions after orientation and contain transparent pixels. Supports GPT Image 2.5.
         * Cannot be combined with mask.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun markup(): Optional<InputStream> = markup.value.getOptional("markup")

        /**
         * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
         * where `image` should be edited. If there are multiple images provided, the mask will be
         * applied on the first image. Must be a valid PNG file, less than 4MB, and have the same
         * dimensions as `image`.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mask(): Optional<InputStream> = mask.value.getOptional("mask")

        /**
         * The GPT image model to use for image editing (`gpt-image-1-mini`, `gpt-image-1.5`,
         * `gpt-image-2`, `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
         * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`,
         * `gpt-image-2.5-flare-2026-09-08`, `gpt-image-2.6-sunburst`, `gpt-image-2.6-flare`, or
         * `chatgpt-image-latest`).
         *
         * `gpt-image-1` was shut down on October 23, 2026. Use `gpt-image-2.5-sunburst` or
         * `gpt-image-2.5-flare` instead.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun model(): Optional<ImageModel> = model.value.getOptional("model")

        /**
         * Controls content filtering for GPT Image edits. Use `auto` for standard filtering or
         * `low` for less restrictive filtering.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun moderation(): Optional<Moderation> = moderation.value.getOptional("moderation")

        /**
         * The number of images to generate. Must be between 1 and 10.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun n(): Optional<Long> = n.value.getOptional("n")

        /**
         * The compression level (0-100%) for the generated images. This parameter is only supported
         * for the GPT image models with the `webp` or `jpeg` output formats, and defaults to 100.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun outputCompression(): Optional<Long> =
            outputCompression.value.getOptional("output_compression")

        /**
         * The format in which the generated images are returned. This parameter is only supported
         * for the GPT image models. The default value is `png`. SVG output requires a supported
         * image model and project access.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun outputFormat(): Optional<OutputFormat> = outputFormat.value.getOptional("output_format")

        /**
         * The number of partial images to generate. This parameter is used for streaming responses
         * that return partial images. Value must be between 0 and 3. When set to 0, the response
         * will be a single image sent in one streaming event.
         *
         * Note that the final image may be sent before the full number of partial images are
         * generated if the full image is generated more quickly.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun partialImages(): Optional<Long> = partialImages.value.getOptional("partial_images")

        /**
         * The quality of the image that will be generated for GPT image models. The GPT image
         * models support `low`, `medium`, and `high`. `gpt-image-2.5-sunburst` and
         * `gpt-image-2.5-flare`, including their `2026-09-08` snapshots, also support `xhigh` and
         * `max`. Defaults to `auto`.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun quality(): Optional<Quality> = quality.value.getOptional("quality")

        /**
         * Legacy response format parameter for retired image models. Unsupported for GPT image
         * models, which always return base64-encoded images.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun responseFormat(): Optional<ResponseFormat> =
            responseFormat.value.getOptional("response_format")

        /**
         * A stable identifier for an end user in your organization, used for safety monitoring and
         * abuse detection. Hash a username or email address to avoid sending identifying
         * information. A non-empty value takes precedence over the deprecated `user` parameter. If
         * omitted, null, or empty, the API uses `user` when available.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun safetyIdentifier(): Optional<String> =
            safetyIdentifier.value.getOptional("safety_identifier")

        /**
         * The size of the generated images. Defaults to `auto`. For `gpt-image-2`,
         * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
         * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`, arbitrary resolutions are
         * supported as `WIDTHxHEIGHT` strings, for example `1536x864`. Width and height must both
         * be divisible by 16 and the requested aspect ratio must be between 1:3 and 3:1.
         * Resolutions above `2560x1440` are experimental, and the maximum supported resolution is
         * `3840x2160`. The requested size must also satisfy the model's current pixel and edge
         * limits. The standard sizes `1024x1024`, `1536x1024`, and `1024x1536` are supported by the
         * GPT image models; `auto` is supported for models that allow automatic sizing.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun size(): Optional<Size> = size.value.getOptional("size")

        /**
         * Selects the author model and reasoning effort for `output_format=svg`. Supply `svg.model`
         * when SVG model selection is enabled. Otherwise, omit this object. SVG output requires
         * `n=1` and cannot use streaming, partial images, or output compression. Use multipart
         * fields such as `svg[model]`.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun svg(): Optional<Svg> = svg.value.getOptional("svg")

        /**
         * Deprecated: use `safety_identifier` instead. This parameter remains accepted for backward
         * compatibility and is used when `safety_identifier` is omitted, null, or empty.
         * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        @Deprecated("deprecated") fun user(): Optional<String> = user.value.getOptional("user")

        /**
         * Returns the raw multipart value of [image].
         *
         * Unlike [image], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("image") @ExcludeMissing fun _image(): MultipartField<Image> = image

        /**
         * Returns the raw multipart value of [prompt].
         *
         * Unlike [prompt], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("prompt") @ExcludeMissing fun _prompt(): MultipartField<String> = prompt

        /**
         * Returns the raw multipart value of [background].
         *
         * Unlike [background], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("background")
        @ExcludeMissing
        fun _background(): MultipartField<Background> = background

        /**
         * Returns the raw multipart value of [complexity].
         *
         * Unlike [complexity], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("complexity")
        @ExcludeMissing
        fun _complexity(): MultipartField<Complexity> = complexity

        /**
         * Returns the raw multipart value of [frameCount].
         *
         * Unlike [frameCount], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("frame_count")
        @ExcludeMissing
        fun _frameCount(): MultipartField<Long> = frameCount

        /**
         * Returns the raw multipart value of [frameDurationMs].
         *
         * Unlike [frameDurationMs], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("frame_duration_ms")
        @ExcludeMissing
        fun _frameDurationMs(): MultipartField<Long> = frameDurationMs

        /**
         * Returns the raw multipart value of [inputFidelity].
         *
         * Unlike [inputFidelity], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("input_fidelity")
        @ExcludeMissing
        fun _inputFidelity(): MultipartField<InputFidelity> = inputFidelity

        /**
         * Returns the raw multipart value of [markup].
         *
         * Unlike [markup], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("markup") @ExcludeMissing fun _markup(): MultipartField<InputStream> = markup

        /**
         * Returns the raw multipart value of [mask].
         *
         * Unlike [mask], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("mask") @ExcludeMissing fun _mask(): MultipartField<InputStream> = mask

        /**
         * Returns the raw multipart value of [model].
         *
         * Unlike [model], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): MultipartField<ImageModel> = model

        /**
         * Returns the raw multipart value of [moderation].
         *
         * Unlike [moderation], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("moderation")
        @ExcludeMissing
        fun _moderation(): MultipartField<Moderation> = moderation

        /**
         * Returns the raw multipart value of [n].
         *
         * Unlike [n], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("n") @ExcludeMissing fun _n(): MultipartField<Long> = n

        /**
         * Returns the raw multipart value of [outputCompression].
         *
         * Unlike [outputCompression], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("output_compression")
        @ExcludeMissing
        fun _outputCompression(): MultipartField<Long> = outputCompression

        /**
         * Returns the raw multipart value of [outputFormat].
         *
         * Unlike [outputFormat], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("output_format")
        @ExcludeMissing
        fun _outputFormat(): MultipartField<OutputFormat> = outputFormat

        /**
         * Returns the raw multipart value of [partialImages].
         *
         * Unlike [partialImages], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("partial_images")
        @ExcludeMissing
        fun _partialImages(): MultipartField<Long> = partialImages

        /**
         * Returns the raw multipart value of [quality].
         *
         * Unlike [quality], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("quality") @ExcludeMissing fun _quality(): MultipartField<Quality> = quality

        /**
         * Returns the raw multipart value of [responseFormat].
         *
         * Unlike [responseFormat], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("response_format")
        @ExcludeMissing
        fun _responseFormat(): MultipartField<ResponseFormat> = responseFormat

        /**
         * Returns the raw multipart value of [safetyIdentifier].
         *
         * Unlike [safetyIdentifier], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("safety_identifier")
        @ExcludeMissing
        fun _safetyIdentifier(): MultipartField<String> = safetyIdentifier

        /**
         * Returns the raw multipart value of [size].
         *
         * Unlike [size], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("size") @ExcludeMissing fun _size(): MultipartField<Size> = size

        /**
         * Returns the raw multipart value of [svg].
         *
         * Unlike [svg], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("svg") @ExcludeMissing fun _svg(): MultipartField<Svg> = svg

        /**
         * Returns the raw multipart value of [user].
         *
         * Unlike [user], this method doesn't throw if the multipart field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("user")
        @ExcludeMissing
        fun _user(): MultipartField<String> = user

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .image()
             * .prompt()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var image: MultipartField<Image>? = null
            private var prompt: MultipartField<String>? = null
            private var background: MultipartField<Background> = MultipartField.of(null)
            private var complexity: MultipartField<Complexity> = MultipartField.of(null)
            private var frameCount: MultipartField<Long> = MultipartField.of(null)
            private var frameDurationMs: MultipartField<Long> = MultipartField.of(null)
            private var inputFidelity: MultipartField<InputFidelity> = MultipartField.of(null)
            private var markup: MultipartField<InputStream> = MultipartField.of(null)
            private var mask: MultipartField<InputStream> = MultipartField.of(null)
            private var model: MultipartField<ImageModel> = MultipartField.of(null)
            private var moderation: MultipartField<Moderation> = MultipartField.of(null)
            private var n: MultipartField<Long> = MultipartField.of(null)
            private var outputCompression: MultipartField<Long> = MultipartField.of(null)
            private var outputFormat: MultipartField<OutputFormat> = MultipartField.of(null)
            private var partialImages: MultipartField<Long> = MultipartField.of(null)
            private var quality: MultipartField<Quality> = MultipartField.of(null)
            private var responseFormat: MultipartField<ResponseFormat> = MultipartField.of(null)
            private var safetyIdentifier: MultipartField<String> = MultipartField.of(null)
            private var size: MultipartField<Size> = MultipartField.of(null)
            private var svg: MultipartField<Svg> = MultipartField.of(null)
            private var user: MultipartField<String> = MultipartField.of(null)
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                image = body.image
                prompt = body.prompt
                background = body.background
                complexity = body.complexity
                frameCount = body.frameCount
                frameDurationMs = body.frameDurationMs
                inputFidelity = body.inputFidelity
                markup = body.markup
                mask = body.mask
                model = body.model
                moderation = body.moderation
                n = body.n
                outputCompression = body.outputCompression
                outputFormat = body.outputFormat
                partialImages = body.partialImages
                quality = body.quality
                responseFormat = body.responseFormat
                safetyIdentifier = body.safetyIdentifier
                size = body.size
                svg = body.svg
                user = body.user
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The image(s) to edit. Must be a supported image file or an array of images.
             *
             * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
             * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
             * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`, and
             * `gpt-image-2.5-flare-2026-09-08`), each image should be a `png`, `webp`, or `jpg`
             * file less than 50MB. You can provide up to 16 images. `chatgpt-image-latest` follows
             * the same input constraints as GPT image models.
             */
            fun image(image: Image) =
                image(
                    MultipartField.builder<Image>()
                        .value(image)
                        .contentType("application/octet-stream")
                        .build()
                )

            /**
             * Sets [Builder.image] to an arbitrary multipart value.
             *
             * You should usually call [Builder.image] with a well-typed [Image] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun image(image: MultipartField<Image>) = apply { this.image = image }

            /** Alias for calling [image] with `Image.ofInputStream(inputStream)`. */
            fun image(inputStream: InputStream) = image(Image.ofInputStream(inputStream))

            /**
             * The image(s) to edit. Must be a supported image file or an array of images.
             *
             * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
             * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
             * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`, and
             * `gpt-image-2.5-flare-2026-09-08`), each image should be a `png`, `webp`, or `jpg`
             * file less than 50MB. You can provide up to 16 images. `chatgpt-image-latest` follows
             * the same input constraints as GPT image models.
             */
            fun image(inputStream: ByteArray) = image(inputStream.inputStream())

            /**
             * The image(s) to edit. Must be a supported image file or an array of images.
             *
             * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
             * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
             * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`, and
             * `gpt-image-2.5-flare-2026-09-08`), each image should be a `png`, `webp`, or `jpg`
             * file less than 50MB. You can provide up to 16 images. `chatgpt-image-latest` follows
             * the same input constraints as GPT image models.
             */
            fun image(path: Path) =
                image(
                    MultipartField.builder<Image>()
                        .value(Image.ofInputStream(path.inputStream()))
                        .contentType("application/octet-stream")
                        .filename(path.name)
                        .build()
                )

            /** Alias for calling [image] with `Image.ofInputStreams(inputStreams)`. */
            fun imageOfInputStreams(inputStreams: List<InputStream>) =
                image(Image.ofInputStreams(inputStreams))

            /**
             * A text description of the desired image(s). The maximum length is 32000 characters
             * for the GPT image models.
             */
            fun prompt(prompt: String) = prompt(MultipartField.of(prompt))

            /**
             * Sets [Builder.prompt] to an arbitrary multipart value.
             *
             * You should usually call [Builder.prompt] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun prompt(prompt: MultipartField<String>) = apply { this.prompt = prompt }

            /**
             * Allows to set transparency for the background of the generated image(s). Must be one
             * of `transparent`, `opaque`, or `auto` (default value). When `auto` is used, the model
             * will automatically determine the best background for the image.
             *
             * `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`, including their `2026-09-08`
             * snapshots, support `opaque` and `transparent` backgrounds. Transparent backgrounds
             * are available for supported GPT Image models. For `gpt-image-2` and
             * `gpt-image-2-2026-04-21`, this support is in preview. When using `transparent`, set
             * the output format to `png` or `webp`.
             */
            fun background(background: Background?) = background(MultipartField.of(background))

            /** Alias for calling [Builder.background] with `background.orElse(null)`. */
            fun background(background: Optional<Background>) = background(background.getOrNull())

            /**
             * Sets [Builder.background] to an arbitrary multipart value.
             *
             * You should usually call [Builder.background] with a well-typed [Background] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun background(background: MultipartField<Background>) = apply {
                this.background = background
            }

            /**
             * Computation spent planning the image, independently of rendering quality. Uses the
             * image model's configured default when omitted. For SVG output, controls the reference
             * image, independently of the SVG author's reasoning.
             */
            fun complexity(complexity: Complexity?) = complexity(MultipartField.of(complexity))

            /** Alias for calling [Builder.complexity] with `complexity.orElse(null)`. */
            fun complexity(complexity: Optional<Complexity>) = complexity(complexity.getOrNull())

            /**
             * Sets [Builder.complexity] to an arbitrary multipart value.
             *
             * You should usually call [Builder.complexity] with a well-typed [Complexity] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun complexity(complexity: MultipartField<Complexity>) = apply {
                this.complexity = complexity
            }

            /**
             * Number of frames for GIF output. Accepts integers from 2 through 16. Defaults to 9
             * when omitted. Only supported with output_format=gif. The requested size must satisfy
             * the selected model's GIF size limits. GIF output does not support streaming, partial
             * images, masks, or custom output compression. Requires access to the GIF preview for
             * the selected model.
             */
            fun frameCount(frameCount: Long?) = frameCount(MultipartField.of(frameCount))

            /**
             * Alias for [Builder.frameCount].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun frameCount(frameCount: Long) = frameCount(frameCount as Long?)

            /** Alias for calling [Builder.frameCount] with `frameCount.orElse(null)`. */
            fun frameCount(frameCount: Optional<Long>) = frameCount(frameCount.getOrNull())

            /**
             * Sets [Builder.frameCount] to an arbitrary multipart value.
             *
             * You should usually call [Builder.frameCount] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun frameCount(frameCount: MultipartField<Long>) = apply {
                this.frameCount = frameCount
            }

            /**
             * Requested delay per GIF frame, in milliseconds. Defaults to 200 when omitted. GIF
             * output rounds to the nearest 10 ms and caps the encoded delay at 655,350 ms per
             * frame. Only supported with output_format=gif.
             */
            fun frameDurationMs(frameDurationMs: Long?) =
                frameDurationMs(MultipartField.of(frameDurationMs))

            /**
             * Alias for [Builder.frameDurationMs].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun frameDurationMs(frameDurationMs: Long) = frameDurationMs(frameDurationMs as Long?)

            /** Alias for calling [Builder.frameDurationMs] with `frameDurationMs.orElse(null)`. */
            fun frameDurationMs(frameDurationMs: Optional<Long>) =
                frameDurationMs(frameDurationMs.getOrNull())

            /**
             * Sets [Builder.frameDurationMs] to an arbitrary multipart value.
             *
             * You should usually call [Builder.frameDurationMs] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun frameDurationMs(frameDurationMs: MultipartField<Long>) = apply {
                this.frameDurationMs = frameDurationMs
            }

            /**
             * Control how much effort the model will exert to match the style and features,
             * especially facial features, of input images. Supports `high` and `low` on
             * `gpt-image-1.5`; `gpt-image-1-mini` supports only `low`. For `gpt-image-2`, omit this
             * parameter. Defaults to `low` on supported models.
             */
            fun inputFidelity(inputFidelity: InputFidelity?) =
                inputFidelity(MultipartField.of(inputFidelity))

            /** Alias for calling [Builder.inputFidelity] with `inputFidelity.orElse(null)`. */
            fun inputFidelity(inputFidelity: Optional<InputFidelity>) =
                inputFidelity(inputFidelity.getOrNull())

            /**
             * Sets [Builder.inputFidelity] to an arbitrary multipart value.
             *
             * You should usually call [Builder.inputFidelity] with a well-typed [InputFidelity]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun inputFidelity(inputFidelity: MultipartField<InputFidelity>) = apply {
                this.inputFidelity = inputFidelity
            }

            /**
             * A transparent PNG overlaid on the first image to guide the edit. Must match that
             * image's dimensions after orientation and contain transparent pixels. Supports GPT
             * Image 2.5. Cannot be combined with mask.
             */
            fun markup(markup: InputStream) = markup(MultipartField.of(markup))

            /**
             * Sets [Builder.markup] to an arbitrary multipart value.
             *
             * You should usually call [Builder.markup] with a well-typed [InputStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun markup(markup: MultipartField<InputStream>) = apply { this.markup = markup }

            /**
             * A transparent PNG overlaid on the first image to guide the edit. Must match that
             * image's dimensions after orientation and contain transparent pixels. Supports GPT
             * Image 2.5. Cannot be combined with mask.
             */
            fun markup(markup: ByteArray) = markup(markup.inputStream())

            /**
             * A transparent PNG overlaid on the first image to guide the edit. Must match that
             * image's dimensions after orientation and contain transparent pixels. Supports GPT
             * Image 2.5. Cannot be combined with mask.
             */
            fun markup(path: Path) =
                markup(
                    MultipartField.builder<InputStream>()
                        .value(path.inputStream())
                        .filename(path.name)
                        .build()
                )

            /**
             * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
             * where `image` should be edited. If there are multiple images provided, the mask will
             * be applied on the first image. Must be a valid PNG file, less than 4MB, and have the
             * same dimensions as `image`.
             */
            fun mask(mask: InputStream) = mask(MultipartField.of(mask))

            /**
             * Sets [Builder.mask] to an arbitrary multipart value.
             *
             * You should usually call [Builder.mask] with a well-typed [InputStream] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mask(mask: MultipartField<InputStream>) = apply { this.mask = mask }

            /**
             * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
             * where `image` should be edited. If there are multiple images provided, the mask will
             * be applied on the first image. Must be a valid PNG file, less than 4MB, and have the
             * same dimensions as `image`.
             */
            fun mask(mask: ByteArray) = mask(mask.inputStream())

            /**
             * An additional image whose fully transparent areas (e.g. where alpha is zero) indicate
             * where `image` should be edited. If there are multiple images provided, the mask will
             * be applied on the first image. Must be a valid PNG file, less than 4MB, and have the
             * same dimensions as `image`.
             */
            fun mask(path: Path) =
                mask(
                    MultipartField.builder<InputStream>()
                        .value(path.inputStream())
                        .filename(path.name)
                        .build()
                )

            /**
             * The GPT image model to use for image editing (`gpt-image-1-mini`, `gpt-image-1.5`,
             * `gpt-image-2`, `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
             * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`,
             * `gpt-image-2.5-flare-2026-09-08`, `gpt-image-2.6-sunburst`, `gpt-image-2.6-flare`, or
             * `chatgpt-image-latest`).
             *
             * `gpt-image-1` was shut down on October 23, 2026. Use `gpt-image-2.5-sunburst` or
             * `gpt-image-2.5-flare` instead.
             */
            fun model(model: ImageModel?) = model(MultipartField.of(model))

            /** Alias for calling [Builder.model] with `model.orElse(null)`. */
            fun model(model: Optional<ImageModel>) = model(model.getOrNull())

            /**
             * Sets [Builder.model] to an arbitrary multipart value.
             *
             * You should usually call [Builder.model] with a well-typed [ImageModel] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: MultipartField<ImageModel>) = apply { this.model = model }

            /**
             * Sets [model] to an arbitrary [String].
             *
             * You should usually call [model] with a well-typed [ImageModel] constant instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(value: String) = model(ImageModel.of(value))

            /**
             * Controls content filtering for GPT Image edits. Use `auto` for standard filtering or
             * `low` for less restrictive filtering.
             */
            fun moderation(moderation: Moderation) = moderation(MultipartField.of(moderation))

            /**
             * Sets [Builder.moderation] to an arbitrary multipart value.
             *
             * You should usually call [Builder.moderation] with a well-typed [Moderation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun moderation(moderation: MultipartField<Moderation>) = apply {
                this.moderation = moderation
            }

            /** The number of images to generate. Must be between 1 and 10. */
            fun n(n: Long?) = n(MultipartField.of(n))

            /**
             * Alias for [Builder.n].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun n(n: Long) = n(n as Long?)

            /** Alias for calling [Builder.n] with `n.orElse(null)`. */
            fun n(n: Optional<Long>) = n(n.getOrNull())

            /**
             * Sets [Builder.n] to an arbitrary multipart value.
             *
             * You should usually call [Builder.n] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun n(n: MultipartField<Long>) = apply { this.n = n }

            /**
             * The compression level (0-100%) for the generated images. This parameter is only
             * supported for the GPT image models with the `webp` or `jpeg` output formats, and
             * defaults to 100.
             */
            fun outputCompression(outputCompression: Long?) =
                outputCompression(MultipartField.of(outputCompression))

            /**
             * Alias for [Builder.outputCompression].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun outputCompression(outputCompression: Long) =
                outputCompression(outputCompression as Long?)

            /**
             * Alias for calling [Builder.outputCompression] with `outputCompression.orElse(null)`.
             */
            fun outputCompression(outputCompression: Optional<Long>) =
                outputCompression(outputCompression.getOrNull())

            /**
             * Sets [Builder.outputCompression] to an arbitrary multipart value.
             *
             * You should usually call [Builder.outputCompression] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outputCompression(outputCompression: MultipartField<Long>) = apply {
                this.outputCompression = outputCompression
            }

            /**
             * The format in which the generated images are returned. This parameter is only
             * supported for the GPT image models. The default value is `png`. SVG output requires a
             * supported image model and project access.
             */
            fun outputFormat(outputFormat: OutputFormat?) =
                outputFormat(MultipartField.of(outputFormat))

            /** Alias for calling [Builder.outputFormat] with `outputFormat.orElse(null)`. */
            fun outputFormat(outputFormat: Optional<OutputFormat>) =
                outputFormat(outputFormat.getOrNull())

            /**
             * Sets [Builder.outputFormat] to an arbitrary multipart value.
             *
             * You should usually call [Builder.outputFormat] with a well-typed [OutputFormat] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outputFormat(outputFormat: MultipartField<OutputFormat>) = apply {
                this.outputFormat = outputFormat
            }

            /**
             * The number of partial images to generate. This parameter is used for streaming
             * responses that return partial images. Value must be between 0 and 3. When set to 0,
             * the response will be a single image sent in one streaming event.
             *
             * Note that the final image may be sent before the full number of partial images are
             * generated if the full image is generated more quickly.
             */
            fun partialImages(partialImages: Long?) =
                partialImages(MultipartField.of(partialImages))

            /**
             * Alias for [Builder.partialImages].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun partialImages(partialImages: Long) = partialImages(partialImages as Long?)

            /** Alias for calling [Builder.partialImages] with `partialImages.orElse(null)`. */
            fun partialImages(partialImages: Optional<Long>) =
                partialImages(partialImages.getOrNull())

            /**
             * Sets [Builder.partialImages] to an arbitrary multipart value.
             *
             * You should usually call [Builder.partialImages] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun partialImages(partialImages: MultipartField<Long>) = apply {
                this.partialImages = partialImages
            }

            /**
             * The quality of the image that will be generated for GPT image models. The GPT image
             * models support `low`, `medium`, and `high`. `gpt-image-2.5-sunburst` and
             * `gpt-image-2.5-flare`, including their `2026-09-08` snapshots, also support `xhigh`
             * and `max`. Defaults to `auto`.
             */
            fun quality(quality: Quality?) = quality(MultipartField.of(quality))

            /** Alias for calling [Builder.quality] with `quality.orElse(null)`. */
            fun quality(quality: Optional<Quality>) = quality(quality.getOrNull())

            /**
             * Sets [Builder.quality] to an arbitrary multipart value.
             *
             * You should usually call [Builder.quality] with a well-typed [Quality] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun quality(quality: MultipartField<Quality>) = apply { this.quality = quality }

            /**
             * Legacy response format parameter for retired image models. Unsupported for GPT image
             * models, which always return base64-encoded images.
             */
            @Deprecated("deprecated")
            fun responseFormat(responseFormat: ResponseFormat?) =
                responseFormat(MultipartField.of(responseFormat))

            /** Alias for calling [Builder.responseFormat] with `responseFormat.orElse(null)`. */
            @Deprecated("deprecated")
            fun responseFormat(responseFormat: Optional<ResponseFormat>) =
                responseFormat(responseFormat.getOrNull())

            /**
             * Sets [Builder.responseFormat] to an arbitrary multipart value.
             *
             * You should usually call [Builder.responseFormat] with a well-typed [ResponseFormat]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            @Deprecated("deprecated")
            fun responseFormat(responseFormat: MultipartField<ResponseFormat>) = apply {
                this.responseFormat = responseFormat
            }

            /**
             * A stable identifier for an end user in your organization, used for safety monitoring
             * and abuse detection. Hash a username or email address to avoid sending identifying
             * information. A non-empty value takes precedence over the deprecated `user` parameter.
             * If omitted, null, or empty, the API uses `user` when available.
             * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
             */
            fun safetyIdentifier(safetyIdentifier: String?) =
                safetyIdentifier(MultipartField.of(safetyIdentifier))

            /**
             * Alias for calling [Builder.safetyIdentifier] with `safetyIdentifier.orElse(null)`.
             */
            fun safetyIdentifier(safetyIdentifier: Optional<String>) =
                safetyIdentifier(safetyIdentifier.getOrNull())

            /**
             * Sets [Builder.safetyIdentifier] to an arbitrary multipart value.
             *
             * You should usually call [Builder.safetyIdentifier] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun safetyIdentifier(safetyIdentifier: MultipartField<String>) = apply {
                this.safetyIdentifier = safetyIdentifier
            }

            /**
             * The size of the generated images. Defaults to `auto`. For `gpt-image-2`,
             * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`,
             * `gpt-image-2.5-sunburst-2026-09-08`, `gpt-image-2.5-flare`, and
             * `gpt-image-2.5-flare-2026-09-08`, arbitrary resolutions are supported as
             * `WIDTHxHEIGHT` strings, for example `1536x864`. Width and height must both be
             * divisible by 16 and the requested aspect ratio must be between 1:3 and 3:1.
             * Resolutions above `2560x1440` are experimental, and the maximum supported resolution
             * is `3840x2160`. The requested size must also satisfy the model's current pixel and
             * edge limits. The standard sizes `1024x1024`, `1536x1024`, and `1024x1536` are
             * supported by the GPT image models; `auto` is supported for models that allow
             * automatic sizing.
             */
            fun size(size: Size?) = size(MultipartField.of(size))

            /** Alias for calling [Builder.size] with `size.orElse(null)`. */
            fun size(size: Optional<Size>) = size(size.getOrNull())

            /**
             * Sets [Builder.size] to an arbitrary multipart value.
             *
             * You should usually call [Builder.size] with a well-typed [Size] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun size(size: MultipartField<Size>) = apply { this.size = size }

            /**
             * Sets [size] to an arbitrary [String].
             *
             * You should usually call [size] with a well-typed [Size] constant instead. This method
             * is primarily for setting the field to an undocumented or not yet supported value.
             */
            fun size(value: String) = size(Size.of(value))

            /**
             * Selects the author model and reasoning effort for `output_format=svg`. Supply
             * `svg.model` when SVG model selection is enabled. Otherwise, omit this object. SVG
             * output requires `n=1` and cannot use streaming, partial images, or output
             * compression. Use multipart fields such as `svg[model]`.
             */
            fun svg(svg: Svg?) = svg(MultipartField.of(svg))

            /** Alias for calling [Builder.svg] with `svg.orElse(null)`. */
            fun svg(svg: Optional<Svg>) = svg(svg.getOrNull())

            /**
             * Sets [Builder.svg] to an arbitrary multipart value.
             *
             * You should usually call [Builder.svg] with a well-typed [Svg] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun svg(svg: MultipartField<Svg>) = apply { this.svg = svg }

            /**
             * Deprecated: use `safety_identifier` instead. This parameter remains accepted for
             * backward compatibility and is used when `safety_identifier` is omitted, null, or
             * empty.
             * [Learn more](https://developers.openai.com/api/docs/guides/safety-best-practices#implement-safety-identifiers).
             */
            @Deprecated("deprecated") fun user(user: String) = user(MultipartField.of(user))

            /**
             * Sets [Builder.user] to an arbitrary multipart value.
             *
             * You should usually call [Builder.user] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            @Deprecated("deprecated")
            fun user(user: MultipartField<String>) = apply { this.user = user }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .image()
             * .prompt()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("image", image),
                    checkRequired("prompt", prompt),
                    background,
                    complexity,
                    frameCount,
                    frameDurationMs,
                    inputFidelity,
                    markup,
                    mask,
                    model,
                    moderation,
                    n,
                    outputCompression,
                    outputFormat,
                    partialImages,
                    quality,
                    responseFormat,
                    safetyIdentifier,
                    size,
                    svg,
                    user,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            image().validate()
            prompt()
            background().ifPresent { it.validate() }
            complexity().ifPresent { it.validate() }
            frameCount()
            frameDurationMs()
            inputFidelity().ifPresent { it.validate() }
            markup()
            mask()
            model().ifPresent { it.validate() }
            moderation().ifPresent { it.validate() }
            n()
            outputCompression()
            outputFormat().ifPresent { it.validate() }
            partialImages()
            quality().ifPresent { it.validate() }
            responseFormat().ifPresent { it.validate() }
            safetyIdentifier()
            size()
            svg().ifPresent { it.validate() }
            user()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                image == other.image &&
                prompt == other.prompt &&
                background == other.background &&
                complexity == other.complexity &&
                frameCount == other.frameCount &&
                frameDurationMs == other.frameDurationMs &&
                inputFidelity == other.inputFidelity &&
                markup == other.markup &&
                mask == other.mask &&
                model == other.model &&
                moderation == other.moderation &&
                n == other.n &&
                outputCompression == other.outputCompression &&
                outputFormat == other.outputFormat &&
                partialImages == other.partialImages &&
                quality == other.quality &&
                responseFormat == other.responseFormat &&
                safetyIdentifier == other.safetyIdentifier &&
                size == other.size &&
                svg == other.svg &&
                user == other.user &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                image,
                prompt,
                background,
                complexity,
                frameCount,
                frameDurationMs,
                inputFidelity,
                markup,
                mask,
                model,
                moderation,
                n,
                outputCompression,
                outputFormat,
                partialImages,
                quality,
                responseFormat,
                safetyIdentifier,
                size,
                svg,
                user,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{image=$image, prompt=$prompt, background=$background, complexity=$complexity, frameCount=$frameCount, frameDurationMs=$frameDurationMs, inputFidelity=$inputFidelity, markup=$markup, mask=$mask, model=$model, moderation=$moderation, n=$n, outputCompression=$outputCompression, outputFormat=$outputFormat, partialImages=$partialImages, quality=$quality, responseFormat=$responseFormat, safetyIdentifier=$safetyIdentifier, size=$size, svg=$svg, user=$user, additionalProperties=$additionalProperties}"
    }

    /**
     * The image(s) to edit. Must be a supported image file or an array of images.
     *
     * For the GPT image models (`gpt-image-1-mini`, `gpt-image-1.5`, `gpt-image-2`,
     * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
     * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`), each image should be a `png`,
     * `webp`, or `jpg` file less than 50MB. You can provide up to 16 images. `chatgpt-image-latest`
     * follows the same input constraints as GPT image models.
     */
    @JsonSerialize(using = Image.Serializer::class)
    class Image
    private constructor(
        private val inputStream: InputStream? = null,
        private val inputStreams: List<InputStream>? = null,
        private val _json: JsonValue? = null,
    ) : com.openai.core.http.MultipartInputStreamProvider {

        @JvmSynthetic
        override fun collectMultipartInputStreams(
            consumer: (java.io.InputStream) -> kotlin.Unit
        ): kotlin.Unit {
            when {
                this.inputStream != null -> consumer(this.inputStream)
                this.inputStreams != null -> this.inputStreams.forEach(consumer)
                else -> {}
            }
        }

        fun inputStream(): Optional<InputStream> = Optional.ofNullable(inputStream)

        fun inputStreams(): Optional<List<InputStream>> = Optional.ofNullable(inputStreams)

        fun isInputStream(): Boolean = inputStream != null

        fun isInputStreams(): Boolean = inputStreams != null

        fun asInputStream(): InputStream = inputStream.getOrThrow("inputStream")

        fun asInputStreams(): List<InputStream> = inputStreams.getOrThrow("inputStreams")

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
         * Optional<String> result = image.accept(new Image.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitInputStream(InputStream inputStream) {
         *         return Optional.of(inputStream.toString());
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
                inputStream != null -> visitor.visitInputStream(inputStream)
                inputStreams != null -> visitor.visitInputStreams(inputStreams)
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
        fun validate(): Image = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitInputStream(inputStream: InputStream) {}

                    override fun visitInputStreams(inputStreams: List<InputStream>) {}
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Image &&
                inputStream == other.inputStream &&
                inputStreams == other.inputStreams &&
                (inputStream != null || inputStreams != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (inputStream == null && inputStreams == null) Objects.hash(_json)
            else Objects.hash(inputStream, inputStreams)

        override fun toString(): String =
            when {
                inputStream != null -> "Image{inputStream=$inputStream}"
                inputStreams != null -> "Image{inputStreams=$inputStreams}"
                _json != null -> "Image{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Image")
            }

        companion object {

            @JvmStatic
            fun ofInputStream(inputStream: InputStream) = Image(inputStream = inputStream)

            @JvmStatic
            fun ofInputStreams(inputStreams: List<InputStream>) =
                Image(inputStreams = inputStreams.toImmutable())
        }

        /** An interface that defines how to map each variant of [Image] to a value of type [T]. */
        interface Visitor<out T> : com.openai.core.BinaryUnionVisitor<T> {

            fun visitInputStream(inputStream: InputStream): T = unknown(inputStream)

            fun visitInputStreams(inputStreams: List<InputStream>): T = unknown(inputStreams)

            /**
             * Maps an unknown variant of [Image] to a value of type [T].
             *
             * An instance of [Image] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Image")
            }
        }

        internal class Serializer : BaseSerializer<Image>(Image::class) {

            override fun serialize(
                value: Image,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.inputStream != null -> generator.writeObject(value.inputStream)
                    value.inputStreams != null -> generator.writeObject(value.inputStreams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Image")
                }
            }
        }
    }

    /**
     * Allows to set transparency for the background of the generated image(s). Must be one of
     * `transparent`, `opaque`, or `auto` (default value). When `auto` is used, the model will
     * automatically determine the best background for the image.
     *
     * `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`, including their `2026-09-08` snapshots,
     * support `opaque` and `transparent` backgrounds. Transparent backgrounds are available for
     * supported GPT Image models. For `gpt-image-2` and `gpt-image-2-2026-04-21`, this support is
     * in preview. When using `transparent`, set the output format to `png` or `webp`.
     */
    class Background @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val TRANSPARENT = of("transparent")

            @JvmField val OPAQUE = of("opaque")

            @JvmField val AUTO = of("auto")

            @JvmStatic fun of(value: String) = Background(JsonField.of(value))
        }

        /** An enum containing [Background]'s known values. */
        enum class Known {
            TRANSPARENT,
            OPAQUE,
            AUTO,
        }

        /**
         * An enum containing [Background]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Background] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TRANSPARENT,
            OPAQUE,
            AUTO,
            /**
             * An enum member indicating that [Background] was instantiated with an unknown value.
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
                TRANSPARENT -> Value.TRANSPARENT
                OPAQUE -> Value.OPAQUE
                AUTO -> Value.AUTO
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
                TRANSPARENT -> Known.TRANSPARENT
                OPAQUE -> Known.OPAQUE
                AUTO -> Known.AUTO
                else -> throw OpenAIInvalidDataException("Unknown Background: $value")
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
        fun validate(): Background = apply {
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

            return other is Background && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Computation spent planning the image, independently of rendering quality. Uses the image
     * model's configured default when omitted. For SVG output, controls the reference image,
     * independently of the SVG author's reasoning.
     */
    class Complexity @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val LOW = of("low")

            @JvmField val MEDIUM = of("medium")

            @JvmField val HIGH = of("high")

            @JvmStatic fun of(value: String) = Complexity(JsonField.of(value))
        }

        /** An enum containing [Complexity]'s known values. */
        enum class Known {
            LOW,
            MEDIUM,
            HIGH,
        }

        /**
         * An enum containing [Complexity]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Complexity] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LOW,
            MEDIUM,
            HIGH,
            /**
             * An enum member indicating that [Complexity] was instantiated with an unknown value.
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
                LOW -> Value.LOW
                MEDIUM -> Value.MEDIUM
                HIGH -> Value.HIGH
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
                LOW -> Known.LOW
                MEDIUM -> Known.MEDIUM
                HIGH -> Known.HIGH
                else -> throw OpenAIInvalidDataException("Unknown Complexity: $value")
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
        fun validate(): Complexity = apply {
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

            return other is Complexity && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Control how much effort the model will exert to match the style and features, especially
     * facial features, of input images. Supports `high` and `low` on `gpt-image-1.5`;
     * `gpt-image-1-mini` supports only `low`. For `gpt-image-2`, omit this parameter. Defaults to
     * `low` on supported models.
     */
    class InputFidelity @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val HIGH = of("high")

            @JvmField val LOW = of("low")

            @JvmStatic fun of(value: String) = InputFidelity(JsonField.of(value))
        }

        /** An enum containing [InputFidelity]'s known values. */
        enum class Known {
            HIGH,
            LOW,
        }

        /**
         * An enum containing [InputFidelity]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [InputFidelity] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HIGH,
            LOW,
            /**
             * An enum member indicating that [InputFidelity] was instantiated with an unknown
             * value.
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
                HIGH -> Value.HIGH
                LOW -> Value.LOW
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
                HIGH -> Known.HIGH
                LOW -> Known.LOW
                else -> throw OpenAIInvalidDataException("Unknown InputFidelity: $value")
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
        fun validate(): InputFidelity = apply {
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

            return other is InputFidelity && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Controls content filtering for GPT Image edits. Use `auto` for standard filtering or `low`
     * for less restrictive filtering.
     */
    class Moderation @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val LOW = of("low")

            @JvmStatic fun of(value: String) = Moderation(JsonField.of(value))
        }

        /** An enum containing [Moderation]'s known values. */
        enum class Known {
            AUTO,
            LOW,
        }

        /**
         * An enum containing [Moderation]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Moderation] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            LOW,
            /**
             * An enum member indicating that [Moderation] was instantiated with an unknown value.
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
                LOW -> Value.LOW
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
                LOW -> Known.LOW
                else -> throw OpenAIInvalidDataException("Unknown Moderation: $value")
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
        fun validate(): Moderation = apply {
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

            return other is Moderation && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The format in which the generated images are returned. This parameter is only supported for
     * the GPT image models. The default value is `png`. SVG output requires a supported image model
     * and project access.
     */
    class OutputFormat @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val PNG = of("png")

            @JvmField val WEBP = of("webp")

            @JvmField val JPEG = of("jpeg")

            @JvmField val GIF = of("gif")

            @JvmField val SVG = of("svg")

            @JvmStatic fun of(value: String) = OutputFormat(JsonField.of(value))
        }

        /** An enum containing [OutputFormat]'s known values. */
        enum class Known {
            PNG,
            WEBP,
            JPEG,
            GIF,
            SVG,
        }

        /**
         * An enum containing [OutputFormat]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [OutputFormat] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PNG,
            WEBP,
            JPEG,
            GIF,
            SVG,
            /**
             * An enum member indicating that [OutputFormat] was instantiated with an unknown value.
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
                PNG -> Value.PNG
                WEBP -> Value.WEBP
                JPEG -> Value.JPEG
                GIF -> Value.GIF
                SVG -> Value.SVG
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
                PNG -> Known.PNG
                WEBP -> Known.WEBP
                JPEG -> Known.JPEG
                GIF -> Known.GIF
                SVG -> Known.SVG
                else -> throw OpenAIInvalidDataException("Unknown OutputFormat: $value")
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
        fun validate(): OutputFormat = apply {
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

            return other is OutputFormat && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The quality of the image that will be generated for GPT image models. The GPT image models
     * support `low`, `medium`, and `high`. `gpt-image-2.5-sunburst` and `gpt-image-2.5-flare`,
     * including their `2026-09-08` snapshots, also support `xhigh` and `max`. Defaults to `auto`.
     */
    class Quality @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val LOW = of("low")

            @JvmField val MEDIUM = of("medium")

            @JvmField val HIGH = of("high")

            @JvmField val XHIGH = of("xhigh")

            @JvmField val MAX = of("max")

            @JvmField val AUTO = of("auto")

            @Deprecated(
                "This quality was only supported by retired DALL·E models. Use a GPT image quality instead."
            )
            @JvmField
            val STANDARD = of("standard")

            @JvmStatic fun of(value: String) = Quality(JsonField.of(value))
        }

        /** An enum containing [Quality]'s known values. */
        enum class Known {
            LOW,
            MEDIUM,
            HIGH,
            XHIGH,
            MAX,
            AUTO,
            @Deprecated(
                "This quality was only supported by retired DALL·E models. Use a GPT image quality instead."
            )
            STANDARD,
        }

        /**
         * An enum containing [Quality]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Quality] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LOW,
            MEDIUM,
            HIGH,
            XHIGH,
            MAX,
            AUTO,
            @Deprecated(
                "This quality was only supported by retired DALL·E models. Use a GPT image quality instead."
            )
            STANDARD,
            /** An enum member indicating that [Quality] was instantiated with an unknown value. */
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
                LOW -> Value.LOW
                MEDIUM -> Value.MEDIUM
                HIGH -> Value.HIGH
                XHIGH -> Value.XHIGH
                MAX -> Value.MAX
                AUTO -> Value.AUTO
                STANDARD -> Value.STANDARD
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
                LOW -> Known.LOW
                MEDIUM -> Known.MEDIUM
                HIGH -> Known.HIGH
                XHIGH -> Known.XHIGH
                MAX -> Known.MAX
                AUTO -> Known.AUTO
                STANDARD -> Known.STANDARD
                else -> throw OpenAIInvalidDataException("Unknown Quality: $value")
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
        fun validate(): Quality = apply {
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

            return other is Quality && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Legacy response format parameter for retired image models. Unsupported for GPT image models,
     * which always return base64-encoded images.
     */
    @Deprecated("deprecated")
    class ResponseFormat @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val URL = of("url")

            @JvmField val B64_JSON = of("b64_json")

            @JvmStatic fun of(value: String) = ResponseFormat(JsonField.of(value))
        }

        /** An enum containing [ResponseFormat]'s known values. */
        enum class Known {
            URL,
            B64_JSON,
        }

        /**
         * An enum containing [ResponseFormat]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ResponseFormat] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            URL,
            B64_JSON,
            /**
             * An enum member indicating that [ResponseFormat] was instantiated with an unknown
             * value.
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
                URL -> Value.URL
                B64_JSON -> Value.B64_JSON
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
                URL -> Known.URL
                B64_JSON -> Known.B64_JSON
                else -> throw OpenAIInvalidDataException("Unknown ResponseFormat: $value")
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
        fun validate(): ResponseFormat = apply {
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

            return other is ResponseFormat && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The size of the generated images. Defaults to `auto`. For `gpt-image-2`,
     * `gpt-image-2-2026-04-21`, `gpt-image-2.5-sunburst`, `gpt-image-2.5-sunburst-2026-09-08`,
     * `gpt-image-2.5-flare`, and `gpt-image-2.5-flare-2026-09-08`, arbitrary resolutions are
     * supported as `WIDTHxHEIGHT` strings, for example `1536x864`. Width and height must both be
     * divisible by 16 and the requested aspect ratio must be between 1:3 and 3:1. Resolutions above
     * `2560x1440` are experimental, and the maximum supported resolution is `3840x2160`. The
     * requested size must also satisfy the model's current pixel and edge limits. The standard
     * sizes `1024x1024`, `1536x1024`, and `1024x1536` are supported by the GPT image models; `auto`
     * is supported for models that allow automatic sizing.
     */
    class Size @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val _1024X1024 = of("1024x1024")

            @JvmField val _1536X1024 = of("1536x1024")

            @JvmField val _1024X1536 = of("1024x1536")

            @JvmField val AUTO = of("auto")

            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            @JvmField
            val _256X256 = of("256x256")

            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            @JvmField
            val _512X512 = of("512x512")

            @JvmStatic fun of(value: String) = Size(JsonField.of(value))
        }

        /** An enum containing [Size]'s known values. */
        enum class Known {
            _1024X1024,
            _1536X1024,
            _1024X1536,
            AUTO,
            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            _256X256,
            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            _512X512,
        }

        /**
         * An enum containing [Size]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Size] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _1024X1024,
            _1536X1024,
            _1024X1536,
            AUTO,
            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            _256X256,
            @Deprecated(
                "This legacy size suggestion is retained for SDK compatibility. Check the selected GPT image model's supported sizes."
            )
            _512X512,
            /** An enum member indicating that [Size] was instantiated with an unknown value. */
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
                _1024X1024 -> Value._1024X1024
                _1536X1024 -> Value._1536X1024
                _1024X1536 -> Value._1024X1536
                AUTO -> Value.AUTO
                _256X256 -> Value._256X256
                _512X512 -> Value._512X512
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
                _1024X1024 -> Known._1024X1024
                _1536X1024 -> Known._1536X1024
                _1024X1536 -> Known._1024X1536
                AUTO -> Known.AUTO
                _256X256 -> Known._256X256
                _512X512 -> Known._512X512
                else -> throw OpenAIInvalidDataException("Unknown Size: $value")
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
        fun validate(): Size = apply {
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

            return other is Size && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Selects the author model and reasoning effort for `output_format=svg`. Supply `svg.model`
     * when SVG model selection is enabled. Otherwise, omit this object. SVG output requires `n=1`
     * and cannot use streaming, partial images, or output compression. Use multipart fields such as
     * `svg[model]`.
     */
    class Svg
    private constructor(
        private val model: MultipartField<String>,
        private val reasoning: MultipartField<Reasoning>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        /**
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun model(): Optional<String> = model.value.getOptional("model")

        /**
         * Reasoning effort for SVG authoring. When omitted, uses the author model's default in both
         * Images and Responses.
         *
         * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun reasoning(): Optional<Reasoning> = reasoning.value.getOptional("reasoning")

        /**
         * Returns the raw multipart value of [model].
         *
         * Unlike [model], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): MultipartField<String> = model

        /**
         * Returns the raw multipart value of [reasoning].
         *
         * Unlike [reasoning], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("reasoning")
        @ExcludeMissing
        fun _reasoning(): MultipartField<Reasoning> = reasoning

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Svg]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Svg]. */
        class Builder internal constructor() {

            private var model: MultipartField<String> = MultipartField.of(null)
            private var reasoning: MultipartField<Reasoning> = MultipartField.of(null)
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(svg: Svg) = apply {
                model = svg.model
                reasoning = svg.reasoning
                additionalProperties = svg.additionalProperties.toMutableMap()
            }

            fun model(model: String) = model(MultipartField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary multipart value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: MultipartField<String>) = apply { this.model = model }

            /**
             * Reasoning effort for SVG authoring. When omitted, uses the author model's default in
             * both Images and Responses.
             */
            fun reasoning(reasoning: Reasoning?) = reasoning(MultipartField.of(reasoning))

            /** Alias for calling [Builder.reasoning] with `reasoning.orElse(null)`. */
            fun reasoning(reasoning: Optional<Reasoning>) = reasoning(reasoning.getOrNull())

            /**
             * Sets [Builder.reasoning] to an arbitrary multipart value.
             *
             * You should usually call [Builder.reasoning] with a well-typed [Reasoning] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reasoning(reasoning: MultipartField<Reasoning>) = apply {
                this.reasoning = reasoning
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
             * Returns an immutable instance of [Svg].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Svg = Svg(model, reasoning, additionalProperties.toMutableMap())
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
        fun validate(): Svg = apply {
            if (validated) {
                return@apply
            }

            model()
            reasoning().ifPresent { it.validate() }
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
         * Reasoning effort for SVG authoring. When omitted, uses the author model's default in both
         * Images and Responses.
         */
        class Reasoning
        private constructor(
            private val effort: MultipartField<ReasoningEffortEnum>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            /**
             * Controls how much effort the model should spend on reasoning for this request.
             *
             * @throws OpenAIInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun effort(): Optional<ReasoningEffortEnum> = effort.value.getOptional("effort")

            /**
             * Returns the raw multipart value of [effort].
             *
             * Unlike [effort], this method doesn't throw if the multipart field has an unexpected
             * type.
             */
            @JsonProperty("effort")
            @ExcludeMissing
            fun _effort(): MultipartField<ReasoningEffortEnum> = effort

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Reasoning]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Reasoning]. */
            class Builder internal constructor() {

                private var effort: MultipartField<ReasoningEffortEnum> = MultipartField.of(null)
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(reasoning: Reasoning) = apply {
                    effort = reasoning.effort
                    additionalProperties = reasoning.additionalProperties.toMutableMap()
                }

                /**
                 * Controls how much effort the model should spend on reasoning for this request.
                 */
                fun effort(effort: ReasoningEffortEnum) = effort(MultipartField.of(effort))

                /**
                 * Sets [Builder.effort] to an arbitrary multipart value.
                 *
                 * You should usually call [Builder.effort] with a well-typed [ReasoningEffortEnum]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun effort(effort: MultipartField<ReasoningEffortEnum>) = apply {
                    this.effort = effort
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
                 * Returns an immutable instance of [Reasoning].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Reasoning = Reasoning(effort, additionalProperties.toMutableMap())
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
            fun validate(): Reasoning = apply {
                if (validated) {
                    return@apply
                }

                effort().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OpenAIInvalidDataException) {
                    false
                }

            /** Controls how much effort the model should spend on reasoning for this request. */
            class ReasoningEffortEnum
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

                    @JvmField val NONE = of("none")

                    @JvmField val MINIMAL = of("minimal")

                    @JvmField val LOW = of("low")

                    @JvmField val MEDIUM = of("medium")

                    @JvmField val HIGH = of("high")

                    @JvmField val XHIGH = of("xhigh")

                    @JvmField val MAX = of("max")

                    @JvmStatic fun of(value: String) = ReasoningEffortEnum(JsonField.of(value))
                }

                /** An enum containing [ReasoningEffortEnum]'s known values. */
                enum class Known {
                    NONE,
                    MINIMAL,
                    LOW,
                    MEDIUM,
                    HIGH,
                    XHIGH,
                    MAX,
                }

                /**
                 * An enum containing [ReasoningEffortEnum]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [ReasoningEffortEnum] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    NONE,
                    MINIMAL,
                    LOW,
                    MEDIUM,
                    HIGH,
                    XHIGH,
                    MAX,
                    /**
                     * An enum member indicating that [ReasoningEffortEnum] was instantiated with an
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
                        NONE -> Value.NONE
                        MINIMAL -> Value.MINIMAL
                        LOW -> Value.LOW
                        MEDIUM -> Value.MEDIUM
                        HIGH -> Value.HIGH
                        XHIGH -> Value.XHIGH
                        MAX -> Value.MAX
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
                        NONE -> Known.NONE
                        MINIMAL -> Known.MINIMAL
                        LOW -> Known.LOW
                        MEDIUM -> Known.MEDIUM
                        HIGH -> Known.HIGH
                        XHIGH -> Known.XHIGH
                        MAX -> Known.MAX
                        else ->
                            throw OpenAIInvalidDataException("Unknown ReasoningEffortEnum: $value")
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
                fun validate(): ReasoningEffortEnum = apply {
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

                    return other is ReasoningEffortEnum && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Reasoning &&
                    effort == other.effort &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(effort, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Reasoning{effort=$effort, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Svg &&
                model == other.model &&
                reasoning == other.reasoning &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(model, reasoning, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Svg{model=$model, reasoning=$reasoning, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ImageEditParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ImageEditParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
