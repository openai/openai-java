import com.openai.gradle.CoreCompilationDependencies
import groovy.json.JsonOutput
import org.apache.tools.ant.filters.ReplaceTokens

plugins { id("openai.core-distribution") }

tasks.named<Sync>("selectCanonicalSources") {
    val sdkVersion = project.version.toString()
    inputs.property("sdkVersion", sdkVersion)
    val versionFilter = mapOf(
        "beginToken" to "null /* ",
        "endToken" to " */",
        "tokens" to mapOf("SDK_PACKAGE_VERSION" to JsonOutput.toJson(sdkVersion).replace("$", "\\$")),
    )
    filesMatching("com/openai/core/Properties.kt") {
        filter(versionFilter, ReplaceTokens::class.java)
    }
}

// Package the metadata traced from the neutral Responses caller in this runtime JAR.
providers.gradleProperty("responsesGraalMetadataDir").orNull?.let { metadata ->
    tasks.named<Jar>("jar") {
        from(metadata) { into("META-INF/native-image/com.openai/openai-java-runtime") }
    }
}

val jacksonVersion = libs.versions.jacksonPublished.get()
dependencies {
    CoreCompilationDependencies.publishedApiDependencies(jacksonVersion).forEach { api(it) }
    CoreCompilationDependencies.publishedImplementationDependencies(jacksonVersion)
        .forEach { implementation(it) }
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.9.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Preserve the canonical generated and handwritten rule paths for both installations.
sourceSets.main {
    resources.srcDir(rootProject.file("openai-java-core/src/main/resources"))
    resources.include("META-INF/proguard/**", "META-INF/com.openai/**")
}
