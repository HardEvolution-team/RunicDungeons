package com.electrifiedded.runicdungeons;

import com.electrifiedded.archaiclib.legacy.world.LegacyChestContent;
import com.electrifiedded.archaiclib.legacy.world.LegacyChestGenHooks;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

/** Dungeon chest loot lists ("modid:item:meta:min:max:weight" config entries) and the vanilla chest additions. */
public final class RunicLoot {
    private RunicLoot() {}

    public static LegacyChestContent[] library = new LegacyChestContent[0], main = library, bars = library, obsidian = library;

    public static String[] defaults() {
        return new String[]{
                "minecraft:iron_ingot:0:1:5:10", "minecraft:gold_ingot:0:1:3:5", "minecraft:redstone:0:4:9:5", "minecraft:dye:4:4:9:5",
                "minecraft:diamond:0:1:2:3", "minecraft:coal:0:3:8:10", "minecraft:bread:0:1:3:15", "minecraft:iron_pickaxe:0:1:1:1",
                "minecraft:rail:0:4:8:1", "minecraft:melon_seeds:0:2:4:10", "minecraft:pumpkin_seeds:0:2:4:10", "minecraft:iron_horse_armor:0:1:1:1",
                "minecraft:ender_pearl:0:1:1:10", "minecraft:apple:0:1:3:15", "minecraft:iron_sword:0:1:1:5", "minecraft:iron_chestplate:0:1:1:5",
                "minecraft:iron_helmet:0:1:1:5", "minecraft:iron_leggings:0:1:1:5", "minecraft:iron_boots:0:1:1:5", "minecraft:golden_apple:0:1:1:1",
                "minecraft:book:0:1:3:20", "minecraft:paper:0:2:7:20", "minecraft:obsidian:0:3:7:5", "minecraft:gunpowder:0:1:4:10",
                "minecraft:string:0:1:4:10", "minecraft:name_tag:0:1:1:10"};
    }

    /** Vanilla chest additions (1.7 ChestGenHooks categories, mapped to loot tables by ArchaicLib). */
    public static void init() {
        if (RDConfig.allowVillages) LegacyChestGenHooks.addItem("villageBlacksmith", new ItemStack(RunicItems.magicChalk), 1, 1, 15);
        if (RDConfig.keyDungeonChance > 0) LegacyChestGenHooks.addItem("dungeonChest", new ItemStack(RunicItems.key), 1, 1, RDConfig.keyDungeonChance);
        if (RDConfig.desertChance > 0) LegacyChestGenHooks.addItem("pyramidDesertyChest", new ItemStack(RunicItems.magicChalk), 1, 1, RDConfig.desertChance);
        if (RDConfig.jungleChance > 0) LegacyChestGenHooks.addItem("pyramidJungleChest", new ItemStack(RunicItems.magicChalk), 1, 1, RDConfig.jungleChance);
        if (RDConfig.chalkDungeonChance > 0) LegacyChestGenHooks.addItem("dungeonChest", new ItemStack(RunicItems.magicChalk), 1, 2, RDConfig.chalkDungeonChance);
    }

    /** Parses the config lists once all items exist; unknown entries are skipped with a warning. */
    public static void resolve() {
        library = parse(RDConfig.lootLibrary);
        main = parse(RDConfig.lootMain);
        bars = parse(RDConfig.lootBars);
        obsidian = parse(RDConfig.lootObsidian);
    }

    static LegacyChestContent[] parse(String[] entries) {
        List<LegacyChestContent> out = new ArrayList<>();
        if (entries != null) for (String e : entries) {
            String[] p = e.trim().split(":");
            try {
                if (p.length != 6) throw new IllegalArgumentException("needs 6 parts");
                Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(p[0], p[1]));
                if (item == null) throw new IllegalArgumentException("unknown item");
                int min = Integer.parseInt(p[3]), max = Integer.parseInt(p[4]), weight = Integer.parseInt(p[5]);
                if (weight > 0) out.add(new LegacyChestContent(item, Integer.parseInt(p[2]), Math.max(0, min), Math.max(min, max), weight));
            } catch (RuntimeException ex) {
                RunicDungeons.LOG.warn("Skipping chest loot entry '{}': {}", e, ex.getMessage());
            }
        }
        return out.toArray(new LegacyChestContent[0]);
    }
}
