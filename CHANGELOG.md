# Changelog


## [Unreleased]

## [1.0.11] - 2026-12-10

### Fixed

- **Los bloques colocados quedaban de lado.** Al soltar un bloque se copiaba la orientación que tenía al cogerlo en vez de orientarlo según hacia dónde mira el jugador; ahora se coloca de frente, igual que al colocarlo desde el inventario.

## [1.0.10] - 2026-12-03

### Fixed

- **La metadata del mod ya no usa `logoFile` en desuso.** Ahora se usa `iconFile`, así que NeoForge deja de imprimir el aviso de `logoFile` al cargar.

## [1.0.9] - 2026-11-22

### Fixed

- **Bloques de dos alturas (p. ej. Waystones) imposibles de volver a colocar.** Al colocarlos se comprobaba si la mitad de arriba podía sostenerse antes de colocar la de abajo, así que los bloques cuya mitad superior exige la inferior (waystones, puertas, plantas dobles) se rechazaban siempre y el jugador se quedaba con el bloque en las manos.
- **Bloque de dos alturas duplicado en las manos.** Se dibujaba el objeto del bloque una vez por cada mitad; ahora se dibuja una sola vez.

## [1.0.8] - 2026-11-17

### Added

- **Traducciones**: añadidos los 12 idiomas estándar (`es_es`, `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`) para todos los textos del mod. Sin cambios de funcionalidad.

### Fixed

- **README: la descripcion del origen del mod era incoherente con su propio `LICENSE`.** Decia
  *"Inspired by the classic Carry On mod, rewritten from scratch"*, mientras que el `LICENSE` declara
  que es una **obra derivada modificada**, que **retiene el copyright original** de Tschipp y
  PurpliciousCow, y que publica la fuente correspondiente completa como exige la LGPL. Afirmar
  "reescrito desde cero" mientras el `LICENSE` dice "derivada" no es una posicion coherente.
  Ahora las tres ramas NeoForge/Fabric dicen lo mismo que el `LICENSE`: fork modificado, no copia
  directa.

## [1.0.7] - 2026-11-11

### Added

- Configurable block carry rules in `[blocks]`: `allowTwoTallBlocks` (default on), `allowLargeBlocks` (default off), `allowedBlocks` and `blockedBlocks` (block ids or `modid:*`), plus context-aware permission checks for two-tall and large blocks.
- Commands to manage the block lists at runtime (permission level 2): `/carrymechanics blacklist|whitelist add|remove <block>` and `list`, persisted to the config.

## [1.0.6] - 2026-11-11

### Fixed

- **Two-block-tall blocks** (doors, tall plants, modded blocks like the Vending Machine) are now carried with both halves and placed back intact; before, picking one up destroyed it. New `MultiBlockHelper` detects the vertical partner (vanilla half properties and custom ones such as `BOTTOM`), `CarryData` stores the second half (`block2`/`tile2`), placement checks room for both and the renderer draws the halves stacked. A half-like block with no partner is refused instead of broken.

## [1.0.5] - 2026-11-09

### Fixed

- **First Person Model compatibility** (optional, via reflection; no new dependency). With First Person Model active in first person, the carried object is drawn once through the body layer instead of in hand space plus the body layer, and the local player's pose is no longer forced to crouching nor the arms raised (that caused jittering hands and huge black boxes in view). When crouching, an extra offset keeps the camera out of the carried block. Third person, other players, servers and setups without First Person Model are unchanged. Tunable constants `FP_BODY_*` live in `CarryRenderHelper` and still need in-game calibration on this version.

## [1.0.4] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.0.3] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [Unreleased]

### Change

- **Licencia**: el mod pasa de `All Rights Reserved` a **LGPL-3.0-or-later**, igual que el resto de ramas: es un fork de Carry On (Tschipp, PurpliciousCow), que tiene licencia LGPL v3. Añadido `LICENSE` (atribución + texto completo de la LGPL v3) y sección de licencia en el README.
- **Créditos**: el campo `credits` de los metadatos del mod nombra ahora a Tschipp y PurpliciousCow, autores originales de Carry On.

## [1.0.2] - 2026-08-12

### Change

- **Nombre de JAR con versión del cargador**: el artefacto ahora se compila como `carry_mechanics-26.1.2-neoforge-26.1.2.78-1.0.2.jar` (se añade la versión de cargador/NeoForge al nombre del archivo). Empaquetado y documentación; sin cambios de funcionalidad.

## [1.0.1] - 2026-08-02

### Refactor
- Interfaz `ICarryOnRenderState` → `CarryMechanicsRenderState` (residuo del fork "Carry On"). Sin cambios funcionales.

## [1.0.0] - 2026-07-31

### Release
- Primera versión estable. Sin cambios funcionales respecto a `0.0.0-beta.47`; solo bump de versión tras dar por estable el set de funcionalidades

## [0.0.0-beta.47] - 2026-07-31

### Fix
- Animales/aldeanos cargados temblaban y giraban en su sitio en vez de quedarse quietos. Causa: `drawEntity()` reseteaba `xRotO`/`yRotO` a 0 cada frame pero extraía el render state con el partial tick real (fluctuante), interpolando cada frame entre el valor reseteado y uno desactualizado. Arreglado usando partial tick fijo `0.0F` en `dispatcher.extractEntity(...)`, igual que hace Carry On

## [0.0.0-beta.46] - 2026-07-31

### Feat
- **Render de animales/aldeanos cargados**: ahora se dibujan en primera y tercera persona, visibles al llevarlos a cuestas (parte trasera hacia el jugador, cabeza mirando hacia donde camina)
- **Bloqueo de mobs hostiles por interfaz `Enemy`**: ademas del chequeo por `MobCategory.MONSTER`, se usa `entity instanceof Enemy` como criterio mas robusto para impedir cargar zombis, esqueletos, creepers y cualquier otro mob que implemente la interfaz marcadora de hostil

### Removed
- **Recogida de jugadores eliminada por completo**: eliminado el config option `pickupPlayers`, la rama de codigo asociada en `PickupHandler` y `PlacementHandler`, y la entrada correspondiente en el README. Los paquetes de red `ClientboundStartRidingOtherPlayerPacket` y `ClientboundStartRidingPacket` se mantienen registrados pero nunca se envian

## [0.0.0-beta.45] - 2026-07-30

### Fix
- Brazos colgando con normalidad mientras se carga un bloque, dando sensación de que flotaba en vez de estar sujeto. Portado el mixin de pose de brazos de Carry On: `HumanoidModel#setupAnim` ahora rota ambos brazos hacia arriba/adentro alrededor del bloque cargado, ajustado según el ancho del bloque y si el jugador está agachado

## [0.0.0-beta.44] - 2026-07-30

### Fix
- El bloque ya no se ancla a una sola mano (seguía pareciendo "sujetar un item con una mano" en vez de cargarlo). Portada la lógica de posicionamiento real del mod de referencia (Carry On): transform fijo relativo al torso del jugador (escalado, delante del cuerpo, ligeramente abajo), estable en cualquier ángulo de cámara en vez de seguir la animación de balanceo del brazo
- En primera persona ya no se dibuja el bloque junto a las manos vanilla: ahora se cancela el render de manos por completo (`RenderHandEvent` de NeoForge) mientras se carga un bloque y se dibuja el bloque en su lugar — mismo enfoque que usa Carry On para dar la sensación de llevarlo con ambos brazos

## [0.0.0-beta.43] - 2026-07-30

### Fix
- Causa raíz real del bloque mal renderizado: se dibujaba como `BlockModelRenderState` crudo vía `BlockDisplayContext.create()`, que en esta versión de MC no lleva ningún transform de "sujeto en mano" (confirmado leyendo fuentes decompiladas). Por eso el posicionamiento anterior (beta.42) dependía de offsets manuales que nunca encajaban con la mano real
- Ahora el bloque cargado se resuelve y dibuja como `ItemStack` del bloque vía `ItemModelResolver`, con `ItemDisplayContext.FIRST_PERSON_RIGHT_HAND` en primera persona y `ItemDisplayContext.THIRD_PERSON_RIGHT_HAND` en tercera — el mismo mecanismo que usa el propio juego para cualquier item sujeto en la mano, sin offsets inventados a ojo

## [0.0.0-beta.42] - 2026-07-30

### Fix
- Primera persona: no se renderizaba el bloque cargado en la vista propia. Añadido hook de render en `ItemInHandRenderer`
- Bloque duplicado/flotando sobre la cabeza y saltando al hombro: había dos rutas de render disparándose a la vez (`AvatarRenderer` extiende `LivingEntityRenderer`), cada una con un offset fijo distinto. Eliminada la ruta duplicada y anclado el bloque restante a la mano del modelo (`PlayerModel.translateToHand`)
- Salto no bloqueado al cargar: cancelado tanto `setJumping(true)` (input cliente) como `jumpFromGround()` (servidor) mientras se está cargando
- Agachado no visible: `state.pose = Pose.CROUCHING` no bastaba porque la animación del modelo humanoide lee `isCrouching`, no `pose`. Ahora se fijan ambos campos

## [0.0.0-beta.41] - 2026-07-28

### Fix
- Crash al iniciar: el mixin `Player.isCrouching()` no existe en esta versión de MC. Reemplazado por override directo de `state.pose = Pose.CROUCHING` en la extracción del render state
- Personaje agachado visualmente al cargar implementado correctamente vía `state.pose` en AvatarRenderer y LivingEntityRenderer

## [0.0.0-beta.40] - 2026-07-28

### Fixed
- Posición del bloque: corregida fórmula Y (negativa) para el RenderLayer del avatar. Ahora usa `-(boundingBoxHeight + 0.2)` para poner el bloque sobre la cabeza
- Orientación: eliminada rotación Y 180° que invertía el frente del bloque
- Otros jugadores: añadida escala 0.5 en LivingEntityRendererMixin para consistencia visual

### Feat
- El personaje ahora se muestra agachado (visualmente) mientras carga un bloque. Implementado vía mixin en `Player.isCrouching()`

## [0.0.0-beta.39] - 2026-07-28

## [0.0.0-beta.38] - 2026-07-27

### Fixed
- Build: excluido `templates/` del JAR final para evitar metadatos inválidos en CurseForge

## [0.0.0-beta.37] - 2026-07-27

### Fixed
- Orientación del bloque: ahora se renderiza con la cara correcta hacia arriba (rotación Y 180°)
- Posición: bloque centrado sobre la cabeza sin separación
- Scale reducido a 0.5 para mejor proporción

## [0.0.0-beta.35] - 2026-07-25

### Fixed
- Posición X cambiada a -0.3 (hombro izquierdo del jugador)
- Scale 0.6 para tamaño natural de objeto cargado
- Ajuste fino de altura Y

## [0.0.0-beta.34] - 2026-07-25

### Fixed
- Posición Y del bloque usando `-(boundingBoxHeight + 0.5)` (eje Y está invertido en el layer)
- Offset lateral para centrar sobre los hombros

## [0.0.0-beta.33] - 2026-07-25

### Test
- Test de posición Y=0 para diagnosis del sistema de coordenadas

## [0.0.0-beta.32] - 2026-07-25

### Fixed
- Posición del bloque: ahora se renderiza sobre la cabeza del jugador (translate Y=2.5, scale 0.5)
- Eliminados todos los logs de debug [MIXIN] y [RENDER] del código de render

## [0.0.0-beta.31] - 2026-07-24

### Debug
- Restaurados CarryingItemRenderLayer + AvatarExtractorMixin + PlayerRenderStateMixin + AvatarRendererMixin con ICarryOnRenderState
- Añadidos logs [MIXIN] y [RENDER] para diagnosticar el pipeline de render

## [0.0.0-beta.30] - 2026-07-23

### Fix
- **CAUSA RAÍZ**: AttachmentType `carry_data` registrado sin `.sync()` — los datos de carry nunca se sincronizaban al cliente. Añadidos `.serialize(CarryData.CODEC)` + `.sync(CarryData.STREAM_CODEC)`. Sin esto, el render en cliente siempre veía `CarryData` vacío.

## [0.0.0-beta.29] - 2026-07-23

### Fix
- Crouching render: reemplazado offset fijo `translate(0.0, 1.0, 0.0)` por `state.boundingBoxHeight` para posicionar el bloque dinámicamente según la pose (standing 1.8, crouching 1.5, swimming 0.6)

## [0.0.0-beta.28] - 2026-07-23

### Fix
- Third person render not showing: `LivingEntityRendererMixin` ahora cachea la entidad via `@Unique` field en `extractRenderState` en vez de filtrar solo `AvatarRenderState`
- Eliminado doble render: removidos `CarryingItemRenderLayer` y `AvatarRendererMixin`
- Eliminado dead code: `ICarryOnRenderState`, `PlayerRenderStateMixin`, `AvatarExtractorMixin`
- Logo: añadido `carry_mechanics.png` + `assets/carry_mechanics/icon.png` + referencia en `neoforge.mods.toml`
- README.md: actualizado badge de versión y secciones Requirements/Installation
- workflow bumpado a v1.2.7

## [0.0.0-beta.27] - 2026-07-18

### Fix
- Crash al iniciar por `LivingEntityRendererMixin`: firma del método corregida (`LivingEntityRenderState` + `CameraRenderState` en vez de `EntityRenderState` + `Object`)
- Eliminada inner class `AvatarExtractorMixin` duplicada dentro de `PlayerRenderStateMixin` que causaba conflicto de mixins
- Eliminados todos los logs `[DEBUG]` de producción en `AvatarExtractorMixin`, `AvatarRendererMixin` y `CarryingItemRenderLayer`
- `CarryingItemRenderLayer`: reemplazado texto debug "CARRYING" por renderizado real de bloques vía `BlockModelRenderState`

## [0.0.0-beta.23] - 2026-07-17

### Fix
- Render del bloque: cambiado de `ItemStackRenderState` a `BlockModelRenderState.submitMultiLayer`

## [0.0.0-beta.22] - 2026-07-17

### Fix
- Render del bloque cargado: implementadas las transformaciones exactas del mod original (rotaciones, escala, altura, agachado, natación)
- Reactivada recogida de entidades

## [0.0.0-beta.21] - 2026-07-17

### Fix
- Crash al iniciar: `AvatarExtractorMixin` usaba `Object` como parámetro, corregido a `Avatar` (tipo base del genérico)

## [0.0.0-beta.20] - 2026-07-17

### Fix
- Crash al iniciar: `AvatarExtractorMixin` usaba tipo incorrecto (`AbstractClientPlayer` en vez del genérico `AvatarlikeEntity`)
- Render: corregido mixin extractor para inyectar datos de carry en el render state

## [0.0.0-beta.19] - 2026-07-17

### Fix
- Render en tercera persona vía `CarryingItemRenderLayer` (RenderLayer)
- Render en primera persona vía mixin en `renderHand` de AvatarRenderer
- Datos de carry inyectados en `AvatarRenderState` via `AvatarExtractorMixin`

## [0.0.0-beta.18] - 2026-07-13

### Fix
- Render del bloque cargado: implementado via `RenderLayer` + `ICarryOnRenderState` (misma técnica que el mod original)
- Eliminado mixin `ItemInHandRendererMixin` (no funcionaba)

## [0.0.0-beta.17] - 2026-07-13

### Fix
- Render del bloque cargado: mixin movido a `renderArmWithItem` (método que maneja la mano vacía en primera persona)
- Desactivada recogida de entidades (mobs, animales, npcs) — solo objetos inanimados

## [0.0.0-beta.16] - 2026-07-13

### Docs
- Actualizado WORKFLOW.md: nueva sección Ramas, nuevo formato de tags `<mc-version>-neoforge-beta.X`
- Creada rama `minecraft/26.1.2/neoforge-26.1.2.78/production` según workflow

## [0.0.0-beta.15] - 2026-07-13

### Fix
- Render del bloque cargado: cambiado a mixin en `ItemInHandRenderer.renderItem()` (método real que pinta items en la mano en primera persona)
- Eliminado `AvatarRendererMixin` (solo renderiza el brazo, no items)

## [0.0.0-beta.14] - 2026-07-13

### Fix
- Slowness refrescado en cada tick del servidor para asegurar que el efecto se mantiene activo
- Render: cambiada posición del bloque en la mano para mejor visibilidad

## [0.0.0-beta.13] - 2026-07-13

### Fix
- Renderizado del bloque cargado: cambiado a `ItemStackRenderState` + `ItemModelResolver` para renderizar el bloque como item en la mano

## [0.0.0-beta.12] - 2026-07-13

### Fix
- Prevención de salto: eliminado mixin ServerPlayerMixin (no funcionaba), reemplazado por cancelación de movimiento vertical en ServerTick

## [0.0.0-beta.11] - 2026-07-13

### Feat
- Renderizado del bloque cargado en primera persona (mano derecha) usando `BlockModelRenderState` + `SubmitNodeCollector`
- Prevención de salto reforzada con cancelación de movimiento vertical en ServerTick

### Fix
- Eliminado mixin `ServerPlayerMixin` (no lograba interceptar el salto correctamente)

## [0.0.0-beta.10] - 2026-07-13

### Fix
- Prevención de salto no funcionaba — mixin movido de `LivingEntity` a `ServerPlayer.jumpFromGround()`

## [0.0.0-beta.9] - 2026-07-13

### Feat
- Slowness mínima nivel 1 siempre aplicada al transportar
- Hook de render en `AvatarRenderer.renderRightHand()` con firma correcta
- Mixin de prevención de salto en `LivingEntity.jumpFromGround()`

## [0.0.0-beta.8] - 2026-07-13

### Fix
- Pickup no funcionaba por latencia — reemplazado paquete custom por `player.isCrouching()` vanilla
- Eliminado `ServerboundCarryKeyPressedPacket` (ya no necesario)
- Eventos de right-click ya no se cancelan si no se realiza acción

## [0.0.0-beta.7] - 2026-07-13

### Fix
- Carry key state tracking — enviar estado de tecla al servidor en cada tick

## [0.0.0-beta.6] - 2026-07-13

### Fix
- Eliminado `LivingJumpEvent` (no existe en esta versión)
- Prevención de salto mediante cancelación de movimiento vertical en tick

## [0.0.0-beta.5] - 2026-07-13

### Fix
- Right-click ya no cancela todas las interacciones (abrir cofres, puertas)
- Prevención de salto mientras se carga
- Slowness siempre aplicada al cargar

## [0.0.0-beta.4] - 2026-07-13

### Fix
- Eliminado `AvatarRendererMixin` (API de render diferente en esta versión)

## [0.0.0-beta.3] - 2026-07-13

### Fix
- Corregida firma de `PlayerMixin.drop()` — `drop(ItemStack, boolean)`
- Eliminado `HumanoidModelMixin` (API `setupAnim` diferente)

## [0.0.0-beta.2] - 2026-07-13

### Fix
- Eliminado `ICarryOnRenderState` del mixin JSON (causaba `InvalidMixinException`)
- Simplificado `AvatarRendererMixin` — acceso directo a `CarryDataManager`

## [0.0.0-beta.1] - 2026-07-13

### Initial Beta Release

- Pick up blocks (with tile entities), entities, and players
- Place carried objects on any surface
- Entity stacking
- Whitelist/blacklist via datapack tags
- 25+ config options
- Scripting system
- Commands
- Networking and multiplayer sync
