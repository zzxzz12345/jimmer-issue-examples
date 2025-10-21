plugins {
    alias(libs.plugins.kotlin.jvm) apply false
}

group = "jimmer.issues"
version = "1.0-SNAPSHOT"


subprojects {
    repositories {
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

dependencies {
}