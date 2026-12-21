package com.openai.client.okhttp

import com.openai.core.jsonMapper
import com.openai.models.admin.organization.webhooks.WebhookCreateParams
import com.openai.models.admin.organization.webhooks.WebhookListParams
import com.openai.models.admin.organization.webhooks.WebhookUpdateParams
import java.util.Optional
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookWireTest {
    @Test
    fun requestDiagnosticsOmitExtraHeadersAndQueryParameters() {
        val params =
            WebhookListParams.builder()
                .putAdditionalHeader("Cookie", "session=synthetic-cookie")
                .putAdditionalQueryParam("token", "synthetic-query")
                .build()
        assertThat(params.toString()).doesNotContain("synthetic-cookie", "synthetic-query")
        MockWebServer().use { server ->
            server.enqueue(
                MockResponse()
                    .setHeader("Content-Type", "application/json")
                    .setBody(
                        """{"object":"list","data":[],"has_more":false,"first_id":null,"last_id":null}"""
                    )
            )
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/").toString())
                    .adminApiKey("synthetic-admin-key")
                    .build()
            try {
                client.admin().organization().webhooks().list(params)
                val request = server.takeRequest()
                assertThat(request.getHeader("Cookie")).isEqualTo("session=synthetic-cookie")
                assertThat(request.requestUrl?.queryParameter("token")).isEqualTo("synthetic-query")
            } finally {
                client.close()
            }
        }
    }

    @Test
    fun decodesNullableFieldsOnRetrieveAndCreate() {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/").toString())
                    .apiKey("synthetic-project-key")
                    .adminApiKey("synthetic-admin-key")
                    .build()
            try {
                val webhooks = client.admin().organization().webhooks()
                val receiver = "https://example.invalid/webhook?token=synthetic-receiver"
                val mapper = jsonMapper()
                for (populated in listOf(true, false)) {
                    val updatedAt = if (populated) 1744200712L else null
                    val hint = if (populated) "whsec_...3841" else null
                    val fields =
                        """
                        "object":"webhook_endpoint","id":"whe_example","created_at":1744200000,
                        "updated_at":$updatedAt,"signing_secret_hint":${hint?.let { "\"$it\"" }},
                        "name":"Safety warnings","url":"$receiver",
                        "event_types":["safety.warning_issued"]
                        """
                            .trimIndent()
                    for (body in
                        listOf("{$fields}", """{$fields,"signing_secret":"synthetic-only"}""")) {
                        server.enqueue(
                            MockResponse()
                                .setHeader("Content-Type", "application/json")
                                .setBody(body)
                        )
                    }

                    val retrieved = webhooks.retrieve("whe_example")
                    val create =
                        WebhookCreateParams.builder()
                            .name("Safety warnings")
                            .url(receiver)
                            .addEventType("safety.warning_issued")
                            .build()
                    val created = webhooks.create(create)
                    val update =
                        WebhookUpdateParams.builder()
                            .webhookEndpointId("whe_example")
                            .url(receiver)
                            .build()
                    for (record in listOf(retrieved, created, create._body(), update._body())) {
                        assertThat(record.toString()).doesNotContain("synthetic-receiver")
                        val json = mapper.readTree(mapper.writeValueAsBytes(record))
                        assertThat(json["url"].asText()).isEqualTo(receiver)
                    }
                    assertThat(create.toString()).doesNotContain("synthetic-receiver")
                    assertThat(update.toString()).doesNotContain("synthetic-receiver")
                    assertThat(retrieved.url()).contains(receiver)
                    assertThat(created.url()).contains(receiver)
                    assertThat(create.url()).contains(receiver)
                    assertThat(update.url()).contains(receiver)
                    assertThat(retrieved.updatedAt()).isEqualTo(Optional.ofNullable(updatedAt))
                    assertThat(retrieved.signingSecretHint()).isEqualTo(Optional.ofNullable(hint))
                    assertThat(created.updatedAt()).isEqualTo(Optional.ofNullable(updatedAt))
                    assertThat(created.signingSecretHint()).isEqualTo(Optional.ofNullable(hint))
                    assertThat(created.signingSecret()).contains("synthetic-only")
                    assertThat(created.toString()).doesNotContain("synthetic-only")
                    val serialized = mapper.readTree(mapper.writeValueAsBytes(created))
                    assertThat(serialized["signing_secret"].asText()).isEqualTo("synthetic-only")

                    val path = "/organization/webhook_endpoints"
                    for ((verb, route) in listOf("GET" to "$path/whe_example", "POST" to path)) {
                        val request = server.takeRequest()
                        assertThat(request.method).isEqualTo(verb)
                        assertThat(request.path).isEqualTo(route)
                        assertThat(request.getHeader("Authorization"))
                            .isEqualTo("Bearer synthetic-admin-key")
                    }
                }
            } finally {
                client.close()
            }
        }
    }
}
