# VibeOpt

Client-side Minecraft optimization menu for **Fabric 1.21.11**.

## Current implementation
- Open the menu with **Right Shift**.
- Dark VibeOpt settings screen.
- Toggle minimal particles, entity shadows and clouds.
- Change vanilla render distance.
- Save settings to `.minecraft/config/vibeopt.properties`.
- Clickable Telegram Channel and GitHub buttons.
- Authors: `vibecoder_`, `smerk3r`, `ItzRealJudeloww`.

## Important
The distant-foliage option is currently a visible experimental placeholder; it does not yet provide a custom LOD foliage renderer. Inventory-stack rendering optimization, entity/block-entity culling and dynamic FPS-based tuning are not implemented in this initial source drop. They should be added as separate tested features rather than represented as working toggles.

Sodium and Vulkan are not bundled by this project.

## Build
Requires JDK 21 and Gradle:
```sh
gradle build
```
The output JAR is placed in `build/libs/`.

Install the JAR with Fabric Loader and Fabric API for Minecraft 1.21.11.
