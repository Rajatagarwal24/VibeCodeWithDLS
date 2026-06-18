pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "NetworkManagementApp"

include(":app")
include(":designsystem")
include(":components")
include(":feature-home")
include(":feature-venue")
include(":feature-notifications")
include(":navigation")
