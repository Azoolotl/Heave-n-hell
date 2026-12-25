# Heave-n-hell — Fabric mod build project

This repository is configured to build a Minecraft Java Edition Fabric mod.

## Target toolchain

- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.20.1
- Fabric API: 0.141.7+1.21.11
- Yarn mappings: 1.21.11+build.1
- Fabric Loom: 1.20.2
- Gradle: 9.9

## Where mod source code goes

- Java source files: `src/main/java/`
- Mod metadata, mixin configs, models, textures, sounds, language files and other resources: `src/main/resources/`

Keep Java package folders intact. For example, a file declaring `package com.example.mymod;` belongs at `src/main/java/com/example/mymod/YourClass.java`.

The starter initializer and `fabric.mod.json` are placeholders. Replace or adapt them to match the actual mod source. If the source archive already contains a complete `src/main/java` and `src/main/resources` structure, preserve that structure when adding it.

## Build

The GitHub Actions workflow runs on pushes to `main`, pull requests, and manual dispatch. It runs `gradle clean build` with Java 21 and uploads the distributable remapped mod JAR as a workflow artifact.

The distributable JAR is created in `build/libs/`. On GitHub, open **Actions**, select the successful **Build Fabric Mod** run, and download its artifact.

For a local build, install JDK 21 and Gradle 9.9, then run:

```bash
gradle clean build
```
