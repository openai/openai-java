import com.openai.gradle.CoreCompilationDependencies
import com.openai.gradle.CoreCompilationShards
import com.openai.gradle.VersionSupportPolicy
import org.jetbrains.kotlin.buildtools.api.ExperimentalBuildToolsApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmDefaultMode
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("openai.java")
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

val versionSupportPolicy =
    VersionSupportPolicy.load(rootProject.file("gradle/version-support.properties"))
val versionPolicyProject = CoreCompilationShards.versionPolicyProjectName(project.name)
val runtimeFloor = versionSupportPolicy.runtimeFloor(versionPolicyProject)
val kotlinJvmTarget = if (runtimeFloor == 8) "1.8" else runtimeFloor.toString()

extensions.configure<KotlinJvmProjectExtension> {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(versionSupportPolicy.buildJdk))
    }

    // Kotlin 2.5 no longer emits Kotlin 2.0 metadata. Keep the SDK compiler aligned with its runtime.
    @OptIn(ExperimentalBuildToolsApi::class, ExperimentalKotlinGradlePluginApi::class)
    compilerVersion.set(CoreCompilationDependencies.KOTLIN_RUNTIME_VERSION)
    coreLibrariesVersion = CoreCompilationDependencies.KOTLIN_RUNTIME_VERSION

    // Preserve pre-upgrade metadata filenames and JVM names of internal declarations.
    target.compilations.configureEach {
        val module = if (name == "main") project.name else "${project.name}_$name"
        tasks.named<KotlinCompile>(compileKotlinTaskName) { compilerOptions.moduleName.set(module) }
    }

    compilerOptions {
        jvmDefault.set(JvmDefaultMode.NO_COMPATIBILITY)
        freeCompilerArgs = listOf(
            "-Xjdk-release=$kotlinJvmTarget",
            // Suppress deprecation warnings because we may still reference and test deprecated members.
            // TODO: Replace with `-Xsuppress-warning=DEPRECATION` once we use Kotlin compiler 2.1.0+.
            "-nowarn",
        )
        jvmTarget.set(JvmTarget.fromTarget(kotlinJvmTarget))
        languageVersion.set(KotlinVersion.KOTLIN_2_0)
        apiVersion.set(KotlinVersion.KOTLIN_2_0)
    }
}

// Kotlin fingerprints friend paths by name, not by class content. Its default includes the
// versioned main JAR, so a release alone invalidates every test compilation. The compiler already
// fingerprints the test compile classpath; use the stable main classes for internal visibility.
// In core this is the canonical aggregate, including its internal compilation shards.
val mainSourceSet = extensions.getByType<SourceSetContainer>().named("main")
tasks.named<KotlinCompile>("compileTestKotlin") {
    friendPaths.setFrom(mainSourceSet.map { it.output.classesDirs })
}

tasks.withType<Test>().configureEach {
    systemProperty("junit.jupiter.execution.parallel.enabled", true)
    // Keep methods in a class sequential: some fixtures change process-wide settings.
    systemProperty("junit.jupiter.execution.parallel.mode.default", "same_thread")
    systemProperty("junit.jupiter.execution.parallel.mode.classes.default", "concurrent")
    systemProperty("junit.jupiter.execution.parallel.config.strategy", "fixed")
    val testThreads = Runtime.getRuntime().availableProcessors().coerceIn(1, 16)
    systemProperty("junit.jupiter.execution.parallel.config.fixed.parallelism", testThreads)
    systemProperty("junit.jupiter.execution.parallel.config.fixed.max-pool-size", testThreads)
    // Blocking tests may saturate the pool without spawning compensating workers.
    systemProperty("junit.jupiter.execution.parallel.config.fixed.saturate", true)

    // `SKIP_MOCK_TESTS` affects which tests run so it must be added as input for proper cache invalidation.
    inputs.property("skipMockTests", System.getenv("SKIP_MOCK_TESTS")).optional(true)
}

apply(from = rootProject.file("gradle/kotlin-format.gradle.kts"))
