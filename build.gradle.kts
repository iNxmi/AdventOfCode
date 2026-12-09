plugins {
    kotlin("jvm") version "2.4.20"
    kotlin("plugin.serialization") version "2.4.20"
    application
    id("com.gradleup.shadow") version "9.6.1"
}

group = "org.memphis"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    // Kotlin
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")

    // Logging
    implementation("io.github.oshai:kotlin-logging-jvm:7.0.3")
    implementation("ch.qos.logback:logback-classic:1.5.18")

    // Math
    implementation("org.joml:joml:1.10.8")
//    implementation("org.jetbrains.kotlinx:multik-default:0.3.1")
    implementation("space.kscience:kmath-core:0.6.0")

    // dotenv
    implementation("io.github.cdimascio:dotenv-kotlin:6.4.1")

    // JSoup
    implementation("org.jsoup:jsoup:1.17.2")

    // Markdown Generator
    implementation("com.github.Steppschuh:Java-Markdown-Generator:1.3.2")

    // ClassGraph
    implementation("io.github.classgraph:classgraph:4.8.180")

    // HTML Generator
    implementation("org.jetbrains.kotlinx:kotlinx-html-jvm:0.12.0")

    // CLI
    implementation("com.github.ajalt.clikt:clikt-jvm:5.2.1")
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass = "com.memphis.aoc.ApplicationKt"
}

tasks.shadowJar {
    mergeServiceFiles()
    filesMatching(listOf("META-INF/services/**", "META-INF/*.kotlin_module")) {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
}
