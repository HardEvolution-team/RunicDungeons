package com.electrifiedded.runicdungeons.item;

import com.electrifiedded.archaiclib.legacy.entity.LegacyInventory;
import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.RunicDungeons;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;

/**
 * Magical Staff (and Magical Chalk when allowChalk is on): used on a chiseled stone brick inside a square of stone bricks
 * whose inner part is chiseled (3x3 with 1 inner, 4x4 with 2x2, 5x5 with 3x3) it turns the inner part into a Runic
 * Dungeons portal, the border into dungeon bricks and puts the matching rune circle on the corner. The item is used up.
 */
public class ItemPortalMaker extends ItemRunic {
    private final boolean chalk;

    public ItemPortalMaker(String name, boolean chalk) {
        super(name, false);
        this.chalk = chalk;
        setMaxStackSize(1);
        setFull3D();
        if (chalk) setContainerItem(this);
    }

    @Override
    public ItemStack getContainerItem(ItemStack stack) {
        return chalk ? stack.copy() : super.getContainerItem(stack);
    }

    @Override
    public boolean onItemUseLegacy(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hx, float hy, float hz) {
        if (chalk && !RDConfig.allowChalk) return false;
        if (LegacyWorld.getBlock(world, x, y, z) != Blocks.STONEBRICK || LegacyWorld.getBlockMetadata(world, x, y, z) != 3
                || player.dimension == RDConfig.dimId) return false;
        if (world.isRemote) return true;
        MinecraftServer server = world.getMinecraftServer();
        boolean op = server != null && server.getPlayerList().canSendCommands(player.getGameProfile());
        if (RDConfig.opsOnly && !op) {
            player.sendMessage(new TextComponentTranslation("chalk.operatoronly"));
            RunicDungeons.LOG.info("{} tried to create a Runic Portal at: {}, {}, {}, but was denied access", player.getName(), x, y, z);
            return true;
        }
        RunicDungeons.LOG.info("{} created a Runic Portal at: {}, {}, {}", player.getName(), x, y, z);
        genPortal(world, x, y, z, player, this);
        return true;
    }

    /** Tries the 3x3, 4x4 and 5x5 frames (in 1.7 order) that have the clicked block inside. */
    public static boolean genPortal(World world, int x, int y, int z, EntityPlayer player, Item item) {
        for (int size = 3; size <= 5; size++) {
            for (int ox = 1; ox <= size - 2; ox++)
                for (int oz = 1; oz <= size - 2; oz++) {
                    int i = x - ox, k = z - oz;
                    if (!isFrame(world, i, y, k, size)) continue;
                    for (int a = 0; a < size; a++)
                        for (int b = 0; b < size; b++) {
                            boolean inner = a > 0 && b > 0 && a < size - 1 && b < size - 1;
                            LegacyWorld.setBlock(world, i + a, y, k + b, inner ? RunicBlocks.runicPortal : RunicBlocks.bricks, 0, 3);
                        }
                    Block circle = size == 3 ? RunicBlocks.smallCircle : size == 4 ? RunicBlocks.runicCircle : RunicBlocks.largeCircle;
                    LegacyWorld.setBlock(world, i, y + 1, k, circle, 0, 3);
                    LegacyInventory.consumeInventoryItem(player.inventory, item);
                    return true;
                }
        }
        return false;
    }

    private static boolean isFrame(World world, int i, int j, int k, int size) {
        for (int a = 0; a < size; a++)
            for (int b = 0; b < size; b++) {
                boolean inner = a > 0 && b > 0 && a < size - 1 && b < size - 1;
                if (LegacyWorld.getBlock(world, i + a, j, k + b) != Blocks.STONEBRICK
                        || LegacyWorld.getBlockMetadata(world, i + a, j, k + b) != (inner ? 3 : 0)) return false;
            }
        return true;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformationLegacy(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advanced) {
        if (chalk) tooltip.add(net.minecraft.client.resources.I18n.format("item.magicchalk.desc"));
    }
}
