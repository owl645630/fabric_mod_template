# Example Fabric Mod Template

This repository is a reusable Minecraft Fabric mod template. It keeps the project buildable while showing richer examples for common mod features:

- a custom item and tool material
- a custom particle
- a data-driven enchantment
- a client keybind
- a small client-to-server networking payload
- a simple mixin placeholder

The current template identity is `example-mod` with Java package `com.example.examplemod`. Replace those names before publishing your own mod.

## Setup

1. Install Java 21.
2. Clone or copy this repository.
3. Open the project folder in IntelliJ IDEA or another Java IDE.
4. Let Gradle import the project.
5. Run a build:

```sh
./gradlew clean build
```

On Windows, use:

```bat
gradlew.bat clean build
```

## Rename Checklist

Before starting a real mod, replace the template identity everywhere:

- `example-mod` in `src/main/resources/fabric.mod.json`
- `example-mod` in asset and data resource paths
- `example-mod` in JSON identifiers and translation keys
- `Example Fabric Mod` in `fabric.mod.json`
- `com.example.examplemod` in Java packages and Fabric entrypoints
- `ExampleMod` and `ExampleModClient` class names if desired
- `maven_group` in `gradle.properties`
- `rootProject.name` in `settings.gradle`
- `assets/example-mod/icon.png`
- README title and description

After each rename pass, run:

```sh
./gradlew clean build
```

## Build Commands

Build and remap the mod jar:

```sh
./gradlew build
```

Clean generated files and rebuild:

```sh
./gradlew clean build
```

Launch Minecraft from the development environment:

```sh
./gradlew runClient
```

Generate sources jar and normal outputs:

```sh
./gradlew assemble
```

Build outputs are generated under `build/` and should not be committed.

## Minecraft Test Steps

1. Run `./gradlew runClient`.
2. Create or open a test world.
3. Confirm the mod loads without a crash.
4. Open the Combat creative tab and find `Example Sword`.
5. Hover the sword and confirm the example tooltip appears.
6. Hit a mob with the sword and confirm the example particle appears.
7. Enchant the sword with `Example Enchantment` and confirm the data-driven enchantment can be applied.
8. Enchant the sword with `Example Ability`, press `B`, then hit a mob and confirm the charged lightning example fires.
9. Check the latest log for warnings about missing assets, invalid tags, or mixin failures.

## Making A New Mod From This Template

1. Create a new repository from this template or copy the folder.
2. Choose a lowercase mod id using only `a-z`, `0-9`, `_`, or `-`.
3. Choose a Java package you control, such as `com.yourname.yourmod`.
4. Complete the rename checklist.
5. Replace the example item, particle, enchantments, icon, and metadata with your mod's real content.
6. Remove example systems you do not need. If you remove a registration class, also remove its call from `ExampleMod` or `ExampleModClient`.
7. Run `./gradlew clean build`.
8. Run `./gradlew runClient` and test in Minecraft.
9. Commit only source, resources, Gradle files, docs, and wrapper files. Do not commit `build/`, `run/`, `.gradle/`, `.idea/`, `*.iml`, or `.DS_Store`.

## Project Map

- `src/main/java/com/example/examplemod/ExampleMod.java`: main mod initializer
- `src/main/java/com/example/examplemod/ExampleModClient.java`: client initializer
- `src/main/java/com/example/examplemod/ModItems.java`: example item registration
- `src/main/java/com/example/examplemod/ModParticles.java`: example particle type registration
- `src/main/java/com/example/examplemod/ModEnchantments.java`: example server event hooks
- `src/main/java/com/example/examplemod/ModExampleAbility.java`: advanced example ability using enchantment state and networking
- `src/main/resources/assets/example-mod/`: client assets, models, textures, language, and icon
- `src/main/resources/data/example-mod/`: data-driven enchantments and item tags
- `src/main/resources/data/minecraft/`: vanilla tags extended by this example mod
