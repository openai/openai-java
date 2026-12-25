// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.admin.organization.usage.CostModelFamily
import com.openai.models.admin.organization.usage.UsageAudioSpeechesParams
import com.openai.models.admin.organization.usage.UsageAudioTranscriptionsParams
import com.openai.models.admin.organization.usage.UsageCodeInterpreterSessionsParams
import com.openai.models.admin.organization.usage.UsageCompletionsParams
import com.openai.models.admin.organization.usage.UsageCostsParams
import com.openai.models.admin.organization.usage.UsageDecisionsParams
import com.openai.models.admin.organization.usage.UsageEmbeddingsParams
import com.openai.models.admin.organization.usage.UsageFileSearchCallsParams
import com.openai.models.admin.organization.usage.UsageImagesParams
import com.openai.models.admin.organization.usage.UsageModerationsParams
import com.openai.models.admin.organization.usage.UsageVectorStoresParams
import com.openai.models.admin.organization.usage.UsageWebSearchCallsParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class UsageServiceTest {

    @Test
    fun audioSpeeches() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.audioSpeeches(
                UsageAudioSpeechesParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageAudioSpeechesParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageAudioSpeechesParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun audioTranscriptions() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.audioTranscriptions(
                UsageAudioTranscriptionsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageAudioTranscriptionsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageAudioTranscriptionsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun codeInterpreterSessions() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.codeInterpreterSessions(
                UsageCodeInterpreterSessionsParams.builder()
                    .startTime(0L)
                    .bucketWidth(UsageCodeInterpreterSessionsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageCodeInterpreterSessionsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .page("page")
                    .addProjectId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun completions() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.completions(
                UsageCompletionsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .apiSource(UsageCompletionsParams.ApiSource.AGENTS_API)
                    .batch(true)
                    .bucketWidth(UsageCompletionsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageCompletionsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun costs() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.costs(
                UsageCostsParams.builder()
                    .startTime(1797465600L)
                    .addApiKeyId("string")
                    .apiSource(UsageCostsParams.ApiSource.AGENTS_API)
                    .bucketWidth(UsageCostsParams.BucketWidth._1D)
                    .endTime(1797552000L)
                    .addGroupBy(UsageCostsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addLineItem("string")
                    .addModelFamily(CostModelFamily.GPT_5_5)
                    .page("page")
                    .addProjectId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun decisions() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.decisions(
                UsageDecisionsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .batch(true)
                    .bucketWidth(UsageDecisionsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageDecisionsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun embeddings() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.embeddings(
                UsageEmbeddingsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageEmbeddingsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageEmbeddingsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun fileSearchCalls() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.fileSearchCalls(
                UsageFileSearchCallsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageFileSearchCallsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageFileSearchCallsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .addVectorStoreId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun images() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.images(
                UsageImagesParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageImagesParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageImagesParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addSize(UsageImagesParams.Size._256X256)
                    .addSource(UsageImagesParams.Source.IMAGE_GENERATION)
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun moderations() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.moderations(
                UsageModerationsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageModerationsParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageModerationsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun vectorStores() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.vectorStores(
                UsageVectorStoresParams.builder()
                    .startTime(0L)
                    .bucketWidth(UsageVectorStoresParams.BucketWidth._1M)
                    .endTime(0L)
                    .addGroupBy(UsageVectorStoresParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .page("page")
                    .addProjectId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun webSearchCalls() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val usageService = client.admin().organization().usage()

        val response =
            usageService.webSearchCalls(
                UsageWebSearchCallsParams.builder()
                    .startTime(0L)
                    .addApiKeyId("string")
                    .bucketWidth(UsageWebSearchCallsParams.BucketWidth._1M)
                    .addContextLevel(UsageWebSearchCallsParams.ContextLevel.LOW)
                    .endTime(0L)
                    .addGroupBy(UsageWebSearchCallsParams.GroupBy.PROJECT_ID)
                    .limit(0L)
                    .addModel("string")
                    .page("page")
                    .addProjectId("string")
                    .addUserId("string")
                    .build()
            )

        response.validate()
    }
}
