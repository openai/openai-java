// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.servicetiersettings

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceTierSettingUpdateParamsTest {

    @Test
    fun create() {
        ServiceTierSettingUpdateParams.builder().enabledTiersAll().build()
    }

    @Test
    fun body() {
        val params = ServiceTierSettingUpdateParams.builder().enabledTiersAll().build()

        val body = params._body()

        assertThat(body.enabledTiersOrThrow())
            .isEqualTo(ServiceTierSettingUpdateParams.EnabledTiers.ofAll())
    }
}
