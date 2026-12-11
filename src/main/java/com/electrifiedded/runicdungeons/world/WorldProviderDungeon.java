package com.electrifiedded.runicdungeons.world;

import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeProviderSingle;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class WorldProviderDungeon extends WorldProvider {
    @Override
    protected void init() {
        biomeProvider = new BiomeProviderSingle(RunicWorld.biome);
        hasSkyLight = false;
    }

    @Override
    public DimensionType getDimensionType() {
        return RunicWorld.DUNGEON;
    }

    @Override
    public IChunkGenerator createChunkGenerator() {
        return new ChunkGeneratorDungeon(world);
    }

    @Override
    public boolean isSurfaceWorld() {
        return false;
    }

    @Override
    public boolean canCoordinateBeSpawn(int x, int z) {
        return true;
    }

    @Override
    public float calculateCelestialAngle(long time, float partial) {
        return 1.0F;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public float[] calcSunriseSunsetColors(float angle, float partial) {
        return null;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public float getCloudHeight() {
        return 10.0F;
    }

    @Override
    public boolean canRespawnHere() {
        return true;
    }

    @Override
    public boolean doesXZShowFog(int x, int z) {
        return false;
    }
}
