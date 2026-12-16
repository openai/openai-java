// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.google.errorprone.annotations.MustBeClosed
import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.admin.organization.textwatermarking.OrganizationTextWatermarking
import com.openai.models.admin.organization.textwatermarking.TextWatermarkingRetrieveParams
import com.openai.models.admin.organization.textwatermarking.TextWatermarkingUpdateParams
import java.util.function.Consumer

interface TextWatermarkingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TextWatermarkingService

    /**
     * Get the organization's default text watermarking model selection. Available only to
     * organizations enabled for text watermarking. Otherwise, returns HTTP 403 with code
     * text_watermarking_unavailable, even with a valid Admin API key.
     */
    fun retrieve(): OrganizationTextWatermarking = retrieve(TextWatermarkingRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationTextWatermarking

    /** @see retrieve */
    fun retrieve(
        params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none()
    ): OrganizationTextWatermarking = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): OrganizationTextWatermarking =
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
    fun update(): OrganizationTextWatermarking = update(TextWatermarkingUpdateParams.none())

    /** @see update */
    fun update(
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrganizationTextWatermarking

    /** @see update */
    fun update(
        params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none()
    ): OrganizationTextWatermarking = update(params, RequestOptions.none())

    /** @see update */
    fun update(requestOptions: RequestOptions): OrganizationTextWatermarking =
        update(TextWatermarkingUpdateParams.none(), requestOptions)

    /**
     * A view of [TextWatermarkingService] that provides access to raw HTTP responses for each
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
        ): TextWatermarkingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /organization/text_watermarking`, but is otherwise
         * the same as [TextWatermarkingService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<OrganizationTextWatermarking> =
            retrieve(TextWatermarkingRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationTextWatermarking>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: TextWatermarkingRetrieveParams = TextWatermarkingRetrieveParams.none()
        ): HttpResponseFor<OrganizationTextWatermarking> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            requestOptions: RequestOptions
        ): HttpResponseFor<OrganizationTextWatermarking> =
            retrieve(TextWatermarkingRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /organization/text_watermarking`, but is otherwise
         * the same as [TextWatermarkingService.update].
         */
        @MustBeClosed
        fun update(): HttpResponseFor<OrganizationTextWatermarking> =
            update(TextWatermarkingUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrganizationTextWatermarking>

        /** @see update */
        @MustBeClosed
        fun update(
            params: TextWatermarkingUpdateParams = TextWatermarkingUpdateParams.none()
        ): HttpResponseFor<OrganizationTextWatermarking> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(requestOptions: RequestOptions): HttpResponseFor<OrganizationTextWatermarking> =
            update(TextWatermarkingUpdateParams.none(), requestOptions)
    }
}
