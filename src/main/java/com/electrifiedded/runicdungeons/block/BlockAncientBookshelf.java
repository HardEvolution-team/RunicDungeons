package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.v1710.api.client.IIcon;
import com.electrifiedded.archaiclib.v1710.api.client.IIconRegister;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

/** Old bookshelf: half the enchanting power of a bookshelf, drops 0-1 book. */
public class BlockAncientBookshelf extends BlockRunic {
    @SideOnly(Side.CLIENT)
    private IIcon top, sideIcon;

    public BlockAncientBookshelf() {
        super(Material.WOOD);
        setSoundType(SoundType.WOOD);
    }

    @Override
    public float getEnchantPowerBonus(World world, BlockPos pos) {
        return 0.5F;
    }

    @Override
    public int quantityDropped(int meta, int fortune, Random rand) {
        return rand.nextInt(2);
    }

    @Override
    public Item getItemDropped(int meta, Random rand, int fortune) {
        return Items.BOOK;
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
}
