package com.leocheung.platform.convention

import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction
import org.gradle.kotlin.dsl.register

/**
 * Fails the build if root [platformVersion] is below [compatibility/matrix.toml] minimum.
 * Prints AGP/Kotlin from catalog for CI logs.
 */
class PlatformVersionAuditPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.tasks.register<PlatformVersionAuditTask>("platformVersionAudit") {
            group = "platform"
            description = "Verify platformVersion against compatibility matrix and print toolchain"
            PlatformVersionAuditTask.configurePaths(target, this)
        }
    }
}

abstract class PlatformVersionAuditTask : DefaultTask() {
    @get:InputFile
    abstract val matrixFile: RegularFileProperty

    @get:InputFile
    abstract val catalogFile: RegularFileProperty

    @get:Input
    abstract val platformVersion: Property<String>

    companion object {
        fun configurePaths(target: Project, task: PlatformVersionAuditTask) {
            val platformRoot = target.rootProject.providers.gradleProperty("platform.root.dir").orElse("../..")
            task.matrixFile.set(
                platformRoot.map { root ->
                    target.rootProject.layout.projectDirectory.dir(root).file("compatibility/matrix.toml")
                },
            )
            task.catalogFile.set(
                platformRoot.map { root ->
                    target.rootProject.layout.projectDirectory.dir(root).file("gradle/libs.versions.toml")
                },
            )
            task.platformVersion.set(
                target.rootProject.providers.gradleProperty("platformVersion").orElse("unknown"),
            )
        }
    }

    @TaskAction
    fun audit() {
        val matrix = matrixFile.get().asFile.readText()
        val minMatch = Regex("""minimum_platform\s*=\s*"([^"]+)"""").find(matrix)
        val currentMatch = Regex("""current_platform\s*=\s*"([^"]+)"""").find(matrix)
        val minPlatform = minMatch?.groupValues?.get(1)
        val currentPlatform = currentMatch?.groupValues?.get(1) ?: platformVersion.get()

        logger.lifecycle("Platform audit: declared={}", platformVersion.get())
        logger.lifecycle("Matrix current={} minimum={}", currentPlatform, minPlatform)

        if (minPlatform != null && compareSemver(platformVersion.get(), minPlatform) < 0) {
            throw GradleException(
                "platformVersion ${platformVersion.get()} < minimum_platform $minPlatform. " +
                    "Bump via scripts/bump-platform-version.sh",
            )
        }

        val catalog = catalogFile.get().asFile.readText()
        listOf("agp", "kotlin", "ksp").forEach { key ->
            Regex("""$key\s*=\s*"([^"]+)"""").find(catalog)?.let {
                logger.lifecycle("catalog.{}={}", key, it.groupValues[1])
            }
        }
    }

    private fun compareSemver(a: String, b: String): Int {
        fun parse(v: String) = v.replace("-SNAPSHOT", "").split(".").map { it.toIntOrNull() ?: 0 }
        val pa = parse(a)
        val pb = parse(b)
        val n = maxOf(pa.size, pb.size)
        for (i in 0 until n) {
            val diff = (pa.getOrElse(i) { 0 }) - (pb.getOrElse(i) { 0 })
            if (diff != 0) return diff
        }
        return 0
    }
}
