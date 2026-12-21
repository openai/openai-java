// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.textwatermarking

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextWatermarkingRetrieveParamsTest {

    @Test
    fun create() {
        TextWatermarkingRetrieveParams.builder().projectId("proj_123").build()
    }

    @Test
    fun pathParams() {
        val params = TextWatermarkingRetrieveParams.builder().projectId("proj_123").build()

        assertThat(params._pathParam(0)).isEqualTo("proj_123")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
