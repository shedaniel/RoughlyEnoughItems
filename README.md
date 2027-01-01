# Drim's Recipes

**English** | [Українська](#українська)

[Twitch: itDrim](https://www.twitch.tv/itdrim) · [Builds](https://github.com/skroll420/RoughlyEnoughItems/actions) · [Releases](https://github.com/skroll420/RoughlyEnoughItems/releases)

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

## Experimental hybrid recipe mode

The default Local mode is unchanged. In Settings → Filtering → Advanced → Recipe source, select Hybrid (experimental) and reconnect to the server. Hybrid retains successfully decoded vanilla recipe-book updates and REI server display packets for the current connection, restores them after local reloads, and clears its cache on disconnect. Existing display merging can hide equivalent recipes when enabled and supported by the category. No new recipe-sync packets or channels are introduced. This cannot prevent a Fabric API decoder failure before a packet reaches the mod, or discover server recipes that are never transmitted.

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

## Українська

**Drim's Recipes** — експериментальний форк Roughly Enough Items для Minecraft 26.3 (Fabric), орієнтований на локальний перегляд рецептів у багатокористувацькій грі.

### Можливості

- Знайомий інтерфейс REI: пошук, рецепти, використання предметів та обране.
- Локальне завантаження крафтів і рецептів зіллєваріння за замовчуванням.
- Локальні теги та ідентифікатори рецептів відокремлено від серверних.
- Темна тема, безперервне прокручування, пошук збоку внизу та приховування списку предметів без пошуку за замовчуванням.
- Українська локалізація, окремий перемикач видачі предметів, збережені адміністративні кнопки часу, погоди та режиму гри. Права визначає сервер.

### Експериментальний гібридний режим

Типовий локальний режим не змінено. У налаштуваннях → Фільтрація → Розширені → Джерело рецептів виберіть гібридний режим і перепідключіться. Він додає успішно декодовані рецепти із ванільної книги рецептів та серверних пакетів REI, зберігає їх під час перезавантаження каталогу й очищає кеш після виходу. Однакові рецепти об’єднуються в інтерфейсі, якщо увімкнено об’єднання та категорія його підтримує. Нових мережевих запитів або каналів не додається. Режим не може запобігти помилці декодування Fabric API до отримання пакета модом або відкрити рецепти, які сервер не передає.

### Встановлення

1. Встановіть Minecraft 26.3, Java 25, Fabric Loader, Fabric API, Architectury API та Cloth Config.
2. Вимкніть або видаліть оригінальний REI.
3. Завантажте готовий JAR з розділу Releases (після публікації релізу) або архів успішної збірки з Actions та помістіть JAR у папку `mods`.

### Обмеження

Власні рецепти серверних плагінів і пакети даних, яких немає на клієнті, можуть не відображатися. Локальний рецепт не гарантує можливості крафту на сервері. Під час першого тестування вдалося зайти на раніше проблемний сервер, переглядати рецепти та використовувати /ah без кіків. Універсальна сумісність не підтверджена. Поточна версія — alpha.

### Авторство й ліцензія

- [itDrim](https://www.twitch.tv/itdrim) — засновник, власник і керівник форку, визначення напряму розвитку та тестування в грі.
- [shedaniel та спільнота REI](https://github.com/shedaniel/RoughlyEnoughItems) — автори оригінального коду й ресурсів (MIT).
- Виправлення ізоляції тегів адаптовано з PR #2125 NineOfGaming; зазначення JEI/mezz збережено в коді.

Розробка змін форку, перекладів та документації здійснюється із суттєвою допомогою генеративного ШІ. Оригінальне авторство та ліцензійні повідомлення збережені. Проєкт не є офіційною версією REI та не заявляє про схвалення його автора.
