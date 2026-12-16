// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.core.ClientOptions
import com.openai.core.RequestOptions
import com.openai.core.SecurityOptions
import com.openai.core.handlers.errorBodyHandler
import com.openai.core.handlers.errorHandler
import com.openai.core.handlers.jsonHandler
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.core.http.HttpResponseFor
import com.openai.core.http.parseable
import com.openai.core.prepareAsync
import com.openai.models.admin.organization.usage.UsageAudioSpeechesParams
import com.openai.models.admin.organization.usage.UsageAudioSpeechesResponse
import com.openai.models.admin.organization.usage.UsageAudioTranscriptionsParams
import com.openai.models.admin.organization.usage.UsageAudioTranscriptionsResponse
import com.openai.models.admin.organization.usage.UsageCodeInterpreterSessionsParams
import com.openai.models.admin.organization.usage.UsageCodeInterpreterSessionsResponse
import com.openai.models.admin.organization.usage.UsageCompletionsParams
import com.openai.models.admin.organization.usage.UsageCompletionsResponse
import com.openai.models.admin.organization.usage.UsageCostsParams
import com.openai.models.admin.organization.usage.UsageCostsResponse
import com.openai.models.admin.organization.usage.UsageDecisionsParams
import com.openai.models.admin.organization.usage.UsageDecisionsResponse
import com.openai.models.admin.organization.usage.UsageEmbeddingsParams
import com.openai.models.admin.organization.usage.UsageEmbeddingsResponse
import com.openai.models.admin.organization.usage.UsageFileSearchCallsParams
import com.openai.models.admin.organization.usage.UsageFileSearchCallsResponse
import com.openai.models.admin.organization.usage.UsageImagesParams
import com.openai.models.admin.organization.usage.UsageImagesResponse
import com.openai.models.admin.organization.usage.UsageModerationsParams
import com.openai.models.admin.organization.usage.UsageModerationsResponse
import com.openai.models.admin.organization.usage.UsageVectorStoresParams
import com.openai.models.admin.organization.usage.UsageVectorStoresResponse
import com.openai.models.admin.organization.usage.UsageWebSearchCallsParams
import com.openai.models.admin.organization.usage.UsageWebSearchCallsResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class UsageServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    UsageServiceAsync {

    private val withRawResponse: UsageServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): UsageServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UsageServiceAsync =
        UsageServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun audioSpeeches(
        params: UsageAudioSpeechesParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageAudioSpeechesResponse> =
        // get /organization/usage/audio_speeches
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().audioSpeeches(params, requestOptions).thenApply { it.parse() }
        }

    override fun audioTranscriptions(
        params: UsageAudioTranscriptionsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageAudioTranscriptionsResponse> =
        // get /organization/usage/audio_transcriptions
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().audioTranscriptions(params, requestOptions).thenApply { it.parse() }
        }

    override fun codeInterpreterSessions(
        params: UsageCodeInterpreterSessionsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageCodeInterpreterSessionsResponse> =
        // get /organization/usage/code_interpreter_sessions
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().codeInterpreterSessions(params, requestOptions).thenApply {
                it.parse()
            }
        }

    override fun completions(
        params: UsageCompletionsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageCompletionsResponse> =
        // get /organization/usage/completions
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().completions(params, requestOptions).thenApply { it.parse() }
        }

    override fun costs(
        params: UsageCostsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageCostsResponse> =
        // get /organization/costs
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().costs(params, requestOptions).thenApply { it.parse() }
        }

    override fun decisions(
        params: UsageDecisionsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageDecisionsResponse> =
        // get /organization/usage/decisions
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().decisions(params, requestOptions).thenApply { it.parse() }
        }

    override fun embeddings(
        params: UsageEmbeddingsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageEmbeddingsResponse> =
        // get /organization/usage/embeddings
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().embeddings(params, requestOptions).thenApply { it.parse() }
        }

    override fun fileSearchCalls(
        params: UsageFileSearchCallsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageFileSearchCallsResponse> =
        // get /organization/usage/file_search_calls
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().fileSearchCalls(params, requestOptions).thenApply { it.parse() }
        }

    override fun images(
        params: UsageImagesParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageImagesResponse> =
        // get /organization/usage/images
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().images(params, requestOptions).thenApply { it.parse() }
        }

    override fun moderations(
        params: UsageModerationsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageModerationsResponse> =
        // get /organization/usage/moderations
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().moderations(params, requestOptions).thenApply { it.parse() }
        }

    override fun vectorStores(
        params: UsageVectorStoresParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageVectorStoresResponse> =
        // get /organization/usage/vector_stores
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().vectorStores(params, requestOptions).thenApply { it.parse() }
        }

    override fun webSearchCalls(
        params: UsageWebSearchCallsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UsageWebSearchCallsResponse> =
        // get /organization/usage/web_search_calls
        requestOptions.observeCallAsync(clientOptions) { requestOptions ->
            withRawResponse().webSearchCalls(params, requestOptions).thenApply { it.parse() }
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UsageServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UsageServiceAsync.WithRawResponse =
            UsageServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val audioSpeechesHandler: Handler<UsageAudioSpeechesResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageAudioSpeechesResponse::class.javaObjectType)

        override fun audioSpeeches(
            params: UsageAudioSpeechesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageAudioSpeechesResponse>> =
            requestOptions.observeCallAsync(clientOptions) { audioSpeechesRaw(params, it) }

        private fun audioSpeechesRaw(
            params: UsageAudioSpeechesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageAudioSpeechesResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "audio_speeches")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { audioSpeechesHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val audioTranscriptionsHandler: Handler<UsageAudioTranscriptionsResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                UsageAudioTranscriptionsResponse::class.javaObjectType,
            )

        override fun audioTranscriptions(
            params: UsageAudioTranscriptionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageAudioTranscriptionsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { audioTranscriptionsRaw(params, it) }

        private fun audioTranscriptionsRaw(
            params: UsageAudioTranscriptionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageAudioTranscriptionsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "audio_transcriptions")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { audioTranscriptionsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val codeInterpreterSessionsHandler: Handler<UsageCodeInterpreterSessionsResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                UsageCodeInterpreterSessionsResponse::class.javaObjectType,
            )

        override fun codeInterpreterSessions(
            params: UsageCodeInterpreterSessionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCodeInterpreterSessionsResponse>> =
            requestOptions.observeCallAsync(clientOptions) {
                codeInterpreterSessionsRaw(params, it)
            }

        private fun codeInterpreterSessionsRaw(
            params: UsageCodeInterpreterSessionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCodeInterpreterSessionsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "code_interpreter_sessions")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { codeInterpreterSessionsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val completionsHandler: Handler<UsageCompletionsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageCompletionsResponse::class.javaObjectType)

        override fun completions(
            params: UsageCompletionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCompletionsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { completionsRaw(params, it) }

        private fun completionsRaw(
            params: UsageCompletionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCompletionsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "completions")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { completionsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val costsHandler: Handler<UsageCostsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageCostsResponse::class.javaObjectType)

        override fun costs(
            params: UsageCostsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCostsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { costsRaw(params, it) }

        private fun costsRaw(
            params: UsageCostsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageCostsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "costs")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { costsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val decisionsHandler: Handler<UsageDecisionsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageDecisionsResponse::class.javaObjectType)

        override fun decisions(
            params: UsageDecisionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageDecisionsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { decisionsRaw(params, it) }

        private fun decisionsRaw(
            params: UsageDecisionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageDecisionsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "decisions")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { decisionsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val embeddingsHandler: Handler<UsageEmbeddingsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageEmbeddingsResponse::class.javaObjectType)

        override fun embeddings(
            params: UsageEmbeddingsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageEmbeddingsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { embeddingsRaw(params, it) }

        private fun embeddingsRaw(
            params: UsageEmbeddingsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageEmbeddingsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "embeddings")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { embeddingsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val fileSearchCallsHandler: Handler<UsageFileSearchCallsResponse> =
            jsonHandler(
                clientOptions.jsonMapper,
                UsageFileSearchCallsResponse::class.javaObjectType,
            )

        override fun fileSearchCalls(
            params: UsageFileSearchCallsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageFileSearchCallsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { fileSearchCallsRaw(params, it) }

        private fun fileSearchCallsRaw(
            params: UsageFileSearchCallsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageFileSearchCallsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "file_search_calls")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { fileSearchCallsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val imagesHandler: Handler<UsageImagesResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageImagesResponse::class.javaObjectType)

        override fun images(
            params: UsageImagesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageImagesResponse>> =
            requestOptions.observeCallAsync(clientOptions) { imagesRaw(params, it) }

        private fun imagesRaw(
            params: UsageImagesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageImagesResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "images")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { imagesHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val moderationsHandler: Handler<UsageModerationsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageModerationsResponse::class.javaObjectType)

        override fun moderations(
            params: UsageModerationsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageModerationsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { moderationsRaw(params, it) }

        private fun moderationsRaw(
            params: UsageModerationsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageModerationsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "moderations")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { moderationsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val vectorStoresHandler: Handler<UsageVectorStoresResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageVectorStoresResponse::class.javaObjectType)

        override fun vectorStores(
            params: UsageVectorStoresParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageVectorStoresResponse>> =
            requestOptions.observeCallAsync(clientOptions) { vectorStoresRaw(params, it) }

        private fun vectorStoresRaw(
            params: UsageVectorStoresParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageVectorStoresResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "vector_stores")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { vectorStoresHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val webSearchCallsHandler: Handler<UsageWebSearchCallsResponse> =
            jsonHandler(clientOptions.jsonMapper, UsageWebSearchCallsResponse::class.javaObjectType)

        override fun webSearchCalls(
            params: UsageWebSearchCallsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageWebSearchCallsResponse>> =
            requestOptions.observeCallAsync(clientOptions) { webSearchCallsRaw(params, it) }

        private fun webSearchCallsRaw(
            params: UsageWebSearchCallsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UsageWebSearchCallsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("organization", "usage", "web_search_calls")
                    .build()
                    .prepareAsync(
                        clientOptions,
                        params,
                        SecurityOptions.builder().adminApiKeyAuth(true).build(),
                    )
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { webSearchCallsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
