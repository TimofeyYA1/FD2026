plugins {
    kotlin("jvm") version "2.4.21"
}

repositories { mavenCentral() }

// Compatibility with IDEA versions that request this task on the module.
tasks.register("prepareKotlinBuildScriptModel") {
    dependsOn(":prepareKotlinBuildScriptModel")
}

kotlin {
    jvmToolchain(26)
    sourceSets.main { kotlin.setSrcDirs(listOf("tasks")) }
    sourceSets.test { kotlin.setSrcDirs(listOf("tests")) }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    testLogging { events("passed", "failed") }
}
