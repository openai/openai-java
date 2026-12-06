// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeysettings

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeySettingUpdateParamsTest {

    @Test
    fun create() {
        ApiKeySettingUpdateParams.builder()
            .creation(
                ApiKeySettingUpdateParams.Creation.builder()
                    .serviceAccountKeys(
                        ApiKeySettingUpdateParams.Creation.ServiceAccountKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .userOwnedProjectKeys(
                        ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ApiKeySettingUpdateParams.builder()
                .creation(
                    ApiKeySettingUpdateParams.Creation.builder()
                        .serviceAccountKeys(
                            ApiKeySettingUpdateParams.Creation.ServiceAccountKeys.builder()
                                .allowed(true)
                                .build()
                        )
                        .userOwnedProjectKeys(
                            ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                                .allowed(true)
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.creationOrThrow())
            .isEqualTo(
                ApiKeySettingUpdateParams.Creation.builder()
                    .serviceAccountKeys(
                        ApiKeySettingUpdateParams.Creation.ServiceAccountKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .userOwnedProjectKeys(
                        ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ApiKeySettingUpdateParams.builder()
                .creation(
                    ApiKeySettingUpdateParams.Creation.builder()
                        .userOwnedProjectKeys(
                            ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                                .allowed(true)
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.creationOrThrow())
            .isEqualTo(
                ApiKeySettingUpdateParams.Creation.builder()
                    .userOwnedProjectKeys(
                        ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .build()
            )
    }
}
