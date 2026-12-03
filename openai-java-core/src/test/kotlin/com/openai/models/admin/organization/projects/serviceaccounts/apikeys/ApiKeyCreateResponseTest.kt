// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.serviceaccounts.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import com.openai.models.admin.organization.projects.ProjectApiKeySpendLimit
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyCreateResponseTest {

    @Test
    fun createAndRoundtrip() {
        val apiKeyCreateResponse =
            ApiKeyCreateResponse.builder()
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

        assertThat(apiKeyCreateResponse.id()).isEqualTo("id")
        assertThat(apiKeyCreateResponse.createdAt()).isEqualTo(0L)
        assertThat(apiKeyCreateResponse.name()).isEqualTo("name")
        assertThat(apiKeyCreateResponse.value()).isEqualTo("value")
        assertThat(apiKeyCreateResponse.expiresAt()).contains(0L)
        assertThat(apiKeyCreateResponse.spendLimit())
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

        val jsonMapper = jsonMapper()

        val roundtrippedApiKeyCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(apiKeyCreateResponse),
                jacksonTypeRef<ApiKeyCreateResponse>(),
            )

        assertThat(roundtrippedApiKeyCreateResponse).isEqualTo(apiKeyCreateResponse)
    }
}
