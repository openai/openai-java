// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class McpToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val mcpToolReference =
            McpToolReference.builder().serverLabel("server_label").name("x").build()

        assertThat(mcpToolReference.serverLabel()).contains("server_label")
        assertThat(mcpToolReference.name()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedMcpToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(mcpToolReference),
                jacksonTypeRef<McpToolReference>(),
            )

        assertThat(roundtrippedMcpToolReference).isEqualTo(mcpToolReference)
    }
}
