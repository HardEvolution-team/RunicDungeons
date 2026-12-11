package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.client.LegacyConnectedTextures;
import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.archaiclib.v1710.api.client.IIcon;
import com.electrifiedded.archaiclib.v1710.api.client.IIconRegister;
import com.electrifiedded.runicdungeons.RDConfig;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.function.Predicate;

/** Runic glass (plain, obsidian infused, wither proof): translucent, 47-tile connected textures, hides faces between glass. */
public class BlockRunicGlass extends BlockRunic {
    private final String tiles;
    private final Predicate<Block> hidesFace;

    public BlockRunicGlass(String tiles, Predicate<Block> hidesFace) {
        super(Material.GLASS);
        this.tiles = tiles;
        this.hidesFace = hidesFace;
        setSoundType(SoundType.GLASS);
    }

    @SideOnly(Side.CLIENT)
    private IIcon[] icons;

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public int getRenderBlockPass() {
        return 1;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister reg) {
        icons = new IIcon[LegacyConnectedTextures.TILES];
        for (int i = 0; i < icons.length; i++) icons[i] = reg.registerIcon(tiles + i);
        blockIcon = icons[0];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return icons[0];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(IBlockAccess world, int x, int y, int z, int side) {
        if (!RDConfig.useConnected || LegacyWorld.getBlockMetadata(world, x, y, z) == 15) return icons[0];
        return LegacyConnectedTextures.icon(icons, world, x, y, z, side, this);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public boolean shouldSideBeRendered(IBlockAccess world, int x, int y, int z, int side) {
        Block b = LegacyWorld.getBlock(world, x, y, z);
        return b != this && !hidesFace.test(b) && super.shouldSideBeRendered(world, x, y, z, side);
    }
}
