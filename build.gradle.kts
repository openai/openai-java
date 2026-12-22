import com.openai.gradle.CoreCompilationDependencies
import com.openai.gradle.CoreCompilationShards
import com.openai.gradle.GenerateVersionSupportMatrixTask
import com.openai.gradle.VersionSupportPolicy
import com.openai.gradle.VerifyVersionSupportPolicyTask
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.compile.JavaCompile
import org.jetbrains.dokka.gradle.AbstractDokkaLeafTask
import org.jetbrains.kotlin.buildtools.api.ExperimentalBuildToolsApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

buildscript {
    dependencies {
        constraints {
            val dokkaJacksonVersion =
                requireNotNull(classpath("com.fasterxml.jackson.core:jackson-databind:2.23.1"))
                    .versionConstraint
                    .requiredVersion

            // Jackson annotations uses a two-component version starting with 2.20.
            classpath("com.fasterxml.jackson.core:jackson-annotations:2.23")

            listOf(
                    "com.fasterxml.jackson.core:jackson-core",
                    "com.fasterxml.jackson.dataformat:jackson-dataformat-xml",
                    "com.fasterxml.jackson.module:jackson-module-kotlin",
                )
                .forEach { module -> classpath("$module:$dokkaJacksonVersion") }
        }
    }
}

plugins {
    id("org.jetbrains.dokka") version "2.3.1"
}

val dokkaJacksonVersion =
    buildscript.configurations
        .getByName("classpath")
        .dependencyConstraints
        .first {
            it.group == "com.fasterxml.jackson.core" && it.name == "jackson-databind"
        }
        .versionConstraint
        .requiredVersion
val dokkaJsoupVersion = "1.23.2"

repositories {
    mavenCentral()
}

allprojects {
    group = "com.openai"
    version = "5.10.0" // x-release-please-version

    // Dokka 2.1.0 depends on Jackson 2.15.3 and jsoup 1.16.1. Keep its isolated build-tool
    // classpaths on secure versions without changing the SDK's published or compatibility-test
    // dependencies, and keep Jackson internally aligned.
    configurations.matching { it.name.startsWith("dokka") }.configureEach {
        resolutionStrategy.eachDependency {
            if (
                requested.group == "com.fasterxml.jackson" ||
                    requested.group.startsWith("com.fasterxml.jackson.")
            ) {
                useVersion(
                    if (requested.name == "jackson-annotations") "2.23" else dokkaJacksonVersion
                )
                because("Dokka's build-only Jackson classpath must use a secure aligned release")
            } else if (requested.group == "org.jsoup" && requested.name == "jsoup") {
                useVersion(dokkaJsoupVersion)
                because("Dokka's build-only jsoup classpath must use a secure release")
            }
        }
    }
}

subprojects {
    // These are populated with dependencies by `buildSrc` scripts.
    tasks.register("format") {
        group = "Verification"
        description = "Formats all source files."
    }
    tasks.register("lint") {
        group = "Verification"
        description = "Verifies all source files are formatted."
    }
}

apply(from = "gradle/kotlin-format.gradle.kts")

// The root tasks include buildSrc and every SDK module using the same formatter.
subprojects {
    // The SDK and the compatibility detector's temporary projects both emit Kotlin 2.0
    // metadata. The 2.5 plugin can use the SDK runtime's compiler to retain that target.
    pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
        extensions.configure<KotlinJvmProjectExtension> {
            @OptIn(ExperimentalBuildToolsApi::class, ExperimentalKotlinGradlePluginApi::class)
            compilerVersion.set(CoreCompilationDependencies.KOTLIN_RUNTIME_VERSION)
        }
    }

    val modulePath = path
    pluginManager.withPlugin("openai.kotlin") {
        listOf("formatKotlin", "lintKotlin").forEach { taskName ->
            rootProject.tasks.named(taskName) {
                dependsOn("$modulePath:$taskName")
            }
        }
    }
}

subprojects {
    if (!CoreCompilationShards.isShardProject(name) && name != "openai-java-bom") {
        apply(plugin = "org.jetbrains.dokka")
        pluginManager.withPlugin("openai.core-distribution") {
            tasks.withType<AbstractDokkaLeafTask>().configureEach {
                dokkaSourceSets.named("main") {
                    // The distribution selects its owned SDK sources into build/generated.
                    suppressGeneratedFiles.set(false)
                }
            }
        }
    }
}

val versionSupportFile = layout.projectDirectory.file("gradle/version-support.properties")
val versionSupport = VersionSupportPolicy.load(versionSupportFile.asFile)

tasks.register<GenerateVersionSupportMatrixTask>("generateVersionSupportMatrix") {
    group = "verification"
    description = "Generates a CI runtime matrix from the version support policy."

    policyFile.set(versionSupportFile)
    mode.set(providers.gradleProperty("versionSupportMatrix"))
    outputFile.set(layout.buildDirectory.file("version-support-matrix.json"))
}

tasks.register("verifyVersionSupportPolicy") {
    group = "verification"
    description = "Verifies published artifact runtime floors and lifecycle declarations."

    inputs.file(versionSupportFile)
    dependsOn(versionSupport.artifacts.keys.map { ":$it:verifyVersionSupportPolicy" })
}

subprojects {
    val artifactName = name
    val artifactSupport = versionSupport.artifacts[artifactName]

    pluginManager.withPlugin("openai.publish") {
        // Maven platforms have no classes or JVM floor.
        if (plugins.hasPlugin("java-platform")) return@withPlugin
        checkNotNull(artifactSupport) {
            "$artifactName is published but missing from ${versionSupportFile.asFile}"
        }
    }

    if (artifactSupport != null) {
        pluginManager.withPlugin("java") {
            val java = extensions.getByType(JavaPluginExtension::class.java)
            val mainSourceSet = extensions.getByType(SourceSetContainer::class.java).getByName("main")
            val compileJava = tasks.named<JavaCompile>("compileJava")

            val verify =
                tasks.register<VerifyVersionSupportPolicyTask>("verifyVersionSupportPolicy") {
                group = "verification"
                description =
                    "Verifies $artifactName against its declared version support policy."

                this.artifactName.set(artifactName)
                runtimeFloor.set(artifactSupport.runtime)
                lifecycle.set(artifactSupport.lifecycle.propertyValue)
                requiredBuildJdk.set(versionSupport.buildJdk)
                configuredBuildJdk.set(java.toolchain.languageVersion.map { it.asInt() })
                sourceCompatibility.set(java.sourceCompatibility.majorVersion.toInt())
                targetCompatibility.set(java.targetCompatibility.majorVersion.toInt())
                javaRelease.set(compileJava.flatMap { it.options.release })
                classFiles.from(mainSourceSet.output)

                dependsOn(tasks.named("classes"))
            }

            pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                val compileKotlin = tasks.named<KotlinCompile>("compileKotlin")
                verify.configure {
                    kotlinJvmTarget.set(
                        compileKotlin.flatMap { it.compilerOptions.jvmTarget }.map { it.target }
                    )
                    kotlinFreeCompilerArgs.set(
                        compileKotlin.flatMap { it.compilerOptions.freeCompilerArgs }
                    )
                }
            }
        }
    }
}
