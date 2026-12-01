plugins {
    java
    application
    id("org.danilopianini.gradle-java-qa") version "1.161.0"
    id("com.gradleup.shadow") version "9.0.0-beta12"
}

repositories {
    mavenCentral()
}

val javaFxVersion = "23.0.1"
val javaFXModules = listOf("base", "controls", "fxml", "graphics")

val currentOs = System.getProperty("os.name").lowercase()
val currentArch = System.getProperty("os.arch").lowercase()
val currentPlatform = when {
    currentOs.contains("win") -> "win"
    currentOs.contains("linux") -> "linux"
    currentOs.contains("mac") && (currentArch.contains("aarch64") || currentArch.contains("arm64")) -> "mac-aarch64"
    currentOs.contains("mac") -> "mac"
    else -> throw GradleException("Unsupported OS: $currentOs ($currentArch)")
}

dependencies {
    // JavaFX nativo per il sistema operativo corrente (mac-aarch64 sul tuo Mac)
    for (module in javaFXModules) {
        implementation("org.openjfx:javafx-$module:$javaFxVersion:$currentPlatform")
    }

    // Deserializzazione carte da JSON
    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")

    // JUnit 5 (Jupiter)
    val jUnitVersion = "5.11.3"
    testImplementation("org.junit.jupiter:junit-jupiter-api:$jUnitVersion")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$jUnitVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

application {
    mainClass.set("it.unibo.munchkin.Main")
}

tasks.withType<Test> {
    useJUnitPlatform()
}