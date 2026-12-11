package com.electrifiedded.runicdungeons.world;

import com.electrifiedded.archaiclib.legacy.world.LegacyClassStructure;
import com.electrifiedded.archaiclib.original.OriginalModAssets;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.RunicDungeons;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import net.minecraft.block.Block;
import net.minecraft.world.DimensionType;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.EnumMap;
import java.util.Map;

/** The Runic Dungeons dimension: registration and the room layouts read from the original mod's room classes. */
public final class RunicWorld {
    private RunicWorld() {}

    public static DimensionType DUNGEON;
    public static Biome biome;

    public enum Room {
        STONE("GenStone", "genStone"), COBBLE("GenCobble", "genCobble"), IRON("GenIron", "genIron"),
        OBSIDIAN("GenObsidian", "genObsidian"), BOOKSHELF("GenBookshelf", "genbookshelf");

        final String cls, method;

        Room(String cls, String method) {
            this.cls = cls;
            this.method = method;
        }
    }

    private static final Map<Room, LegacyClassStructure> ROOMS = new EnumMap<>(Room.class);
    private static boolean loaded;

    public static void preInit() {
        biome = new BiomeDungeon();
        biome.setRegistryName(RunicDungeons.MODID, "dungeon");
        ForgeRegistries.BIOMES.register(biome);
        BiomeDictionary.addTypes(biome, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.VOID);
        DUNGEON = DimensionType.register("runicdungeons", "_runicdungeons", RDConfig.dimId, WorldProviderDungeon.class, false);
        DimensionManager.registerDimension(RDConfig.dimId, DUNGEON);
    }

    public static void init() {
    }

    /** Room layout (null if the original jar is unavailable); loaded lazily on first dungeon chunk. */
    static synchronized LegacyClassStructure room(Room room) {
        if (!loaded) {
            loaded = true;
            for (Room r : Room.values()) {
                byte[] bytes = OriginalModAssets.readOriginal(RunicDungeons.MODID, "mrcomputerghost/runicdungeons/world/rooms/" + r.cls + ".class");
                if (bytes == null) {
                    RunicDungeons.LOG.error("Runic Dungeons room {} not found in the original jar: dungeon rooms will be empty", r.cls);
                    continue;
                }
                LegacyClassStructure s = LegacyClassStructure.load(bytes, r.method, "(Lnet/minecraft/world/World;III)V", RunicWorld::resolve);
                RunicDungeons.LOG.info("Runic Dungeons room {}: {} blocks, {} unresolved", r.cls, s.size(), s.unresolved);
                ROOMS.put(r, s);
            }
        }
        return ROOMS.get(room);
    }

    private static Block resolve(String owner, String field) {
        if (!owner.endsWith("RunicBlocks")) return null;
        return switch (field) {
            case "bricks" -> RunicBlocks.bricks;
            case "keystone" -> RunicBlocks.keystone;
            case "corridorKeystone" -> RunicBlocks.corridorKeystone;
            case "runicLamp" -> RunicBlocks.runicLamp;
            case "runicPillar" -> RunicBlocks.runicPillar;
            case "spikeTrap" -> RunicBlocks.spikeTrap;
            case "ancientBookshelf" -> RunicBlocks.ancientBookshelf;
            case "rottingSlab" -> RunicBlocks.rottingSlab;
            case "rottingLadder" -> RunicBlocks.rottingLadder;
            case "runicSpawner" -> RunicBlocks.runicSpawner;
            case "runicPortal" -> RunicBlocks.runicPortal;
            case "runicCircle" -> RunicBlocks.runicCircle;
            default -> null;
        };
    }
}
