// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectTest {

    @Test
    fun createAndRoundtrip() {
        val project =
            Project.builder()
                .id("id")
                .createdAt(0L)
                .accessPrograms(
                    Project.AccessPrograms.builder()
                        .cyber(Project.AccessPrograms.Cyber.STANDARD)
                        .build()
                )
                .archivedAt(0L)
                .externalKeyId("external_key_id")
                .name("name")
                .residency(ProjectResidency.GLOBAL)
                .status("status")
                .build()

        assertThat(project.id()).contains("id")
        assertThat(project.createdAt()).contains(0L)
        assertThat(project.accessPrograms())
            .contains(
                Project.AccessPrograms.builder()
                    .cyber(Project.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(project.archivedAt()).contains(0L)
        assertThat(project.externalKeyId()).contains("external_key_id")
        assertThat(project.name()).contains("name")
        assertThat(project.residency()).contains(ProjectResidency.GLOBAL)
        assertThat(project.status()).contains("status")

        val jsonMapper = jsonMapper()

        val roundtrippedProject =
            jsonMapper.readValue(jsonMapper.writeValueAsString(project), jacksonTypeRef<Project>())

        assertThat(roundtrippedProject).isEqualTo(project)
    }
}
