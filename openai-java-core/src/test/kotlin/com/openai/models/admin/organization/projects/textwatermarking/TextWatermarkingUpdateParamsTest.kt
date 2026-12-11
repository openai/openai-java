// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.textwatermarking

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextWatermarkingUpdateParamsTest {

    @Test
    fun create() {
        TextWatermarkingUpdateParams.builder()
            .projectId("proj_123")
            .addEnabledModelId("model-id")
            .source(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
            .build()
    }

    @Test
    fun pathParams() {
        val params = TextWatermarkingUpdateParams.builder().projectId("proj_123").build()

        assertThat(params._pathParam(0)).isEqualTo("proj_123")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            TextWatermarkingUpdateParams.builder()
                .projectId("proj_123")
                .addEnabledModelId("model-id")
                .source(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
                .build()

        val body = params._body()

        assertThat(body.enabledModelIds().getOrNull()).containsExactly("model-id")
        assertThat(body.source()).contains(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = TextWatermarkingUpdateParams.builder().projectId("proj_123").build()

        val body = params._body()
    }
}
