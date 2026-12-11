package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.archaiclib.v1710.api.client.IIcon;
import com.electrifiedded.archaiclib.v1710.api.client.IIconRegister;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** Guardian altar: right click in the dungeon wakes a Dungeon Guardian and the altar disappears. */
public class BlockRunicSpawner extends BlockRunic {
    @SideOnly(Side.CLIENT)
    private IIcon top, sideIcon;

    public BlockRunicSpawner() {
        super(Material.ROCK);
        dungeon();
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister reg) {
        sideIcon = reg.registerIcon(getTextureName() + "_side");
        top = reg.registerIcon(getTextureName() + "_top");
        blockIcon = sideIcon;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return side < 2 ? top : sideIcon;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
        if (player.dimension != RDConfig.dimId || player.isSneaking()) return false;
        if (!world.isRemote) {
            EntityGuardian g = new EntityGuardian(world);
            g.setPosition(x + 0.5, y, z + 0.5);
            world.spawnEntity(g);
            LegacyWorld.setBlockToAir(world, x, y, z);
        }
        return true;
    }
}
