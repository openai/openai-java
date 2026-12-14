package com.openai.models.admin.organization.projects.textwatermarking

import com.openai.core.JsonMissing
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

/** Handwritten coverage of the request shapes used to restore project inheritance. */
internal class TextWatermarkingInheritanceContractTest {
    private val mapper = jsonMapper()

    @Test
    fun restoreInheritanceFromFreshRequest() {
        val params =
            TextWatermarkingUpdateParams.builder()
                .projectId("proj_test")
                .source(TextWatermarkingUpdateParams.Source.ORGANIZATION_DEFAULT)
                .build()
        assertThat(mapper.readTree(mapper.writeValueAsString(params._body())))
            .isEqualTo(mapper.readTree("""{"source":"organization_default"}"""))
    }

    @Test
    fun restoreInheritanceFromOverrideClearsEvenAnEmptyList() {
        for (models in listOf(emptyList(), listOf("model-test"))) {
            val original =
                TextWatermarkingUpdateParams.builder()
                    .projectId("proj_test")
                    .source(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
                    .enabledModelIds(models)
                    .build()
            val restored =
                original
                    .toBuilder()
                    .source(TextWatermarkingUpdateParams.Source.ORGANIZATION_DEFAULT)
                    .enabledModelIds(JsonMissing.of())
                    .build()
            assertThat(mapper.readTree(mapper.writeValueAsString(restored._body())))
                .isEqualTo(mapper.readTree("""{"source":"organization_default"}"""))
            assertThat(original.enabledModelIds().get()).isEqualTo(models)
        }
    }

    @Test
    fun listOnlyOverridesPreserveEmptyVersusOmitted() {
        val omitted = TextWatermarkingUpdateParams.builder().projectId("proj_test").build()
        assertThat(mapper.readTree(mapper.writeValueAsString(omitted._body())))
            .isEqualTo(mapper.readTree("{}"))
        for (models in listOf(emptyList(), listOf("model-test"))) {
            val params = omitted.toBuilder().enabledModelIds(models).build()
            val body = mapper.readTree(mapper.writeValueAsString(params._body()))
            assertThat(body.has("source")).isFalse()
            assertThat(body.get("enabled_model_ids"))
                .isEqualTo(mapper.readTree(mapper.writeValueAsString(models)))
        }
    }
}
