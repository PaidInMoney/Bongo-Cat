// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

// Yarn node buildscript (Minecraft 1.21.1 – 1.21.11): fabric-loom 1.17.20, JDK 21 source, yarn mappings.
// Shared code lives in src/; the `//? if yarn` guards in the facade package absorb the mapping/API splits.

plugins {
    id("fabric-loom") version "1.17.20"
}

val modId = property("mod.id") as String
val modVersion = property("mod.version") as String
val modGroup = property("mod.group") as String
val loaderDep = property("deps.fabric_loader") as String
val mcVersion = stonecutter.current.version

version = "$modVersion+$mcVersion"
group = modGroup
base { archivesName.set(modId) }

repositories {
    maven("https://maven.fabricmc.net/")
    maven("https://maven.shedaniel.me/")
    maven("https://maven.terraformersmc.com/releases/")
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVersion")
    mappings("net.fabricmc:yarn:${property("deps.yarn")}:v2")
    modImplementation("net.fabricmc:fabric-loader:$loaderDep")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")

    // Optional integrations — compile-only so the mod never *requires* them at runtime.
    val clothConfig = "me.shedaniel.cloth:cloth-config-fabric:${property("deps.cloth_config")}"
    modCompileOnly(clothConfig)
    modLocalRuntime(clothConfig)
    val modmenu = project.findProperty("deps.modmenu") as String?
    if (modmenu != null) {
        val modMenuDependency = "com.terraformersmc:modmenu:$modmenu"
        modCompileOnly(modMenuDependency)
        modLocalRuntime(modMenuDependency)
    }
}

loom {
    runConfigs.configureEach {
        ideConfigGenerated(true)
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(21)
}

tasks.processResources {
    val props = mapOf(
        "version" to version.toString(),
        "mcDep" to mcVersion,
        "loaderDep" to loaderDep,
        "javaDep" to ">=21",
    )
    inputs.properties(props)
    filesMatching("fabric.mod.json") { expand(props) }
}

tasks.named<Jar>("jar") {
    from(rootProject.file("LICENSE")) { rename { "${it}_$modId" } }
}
