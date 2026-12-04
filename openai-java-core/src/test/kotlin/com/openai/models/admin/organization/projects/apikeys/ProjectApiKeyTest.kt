// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.projects.ProjectApiKeySpendLimit
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectApiKeyTest {

    @Test
    fun createAndRoundtrip() {
        val projectApiKey =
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

        assertThat(projectApiKey.id()).contains("id")
        assertThat(projectApiKey.createdAt()).contains(0L)
        assertThat(projectApiKey.lastUsedAt()).contains(0L)
        assertThat(projectApiKey.name()).contains("name")
        assertThat(projectApiKey.owner())
            .contains(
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
        assertThat(projectApiKey.ownerProjectAccess())
            .contains(ProjectApiKey.OwnerProjectAccess.ACTIVE)
        assertThat(projectApiKey.redactedValue()).contains("redacted_value")
        assertThat(projectApiKey.deletedAt()).contains(0L)
        assertThat(projectApiKey.deletedAtOrThrow()).isEqualTo(0L)
        assertThat(projectApiKey.expiresAt()).contains(0L)
        assertThat(projectApiKey.spendLimit())
            .contains(
                ProjectApiKeySpendLimit.builder()
                    .enforcement(
                        ProjectApiKeySpendLimit.Enforcement.builder()
                            .status(ProjectApiKeySpendLimit.Enforcement.Status.INACTIVE)
                            .build()
                    )
                    .thresholdAmount(0L)
                    .build()
            )
        assertThat(projectApiKey.status()).contains(ProjectApiKey.Status.ACTIVE)
        assertThat(projectApiKey.statusOrThrow()).isEqualTo(ProjectApiKey.Status.ACTIVE)

        val jsonMapper = jsonMapper()

        val roundtrippedProjectApiKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectApiKey),
                jacksonTypeRef<ProjectApiKey>(),
            )

        assertThat(roundtrippedProjectApiKey).isEqualTo(projectApiKey)
    }
}
