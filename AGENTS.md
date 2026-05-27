# Codex Instructions For This Fabric Template

This repository is a reusable Minecraft Fabric mod template for learners and future mod projects.

## Working Style

- Keep the project buildable after each meaningful change.
- Explain Fabric, Java, and Minecraft concepts in plain language.
- Prefer small, readable changes over broad rewrites.
- Do not add libraries unless the user asks or the benefit is clear.
- Do not connect to Notion.

## Template Identity

The default template identity is:

- mod id: `example-mod`
- Java package: `com.example.examplemod`
- main initializer: `ExampleMod`
- client initializer: `ExampleModClient`

When turning this into a real mod, rename the identity consistently across Java packages, `fabric.mod.json`, resource folders, translation keys, data JSON, `gradle.properties`, and `settings.gradle`.

## Example Scope

Keep these systems as examples unless the user asks for a minimal template:

- `ModItems`: custom item and tool material registration
- `ModParticles` and `ExampleParticle`: particle registration and client factory setup
- `ModEnchantments`: server-side combat event example
- `ModExampleAbility`, `ModExampleAbilityClient`, and `ExampleAbilityActivationPayload`: advanced keybind, networking, and enchantment-backed ability example
- `mixin/ExampleMixin`: optional mixin placeholder

Mark new tutorial/example code clearly with short comments. Avoid leaving old feature-specific names in reusable template code.

## Build And Test

Run this after identity, package, resource, or registry changes:

```sh
./gradlew clean build
```

For gameplay checks, run:

```sh
./gradlew runClient
```

In Minecraft, confirm the example sword appears, tooltip renders, particles spawn on hit, example enchantments can be applied, and the `B` key activates the example ability.

## Git Hygiene

Do not commit generated or editor-local files:

- `build/`
- `run/`
- `.gradle/`
- `.idea/`
- `*.iml`
- `.DS_Store`
- compiled classes or generated jars

Before committing, inspect:

```sh
git status -sb
git diff --stat
```

Commit only source, resources, Gradle wrapper/configuration files, and documentation that belong to the requested change.
