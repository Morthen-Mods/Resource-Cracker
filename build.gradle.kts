plugins {
    id("net.morthen.gradle.multiloader") version "0.3.0"

    id("net.fabricmc.fabric-loom") version "1.19.3" apply false
    id("net.minecraftforge.gradle") version "7.0.40" apply false
    id("net.neoforged.moddev") version "2.0.148" apply false
}

subprojects {
    repositories {
        // Older releases of Resource Library and Resource Config API
        maven("https://raw.githubusercontent.com/Morthen-Mods/resources/main/maven/maven")
    }
}

// Shared settings for every subproject. Mod info and loader versions are read from gradle.properties.
multiloaderSettings {
    // Game directories of all runs live in common/runs
    commonRunDirectory = true

    applyMetadataReplacements(
        listOf("pack.mcmeta", "*.mixins.json", "fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml"),
        mapOf(
            "fabric_api" to fabricApiVersion,
            "fabric_loader" to fabricLoaderVersion,
            "forge" to forgeVersion,
            "neoforge" to neoforgeVersion,
            "resource_config_api" to providers.gradleProperty("resource_config_api"),
            "resource_library" to providers.gradleProperty("resource_library")
        )
    )

    runs {
        register("client") {
            client()
            programArgs("--username", "Dev")
            loadedMods.add(modId)
        }
        register("server") {
            server()
            loadedMods.add(modId)
        }
    }

    // Uploads to CurseForge (curseforge_id) and Modrinth (modrinth_id)
    withModPublish { }
}
