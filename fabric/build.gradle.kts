import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

val minecraft = providers.gradleProperty("minecraft_version").get()
val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()
val modMenu = providers.gradleProperty("mod_menu").get()

dependencies {
    implementation("net.morthen.resourceconfigapi:resourceconfigapi-fabric:$minecraft-$resourceConfigApi")
    implementation("net.morthen.resourcelibrary:resourcelibrary-fabric:$minecraft-$resourceLibrary")

    implementation("com.terraformersmc:modmenu:$modMenu")
}
