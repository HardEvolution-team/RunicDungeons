package com.electrifiedded.runicdungeons;

import com.electrifiedded.archaiclib.legacy.registry.LegacyRecipes;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraftforge.common.crafting.IngredientNBT;

/** Crafting recipes (1.7 RecipeUtils). Mod-specific chalk variants (Witchery, EE3, Ars Magica) were dropped. */
public final class RunicRecipes {
    private RunicRecipes() {}

    public static void register() {
        Item steel = RunicItems.runicSteel;
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.runicSword), " R ", " R ", " S ", 'R', steel, 'S', Items.STICK);
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.runicAxe), " RR", " SR", " S ", 'R', steel, 'S', Items.STICK);
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.runicPickaxe), "RRR", " S ", " S ", 'R', steel, 'S', Items.STICK);
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.runicShovel), " R ", " S ", " S ", 'R', steel, 'S', Items.STICK);
        if (RunicBlocks.runicGlass != null) {
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.runicGlass, 8), "GGG", "GKG", "GGG", 'G', Blocks.GLASS, 'K', RunicItems.key);
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.runicGlass, 8), "GGG", "GCG", "GGG", 'G', Blocks.GLASS, 'C', RunicItems.magicChalk);
            if (RunicBlocks.obsidianGlass != null)
                LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.obsidianGlass, 9), "GOG", "OGO", "GOG", 'O', Blocks.OBSIDIAN, 'G', RunicBlocks.runicGlass);
        }
        if (RunicBlocks.chaoticSand != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.chaoticSand, 9), "SES", "ESE", "SES", 'S', Blocks.SAND, 'E', Blocks.END_STONE);
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.magicalStaff), "ECE", "DCD", "GCG", 'E', Items.EMERALD, 'C', RunicItems.magicChalk,
                'D', Items.DIAMOND, 'G', Items.GOLD_INGOT);
        if (RunicBlocks.witherGlass != null && RunicBlocks.compressedObsidian != null && RunicBlocks.obsidianGlass != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.witherGlass), "GGG", "GFG", "GGG", 'G', RunicBlocks.compressedObsidian, 'F', RunicBlocks.obsidianGlass);
        if (RunicBlocks.witherBricks != null && RunicBlocks.compressedObsidian != null && RunicBlocks.obsidianBricks != null) {
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.witherBricks), "GGG", "GFG", "GGG", 'G', RunicBlocks.compressedObsidian, 'F', RunicBlocks.obsidianBricks);
            cycle(RunicBlocks.witherBricks, 6);
        }
        if (RunicBlocks.survivalBricks != null) {
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.survivalBricks, 8), "BBB", "BKB", "BBB", 'B', new ItemStack(Blocks.STONEBRICK), 'K', RunicItems.key);
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.survivalBricks, 8), "BBB", "BCB", "BBB", 'B', new ItemStack(Blocks.STONEBRICK), 'C', RunicItems.magicChalk);
            cycle(RunicBlocks.survivalBricks, 6);
            if (RunicBlocks.obsidianBricks != null) {
                LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.obsidianBricks, 9), "BOB", "OBO", "BOB", 'O', Blocks.OBSIDIAN, 'B', new ItemStack(RunicBlocks.survivalBricks));
                cycle(RunicBlocks.obsidianBricks, 6);
            }
            if (RunicBlocks.survivalPillar != null)
                LegacyRecipes.addShapelessRecipe(new ItemStack(RunicBlocks.survivalPillar, 4), new ItemStack(RunicBlocks.survivalBricks), new ItemStack(RunicBlocks.survivalBricks));
            if (RunicBlocks.survivalLamp != null)
                LegacyRecipes.addShapelessRecipe(new ItemStack(RunicBlocks.survivalLamp, 4), new ItemStack(RunicBlocks.survivalBricks), Blocks.GLOWSTONE);
        }
        if (RunicItems.rider != null) LegacyRecipes.addShapelessRecipe(new ItemStack(RunicItems.rider), Items.LEAD, Items.SADDLE);
        LegacyRecipes.addRecipe(new ItemStack(Blocks.STONEBRICK, 1, 3), "GGG", "GSG", "GGG", 'S', new ItemStack(Blocks.STONE), 'G', new ItemStack(Blocks.STONEBRICK));
        if (RunicItems.trapRemover != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicItems.trapRemover), "WBW", "DCD", "WWW", 'W', new ItemStack(Blocks.WOOL, 1, 4), 'B', Items.GOLD_NUGGET,
                    'D', Items.GOLD_INGOT, 'C', RunicItems.magicChalk);
        LegacyRecipes.addRecipe(new ItemStack(RunicItems.key, 1, 2), " GN", "NEN", 'N', Items.GOLD_NUGGET, 'G', Items.GOLD_INGOT, 'E', Items.NETHER_STAR);
        if (RunicBlocks.survivalDemonicBricks != null) {
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.survivalDemonicBricks, 8), "BBB", "BKB", "BBB", 'B', Blocks.NETHER_BRICK, 'K', RunicItems.key);
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.survivalDemonicBricks, 8), "BBB", "BCB", "BBB", 'B', Blocks.NETHER_BRICK, 'C', RunicItems.magicChalk);
            cycle(RunicBlocks.survivalDemonicBricks, 2);
        }
        if (RunicBlocks.compressedObsidian != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.compressedObsidian), "OOO", "OOO", "OOO", 'O', Blocks.OBSIDIAN);
        LegacyRecipes.addRecipe(new ItemStack(RunicBlocks.runicSteelStorage), "RRR", "RRR", "RRR", 'R', steel);
        baubles();
    }

    /** Shapeless meta cycling: n-1 -> 0, 0 -> 1, ... */
    private static void cycle(Block b, int n) {
        for (int m = 0; m < n; m++)
            LegacyRecipes.addShapelessRecipe(new ItemStack(b, 1, m), new ItemStack(b, 1, (m + n - 1) % n));
    }

    private static void baubles() {
        if (RunicItems.advancedBelt != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicItems.advancedBelt), " G ", "LNL", " L ", 'L', Items.LEATHER, 'G', Items.GOLD_INGOT, 'N', Items.NETHER_STAR);
        if (RunicItems.basicBelt != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicItems.basicBelt), " G ", "L L", " L ", 'L', Items.LEATHER, 'G', Items.GOLD_INGOT);
        if (RunicItems.beltFly != null && RunicItems.advancedBelt != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicItems.beltFly), "FBF", 'B', RunicItems.advancedBelt, 'F', Items.FEATHER);
        if (RunicItems.beltArrow != null && RunicItems.basicBelt != null)
            LegacyRecipes.addRecipe(new ItemStack(RunicItems.beltArrow), "ABA", 'B', RunicItems.basicBelt, 'A', Items.ARROW);
        amulet(RunicItems.amuletSpeed, PotionTypes.SWIFTNESS);
        amulet(RunicItems.amuletStrong, PotionTypes.STRENGTH);
        amulet(RunicItems.amuletRegen, PotionTypes.REGENERATION);
        amulet(RunicItems.amuletFResist, PotionTypes.LONG_FIRE_RESISTANCE);
        amulet(RunicItems.amuletBreath, PotionTypes.LONG_WATER_BREATHING);
        amulet(RunicItems.amuletNVision, PotionTypes.LONG_NIGHT_VISION);
    }

    private static void amulet(Item amulet, PotionType potion) {
        if (amulet == null) return;
        ItemStack p = PotionUtils.addPotionToItemStack(new ItemStack(Items.POTIONITEM), potion);
        LegacyRecipes.addRecipe(new ItemStack(amulet), "SSS", "G G", "DPD", 'S', Items.STRING, 'G', Items.GOLD_INGOT, 'D', Items.DIAMOND,
                'P', new IngredientNBT(p) {});
    }
}
