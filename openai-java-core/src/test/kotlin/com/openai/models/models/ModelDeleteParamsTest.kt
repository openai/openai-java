// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.models

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelDeleteParamsTest {

    @Test
    fun create() {
        ModelDeleteParams.builder().model("YOUR_FINE_TUNED_MODEL_ID").build()
    }

    @Test
    fun pathParams() {
        val params = ModelDeleteParams.builder().model("YOUR_FINE_TUNED_MODEL_ID").build()

        assertThat(params._pathParam(0)).isEqualTo("YOUR_FINE_TUNED_MODEL_ID")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
