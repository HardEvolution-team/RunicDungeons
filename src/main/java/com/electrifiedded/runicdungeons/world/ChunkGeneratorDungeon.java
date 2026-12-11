package com.electrifiedded.runicdungeons.world;

import com.electrifiedded.archaiclib.legacy.registry.LegacyEntityNames;
import com.electrifiedded.archaiclib.legacy.world.LegacyChestContent;
import com.electrifiedded.archaiclib.legacy.world.LegacyChestGenHooks;
import com.electrifiedded.archaiclib.legacy.world.LegacyClassStructure;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.RunicDungeons;
import com.electrifiedded.runicdungeons.RunicLoot;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Void world with one 16x16 dungeon room per chunk (inside the configured dungeon limits), built at populate time like
 * the 1.7 world generator. The spawn chunk (0,0) gets the stone room with the exit portal and a free key.
 */
public class ChunkGeneratorDungeon implements IChunkGenerator {
    private final World world;

    public ChunkGeneratorDungeon(World world) {
        this.world = world;
    }

    @Override
    public Chunk generateChunk(int x, int z) {
        Chunk chunk = new Chunk(world, new ChunkPrimer(), x, z);
        byte[] biomes = chunk.getBiomeArray();
        byte id = (byte) Biome.getIdForBiome(RunicWorld.biome);
        java.util.Arrays.fill(biomes, id);
        chunk.generateSkylightMap();
        return chunk;
    }

    static boolean inLimits(int cx, int cz) {
        if (RDConfig.dungeonMaxX == -1 && RDConfig.dungeonMaxZ == -1) return true;
        return cx > -RDConfig.dungeonMaxX && cx < RDConfig.dungeonMaxX && cz > -RDConfig.dungeonMaxZ && cz < RDConfig.dungeonMaxZ;
    }

    @Override
    public void populate(int cx, int cz) {
        if (!inLimits(cx, cz)) return;
        Random rand = new Random(world.getSeed() ^ (cx * 341873128712L + cz * 132897987541L));
        generate(world, rand, cx * 16, RDConfig.baseY, cz * 16);
    }

    /** 1.7 WorldGenRunicDungeon.generate. */
    static void generate(World world, Random rand, int i, int j, int k) {
        int foo = rand.nextInt(4);
        if (i == 0 && k == 0) {
            room(world, rand, RunicWorld.Room.STONE, i, j, k);
            int x = i + 7, y = j + 1, z = k + 7;
            for (int[] d : new int[][]{{0, 0}, {1, 0}, {1, 1}, {0, 1}}) set(world, x + d[0], y, z + d[1], RunicBlocks.runicPortal.getDefaultState());
            set(world, x - 1, y + 1, z - 1, RunicBlocks.runicCircle.getDefaultState());
            if (RDConfig.allowSpawnKey)
                world.spawnEntity(new EntityItem(world, 7.0, 4.0 + j, 7.0, new ItemStack(RunicItems.key)));
        } else if (foo == 0) {
            if (rand.nextInt(100) < 15 && RDConfig.canGuardianSpawn) {
                room(world, rand, RunicWorld.Room.STONE, i, j, k);
                set(world, i + 7, j + 2, k + 7, RunicBlocks.runicSpawner.getDefaultState());
            } else room(world, rand, RunicWorld.Room.COBBLE, i, j, k);
        } else if (foo == 1) {
            room(world, rand, RunicWorld.Room.OBSIDIAN, i, j, k);
        } else if (foo == 2) {
            if (rand.nextInt(100) < RDConfig.witherBossChance && RDConfig.canWitherSpawn) {
                room(world, rand, RunicWorld.Room.STONE, i, j, k);
                int x = i + 7, y = j + 2, z = k + 7;
                IBlockState sand = Blocks.SOUL_SAND.getDefaultState();
                set(world, x, y, z, sand);
                set(world, x, y + 1, z, sand);
                set(world, x + 1, y + 1, z, sand);
                set(world, x - 1, y + 1, z, sand);
                for (int dx = -1; dx <= 1; dx++) {
                    BlockPos p = new BlockPos(x + dx, y + 2, z);
                    world.setBlockState(p, Blocks.SKULL.getDefaultState().withProperty(BlockSkull.FACING, EnumFacing.UP), 2);
                    if (world.getTileEntity(p) instanceof TileEntitySkull s) s.setType(1);
                }
            } else room(world, rand, RunicWorld.Room.IRON, i, j, k);
        } else if (rand.nextInt(100) > 60) {
            genOre(world, rand, i, j, k);
        } else {
            room(world, rand, RunicWorld.Room.BOOKSHELF, i, j, k);
            if (RDConfig.allowRoomKeys) { // extra dropper with a key at a random spot on the upper floor
                BlockPos p = new BlockPos(i + rand.nextInt(8) + 3, j + 5, k + rand.nextInt(8) + 2);
                world.setBlockState(p, Blocks.DROPPER.getStateFromMeta(4), 2);
                fillDropper(world, rand, p, 1);
            }
        }
    }

    private static void set(World world, int x, int y, int z, IBlockState state) {
        world.setBlockState(new BlockPos(x, y, z), state, 2);
    }

    private static LegacyChestContent[] loot(RunicWorld.Room room) {
        return switch (room) {
            case BOOKSHELF -> RunicLoot.library;
            case COBBLE -> RunicLoot.main;
            case IRON -> RunicLoot.bars;
            case OBSIDIAN -> RunicLoot.obsidian;
            default -> null;
        };
    }

    /** Places a room from the original layout, then fills its chests, spawners and droppers. */
    static void room(World world, Random rand, RunicWorld.Room room, int i, int j, int k) {
        LegacyClassStructure s = RunicWorld.room(room);
        if (s == null) return;
        List<BlockPos> chests = new ArrayList<>(), spawners = new ArrayList<>(), droppers = new ArrayList<>();
        s.place(world, i, j, k, 2, (w, pos, state) -> {
            Block b = state.getBlock();
            if (b == Blocks.CHEST) chests.add(pos);
            else if (b == Blocks.MOB_SPAWNER) spawners.add(pos);
            else if (b == Blocks.DROPPER) droppers.add(pos);
        });
        LegacyChestContent[] list = loot(room);
        for (BlockPos p : chests) fillChest(world, rand, p, list);
        for (BlockPos p : spawners) {
            TileEntity te = world.getTileEntity(p);
            if (te instanceof TileEntityMobSpawner sp && RDConfig.dungeonMobs.length > 0) {
                String mob = LegacyEntityNames.toModern(RDConfig.dungeonMobs[rand.nextInt(RDConfig.dungeonMobs.length)]);
                sp.getSpawnerBaseLogic().setEntityId(new ResourceLocation(mob));
            }
        }
        for (BlockPos p : droppers) {
            if (RDConfig.allowRoomKeys) fillDropper(world, rand, p, 1);
            else world.setBlockToAir(p);
        }
    }

    private static void fillChest(World world, Random rand, BlockPos p, LegacyChestContent[] list) {
        if (!(world.getTileEntity(p) instanceof TileEntityChest chest)) return;
        for (int n = 0; n < 2; n++) {
            if (RDConfig.useOldChestSystem || list == null || list.length == 0) {
                String[] cats = {"dungeonChest", "mineshaftCorridor", "strongholdCorridor", "strongholdCrossing"};
                LegacyChestGenHooks.fillChest(chest, cats[rand.nextInt(cats.length)], rand);
                return;
            }
            LegacyChestContent.generateChestContents(rand, list, chest, 3 + rand.nextInt(13));
        }
    }

    private static void fillDropper(World world, Random rand, BlockPos p, int keyMeta) {
        if (world.getTileEntity(p) instanceof TileEntityDispenser d)
            d.setInventorySlotContents(rand.nextInt(8), new ItemStack(RunicItems.key, 1, keyMeta));
    }

    /** 1.7 GenOre: stone room with random ores lying on the floor and a key dropper above the centre ore. */
    private static void genOre(World world, Random rand, int i, int j, int k) {
        room(world, rand, RunicWorld.Room.STONE, i, j, k);
        for (int f = rand.nextInt(10) + 5; f > 0; f--) {
            int x = i + 6 + rand.nextInt(6), z = k + 6 + rand.nextInt(6);
            safeSet(world, x, j + 2, z, randomOre(rand));
            if (rand.nextInt(3) == 1) safeSet(world, x, j + 3, z, randomOre(rand));
        }
        Block center = randomOre(rand);
        if (center != null) set(world, i + 7, j + 2, k + 7, center.getDefaultState());
        if (RDConfig.allowRoomKeys) {
            BlockPos p = new BlockPos(i + 7, j + 3, k + 7);
            world.setBlockState(p, Blocks.DROPPER.getDefaultState(), 2);
            fillDropper(world, rand, p, 0);
        }
    }

    private static void safeSet(World world, int x, int y, int z, @Nullable Block block) {
        if (block == null) return;
        if (world.isAirBlock(new BlockPos(x, y, z)) && !world.isAirBlock(new BlockPos(x, y - 1, z))) set(world, x, y, z, block.getDefaultState());
    }

    @Nullable
    static Block randomOre(Random rand) {
        int total = 0;
        for (String s : RDConfig.oreNames) total += weight(s);
        if (total <= 0) return null;
        int r = rand.nextInt(total);
        for (String s : RDConfig.oreNames) {
            if ((r -= weight(s)) < 0) {
                String[] p = s.split(":");
                Block b = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(p[0], p[1]));
                return b == Blocks.AIR ? null : b;
            }
        }
        return null;
    }

    private static int weight(String s) {
        try {
            String[] p = s.split(":");
            return p.length < 3 ? 0 : Math.max(0, Integer.parseInt(p[2].trim()));
        } catch (NumberFormatException e) {
            RunicDungeons.LOG.warn("Bad ore entry {}", s);
            return 0;
        }
    }

    @Override
    public boolean generateStructures(Chunk chunk, int x, int z) {
        return false;
    }

    @Override
    public List<Biome.SpawnListEntry> getPossibleCreatures(EnumCreatureType type, BlockPos pos) {
        return Collections.emptyList();
    }

    @Nullable
    @Override
    public BlockPos getNearestStructurePos(World world, String name, BlockPos pos, boolean findUnexplored) {
        return null;
    }

    @Override
    public void recreateStructures(Chunk chunk, int x, int z) {
    }

    @Override
    public boolean isInsideStructure(World world, String name, BlockPos pos) {
        return false;
    }
}
