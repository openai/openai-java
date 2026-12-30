import com.openai.gradle.compressBinaryJar
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.JavaPlatform
import com.vanniktech.maven.publish.KotlinJvm
import com.vanniktech.maven.publish.MavenPublishBaseExtension
import org.gradle.plugins.signing.SigningExtension

plugins {
    // All publication settings (including the Javadoc task) are configured below. The full
    // plugin also auto-detects Dokka after evaluation and assumes V2, even when configured.
    id("com.vanniktech.maven.publish.base")
}

publishing {
  repositories {
      if (project.hasProperty("publishLocal")) {
          maven {
              name = "LocalFileSystem"
              url = uri("${rootProject.layout.buildDirectory.get()}/local-maven-repo")
          }
      }
  }
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

val isPlatform = plugins.hasPlugin("java-platform")

// Stable JPMS module names for the published JARs. Without one, a JAR on the module path gets a name
// derived from its file name, which changes when the file is renamed, for example by a build tool or
// a repackaging step. The names below match those derived names, which the v5 migration guide and
// the BOM's JPMS fixtures already use. Treat them as public API: changing a name breaks every
// consumer that `requires` it.
//
// Only artifacts that may sit on the module path get a name, and a named artifact may depend only on
// other named artifacts, so nothing on the module path needs the class path. HTTP clients in the
// `com.openai.client.okhttp` package stay on the class path: `openai-java-bedrock` and
// `openai-java-vertex` share that package with `openai-java-client-okhttp`, and the module system
// rejects a package split across modules. Restore these names once each artifact owns its packages.
val automaticModuleNames =
    mapOf(
        "openai-java-runtime" to "openai.java.runtime",
        "openai-java-core" to "openai.java.core",
        "openai-java-http-okhttp" to "openai.java.http.okhttp",
        "openai-java-responses" to "openai.java.responses",
        // "openai-java-client-okhttp" to "openai.java.client.okhttp",
        // "openai-java-bedrock" to "openai.java.bedrock",
        // "openai-java-vertex" to "openai.java.vertex",
        // Ships no classes, but depends on `openai-java-client-okhttp`.
        // "openai-java" to "openai.java",
    )

// Published JARs that deliberately declare no module name (see above).
val unnamedArtifacts =
    setOf("openai-java", "openai-java-client-okhttp", "openai-java-bedrock", "openai-java-vertex")

val automaticModuleName = automaticModuleNames[project.name]

if (!isPlatform) {
    check(automaticModuleName != null || project.name in unnamedArtifacts) {
        "${project.name} is published but neither declares an automatic module name nor is listed " +
            "as deliberately unnamed"
    }
}

if (automaticModuleName != null) {
    pluginManager.withPlugin("java") {
        tasks.named<Jar>("jar") {
            manifest { attributes("Automatic-Module-Name" to automaticModuleName) }
        }
    }

    // A named module must not require anything that has to stay on the class path.
    afterEvaluate {
        listOf("api", "implementation", "compileOnlyApi", "runtimeOnly")
            .mapNotNull { configurations.findByName(it) }
            .flatMap { it.dependencies.withType<ProjectDependency>() }
            .map { it.path.removePrefix(":") }
            .filter { it in unnamedArtifacts }
            .forEach { dependency ->
                throw GradleException(
                    "${project.name} declares module name $automaticModuleName but depends on " +
                        "$dependency, which declares none and must stay on the class path"
                )
            }
    }
}

configure<MavenPublishBaseExtension> {
    if (!project.hasProperty("publishLocal")) {
        signAllPublications()
        configure<SigningExtension> {
            useInMemoryPgpKeys(
                System.getenv("GPG_SIGNING_KEY_ID"),
                System.getenv("GPG_SIGNING_KEY"),
                System.getenv("GPG_SIGNING_PASSWORD"),
            )
        }
        publishToMavenCentral()
    }

    coordinates(project.group.toString(), project.name, project.version.toString())
    if (isPlatform) {
        configure(JavaPlatform())
    } else {
        configure(
            KotlinJvm(
                javadocJar = JavadocJar.Dokka("dokkaJavadoc"),
                sourcesJar = true,
            )
        )
    }

    pom {
        name.set("OpenAI API")
        description.set("The OpenAI REST API. Please see https://platform.openai.com/docs/api-reference\nfor more details.")
        url.set("https://platform.openai.com/docs")

        licenses {
            license {
                name.set("Apache-2.0")
            }
        }

        developers {
            developer {
                name.set("OpenAI")
                email.set("support@openai.com")
            }
        }

        scm {
            connection.set("scm:git:git://github.com/openai/openai-java.git")
            developerConnection.set("scm:git:git://github.com/openai/openai-java.git")
            url.set("https://github.com/openai/openai-java")
        }
    }
}

if (!isPlatform) {
    // Keep the original producer so verification, attestation and signing consume the same bytes.
    tasks.named<Jar>("jar") {
        val binary = archiveFile
        doLast { compressBinaryJar(binary.get().asFile) }
    }

    dependencies {
        add("api", platform(project(":openai-java-bom")))
    }

    // Installed consumers resolve each published project dependency from the same local repository.
    val localPublish = "publishMavenPublicationToLocalFileSystemRepository"
    val publishedDependencies = configurations.named("runtimeElements")
    tasks.matching { it.name == localPublish }.configureEach {
        dependsOn(publishedDependencies.map { elements ->
            elements.allDependencies.withType<ProjectDependency>().map { "${it.path}:$localPublish" }
        })
    }

    val packageRelativeSources = project.name in setOf("openai-java-http-okhttp", "openai-java-responses")
    tasks.named<Jar>("sourcesJar") {
        filesMatching("**/*.kt") {
            // Eclipse looks up split client sources by their package path.
            path = if (packageRelativeSources) path.removePrefix("main/") else "main/$path"
        }
    }
}

tasks.withType<Zip>().configureEach {
    isZip64 = true
}
