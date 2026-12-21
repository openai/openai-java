// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaMcpToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val betaMcpToolReference =
            BetaMcpToolReference.builder().serverLabel("server_label").name("x").build()

        assertThat(betaMcpToolReference.serverLabel()).contains("server_label")
        assertThat(betaMcpToolReference.name()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaMcpToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolReference),
                jacksonTypeRef<BetaMcpToolReference>(),
            )

        assertThat(roundtrippedBetaMcpToolReference).isEqualTo(betaMcpToolReference)
    }
}
