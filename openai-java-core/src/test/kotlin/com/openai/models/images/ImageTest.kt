// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.images

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ImageTest {

    @Test
    fun createAndRoundtrip() {
        val image =
            Image.builder()
                .b64Json("b64_json")
                .encryptedEditState("encrypted_edit_state")
                .revisedPrompt("revised_prompt")
                .url("https://example.com")
                .build()

        assertThat(image.b64Json()).contains("b64_json")
        assertThat(image.encryptedEditState()).contains("encrypted_edit_state")
        assertThat(image.revisedPrompt()).contains("revised_prompt")
        assertThat(image.url()).contains("https://example.com")

        val jsonMapper = jsonMapper()

        val roundtrippedImage =
            jsonMapper.readValue(jsonMapper.writeValueAsString(image), jacksonTypeRef<Image>())

        assertThat(roundtrippedImage).isEqualTo(image)
    }
}
