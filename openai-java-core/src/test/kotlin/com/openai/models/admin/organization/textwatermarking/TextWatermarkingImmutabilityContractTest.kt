package com.openai.models.admin.organization.textwatermarking

import com.openai.core.jsonMapper
import com.openai.models.admin.organization.projects.textwatermarking.ProjectTextWatermarking
import java.util.Collections
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

internal class TextWatermarkingImmutabilityContractTest {
    private val mapper = jsonMapper()

    @Test
    fun organizationSelectionIsImmutableAfterDeserialization() {
        val json = """{"object":"organization.text_watermarking","enabled_model_ids":["z","a"]}"""
        val saved = mapper.readValue(json, OrganizationTextWatermarking::class.java)
        val cache = mapOf(saved to "saved")

        assertThatThrownBy { Collections.sort(saved.enabledModelIdsOrThrow()) }
            .isInstanceOf(UnsupportedOperationException::class.java)
        assertThat(saved.enabledModelIdsOrThrow()).containsExactly("z", "a")
        assertThat(cache[mapper.readValue(json, OrganizationTextWatermarking::class.java)])
            .isEqualTo("saved")
    }

    @Test
    fun projectSelectionIsImmutableAfterDeserialization() {
        val json =
            """{"object":"project.text_watermarking","source":"project_override","enabled_model_ids":["z","a"]}"""
        val saved = mapper.readValue(json, ProjectTextWatermarking::class.java)
        val cache = mapOf(saved to "saved")

        assertThatThrownBy { Collections.sort(saved.enabledModelIdsOrThrow()) }
            .isInstanceOf(UnsupportedOperationException::class.java)
        assertThat(saved.enabledModelIdsOrThrow()).containsExactly("z", "a")
        assertThat(cache[mapper.readValue(json, ProjectTextWatermarking::class.java)])
            .isEqualTo("saved")
    }
}
