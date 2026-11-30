// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.http.HttpResponseFor
import com.openai.models.evals.EvalCreateParams
import com.openai.models.evals.EvalCreateResponse
import com.openai.models.evals.EvalDeleteParams
import com.openai.models.evals.EvalDeleteResponse
import com.openai.models.evals.EvalListPageAsync
import com.openai.models.evals.EvalListParams
import com.openai.models.evals.EvalRetrieveParams
import com.openai.models.evals.EvalRetrieveResponse
import com.openai.models.evals.EvalUpdateParams
import com.openai.models.evals.EvalUpdateResponse
import com.openai.services.async.evals.RunServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage and run evals in the OpenAI platform. */
@Deprecated(
    "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
)
interface EvalServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvalServiceAsync

    /** Manage and run evals in the OpenAI platform. */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun runs(): RunServiceAsync =
        throw UnsupportedOperationException("Subservice is not supported by this implementation")

    /**
     * Create the structure of an evaluation that can be used to test a model's performance. An
     * evaluation is a set of testing criteria and the config for a data source, which dictates the
     * schema of the data used in the evaluation. After creating an evaluation, you can run it on
     * different models and model parameters. We support several types of graders and datasources.
     * For more information, see the
     * [Evals guide](https://developers.openai.com/api/docs/guides/evals).
     *
     * Deprecated. OpenAI scheduled the shutdown of the Evals API for November
     * 30, 2026. [Migrate to Promptfoo](https://developers.openai.com/cookbook/examples/evaluation/moving-from-openai-evals-to-promptfoo).
     */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun create(params: EvalCreateParams): CompletableFuture<EvalCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun create(
        params: EvalCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalCreateResponse>

    /**
     * Get an evaluation by ID.
     *
     * Deprecated. OpenAI scheduled the shutdown of the Evals API for November
     * 30, 2026. [Migrate to Promptfoo](https://developers.openai.com/cookbook/examples/evaluation/moving-from-openai-evals-to-promptfoo).
     */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(evalId: String): CompletableFuture<EvalRetrieveResponse> =
        retrieve(evalId, EvalRetrieveParams.none())

    /** @see retrieve */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(
        evalId: String,
        params: EvalRetrieveParams = EvalRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalRetrieveResponse> =
        retrieve(params.toBuilder().evalId(evalId).build(), requestOptions)

    /** @see retrieve */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(
        evalId: String,
        params: EvalRetrieveParams = EvalRetrieveParams.none(),
    ): CompletableFuture<EvalRetrieveResponse> = retrieve(evalId, params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(
        params: EvalRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalRetrieveResponse>

    /** @see retrieve */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(params: EvalRetrieveParams): CompletableFuture<EvalRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun retrieve(
        evalId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvalRetrieveResponse> =
        retrieve(evalId, EvalRetrieveParams.none(), requestOptions)

    /**
     * Update certain properties of an evaluation.
     *
     * Deprecated. OpenAI scheduled the shutdown of the Evals API for November
     * 30, 2026. [Migrate to Promptfoo](https://developers.openai.com/cookbook/examples/evaluation/moving-from-openai-evals-to-promptfoo).
     */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(evalId: String): CompletableFuture<EvalUpdateResponse> =
        update(evalId, EvalUpdateParams.none())

    /** @see update */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(
        evalId: String,
        params: EvalUpdateParams = EvalUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalUpdateResponse> =
        update(params.toBuilder().evalId(evalId).build(), requestOptions)

    /** @see update */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(
        evalId: String,
        params: EvalUpdateParams = EvalUpdateParams.none(),
    ): CompletableFuture<EvalUpdateResponse> = update(evalId, params, RequestOptions.none())

    /** @see update */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(
        params: EvalUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalUpdateResponse>

    /** @see update */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(params: EvalUpdateParams): CompletableFuture<EvalUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun update(
        evalId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvalUpdateResponse> =
        update(evalId, EvalUpdateParams.none(), requestOptions)

    /**
     * List evaluations for a project.
     *
     * Deprecated. OpenAI scheduled the shutdown of the Evals API for November
     * 30, 2026. [Migrate to Promptfoo](https://developers.openai.com/cookbook/examples/evaluation/moving-from-openai-evals-to-promptfoo).
     */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun list(): CompletableFuture<EvalListPageAsync> = list(EvalListParams.none())

    /** @see list */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun list(
        params: EvalListParams = EvalListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalListPageAsync>

    /** @see list */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun list(params: EvalListParams = EvalListParams.none()): CompletableFuture<EvalListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun list(requestOptions: RequestOptions): CompletableFuture<EvalListPageAsync> =
        list(EvalListParams.none(), requestOptions)

    /**
     * Delete an evaluation.
     *
     * Deprecated. OpenAI scheduled the shutdown of the Evals API for November
     * 30, 2026. [Migrate to Promptfoo](https://developers.openai.com/cookbook/examples/evaluation/moving-from-openai-evals-to-promptfoo).
     */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(evalId: String): CompletableFuture<EvalDeleteResponse> =
        delete(evalId, EvalDeleteParams.none())

    /** @see delete */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(
        evalId: String,
        params: EvalDeleteParams = EvalDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalDeleteResponse> =
        delete(params.toBuilder().evalId(evalId).build(), requestOptions)

    /** @see delete */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(
        evalId: String,
        params: EvalDeleteParams = EvalDeleteParams.none(),
    ): CompletableFuture<EvalDeleteResponse> = delete(evalId, params, RequestOptions.none())

    /** @see delete */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(
        params: EvalDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvalDeleteResponse>

    /** @see delete */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(params: EvalDeleteParams): CompletableFuture<EvalDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    fun delete(
        evalId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvalDeleteResponse> =
        delete(evalId, EvalDeleteParams.none(), requestOptions)

    /** A view of [EvalServiceAsync] that provides access to raw HTTP responses for each method. */
    @Deprecated(
        "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
    )
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvalServiceAsync.WithRawResponse

        /** Manage and run evals in the OpenAI platform. */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun runs(): RunServiceAsync.WithRawResponse =
            throw UnsupportedOperationException(
                "Subservice is not supported by this implementation"
            )

        /**
         * Returns a raw HTTP response for `post /evals`, but is otherwise the same as
         * [EvalServiceAsync.create].
         */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun create(
            params: EvalCreateParams
        ): CompletableFuture<HttpResponseFor<EvalCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun create(
            params: EvalCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /evals/{eval_id}`, but is otherwise the same as
         * [EvalServiceAsync.retrieve].
         */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(evalId: String): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>> =
            retrieve(evalId, EvalRetrieveParams.none())

        /** @see retrieve */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(
            evalId: String,
            params: EvalRetrieveParams = EvalRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>> =
            retrieve(params.toBuilder().evalId(evalId).build(), requestOptions)

        /** @see retrieve */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(
            evalId: String,
            params: EvalRetrieveParams = EvalRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>> =
            retrieve(evalId, params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(
            params: EvalRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>>

        /** @see retrieve */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(
            params: EvalRetrieveParams
        ): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun retrieve(
            evalId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvalRetrieveResponse>> =
            retrieve(evalId, EvalRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /evals/{eval_id}`, but is otherwise the same as
         * [EvalServiceAsync.update].
         */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(evalId: String): CompletableFuture<HttpResponseFor<EvalUpdateResponse>> =
            update(evalId, EvalUpdateParams.none())

        /** @see update */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(
            evalId: String,
            params: EvalUpdateParams = EvalUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalUpdateResponse>> =
            update(params.toBuilder().evalId(evalId).build(), requestOptions)

        /** @see update */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(
            evalId: String,
            params: EvalUpdateParams = EvalUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<EvalUpdateResponse>> =
            update(evalId, params, RequestOptions.none())

        /** @see update */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(
            params: EvalUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalUpdateResponse>>

        /** @see update */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(
            params: EvalUpdateParams
        ): CompletableFuture<HttpResponseFor<EvalUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun update(
            evalId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvalUpdateResponse>> =
            update(evalId, EvalUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /evals`, but is otherwise the same as
         * [EvalServiceAsync.list].
         */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun list(): CompletableFuture<HttpResponseFor<EvalListPageAsync>> =
            list(EvalListParams.none())

        /** @see list */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun list(
            params: EvalListParams = EvalListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalListPageAsync>>

        /** @see list */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun list(
            params: EvalListParams = EvalListParams.none()
        ): CompletableFuture<HttpResponseFor<EvalListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<EvalListPageAsync>> =
            list(EvalListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /evals/{eval_id}`, but is otherwise the same as
         * [EvalServiceAsync.delete].
         */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(evalId: String): CompletableFuture<HttpResponseFor<EvalDeleteResponse>> =
            delete(evalId, EvalDeleteParams.none())

        /** @see delete */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(
            evalId: String,
            params: EvalDeleteParams = EvalDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalDeleteResponse>> =
            delete(params.toBuilder().evalId(evalId).build(), requestOptions)

        /** @see delete */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(
            evalId: String,
            params: EvalDeleteParams = EvalDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<EvalDeleteResponse>> =
            delete(evalId, params, RequestOptions.none())

        /** @see delete */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(
            params: EvalDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvalDeleteResponse>>

        /** @see delete */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(
            params: EvalDeleteParams
        ): CompletableFuture<HttpResponseFor<EvalDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @Deprecated(
            "The Evals API is deprecated. OpenAI scheduled its shutdown for November 30, 2026. Use Promptfoo instead."
        )
        fun delete(
            evalId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvalDeleteResponse>> =
            delete(evalId, EvalDeleteParams.none(), requestOptions)
    }
}
