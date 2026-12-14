# Carry Mechanics (1.21.1) — Changelog

Branch `minecraft/1.21.1/neoforge-21.1.259/production`. History independent of the 26.2 branch.

## [1.0.10] - 2026-12-03

### Fixed

- **Metadatos del mod**: ahora usan `iconFile` en lugar del obsoleto `logoFile`, de modo que NeoForge ya no muestra el aviso de `logoFile` al cargar el mod.

## [1.0.9] - 2026-11-22

### Fixed

- **Bloques de dos alturas (p. ej. Waystones) imposibles de volver a colocar.** Al colocarlos se comprobaba si la mitad de arriba podía sostenerse antes de colocar la de abajo, así que los bloques cuya mitad superior exige la inferior (waystones, puertas, plantas dobles) se rechazaban siempre y el jugador se quedaba con el bloque en las manos.
- **Bloque de dos alturas duplicado en las manos.** Se dibujaba el objeto del bloque una vez por cada mitad; ahora se dibuja una sola vez.

## [1.0.8] - 2026-11-17

### Added

- **Traducciones**: añadidos los 12 idiomas estándar (`es_es`, `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`) para todos los textos del mod. Sin cambios de funcionalidad.

## [1.0.7] - 2026-11-11

### Added

- Configurable block carry rules in `[blocks]`: `allowTwoTallBlocks` (default on), `allowLargeBlocks` (default off), `allowedBlocks` and `blockedBlocks` (block ids or `modid:*`), plus context-aware permission checks for two-tall and large blocks.
- Commands to manage the block lists at runtime (permission level 2): `/carrymechanics blacklist|whitelist add|remove <block>` and `list`, persisted to the config.

## [1.0.6] - 2026-11-11

### Fixed

- **Two-block-tall blocks** (doors, tall plants, modded blocks like the Vending Machine) are now carried with both halves and placed back intact; before, picking one up destroyed it. New `MultiBlockHelper` detects the vertical partner (vanilla half properties and custom ones such as `BOTTOM`), `CarryData` stores the second half (`block2`/`tile2`), placement checks room for both and the renderer draws the halves stacked. A half-like block with no partner is refused instead of broken.

## [1.0.5] - 2026-11-08

### Fixed

- **First Person Model compatibility** (optional, via reflection; no new dependency). With First Person Model active in first person, the carried object is drawn once through the body layer instead of in hand space plus the body layer, and the local player's pose is no longer forced to crouching nor the arms raised (that caused jittering hands and huge black boxes in view). When crouching, an extra offset keeps the camera out of the carried block. Third person, other players, servers and setups without First Person Model are unchanged. Tunable constants `FP_BODY_*` live in `CarryRenderHelper`.

## [1.0.4] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.0.3] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.0.2]

### Changed

- NeoForge bumped 21.1.249 → 21.1.259. New branch `minecraft/1.21.1/neoforge-21.1.259/production`.
  No gameplay changes.
- `LICENSE`: the link to the complete corresponding source now points to the public GitHub repository (`github.com/codex-skd/carry-mechanics`) instead of the private GitLab one.
- Mod metadata `credits` now name Tschipp and PurpliciousCow, the original authors of Carry On.
- Older entries no longer reference internal documentation files that are not part of the published source.

## [1.0.1] - 2026-09-15

### Fixed

- **Server crash when picking up an Ars Nouveau familiar entity** (e.g. Ars Elemental's Siren
  Familiar). `CarryData.getEntity()` reconstructed a detached, orphan copy of the carried entity
  from NBT via `EntityType.create(...)` just so `PickupHandler.potionLevel()` could read its
  bounding box for the weight/slowness calculation. `EntityType.create(...)` runs the entity's
  `readAdditionalSaveData()`, and Ars Nouveau's `FamiliarEntity` calls `setCustomName()` ->
  `syncTag()` there, which assumes the entity is already registered as a familiar tied to its
  owner's capability data — the orphan copy never was, so the capability lookup returned `null`
  and Ars Nouveau threw an `NPE`, crashing the dedicated server. Fix, entirely inside
  `carry_mechanics`: `setEntity()` now caches the entity's width/height from the live entity
  before removing it, so `potionLevel()` never needs to deserialize the entity; `getEntity()`
  also wraps `EntityType.create(...)` in a `try/catch` so any third-party crash during
  deserialization falls back to the existing placeholder-entity recovery path instead of
  propagating. No Ars Nouveau code touched.

## [1.0.0] - 2026-09-09

First stable release for **Minecraft 1.21.1 / NeoForge 21.1.249** (Java 21). Consolidates the
`0.0.0-beta.1` → `0.0.0-beta.3` line with no further code changes. The 1.21.1 build has been
running server-side in the *(Develop) Mystical Realms* modded-server pack.

### Summary of the beta line

- **beta.1** — initial port from the 26.2 fork tree (`com.skd.carrymechanics` identity), all
  26.2-only Minecraft/NeoForge API reverted to 1.21.1 using upstream Carry On 1.21.1 (v2.2.6,
  Tschipp / PurpliciousCow, LGPL-3.0) as the API reference. The fork's own gameplay dynamics
  (crouch-to-pick-up, grab rules, carry conditions, entity stacking, scripting, model overrides,
  movement penalties, inventory locking) are preserved unchanged.
- **beta.2** — fixed a client crash on world load: `AvatarExtractorMixin` `@Inject` targeted
  `PlayerRenderer.render(Player, …)`, but in 1.21.1 that method takes `AbstractClientPlayer`;
  the descriptor and handler parameter were corrected.
- **beta.3** — bundled the Spanish (`es_es`) locale: all 32 keys (creative-tab name, «Cargar»
  keybind, every config-screen label).

### Notes

- No gameplay change relative to `0.0.0-beta.3`. Verified: `./gradlew clean build` is green.
- Same CurseForge project as the 26.2 line (`1608286`); pick the file that matches your Minecraft
  version.

## [0.0.0-beta.3] - 2026-09-08

### Added

- **Spanish (`es_es`) locale**: full translation of all 32 keys (creative-tab name, "Cargar"
  keybind, every config-screen label). Taken from the Mystical Realms Translation & Fixes
  resource-pack QA pass so it ships with the mod. No code change.

## [0.0.0-beta.2] - 2026-09-01

### Fixed

- **Client crash on world load** (`InvalidInjectionException` → hard crash during the resource
  reload of the loading screen). `AvatarExtractorMixin` `@Inject` targeted
  `PlayerRenderer.render(Player, …)`, but in 1.21.1 that method takes `AbstractClientPlayer`
  (`PlayerRenderer extends LivingEntityRenderer<AbstractClientPlayer, …>`). Zero matching targets
  + `defaultRequire: 1` aborted mixin application and crashed the client. Target descriptor and
  handler parameter corrected to `net.minecraft.client.player.AbstractClientPlayer`. This was a
  leftover from reverting the 26.2 `AvatarRenderer#extractRenderState` render-state code to the
  1.21.1 immediate renderer; the descriptor was never compile-validated (no mixin AP refmap).

## [0.0.0-beta.1] - 2026-09-01

### Added

- **Initial port to Minecraft 1.21.1 / NeoForge 21.1.249** (Java 21). Strategy: the 26.2 fork tree
  (43 files, `com.skd.carrymechanics` identity) with all 26.2-only Minecraft/NeoForge API reverted
  to 1.21.1, using upstream Carry On 1.21.1 (v2.2.6, Tschipp / PurpliciousCow, LGPL-3.0) as the
  API reference. The fork's own gameplay dynamics (crouch-to-pick-up, grab rules, carry
  conditions, entity stacking, scripting, model overrides, movement penalties, inventory locking)
  are preserved unchanged.

### Technical

- API reversion (~200 compile errors) delegated to `opencode-go/mimo-v2.5`, operator finish:
  `Identifier` → `ResourceLocation`; the 26.2 **render-state architecture**
  (`renderer.entity.state.*`, `AvatarRenderState`, `PlayerRenderState`) has no 1.21.1 equivalent —
  the carried-object render layer was reworked to the 1.21.1 `RenderLayer<AbstractClientPlayer,
  PlayerModel<AbstractClientPlayer>>` / direct-entity renderer API; `PlayerRenderStateMixin` and
  `CarryMechanicsRenderState` (26.2 render-state carriers) removed.
- `Entity#startRiding(Entity, boolean, boolean)` → `startRiding(Entity, boolean)`;
  `animal.equine.*` → `animal.horse.*`; `MapCodec` → `Codec` for `CarryData`;
  `MobEffects.SLOWNESS` → `MOVEMENT_SLOWDOWN`; `Inventory#getSelectedSlot()/setSelectedSlot()` →
  the `selected` field; `TamableAnimal#getOwnerReference()` → `getOwnerUUID()`;
  `Mob#dropLeash(boolean)` → `dropLeash(boolean, boolean)`; `net.minecraft.util.TriState` →
  `net.neoforged.neoforge.common.util.TriState`; `KeyMapping.Category.MISC` →
  `"key.categories.misc"`; `net.minecraft.client.model.player.PlayerModel` →
  `net.minecraft.client.model.PlayerModel`.
- `carry_mechanics.mixins.json`: `compatibilityLevel` `JAVA_21`; `PlayerRenderStateMixin` dropped.
- Licensing corrected: `mod_license` → `LGPL-3.0-or-later`, `LICENSE` added (attribution to
  Tschipp / PurpliciousCow + full LGPL v3 text). Carry On is LGPL v3; the fork must stay LGPL.
- Build: `net.neoforged.moddev` template retargeted to NeoForge 21.1.249 / Java 21;
  `modLoader`/`loaderVersion` in `neoforge.mods.toml`; mixin/MixinExtras support from moddev.
- Verified: `./gradlew build` OK; `./gradlew runServer` → `Done`, `carry_mechanics` loads, the
  four server-side mixins apply, 0 FATAL. Client render mixins are compile-checked only.
