pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}



rootProject.name = "jimmer-issues"

include(":model")
include(":server")
include(":server-distributes")

