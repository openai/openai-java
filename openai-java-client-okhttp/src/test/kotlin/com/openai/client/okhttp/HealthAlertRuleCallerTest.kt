package com.openai.client.okhttp

import com.openai.models.admin.organization.health.alertrules.AlertRuleCreateParams
import com.openai.models.admin.organization.health.alertrules.AlertRuleListParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleCreateParams as ProjectParams
import com.openai.models.admin.organization.projects.health.alertrules.AlertRuleListParams as ProjectListParams
import java.util.concurrent.TimeUnit
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HealthAlertRuleCallerTest {
    @Test
    fun autoPagersFollowEmptyPages() {
        for (project in listOf(false, true)) {
            for (async in listOf(false, true)) {
                MockWebServer().use { server ->
                    for (body in
                        listOf(
                            """{"data":[],"has_more":true,"next":"cursor/+"}""",
                            """{"data":[{"id":"first"}],"has_more":true,"next":"empty"}""",
                            """{"data":[],"has_more":true,"next":"last"}""",
                            """{"data":[{"id":"second"}],"has_more":false,"next":null}""",
                        )) server.enqueue(
                        MockResponse().setHeader("Content-Type", "application/json").setBody(body)
                    )
                    val client =
                        OpenAIOkHttpClient.builder()
                            .baseUrl(server.url("/v1").toString())
                            .adminApiKey("test")
                            .build()
                    val orgList = AlertRuleListParams.builder().enabled(true).build()
                    val projectList =
                        ProjectListParams.builder().projectId("proj_owner").enabled(true).build()
                    val ids = mutableListOf<String>()
                    if (async) {
                        val org = client.async().admin().organization()
                        val completion =
                            if (project)
                                org.projects()
                                    .health()
                                    .alertRules()
                                    .list(projectList)
                                    .join()
                                    .autoPager()
                                    .subscribe { ids.add(it.idOrThrow()) }
                                    .onCompleteFuture()
                            else
                                org.health()
                                    .alertRules()
                                    .list(orgList)
                                    .join()
                                    .autoPager()
                                    .subscribe { ids.add(it.idOrThrow()) }
                                    .onCompleteFuture()
                        completion.get(5, TimeUnit.SECONDS)
                    } else {
                        val org = client.admin().organization()
                        if (project)
                            org.projects()
                                .health()
                                .alertRules()
                                .list(projectList)
                                .autoPager()
                                .forEach { ids.add(it.idOrThrow()) }
                        else
                            org.health().alertRules().list(orgList).autoPager().forEach {
                                ids.add(it.idOrThrow())
                            }
                    }
                    assertThat(ids).containsExactly("first", "second")
                    assertThat(server.requestCount).isEqualTo(4)
                    val pages =
                        List(4) {
                            val url = server.takeRequest().requestUrl!!
                            assertThat(url.queryParameter("enabled")).isEqualTo("true")
                            url.queryParameter("page")
                        }
                    assertThat(pages).containsExactly(null, "cursor/+", "empty", "last")
                    client.close()
                }
            }
        }
    }

    @Test
    fun failedCreatesRespectRetryBudget() {
        val params =
            AlertRuleCreateParams.builder()
                .name("rule")
                .condition(
                    AlertRuleCreateParams.Condition.ErrorRate.builder()
                        .threshold(0.1)
                        .windowSeconds(300L)
                        .build()
                )
                .build()
        val projectParams =
            ProjectParams.builder()
                .projectId("proj_owner")
                .name("rule")
                .condition(
                    ProjectParams.Condition.ErrorRate.builder()
                        .threshold(0.1)
                        .windowSeconds(300L)
                        .build()
                )
                .build()
        for (budget in listOf(null, 0, 1, 2)) {
            for (project in listOf(false, true)) {
                for (async in listOf(false, true)) {
                    MockWebServer().use { server ->
                        repeat(3) {
                            server.enqueue(
                                MockResponse()
                                    .setResponseCode(500)
                                    .setHeader("retry-after-ms", "1")
                                    .setBody("{}")
                            )
                        }
                        val client =
                            OpenAIOkHttpClient.builder()
                                .baseUrl(server.url("/v1").toString())
                                .adminApiKey("test")
                                .apply { if (budget != null) maxRetries(budget) }
                                .build()
                        val result = runCatching {
                            if (async) {
                                val org = client.async().admin().organization()
                                if (project)
                                    org.projects()
                                        .health()
                                        .alertRules()
                                        .create(projectParams)
                                        .join()
                                else org.health().alertRules().create(params).join()
                            } else {
                                val org = client.admin().organization()
                                if (project)
                                    org.projects().health().alertRules().create(projectParams)
                                else org.health().alertRules().create(params)
                            }
                        }
                        assertThat(result.isFailure).isTrue()
                        assertThat(server.requestCount).isEqualTo(1 + (budget ?: 2))
                        assertThat(server.takeRequest().method).isEqualTo("POST")
                        client.close()
                    }
                }
            }
        }
    }
}
