// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebSearchToolTest {

    @Test
    fun createAndRoundtrip() {
        val webSearchTool =
            WebSearchTool.builder()
                .type(WebSearchTool.Type.WEB_SEARCH)
                .externalWebAccess(true)
                .filters(WebSearchTool.Filters.builder().addAllowedDomain("string").build())
                .imageSettings(
                    WebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
                )
                .addSearchContentType(WebSearchTool.SearchContentType.TEXT)
                .searchContextSize(WebSearchTool.SearchContextSize.LOW)
                .userLocation(
                    WebSearchTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .type(WebSearchTool.UserLocation.Type.APPROXIMATE)
                        .build()
                )
                .build()

        assertThat(webSearchTool.type()).contains(WebSearchTool.Type.WEB_SEARCH)
        assertThat(webSearchTool.externalWebAccess()).contains(true)
        assertThat(webSearchTool.filters())
            .contains(WebSearchTool.Filters.builder().addAllowedDomain("string").build())
        assertThat(webSearchTool.imageSettings())
            .contains(WebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build())
        assertThat(webSearchTool.searchContentTypes().getOrNull())
            .containsExactly(WebSearchTool.SearchContentType.TEXT)
        assertThat(webSearchTool.searchContextSize()).contains(WebSearchTool.SearchContextSize.LOW)
        assertThat(webSearchTool.userLocation())
            .contains(
                WebSearchTool.UserLocation.builder()
                    .city("city")
                    .country("country")
                    .region("region")
                    .timezone("timezone")
                    .type(WebSearchTool.UserLocation.Type.APPROXIMATE)
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedWebSearchTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webSearchTool),
                jacksonTypeRef<WebSearchTool>(),
            )

        assertThat(roundtrippedWebSearchTool).isEqualTo(webSearchTool)
    }
}
