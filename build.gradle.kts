plugins {
    base
}

tasks.register("platformMatrixAudit") {
    group = "platform"
    description = "Audit sample apps pin the same platformVersion as root"
    doLast {
        exec {
            commandLine("${rootDir}/scripts/matrix-audit.sh")
        }
    }
}

tasks.register("publishPlatformLocal") {
    group = "platform"
    description = "Publish version-catalog + convention plugins + settings to mavenLocal"
    doLast {
        exec { commandLine("./gradlew", ":version-catalog:publishToMavenLocal") }
        exec { commandLine("./gradlew", "-p", "build-logic", ":convention:publishToMavenLocal") }
        exec { commandLine("./gradlew", ":platform-settings:publishToMavenLocal") }
    }
}
