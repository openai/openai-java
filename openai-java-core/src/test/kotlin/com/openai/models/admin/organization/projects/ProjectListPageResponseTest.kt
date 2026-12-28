// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectListPageResponseTest {

    @Test
    fun createAndRoundtrip() {
        val projectListPageResponse =
            ProjectListPageResponse.builder()
                .addData(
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
                )
                .hasMore(true)
                .firstId("first_id")
                .lastId("last_id")
                .build()

        assertThat(projectListPageResponse.data().getOrNull())
            .containsExactly(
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
            )
        assertThat(projectListPageResponse.hasMore()).contains(true)
        assertThat(projectListPageResponse.firstId()).contains("first_id")
        assertThat(projectListPageResponse.lastId()).contains("last_id")

        val jsonMapper = jsonMapper()

        val roundtrippedProjectListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectListPageResponse),
                jacksonTypeRef<ProjectListPageResponse>(),
            )

        assertThat(roundtrippedProjectListPageResponse).isEqualTo(projectListPageResponse)
    }
}
