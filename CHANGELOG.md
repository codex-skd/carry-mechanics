# Carry Mechanics (1.20.1 Fabric) — Changelog

Branch `minecraft/1.20.1/fabric-0.16.14/production` (Fabric). Minecraft-side code derived from the Forge 1.20.1 line (0.0.0-beta.6), Fabric architecture derived from the Fabric 1.21.1 line (0.0.0-beta.1). History independent of the other branches.

## [0.0.0-beta.3] - 2026-12-10

### Fixed

- **Los bloques colocados quedaban de lado.** Al soltar un bloque se copiaba la orientación que tenía al cogerlo en vez de orientarlo según hacia dónde mira el jugador; ahora se coloca de frente, igual que al colocarlo desde el inventario.

## [0.0.0-beta.2] - 2026-11-22

### Fixed

- **Bloques de dos alturas (p. ej. Waystones) imposibles de volver a colocar.** Al colocarlos se comprobaba si la mitad de arriba podía sostenerse antes de colocar la de abajo, así que los bloques cuya mitad superior exige la inferior (waystones, puertas, plantas dobles) se rechazaban siempre y el jugador se quedaba con el bloque en las manos.
- **Bloque de dos alturas duplicado en las manos.** Se dibujaba el objeto del bloque una vez por cada mitad; ahora se dibuja una sola vez.

## [0.0.0-beta.1] - 2026-11-12

### Added

- First Fabric build for Minecraft 1.20.1 (Fabric Loader 0.16.14, Fabric API 0.92.6+1.20.1, Loom 1.8, Java 17), with full feature parity: carrying blocks and entities, two-block-tall blocks, configurable block rules (`allowTwoTallBlocks`, `allowLargeBlocks`, `allowedBlocks`, `blockedBlocks`), `/carrymechanics blacklist|whitelist` commands and optional First Person Model compatibility.
