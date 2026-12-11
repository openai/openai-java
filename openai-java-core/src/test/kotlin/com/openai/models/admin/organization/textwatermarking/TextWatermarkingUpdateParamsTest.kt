// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.textwatermarking

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextWatermarkingUpdateParamsTest {

    @Test
    fun create() {
        TextWatermarkingUpdateParams.builder().addEnabledModelId("string").build()
    }

    @Test
    fun body() {
        val params = TextWatermarkingUpdateParams.builder().addEnabledModelId("string").build()

        val body = params._body()

        assertThat(body.enabledModelIds().getOrNull()).containsExactly("string")
    }
}
