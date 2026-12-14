# Carry Mechanics

Carry Mechanics lets you pick up, carry, and place blocks (with their block entities) and entities using only your empty hands, for Minecraft 1.21.1 (NeoForge).

> This mod is a fork of [Carry On](https://www.curseforge.com/minecraft/mc-mods/carry-on) by Tschipp and PurpliciousCow, licensed under the GNU LGPL v3. Gameplay dynamics differ from Carry On (crouch-to-pick-up behaviour, grab rules, carry conditions, rendering). Not affiliated with or endorsed by the Carry On authors.

## Status

Stable (1.0.10). Port to Minecraft 1.21.1 / NeoForge 21.1.259 (Java 21) — the 26.2 fork tree with all 26.2-only Minecraft/NeoForge API reverted to 1.21.1, using upstream Carry On 1.21.1 (v2.2.6) as the API reference. The fork's own dynamics are preserved. `./gradlew build` and `./gradlew runServer` verified; this build has been running server-side in a full modded-server pack.

## Requirements

| Component | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.259+ |
| Java | 21+ |
| Dependencies | None (optional: GameStages for script conditions; First Person Model is supported) |

## Installation

1. Install [NeoForge](https://neoforge.net/) for Minecraft 1.21.1.
2. Download the mod jar and place it in your `mods/` folder (client and server).

## Configuration

In `config/carry_mechanics-common.toml`:

### Block rules (`[blocks]` section)

- `allowTwoTallBlocks` (boolean, default `true`) — allow carrying two-block-tall blocks (doors, tall plants, modded machines) whole.
- `allowLargeBlocks` (boolean, default `false`) — allow carrying larger blocks (wider than one block, such as beds, or taller than two). Double chests and fence/wall posts are not treated as large.
- `allowedBlocks` (list) — block ids (`modid:name`) or whole mods (`modid:*`) that are always permitted, even large ones; overrides the datapack blacklist. Other safety checks (unbreakable, locked) still apply.
- `blockedBlocks` (list) — same syntax; these are never carried and win over `allowedBlocks`.

Order: `blockedBlocks` → `allowedBlocks` → datapack tags / whitelist mode → two-tall rule → large rule.

## Commands

- `/carrymechanics debug` — Shows current carry data
- `/carrymechanics clear [player]` — Clears carry data
- `/carrymechanics place [player]` — Places the carried object
- `/carrymechanics blacklist add|remove <block>` — edits `blockedBlocks` (operators, permission level 2)
- `/carrymechanics whitelist add|remove <block>` — edits `allowedBlocks` (operators, permission level 2)
- `/carrymechanics blacklist list` / `whitelist list` — show the entries

`<block>` accepts a block id (`modid:name`) or a whole mod (`modid:*`). Changes apply immediately and are saved to the config.

## Datapack tags

Blacklists/whitelists are block and entity type tags under the `carry_mechanics` namespace (`data/carry_mechanics/tags/block/`, `data/carry_mechanics/tags/entity_type/`): `block_whitelist`, `block_blacklist`, `entity_whitelist`, `entity_blacklist`, `stacking_whitelist`, `stacking_blacklist`, `hostile_pickup_whitelist`.

## License

GNU LGPL v3.0 — see [LICENSE](LICENSE). Fork of Carry On (Tschipp, PurpliciousCow); the original copyright is retained and the full corresponding source is published in this repository, as the LGPL requires.
