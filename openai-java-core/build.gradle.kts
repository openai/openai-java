import com.openai.gradle.ClaimedCoreTestSourceSpec
import com.openai.gradle.CoreDistribution
import com.openai.gradle.DistributionSourceSpec
import com.openai.gradle.CoreCompilationClaimedSourceSpec
import com.openai.gradle.CoreCompilationDependencies
import com.openai.gradle.CoreCompilationShards
import com.openai.gradle.CoreCompilationStagingOutputSpec
import com.openai.gradle.CoreTestCompilationLayout
import com.openai.gradle.VerifyCoreCompilationArtifactTask
import com.openai.gradle.VerifyCoreTestSourceSets
import org.gradle.api.file.DuplicatesStrategy
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.Sync
import org.gradle.jvm.tasks.Jar
import org.gradle.process.CommandLineArgumentProvider
import org.jetbrains.dokka.gradle.AbstractDokkaLeafTask
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

abstract class JavaAgentArgumentProvider : CommandLineArgumentProvider {
    @get:Classpath abstract val classpath: ConfigurableFileCollection

    override fun asArguments(): Iterable<String> =
        listOf("-javaagent:${classpath.singleFile.absolutePath}")
}

plugins {
    id("java")
    id("openai.kotlin")
    id("openai.wiremock-test")
    id("openai.publish")
}

val jacksonCompatibilityVersion = CoreCompilationDependencies.JACKSON_COMPATIBILITY_VERSION
val jacksonPublishedVersion = libs.versions.jacksonPublished.get()
val mockitoVersion = "5.14.2"
val mockitoAgent by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isVisible = false
}

val coreCompilationShardProjects =
    CoreCompilationShards.projectNames.map { project(":$it") }
val clientLayerClassesDirectory = layout.buildDirectory.dir("classes/kotlin/client-layer")
val fullOnlyClassesDirectory = layout.buildDirectory.dir("classes/kotlin/full-only")
val combinedClassesDirectory = layout.buildDirectory.dir("classes/kotlin/main")

kotlin.sourceSets.named("main") {
    kotlin.include(DistributionSourceSpec(CoreDistribution.FULL))
    kotlin.exclude(CoreCompilationClaimedSourceSpec())
}

val compileCoreClientLayer = tasks.named<KotlinCompile>("compileKotlin") {
    destinationDirectory.set(clientLayerClassesDirectory)
    friendPaths.from(
        coreCompilationShardProjects.map {
            it.layout.buildDirectory.dir("classes/kotlin/main")
        }
    )
}

val distributionOutputs = listOf("openai-java-runtime", "openai-java-responses-api").map {
    project(":$it").layout.buildDirectory.dir("classes/kotlin/main")
}
tasks.withType<KotlinCompile>().configureEach { friendPaths.from(distributionOutputs) }

val coreCompilationShardOutputs =
    coreCompilationShardProjects.map {
        it.layout.buildDirectory.dir("classes/kotlin/main")
    }

val assembleFullOnlyClasses = tasks.register<Sync>("assembleFullOnlyClasses") {
    group = "build"
    description = "Assembles the client layer and internal shards into the core class directory."
    dependsOn(compileCoreClientLayer)
    dependsOn(coreCompilationShardProjects.map { "${it.path}:classes" })
    from(compileCoreClientLayer.flatMap { it.destinationDirectory })
    from(coreCompilationShardOutputs)
    into(fullOnlyClassesDirectory)
    duplicatesStrategy = DuplicatesStrategy.FAIL
}

// Existing compatibility detectors inspect this directory directly. Keep the complete full
// classpath here while publishing each class through exactly one artifact.
val assembleCoreClasses = tasks.register<Sync>("assembleCoreClasses") {
    from(assembleFullOnlyClasses)
    dependsOn(":openai-java-runtime:classes", ":openai-java-responses-api:classes")
    from(distributionOutputs)
    into(combinedClassesDirectory)
    duplicatesStrategy = DuplicatesStrategy.FAIL
}

// Keep one canonical classes directory for tests, detectors, downstream projects, and publishing.
// The client layer and shards remain independently cacheable; this task only assembles their
// outputs after compilation.
val mainClassesDirectories =
    sourceSets.main.get().output.classesDirs as ConfigurableFileCollection
mainClassesDirectories.setFrom(fullOnlyClassesDirectory)
mainClassesDirectories.builtBy(assembleCoreClasses)
tasks.named("classes") { dependsOn(assembleCoreClasses) }

// Compile generated tests in balanced groups without changing their files or discovery.
val originalCoreTestSources = kotlin.sourceSets.getByName("test").kotlin.files
val testLayout = CoreTestCompilationLayout(originalCoreTestSources)
val coreTestSourceSetNames = mutableListOf("test")
val coreTestSourceSet = sourceSets.test.get()
val coreTestClassesDirectories = coreTestSourceSet.output.classesDirs as ConfigurableFileCollection
val coreTestCompileClasspath = coreTestSourceSet.compileClasspath
kotlin.sourceSets.named("test") { kotlin.exclude(ClaimedCoreTestSourceSpec(testLayout.moved)) }

fun registerTestCompilation(name: String, files: List<File>) = run {
    val testSources = sourceSets.create(name)
    coreTestSourceSetNames.add(name)
    testSources.compileClasspath = coreTestCompileClasspath
    kotlin.sourceSets.named(name) {
        kotlin.setSrcDirs(listOf(layout.projectDirectory.dir("src/test/kotlin")))
        // Includes must admit directories so Gradle can traverse to the selected files.
        kotlin.include(ClaimedCoreTestSourceSpec(files.toSet(), includeDirectories = true))
    }
    val compileTests = tasks.named<KotlinCompile>(testSources.getCompileTaskName("kotlin")) {
        friendPaths.setFrom(sourceSets.main.map { it.output.classesDirs }, distributionOutputs)
    }
    coreTestClassesDirectories.from(compileTests.flatMap { it.destinationDirectory })
    tasks.named("testClasses") { dependsOn(testSources.classesTaskName) }
    testSources
}

// Compile the singleton server fixture once so every test group shares its process-wide lock.
val serverFixture = registerTestCompilation("sharedFixtureTest", listOf(testLayout.fixture))
testLayout.models.forEachIndexed { index, files -> registerTestCompilation("modelGroup${index}Test", files) }
val serviceSourceSets = testLayout.services.mapIndexed { index, files ->
    registerTestCompilation("serviceGroup${index}Test", files)
}
val fixtureConsumerSourceSets = serviceSourceSets + coreTestSourceSet
fixtureConsumerSourceSets.forEach { testSources ->
    testSources.compileClasspath += serverFixture.output
    tasks.named<KotlinCompile>(testSources.getCompileTaskName("kotlin")) {
        friendPaths.from(serverFixture.output.classesDirs)
    }
}

val verifyCoreTestSourceSets = tasks.register<VerifyCoreTestSourceSets>("verifyCoreTestSourceSets") {
    group = "verification"
    originalSources.set(originalCoreTestSources.map { relativePath(it) })
    fixtureConsumers.set(fixtureConsumerSourceSets.map { it.name })
    fixtureClasses.set(serverFixture.output.classesDirs.files.map { it.absolutePath })
    coreTestSourceSetNames.forEach { name ->
        compileClasspaths.put(name, sourceSets.getByName(name).compileClasspath.files.map { it.absolutePath })
    }
    memberships.set(coreTestSourceSetNames.associateWith { name ->
        kotlin.sourceSets.getByName(name).kotlin.files.map { relativePath(it) }
    })
}
tasks.named("testClasses") { dependsOn(verifyCoreTestSourceSets) }
tasks.withType<Test>().configureEach { dependsOn(verifyCoreTestSourceSets) }

val coreJar = tasks.named<Jar>("jar") {
    // The Kotlin plugin captures compileKotlin's destination before it is relocated above. Publish
    // those client-layer classes through the canonical aggregate instead of the staging directory.
    exclude(CoreCompilationStagingOutputSpec(clientLayerClassesDirectory.get().asFile))
    duplicatesStrategy = DuplicatesStrategy.FAIL
}

sourceSets.main { resources.exclude("META-INF/proguard/**") }

val coreSourcesJar = tasks.named<Jar>("sourcesJar") {
    duplicatesStrategy = DuplicatesStrategy.FAIL
    // Eclipse resolves sources from their package paths, without the Kotlin source-set prefix.
    filesMatching("**/*.kt") {
        path = path.removePrefix("main/")
        if (CoreDistribution.owner(path) != CoreDistribution.FULL) exclude()
    }
}

val verifyCoreCompilationArtifact =
    tasks.register<VerifyCoreCompilationArtifactTask>("verifyCoreCompilationArtifact") {
        group = "verification"
        description = "Verifies that the assembled core classes and sources are published once."
        classesDirectories.from(fullOnlyClassesDirectory, distributionOutputs)
        sourceDirectories.from(layout.projectDirectory.dir("src/main/kotlin"))
        binaryJars.from(coreJar)
        sourcesJars.from(coreSourcesJar)
        listOf("openai-java-runtime", "openai-java-responses-api").forEach { module ->
            val distribution = project(":$module")
            sourceDirectories.from(distribution.layout.projectDirectory.dir("src/main/kotlin"))
            binaryJars.from(distribution.tasks.named("jar"))
            sourcesJars.from(distribution.tasks.named("sourcesJar"))
        }
        publicApiManifest.set(
            layout.projectDirectory.file(
                "src/apiCompatibility/structured-output-public-api.txt"
            )
        )
        dependsOn(coreJar, coreSourcesJar)
    }

tasks.named("check") { dependsOn(verifyCoreCompilationArtifact) }

val fullDocumentationSources = tasks.register<Sync>("selectFullDocumentationSources") {
    from(layout.projectDirectory.dir("src/main/kotlin")) {
        include(DistributionSourceSpec(CoreDistribution.FULL))
    }
    into(layout.buildDirectory.dir("docs/full-sources"))
}
tasks.withType<AbstractDokkaLeafTask>().configureEach {
    dependsOn(fullDocumentationSources)
    dokkaSourceSets.configureEach { sourceRoots.setFrom(fullDocumentationSources) }
}

// Runtime classpath for `testJacksonCompatibility`: the same dependencies as
// `testRuntimeClasspath`, but forced to the older Jackson version that the SDK supports.
val jacksonCompatibilityRuntime by configurations.creating {
    extendsFrom(configurations.testRuntimeClasspath.get())
    isCanBeConsumed = false
    isCanBeResolved = true
    attributes.attribute(
        org.gradle.api.attributes.java.TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE,
        17,
    )
}

// Keep the normal test runtime on the same secure Jackson release that consumers receive. WireMock
// 3 requires newer Jackson APIs, so compatibility testing runs separately below.
configurations.testRuntimeClasspath.configure {
    resolutionStrategy.eachDependency {
        if (
            requested.group == "com.fasterxml.jackson" ||
                requested.group.startsWith("com.fasterxml.jackson.")
        ) {
            useVersion(CoreCompilationDependencies.publishedJacksonModuleVersion(requested.name, jacksonPublishedVersion))
            because("tests must exercise the SDK's secure published Jackson release")
        }
    }
}

// Palantir, Dokka, and the normal test runtime have independently aligned Jackson classpaths.
configurations.matching {
    it.name != configurations.testRuntimeClasspath.get().name &&
        it.name != "palantir" &&
        !it.name.startsWith("dokka")
}.configureEach {
    resolutionStrategy {
        // Compile and test against a lower Jackson version to ensure we're compatible with it. Note that
        // we generally support 2.13.4, but test against 2.14.0 because 2.13.4 has some annoying (but
        // niche) bugs (users should upgrade if they encounter them). We publish with a higher version
        // (see below) to ensure users depend on a secure version by default.
        // Keep compatibility-only constraints separate from upgradeable published dependencies.
        listOf(
                "com.fasterxml.jackson.core:jackson-core",
                "com.fasterxml.jackson.core:jackson-databind",
                "com.fasterxml.jackson.core:jackson-annotations",
                "com.fasterxml.jackson.datatype:jackson-datatype-jdk8",
                "com.fasterxml.jackson.datatype:jackson-datatype-jsr310",
                "com.fasterxml.jackson.module:jackson-module-kotlin",
            )
            .forEach { artifact -> force("$artifact:$jacksonCompatibilityVersion") }
    }
}

dependencies {
    api(project(":openai-java-responses-api"))
    coreCompilationShardProjects.forEach { compileOnly(it) }

    CoreCompilationDependencies.publishedApiDependencies(jacksonPublishedVersion).forEach { api(it) }
    CoreCompilationDependencies.publishedImplementationDependencies(jacksonPublishedVersion).forEach {
        implementation(it)
    }

    compileOnly(CoreCompilationDependencies.SWAGGER_ANNOTATIONS)
    testImplementation(CoreCompilationDependencies.SWAGGER_ANNOTATIONS)
    testImplementation(kotlin("test"))
    // Gradle 9 requires an explicit launcher; JUnit's BOM aligns it with the test engine.
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation(project(":openai-java-client-okhttp"))
    testImplementation(libs.okhttp.mockwebserver)
    testImplementation(platform("com.fasterxml.jackson:jackson-bom:2.21.5"))
    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.9.3")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.9.3")
    testImplementation("org.junit-pioneer:junit-pioneer:1.9.1")
    testImplementation("org.mockito:mockito-core:$mockitoVersion")
    testImplementation("org.mockito:mockito-junit-jupiter:$mockitoVersion")
    testImplementation("org.mockito.kotlin:mockito-kotlin:4.1.0")
    testRuntimeOnly("org.slf4j:slf4j-nop:2.0.17") {
        because("prevent SLF4J provider diagnostics from racing stderr assertions")
    }
    mockitoAgent("org.mockito:mockito-core:$mockitoVersion") { isTransitive = false }
}

// Re-run the core and model tests against the older supported Jackson version. Service and
// WireMock-specific tests exercise HTTP plumbing and the mock server rather than Jackson
// compatibility, and WireMock 3 requires newer Jackson APIs.
val testJacksonCompatibility by tasks.registering(Test::class) {
    // The full compatibility suite needs more heap when reusing one JVM.
    maxHeapSize = "2g"
    group = "verification"
    description = "Runs core and model tests against the older supported Jackson version."
    testClassesDirs = sourceSets.test.get().output.classesDirs
    classpath =
        sourceSets.test.get().output + sourceSets.main.get().output + jacksonCompatibilityRuntime
    shouldRunAfter(tasks.test)
    exclude("**/services/**")
    exclude("**/RetryingHttpClientTest*")
    exclude("**/WireMockHandlebarsCompatibilityTest*")
    exclude("**/VectorStoreHelpersTest*")
    systemProperty("junit.jupiter.execution.parallel.enabled", false)
    systemProperty("expected.jackson.version", jacksonCompatibilityVersion)
}

tasks.withType<Test>().configureEach {
    jvmArgumentProviders.add(
        objects.newInstance<JavaAgentArgumentProvider>().apply {
            classpath.from(mockitoAgent)
        }
    )
}

tasks.test {
    // Model and serialization tests benefit from fewer young-generation collections.
    maxHeapSize = "2g"
    systemProperty("expected.jackson.version", jacksonPublishedVersion)
    systemProperty(
        "expected.jackson.annotations.version",
        CoreCompilationDependencies.publishedJacksonModuleVersion("jackson-annotations", jacksonPublishedVersion),
    )
}

tasks.check { dependsOn(testJacksonCompatibility) }

if (project.hasProperty("graalvmAgent")) {
    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
            vendor.set(JvmVendorSpec.GRAAL_VM)
        }
    }

    tasks.test {
        // GraalVM's caller-based Byte Buddy names can contain <clinit>, preventing Mockito's
        // module-aware accessor from initializing. Keep unique, reproducible names for tracing.
        systemProperty("net.bytebuddy.naming", "0")
        // One Gradle fork still runs concurrent JUnit methods. Trace them serially so agent
        // overhead does not starve asynchronous fixtures with bounded waits.
        systemProperty("junit.jupiter.execution.parallel.enabled", false)
        maxParallelForks = 1
        forkEvery = 0
        jvmArgs(
            "-agentlib:native-image-agent=config-output-dir=src/main/resources/META-INF/native-image"
        )
    }
}
