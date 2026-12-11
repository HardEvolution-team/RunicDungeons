package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.block.LegacyBlock;
import com.electrifiedded.archaiclib.v1710.api.client.IIcon;
import com.electrifiedded.archaiclib.v1710.api.client.IIconRegister;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;
import java.util.Random;

/**
 * Shared base of the Runic Dungeons blocks (1.7 BlockRunicBase + the repeated "unbreakable dungeon block" overrides):
 * optional sub-block icons per meta, no drops, explosion proof, not destroyable by mobs (withers, endermen).
 */
public class BlockRunic extends LegacyBlock {
    protected boolean dropsNothing, explosionProof, mobProof;
    protected int subBlocks = 1;
    protected String[] metaTextures;
    @SideOnly(Side.CLIENT)
    protected IIcon[] metaIcons;

    public BlockRunic(Material material) {
        super(material);
    }

    /** Hardness/resistance -1 in 1.7: unbreakable, no drops, ignores explosions and mobs. */
    public BlockRunic dungeon() {
        setBlockUnbreakable();
        setResistance(6000000.0F);
        dropsNothing = explosionProof = mobProof = true;
        return this;
    }

    public BlockRunic named(String key, String texture) {
        setTranslationKey(key);
        if (texture != null) setBlockTextureName(texture);
        return this;
    }

    public BlockRunic tab(CreativeTabs tab) {
        setCreativeTab(tab);
        return this;
    }

    public BlockRunic metas(String... textures) {
        this.metaTextures = textures;
        this.subBlocks = textures.length;
        return this;
    }

    public BlockRunic stats(float hardness, float resistance) {
        setHardness(hardness);
        setResistance(resistance); // same scale as 1.7 (stored *3, read /5)
        return this;
    }

    public BlockRunic tool(String tool, int level) {
        setHarvestLevel(tool, level);
        return this;
    }

    public BlockRunic light(float level) {
        setLightLevel(level);
        return this;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister reg) {
        super.registerBlockIcons(reg);
        if (metaTextures != null) {
            metaIcons = new IIcon[metaTextures.length];
            for (int i = 0; i < metaTextures.length; i++) metaIcons[i] = reg.registerIcon(metaTextures[i]);
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        if (metaIcons != null) return metaIcons[meta >= 0 && meta < metaIcons.length ? meta : 0];
        return blockIcon;
    }

    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List<ItemStack> list) {
        for (int i = 0; i < subBlocks; i++) list.add(new ItemStack(item, 1, i));
    }

    @Override
    public int damageDropped(int meta) {
        return subBlocks > 1 ? meta : 0;
    }

    @Override
    public int quantityDropped(int meta, int fortune, Random rand) {
        return dropsNothing ? 0 : super.quantityDropped(meta, fortune, rand);
    }

    @Override
    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        if (!explosionProof) super.onBlockExploded(world, pos, explosion);
    }

    @Override
    public boolean canDropFromExplosion(Explosion explosion) {
        return !explosionProof && super.canDropFromExplosion(explosion);
    }

    @Override
    public boolean canEntityDestroy(IBlockState state, IBlockAccess world, BlockPos pos, Entity entity) {
        return !mobProof && super.canEntityDestroy(state, world, pos, entity);
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
        return false;
    }
}
