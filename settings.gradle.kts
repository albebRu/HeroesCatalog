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

rootProject.name = "HeroesCatalog"
include(":app")
include(":core")
include(":feature-list")
include(":feature-details")
include(":data")
include(":domain")
include(":database")
include(":network")
