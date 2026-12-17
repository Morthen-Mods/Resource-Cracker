import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.COMMON
}

val minecraft = providers.gradleProperty("minecraft_version").get()
val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    compileOnly("org.spongepowered:mixin:0.8.7")
    compileOnly("io.github.llamalad7:mixinextras-common:0.3.5")
    annotationProcessor("io.github.llamalad7:mixinextras-common:0.3.5")

    compileOnly("net.morthen.resourceconfigapi:resourceconfigapi-common:$minecraft-$resourceConfigApi")
    compileOnly("net.morthen.resourcelibrary:resourcelibrary-common:$minecraft-$resourceLibrary")
}
