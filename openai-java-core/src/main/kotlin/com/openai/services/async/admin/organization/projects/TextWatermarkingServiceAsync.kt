// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.projects.textwatermarking.ProjectTextWatermarking
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingRetrieveParams
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TextWatermarkingServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TextWatermarkingServiceAsync

    /**
     * Get a project's effective text watermarking model selection. If the project cannot see all
     * selected fine-tuned models, the read fails with HTTP 409 and `error.code` set to
     * `text_watermarking_selection_incomplete`. Restore access to read the full list. The saved
     * selection stays intact. Available only to organizations enabled for text watermarking.
     * Otherwise, returns HTTP 403 with code text_watermarking_unavailable, even with a valid Admin
     * API key.
     */
    fun retrieve(projectId: String): CompletableFuture<ProjectTextWatermarking> =
        retrieve(projectId, TextWatermarkingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectTextWatermarking> =
        retrieve(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
    ): CompletableFuture<ProjectTextWatermarking> =
        retrieve(projectId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectTextWatermarking>

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams
    ): CompletableFuture<ProjectTextWatermarking> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        projectId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ProjectTextWatermarking> =
        retrieve(projectId, TextWatermarkingRetrieveParams.none(), requestOptions)

    /**
     * Replace a project's text watermarking selection or restore the organization default. The bare
     * model ID covers every `service_tier` except `ultrafast`, including `default`, `flex`, `fast`,
     * and `priority`. For `auto`, the resolved tier determines the selection. To enable both
     * regular and ultrafast requests where supported, send `{"enabled_model_ids":
     * ["gpt-5.6-sol", "gpt-5.6-sol (ultrafast)"]}`. Use the suffix only in watermarking settings.
     * Keep the bare model ID in generation requests. An empty object reads the current settings
     * without changing them. If the project cannot see all selected fine-tuned models, the read
     * fails with HTTP 409 and `error.code` set to `text_watermarking_selection_incomplete`. Restore
     * access to read the full list. The saved selection stays intact. A concurrent write can also
     * return HTTP 409 with a null error code. In that case, read the latest settings and retry.
     * Available only to organizations enabled for text watermarking. Otherwise, returns HTTP 403
     * with code text_watermarking_unavailable, even with a valid Admin API key.
     */
    fun update(projectId: String): CompletableFuture<ProjectTextWatermarking> =
        update(projectId, TextWatermarkingUpdateParams.none())

    /** @see update */
    fun update(
        projectId: String,
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectTextWatermarking> =
        update(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see update */
    fun update(
        projectId: String,
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
    ): CompletableFuture<ProjectTextWatermarking> = update(projectId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TextWatermarkingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectTextWatermarking>

    /** @see update */
    fun update(params: TextWatermarkingUpdateParams): CompletableFuture<ProjectTextWatermarking> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        projectId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ProjectTextWatermarking> =
        update(projectId, TextWatermarkingUpdateParams.none(), requestOptions)

    /**
     * A view of [TextWatermarkingServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TextWatermarkingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /organization/projects/{project_id}/text_watermarking`, but is otherwise the same as
         * [TextWatermarkingServiceAsync.retrieve].
         */
        fun retrieve(
            projectId: String
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            retrieve(projectId, TextWatermarkingRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            retrieve(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            retrieve(projectId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TextWatermarkingRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>>

        /** @see retrieve */
        fun retrieve(
            params: TextWatermarkingRetrieveParams
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            projectId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            retrieve(projectId, TextWatermarkingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /organization/projects/{project_id}/text_watermarking`, but is otherwise the same as
         * [TextWatermarkingServiceAsync.update].
         */
        fun update(projectId: String): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            update(projectId, TextWatermarkingUpdateParams.none())

        /** @see update */
        fun update(
            projectId: String,
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            update(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see update */
        fun update(
            projectId: String,
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            update(projectId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TextWatermarkingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>>

        /** @see update */
        fun update(
            params: TextWatermarkingUpdateParams
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            projectId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ProjectTextWatermarking>> =
            update(projectId, TextWatermarkingUpdateParams.none(), requestOptions)
    }
}
