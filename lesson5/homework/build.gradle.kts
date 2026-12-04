plugins {
    kotlin("jvm") version "2.4.21"
}

repositories { mavenCentral() }

if (project != rootProject) {
    tasks.register("prepareKotlinBuildScriptModel") {
        dependsOn(":prepareKotlinBuildScriptModel")
    }
}

kotlin {
    jvmToolchain(26)
    sourceSets.main { kotlin.setSrcDirs(listOf("src")) }
    sourceSets.test { kotlin.setSrcDirs(listOf("test")) }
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
