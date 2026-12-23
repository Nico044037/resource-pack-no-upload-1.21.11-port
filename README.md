# ResourcePackNoUpload — Minecraft 1.21.11 port

Port of [Robsutar/resource-pack-no-upload](https://github.com/Robsutar/resource-pack-no-upload).

This repository targets Minecraft Java Edition 1.21.11 and Java 21. The Fabric module uses Fabric Loom 1.14 and official Mojang mappings. Bukkit and Velocity modules are retained from upstream.

## Build

Run `gradlew.bat build` on Windows or `./gradlew build` on Linux/macOS with JDK 21.

The original project is licensed under MIT / Apache-2.0. See the included license files.

**Port status:** build configuration and Fabric metadata have been updated. The Fabric mixin and API compatibility still require a full compile/runtime verification against a 1.21.11 server before this should be considered production-ready.