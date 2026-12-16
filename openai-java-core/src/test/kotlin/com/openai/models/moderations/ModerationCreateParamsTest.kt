// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.moderations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModerationCreateParamsTest {

    @Test
    fun create() {
        ModerationCreateParams.builder()
            .input("...text to classify goes here...")
            .model(ModerationModel.OMNI_MODERATION_LATEST)
            .build()
    }

    @Test
    fun body() {
        val params =
            ModerationCreateParams.builder()
                .input("...text to classify goes here...")
                .model(ModerationModel.OMNI_MODERATION_LATEST)
                .build()

        val body = params._body()

        assertThat(body.inputOrThrow())
            .isEqualTo(ModerationCreateParams.Input.ofString("...text to classify goes here..."))
        assertThat(body.model()).contains(ModerationModel.OMNI_MODERATION_LATEST)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ModerationCreateParams.builder().input("...text to classify goes here...").build()

        val body = params._body()

        assertThat(body.inputOrThrow())
            .isEqualTo(ModerationCreateParams.Input.ofString("...text to classify goes here..."))
    }
}
