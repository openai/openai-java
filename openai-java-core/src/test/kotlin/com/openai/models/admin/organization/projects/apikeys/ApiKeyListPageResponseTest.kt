// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.projects.ProjectApiKeySpendLimit
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val apiKeyListPageResponse =
            ApiKeyListPageResponse.builder()
                .addData(
                    ProjectApiKey.builder()
                        .id("id")
                        .createdAt(0L)
                        .lastUsedAt(0L)
                        .name("name")
                        .owner(
                            ProjectApiKey.Owner.builder()
                                .serviceAccount(
                                    ProjectApiKey.Owner.ServiceAccount.builder()
                                        .id("id")
                                        .createdAt(0L)
                                        .name("name")
                                        .role("role")
                                        .build()
                                )
                                .type(ProjectApiKey.Owner.Type.USER)
                                .user(
                                    ProjectApiKey.Owner.User.builder()
                                        .id("id")
                                        .createdAt(0L)
                                        .email("email")
                                        .name("name")
                                        .role("role")
                                        .build()
                                )
                                .build()
                        )
                        .ownerProjectAccess(ProjectApiKey.OwnerProjectAccess.ACTIVE)
                        .redactedValue("redacted_value")
                        .deletedAt(0L)
                        .expiresAt(0L)
                        .spendLimit(
                            ProjectApiKeySpendLimit.builder()
                                .enforcement(
                                    ProjectApiKeySpendLimit.Enforcement.builder()
                                        .status(ProjectApiKeySpendLimit.Enforcement.Status.INACTIVE)
                                        .build()
                                )
                                .thresholdAmount(0L)
                                .build()
                        )
                        .status(ProjectApiKey.Status.ACTIVE)
                        .build()
                )
                .hasMore(true)
                .firstId("first_id")
                .lastId("last_id")
                .build()

        assertThat(apiKeyListPageResponse.data().getOrNull())
            .containsExactly(
                ProjectApiKey.builder()
                    .id("id")
                    .createdAt(0L)
                    .lastUsedAt(0L)
                    .name("name")
                    .owner(
                        ProjectApiKey.Owner.builder()
                            .serviceAccount(
                                ProjectApiKey.Owner.ServiceAccount.builder()
                                    .id("id")
                                    .createdAt(0L)
                                    .name("name")
                                    .role("role")
                                    .build()
                            )
                            .type(ProjectApiKey.Owner.Type.USER)
                            .user(
                                ProjectApiKey.Owner.User.builder()
                                    .id("id")
                                    .createdAt(0L)
                                    .email("email")
                                    .name("name")
                                    .role("role")
                                    .build()
                            )
                            .build()
                    )
                    .ownerProjectAccess(ProjectApiKey.OwnerProjectAccess.ACTIVE)
                    .redactedValue("redacted_value")
                    .deletedAt(0L)
                    .expiresAt(0L)
                    .spendLimit(
                        ProjectApiKeySpendLimit.builder()
                            .enforcement(
                                ProjectApiKeySpendLimit.Enforcement.builder()
                                    .status(ProjectApiKeySpendLimit.Enforcement.Status.INACTIVE)
                                    .build()
                            )
                            .thresholdAmount(0L)
                            .build()
                    )
                    .status(ProjectApiKey.Status.ACTIVE)
                    .build()
            )
        assertThat(apiKeyListPageResponse.hasMore()).contains(true)
        assertThat(apiKeyListPageResponse.firstId()).contains("first_id")
        assertThat(apiKeyListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedApiKeyListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(apiKeyListPageResponse),
                jacksonTypeRef<ApiKeyListPageResponse>(),
            )

        assertThat(roundtrippedApiKeyListPageResponse).isEqualTo(apiKeyListPageResponse)
    }
}
