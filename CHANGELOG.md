# Changelog

## 1.0.0
- First release of the 1.12.2 (Cleanroom) port of Runic Dungeons 1.1.7b by MrComputerGhost. This is a clean reimplementation: the original textures and room layouts are read at runtime from the original jar, which ArchaicLib (1.64.0+) downloads into `archaic_originals/` automatically.
- Dungeon dimension (id -34, configurable) with one room per chunk. Rooms are the library, the cobble room with spawners, the iron-bars room, the obsidian room, the ore room, the guardian room and the wither altar. Each room is built from the original room layouts, with chest loot, random spawner mobs and key droppers. Keyhole doorways, spike traps, the spawn room with the exit portal and the dungeon limits (64 chunks) all work as in 1.7.
- Portals are made with the Magical Staff (or the Magical Chalk, if enabled) on 3x3, 4x4 or 5x5 stone-brick frames with chiseled centres. Breaking the circle gives the staff back.
- All blocks and items are included: Dungeon Guardian mini boss, survival/obsidian/wither/demonic bricks, runic glass with connected textures, chaotic sand, runic steel tools, Rider/Stacker, Trap Nullification Wand, dungeon score commands (/ds, /sds) and the 4 armour enchantments.
- Amulets and belts need Baubles.
- Not ported: achievements (1.12 has no achievements), Thaumcraft loot urns, and the chalk recipes and loot entries for other 1.7 mods.
- Changes from 1.7: in the dungeon, undead get Strength and Speed (1.7 used the wrong potion ids). Wither skeletons replace normal skeletons as their own 1.12 entity.
