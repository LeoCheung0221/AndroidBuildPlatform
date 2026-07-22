plugins {
    `version-catalog`
    `maven-publish`
}

group = providers.gradleProperty("platform.groupId").get()
version = providers.gradleProperty("platformVersion").get()

catalog {
    versionCatalog {
        from(files("../gradle/libs.versions.toml"))
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["versionCatalog"])
            artifactId = providers.gradleProperty("platform.catalog.artifactId").get()
        }
    }
}
