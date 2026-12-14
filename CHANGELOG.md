# Carry Mechanics (26.3 Fabric) — Changelog

Branch `minecraft/26.3/fabric-0.20.1/production` (Fabric). Derived from the Fabric 26.2 line (v1.0.7) with the Minecraft 26.3 API changes taken from the NeoForge 26.3 line. History independent of the other branches.

## [0.0.0-beta.4] - 2026-12-10

### Fixed

- **Los bloques colocados quedaban de lado.** Al soltar un bloque se copiaba la orientación que tenía al cogerlo en vez de orientarlo según hacia dónde mira el jugador; ahora se coloca de frente, igual que al colocarlo desde el inventario.

## [0.0.0-beta.3] - 2026-11-22

### Fixed

- **Bloques de dos alturas (p. ej. Waystones) imposibles de volver a colocar.** Al colocarlos se comprobaba si la mitad de arriba podía sostenerse antes de colocar la de abajo, así que los bloques cuya mitad superior exige la inferior (waystones, puertas, plantas dobles) se rechazaban siempre y el jugador se quedaba con el bloque en las manos.
- **Bloque de dos alturas duplicado en las manos.** Se dibujaba el objeto del bloque una vez por cada mitad; ahora se dibuja una sola vez.

## [0.0.0-beta.2] - 2026-11-17

### Added

- **Traducciones**: añadidos los 12 idiomas estándar (`es_es`, `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`) para todos los textos del mod. Sin cambios de funcionalidad.

## [0.0.0-beta.1] - 2026-11-12

### Added

- First Fabric build for Minecraft 26.3 (Fabric Loader 0.20.1, Fabric API 0.166.2+26.3, Java 25), with full feature parity: carrying blocks and entities, two-block-tall blocks, configurable block rules (`allowTwoTallBlocks`, `allowLargeBlocks`, `allowedBlocks`, `blockedBlocks`), `/carrymechanics blacklist|whitelist` commands and optional First Person Model compatibility.
- Adapted to the Minecraft 26.3 API: item drops are cancelled through `LivingEntity.drop` and `ServerPlayer.drop` (Player no longer declares it), the first-person hand hook moved to `FirstPersonHandsAndItemsRenderer`, plus `swing`, `getInvulnerableTime()`, `PoseStack.rotate` and key-mapping changes.
