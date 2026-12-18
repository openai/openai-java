// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceToolReferenceTest {

    @Test
    fun createAndRoundtrip() {
        val namespaceToolReference = NamespaceToolReference.builder().name("x").build()

        assertThat(namespaceToolReference.name()).contains("x")

        val jsonMapper = jsonMapper()

        val roundtrippedNamespaceToolReference =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(namespaceToolReference),
                jacksonTypeRef<NamespaceToolReference>(),
            )

        assertThat(roundtrippedNamespaceToolReference).isEqualTo(namespaceToolReference)
    }
}
