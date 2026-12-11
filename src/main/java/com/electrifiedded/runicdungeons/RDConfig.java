package com.electrifiedded.runicdungeons;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

/**
 * The 1.7 config files, same folder (config/RunicDungeons/), categories and keys: RunicDungeons.cfg, ChestGeneration.cfg,
 * Textures.cfg. Options that only made sense for 1.7 mods (Thaumcraft loot, numeric enchantment/biome ids, CoFH bedrock
 * layers) are left out; "baseY" replaces the CoFH flat-bedrock detection.
 */
public final class RDConfig {
    private RDConfig() {}

    public static int dimId = -34;
    public static int baseY = 0;
    public static int jungleChance = 30, desertChance = 30, keyDungeonChance = 0, chalkDungeonChance = 0;
    public static int strongChance = 25, speedChance = 25, witherSkeletonChance = 15;
    public static boolean canWitherSpawn = true, canGuardianSpawn = true;
    public static int dungeonMaxX = 64, dungeonMaxZ = 64;
    public static String[] dungeonMobs = {"Zombie", "Skeleton", "Spider"};
    public static boolean useConnected = true, allowVillages = true, allowChalk = false;
    public static boolean allowTop = false, opsOnly = false, allowFlight = true, useOldChestSystem = false;
    public static boolean allowSpawnKey = true, allowRoomKeys = true;
    public static int witherBossChance = 15;
    public static String[] oreNames = {"minecraft:gold_ore:27", "minecraft:iron_ore:80", "minecraft:coal_ore:45", "minecraft:lapis_ore:30",
            "minecraft:diamond_ore:5", "minecraft:redstone_ore:25", "minecraft:emerald_ore:2", "minecraft:quartz_ore:15"};
    public static int explosionOreChance = 35;
    public static String[] boots = new String[0];

    public static boolean allowDemonicBricks = true, allowSurvivalBricks = true, allowSurvivalLamp = true, allowSurvivalPillar = true,
            allowSurvivalDemonicBricks = true, allowRunicGlass = true, allowObsidianBricks = true, allowObsidianGlass = true,
            allowChaoticSand = true, allowWitherGlass = true, allowWitherBricks = true, allowCompressedObsidian = true;
    public static boolean allowAmuletSpeed, allowAmuletHaste, allowAmuletStrong, allowAmuletJump, allowAmuletRegen, allowAmuletResist,
            allowAmuletFResist, allowAmuletBreath, allowAmuletNVision;
    public static boolean allowBeltArrow = true, allowBeltFly = true, allowBasicBelt = true, allowAdvancedBelt = true, allowRider = true, allowTrapRemover = true;
    public static boolean enablePoisonThorns = true, enableKnockbackThorns = true, enableFireThorns = true, enableMagicResist = true;

    public static String[] lootLibrary, lootMain, lootBars, lootObsidian;

    public static String[] brickIcons = {"runicdungeons:plain_brick", "runicdungeons:mossy_brick", "runicdungeons:cracked_brick",
            "runicdungeons:runeplain_brick", "runicdungeons:runemossy_brick", "runicdungeons:runecracked_brick"};
    public static String[] pillarIcons = {"runicdungeons:pillarTop", "runicdungeons:pillarNoneSide", "runicdungeons:pillarTopSide",
            "runicdungeons:pillarBottomSide", "runicdungeons:pillarNormalSide"};
    public static String keystoneTexture = "runicdungeons:keyhole", lampTexture = "runicdungeons:rune_lamp", spikeTrapTexture = "runicdungeons:spike_trap";
    public static boolean altBricks, altPillars, altLamp, altKeystone, altSurvivalBricks, altSpikeTrap;

    public static void load(File configDir) {
        File dir = new File(configDir, "RunicDungeons");
        main(new Configuration(new File(dir, "RunicDungeons.cfg")));
        chests(new Configuration(new File(dir, "ChestGeneration.cfg")));
        textures(new Configuration(new File(dir, "Textures.cfg")));
    }

    private static void main(Configuration c) {
        c.load();
        dimId = c.get("IDs", "dimId", dimId, "Runic Dimension Id").getInt();
        baseY = c.get("Dungeon", "baseY", baseY, "Height of the dungeon floor (1.7 used the CoFH flat bedrock layer count here)").getInt();
        jungleChance = c.get("Spawning", "jungleChance", jungleChance, "Chance of Magic Chalk spawning in a Jungle Temple").getInt();
        desertChance = c.get("Spawning", "desertChance", desertChance, "Chance of Magic Chalk spawning in a Desert Temple").getInt();
        keyDungeonChance = c.get("Spawning", "keyDungeonChance", keyDungeonChance, "Chance of a Dungeon Key spawning in regular Dungeon Chests").getInt();
        chalkDungeonChance = c.get("Spawning", "chalkDungeonChance", chalkDungeonChance, "Chance of Magical Chalk spawning in regular Dungeon Chests").getInt();
        strongChance = c.get("Spawning", "strongChance", strongChance, "Chance of mobs in Runic Dungeons spawning with Strength").getInt();
        speedChance = c.get("Spawning", "speedChance", speedChance, "Chance of mobs in Runic Dungeons spawning with Speed").getInt();
        canWitherSpawn = c.get("Spawning", "canWitherSpawn", canWitherSpawn, "Whether or not WitherBoss rooms can spawn in Runic Dungeons").getBoolean();
        canGuardianSpawn = c.get("Spawning", "canGuardianSpawn", canGuardianSpawn, "Whether or not Dungeon Guardian rooms can spawn in Runic Dungeons").getBoolean();
        witherSkeletonChance = c.get("Spawning", "witherSkeletonChance", witherSkeletonChance,
                "Chance of Wither Skeletons spawning in the dungeon. Out of 100. Set to -1 to disable.").getInt();
        witherBossChance = c.get("Spawning", "witherBossChance", witherBossChance, "Chance (out of 100) that an iron room becomes a WitherBoss room").getInt();
        dungeonMaxX = c.get("Spawning", "dungeonMaxX", dungeonMaxX, "Max Dungeon Chunk Value (x)\nSet this and dungeonMaxY to -1 for Infinite").getInt();
        dungeonMaxZ = c.get("Spawning", "dungeonMaxY", dungeonMaxZ, "Max Dungeon Chunk Value (y)\nSet this and dungeonMaxX to -1 for Infinite").getInt();
        dungeonMobs = c.get("Spawning", "dungeonMobs", dungeonMobs, "What mobs to allow spawning in the Runic Dungeons (1.7 names or 1.12 ids)").getStringList();
        useConnected = c.get("Misc", "useConnected", useConnected, "Enables Connected Textures").getBoolean();
        allowVillages = c.get("Misc", "allowVillages", allowVillages, "Whether or not Magical Chalk can spawn in Blacksmith Chests").getBoolean();
        allowChalk = c.get("Misc", "allowChalk", allowChalk, "Whether or not Magical Chalk can be used in place of a Magical Staff").getBoolean();
        allowTop = c.get("Dungeon", "allowTop", allowTop, "Whether or not players are allowed to be on top of the Dungeon").getBoolean();
        opsOnly = c.get("Dungeon", "opsOnly", opsOnly, "Set to true to allow only Operators or Admins to create portals.").getBoolean();
        allowFlight = c.get("Dungeon", "allowFlight", allowFlight, "Whether or not to allow flying in the Dungeons.").getBoolean();
        useOldChestSystem = c.get("Dungeon", "useOldChestSystem", useOldChestSystem,
                "Whether or not to use the old Chest Generation system in the Dungeons (vanilla dungeon/mineshaft/stronghold loot)").getBoolean();
        allowSpawnKey = c.get("Dungeon", "allowSpawnKey", allowSpawnKey, "Whether or not to enable the Spawn Key in the Runic Dungeons").getBoolean();
        allowRoomKeys = c.get("Dungeon", "allowRoomKeys", allowRoomKeys, "Whether or not to enable the Room Keys in the Runic Dungeons").getBoolean();
        oreNames = c.get("Dungeon", "oreNames", oreNames, "List of Ores to spawn in Ore Room\nFormat is: modid:blockname:weight").getStringList();
        explosionOreChance = c.get("Dungeon", "explosionOreChance", explosionOreChance, "The chance that an Ore in the Ore Room will explode upon being broken.").getInt();
        boots = c.get("Dungeon", "boots", boots, "List of items that the player can wear on their feet to cancel out the effect of Spike Traps\n"
                + "eg: minecraft:iron_boots\nSimply put 'all' to allow all footwear to cancel out trap damage.").getStringList();

        allowDemonicBricks = c.get("Blocks", "allowDemonicBricks", allowDemonicBricks, "Whether or not to enable Demonic Bricks").getBoolean();
        allowSurvivalBricks = c.get("Blocks", "allowSurvivalBricks", allowSurvivalBricks, "Whether or not to enable Survival Runic Bricks").getBoolean();
        allowSurvivalLamp = c.get("Blocks", "allowSurvivalLamp", allowSurvivalLamp, "Whether or not to enable Survival Runic Lamps").getBoolean();
        allowSurvivalPillar = c.get("Blocks", "allowSurvivalPillar", allowSurvivalPillar, "Whether or not to enable Survival Runic Pillars").getBoolean();
        allowSurvivalDemonicBricks = c.get("Blocks", "allowSurvivalDemonicBricks", allowSurvivalDemonicBricks, "Whether or not to enable Survival Demonic Bricks").getBoolean();
        allowRunicGlass = c.get("Blocks", "allowRunicGlass", allowRunicGlass, "Whether or not to enable Runic Glass").getBoolean();
        allowObsidianBricks = c.get("Blocks", "allowObsidianBricks", allowObsidianBricks, "Whether or not to enable Obsidian-Infused Runic Bricks").getBoolean();
        allowObsidianGlass = c.get("Blocks", "allowObsidianGlass", allowObsidianGlass, "Whether or not to enable Obsidian-Infused Runic Glass").getBoolean();
        allowChaoticSand = c.get("Blocks", "allowChaoticSand", allowChaoticSand, "Whether or not to enable Chaotic Sands").getBoolean();
        allowWitherGlass = c.get("Blocks", "allowWitherGlass", allowWitherGlass, "Whether or not to enable WitherProof Runic Glass").getBoolean();
        allowWitherBricks = c.get("Blocks", "allowWitherBricks", allowWitherBricks, "Whether or not to enable WitherProof Runic Bricks").getBoolean();
        allowCompressedObsidian = c.get("Blocks", "allowCompressedObsidian", allowCompressedObsidian, "Whether or not to enable Compressed Obsidian").getBoolean();

        allowAmuletSpeed = c.get("Items", "allowAmuletSpeed", false, "Whether or not to enable Amulet of the Wind (needs Baubles)").getBoolean();
        allowAmuletHaste = c.get("Items", "allowAmuletHaste", false, "Whether or not to enable Amulet of the Earth (needs Baubles)").getBoolean();
        allowAmuletStrong = c.get("Items", "allowAmuletStrong", false, "Whether or not to enable Amulet of Strength (needs Baubles)").getBoolean();
        allowAmuletJump = c.get("Items", "allowAmuletJump", false, "Whether or not to enable Amulet of Leaping (needs Baubles)").getBoolean();
        allowAmuletRegen = c.get("Items", "allowAmuletRegen", false, "Whether or not to enable Amulet of Healing (needs Baubles)").getBoolean();
        allowAmuletResist = c.get("Items", "allowAmuletResist", false, "Whether or not to enable Ironskin Amulet (needs Baubles)").getBoolean();
        allowAmuletFResist = c.get("Items", "allowAmuletFResist", false, "Whether or not to enable Amulet of the Blaze (needs Baubles)").getBoolean();
        allowAmuletBreath = c.get("Items", "allowAmuletBreath", false, "Whether or not to enable Amulet of the Ocean (needs Baubles)").getBoolean();
        allowAmuletNVision = c.get("Items", "allowAmuletNVision", false, "Whether or not to enable Amulet of the Night (needs Baubles)").getBoolean();
        allowBeltArrow = c.get("Items", "allowBeltArrow", allowBeltArrow, "Whether or not to enable Arrow Belt (needs Baubles)").getBoolean();
        allowBeltFly = c.get("Items", "allowBeltFly", allowBeltFly, "Whether or not to enable Belt of Flight (needs Baubles)").getBoolean();
        allowBasicBelt = c.get("Items", "allowBasicBelt", allowBasicBelt, "Whether or not to enable the Basic Belt Base (needs Baubles)").getBoolean();
        allowAdvancedBelt = c.get("Items", "allowAdvancedBelt", allowAdvancedBelt, "Whether or not to enable the Advanced Belt Base (needs Baubles)").getBoolean();
        allowRider = c.get("Items", "allowRider", allowRider, "Whether or not to enable Rider/Stacker").getBoolean();
        allowTrapRemover = c.get("Items", "allowTrapRemover", allowTrapRemover, "Whether or not to enable the Trap Nullification Wand").getBoolean();

        enablePoisonThorns = c.getBoolean("enablePoisonThorns", "enchantments", true, "Whether or not to enable the Poisonous Barbs enchantment");
        enableKnockbackThorns = c.getBoolean("enableKnockbackThorns", "enchantments", true, "Whether or not to enable the Retaliatory Kick enchantment");
        enableFireThorns = c.getBoolean("enableFireThorns", "enchantments", true, "Whether or not to enable the Flaming Spikes enchantment");
        enableMagicResist = c.getBoolean("enableMagicResist", "enchantments", true, "Whether or not to enable the Magic Resistance enchantment");
        c.save();
    }

    private static void chests(Configuration c) {
        c.load();
        String fmt = "\nFormat is the following:\nmodid:item:metadata:minValue:maxValue:weight";
        String[] def = RunicLoot.defaults();
        lootLibrary = c.get("ChestGeneration", "chestLootLibrary", def, "What items to generate in Runic Library chests." + fmt).getStringList();
        lootMain = c.get("ChestGeneration", "chestLootMain", def, "What items to generate in the 4 Spawners Room chests." + fmt).getStringList();
        lootBars = c.get("ChestGeneration", "chestLootBars", def, "What items to generate in the 2 Spawners with Iron Bars Room." + fmt).getStringList();
        lootObsidian = c.get("ChestGeneration", "chestLootObsidian", def, "What items to generate in the 2 Spawners with Obsidian Room." + fmt).getStringList();
        c.save();
    }

    private static void textures(Configuration c) {
        c.load();
        brickIcons = c.getStringList("dungeonBlockIcons", "Textures", brickIcons, "Icon to be used for Runic Bricks");
        pillarIcons = c.getStringList("pillarBlockIcons", "Textures", pillarIcons, "Pillar top, side, and bottom textures to be used for Runic Dungeon Pillars");
        keystoneTexture = c.getString("keyholeBlockIcon", "Textures", keystoneTexture, "Texture to be used for Runic Keyholes");
        lampTexture = c.getString("lampBlockIcon", "Textures", lampTexture, "Texture to be used for Runic Lamps");
        spikeTrapTexture = c.getString("spikeBlockIcon", "Textures", spikeTrapTexture, "Texture to get used for Spike Traps");
        altBricks = c.get("Textures", "useAltBrickTextures", false, "Whether or not to use alternate 16x brick textures").getBoolean();
        altPillars = c.get("Textures", "useAltPillarTextures", false, "Whether or not to use alternate 16x pillar textures").getBoolean();
        altLamp = c.get("Textures", "useAltLampTexture", false, "Whether or not to use alternate 16x lamp texture").getBoolean();
        altKeystone = c.get("Textures", "useAltKeyholeTexture", false, "Whether or not to use alternate 16x keystone texture").getBoolean();
        altSurvivalBricks = c.get("Textures", "useAltSurvivalBrickTextures", false, "Whether or not to use alternate 16x survival brick textures").getBoolean();
        altSpikeTrap = c.get("Textures", "useAltSpikeTrapTextures", false, "Whether or not to use alternate 16x spike trap textures").getBoolean();
        c.save();
    }

    public static String alt(String tex, boolean alt) {
        return alt ? tex + "_alt" : tex;
    }
}
