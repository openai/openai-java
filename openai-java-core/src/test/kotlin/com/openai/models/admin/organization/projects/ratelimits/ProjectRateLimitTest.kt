// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.ratelimits

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectRateLimitTest {

    @Test
    fun createAndRoundtrip() {
        val projectRateLimit =
            ProjectRateLimit.builder()
                .id("id")
                .maxRequestsPer1Minute(0L)
                .maxTokensPer1Minute(0L)
                .model("model")
                .batch1DayMaxInputTokens(0L)
                .maxAudioMegabytesPer1Minute(0L)
                .maxImagesPer1Minute(0L)
                .maxRequestsPer1Day(0L)
                .sources(
                    ProjectRateLimit.Sources.builder()
                        .putAdditionalProperty("foo", JsonValue.from("organization_default"))
                        .build()
                )
                .build()

        assertThat(projectRateLimit.id()).contains("id")
        assertThat(projectRateLimit.maxRequestsPer1Minute()).contains(0L)
        assertThat(projectRateLimit.maxTokensPer1Minute()).contains(0L)
        assertThat(projectRateLimit.model()).contains("model")
        assertThat(projectRateLimit.batch1DayMaxInputTokens()).contains(0L)
        assertThat(projectRateLimit.maxAudioMegabytesPer1Minute()).contains(0L)
        assertThat(projectRateLimit.maxImagesPer1Minute()).contains(0L)
        assertThat(projectRateLimit.maxRequestsPer1Day()).contains(0L)
        assertThat(projectRateLimit.sources())
            .contains(
                ProjectRateLimit.Sources.builder()
                    .putAdditionalProperty("foo", JsonValue.from("organization_default"))
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedProjectRateLimit =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectRateLimit),
                jacksonTypeRef<ProjectRateLimit>(),
            )

        assertThat(roundtrippedProjectRateLimit).isEqualTo(projectRateLimit)
    }
}
