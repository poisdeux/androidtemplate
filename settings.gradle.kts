pluginManagement {
    includeBuild("build-logic")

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

rootProject.name = "AndroidTemplate"
include(":presentation:app")
include(":presentation:feature:examplefeature")
include(":presentation:utilities")
include(":presentation:resources")
include(":presentation:navigation")
include(":data")
include(":domain")
include(":konsist-tests")
