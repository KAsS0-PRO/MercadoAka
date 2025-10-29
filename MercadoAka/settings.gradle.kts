pluginManagement {
    repositories {
        google()        // ← ESSENCIAL!
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()        // ← ESSENCIAL!
        mavenCentral()
    }
}

rootProject.name = "MercadoAka"
include(":app")
