package com.openai.client.okhttp

import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.RequestOptions
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.OrganizationRetrieveParams
import com.openai.models.admin.organization.OrganizationUpdateParams
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams.Creation
import com.openai.services.async.admin.OrganizationServiceAsync
import com.openai.services.blocking.admin.OrganizationService
import java.util.concurrent.TimeUnit
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatIllegalStateException
import org.junit.jupiter.api.Test

internal class OrganizationSettingsResponseTest {
    @Test
    fun preservesNullableOrganizationSettingsValues() {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .adminApiKey("synthetic-admin-key")
                    .baseUrl(server.url("/v1/").toString())
                    .maxRetries(0)
                    .build()
            try {
                val organization = client.admin().organization()
                for (hasValues in listOf(true, false)) {
                    val title = "Synthetic organization".takeIf { hasValues }
                    val name = "synthetic-organization".takeIf { hasValues }
                    val description = "Synthetic description".takeIf { hasValues }
                    val profile =
                        if (hasValues) {
                            """"title":"$title","name":"$name","description":"$description""""
                        } else {
                            """"title":null,"name":null,"description":null"""
                        }
                    server.enqueue(
                        json(
                            """{"object":"organization","id":"org_synthetic","created_at":123,"personal":false,$profile}"""
                        )
                    )
                    val response = organization.retrieve()
                    assertThat(response.title().orElse(null)).isEqualTo(title)
                    assertThat(response.name().orElse(null)).isEqualTo(name)
                    assertThat(response.description().orElse(null)).isEqualTo(description)
                    assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                        .isEqualTo("/v1/organization")

                    val creation =
                        if (hasValues) {
                            """{"service_account_keys":{"allowed":true},"user_owned_project_keys":{"allowed":false}}"""
                        } else {
                            "null"
                        }
                    server.enqueue(
                        json("""{"object":"organization.api_key_settings","creation":$creation}""")
                    )
                    val settings = organization.apiKeySettings().retrieve().creation().orElse(null)
                    if (hasValues) {
                        assertThat(settings?.serviceAccountKeysOrThrow()?.allowedOrThrow())
                            .isEqualTo(true)
                        assertThat(settings?.userOwnedProjectKeysOrThrow()?.allowedOrThrow())
                            .isEqualTo(false)
                    } else {
                        assertThat(settings).isNull()
                    }
                    assertThat(server.takeRequest(1, TimeUnit.SECONDS)?.path)
                        .isEqualTo("/v1/organization/api_key_settings")
                }
            } finally {
                client.close()
            }
        }
    }

    @Test
    fun keepsProfileMethodsCompatibleWithExistingImplementations() {
        val services =
            listOf(
                OrganizationService::class.java,
                OrganizationService.WithRawResponse::class.java,
                OrganizationServiceAsync::class.java,
                OrganizationServiceAsync.WithRawResponse::class.java,
            )
        for (service in services) {
            assertThat(
                    service
                        .getMethod(
                            "retrieve",
                            OrganizationRetrieveParams::class.java,
                            RequestOptions::class.java,
                        )
                        .isDefault
                )
                .isTrue()
            assertThat(
                    service
                        .getMethod(
                            "update",
                            OrganizationUpdateParams::class.java,
                            RequestOptions::class.java,
                        )
                        .isDefault
                )
                .isTrue()
            val updates = service.methods.filter { it.name == "update" }
            assertThat(updates).isNotEmpty()
            assertThat(updates).allMatch { method ->
                method.parameterTypes.any {
                    it == OrganizationUpdateParams::class.java ||
                        it == OrganizationUpdateParams.Body::class.java
                }
            }
        }
    }

    @Test
    fun writesEitherProfileFieldIncludingAnEmptyDescription() {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .adminApiKey("synthetic-admin-key")
                    .baseUrl(server.url("/v1/").toString())
                    .maxRetries(0)
                    .build()
            try {
                val updates =
                    listOf(
                        OrganizationUpdateParams.builder()
                            .body(
                                OrganizationUpdateParams.Body.TitleUpdate.builder()
                                    .title("New title")
                                    .build()
                            )
                            .build() to """{"title":"New title"}""",
                        OrganizationUpdateParams.builder()
                            .body(
                                OrganizationUpdateParams.Body.DescriptionUpdate.builder()
                                    .description("")
                                    .build()
                            )
                            .build() to """{"description":""}""",
                    )
                for ((params, body) in updates) {
                    server.enqueue(
                        json(
                            """{"object":"organization","id":"org_synthetic","created_at":123,"personal":false,"title":"New title","name":"synthetic-organization","description":""}"""
                        )
                    )
                    client.admin().organization().update(params)
                    val request = server.takeRequest(1, TimeUnit.SECONDS)
                    assertThat(request?.method).isEqualTo("POST")
                    assertThat(request?.path).isEqualTo("/v1/organization")
                    assertThat(request?.body?.readUtf8()).isEqualTo(body)
                }
            } finally {
                client.close()
            }
        }
    }

    @Test
    fun keyPolicyRequiresAtLeastOneKeyType() {
        assertThatIllegalStateException().isThrownBy { Creation.builder().build() }
        assertThatIllegalStateException().isThrownBy {
            Creation.builder().putAdditionalProperty("service_account_keys", JsonNull.of()).build()
        }
        assertThatIllegalStateException().isThrownBy {
            Creation.builder()
                .serviceAccountKeys(JsonNull.of())
                .userOwnedProjectKeys(JsonNull.of())
                .build()
        }
    }

    @Test
    fun writesEitherOrBothKeyPoliciesIncludingFalse() {
        MockWebServer().use { server ->
            val client =
                OpenAIOkHttpClient.builder()
                    .adminApiKey("synthetic-admin-key")
                    .baseUrl(server.url("/v1/").toString())
                    .maxRetries(0)
                    .build()
            try {
                val owned = Creation.UserOwnedProjectKeys.builder().allowed(false).build()
                val service = Creation.ServiceAccountKeys.builder().allowed(true).build()
                val updates =
                    listOf(
                        Creation.builder().userOwnedProjectKeys(owned).build() to
                            """{"creation":{"user_owned_project_keys":{"allowed":false}}}""",
                        Creation.builder().serviceAccountKeys(service).build() to
                            """{"creation":{"service_account_keys":{"allowed":true}}}""",
                        Creation.builder()
                            .putAdditionalProperty(
                                "service_account_keys",
                                JsonValue.from(mapOf("allowed" to false)),
                            )
                            .build() to
                            """{"creation":{"service_account_keys":{"allowed":false}}}""",
                        Creation.builder()
                            .userOwnedProjectKeys(owned)
                            .serviceAccountKeys(service)
                            .build() to
                            """{"creation":{"user_owned_project_keys":{"allowed":false},"service_account_keys":{"allowed":true}}}""",
                    )
                for ((creation, expected) in updates) {
                    server.enqueue(
                        json("""{"object":"organization.api_key_settings","creation":null}""")
                    )
                    client
                        .admin()
                        .organization()
                        .apiKeySettings()
                        .update(ApiKeySettingUpdateParams.builder().creation(creation).build())
                    val request = server.takeRequest(1, TimeUnit.SECONDS)
                    assertThat(request?.method).isEqualTo("POST")
                    assertThat(request?.path).isEqualTo("/v1/organization/api_key_settings")
                    assertThat(jsonMapper().readTree(checkNotNull(request).body.readUtf8()))
                        .isEqualTo(jsonMapper().readTree(expected))
                }
            } finally {
                client.close()
            }
        }
    }

    private fun json(body: String) =
        MockResponse().setHeader("Content-Type", "application/json").setBody(body)
}
