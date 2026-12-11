package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.archaiclib.v1710.api.client.IIcon;
import com.electrifiedded.archaiclib.v1710.api.client.IIconRegister;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** Pillar: top icon on top/bottom, side icon chosen by the pillar blocks above/below (single, top, bottom, middle). */
public class BlockRunicPillar extends BlockRunic {
    private final String[] textures;
    @SideOnly(Side.CLIENT)
    private IIcon[] icon;

    /** @param textures top, single side, top side, bottom side, middle side */
    public BlockRunicPillar(String[] textures) {
        super(Material.ROCK);
        this.textures = textures;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister reg) {
        icon = new IIcon[textures.length];
        for (int i = 0; i < textures.length; i++) icon[i] = reg.registerIcon(textures[i]);
        blockIcon = icon[1];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return side < 2 ? icon[0] : icon[1];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(IBlockAccess world, int x, int y, int z, int side) {
        if (side < 2) return icon[0];
        boolean up = LegacyWorld.getBlock(world, x, y + 1, z) == this, down = LegacyWorld.getBlock(world, x, y - 1, z) == this;
        if (!up && !down) return icon[1];
        if (!up) return icon[2];
        if (!down) return icon[3];
        return icon[4];
    }
}
