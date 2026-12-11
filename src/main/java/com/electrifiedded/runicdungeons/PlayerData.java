package com.electrifiedded.runicdungeons;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

/** Per-player data kept across deaths (1.7 NBTUtils): dungeon score and the overworld portal to return to. */
public final class PlayerData {
    private PlayerData() {}

    private static NBTTagCompound tag(EntityPlayer player) {
        NBTTagCompound root = player.getEntityData();
        NBTTagCompound persisted = root.getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG);
        root.setTag(EntityPlayer.PERSISTED_NBT_TAG, persisted);
        NBTTagCompound mod = persisted.getCompoundTag("RunicDungeons");
        persisted.setTag("RunicDungeons", mod);
        return mod;
    }

    public static int getDungeonScore(EntityPlayer p) {
        return tag(p).getInteger("dungeon-score");
    }

    public static void setDungeonScore(EntityPlayer p, int score) {
        tag(p).setInteger("dungeon-score", score);
    }

    public static void addDungeonScore(EntityPlayer p) {
        setDungeonScore(p, getDungeonScore(p) + 1);
    }

    public static void setPortal(EntityPlayer p, int x, int y, int z) {
        NBTTagCompound t = tag(p);
        t.setInteger("dcoord-x", x);
        t.setInteger("dcoord-y", y);
        t.setInteger("dcoord-z", z);
    }

    public static BlockPos getPortal(EntityPlayer p) {
        NBTTagCompound t = tag(p);
        if (!t.hasKey("dcoord-y")) return p.world.getMinecraftServer().getWorld(0).getSpawnPoint();
        return new BlockPos(t.getInteger("dcoord-x"), t.getInteger("dcoord-y"), t.getInteger("dcoord-z"));
    }
}
