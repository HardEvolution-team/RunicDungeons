package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.block.LegacyBlockFalling;
import com.electrifiedded.archaiclib.legacy.world.LegacyParticles;
import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

/** Falling sand that hops 2 (or 1) blocks up instead of being blown up. */
public class BlockChaoticSand extends LegacyBlockFalling {
    public BlockChaoticSand() {
        super(Material.SAND);
        setSoundType(SoundType.SAND);
    }

    @Override
    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();
        int up = LegacyWorld.isAirBlock(world, x, y + 2, z) ? 2 : LegacyWorld.isAirBlock(world, x, y + 1, z) ? 1 : 0;
        if (up == 0) return;
        LegacyWorld.setBlockToAir(world, x, y, z);
        LegacyWorld.setBlock(world, x, y + up, z, this);
        LegacyParticles.spawnBroadcast(world, "portal", x, y, z, world.rand.nextFloat(), 1.3, world.rand.nextFloat());
    }

    @Override
    public boolean canDropFromExplosion(Explosion explosion) {
        return false;
    }
}
