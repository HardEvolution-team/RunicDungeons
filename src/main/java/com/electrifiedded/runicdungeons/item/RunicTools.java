package com.electrifiedded.runicdungeons.item;

import com.electrifiedded.runicdungeons.RunicDungeons;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;

/** Runic steel tools (1.7 tool material RUNICSTEEL: level 3, 620 uses, speed 7, damage 3, enchantability 20). */
final class RunicTools {
    private RunicTools() {}

    static Item sword(Item.ToolMaterial m) {
        return new ItemSword(m).setTranslationKey("runicSteelSword").setCreativeTab(RunicDungeons.TAB);
    }

    static Item pickaxe(Item.ToolMaterial m) {
        return new ItemPickaxe(m) {}.setTranslationKey("runicSteelPickaxe").setCreativeTab(RunicDungeons.TAB);
    }

    static Item axe(Item.ToolMaterial m) {
        // 1.12 axes need explicit damage/speed for non-vanilla materials: 1.7 axe damage = 3 + material damage
        return new ItemAxe(m, 6.0F + m.getAttackDamage() - 3.0F, -3.0F) {}.setTranslationKey("runicSteelAxe").setCreativeTab(RunicDungeons.TAB);
    }

    static Item shovel(Item.ToolMaterial m) {
        return new ItemSpade(m).setTranslationKey("runicSteelShovel").setCreativeTab(RunicDungeons.TAB);
    }
}
