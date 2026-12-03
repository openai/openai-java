// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.serviceaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.projects.ProjectApiKeySpendLimit
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceAccountCreateResponseTest {

    @Test
    fun createAndRoundtrip() {
        val serviceAccountCreateResponse =
            ServiceAccountCreateResponse.builder()
                .id("id")
                .apiKey(
                    ServiceAccountCreateResponse.ApiKey.builder()
                        .id("id")
                        .createdAt(0L)
                        .name("name")
                        .value("value")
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
                        .build()
                )
                .createdAt(0L)
                .name("name")
                .role(ServiceAccountCreateResponse.Role.MEMBER)
                .build()

        assertThat(serviceAccountCreateResponse.id()).isEqualTo("id")
        assertThat(serviceAccountCreateResponse.apiKey())
            .contains(
                ServiceAccountCreateResponse.ApiKey.builder()
                    .id("id")
                    .createdAt(0L)
                    .name("name")
                    .value("value")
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
                    .build()
            )
        assertThat(serviceAccountCreateResponse.createdAt()).isEqualTo(0L)
        assertThat(serviceAccountCreateResponse.name()).isEqualTo("name")
        assertThat(serviceAccountCreateResponse.role())
            .isEqualTo(ServiceAccountCreateResponse.Role.MEMBER)

        val jsonMapper = jsonMapper()

        val roundtrippedServiceAccountCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(serviceAccountCreateResponse),
                jacksonTypeRef<ServiceAccountCreateResponse>(),
            )

        assertThat(roundtrippedServiceAccountCreateResponse).isEqualTo(serviceAccountCreateResponse)
    }
}
