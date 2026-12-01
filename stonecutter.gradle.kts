// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

plugins {
    id("dev.kikugie.stonecutter")
}

// Active node — controls the shared src/ state in the IDE and a plain `./gradlew build`.
// Switch with: ./gradlew "Set active project to 1.21.11-fabric"
stonecutter active "1.21.1-fabric" /* [SC] DO NOT EDIT */

// Loader/mapping constants for the //? if guards in the facades.
// `yarn` = Fabric on obfuscated 1.21.x (yarn mappings). 26.x is unobfuscated -> Mojang/Mojmap names.
stonecutter.parameters {
    val loader = current.project.substringAfterLast('-')
    val mcMajor = current.version.substringBefore('.').toInt()
    constants["fabric"] = loader == "fabric"
    constants["yarn"] = loader == "fabric" && mcMajor < 26
}
