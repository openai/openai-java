package com.openai.client.okhttp

import com.openai.models.admin.organization.projects.apikeys.ApiKeyListParams
import com.openai.models.admin.organization.projects.apikeys.ApiKeyRetrieveParams
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectApiKeyStatusWireTest {
    @Test
    fun decodesStatusAndDeletionTime() {
        MockWebServer().use { server ->
            val populated = """{"id":"key_test","status":"inactive","deleted_at":1711888017}"""
            val explicitNull = """{"id":"key_test","status":"active","deleted_at":null}"""
            val omitted = """{"id":"key_test"}"""
            val list = """{"object":"list","data":[$populated],"has_more":false}"""
            for (body in listOf(populated, explicitNull, omitted, list)) {
                server.enqueue(
                    MockResponse().setHeader("Content-Type", "application/json").setBody(body)
                )
            }
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/").toString())
                    .apiKey("synthetic-key")
                    .adminApiKey("synthetic-admin-key")
                    .maxRetries(0)
                    .build()
            try {
                val keys = client.admin().organization().projects().apiKeys()
                val retrieve =
                    ApiKeyRetrieveParams.builder().projectId("proj_test").apiKeyId("key_test")
                val populatedKey = keys.retrieve(retrieve.includeDisabled(true).build())
                assertThat(populatedKey.status().get().asString()).isEqualTo("inactive")
                assertThat(populatedKey.deletedAt()).contains(1711888017L)
                val request = server.takeRequest()
                val detail = "/organization/projects/proj_test/api_keys/key_test"
                assertThat(request.path).isEqualTo("$detail?include_disabled=true")
                assertThat(request.getHeader("Authorization"))
                    .isEqualTo("Bearer synthetic-admin-key")

                val nullKey = keys.retrieve(retrieve.includeDisabled(false).build())
                assertThat(nullKey.status().get().asString()).isEqualTo("active")
                assertThat(nullKey._deletedAt().isNull()).isTrue()
                assertThat(server.takeRequest().path).isEqualTo("$detail?include_disabled=false")

                val priorKey =
                    keys.retrieve(
                        ApiKeyRetrieveParams.builder()
                            .projectId("proj_test")
                            .apiKeyId("key_test")
                            .build()
                    )
                assertThat(priorKey._status().isMissing()).isTrue()
                assertThat(priorKey._deletedAt().isMissing()).isTrue()
                assertThat(server.takeRequest().path).isEqualTo(detail)

                val page =
                    keys.list(
                        ApiKeyListParams.builder()
                            .projectId("proj_test")
                            .status(ApiKeyListParams.Status.INACTIVE)
                            .build()
                    )
                assertThat(page.items().single().status().get().asString()).isEqualTo("inactive")
                assertThat(page.items().single().deletedAt()).contains(1711888017L)
                assertThat(server.takeRequest().path)
                    .isEqualTo("/organization/projects/proj_test/api_keys?status=inactive")
            } finally {
                client.close()
            }
        }
    }
}
