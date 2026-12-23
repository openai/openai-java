plugins {
    `kotlin-dsl`
    kotlin("jvm") version "2.5.0"
    id("com.vanniktech.maven.publish") version "0.37.0"
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

// Keep the fixture library independent of Gradle's newer embedded Kotlin runtime.
val compatibilityTestDependencies by configurations.creating {
    isCanBeConsumed = false
}

val sdkKotlinPluginVersion = "2.4.21"

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:$sdkKotlinPluginVersion")
    implementation("com.vanniktech:gradle-maven-publish-plugin:0.37.0")
    // Pngtastic includes a pure Java port of Zopfli for raw DEFLATE streams.
    implementation("com.github.depsypher:pngtastic:1.8")
    implementation("org.apache.commons:commons-compress:1.28.0")

    // Resolve the compiler fixture's standard library before its offline TestKit invocation.
    compatibilityTestDependencies("org.jetbrains.kotlin:kotlin-stdlib:$sdkKotlinPluginVersion")
    compatibilityTestDependencies("org.jetbrains.kotlin:kotlin-build-tools-compat:$sdkKotlinPluginVersion")
    compatibilityTestDependencies("org.jetbrains.kotlin:kotlin-build-tools-impl:$sdkKotlinPluginVersion")
    compatibilityTestDependencies("org.jetbrains.kotlin:kotlin-scripting-compiler-embeddable:$sdkKotlinPluginVersion")
    testImplementation(gradleTestKit())
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.yaml:snakeyaml:2.7")
}

tasks.test {
    useJUnitPlatform()
    inputs.files(compatibilityTestDependencies).withPathSensitivity(PathSensitivity.NONE)
    // TestKit uses an isolated Gradle home. Reuse already-resolved build dependencies read-only
    // so its compiler fixture remains offline on fresh CI runners.
    environment(
        "GRADLE_RO_DEP_CACHE",
        providers.environmentVariable("GRADLE_RO_DEP_CACHE")
            .orElse(gradle.gradleUserHomeDir.resolve("caches").absolutePath).get(),
    )
    testLogging { exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL }
    workingDir(layout.projectDirectory)
    inputs
        .file(layout.projectDirectory.file("../scripts/gradle"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .files(
            layout.projectDirectory.file("../scripts/java-format"),
            layout.projectDirectory.file("../scripts/lint"),
            layout.projectDirectory.file("../scripts/format"),
            layout.projectDirectory.file("../scripts/collect-gradle-build-cache"),
        )
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .files(
            fileTree(layout.projectDirectory.dir("../openai-java-core/src/main/kotlin")) {
                include("**/*.kt")
            }
        )
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../scripts/detect-breaking-changes"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(
            layout.projectDirectory.file(
                "../openai-java-core/src/apiCompatibility/" +
                    "structured-output-public-api.txt"
            )
        )
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../.github/workflows/ci.yml"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../.github/workflows/create-releases.yml"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../.github/scripts/run-graalvm-tests.sh"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../SECURITY.md"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
    inputs
        .file(layout.projectDirectory.file("../docs/architecture/security-model.md"))
        .withPathSensitivity(PathSensitivity.RELATIVE)
}
