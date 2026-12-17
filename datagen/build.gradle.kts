import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.DATAGEN
}

val minecraft = providers.gradleProperty("minecraft_version").get()
val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    implementation("net.morthen.resourceconfigapi:resourceconfigapi-neoforge:$minecraft-$resourceConfigApi")
    implementation("net.morthen.resourcelibrary:resourcelibrary-neoforge:$minecraft-$resourceLibrary")
}
