// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.ratelimits

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RateLimitListRateLimitsPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val rateLimitListRateLimitsPageResponse =
            RateLimitListRateLimitsPageResponse.builder()
                .addData(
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
                                .putAdditionalProperty(
                                    "foo",
                                    JsonValue.from("organization_default"),
                                )
                                .build()
                        )
                        .build()
                )
                .hasMore(true)
                .firstId("first_id")
                .lastId("last_id")
                .build()

        assertThat(rateLimitListRateLimitsPageResponse.data().getOrNull())
            .containsExactly(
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
            )
        assertThat(rateLimitListRateLimitsPageResponse.hasMore()).contains(true)
        assertThat(rateLimitListRateLimitsPageResponse.firstId()).contains("first_id")
        assertThat(rateLimitListRateLimitsPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedRateLimitListRateLimitsPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(rateLimitListRateLimitsPageResponse),
                jacksonTypeRef<RateLimitListRateLimitsPageResponse>(),
            )

        assertThat(roundtrippedRateLimitListRateLimitsPageResponse)
            .isEqualTo(rateLimitListRateLimitsPageResponse)
    }
}
