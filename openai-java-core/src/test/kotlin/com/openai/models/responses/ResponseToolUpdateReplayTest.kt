package com.openai.models.responses

import com.fasterxml.jackson.databind.JsonNode
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.responses.BetaCompactedResponse
import com.openai.models.beta.responses.BetaContainerAuto
import com.openai.models.beta.responses.BetaContainerNetworkPolicyAllowlist
import com.openai.models.beta.responses.BetaContainerNetworkPolicyDomainSecret
import com.openai.models.beta.responses.BetaFileSearchTool
import com.openai.models.beta.responses.BetaFunctionShellTool
import com.openai.models.beta.responses.BetaIncrementalToolUpdate
import com.openai.models.beta.responses.BetaLocalEnvironment
import com.openai.models.beta.responses.BetaNamespaceTool
import com.openai.models.beta.responses.BetaReplaceToolUpdate
import com.openai.models.beta.responses.BetaResponseConfigurationUpdateItemParam
import com.openai.models.beta.responses.BetaResponseInputItem
import com.openai.models.beta.responses.BetaToolDefinition
import com.openai.models.beta.responses.BetaToolDefinition.Mcp.RequireApproval.McpToolApprovalFilter as BetaApproval
import com.openai.models.beta.responses.BetaToolDefinitionEntry
import com.openai.models.beta.responses.BetaToolReference
import com.openai.models.beta.responses.BetaToolReferenceEntry
import com.openai.models.beta.responses.BetaToolUpdate
import com.openai.models.beta.responses.BetaToolUpdateEntry
import com.openai.models.beta.responses.BetaWebSearchPreviewTool
import com.openai.models.beta.responses.BetaWebSearchTool
import com.openai.models.beta.responses.ResponseCreateParams as BetaResponseCreateParams
import com.openai.models.responses.ToolDefinition.Mcp.RequireApproval.McpToolApprovalFilter as Approval
import com.openai.models.responses.inputitems.ResponseItemList
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

internal class ResponseToolUpdateReplayTest {
    private val mapper = jsonMapper()
    private val history =
        """
        [
          {"type":"configuration_update","id":"cu_1","tools":{"add":[
            {"definition":{"type":"function","name":"lookup"}}
          ]}},
          {"type":"configuration_update","id":"cu_2","tools":{"replace":[
            {"definition":{"type":"function","name":"lookup","strict":null,"parameters":null}}
          ]}},
          {"type":"configuration_update","id":"cu_3","tools":{"replace":[]}}
        ]
        """
            .trimIndent()

    @Test
    fun storedToolUpdatesDistinguishOmittedAndNullFunctionFields() {
        val stored = mapper.readValue("""{"data":$history}""", ResponseItemList::class.java)
        val updates =
            stored.dataOrThrow().map { it.validate().asConfigurationUpdate().toolsOrThrow() }
        val added = updates[0].asIncremental().addOrThrow().single()
        val original = added.asDefinition().definitionOrThrow().asFunction()
        assertThat(original.nameOrThrow()).isEqualTo("lookup")
        assertThat(original._strict().isMissing()).isTrue()
        assertThat(original._parameters().isMissing()).isTrue()

        val replaced = updates[1].asReplace().replaceOrThrow().single()
        val replacement = replaced.asDefinition().definitionOrThrow().asFunction()
        assertThat(replacement._strict().isNull()).isTrue()
        assertThat(replacement._parameters().isNull()).isTrue()
        assertThat(updates[2].asReplace().replaceOrThrow()).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(
        strings = ["""{"replace":null}""", """{"replace":false}""", """{"replace":"invalid"}"""]
    )
    fun malformedReplacementCannotValidateAsAnIncrementalUpdate(json: String) {
        val update = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)

        assertThat(update.isIncremental()).isFalse()
        assertThat(update.isValid()).isFalse()
        assertThat(beta.isIncrementalTool()).isFalse()
        assertThat(beta.isValid()).isFalse()
        assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                """{"replace":[null]}""",
                """{"add":[null]}""",
                """{"remove":[null]}""",
                """{"replace":[{"definition":{"type":"function","name":"lookup","allowed_callers":[null]}}]}""",
                """{"replace":[{"definition":{"type":"file_search","vector_store_ids":["vs_1"],"filters":{"type":"and","filters":[null]}}}]}""",
                """{"replace":[{"definition":{"type":"file_search","vector_store_ids":["vs_1"],"filters":{"type":"in","key":"region","value":[null]}}}]}""",
                """{"add":[{"definition":{"type":"mcp","server_label":"docs","server_url":"https://example.com","allowed_callers":[null]}}]}""",
                """{"add":[{"definition":{"type":"code_interpreter","container":"box","allowed_callers":[null]}}]}""",
                """{"add":[{"definition":{"type":"apply_patch","allowed_callers":[null]}}]}""",
                """{"add":[{"definition":{"type":"shell","allowed_callers":[null]}}]}""",
                """{"add":[{"definition":{"type":"custom","name":"lookup","allowed_callers":[null]}}]}""",
                """{"add":[{"definition":{"type":"namespace","name":"crm","description":"Tools","tools":[null]}}]}""",
                """{"replace":[{"definition":{"type":"namespace","name":"crm","description":"Tools","tools":[{"type":"function","name":"lookup","allowed_callers":[null]}]}}]}""",
                """{"replace":[{"definition":{"type":"namespace","name":"crm","description":"Tools","tools":[{"type":"custom","name":"lookup","allowed_callers":[null]}]}}]}""",
            ]
    )
    fun nullToolUpdateElementsFailValidationAndSurviveReplay(json: String) {
        val update = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)

        assertThat(update.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        assertThatThrownBy { update.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
        assertThatThrownBy { beta.validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @Test
    fun replacementBuiltWithNullJavaListElementFailsValidation() {
        val update =
            ReplaceToolUpdate.builder()
                .replace(java.util.Collections.singletonList<ToolUpdateEntry>(null))
                .build()

        assertThat(update.isValid()).isFalse()
        assertThatThrownBy { update.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
    }

    @Test
    fun nullCallerInJavaListFailsDefinitionValidation() {
        val function =
            ToolDefinition.Function.builder()
                .name("lookup")
                .allowedCallers(
                    java.util.Collections.singletonList<ToolDefinition.Function.AllowedCaller>(null)
                )
                .build()
        val beta =
            BetaToolDefinition.Function.builder()
                .name("lookup")
                .allowedCallers(
                    java.util.Collections.singletonList<BetaToolDefinition.Function.AllowedCaller>(
                        null
                    )
                )
                .build()

        assertThat(function.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        assertThatThrownBy { function.validate() }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
        assertThatThrownBy { beta.validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                """{"replace":[],"add":[{"reference":{"type":"clock"}}]}""",
                """{"replace":[],"remove":[{"type":"clock"}]}""",
                """{"add":null,"replace":[]}""",
            ]
    )
    fun conflictingOperationsStayRawAndFailValidation(json: String) {
        assertConflictingOperations(
            mapper.readValue(json, ToolUpdate::class.java),
            mapper.readValue(json, BetaToolUpdate::class.java),
            json,
        )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun replacementFactoriesRejectIncrementalProperties(javaNull: Boolean) {
        val properties =
            java.util.Collections.singletonMap<String, JsonValue>(
                "add",
                if (javaNull) null else JsonValue.from(emptyList<String>()),
            )
        val expected = if (javaNull) "null" else "[]"
        assertConflictingOperations(
            ToolUpdate.ofReplace(
                ReplaceToolUpdate.builder()
                    .replace(emptyList())
                    .putAllAdditionalProperties(properties)
                    .build()
            ),
            BetaToolUpdate.ofReplaceTool(
                BetaReplaceToolUpdate.builder()
                    .replace(emptyList())
                    .putAllAdditionalProperties(properties)
                    .build()
            ),
            """{"replace":[],"add":$expected}""",
        )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun incrementalFactoriesRejectReplacementProperties(javaNull: Boolean) {
        val properties =
            java.util.Collections.singletonMap<String, JsonValue>(
                "replace",
                if (javaNull) null else JsonValue.from(emptyList<String>()),
            )
        val expected = if (javaNull) "null" else "[]"
        assertConflictingOperations(
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder()
                    .remove(emptyList())
                    .putAllAdditionalProperties(properties)
                    .build()
            ),
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder()
                    .remove(emptyList())
                    .putAllAdditionalProperties(properties)
                    .build()
            ),
            """{"remove":[],"replace":$expected}""",
        )
    }

    @Test
    fun missingAdditionalPropertiesKeepTypedOperations() {
        val replace =
            ReplaceToolUpdate.builder()
                .replace(emptyList())
                .putAdditionalProperty("remove", JsonMissing.of())
                .build()
        val incremental =
            BetaIncrementalToolUpdate.builder()
                .add(emptyList())
                .putAdditionalProperty("replace", JsonMissing.of())
                .build()
        assertThat(mapper.valueToTree<JsonNode>(ToolUpdate.ofReplace(replace)))
            .isEqualTo(mapper.readTree("""{"replace":[]}"""))
        assertThat(mapper.valueToTree<JsonNode>(BetaToolUpdate.ofIncrementalTool(incremental)))
            .isEqualTo(mapper.readTree("""{"add":[]}"""))
        assertThat(ToolUpdate.ofReplace(replace).isReplace()).isTrue()
        assertThat(BetaToolUpdate.ofIncrementalTool(incremental).isIncrementalTool()).isTrue()
    }

    @Test
    fun unrelatedPropertiesKeepTypedOperations() {
        val extra = JsonValue.from(true)
        val replace =
            ReplaceToolUpdate.builder()
                .replace(emptyList())
                .putAdditionalProperty("extra", extra)
                .build()
        val incremental =
            BetaIncrementalToolUpdate.builder()
                .add(emptyList())
                .putAdditionalProperty("extra", extra)
                .build()
        assertThat(ToolUpdate.ofReplace(replace).validate().asReplace()).isEqualTo(replace)
        assertThat(BetaToolUpdate.ofIncrementalTool(incremental).validate().asIncrementalTool())
            .isEqualTo(incremental)
    }

    private fun assertConflictingOperations(
        update: ToolUpdate,
        beta: BetaToolUpdate,
        json: String,
    ) {
        assertThat(update.isReplace()).isFalse()
        assertThat(update.isIncremental()).isFalse()
        assertThat(beta.isReplaceTool()).isFalse()
        assertThat(beta.isIncrementalTool()).isFalse()
        assertThat(update.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @Test
    fun nullJavaToolInNamespaceFailsValidation() {
        val namespace =
            NamespaceTool.builder()
                .name("crm")
                .description("Tools")
                .tools(java.util.Collections.singletonList<NamespaceTool.Tool>(null))
                .build()
        val beta =
            BetaNamespaceTool.builder()
                .name("crm")
                .description("Tools")
                .tools(java.util.Collections.singletonList<BetaNamespaceTool.Tool>(null))
                .build()

        assertThat(ToolDefinition.ofNamespace(namespace).isValid()).isFalse()
        assertThat(BetaToolDefinition.ofNamespace(beta).isValid()).isFalse()
    }

    @Test
    fun structuredVisitorKeepsCredentialsOutOfDefaultErrorsAndForwardsThemToCustomHandlers() {
        val item =
            mapper.readValue(
                """
            {"id":"cu","type":"configuration_update","tools":{"add":[{"definition":{
              "type":"mcp","server_label":"docs","server_url":"https://example.com",
              "authorization":"synthetic-token","headers":{"X-Test":"synthetic-header"}
            }}]}}
            """,
                ResponseConfigurationUpdateItem::class.java,
            )
        val visitor =
            mock<StructuredResponseOutputItem.Visitor<String, String>>(
                defaultAnswer = org.mockito.Mockito.CALLS_REAL_METHODS
            )
        assertThatThrownBy { visitor.visitConfigurationUpdate(item) }
            .isInstanceOf(OpenAIInvalidDataException::class.java)
            .hasMessage("Unknown ResponseOutputItem")

        val expected = JsonValue.from(item)
        org.mockito.kotlin.doReturn("handled").whenever(visitor).unknown(expected)
        assertThat(visitor.visitConfigurationUpdate(item)).isEqualTo("handled")
    }

    private val secretPolicy =
        """{"type":"allowlist","allowed_domains":["example.com"],"domain_secrets":[{"domain":"example.com","name":"TOKEN","value":"synthetic-secret"}]}"""

    @Test
    fun rawContainersAndPoliciesKeepSecretsOutOfDiagnostics() {
        val container = """{"type":"auto","network_policy":$secretPolicy}"""
        val policyValue = mapper.readValue(secretPolicy, JsonValue::class.java)
        val containerValue = mapper.readValue(container, JsonValue::class.java)
        val auto =
            ToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto.builder()
                .networkPolicy(policyValue)
                .build()
        val betaAuto =
            BetaToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto.builder()
                .networkPolicy(policyValue)
                .build()
        val code = ToolDefinition.CodeInterpreter.builder().container(containerValue).build()
        val betaCode =
            BetaToolDefinition.CodeInterpreter.builder().container(containerValue).build()
        for (read in
            listOf(
                auto::networkPolicy,
                auto::networkPolicyOrThrow,
                betaAuto::networkPolicy,
                betaAuto::networkPolicyOrThrow,
                code::container,
                code::containerOrThrow,
                betaCode::container,
                betaCode::containerOrThrow,
            )) {
            assertThatThrownBy { read() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
                .hasMessageNotContaining("synthetic-secret")
        }
        for (value in listOf(auto, betaAuto, code, betaCode)) {
            assertThat(value.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.writeValueAsString(value)).contains("synthetic-secret")
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["disabled", "future_policy"])
    fun otherNetworkPoliciesKeepSecretsOutOfDiagnostics(type: String) {
        val json = secretPolicy.replace("allowlist", type)
        val policy =
            mapper.readValue(
                json,
                ToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto
                        .NetworkPolicy::class
                    .java,
            )
        val beta =
            mapper.readValue(
                json,
                BetaToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto
                        .NetworkPolicy::class
                    .java,
            )
        if (type == "disabled") {
            assertThat(policy.asDisabled().toString()).doesNotContain("synthetic-secret")
            assertThat(beta.asDisabled().toString()).doesNotContain("synthetic-secret")
        }
        for (value in listOf(policy, beta)) {
            assertThat(value.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
        }
    }

    @Test
    fun hostedReferencesRetainExtraPropertiesWithoutLoggingSecrets() {
        val definition =
            """{"type":"code_interpreter","container":{"type":"auto","network_policy":$secretPolicy}}"""
        for (json in
            listOf("""{"remove":[$definition]}""", """{"add":[{"reference":$definition}]}""")) {
            val update = mapper.readValue(json, ToolUpdate::class.java).validate()
            val beta = mapper.readValue(json, BetaToolUpdate::class.java).validate()
            for (value in listOf(update, beta)) {
                assertThat(value.toString()).doesNotContain("synthetic-secret")
                assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
            }
        }
    }

    @Test
    fun nullDomainSecretsFailValidationAndSurviveReplay() {
        val policy =
            ContainerNetworkPolicyAllowlist.builder()
                .allowedDomains(listOf("example.com"))
                .domainSecrets(
                    java.util.Collections.singletonList<ContainerNetworkPolicyDomainSecret>(null)
                )
                .build()
        val beta =
            BetaContainerNetworkPolicyAllowlist.builder()
                .allowedDomains(listOf("example.com"))
                .domainSecrets(
                    java.util.Collections.singletonList<BetaContainerNetworkPolicyDomainSecret>(
                        null
                    )
                )
                .build()
        assertThat(policy.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (validate in listOf(policy::validate, beta::validate)) {
            assertThatThrownBy { validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        }
        assertInvalidDefinitionsReplay(
            """{"type":"code_interpreter","container":{"type":"auto","network_policy":{"type":"allowlist","allowed_domains":["example.com"],"domain_secrets":[null]}}}"""
        )
    }

    @Test
    fun nullMcpToolNamesFailValidationAndSurviveReplay() {
        val names = java.util.Collections.singletonList<String>(null)
        val mcp =
            ToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .allowedToolsOfMcp(names)
                .build()
        val beta =
            BetaToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .allowedToolsOfMcp(names)
                .build()
        assertThat(mcp.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (validate in listOf(mcp::validate, beta::validate)) {
            assertThatThrownBy { validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        }
        assertInvalidDefinitionsReplay(
            """{"type":"mcp","server_label":"docs","server_url":"https://example.com","allowed_tools":[null]}"""
        )
    }

    @Test
    fun nullMcpFilterNamesFailValidationAndSurviveReplay() {
        val names = java.util.Arrays.asList<String>("search", null)
        val filter =
            ToolDefinition.Mcp.AllowedTools.McpToolFilter.builder().toolNames(names).build()
        val betaFilter =
            BetaToolDefinition.Mcp.AllowedTools.McpToolFilter.builder().toolNames(names).build()
        val mcp =
            ToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .allowedTools(filter)
                .build()
        val beta =
            BetaToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .allowedTools(betaFilter)
                .build()
        assertThat(mcp.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (validate in listOf(mcp::validate, beta::validate)) {
            assertThatThrownBy { validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        }
        assertInvalidDefinitionsReplay(
            """{"type":"mcp","server_label":"docs","server_url":"https://example.com","allowed_tools":{"tool_names":["search",null]}}"""
        )
    }

    @ParameterizedTest
    @ValueSource(strings = ["always", "never"])
    fun nullApprovalFilterNamesFailValidationAndSurviveReplay(mode: String) {
        val names = java.util.Arrays.asList<String>("search", null)
        val approval = Approval.builder()
        val betaApproval = BetaApproval.builder()
        if (mode == "always") {
            approval.always(Approval.Always.builder().toolNames(names).build())
            betaApproval.always(BetaApproval.Always.builder().toolNames(names).build())
        } else {
            approval.never(Approval.Never.builder().toolNames(names).build())
            betaApproval.never(BetaApproval.Never.builder().toolNames(names).build())
        }
        val mcp =
            ToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .requireApproval(approval.build())
                .build()
        val beta =
            BetaToolDefinition.Mcp.builder()
                .serverLabel("docs")
                .serverUrl("https://example.com")
                .requireApproval(betaApproval.build())
                .build()
        assertThat(mcp.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (validate in listOf(mcp::validate, beta::validate)) {
            assertThatThrownBy { validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        }
        assertInvalidDefinitionsReplay(
            """{"type":"mcp","server_label":"docs","server_url":"https://example.com","require_approval":{"$mode":{"tool_names":["search",null]}}}"""
        )
    }

    private fun assertInvalidDefinitionsReplay(definition: String) {
        val json = """{"add":[{"definition":$definition}]}"""
        val update = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)
        assertThat(update.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (value in listOf(update, beta)) {
            assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
        }
    }

    @Test
    fun rawShellPoliciesAndEnvironmentsDoNotRevealSecrets() {
        val policy = mapper.readValue(secretPolicy, JsonValue::class.java)
        val raw =
            mapper.readValue(
                """{"type":"container_auto","network_policy":$secretPolicy}""",
                JsonValue::class.java,
            )
        val auto = ContainerAuto.builder().networkPolicy(policy).build()
        val betaAuto = BetaContainerAuto.builder().networkPolicy(policy).build()
        val shell = FunctionShellTool.builder().environment(raw).build()
        val betaShell = BetaFunctionShellTool.builder().environment(raw).build()
        for (read in
            listOf(
                auto::networkPolicy,
                auto::networkPolicyOrThrow,
                betaAuto::networkPolicy,
                betaAuto::networkPolicyOrThrow,
                shell::environment,
                shell::environmentOrThrow,
                betaShell::environment,
                betaShell::environmentOrThrow,
            )) {
            assertThatThrownBy { read() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
                .hasMessageNotContaining("synthetic-secret")
        }
        for (value in listOf(auto, betaAuto, shell, betaShell)) {
            assertThat(value.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.writeValueAsString(value)).contains("synthetic-secret")
        }
        val stable = ToolDefinition.ofShell(FunctionShellTool.builder().environment(auto).build())
        val beta =
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder().environment(betaAuto).build()
            )
        for (validate in listOf(stable::validate, beta::validate)) {
            assertThatThrownBy { validate() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
                .hasMessageNotContaining("synthetic-secret")
        }
        for (value in listOf(stable, beta)) {
            assertThat(value.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.writeValueAsString(value)).contains("synthetic-secret")
        }
    }

    @Test
    fun shellSettingsRetainSecretsOnlyOnTheWire() {
        val unknown = secretPolicy.replace("allowlist", "future_policy")
        for (json in
            listOf(
                """{"type":"container_auto","network_policy":$unknown}""",
                """{"type":"future_environment","network_policy":$secretPolicy}""",
                """{"type":"local","network_policy":$secretPolicy}""",
                """{"type":"container_reference","container_id":"cntr_123","network_policy":$secretPolicy}""",
            )) {
            val env = mapper.readValue(json, FunctionShellTool.Environment::class.java)
            val beta = mapper.readValue(json, BetaFunctionShellTool.Environment::class.java)
            for (value in listOf(env, beta)) {
                assertThat(value.toString()).doesNotContain("synthetic-secret")
                assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
            }
        }
        for (value in
            listOf(
                mapper.readValue(unknown, ContainerAuto.NetworkPolicy::class.java),
                mapper.readValue(unknown, BetaContainerAuto.NetworkPolicy::class.java),
            )) {
            assertThat(value.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(unknown))
        }
    }

    private fun <T> nullElement(): List<T> = java.util.Collections.singletonList<T>(null)

    private fun assertInvalidTool(stable: ToolDefinition, beta: BetaToolDefinition) {
        assertThat(stable.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        for (validate in listOf(stable::validate, beta::validate)) {
            assertThatThrownBy { validate() }.isInstanceOf(OpenAIInvalidDataException::class.java)
        }
        val json = mapper.writeValueAsString(stable)
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
        assertThat(json).contains("[null]")
        assertInvalidDefinitionsReplay(json)
    }

    @Test
    fun shellSkillListsRejectNullsAndPreserveReplay() {
        assertInvalidTool(
            ToolDefinition.ofShell(
                FunctionShellTool.builder()
                    .environment(ContainerAuto.builder().skills(nullElement()).build())
                    .build()
            ),
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder()
                    .environment(BetaContainerAuto.builder().skills(nullElement()).build())
                    .build()
            ),
        )
        assertInvalidTool(
            ToolDefinition.ofShell(
                FunctionShellTool.builder()
                    .environment(LocalEnvironment.builder().skills(nullElement()).build())
                    .build()
            ),
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder()
                    .environment(BetaLocalEnvironment.builder().skills(nullElement()).build())
                    .build()
            ),
        )
    }

    @Test
    fun shellFileIdsRejectNullsAndPreserveReplay() {
        assertInvalidTool(
            ToolDefinition.ofShell(
                FunctionShellTool.builder()
                    .environment(ContainerAuto.builder().fileIds(nullElement()).build())
                    .build()
            ),
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder()
                    .environment(BetaContainerAuto.builder().fileIds(nullElement()).build())
                    .build()
            ),
        )
    }

    @Test
    fun webSearchContentTypesRejectNullsAndPreserveReplay() {
        assertInvalidTool(
            ToolDefinition.ofWebSearchTool(
                WebSearchTool.builder()
                    .type(WebSearchTool.Type.WEB_SEARCH)
                    .searchContentTypes(nullElement())
                    .build()
            ),
            BetaToolDefinition.ofWebSearchTool(
                BetaWebSearchTool.builder()
                    .type(BetaWebSearchTool.Type.WEB_SEARCH)
                    .searchContentTypes(nullElement())
                    .build()
            ),
        )
        assertInvalidTool(
            ToolDefinition.ofWebSearchPreviewTool(
                WebSearchPreviewTool.builder()
                    .type(WebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                    .searchContentTypes(nullElement())
                    .build()
            ),
            BetaToolDefinition.ofWebSearchPreviewTool(
                BetaWebSearchPreviewTool.builder()
                    .type(BetaWebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                    .searchContentTypes(nullElement())
                    .build()
            ),
        )
    }

    @Test
    fun webSearchDomainsRejectNullsAndPreserveReplay() {
        val filter = WebSearchTool.Filters.builder().allowedDomains(nullElement()).build()
        val betaFilter = BetaWebSearchTool.Filters.builder().allowedDomains(nullElement()).build()
        assertInvalidTool(
            ToolDefinition.ofWebSearchTool(
                WebSearchTool.builder().type(WebSearchTool.Type.WEB_SEARCH).filters(filter).build()
            ),
            BetaToolDefinition.ofWebSearchTool(
                BetaWebSearchTool.builder()
                    .type(BetaWebSearchTool.Type.WEB_SEARCH)
                    .filters(betaFilter)
                    .build()
            ),
        )
    }

    @Test
    fun codeInterpreterFileIdsRejectNullsAndPreserveReplay() {
        val auto =
            ToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto.builder()
                .fileIds(nullElement())
                .build()
        val beta =
            BetaToolDefinition.CodeInterpreter.Container.CodeInterpreterToolAuto.builder()
                .fileIds(nullElement())
                .build()
        assertInvalidTool(
            ToolDefinition.ofCodeInterpreter(
                ToolDefinition.CodeInterpreter.builder().container(auto).build()
            ),
            BetaToolDefinition.ofCodeInterpreter(
                BetaToolDefinition.CodeInterpreter.builder().container(beta).build()
            ),
        )
    }

    @Test
    fun policyDomainsRejectNullsAndPreserveReplay() {
        val policy = ContainerNetworkPolicyAllowlist.builder().allowedDomains(nullElement()).build()
        val beta =
            BetaContainerNetworkPolicyAllowlist.builder().allowedDomains(nullElement()).build()
        assertInvalidTool(
            ToolDefinition.ofShell(
                FunctionShellTool.builder()
                    .environment(ContainerAuto.builder().networkPolicy(policy).build())
                    .build()
            ),
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder()
                    .environment(BetaContainerAuto.builder().networkPolicy(beta).build())
                    .build()
            ),
        )
    }

    @Test
    fun networkPolicySecretsSurviveReplayWithoutAppearingInDiagnostics() {
        val json =
            """
            {"add":[{"definition":{"type":"code_interpreter","container":{"type":"auto",
              "network_policy":{"type":"allowlist","allowed_domains":["example.com"],
              "domain_secrets":[{"domain":"example.com","name":"TOKEN","value":"synthetic-secret"}]}}}}]}
            """
        val stable = mapper.readValue(json, ToolUpdate::class.java).validate()
        val beta = mapper.readValue(json, BetaToolUpdate::class.java).validate()
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain("synthetic-secret")
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [true, false])
    fun mixedEntriesAreInvalidBeforeAndAfterReplay(explicitNull: Boolean) {
        val definition = """{"type":"web_search"}"""
        val reference = """{"type":"mcp","server_label":"demo"}"""
        val extraDefinition = if (explicitNull) "null" else definition
        val extraReference = if (explicitNull) "null" else reference
        val def =
            mapper.readValue("""{"definition":$definition}""", ToolDefinitionEntry::class.java)
        val betaDef =
            mapper.readValue("""{"definition":$definition}""", BetaToolDefinitionEntry::class.java)
        val ref = ToolReferenceEntry.builder().mcpReference("demo").build()
        val betaRef = BetaToolReferenceEntry.builder().mcpReference("demo").build()
        val extraDef =
            if (explicitNull) mapOf("definition" to JsonValue.from(null)) else def._allProperties()
        val extraRef =
            if (explicitNull) mapOf("reference" to JsonValue.from(null)) else ref._allProperties()
        assertMixedEntries(
            IncrementalToolUpdate.builder()
                .addAdd(ref.toBuilder().putAllAdditionalProperties(extraDef).build())
                .build(),
            BetaIncrementalToolUpdate.builder()
                .addAdd(betaRef.toBuilder().putAllAdditionalProperties(extraDef).build())
                .build(),
            """{"add":[{"reference":$reference,"definition":$extraDefinition}]}""",
        )
        assertMixedEntries(
            IncrementalToolUpdate.builder()
                .addAdd(def.toBuilder().putAllAdditionalProperties(extraRef).build())
                .build(),
            BetaIncrementalToolUpdate.builder()
                .addAdd(betaDef.toBuilder().putAllAdditionalProperties(extraRef).build())
                .build(),
            """{"add":[{"definition":$definition,"reference":$extraReference}]}""",
        )
    }

    private fun assertMixedEntries(
        stable: IncrementalToolUpdate,
        beta: BetaIncrementalToolUpdate,
        json: String,
    ) {
        assertThat(stable.isValid()).isFalse()
        assertThat(beta.isValid()).isFalse()
        val expected = mapper.readTree(json)
        assertThat(mapper.valueToTree<JsonNode>(stable)).isEqualTo(expected)
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(expected)
        assertThat(mapper.readValue(json, IncrementalToolUpdate::class.java).isValid()).isFalse()
        assertThat(mapper.readValue(json, BetaIncrementalToolUpdate::class.java).isValid())
            .isFalse()
    }

    @Test
    fun missingDefinitionKeepsTypedReference() {
        val entry =
            ToolReferenceEntry.builder()
                .mcpReference("demo")
                .putAdditionalProperty("definition", JsonMissing.of())
                .build()
        val beta =
            BetaToolReferenceEntry.builder()
                .mcpReference("demo")
                .putAdditionalProperty("definition", JsonMissing.of())
                .build()
        val expected = mapper.readTree("""{"reference":{"type":"mcp","server_label":"demo"}}""")
        assertThat(mapper.valueToTree<JsonNode>(ToolUpdateEntry.ofReference(entry)))
            .isEqualTo(expected)
        assertThat(mapper.valueToTree<JsonNode>(BetaToolUpdateEntry.ofReference(beta)))
            .isEqualTo(expected)
        assertThat(ToolUpdateEntry.ofReference(entry).validate().isReference()).isTrue()
        assertThat(BetaToolUpdateEntry.ofReference(beta).validate().isReference()).isTrue()
    }

    @Test
    fun mcpCredentialsStayOnTheWireAndOutOfDiagnostics() {
        val definition =
            """
            {"type":"mcp","server_label":"docs","server_url":"https://example.com/mcp?api_key=synthetic-query-secret",
             "authorization":"synthetic-token","headers":{"X-Test":"synthetic-header"}}
        """
        val mcp = mapper.readValue(definition, ToolDefinition::class.java).asMcp()
        val betaMcp = mapper.readValue(definition, BetaToolDefinition::class.java).asMcp()
        for (value in listOf(mcp, betaMcp, mcp.headers().get(), betaMcp.headers().get())) {
            assertThat(value.toString())
                .doesNotContain("synthetic-token", "synthetic-header", "synthetic-query-secret")
        }

        for (json in
            listOf(
                """{"replace":[{"definition":$definition}]}""",
                """{"upsert":[{"definition":$definition}]}""",
                """{"remove":[$definition]}""",
                """{"add":[{"reference":$definition}]}""",
                """{"replace":[],"upsert":[{"definition":$definition}]}""",
                """{"add":[{"definition":$definition}],"replace":[]}""",
                """{"add":[{"definition":$definition,"reference":{"type":"clock"}}]}""",
            )) {
            val update = mapper.readValue(json, ToolUpdate::class.java)
            val beta = mapper.readValue(json, BetaToolUpdate::class.java)
            for (value in listOf(update, beta)) {
                assertThat(value.toString())
                    .doesNotContain("synthetic-token", "synthetic-header", "synthetic-query-secret")
                assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
            }
        }
    }

    @Test
    fun rawMcpDefinitionsSurviveReplayWithoutLoggingCredentials() {
        val mcp =
            JsonValue.from(
                mapOf(
                    "type" to "mcp",
                    "server_label" to "docs",
                    "server_url" to "https://example.com",
                    "authorization" to "synthetic-token",
                    "headers" to mapOf("X-Test" to "synthetic-header"),
                )
            )
        val entries = JsonValue.from(listOf(mapOf("definition" to mcp)))
        val references = JsonValue.from(listOf(mcp))
        val tools = JsonValue.from(mapOf("add" to entries))
        val entry = ToolDefinitionEntry.builder().definition(mcp).build()
        val beta = BetaToolDefinitionEntry.builder().definition(mcp).build()
        for (read in
            listOf(
                entry::definition,
                entry::definitionOrThrow,
                entry::validate,
                beta::definition,
                beta::definitionOrThrow,
                beta::validate,
            )) {
            assertThatThrownBy { read() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
                .hasMessageContaining("definition")
                .hasMessageContaining("[REDACTED]")
                .hasMessageNotContaining("synthetic-token")
                .hasMessageNotContaining("synthetic-header")
        }

        val reference = ToolReferenceEntry.builder().reference(mcp).build()
        val betaReference = BetaToolReferenceEntry.builder().reference(mcp).build()
        val cleanDefinition = JsonValue.from(mapOf("type" to "web_search"))
        val values =
            listOf(
                entry,
                beta,
                ToolReferenceEntry.builder()
                    .mcpReference("demo")
                    .putAllAdditionalProperties(entry._allProperties())
                    .build(),
                BetaToolReferenceEntry.builder()
                    .mcpReference("demo")
                    .putAllAdditionalProperties(beta._allProperties())
                    .build(),
                ToolDefinitionEntry.builder()
                    .definition(cleanDefinition)
                    .putAllAdditionalProperties(reference._allProperties())
                    .build(),
                BetaToolDefinitionEntry.builder()
                    .definition(cleanDefinition)
                    .putAllAdditionalProperties(betaReference._allProperties())
                    .build(),
                entry.toBuilder().putAdditionalProperty("definition", mcp).build(),
                beta.toBuilder().putAdditionalProperty("definition", mcp).build(),
                reference,
                betaReference,
                IncrementalToolUpdate.builder().remove(references).build(),
                BetaIncrementalToolUpdate.builder().remove(references).build(),
                IncrementalToolUpdate.builder().add(entries).build(),
                BetaIncrementalToolUpdate.builder().add(entries).build(),
                ReplaceToolUpdate.builder().replace(entries).build(),
                BetaReplaceToolUpdate.builder().replace(entries).build(),
                ResponseConfigurationUpdateItemParam.builder().tools(tools).build(),
                BetaResponseConfigurationUpdateItemParam.builder().tools(tools).build(),
            )
        for (value in values) {
            assertThat(value.toString()).doesNotContain("synthetic-token", "synthetic-header")
            assertThat(mapper.writeValueAsString(value))
                .contains("synthetic-token", "synthetic-header")
        }
    }

    @Test
    fun mcpDefinitionsCarryDestinationsAndReferencesOnlyNeedLabels() {
        val url = "https://example.com/mcp?api_key=synthetic-query-secret"
        val mcp = ToolDefinition.Mcp.builder().serverLabel("docs").serverUrl(url).build()
        val betaMcp = BetaToolDefinition.Mcp.builder().serverLabel("docs").serverUrl(url).build()
        val update =
            ReplaceToolUpdate.builder()
                .addReplace(ToolDefinitionEntry.builder().definition(mcp).build())
                .addReplace(ToolReferenceEntry.builder().mcpReference("existing").build())
                .build()
        val beta =
            BetaReplaceToolUpdate.builder()
                .addReplace(BetaToolDefinitionEntry.builder().definition(betaMcp).build())
                .addReplace(BetaToolReferenceEntry.builder().mcpReference("existing").build())
                .build()
        val expected =
            mapper.readTree(
                """
            {"replace":[
              {"definition":{"type":"mcp","server_label":"docs","server_url":"$url"}},
              {"reference":{"type":"mcp","server_label":"existing"}}
            ]}
            """
            )

        for (value in listOf(update, beta)) {
            assertThat(value.toString()).doesNotContain("synthetic-query-secret")
        }
        assertThat(mapper.valueToTree<JsonNode>(update.validate())).isEqualTo(expected)
        assertThat(mapper.valueToTree<JsonNode>(beta.validate())).isEqualTo(expected)
    }

    @Test
    fun unknownOperationsDispatchToUnknownWhileEmptyUpdatesStayIncremental() {
        val json = """{"upsert":[]}"""
        val extra = JsonValue.from(emptyList<String>())
        val built =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder().putAdditionalProperty("upsert", extra).build()
            )
        val betaBuilt =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().putAdditionalProperty("upsert", extra).build()
            )
        for (update in listOf(mapper.readValue(json, ToolUpdate::class.java), built)) {
            val visitor = mock<ToolUpdate.Visitor<Unit>>()
            update.accept(visitor)
            verify(visitor).unknown(any())
            assertThat(update.isValid()).isFalse()
            assertThatThrownBy { update.validate() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
        for (update in listOf(mapper.readValue(json, BetaToolUpdate::class.java), betaBuilt)) {
            val visitor = mock<BetaToolUpdate.Visitor<Unit>>()
            update.accept(visitor)
            verify(visitor).unknown(any())
            assertThat(update.isValid()).isFalse()
            assertThatThrownBy { update.validate() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
        for (known in listOf("{}", """{"add":[],"future":true}""", """{"remove":[]}""")) {
            assertThat(mapper.readValue(known, ToolUpdate::class.java).validate().isIncremental())
                .isTrue()
            assertThat(
                    mapper
                        .readValue(known, BetaToolUpdate::class.java)
                        .validate()
                        .isIncrementalTool()
                )
                .isTrue()
        }
    }

    @Test
    fun nullVectorStoreIdsFailValidationAndSurviveReplay() {
        assertInvalidTool(
            ToolDefinition.ofFileSearch(
                FileSearchTool.builder().vectorStoreIds(nullElement()).build()
            ),
            BetaToolDefinition.ofFileSearch(
                BetaFileSearchTool.builder().vectorStoreIds(nullElement()).build()
            ),
        )
    }

    @ParameterizedTest
    @ValueSource(strings = ["add", "remove"])
    fun copiedKnownOperationsRemainIncremental(operation: String) {
        val item =
            if (operation == "add") """{"reference":{"type":"clock"}}""" else """{"type":"clock"}"""
        val json = """{"$operation":[$item]}"""
        val stable = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)
        val copied =
            IncrementalToolUpdate.builder()
                .putAllAdditionalProperties(stable.asIncremental()._allProperties())
                .build()
        val copiedBeta =
            BetaIncrementalToolUpdate.builder()
                .putAllAdditionalProperties(beta.asIncrementalTool()._allProperties())
                .build()
        for (update in listOf(stable, ToolUpdate.ofIncremental(copied))) {
            val visitor = mock<ToolUpdate.Visitor<Unit>>()
            update.validate().accept(visitor)
            verify(visitor).visitIncremental(any())
            assertThat(update.asIncremental().add()).isEqualTo(stable.asIncremental().add())
            assertThat(update.asIncremental().remove()).isEqualTo(stable.asIncremental().remove())
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
        for (update in listOf(beta, BetaToolUpdate.ofIncrementalTool(copiedBeta))) {
            val visitor = mock<BetaToolUpdate.Visitor<Unit>>()
            update.validate().accept(visitor)
            verify(visitor).visitIncrementalTool(any())
            assertThat(update.asIncrementalTool().add()).isEqualTo(beta.asIncrementalTool().add())
            assertThat(update.asIncrementalTool().remove())
                .isEqualTo(beta.asIncrementalTool().remove())
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["add", "remove"])
    fun copiedNullOperationsFailBeforeAndAfterReplay(operation: String) {
        val json = """{"$operation":[null]}"""
        val stable = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)
        val copy =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder()
                    .putAllAdditionalProperties(stable.asIncremental()._allProperties())
                    .build()
            )
        val betaCopy =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder()
                    .putAllAdditionalProperties(beta.asIncrementalTool()._allProperties())
                    .build()
            )
        for (update in
            listOf(
                copy,
                mapper.readValue(mapper.writeValueAsString(copy), ToolUpdate::class.java),
            )) {
            assertThat(update.isValid()).isFalse()
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
        for (update in
            listOf(
                betaCopy,
                mapper.readValue(mapper.writeValueAsString(betaCopy), BetaToolUpdate::class.java),
            )) {
            assertThat(update.isValid()).isFalse()
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun replayKeepsExactFileSearchIds(nested: Boolean) {
        val comparison = """{"type":"eq","key":"record_id","value":9007199254740993}"""
        val filter = if (nested) """{"type":"and","filters":[$comparison]}""" else comparison
        val json =
            """{"replace":[{"definition":{"type":"file_search","vector_store_ids":["vs_1"],"filters":$filter}}]}"""
        val stable = mapper.readValue(json, ToolUpdate::class.java).validate()
        val beta = mapper.readValue(json, BetaToolUpdate::class.java).validate()
        for (update in listOf(stable, beta)) {
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun toolDiagnosticsOmitBinaryDataWhileReplayKeepsIt(image: Boolean) {
        val payload = "c3ludGhldGljLXppcA=="
        val definition =
            if (image)
                """{"type":"image_generation","input_image_mask":{"image_url":"data:image/png;base64,$payload"}}"""
            else
                """{"type":"shell","environment":{"type":"container_auto","skills":[{"type":"inline","name":"test","description":"test","source":{"type":"base64","media_type":"application/zip","data":"$payload"}}]}}"""
        val json = """{"replace":[{"definition":$definition}]}"""
        val stable = mapper.readValue(json, ToolUpdate::class.java).validate()
        val beta = mapper.readValue(json, BetaToolUpdate::class.java).validate()
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain(payload)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun copiedShellSkillsStayOutOfDiagnosticsAndValidationErrors(reference: Boolean) {
        val sentinel = "SYNTHETIC_ZIP_CONTENT"
        val fields =
            if (reference) """"type":"container_reference","container_id":"cntr_1""""
            else """"type":"container_auto""""
        val data = if (reference) "\"$sentinel\"" else """{"base64":"$sentinel"}"""
        val skill =
            """{"type":"inline","name":"test","description":"test","source":{"type":"base64","media_type":"application/zip","data":$data}}"""
        val json =
            """{"add":[{"definition":{"type":"shell","environment":{$fields,"skills":[$skill]}}}]}"""
        val raw = mapper.readValue(json, JsonValue::class.java).asObject().get()
        val stable =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder().putAllAdditionalProperties(raw).build()
            )
        val beta =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().putAllAdditionalProperties(raw).build()
            )
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain(sentinel)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
        if (reference) {
            stable.validate()
            beta.validate()
        } else {
            for (validate in listOf(stable::validate, beta::validate)) {
                assertThatThrownBy { validate() }
                    .isInstanceOf(OpenAIInvalidDataException::class.java)
                    .hasMessage("'add' contains an invalid element at index 0")
                    .hasNoCause()
            }
            for (validate in
                listOf(
                    stable.asIncremental().addOrThrow().single()::validate,
                    beta.asIncrementalTool().addOrThrow().single()::validate,
                )) {
                assertThatThrownBy { validate() }
                    .isInstanceOf(OpenAIInvalidDataException::class.java)
                    .hasMessage("'skills' contains an invalid element at index 0")
                    .hasNoCause()
            }
        }
    }

    private fun copiedAdd(definition: String): Pair<ToolUpdate, BetaToolUpdate> {
        val json = """{"add":[{"definition":$definition}]}"""
        val raw = mapper.readValue(json, JsonValue::class.java).asObject().get()
        return ToolUpdate.ofIncremental(
            IncrementalToolUpdate.builder().putAllAdditionalProperties(raw).build()
        ) to
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().putAllAdditionalProperties(raw).build()
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun copiedDefinitionsNeverPrintCredentials(namespace: Boolean) {
        val secret = "synthetic-leftover-token"
        val definition =
            if (namespace)
                """{"type":"namespace","name":"tools","description":"test","tools":[{"type":"mcp","server_label":"demo","authorization":"$secret"}]}"""
            else """{"type":"function","name":"demo","authorization":"$secret"}"""
        val (stable, beta) = copiedAdd(definition)
        val expected = mapper.readTree("""{"add":[{"definition":$definition}]}""")
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain(secret)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(expected)
        }
    }

    @Test
    fun distinctFileSearchIdsDoNotCollapseInSets() {
        fun copied(id: Long) =
            copiedAdd(
                """{"type":"file_search","vector_store_ids":["vs_1"],"filters":{"type":"eq","key":"record_id","value":$id}}"""
            )
        val (first, firstBeta) = copied(9007199254740992L)
        val (second, secondBeta) = copied(9007199254740993L)
        assertThat(hashSetOf(first, second)).hasSize(2)
        assertThat(hashSetOf(firstBeta, secondBeta)).hasSize(2)
        assertThat(
                hashSetOf(
                    first,
                    mapper.readValue(mapper.writeValueAsString(first), ToolUpdate::class.java),
                )
            )
            .hasSize(1)
        assertThat(
                hashSetOf(
                    firstBeta,
                    mapper.readValue(
                        mapper.writeValueAsString(firstBeta),
                        BetaToolUpdate::class.java,
                    ),
                )
            )
            .hasSize(1)
    }

    @ParameterizedTest
    @ValueSource(longs = [0L, 5L])
    fun typedFileSearchEqualsItsReplay(count: Long) {
        val stable =
            ToolDefinition.ofFileSearch(
                FileSearchTool.builder().vectorStoreIds(listOf("vs_1")).maxNumResults(count).build()
            )
        val beta =
            BetaToolDefinition.ofFileSearch(
                BetaFileSearchTool.builder()
                    .vectorStoreIds(listOf("vs_1"))
                    .maxNumResults(count)
                    .build()
            )
        val replayed =
            mapper.readValue(mapper.writeValueAsString(stable), ToolDefinition::class.java)
        val replayedBeta =
            mapper.readValue(mapper.writeValueAsString(beta), BetaToolDefinition::class.java)
        assertThat(replayed).isEqualTo(stable).hasSameHashCodeAs(stable)
        assertThat(replayedBeta).isEqualTo(beta).hasSameHashCodeAs(beta)
    }

    @Test
    fun copiedRemovalKeepsCredentialsOffLogs() {
        val secret = "synthetic-leftover-token"
        val json = """{"remove":[{"type":"function","name":"lookup","authorization":"$secret"}]}"""
        val raw = mapper.readValue(json, JsonValue::class.java).asObject().get()
        val stable =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder().additionalProperties(raw).build()
            )
        val beta =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().additionalProperties(raw).build()
            )
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain(secret)
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["add", "remove"])
    fun copiedOperationErrorsOnlyIdentifyTheFieldAndIndex(operation: String) {
        val credential =
            """{"type":"mcp","server_label":"demo","authorization":"synthetic-token"}"""
        val json =
            if (operation == "add")
                """{"add":[{"reference":{"type":"clock"}},{"definition":{"type":"namespace","name":"test","description":"test","tools":$credential}}]}"""
            else """{"remove":[{"type":"clock"},{"type":"function","name":$credential}]}"""
        val raw = mapper.readValue(json, JsonValue::class.java).asObject().get()
        val stable =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder().additionalProperties(raw).build()
            )
        val beta =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().additionalProperties(raw).build()
            )
        for (validate in listOf(stable::validate, beta::validate)) {
            assertThatThrownBy { validate() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
                .hasMessage("'$operation' contains an invalid element at index 1")
                .hasNoCause()
        }
        for (update in listOf(stable, beta)) {
            assertThat(update.toString()).doesNotContain("synthetic-token")
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        }
    }

    @Test
    fun rewrappedFileSearchKeepsExactNumericEquality() {
        fun definition(value: String) =
            """{"type":"file_search","vector_store_ids":["vs_1"],"filters":{"type":"eq","key":"record_id","value":$value}}"""
        val stable = mapper.readValue(definition("1"), ToolDefinition::class.java)
        val beta = mapper.readValue(definition("1"), BetaToolDefinition::class.java)
        val wrapped = ToolDefinition.ofFileSearch(stable.asFileSearch())
        val wrappedBeta = BetaToolDefinition.ofFileSearch(beta.asFileSearch())
        assertThat(wrapped).isEqualTo(stable).hasSameHashCodeAs(stable)
        assertThat(wrappedBeta).isEqualTo(beta).hasSameHashCodeAs(beta)
        assertThat(stable)
            .isNotEqualTo(mapper.readValue(definition("\"1\""), ToolDefinition::class.java))
        assertThat(beta)
            .isNotEqualTo(mapper.readValue(definition("\"1\""), BetaToolDefinition::class.java))
    }

    @Test
    fun defaultFileSearchVisitorsForwardExactIds() {
        val json =
            """{"type":"file_search","vector_store_ids":["vs_1"],"filters":{"type":"eq","key":"record_id","value":9007199254740993}}"""
        val stable = mapper.readValue(json, ToolDefinition::class.java)
        val beta = mapper.readValue(json, BetaToolDefinition::class.java)
        val original = mapper.readValue(json, JsonValue::class.java)
        val visitor =
            object : ToolDefinition.Visitor<JsonValue?> {
                override fun unknown(json: JsonValue?) = json
            }
        val betaVisitor =
            object : BetaToolDefinition.Visitor<JsonValue?> {
                override fun unknown(json: JsonValue?) = json
            }
        assertThat(stable.accept(visitor)).isEqualTo(original)
        assertThat(beta.accept(betaVisitor)).isEqualTo(original)
        assertThat(JsonValue.from(ToolDefinition.ofFileSearch(stable.asFileSearch())))
            .isEqualTo(original)
        assertThat(JsonValue.from(BetaToolDefinition.ofFileSearch(beta.asFileSearch())))
            .isEqualTo(original)
    }

    @Test
    fun correctedFileSearchLimitsRemainDistinct() {
        fun json(limit: String) =
            """{"type":"file_search","vector_store_ids":["vs_1"],"max_num_results":$limit}"""
        val invalid = mapper.readValue(json("5.0"), ToolDefinition::class.java)
        val valid = mapper.readValue(json("5"), ToolDefinition::class.java)
        val betaInvalid = mapper.readValue(json("5.0"), BetaToolDefinition::class.java)
        val betaValid = mapper.readValue(json("5"), BetaToolDefinition::class.java)
        assertThat(invalid.isValid()).isFalse()
        assertThat(betaInvalid.isValid()).isFalse()
        assertThat(hashSetOf(invalid, valid.validate())).hasSize(2)
        assertThat(hashSetOf(betaInvalid, betaValid.validate())).hasSize(2)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun extractedBetaComparisonKeepsExactIds(list: Boolean) {
        val op = if (list) "in" else "eq"
        val value = if (list) "[9007199254740993]" else "9007199254740993"
        val json = """{"type":"$op","key":"record_id","value":$value}"""
        val original = mapper.readValue(json, JsonValue::class.java)
        val parsed = mapper.readValue(json, BetaFileSearchTool.Filters::class.java).validate()
        val comparison = parsed.asComparisonFilter()
        val rebuilt = BetaFileSearchTool.Filters.ofComparisonFilter(comparison)
        val visitor =
            object : BetaFileSearchTool.Filters.Visitor<JsonValue?> {
                override fun unknown(json: JsonValue?) = json
            }
        assertThat(JsonValue.from(parsed)).isEqualTo(original)
        assertThat(JsonValue.from(rebuilt)).isEqualTo(original)
        assertThat(parsed.accept(visitor)).isEqualTo(original)
        assertThat(rebuilt).isEqualTo(parsed).hasSameHashCodeAs(parsed)
        if (list) {
            val item = comparison.valueOrThrow().asComparisonFilterValueItems().single()
            assertThat(JsonValue.from(item)).isEqualTo(JsonValue.from(9007199254740993L))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [true, false])
    fun javaNullInExtraPropertiesSurvivesDispatchAndReplay(known: Boolean) {
        val extra = java.util.Collections.singletonMap<String, JsonValue>("future", null)
        val stableBuilder = IncrementalToolUpdate.builder().putAllAdditionalProperties(extra)
        val betaBuilder = BetaIncrementalToolUpdate.builder().putAllAdditionalProperties(extra)
        if (known) {
            stableBuilder.remove(emptyList())
            betaBuilder.remove(emptyList())
        }
        val stable = ToolUpdate.ofIncremental(stableBuilder.build())
        val beta = BetaToolUpdate.ofIncrementalTool(betaBuilder.build())
        val stableVisitor = mock<ToolUpdate.Visitor<Unit>>()
        val betaVisitor = mock<BetaToolUpdate.Visitor<Unit>>()
        stable.accept(stableVisitor)
        beta.accept(betaVisitor)
        if (known) {
            verify(stableVisitor).visitIncremental(any())
            verify(betaVisitor).visitIncrementalTool(any())
        } else {
            verify(stableVisitor).unknown(any())
            verify(betaVisitor).unknown(any())
        }
        assertThat(stable.isValid()).isEqualTo(known)
        assertThat(beta.isValid()).isEqualTo(known)
        val expected =
            mapper.readTree(if (known) """{"remove":[],"future":null}""" else """{"future":null}""")
        assertThat(mapper.valueToTree<JsonNode>(stable)).isEqualTo(expected)
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(expected)
    }

    @Test
    fun missingReplacementKeepsUnknownOperationsReplayable() {
        val extra = mapOf("future" to JsonValue.from(true), "replace" to JsonMissing.of())
        val stable =
            ToolUpdate.ofIncremental(
                IncrementalToolUpdate.builder().putAllAdditionalProperties(extra).build()
            )
        val beta =
            BetaToolUpdate.ofIncrementalTool(
                BetaIncrementalToolUpdate.builder().putAllAdditionalProperties(extra).build()
            )
        val stableVisitor = mock<ToolUpdate.Visitor<Unit>>()
        val betaVisitor = mock<BetaToolUpdate.Visitor<Unit>>()
        stable.accept(stableVisitor)
        beta.accept(betaVisitor)
        verify(stableVisitor).unknown(any())
        verify(betaVisitor).unknown(any())
        val expected = mapper.readTree("""{"future":true}""")
        for (update in listOf(stable, beta)) {
            assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(expected)
        }
    }

    @Test
    fun nullBetaFilterElementsFailValidationAndSurviveReplay() {
        val compound =
            BetaFileSearchTool.Filters.CompoundFilter.builder()
                .type(BetaFileSearchTool.Filters.CompoundFilter.Type.AND)
                .filters(nullElement())
                .build()
        val comparison =
            BetaFileSearchTool.Filters.ComparisonFilter.builder()
                .type(BetaFileSearchTool.Filters.ComparisonFilter.Type.IN)
                .key("region")
                .valueOfComparisonFilterValueItems(nullElement())
                .build()
        val tools =
            listOf(
                BetaFileSearchTool.builder()
                    .vectorStoreIds(listOf("vs_1"))
                    .filters(compound)
                    .build(),
                BetaFileSearchTool.builder()
                    .vectorStoreIds(listOf("vs_1"))
                    .filters(comparison)
                    .build(),
            )
        for (tool in tools) {
            val definition = BetaToolDefinition.ofFileSearch(tool)
            assertThat(definition.isValid()).isFalse()
            assertThatThrownBy { definition.validate() }
                .isInstanceOf(OpenAIInvalidDataException::class.java)
            val json = mapper.writeValueAsString(definition)
            assertThat(json).contains("[null]")
            val replay = mapper.readValue(json, BetaToolDefinition::class.java)
            assertThat(replay.isValid()).isFalse()
            assertThat(mapper.valueToTree<JsonNode>(replay)).isEqualTo(mapper.readTree(json))
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun deserializedComparisonValuesCannotChangeReplay(nested: Boolean) {
        val comparison = """{"type":"in","key":"region","value":["us","eu"]}"""
        val filter = if (nested) """{"type":"and","filters":[$comparison]}""" else comparison
        val json =
            """{"replace":[{"definition":{"type":"file_search","vector_store_ids":["vs_1"],"filters":$filter}}]}"""
        val stable = mapper.readValue(json, ToolUpdate::class.java).validate()
        val beta = mapper.readValue(json, BetaToolUpdate::class.java).validate()
        val filters =
            stable
                .asReplace()
                .replaceOrThrow()
                .single()
                .asDefinition()
                .definitionOrThrow()
                .asFileSearch()
                .filtersOrThrow()
        val betaFilters =
            beta
                .asReplaceTool()
                .replaceOrThrow()
                .single()
                .asDefinition()
                .definitionOrThrow()
                .asFileSearch()
                .filtersOrThrow()
        val values =
            (if (nested) filters.asCompoundFilter().filtersOrThrow().single().asComparison()
                else filters.asComparisonFilter())
                .valueOrThrow()
                .asComparisonFilterValueItems()
        val betaValues =
            if (nested)
                betaFilters
                    .asCompoundFilter()
                    .filtersOrThrow()
                    .single()
                    .asComparison()
                    .valueOrThrow()
                    .asComparisonFilterValueItems()
            else betaFilters.asComparisonFilter().valueOrThrow().asComparisonFilterValueItems()
        for (items in listOf(values, betaValues)) {
            assertThatThrownBy { (items as MutableList<*>).removeAt(0) }
                .isInstanceOf(UnsupportedOperationException::class.java)
        }
        for (value in listOf(stable, beta)) {
            assertThat(mapper.valueToTree<JsonNode>(value)).isEqualTo(mapper.readTree(json))
        }
    }

    @Test
    fun unknownReplacementToolSurvivesReplayWithoutBecomingAnIncrementalUpdate() {
        val json = """{"replace":[{"definition":{"type":"future_tool"}}]}"""
        val update = mapper.readValue(json, ToolUpdate::class.java)
        val beta = mapper.readValue(json, BetaToolUpdate::class.java)

        assertThat(update.isIncremental()).isFalse()
        assertThat(beta.isIncrementalTool()).isFalse()
        if (!update.isReplace()) assertThat(update.isValid()).isFalse()
        if (!beta.isReplaceTool()) assertThat(beta.isValid()).isFalse()
        assertThat(mapper.valueToTree<JsonNode>(update)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @Test
    fun unknownToolDefinitionVisitsUnknownAndPreservesThePayload() {
        val json = """{"type":"future_tool","new_option":true}"""
        val definition = mapper.readValue(json, ToolDefinition::class.java)
        val beta = mapper.readValue(json, BetaToolDefinition::class.java)
        val visitor = mock<ToolDefinition.Visitor<Unit>>()
        val betaVisitor = mock<BetaToolDefinition.Visitor<Unit>>()

        definition.accept(visitor)
        beta.accept(betaVisitor)

        verify(visitor).unknown(any())
        verify(betaVisitor).unknown(any())
        assertThat(mapper.valueToTree<JsonNode>(definition)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @Test
    fun unknownReferenceVisitsReferenceAndPreservesTheUnknownTool() {
        val json = """{"reference":{"type":"future_hosted"}}"""
        val entry = mapper.readValue(json, ToolUpdateEntry::class.java)
        val beta = mapper.readValue(json, BetaToolUpdateEntry::class.java)
        val visitor = mock<ToolUpdateEntry.Visitor<Unit>>()
        val betaVisitor = mock<BetaToolUpdateEntry.Visitor<Unit>>()

        entry.accept(visitor)
        beta.accept(betaVisitor)

        verify(visitor).visitReference(any())
        verify(betaVisitor).visitReference(any())

        val referenceVisitor = mock<ToolReference.Visitor<Unit>>()
        val betaReferenceVisitor = mock<BetaToolReference.Visitor<Unit>>()
        entry.asReference().referenceOrThrow().accept(referenceVisitor)
        beta.asReference().referenceOrThrow().accept(betaReferenceVisitor)
        verify(referenceVisitor).unknown(any())
        verify(betaReferenceVisitor).unknown(any())
        assertThat(mapper.valueToTree<JsonNode>(entry)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                "web_search",
                "web_search_2025_08_26",
                "web_search_preview",
                "web_search_preview_2025_03_11",
            ]
    )
    fun searchAliasesRetainTheirToolVariant(type: String) {
        val json = """{"type":"$type"}"""
        val definition = mapper.readValue(json, ToolDefinition::class.java)
        val beta = mapper.readValue(json, BetaToolDefinition::class.java)
        val preview = type.startsWith("web_search_preview")

        assertThat(definition.isWebSearchTool()).isEqualTo(!preview)
        assertThat(beta.isWebSearchTool()).isEqualTo(!preview)
        assertThat(definition.isWebSearchPreviewTool()).isEqualTo(preview)
        assertThat(beta.isWebSearchPreviewTool()).isEqualTo(preview)
        assertThat(mapper.readValue(json, ToolReference::class.java).isHosted()).isTrue()
        assertThat(mapper.readValue(json, BetaToolReference::class.java).isHostedTool()).isTrue()
    }

    @Test
    fun deserializedMcpAllowlistCannotChangeDuringReplay() {
        val json = """{"type":"mcp","server_label":"test","allowed_tools":["lookup"]}"""
        val definition = mapper.readValue(json, ToolDefinition::class.java)
        val beta = mapper.readValue(json, BetaToolDefinition::class.java)

        for (tools in
            listOf(
                definition.asMcp().allowedToolsOrThrow().asMcp(),
                beta.asMcp().allowedToolsOrThrow().asMcp(),
            )) {
            assertThatThrownBy { (tools as MutableList<String>).add("other") }
                .isInstanceOf(UnsupportedOperationException::class.java)
        }
        assertThat(mapper.valueToTree<JsonNode>(definition)).isEqualTo(mapper.readTree(json))
        assertThat(mapper.valueToTree<JsonNode>(beta)).isEqualTo(mapper.readTree(json))
    }

    @Test
    fun compactedToolUpdatesSurviveTypedReplay() {
        val compacted = mapper.readValue("""{"output":$history}""", CompactedResponse::class.java)
        val input =
            compacted.outputOrThrow().map { mapper.convertValue(it, ResponseInputItem::class.java) }
        assertThat(input.map { it.validate().asConfigurationUpdate().toolsOrThrow() })
            .containsExactlyElementsOf(
                compacted.outputOrThrow().map { it.asConfigurationUpdate().toolsOrThrow() }
            )
        val request =
            ResponseCreateParams.builder().model("test-model").inputOfResponse(input).build()
        assertThat(mapper.valueToTree<JsonNode>(request._body()).path("input"))
            .isEqualTo(mapper.readTree(history))
    }

    @Test
    fun betaCompactedToolUpdatesSurviveTypedReplay() {
        val compacted =
            mapper.readValue("""{"output":$history}""", BetaCompactedResponse::class.java)
        val input =
            compacted.outputOrThrow().map {
                mapper.convertValue(it, BetaResponseInputItem::class.java)
            }
        val updates = input.map { it.validate().asConfigurationUpdate().toolsOrThrow() }
        assertThat(updates[0].asIncrementalTool().addOrThrow()).hasSize(1)
        assertThat(updates[1].asReplaceTool().replaceOrThrow()).hasSize(1)
        assertThat(updates[2].asReplaceTool().replaceOrThrow()).isEmpty()
        val request =
            BetaResponseCreateParams.builder()
                .model("test-model")
                .inputOfBetaResponse(input)
                .build()
        assertThat(mapper.valueToTree<JsonNode>(request._body()).path("input"))
            .isEqualTo(mapper.readTree(history))
    }
}
