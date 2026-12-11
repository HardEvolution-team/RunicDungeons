package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.entity.LegacyTravel;
import com.electrifiedded.archaiclib.legacy.world.LegacyParticles;
import com.electrifiedded.runicdungeons.PlayerData;
import com.electrifiedded.runicdungeons.RDConfig;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

/** Right click: into the dungeon (spawn room, sets the dungeon spawn point) or back to the overworld portal it was entered from. */
public class BlockRunicPortal extends BlockRunic {
    public BlockRunicPortal() {
        super(Material.ROCK);
        dungeon();
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
        if (world.isRemote) return true;
        if (player.dimension != RDConfig.dimId) {
            PlayerData.setPortal(player, x, y + 1, z);
            int sy = 3 + RDConfig.baseY;
            EntityPlayer moved = (EntityPlayer) LegacyTravel.travelToDimension(player, RDConfig.dimId, 7.5, sy, 7.5);
            moved.setSpawnChunk(new BlockPos(7, sy, 7), true, RDConfig.dimId);
        } else {
            BlockPos p = PlayerData.getPortal(player);
            LegacyTravel.travelToDimension(player, 0, p.getX() + 0.5, p.getY(), p.getZ() + 0.5);
        }
        return true;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(World world, int x, int y, int z, Random rand) {
        for (int i = 0; i < 2; i++)
            LegacyParticles.spawn(world, "enchantmenttable", x, y, z, rand.nextFloat(), 1.3, rand.nextFloat());
    }
}
