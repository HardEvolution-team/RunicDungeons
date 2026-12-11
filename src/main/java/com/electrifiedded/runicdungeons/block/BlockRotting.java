package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

/** Rotting ladder (thin plate on the -x side of an x+1 wall, breaks without it) and rotting upper slab. */
public class BlockRotting extends BlockRunic {
    private final boolean ladder;

    public BlockRotting(boolean ladder) {
        super(Material.WOOD);
        this.ladder = ladder;
        setSoundType(SoundType.WOOD);
        if (ladder) setBlockBounds(0.9F, 0, 0, 1, 1, 1);
        else setBlockBounds(0, 0.5F, 0, 1, 1, 1);
        dropsNothing = true;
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
    public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbor) {
        if (ladder && !LegacyWorld.isSideSolid(world, x + 1, y, z, 4)) LegacyWorld.setBlockToAir(world, x, y, z);
        super.onNeighborBlockChange(world, x, y, z, neighbor);
    }

    @Override
    public boolean isLadder(IBlockAccess world, int x, int y, int z, EntityLivingBase entity) {
        return ladder;
    }
}
