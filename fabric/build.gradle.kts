import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

val emi = providers.gradleProperty("emi_version").get()
val modMenu = providers.gradleProperty("mod_menu_version").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    multiImplementation("net.xstopho.resourceconfigapi:resourceconfigapi-fabric:$resourceConfigApi")
    multiImplementation("net.xstopho.resourcelibrary:resourcelibrary-fabric:$resourceLibrary")

    // Runtime Mods
    multiRuntimeOnly("maven.modrinth:modmenu:$modMenu")
    multiRuntimeOnly("maven.modrinth:emi:$emi+fabric")
}
