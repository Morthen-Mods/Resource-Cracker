import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

val resourcelibrary = providers.gradleProperty("resourcelibrary").get()
val resoucreconfigapi = providers.gradleProperty("resourceconfigapi").get()
dependencies {
    implementation("com.terraformersmc:modmenu:20.0.1")
    implementation("net.morthen:resourcelibrary-fabric:${resourcelibrary}")
    implementation("net.morthen:resourceconfigapi-fabric:${resoucreconfigapi}")
}