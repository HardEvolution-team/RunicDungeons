package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.entity.LegacyInventory;
import com.electrifiedded.archaiclib.legacy.world.LegacyWorld;
import com.electrifiedded.runicdungeons.PlayerData;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

/**
 * Dungeon keyhole. The doorways between rooms are 2x2 (in plan) groups of keyholes; using a key on the outer face of
 * one opens the doorway: the 2-deep group plus one block on each side, 3 high (keyhole row +-1). The corridor variant
 * opens without using up the key.
 */
public class BlockKeystone extends BlockRunic {
    public BlockKeystone() {
        super(Material.ROCK);
        dungeon();
    }

    static boolean isKeystone(Block b) {
        return b == RunicBlocks.keystone || b == RunicBlocks.corridorKeystone;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
        if (!LegacyInventory.hasItem(player.inventory, RunicItems.key)) {
            if (!world.isRemote) player.sendMessage(new TextComponentTranslation("runicdungeons.noKey"));
            return false;
        }
        if (world.isRemote) return true;
        // the clicked face gives the depth axis (into the wall), the other horizontal axis is the doorway width
        boolean alongZ = side == 2 || side == 3; // north/south face: wall runs along x
        if (side < 2) {
            player.sendMessage(new TextComponentTranslation("runicdungeons.cannotProceed"));
            return true;
        }
        int depth = switch (side) { case 3, 5 -> -1; default -> 1; }; // south/east face: the group lies towards -z/-x
        int[] lateral = {0, 0}, deep = {0, 0};
        if (alongZ) deep[1] = depth; else deep[0] = depth;
        int lat = 0;
        for (int d : new int[]{-1, 1}) {
            int lx = alongZ ? d : 0, lz = alongZ ? 0 : d;
            if (isKeystone(LegacyWorld.getBlock(world, x + lx, y, z + lz)) && LegacyWorld.getBlock(world, x - lx, y, z - lz) == RunicBlocks.bricks) {
                lat = d;
                break;
            }
        }
        Block behind = LegacyWorld.getBlock(world, x + deep[0], y, z + deep[1]);
        if (lat == 0 || !isKeystone(behind)) {
            player.sendMessage(new TextComponentTranslation("runicdungeons.cannotProceed"));
            return true;
        }
        int from = Math.min(0, lat) - 1, to = Math.max(0, lat) + 1;
        for (int l = from; l <= to; l++)
            for (int dy = -1; dy <= 1; dy++)
                for (int dd = 0; dd <= 1; dd++) {
                    int bx = x + (alongZ ? l : 0) + deep[0] * dd;
                    int bz = z + (alongZ ? 0 : l) + deep[1] * dd;
                    LegacyWorld.setBlockToAir(world, bx, y + dy, bz);
                }
        if (behind != RunicBlocks.corridorKeystone) { // 1.7: a corridor keyhole behind keeps the key
            LegacyInventory.consumeInventoryItem(player.inventory, RunicItems.key);
            PlayerData.addDungeonScore(player);
        }
        return true;
    }
}
