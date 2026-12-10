plugins {
    id("java")
    id("com.gradleup.shadow") version "9.4.0"
}

group = "re.imc"
version = "1.0.10"

repositories {
    mavenCentral()

    maven("https://repo.opencollab.dev/main/")

    maven("https://maven.tomalbrc.de")
}

dependencies {
    compileOnly("org.geysermc.geyser:api:2.11.0-SNAPSHOT")

    compileOnly(files("libs/geyserutils-geyser-1.0-SNAPSHOT.jar"))

    implementation("org.spongepowered:configurate-yaml:4.2.0-GeyserMC-SNAPSHOT")
    implementation("com.google.code.gson:gson:2.13.1")
    implementation("de.tomalbrc:blockbench-import-library:1.7.0+1.21.9")
}

tasks.shadowJar {
    archiveFileName.set("${rootProject.name}Extension-${version}.jar")

    relocate("org.spongepowered.configurate", "re.imc.geysermodelengineextension.libs.configurate")
}

tasks.build {
    dependsOn("shadowJar")
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("extension.yml") {
        expand(props)
    }
}
