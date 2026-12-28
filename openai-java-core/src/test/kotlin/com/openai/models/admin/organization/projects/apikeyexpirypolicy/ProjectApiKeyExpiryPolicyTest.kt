// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeyexpirypolicy

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectApiKeyExpiryPolicyTest {

    @Test
    fun createAndRoundtrip() {
        val projectApiKeyExpiryPolicy =
            ProjectApiKeyExpiryPolicy.builder()
                .effectiveMaxExpirySeconds(
                    ProjectApiKeyExpiryPolicy.EffectiveMaxExpirySeconds.builder()
                        .source(
                            ProjectApiKeyExpiryPolicy.EffectiveMaxExpirySeconds.Source.ORGANIZATION
                        )
                        .value(1L)
                        .build()
                )
                .maxExpirySeconds(1L)
                .build()

        assertThat(projectApiKeyExpiryPolicy.effectiveMaxExpirySeconds())
            .contains(
                ProjectApiKeyExpiryPolicy.EffectiveMaxExpirySeconds.builder()
                    .source(ProjectApiKeyExpiryPolicy.EffectiveMaxExpirySeconds.Source.ORGANIZATION)
                    .value(1L)
                    .build()
            )
        assertThat(projectApiKeyExpiryPolicy.maxExpirySeconds()).contains(1L)

        val jsonMapper = jsonMapper()

        val roundtrippedProjectApiKeyExpiryPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectApiKeyExpiryPolicy),
                jacksonTypeRef<ProjectApiKeyExpiryPolicy>(),
            )

        assertThat(roundtrippedProjectApiKeyExpiryPolicy).isEqualTo(projectApiKeyExpiryPolicy)
    }
}
