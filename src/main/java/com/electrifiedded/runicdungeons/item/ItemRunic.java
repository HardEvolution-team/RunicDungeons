package com.electrifiedded.runicdungeons.item;

import com.electrifiedded.archaiclib.legacy.item.LegacyItem;
import com.electrifiedded.runicdungeons.RunicDungeons;
import net.minecraft.item.ItemStack;

/** Plain item (1.7 ItemCraftingItem): advanced belt and the crystals glow. */
public class ItemRunic extends LegacyItem {
    private final boolean glow;

    public ItemRunic(String name, boolean glow) {
        setTranslationKey(name);
        setCreativeTab(RunicDungeons.TAB);
        this.glow = glow;
    }

    @Override
    public boolean hasEffect(ItemStack stack) {
        return glow || super.hasEffect(stack);
    }
}
