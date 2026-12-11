package com.electrifiedded.runicdungeons.block;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

/** Meta block item: translation key "tile.&lt;block&gt;.&lt;name of meta&gt;" (1.7 ItemBlockBricks and friends). */
public class ItemBlockNamed extends ItemBlock {
    private final String[] names;

    public ItemBlockNamed(Block block, String[] names) {
        super(block);
        this.names = names;
        setHasSubtypes(true);
        setMaxDamage(0);
    }

    @Override
    public int getMetadata(int damage) {
        return damage;
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        int m = stack.getMetadata();
        return getTranslationKey() + "." + (m >= 0 && m < names.length ? names[m] : "nothing");
    }
}
