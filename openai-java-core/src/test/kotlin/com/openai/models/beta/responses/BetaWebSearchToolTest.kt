// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebSearchToolTest {

    @Test
    fun createAndRoundtrip() {
        val betaWebSearchTool =
            BetaWebSearchTool.builder()
                .type(BetaWebSearchTool.Type.WEB_SEARCH)
                .externalWebAccess(true)
                .filters(BetaWebSearchTool.Filters.builder().addAllowedDomain("string").build())
                .imageSettings(
                    BetaWebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
                )
                .addSearchContentType(BetaWebSearchTool.SearchContentType.TEXT)
                .searchContextSize(BetaWebSearchTool.SearchContextSize.LOW)
                .userLocation(
                    BetaWebSearchTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .type(BetaWebSearchTool.UserLocation.Type.APPROXIMATE)
                        .build()
                )
                .build()

        assertThat(betaWebSearchTool.type()).contains(BetaWebSearchTool.Type.WEB_SEARCH)
        assertThat(betaWebSearchTool.externalWebAccess()).contains(true)
        assertThat(betaWebSearchTool.filters())
            .contains(BetaWebSearchTool.Filters.builder().addAllowedDomain("string").build())
        assertThat(betaWebSearchTool.imageSettings())
            .contains(
                BetaWebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
            )
        assertThat(betaWebSearchTool.searchContentTypes().getOrNull())
            .containsExactly(BetaWebSearchTool.SearchContentType.TEXT)
        assertThat(betaWebSearchTool.searchContextSize())
            .contains(BetaWebSearchTool.SearchContextSize.LOW)
        assertThat(betaWebSearchTool.userLocation())
            .contains(
                BetaWebSearchTool.UserLocation.builder()
                    .city("city")
                    .country("country")
                    .region("region")
                    .timezone("timezone")
                    .type(BetaWebSearchTool.UserLocation.Type.APPROXIMATE)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedBetaWebSearchTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebSearchTool),
                jacksonTypeRef<BetaWebSearchTool>(),
            )

        assertThat(roundtrippedBetaWebSearchTool).isEqualTo(betaWebSearchTool)
    }
}
