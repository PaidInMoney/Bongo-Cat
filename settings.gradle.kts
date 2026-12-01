// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
        mavenCentral()
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9.7"
}

stonecutter {
    create(rootProject) {
        version("1.21.11-fabric", "1.21.11")
        version("1.21.10-fabric", "1.21.10")
        version("1.21.9-fabric", "1.21.9")
        version("1.21.8-fabric", "1.21.8")
        version("1.21.7-fabric", "1.21.7")
        version("1.21.6-fabric", "1.21.6")
        version("1.21.5-fabric", "1.21.5")
        version("1.21.4-fabric", "1.21.4")
        version("1.21.3-fabric", "1.21.3")
        version("1.21.2-fabric", "1.21.2")
        version("1.21.1-fabric", "1.21.1")
        version("1.21-fabric", "1.21")
        version("26.3-fabric", "26.3").buildscript("build.fabric26.gradle")
        version("26.2-fabric", "26.2").buildscript("build.fabric26.gradle")
        version("26.1-fabric", "26.1").buildscript("build.fabric26.gradle")
        vcsVersion = "1.21.11-fabric"
    }
}

rootProject.name = "bongocathud"
