# Drim's Recipes

Drim's Recipes is a Minecraft 26.3 Fabric recipe viewer based on [Roughly Enough Items (REI)](https://github.com/shedaniel/RoughlyEnoughItems). It retains REI's inventory overlay, item list, recipe screens, search, favorites, and configuration system.

## What's different

- Client-local recipe fallback is enabled by default (`ForceLocalRecipesMode.ALWAYS`) so the client can build recipe displays from locally available vanilla and installed-mod data packs even when a multiplayer server does not send the full recipe book.
- Server-provided recipe displays can still be received and deduplicated against local entries.
- Drim's Recipes uses its own Fabric mod id (`drimsrecipes`) and its own configuration folder (`config/drimsrecipes`).

## Limitations

Local fallback can only display recipes available in the client's own data packs and registries. Server-only plugin recipes or custom server datapacks not present on the client cannot be reconstructed without server support or an exported recipe pack. Local display does not guarantee that the server will allow crafting or brewing.

## Build

Use Java 25 and run `gradlew.bat :fabric:build`. The Fabric jar is produced under `fabric/build/libs/`.

## Attribution and license

Drim's Recipes is a modified fork of Roughly Enough Items by shedaniel. The original MIT license and copyright notices are retained in source files and in `LICENSE`. Drim's Recipes changes are maintained in this fork by itDrim.

Original project: https://github.com/shedaniel/RoughlyEnoughItems
