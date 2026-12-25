package com.openai.models.admin.organization.projects.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectApiKeyCompatibilityTest {

    @Test
    fun roundTripsKeyWithoutStatus() {
        val key =
            ProjectApiKey.builder()
                .id("key_test")
                .createdAt(0L)
                .lastUsedAt(0L)
                .name("test key")
                .owner(
                    ProjectApiKey.Owner.builder()
                        .type(ProjectApiKey.Owner.Type.USER)
                        .user(
                            ProjectApiKey.Owner.User.builder()
                                .id("user_test")
                                .createdAt(0L)
                                .email("test@example.com")
                                .name("Test User")
                                .role("member")
                                .build()
                        )
                        .build()
                )
                .ownerProjectAccess(ProjectApiKey.OwnerProjectAccess.ACTIVE)
                .redactedValue("sk-...test")
                .build()
                .validate()

        val mapper = jsonMapper()
        val json = mapper.writeValueAsString(key)

        assertThat(mapper.readTree(json).has("status")).isFalse()
        val decoded = mapper.readValue(json, jacksonTypeRef<ProjectApiKey>()).validate()
        assertThat(decoded.status()).isEmpty()
        assertThat(decoded).isEqualTo(key)
    }
}
