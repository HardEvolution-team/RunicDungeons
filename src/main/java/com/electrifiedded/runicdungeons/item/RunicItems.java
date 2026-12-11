package com.electrifiedded.runicdungeons.item;

import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import com.electrifiedded.runicdungeons.RDConfig;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.oredict.OreDictionary;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** All items; translation keys are the 1.7 unlocalized names, registry names their lower-cased form. */
public final class RunicItems {
    private RunicItems() {}

    /** item -> 1.7 setTextureName, for the generated item models. */
    public static final Map<Item, String> TEXTURES = new LinkedHashMap<>();

    public static final Item.ToolMaterial RUNICSTEEL = EnumHelper.addToolMaterial("RUNICSTEEL", 3, 620, 7.0F, 3.0F, 20);

    public static Item key, magicChalk, magicalStaff, rider, stacker, trapRemover, runicSteel, runicSword, runicPickaxe, runicAxe, runicShovel,
            airCrystal, earthCrystal, fireCrystal, waterCrystal;
    // Baubles items (null without Baubles)
    public static Item amuletSpeed, amuletHaste, amuletStrong, amuletJump, amuletRegen, amuletResist, amuletFResist, amuletBreath, amuletNVision,
            beltArrow, beltFly, basicBelt, advancedBelt;

    public static void init() {
        key = reg(new ItemKey(), "key");
        magicChalk = reg(new ItemPortalMaker("magicchalk", true), "magic_chalk");
        magicalStaff = reg(new ItemPortalMaker("magicstaff", false), "magic_staff");
        if (Loader.isModLoaded("baubles")) com.electrifiedded.runicdungeons.compat.BaublesItems.init();
        if (RDConfig.allowRider) {
            rider = reg(new ItemRider(false), "minecraft:lead");
            stacker = reg(new ItemRider(true), "minecraft:lead");
        }
        if (RDConfig.allowTrapRemover) trapRemover = reg(new ItemTrapDisabler(), "trapRemover");
        runicSteel = reg(new ItemRunic("runicSteel", false), "runicSteel");
        RUNICSTEEL.setRepairItem(new ItemStack(runicSteel));
        runicSword = reg(RunicTools.sword(RUNICSTEEL), "runicSword");
        runicPickaxe = reg(RunicTools.pickaxe(RUNICSTEEL), "runicPickaxe");
        runicAxe = reg(RunicTools.axe(RUNICSTEEL), "runicAxe");
        runicShovel = reg(RunicTools.shovel(RUNICSTEEL), "runicShovel");
        airCrystal = reg(new ItemRunic("airCrystal", true), "airCrystal");
        earthCrystal = reg(new ItemRunic("earthCrystal", true), "earthCrystal");
        fireCrystal = reg(new ItemRunic("fireCrystal", true), "fireCrystal");
        waterCrystal = reg(new ItemRunic("waterCrystal", true), "waterCrystal");
        OreDictionary.registerOre("ingotRunicSteel", runicSteel);
    }

    /** Registers under the lower-cased 1.7 unlocalized name; texture without domain = runicdungeons:&lt;name&gt;. */
    public static Item reg(Item item, String texture) {
        String name = item.getTranslationKey().substring(5).toLowerCase(Locale.ROOT); // "item.runicSteel" -> runicsteel
        LegacyGameRegistry.registerItem(item, name);
        TEXTURES.put(item, texture.contains(":") ? texture : "runicdungeons:" + texture);
        return item;
    }
}
