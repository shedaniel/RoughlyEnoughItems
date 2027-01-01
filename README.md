# Drim's Recipes

An experimental Minecraft 26.3 Fabric recipe viewer maintained by itDrim, derived from [Roughly Enough Items (REI)](https://github.com/shedaniel/RoughlyEnoughItems/tree/26.3).

## Project leadership

- **itDrim** — founder, owner and maintainer of the Drim's Recipes fork; project direction and in-game testing.
- **shedaniel and REI contributors** — authors of the original Roughly Enough Items code and assets.
- The fork's modifications have been developed with substantial generative AI assistance, as disclosed below.

## Features

- REI's inventory overlay, search, favorites and configurable recipe screens.
- Client-local recipe loading by default, including brewing recipes.
- Local recipe tags are isolated from server tags. Local numeric recipe IDs are not used for server recipe transfer.
- Dark theme, continuous scrolling, bottom-side search and a hidden item panel until searching by default (all configurable).
- Ukrainian locale covering the English translation keys.

## Installation

Minecraft 26.3, Java 25, Fabric Loader, Fabric API, Architectury API and Cloth Config. Remove the original REI before installing. The mod is intended for use on the client; server installation is not required for locally available recipes.

## Limitations and testing

Server-only plugin recipes or custom datapacks absent from the client cannot be reconstructed without server support. Local displays do not guarantee that a server permits crafting. One player reported successful connection to a previously problematic server, working recipes and no kicks while browsing /ah. Universal compatibility is not established. This is an alpha, not a stable release.

## Build

Run `gradlew.bat :fabric:build` on Java 25 or use GitHub Actions. The installable Fabric jar is under `fabric/build/libs/`. No upstream Modrinth or CurseForge publication targets are configured for Fabric.

## Attribution and disclosures

Original REI code and assets: shedaniel and REI contributors (MIT). Tag isolation adapted from REI PR [#2125](https://github.com/shedaniel/RoughlyEnoughItems/pull/2125) by NineOfGaming, with attribution to JEI/mezz retained in the source. Original license and source notices are preserved.

Generative AI assisted with fork code changes, translations, documentation and testing guidance. This disclosure describes the fork, not the original REI project's development. This project is not affiliated with or endorsed by REI's original author.

No new project icon has been created yet.
