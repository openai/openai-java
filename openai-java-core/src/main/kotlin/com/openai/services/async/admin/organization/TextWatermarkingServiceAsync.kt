// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.textwatermarking.OrganizationTextWatermarking
import com.openai.models.admin.organization.textwatermarking.TextWatermarkingRetrieveParams
import com.openai.models.admin.organization.textwatermarking.TextWatermarkingUpdateParams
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
     * Get the organization's default text watermarking model selection. Available only to
     * organizations enabled for text watermarking. Otherwise, returns HTTP 403 with code
     * text_watermarking_unavailable, even with a valid Admin API key.
     */
    fun retrieve(): CompletableFuture<OrganizationTextWatermarking> =
        retrieve(TextWatermarkingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationTextWatermarking>

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none()
    ): CompletableFuture<OrganizationTextWatermarking> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): CompletableFuture<OrganizationTextWatermarking> =
        retrieve(TextWatermarkingRetrieveParams.none(), requestOptions)

    /**
     * Replace the organization's default text watermarking model selection. The bare model ID
     * covers every `service_tier` except `ultrafast`, including `default`, `flex`, `fast`, and
     * `priority`. For `auto`, the resolved tier determines the selection. To enable both regular
     * and ultrafast requests where supported, send `{"enabled_model_ids":
     * ["gpt-6.2-sol", "gpt-6.2-sol (ultrafast)"]}`. Use the suffix only in watermarking settings.
     * Keep the bare model ID in generation requests. Available only to organizations enabled for
     * text watermarking. Otherwise, returns HTTP 403 with code text_watermarking_unavailable, even
     * with a valid Admin API key.
     */
    fun update(): CompletableFuture<OrganizationTextWatermarking> =
        update(TextWatermarkingUpdateParams.none())

    /** @see update */
    fun update(
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationTextWatermarking>

    /** @see update */
    fun update(
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none()
    ): CompletableFuture<OrganizationTextWatermarking> = update(params, RequestOptions.none())

    /** @see update */
    fun update(requestOptions: RequestOptions): CompletableFuture<OrganizationTextWatermarking> =
        update(TextWatermarkingUpdateParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `get /organization/text_watermarking`, but is otherwise
         * the same as [TextWatermarkingServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            retrieve(TextWatermarkingRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>>

        /** @see retrieve */
        fun retrieve(
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            retrieve(TextWatermarkingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/text_watermarking`, but is otherwise
         * the same as [TextWatermarkingServiceAsync.update].
         */
        fun update(): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            update(TextWatermarkingUpdateParams.none())

        /** @see update */
        fun update(
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>>

        /** @see update */
        fun update(
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationTextWatermarking>> =
            update(TextWatermarkingUpdateParams.none(), requestOptions)
    }
}
