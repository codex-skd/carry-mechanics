# Carry Mechanics (1.21.1 Forge) — Changelog

Branch `minecraft/1.21.1/forge-52.1.21/production` (MinecraftForge, not NeoForge). Derived from the NeoForge 1.21.1 line (v1.0.7) for Minecraft API and from the Forge 1.20.1 line (0.0.0-beta.6) for the Forge architecture. History independent of the other branches.

## [0.0.0-beta.3] - 2026-11-22

### Fixed

- **Bloques de dos alturas (p. ej. Waystones) imposibles de volver a colocar.** Al colocarlos se comprobaba si la mitad de arriba podía sostenerse antes de colocar la de abajo, así que los bloques cuya mitad superior exige la inferior (waystones, puertas, plantas dobles) se rechazaban siempre y el jugador se quedaba con el bloque en las manos.
- **Bloque de dos alturas duplicado en las manos.** Se dibujaba el objeto del bloque una vez por cada mitad; ahora se dibuja una sola vez.

## [0.0.0-beta.2] - 2026-11-17

### Added

- **Traducciones**: añadidos los 12 idiomas estándar (`es_es`, `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`) para todos los textos del mod. Sin cambios de funcionalidad.

## [0.0.0-beta.1] - 2026-11-12

### Added

- First Forge build for Minecraft 1.21.1 (Forge 52.1.21, Java 21, ForgeGradle 7, Gradle 9.3.1), with full feature parity: carrying blocks and entities, two-block-tall blocks, configurable block rules (`allowTwoTallBlocks`, `allowLargeBlocks`, `allowedBlocks`, `blockedBlocks`), `/carrymechanics blacklist|whitelist` commands and optional First Person Model compatibility.
- Player carry data lives in a Forge capability synced to the carrier and tracking clients; networking uses a Forge `SimpleChannel`.
