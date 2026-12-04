// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.externalstorage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomEndpointProviderTest {

    @Test
    fun createAndRoundtrip() {
        val customEndpointProvider =
            CustomEndpointProvider.builder()
                .endpointUrl("endpoint_url")
                .signingSecretHint("signing_secret_hint")
                .signingSecret("signing_secret")
                .build()

        assertThat(customEndpointProvider.endpointUrl()).isEqualTo("endpoint_url")
        assertThat(customEndpointProvider.signingSecretHint()).isEqualTo("signing_secret_hint")
        assertThat(customEndpointProvider.signingSecret()).contains("signing_secret")

        val jsonMapper = jsonMapper()

        val roundtrippedCustomEndpointProvider =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customEndpointProvider),
                jacksonTypeRef<CustomEndpointProvider>(),
            )

        assertThat(roundtrippedCustomEndpointProvider).isEqualTo(customEndpointProvider)
    }
}
