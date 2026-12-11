package com.electrifiedded.runicdungeons.item;

import net.minecraft.item.ItemStack;

/** Dungeon key: opens keyholes; stays in the crafting grid (runic glass/bricks recipes). */
public class ItemKey extends ItemRunic {
    public ItemKey() {
        super("key", false);
        setMaxStackSize(1);
        setMaxDamage(2);
        setContainerItem(this);
    }

    @Override
    public boolean showDurabilityBar(ItemStack stack) {
        return false;
    }

    @Override
    public ItemStack getContainerItem(ItemStack stack) {
        return stack.copy();
    }
}
