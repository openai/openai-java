// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HostedToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val hostedToolReference =
            HostedToolReference.builder().type(HostedToolReference.Type.CODE_INTERPRETER).build()

        assertThat(hostedToolReference.type()).contains(HostedToolReference.Type.CODE_INTERPRETER)

        val jsonMapper = jsonMapper()

        val roundtrippedHostedToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(hostedToolReference),
                jacksonTypeRef<HostedToolReference>(),
            )

        assertThat(roundtrippedHostedToolReference).isEqualTo(hostedToolReference)
    }
}
