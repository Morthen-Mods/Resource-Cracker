import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FORGE

    // Forge reads the mixin configs from the jar manifest and the run arguments
    mixins = listOf(
        "$modId.mixins.json"
    )
}

val minecraft = providers.gradleProperty("minecraft_version").get()
val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    implementation("net.morthen.resourceconfigapi:resourceconfigapi-forge:$minecraft-$resourceConfigApi")
    implementation("net.morthen.resourcelibrary:resourcelibrary-forge:$minecraft-$resourceLibrary")
}
