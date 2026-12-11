package com.electrifiedded.runicdungeons.item;

import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/** Trap Nullification Wand: turns a spike trap into a plain dungeon brick. */
public class ItemTrapDisabler extends ItemRunic {
    public ItemTrapDisabler() {
        super("trapRemover", false);
        setMaxStackSize(1);
        setFull3D();
    }

    @Override
    public boolean onItemUseLegacy(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hx, float hy, float hz) {
        if (LegacyWorld.getBlock(world, x, y, z) != RunicBlocks.spikeTrap) return false;
        if (!world.isRemote) LegacyWorld.setBlock(world, x, y, z, RunicBlocks.bricks);
        return true;
    }
}
