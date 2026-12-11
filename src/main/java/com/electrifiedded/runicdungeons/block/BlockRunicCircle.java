package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;

/** Floor runes over the portal: one block at the frame corner, drawn size x size like 1.7 (oversized bounds). */
public class BlockRunicCircle extends BlockRunic {
    public final int size;

    public BlockRunicCircle(int size) {
        super(Material.ROCK);
        this.size = size;
        setBlockBounds(0, 0, 0, size, 0.0625F, size);
        setResistance(6000000.0F);
        dropsNothing = explosionProof = mobProof = true;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World world, int x, int y, int z) {
        return super.canPlaceBlockAt(world, x, y, z) && canBlockStay(world, x, y, z);
    }

    @Override
    public boolean canBlockStay(World world, int x, int y, int z) {
        return !LegacyWorld.isAirBlock(world, x, y - 1, z);
    }
}
