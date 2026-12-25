// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeyexpirypolicy

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyExpiryPolicyRetrieveParamsTest {

    @Test
    fun create() {
        ApiKeyExpiryPolicyRetrieveParams.builder().projectId("project_id").build()
    }

    @Test
    fun pathParams() {
        val params = ApiKeyExpiryPolicyRetrieveParams.builder().projectId("project_id").build()

        assertThat(params._pathParam(0)).isEqualTo("project_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
