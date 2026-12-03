// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectApiKeySpendLimitTest {

    @Test
    fun createAndRoundtrip() {
        val projectApiKeySpendLimit =
            ProjectApiKeySpendLimit.builder()
                .enforcement(
                    ProjectApiKeySpendLimit.Enforcement.builder()
                        .status(ProjectApiKeySpendLimit.Enforcement.Status.INACTIVE)
                        .build()
                )
                .thresholdAmount(0L)
                .build()

        assertThat(projectApiKeySpendLimit.enforcement())
            .isEqualTo(
                ProjectApiKeySpendLimit.Enforcement.builder()
                    .status(ProjectApiKeySpendLimit.Enforcement.Status.INACTIVE)
                    .build()
            )
        assertThat(projectApiKeySpendLimit.thresholdAmount()).isEqualTo(0L)

        val jsonMapper = jsonMapper()

        val roundtrippedProjectApiKeySpendLimit =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectApiKeySpendLimit),
                jacksonTypeRef<ProjectApiKeySpendLimit>(),
            )

        assertThat(roundtrippedProjectApiKeySpendLimit).isEqualTo(projectApiKeySpendLimit)
    }
}
