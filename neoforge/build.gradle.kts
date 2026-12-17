import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.NEOFORGE
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

val emi = providers.gradleProperty("emi_version").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    implementation("net.xstopho.resourceconfigapi:resourceconfigapi-neoforge:$resourceConfigApi")
    implementation("net.xstopho.resourcelibrary:resourcelibrary-neoforge:$resourceLibrary")

    // Runtime Mods
    runtimeOnly("maven.modrinth:emi:$emi+neoforge")
}
