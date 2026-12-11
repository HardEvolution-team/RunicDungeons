package com.electrifiedded.runicdungeons.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;

/**
 * Rider (ride mode: right click a mob to ride it) and Stacker (stack mode: right click mobs to pile them on your head).
 * Left click dismounts; sneak + right click in the air switches the mode. Marked WIP in 1.7 as well.
 */
public class ItemRider extends ItemRunic {
    private final boolean stack;

    public ItemRider(boolean stack) {
        super(stack ? "stacker" : "rider", false);
        this.stack = stack;
        setMaxStackSize(1);
        setCreativeTab(stack ? null : net.minecraft.creativetab.CreativeTabs.MISC);
    }

    @Override
    public boolean onLeftClickEntity(ItemStack itemStack, EntityPlayer player, Entity entity) {
        if (stack || !player.isSneaking()) {
            if (player.getRidingEntity() == entity) {
                player.dismountRidingEntity();
                player.fallDistance = entity.fallDistance = 0;
            } else if (entity.getRidingEntity() == player) {
                entity.dismountRidingEntity();
                entity.motionY += 0.5;
                player.fallDistance = entity.fallDistance = 0;
            }
        } else {
            Entity top = first(player);
            if (top != null && entity != top) {
                top.dismountRidingEntity();
                top.startRiding(entity, true);
            }
        }
        return true;
    }

    private static Entity first(Entity e) {
        return e.getPassengers().isEmpty() ? null : e.getPassengers().get(0);
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack itemStack, EntityPlayer player, EntityLivingBase entity, EnumHand hand) {
        if (player.world.isRemote) return true;
        if (!stack) {
            if (first(player) == entity) return false;
            player.startRiding(entity, true);
            player.fallDistance = 0;
            return true;
        }
        Entity p1 = first(player);
        if (!player.isSneaking()) {
            if (entity.isRidingOrBeingRiddenBy(player)) return true;
            if (p1 == null) {
                entity.startRiding(player, true);
                entity.fallDistance = 0;
            } else {
                Entity top = p1;
                for (int i = 0; i < 2 && first(top) != null; i++) top = first(top);
                if (first(top) == null && top != entity) entity.startRiding(top, true);
            }
        } else if (p1 != null && entity.getRidingEntity() != player && entity != p1) {
            p1.dismountRidingEntity();
            p1.startRiding(entity, true);
        }
        return true;
    }

    @Override
    public ItemStack onItemRightClickLegacy(ItemStack itemStack, World world, EntityPlayer player) {
        if (!world.isRemote && player.isSneaking()) {
            player.sendMessage(new TextComponentString(stack ? "Rider Mode Set To Ride" : "Rider Mode Set To Stack"));
            return new ItemStack(stack ? RunicItems.rider : RunicItems.stacker);
        }
        return itemStack;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformationLegacy(ItemStack itemStack, EntityPlayer player, List<String> tooltip, boolean advanced) {
        tooltip.add(TextFormatting.DARK_PURPLE + (stack ? "Mode: Stack" : "Mode: Ride"));
        tooltip.add(TextFormatting.DARK_PURPLE + (stack ? "Right-Click Entity to Stack it" : "Right-Click Entity to Ride"));
        tooltip.add(TextFormatting.DARK_PURPLE + "Sneak + Right-Click to Change");
    }
}
