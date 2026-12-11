package com.electrifiedded.runicdungeons.block;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

import java.util.HashSet;
import java.util.Set;

/** Looks like dungeon bricks; hurts players walking on it unless they wear boots listed in the config ("all" = any boots). */
public class BlockSpikeTrap extends BlockRunic {
    public static final Set<Item> BOOTS = new HashSet<>();
    public static boolean allBoots;

    public BlockSpikeTrap() {
        super(Material.ROCK);
        dungeon();
    }

    @Override
    public void onEntityWalking(World world, int x, int y, int z, Entity entity) {
        if (!(entity instanceof EntityPlayer p)) return;
        ItemStack feet = p.getItemStackFromSlot(EntityEquipmentSlot.FEET);
        if (!feet.isEmpty() && (allBoots || BOOTS.contains(feet.getItem()))) return;
        entity.attackEntityFrom(DamageSource.CACTUS, 1.2F);
    }
}
