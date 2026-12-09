plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "FD2026"
include(":seminar-4")
project(":seminar-4").projectDir = file("lesson4/seminar")

include(":homework-4")
project(":homework-4").projectDir = file("lesson4/homework")

include(":seminar-5")
project(":seminar-5").projectDir = file("lesson5/seminar")

include(":homework-5")
project(":homework-5").projectDir = file("lesson5/homework")
