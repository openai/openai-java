// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.textwatermarking

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectTextWatermarkingTest {

    @Test
    fun createAndRoundtrip() {
        val projectTextWatermarking =
            ProjectTextWatermarking.builder()
                .addEnabledModelId("string")
                .source(ProjectTextWatermarking.Source.ORGANIZATION_DEFAULT)
                .build()

        assertThat(projectTextWatermarking.enabledModelIds().getOrNull()).containsExactly("string")
        assertThat(projectTextWatermarking.source())
            .contains(ProjectTextWatermarking.Source.ORGANIZATION_DEFAULT)

        val jsonMapper = jsonMapper()

        val roundtrippedProjectTextWatermarking =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectTextWatermarking),
                jacksonTypeRef<ProjectTextWatermarking>(),
            )

        assertThat(roundtrippedProjectTextWatermarking).isEqualTo(projectTextWatermarking)
    }
}
