// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class UnwrapWebhookEventTest {

    @Test
    fun ofAgentEnvironmentExpired() {
        val agentEnvironmentExpired =
            AgentEnvironmentExpiredWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(AgentEnvironmentExpiredWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentExpired(agentEnvironmentExpired)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).contains(agentEnvironmentExpired)
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentEnvironmentExpiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentExpired(
                AgentEnvironmentExpiredWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(AgentEnvironmentExpiredWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentEnvironmentFailed() {
        val agentEnvironmentFailed =
            AgentEnvironmentFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(AgentEnvironmentFailedWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentEnvironmentFailed(agentEnvironmentFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).contains(agentEnvironmentFailed)
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentEnvironmentFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentFailed(
                AgentEnvironmentFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(AgentEnvironmentFailedWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentEnvironmentReady() {
        val agentEnvironmentReady =
            AgentEnvironmentReadyWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(AgentEnvironmentReadyWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentEnvironmentReady(agentEnvironmentReady)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).contains(agentEnvironmentReady)
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentEnvironmentReadyRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentReady(
                AgentEnvironmentReadyWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(AgentEnvironmentReadyWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentEnvironmentSuspended() {
        val agentEnvironmentSuspended =
            AgentEnvironmentSuspendedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(AgentEnvironmentSuspendedWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentSuspended(agentEnvironmentSuspended)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended())
            .contains(agentEnvironmentSuspended)
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentEnvironmentSuspendedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentEnvironmentSuspended(
                AgentEnvironmentSuspendedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(AgentEnvironmentSuspendedWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionActionRequired() {
        val agentSessionActionRequired =
            AgentSessionActionRequiredWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionActionRequiredWebhookEvent.Data.builder()
                        .id("id")
                        .requiredAction(
                            AgentSessionActionRequiredWebhookEvent.Data.RequiredAction.builder()
                                .type(
                                    AgentSessionActionRequiredWebhookEvent.Data.RequiredAction.Type
                                        .COMPUTER_USE_APPROVAL_REQUEST
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionActionRequired(agentSessionActionRequired)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired())
            .contains(agentSessionActionRequired)
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentSessionActionRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionActionRequired(
                AgentSessionActionRequiredWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionActionRequiredWebhookEvent.Data.builder()
                            .id("id")
                            .requiredAction(
                                AgentSessionActionRequiredWebhookEvent.Data.RequiredAction.builder()
                                    .type(
                                        AgentSessionActionRequiredWebhookEvent.Data.RequiredAction
                                            .Type
                                            .COMPUTER_USE_APPROVAL_REQUEST
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionCreated() {
        val agentSessionCreated =
            AgentSessionCreatedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionCreatedWebhookEvent.Data.builder()
                        .id("id")
                        .environmentType("environment_type")
                        .connect(
                            AgentSessionCreatedWebhookEvent.Data.Connect.builder()
                                .remoteUrl("remote_url")
                                .build()
                        )
                        .environmentId("environment_id")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentSessionCreated(agentSessionCreated)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).contains(agentSessionCreated)
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentSessionCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionCreated(
                AgentSessionCreatedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionCreatedWebhookEvent.Data.builder()
                            .id("id")
                            .environmentType("environment_type")
                            .connect(
                                AgentSessionCreatedWebhookEvent.Data.Connect.builder()
                                    .remoteUrl("remote_url")
                                    .build()
                            )
                            .environmentId("environment_id")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionFailed() {
        val agentSessionFailed =
            AgentSessionFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionFailedWebhookEvent.Data.builder()
                        .id("id")
                        .environmentType("environment_type")
                        .environmentId("environment_id")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentSessionFailed(agentSessionFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).contains(agentSessionFailed)
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentSessionFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionFailed(
                AgentSessionFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionFailedWebhookEvent.Data.builder()
                            .id("id")
                            .environmentType("environment_type")
                            .environmentId("environment_id")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionIdle() {
        val agentSessionIdle =
            AgentSessionIdleWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionIdleWebhookEvent.Data.builder()
                        .id("id")
                        .environmentType("environment_type")
                        .environmentId("environment_id")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentSessionIdle(agentSessionIdle)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).contains(agentSessionIdle)
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentSessionIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionIdle(
                AgentSessionIdleWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionIdleWebhookEvent.Data.builder()
                            .id("id")
                            .environmentType("environment_type")
                            .environmentId("environment_id")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionInProgress() {
        val agentSessionInProgress =
            AgentSessionInProgressWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionInProgressWebhookEvent.Data.builder()
                        .id("id")
                        .environmentType("environment_type")
                        .environmentId("environment_id")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofAgentSessionInProgress(agentSessionInProgress)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).contains(agentSessionInProgress)
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofAgentSessionInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionInProgress(
                AgentSessionInProgressWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionInProgressWebhookEvent.Data.builder()
                            .id("id")
                            .environmentType("environment_type")
                            .environmentId("environment_id")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofBatchCancelled() {
        val batchCancelled =
            BatchCancelledWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(BatchCancelledWebhookEvent.Data.builder().id("id").build())
                .object_(BatchCancelledWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofBatchCancelled(batchCancelled)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).contains(batchCancelled)
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofBatchCancelledRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofBatchCancelled(
                BatchCancelledWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(BatchCancelledWebhookEvent.Data.builder().id("id").build())
                    .object_(BatchCancelledWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofBatchCompleted() {
        val batchCompleted =
            BatchCompletedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(BatchCompletedWebhookEvent.Data.builder().id("id").build())
                .object_(BatchCompletedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofBatchCompleted(batchCompleted)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).contains(batchCompleted)
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofBatchCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofBatchCompleted(
                BatchCompletedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(BatchCompletedWebhookEvent.Data.builder().id("id").build())
                    .object_(BatchCompletedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofBatchExpired() {
        val batchExpired =
            BatchExpiredWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(BatchExpiredWebhookEvent.Data.builder().id("id").build())
                .object_(BatchExpiredWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofBatchExpired(batchExpired)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).contains(batchExpired)
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofBatchExpiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofBatchExpired(
                BatchExpiredWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(BatchExpiredWebhookEvent.Data.builder().id("id").build())
                    .object_(BatchExpiredWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofBatchFailed() {
        val batchFailed =
            BatchFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(BatchFailedWebhookEvent.Data.builder().id("id").build())
                .object_(BatchFailedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofBatchFailed(batchFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).contains(batchFailed)
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofBatchFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofBatchFailed(
                BatchFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(BatchFailedWebhookEvent.Data.builder().id("id").build())
                    .object_(BatchFailedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofEvalRunCanceled() {
        val evalRunCanceled =
            EvalRunCanceledWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(EvalRunCanceledWebhookEvent.Data.builder().id("id").build())
                .object_(EvalRunCanceledWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofEvalRunCanceled(evalRunCanceled)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).contains(evalRunCanceled)
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofEvalRunCanceledRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofEvalRunCanceled(
                EvalRunCanceledWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(EvalRunCanceledWebhookEvent.Data.builder().id("id").build())
                    .object_(EvalRunCanceledWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofEvalRunFailed() {
        val evalRunFailed =
            EvalRunFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(EvalRunFailedWebhookEvent.Data.builder().id("id").build())
                .object_(EvalRunFailedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofEvalRunFailed(evalRunFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).contains(evalRunFailed)
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofEvalRunFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofEvalRunFailed(
                EvalRunFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(EvalRunFailedWebhookEvent.Data.builder().id("id").build())
                    .object_(EvalRunFailedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofEvalRunSucceeded() {
        val evalRunSucceeded =
            EvalRunSucceededWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(EvalRunSucceededWebhookEvent.Data.builder().id("id").build())
                .object_(EvalRunSucceededWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofEvalRunSucceeded(evalRunSucceeded)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).contains(evalRunSucceeded)
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofEvalRunSucceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofEvalRunSucceeded(
                EvalRunSucceededWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(EvalRunSucceededWebhookEvent.Data.builder().id("id").build())
                    .object_(EvalRunSucceededWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofFineTuningJobCancelled() {
        val fineTuningJobCancelled =
            FineTuningJobCancelledWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(FineTuningJobCancelledWebhookEvent.Data.builder().id("id").build())
                .object_(FineTuningJobCancelledWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofFineTuningJobCancelled(fineTuningJobCancelled)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).contains(fineTuningJobCancelled)
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofFineTuningJobCancelledRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofFineTuningJobCancelled(
                FineTuningJobCancelledWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(FineTuningJobCancelledWebhookEvent.Data.builder().id("id").build())
                    .object_(FineTuningJobCancelledWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofFineTuningJobFailed() {
        val fineTuningJobFailed =
            FineTuningJobFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(FineTuningJobFailedWebhookEvent.Data.builder().id("id").build())
                .object_(FineTuningJobFailedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofFineTuningJobFailed(fineTuningJobFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).contains(fineTuningJobFailed)
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofFineTuningJobFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofFineTuningJobFailed(
                FineTuningJobFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(FineTuningJobFailedWebhookEvent.Data.builder().id("id").build())
                    .object_(FineTuningJobFailedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofFineTuningJobSucceeded() {
        val fineTuningJobSucceeded =
            FineTuningJobSucceededWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(FineTuningJobSucceededWebhookEvent.Data.builder().id("id").build())
                .object_(FineTuningJobSucceededWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofFineTuningJobSucceeded(fineTuningJobSucceeded)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).contains(fineTuningJobSucceeded)
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofFineTuningJobSucceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofFineTuningJobSucceeded(
                FineTuningJobSucceededWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(FineTuningJobSucceededWebhookEvent.Data.builder().id("id").build())
                    .object_(FineTuningJobSucceededWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofLiveCallIncoming() {
        val liveCallIncoming =
            LiveCallIncomingWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    LiveCallIncomingWebhookEvent.Data.builder()
                        .sessionId("session_id")
                        .addSipHeader(
                            LiveCallIncomingWebhookEvent.Data.SipHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .sipMediaSecurity(LiveCallIncomingWebhookEvent.Data.SipMediaSecurity.RTP)
                        .build()
                )
                .object_(LiveCallIncomingWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofLiveCallIncoming(liveCallIncoming)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).contains(liveCallIncoming)
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofLiveCallIncomingRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofLiveCallIncoming(
                LiveCallIncomingWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        LiveCallIncomingWebhookEvent.Data.builder()
                            .sessionId("session_id")
                            .addSipHeader(
                                LiveCallIncomingWebhookEvent.Data.SipHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .sipMediaSecurity(
                                LiveCallIncomingWebhookEvent.Data.SipMediaSecurity.RTP
                            )
                            .build()
                    )
                    .object_(LiveCallIncomingWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofLiveTransportConnected() {
        val liveTransportConnected =
            LiveTransportConnectedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    LiveTransportConnectedWebhookEvent.Data.builder()
                        .sessionId("session_id")
                        .type(LiveTransportConnectedWebhookEvent.Data.Type.WEBRTC)
                        .app(
                            LiveTransportConnectedWebhookEvent.Data.App.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofLiveTransportConnected(liveTransportConnected)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).contains(liveTransportConnected)
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofLiveTransportConnectedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofLiveTransportConnected(
                LiveTransportConnectedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        LiveTransportConnectedWebhookEvent.Data.builder()
                            .sessionId("session_id")
                            .type(LiveTransportConnectedWebhookEvent.Data.Type.WEBRTC)
                            .app(
                                LiveTransportConnectedWebhookEvent.Data.App.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofLiveTransportIncoming() {
        val liveTransportIncoming =
            LiveTransportIncomingWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    LiveTransportIncomingWebhookEvent.Data.builder()
                        .sessionId("session_id")
                        .addSipHeader(
                            LiveTransportIncomingWebhookEvent.Data.SipHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .sipMediaSecurity(
                            LiveTransportIncomingWebhookEvent.Data.SipMediaSecurity.RTP
                        )
                        .build()
                )
                .object_(LiveTransportIncomingWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofLiveTransportIncoming(liveTransportIncoming)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).contains(liveTransportIncoming)
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofLiveTransportIncomingRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofLiveTransportIncoming(
                LiveTransportIncomingWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        LiveTransportIncomingWebhookEvent.Data.builder()
                            .sessionId("session_id")
                            .addSipHeader(
                                LiveTransportIncomingWebhookEvent.Data.SipHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .sipMediaSecurity(
                                LiveTransportIncomingWebhookEvent.Data.SipMediaSecurity.RTP
                            )
                            .build()
                    )
                    .object_(LiveTransportIncomingWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofRealtimeCallIncoming() {
        val realtimeCallIncoming =
            RealtimeCallIncomingWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    RealtimeCallIncomingWebhookEvent.Data.builder()
                        .callId("call_id")
                        .addSipHeader(
                            RealtimeCallIncomingWebhookEvent.Data.SipHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .sipMediaSecurity(
                            RealtimeCallIncomingWebhookEvent.Data.SipMediaSecurity.RTP
                        )
                        .build()
                )
                .object_(RealtimeCallIncomingWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofRealtimeCallIncoming(realtimeCallIncoming)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).contains(realtimeCallIncoming)
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofRealtimeCallIncomingRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofRealtimeCallIncoming(
                RealtimeCallIncomingWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        RealtimeCallIncomingWebhookEvent.Data.builder()
                            .callId("call_id")
                            .addSipHeader(
                                RealtimeCallIncomingWebhookEvent.Data.SipHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .sipMediaSecurity(
                                RealtimeCallIncomingWebhookEvent.Data.SipMediaSecurity.RTP
                            )
                            .build()
                    )
                    .object_(RealtimeCallIncomingWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofResponseCancelled() {
        val responseCancelled =
            ResponseCancelledWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(ResponseCancelledWebhookEvent.Data.builder().id("id").build())
                .object_(ResponseCancelledWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofResponseCancelled(responseCancelled)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).contains(responseCancelled)
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofResponseCancelledRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofResponseCancelled(
                ResponseCancelledWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(ResponseCancelledWebhookEvent.Data.builder().id("id").build())
                    .object_(ResponseCancelledWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofResponseCompleted() {
        val responseCompleted =
            ResponseCompletedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(ResponseCompletedWebhookEvent.Data.builder().id("id").build())
                .object_(ResponseCompletedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofResponseCompleted(responseCompleted)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).contains(responseCompleted)
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofResponseCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofResponseCompleted(
                ResponseCompletedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(ResponseCompletedWebhookEvent.Data.builder().id("id").build())
                    .object_(ResponseCompletedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofResponseFailed() {
        val responseFailed =
            ResponseFailedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(ResponseFailedWebhookEvent.Data.builder().id("id").build())
                .object_(ResponseFailedWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofResponseFailed(responseFailed)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).contains(responseFailed)
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofResponseFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofResponseFailed(
                ResponseFailedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(ResponseFailedWebhookEvent.Data.builder().id("id").build())
                    .object_(ResponseFailedWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofResponseIncomplete() {
        val responseIncomplete =
            ResponseIncompleteWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(ResponseIncompleteWebhookEvent.Data.builder().id("id").build())
                .object_(ResponseIncompleteWebhookEvent.Object.EVENT)
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofResponseIncomplete(responseIncomplete)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).contains(responseIncomplete)
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofResponseIncompleteRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofResponseIncomplete(
                ResponseIncompleteWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(ResponseIncompleteWebhookEvent.Data.builder().id("id").build())
                    .object_(ResponseIncompleteWebhookEvent.Object.EVENT)
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofSafetyAlertCreated() {
        val safetyAlertCreated =
            SafetyAlertCreatedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    SafetyAlertCreatedWebhookEvent.Data.builder()
                        .id("alert_ecc2efdd09bd231a9ad9bd2aada37aa7")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofSafetyAlertCreated(safetyAlertCreated)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).contains(safetyAlertCreated)
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofSafetyAlertCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofSafetyAlertCreated(
                SafetyAlertCreatedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        SafetyAlertCreatedWebhookEvent.Data.builder()
                            .id("alert_ecc2efdd09bd231a9ad9bd2aada37aa7")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofSafetyDeactivationIssued() {
        val safetyDeactivationIssued =
            SafetyDeactivationIssuedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(SafetyDeactivationIssuedWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofSafetyDeactivationIssued(safetyDeactivationIssued)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).contains(safetyDeactivationIssued)
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofSafetyDeactivationIssuedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofSafetyDeactivationIssued(
                SafetyDeactivationIssuedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(SafetyDeactivationIssuedWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofSafetyOrgAlertCreated() {
        val safetyOrgAlertCreated =
            SafetyOrgAlertCreatedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    SafetyOrgAlertCreatedWebhookEvent.Data.builder()
                        .id("alert_ecc2efdd09bd231a9ad9bd2aada37aa7")
                        .build()
                )
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofSafetyOrgAlertCreated(safetyOrgAlertCreated)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).contains(safetyOrgAlertCreated)
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofSafetyOrgAlertCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofSafetyOrgAlertCreated(
                SafetyOrgAlertCreatedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        SafetyOrgAlertCreatedWebhookEvent.Data.builder()
                            .id("alert_ecc2efdd09bd231a9ad9bd2aada37aa7")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofSafetyWarningIssued() {
        val safetyWarningIssued =
            SafetyWarningIssuedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(SafetyWarningIssuedWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofSafetyWarningIssued(safetyWarningIssued)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).contains(safetyWarningIssued)
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofSafetyWarningIssuedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofSafetyWarningIssued(
                SafetyWarningIssuedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(SafetyWarningIssuedWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofHealthAlertResolved() {
        val healthAlertResolved =
            HealthAlertResolvedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(HealthAlertResolvedWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofHealthAlertResolved(healthAlertResolved)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).contains(healthAlertResolved)
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofHealthAlertResolvedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofHealthAlertResolved(
                HealthAlertResolvedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(HealthAlertResolvedWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofHealthAlertTriggered() {
        val healthAlertTriggered =
            HealthAlertTriggeredWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(HealthAlertTriggeredWebhookEvent.Data.builder().id("id").build())
                .build()

        val unwrapWebhookEvent = UnwrapWebhookEvent.ofHealthAlertTriggered(healthAlertTriggered)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).contains(healthAlertTriggered)
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested()).isEmpty
    }

    @Test
    fun ofHealthAlertTriggeredRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofHealthAlertTriggered(
                HealthAlertTriggeredWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(HealthAlertTriggeredWebhookEvent.Data.builder().id("id").build())
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    @Test
    fun ofAgentSessionAsyncActionRequested() {
        val agentSessionAsyncActionRequested =
            AgentSessionAsyncActionRequestedWebhookEvent.builder()
                .id("id")
                .createdAt(0L)
                .data(
                    AgentSessionAsyncActionRequestedWebhookEvent.Data.builder()
                        .id("id")
                        .requestedAction(
                            AgentSessionAsyncActionRequestedWebhookEvent.Data.RequestedAction
                                .builder()
                                .callId("call_id")
                                .turnId("turn_id")
                                .build()
                        )
                        .build()
                )
                .build()

        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionAsyncActionRequested(agentSessionAsyncActionRequested)

        assertThat(unwrapWebhookEvent.agentEnvironmentExpired()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentReady()).isEmpty
        assertThat(unwrapWebhookEvent.agentEnvironmentSuspended()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionActionRequired()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionCreated()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionFailed()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionIdle()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionInProgress()).isEmpty
        assertThat(unwrapWebhookEvent.batchCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.batchCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.batchExpired()).isEmpty
        assertThat(unwrapWebhookEvent.batchFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunCanceled()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunFailed()).isEmpty
        assertThat(unwrapWebhookEvent.evalRunSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobFailed()).isEmpty
        assertThat(unwrapWebhookEvent.fineTuningJobSucceeded()).isEmpty
        assertThat(unwrapWebhookEvent.liveCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportConnected()).isEmpty
        assertThat(unwrapWebhookEvent.liveTransportIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.realtimeCallIncoming()).isEmpty
        assertThat(unwrapWebhookEvent.responseCancelled()).isEmpty
        assertThat(unwrapWebhookEvent.responseCompleted()).isEmpty
        assertThat(unwrapWebhookEvent.responseFailed()).isEmpty
        assertThat(unwrapWebhookEvent.responseIncomplete()).isEmpty
        assertThat(unwrapWebhookEvent.safetyAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyDeactivationIssued()).isEmpty
        assertThat(unwrapWebhookEvent.safetyOrgAlertCreated()).isEmpty
        assertThat(unwrapWebhookEvent.safetyWarningIssued()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertResolved()).isEmpty
        assertThat(unwrapWebhookEvent.healthAlertTriggered()).isEmpty
        assertThat(unwrapWebhookEvent.agentSessionAsyncActionRequested())
            .contains(agentSessionAsyncActionRequested)
    }

    @Test
    fun ofAgentSessionAsyncActionRequestedRoundtrip() {
        val jsonMapper = jsonMapper()
        val unwrapWebhookEvent =
            UnwrapWebhookEvent.ofAgentSessionAsyncActionRequested(
                AgentSessionAsyncActionRequestedWebhookEvent.builder()
                    .id("id")
                    .createdAt(0L)
                    .data(
                        AgentSessionAsyncActionRequestedWebhookEvent.Data.builder()
                            .id("id")
                            .requestedAction(
                                AgentSessionAsyncActionRequestedWebhookEvent.Data.RequestedAction
                                    .builder()
                                    .callId("call_id")
                                    .turnId("turn_id")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedUnwrapWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unwrapWebhookEvent),
                jacksonTypeRef<UnwrapWebhookEvent>(),
            )

        assertThat(roundtrippedUnwrapWebhookEvent).isEqualTo(unwrapWebhookEvent)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val unwrapWebhookEvent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<UnwrapWebhookEvent>())

        val e = assertThrows<OpenAIInvalidDataException> { unwrapWebhookEvent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
