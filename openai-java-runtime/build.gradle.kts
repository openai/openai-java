import com.openai.gradle.CoreCompilationDependencies
import groovy.json.JsonOutput

plugins { id("openai.core-distribution") }

val sdkVersion = version.toString()
val sdkVersionLiteral = JsonOutput.toJson(sdkVersion).replace("$", "\\$")
tasks.named<Sync>("selectCanonicalSources") {
    inputs.property("sdkVersion", sdkVersion)
    filesMatching("com/openai/core/Properties.kt") {
        filter { line -> line.replace("null /* SDK_PACKAGE_VERSION */", sdkVersionLiteral) }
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
