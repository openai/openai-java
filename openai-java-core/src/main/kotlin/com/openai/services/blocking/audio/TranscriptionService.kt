// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.audio

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.StreamResponse
import com.openai.models.audio.transcriptions.TranscriptionCreateParams
import com.openai.models.audio.transcriptions.TranscriptionCreateResponse
import com.openai.models.audio.transcriptions.TranscriptionStreamEvent
import java.util.function.Consumer

/** Turn audio into text or text into audio. */
interface TranscriptionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TranscriptionService

    /**
     * Transcribes audio into the input language. Use `gpt-transcribe` for files. The legacy models
     * used for diarization and timestamp examples are scheduled to
     * [shut down on February 26, 2027](https://developers.openai.com/api/docs/deprecations). These
     * formats require the indicated legacy models.
     *
     * Returns a transcription object in `json`, `diarized_json`, or `verbose_json` format, plain
     * text in `text`, `srt`, or `vtt` format, or a stream of transcript events. Supported formats
     * depend on the model.
     */
    fun create(params: TranscriptionCreateParams): TranscriptionCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TranscriptionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TranscriptionCreateResponse

    /**
     * Transcribes audio into the input language. Use `gpt-transcribe` for files. The legacy models
     * used for diarization and timestamp examples are scheduled to
     * [shut down on February 26, 2027](https://developers.openai.com/api/docs/deprecations). These
     * formats require the indicated legacy models.
     *
     * Returns a transcription object in `json`, `diarized_json`, or `verbose_json` format, plain
     * text in `text`, `srt`, or `vtt` format, or a stream of transcript events. Supported formats
     * depend on the model.
     */
    @MustBeClosed
    fun createStreaming(
        params: TranscriptionCreateParams
    ): StreamResponse<TranscriptionStreamEvent> = createStreaming(params, RequestOptions.none())

    /** @see createStreaming */
    @MustBeClosed
    fun createStreaming(
        params: TranscriptionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<TranscriptionStreamEvent>

    /**
     * A view of [TranscriptionService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TranscriptionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /audio/transcriptions`, but is otherwise the same
         * as [TranscriptionService.create].
         */
        @MustBeClosed
        fun create(
            params: TranscriptionCreateParams
        ): HttpResponseFor<TranscriptionCreateResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: TranscriptionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TranscriptionCreateResponse>

        /**
         * Returns a raw HTTP response for `post /audio/transcriptions`, but is otherwise the same
         * as [TranscriptionService.createStreaming].
         */
        @MustBeClosed
        fun createStreaming(
            params: TranscriptionCreateParams
        ): HttpResponseFor<StreamResponse<TranscriptionStreamEvent>> =
            createStreaming(params, RequestOptions.none())

        /** @see createStreaming */
        @MustBeClosed
        fun createStreaming(
            params: TranscriptionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<TranscriptionStreamEvent>>
    }
}
