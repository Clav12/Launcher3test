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

rootProject.name = "Launcher3"

fun includeModuleIfExists(name: String, path: String = name) {
    val dir = file(path)
    if (dir.exists() && dir.isDirectory()) {
        include(":$name")
        project(":$name").projectDir = dir
    } else {
        println("WARNING: skipping missing module '$name' at path: $path")
    }
}

includeModuleIfExists("animationlib", "platform_frameworks_libs_systemui/animationlib")
includeModuleIfExists("iconloaderlib", "platform_frameworks_libs_systemui/iconloaderlib")
includeModuleIfExists("msdllib", "platform_frameworks_libs_systemui/msdllib")
includeModuleIfExists("plugincore", "systemUI/plugin_core")
includeModuleIfExists("systemui-statsd", "systemUI/statsd")
includeModuleIfExists("concurrent", "modules/concurrent")
includeModuleIfExists("launcher-testing-shared", "shared")
includeModuleIfExists("dagger")
includeModuleIfExists("flags")
includeModuleIfExists("wmshell")
