package com.electrifiedded.runicdungeons.block;

import com.electrifiedded.archaiclib.legacy.registry.LegacyGameRegistry;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.RunicDungeons;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

/**
 * All blocks. Translation keys are the 1.7 unlocalized names; registry names are their lower-cased form.
 * Blocks turned off in the config stay null like in 1.7.
 */
public final class RunicBlocks {
    private RunicBlocks() {}

    static final String[] BRICK_NAMES = {"brickPlain", "brickMossy", "brickCracked", "brickRunePlain", "brickRuneMossy", "brickRuneCracked"};
    static final String[] WITHER_BRICK_NAMES = {"witherBrickPlain", "witherBrickMossy", "witherBrickCracked", "witherBrickRunePlain", "witherBrickRuneMossy", "witherBrickRuneCracked"};
    static final String[] DEMONIC_NAMES = {"brickPlain", "brickRunic"};

    public static Block bricks, runicLamp, runicPillar, demonicBricks, survivalBricks, survivalLamp, survivalPillar, survivalDemonicBricks,
            runicGlass, obsidianBricks, obsidianGlass, keystone, corridorKeystone, runicSpawner, runicCircle, smallCircle, largeCircle,
            runicPortal, spikeTrap, chaoticSand, witherGlass, witherBricks, compressedObsidian, ancientBookshelf, rottingSlab, rottingLadder,
            runicSteelStorage;

    private static String[] tex(String[] names, boolean alt) {
        String[] r = new String[names.length];
        for (int i = 0; i < names.length; i++) r[i] = RDConfig.alt(names[i], alt);
        return r;
    }

    public static void init() {
        CreativeTabs tab = RunicDungeons.TAB;
        String[] plainBricks = {"runicdungeons:plain_brick", "runicdungeons:mossy_brick", "runicdungeons:cracked_brick",
                "runicdungeons:runeplain_brick", "runicdungeons:runemossy_brick", "runicdungeons:runecracked_brick"};

        bricks = meta(new BlockRunic(Material.GROUND).dungeon().named("runicBrick", tex(RDConfig.brickIcons, false)[0])
                .metas(tex(RDConfig.brickIcons, RDConfig.altBricks)).tab(tab), BRICK_NAMES);
        ((BlockRunic) bricks).setStepSound(SoundType.STONE);
        runicLamp = plain(new BlockRunicClear(Material.GLASS).dungeon().named("runicLamp", RDConfig.alt(RDConfig.lampTexture, RDConfig.altLamp)).light(1.0F).tab(tab));
        ((BlockRunic) runicLamp).setStepSound(SoundType.GLASS);
        String[] pillar = tex(RDConfig.pillarIcons, RDConfig.altPillars);
        BlockRunic p = new BlockRunicPillar(pillar);
        p.named("runicPillar", null).tab(tab);
        p.setBlockUnbreakable();
        p.setResistance(6000000.0F);
        runicPillar = plain(p);
        if (RDConfig.allowDemonicBricks)
            demonicBricks = meta(new BlockRunic(Material.ROCK).dungeon().named("demonicBrick", "minecraft:nether_brick")
                    .metas("runicdungeons:demonic_brick_plain", "runicdungeons:demonic_brick_runes").tab(tab), DEMONIC_NAMES);
        if (RDConfig.allowSurvivalBricks)
            survivalBricks = meta(new BlockRunic(Material.ROCK).named("survivalRunicBrick", "minecraft:stonebrick")
                    .metas(tex(plainBricks, RDConfig.altSurvivalBricks)).stats(1.5F, 10.0F).tool("pickaxe", 1).tab(tab), BRICK_NAMES);
        if (RDConfig.allowSurvivalLamp)
            survivalLamp = plain(new BlockRunicClear(Material.GLASS).named("survivalRunicLamp", "runicdungeons:rune_lamp")
                    .stats(1.5F, 10.0F).tool("pickaxe", 1).light(1.0F).tab(tab));
        if (RDConfig.allowSurvivalPillar) {
            BlockRunic sp = new BlockRunicPillar(new String[]{"runicdungeons:pillarTop", "runicdungeons:pillarNoneSide", "runicdungeons:pillarTopSide",
                    "runicdungeons:pillarBottomSide", "runicdungeons:pillarNormalSide"});
            survivalPillar = plain(sp.named("survivalRunicPillar", null).stats(1.5F, 10.0F).tool("pickaxe", 1).tab(tab));
        }
        if (RDConfig.allowSurvivalDemonicBricks)
            survivalDemonicBricks = meta(new BlockRunic(Material.ROCK).named("survivalDemonicBrick", "minecraft:nether_brick")
                    .metas("runicdungeons:demonic_brick_plain", "runicdungeons:demonic_brick_runes").stats(1.5F, 12.0F).tool("pickaxe", 1).tab(tab), DEMONIC_NAMES);
        if (RDConfig.allowRunicGlass)
            runicGlass = plain(new BlockRunicGlass("runicdungeons:runic_glass_", b -> b == RunicBlocks.runicGlass).named("runicGlass", null).stats(0.5F, 0).tab(tab));
        if (RDConfig.allowObsidianBricks)
            obsidianBricks = meta(new BlockRunic(Material.ROCK).named("obsidianRunicBrick", "minecraft:stonebrick")
                    .metas(plainBricks).stats(8.0F, 16.0F).tab(tab), BRICK_NAMES);
        if (RDConfig.allowObsidianGlass)
            obsidianGlass = plain(new BlockRunicGlass("runicdungeons:runic_glass_", b -> b == RunicBlocks.runicGlass || b == RunicBlocks.obsidianGlass)
                    .named("runicObsidianGlass", null).stats(8.0F, 0).tab(tab));

        keystone = plain(new BlockKeystone().named("runicKeyhole", RDConfig.alt(RDConfig.keystoneTexture, RDConfig.altKeystone)));
        runicSpawner = plain(new BlockRunicSpawner().named("runeSpawner", "runicdungeons:altar").tab(CreativeTabs.SEARCH));
        runicCircle = plain(new BlockRunicCircle(4).named("runicCircle", "runicdungeons:circle"));
        smallCircle = plain(new BlockRunicCircle(3).named("runicCircleSmall", "runicdungeons:circle_3"));
        largeCircle = plain(new BlockRunicCircle(5).named("runicCircleLarge", "runicdungeons:circle_5"));
        runicPortal = plain(new BlockRunicPortal().named("runicPortal", "runicdungeons:portal").tab(tab));
        spikeTrap = plain(new BlockSpikeTrap().named("spikeTrap", RDConfig.alt(RDConfig.spikeTrapTexture, RDConfig.altSpikeTrap)).tab(tab));
        if (RDConfig.allowWitherGlass) {
            BlockRunic wg = new BlockRunicGlass("runicdungeons:wither_glass_", b -> b == RunicBlocks.witherGlass).named("witherRunicGlass", null).stats(5.0F, 0).tab(tab);
            wg.setResistance(6000000.0F);
            wg.explosionProof = wg.mobProof = true;
            witherGlass = plain(wg);
        }
        if (RDConfig.allowWitherBricks) {
            BlockRunic wb = new BlockRunic(Material.ROCK).named("witherRunicBrick", "minecraft:stonebrick")
                    .metas("runicdungeons:wither_plain_brick", "runicdungeons:wither_mossy_brick", "runicdungeons:wither_cracked_brick",
                            "runicdungeons:wither_runeplain_brick", "runicdungeons:wither_runemossy_brick", "runicdungeons:wither_runecracked_brick")
                    .stats(8.0F, 0).tab(tab);
            wb.setResistance(6000000.0F);
            wb.explosionProof = wb.mobProof = true;
            witherBricks = meta(wb, WITHER_BRICK_NAMES);
        }
        if (RDConfig.allowChaoticSand) {
            BlockChaoticSand cs = new BlockChaoticSand();
            cs.setTranslationKey("chaoticSand");
            cs.setBlockTextureName("runicdungeons:chaotic_sand");
            cs.setHardness(0.7816F);
            cs.setResistance(12.0F);
            cs.setHarvestLevel("shovel", 1);
            cs.setCreativeTab(tab);
            chaoticSand = plain(cs);
        }
        if (RDConfig.allowCompressedObsidian)
            compressedObsidian = plain(new BlockRunic(Material.ROCK).named("compressedObsidian", "runicdungeons:compressedObsidian")
                    .stats(16.0F, 32.0F).tool("pickaxe", 3).tab(CreativeTabs.BUILDING_BLOCKS));
        ancientBookshelf = plain(new BlockAncientBookshelf().named("ancientBookshelf", "runicdungeons:bookshelf").stats(10.0F, 1.5F).tool("axe", 1).tab(tab));
        rottingSlab = plain(new BlockRotting(false).named("rottingSlab", "runicdungeons:bookshelf_top").stats(1.0F, 1.0F).tab(tab));
        rottingLadder = plain(new BlockRotting(true).named("rottingLadder", "runicdungeons:rotting_ladder").stats(1.0F, 1.0F));
        BlockRunic steel = new BlockRunic(Material.IRON).named("runicSteelBlock", "runicdungeons:runicSteelBlock").stats(2.0F, 2.5F).tab(tab);
        steel.setSoundType(SoundType.METAL);
        runicSteelStorage = plain(steel);
        corridorKeystone = plain(new BlockKeystone().named("corridorKeyhole", RDConfig.alt(RDConfig.keystoneTexture, RDConfig.altKeystone)));

        if (runicGlass != null) OreDictionary.registerOre("blockGlass", runicGlass);
        if (compressedObsidian != null) OreDictionary.registerOre("compressedObsidian", compressedObsidian);
        OreDictionary.registerOre("blockRunicSteel", runicSteelStorage);
    }

    private static String reg(Block b) {
        return b.getTranslationKey().substring(5).toLowerCase(java.util.Locale.ROOT); // "tile.runicBrick" -> runicbrick
    }

    private static Block plain(Block b) {
        return LegacyGameRegistry.registerBlock(b, reg(b));
    }

    private static Block meta(Block b, String[] names) {
        return LegacyGameRegistry.registerBlock(b, new ItemBlockNamed(b, names), reg(b));
    }

    /** "boots" config entries -> items (after all mods registered their items). */
    public static void resolveBoots() {
        BlockSpikeTrap.BOOTS.clear();
        for (String s : RDConfig.boots) {
            if (s.toLowerCase(java.util.Locale.ROOT).contains("all")) {
                BlockSpikeTrap.allBoots = true;
                continue;
            }
            Item i = ForgeRegistries.ITEMS.getValue(new ResourceLocation(s.trim()));
            if (i != null) BlockSpikeTrap.BOOTS.add(i);
            else RunicDungeons.LOG.warn("Spike trap boots: unknown item {}", s);
        }
    }
}
