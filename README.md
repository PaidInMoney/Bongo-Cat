# Bongo Cat

A client-side Fabric HUD overlay. The cat's paws react to keyboard and mouse input; use the HUD editor to move and scale it.

## Supported versions

Minecraft 1.21, 1.21.1–1.21.11, and 26.1–26.3.

Requires Fabric Loader, Fabric API, and Cloth Config. Mod Menu is optional and adds the settings screen.

Press **K** to open the HUD editor. Open the mod's settings from Mod Menu to adjust strike speed and HUD scale.

## Build

Build a version node with Gradle, for example:

```text
./gradlew :1.21.11-fabric:build
```

Replace `1.21.11-fabric` with another supported node, such as `26.3-fabric`. The jar is written to that node's `build/libs` directory.
