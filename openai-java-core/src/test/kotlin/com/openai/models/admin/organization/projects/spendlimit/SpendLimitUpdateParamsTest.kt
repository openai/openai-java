// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.spendlimit

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitUpdateParamsTest {

    @Test
    fun create() {
        SpendLimitUpdateParams.builder()
            .projectId("proj_123")
            .currency(SpendLimitUpdateParams.Currency.USD)
            .interval(SpendLimitUpdateParams.Interval.MONTH)
            .thresholdAmount(1L)
            .notificationChannel(
                SpendLimitUpdateParams.NotificationChannel.builder()
                    .addRecipient("string")
                    .subjectPrefix("subject_prefix")
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SpendLimitUpdateParams.builder()
                .projectId("proj_123")
                .currency(SpendLimitUpdateParams.Currency.USD)
                .interval(SpendLimitUpdateParams.Interval.MONTH)
                .thresholdAmount(1L)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("proj_123")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            SpendLimitUpdateParams.builder()
                .projectId("proj_123")
                .currency(SpendLimitUpdateParams.Currency.USD)
                .interval(SpendLimitUpdateParams.Interval.MONTH)
                .thresholdAmount(1L)
                .notificationChannel(
                    SpendLimitUpdateParams.NotificationChannel.builder()
                        .addRecipient("string")
                        .subjectPrefix("subject_prefix")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.currencyOrThrow()).isEqualTo(SpendLimitUpdateParams.Currency.USD)
        assertThat(body.intervalOrThrow()).isEqualTo(SpendLimitUpdateParams.Interval.MONTH)
        assertThat(body.thresholdAmountOrThrow()).isEqualTo(1L)
        assertThat(body.notificationChannel())
            .contains(
                SpendLimitUpdateParams.NotificationChannel.builder()
                    .addRecipient("string")
                    .subjectPrefix("subject_prefix")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SpendLimitUpdateParams.builder()
                .projectId("proj_123")
                .currency(SpendLimitUpdateParams.Currency.USD)
                .interval(SpendLimitUpdateParams.Interval.MONTH)
                .thresholdAmount(1L)
                .build()

        val body = params._body()

        assertThat(body.currencyOrThrow()).isEqualTo(SpendLimitUpdateParams.Currency.USD)
        assertThat(body.intervalOrThrow()).isEqualTo(SpendLimitUpdateParams.Interval.MONTH)
        assertThat(body.thresholdAmountOrThrow()).isEqualTo(1L)
    }
}
