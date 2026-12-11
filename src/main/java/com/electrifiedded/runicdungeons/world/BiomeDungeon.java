package com.electrifiedded.runicdungeons.world;

import net.minecraft.world.biome.Biome;

/** Empty biome of the dungeon dimension: no natural spawns. */
public class BiomeDungeon extends Biome {
    public BiomeDungeon() {
        super(new BiomeProperties("Dungeon").setRainDisabled().setTemperature(0.5F));
        spawnableMonsterList.clear();
        spawnableCreatureList.clear();
        spawnableWaterCreatureList.clear();
        spawnableCaveCreatureList.clear();
    }
}
