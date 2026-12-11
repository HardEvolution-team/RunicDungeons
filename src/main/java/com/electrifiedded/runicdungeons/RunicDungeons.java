package com.electrifiedded.runicdungeons;

import com.electrifiedded.archaiclib.original.OriginalModAssets;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import com.electrifiedded.runicdungeons.command.CommandDungeonScore;
import com.electrifiedded.runicdungeons.ench.RunicEnchantments;
import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import com.electrifiedded.runicdungeons.item.RunicItems;
import com.electrifiedded.runicdungeons.world.RunicWorld;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Reference.MOD_ID, name = Reference.MOD_NAME, version = Reference.VERSION, acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:archaiclib@[1.64.0,);after:baubles")
public class RunicDungeons {
    public static final String MODID = Reference.MOD_ID;
    public static final String ORIGINAL_NAME = "RunicDungeons-1.1.7b.jar - Runic Dungeons v1.1.7b for 1.7.10 (by MrComputerGhost)";
    public static final String ORIGINAL_URL = "https://www.curseforge.com/minecraft/mc-mods/runic-dungeons/files/2310826";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @Mod.Instance(MODID)
    public static RunicDungeons instance;

    @SidedProxy(clientSide = "com.electrifiedded.runicdungeons.client.ClientProxy", serverSide = "com.electrifiedded.runicdungeons.CommonProxy")
    public static CommonProxy proxy;

    public static final CreativeTabs TAB = new CreativeTabs(MODID) {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(RunicItems.key);
        }
    };

    public RunicDungeons() {
        // textures and room layouts of the original jar (ARR) - never shipped in our jar
        OriginalModAssets.require(MODID, MODID, ORIGINAL_NAME, ORIGINAL_URL, MODID);
        OriginalModAssets.hide(MODID, "lang/en_US.lang"); // our own en_us.lang has the texts
        OriginalModAssets.hide(MODID, "lang/en_us.lang");
    }

    @EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        RDConfig.load(e.getModConfigurationDirectory());
        RunicBlocks.init();
        RunicItems.init();
        RunicEnchantments.init();
        RunicWorld.preInit();
        EntityRegistry.registerModEntity(new ResourceLocation(MODID, "guardian"), EntityGuardian.class, MODID + ".Guardian", 0, this, 40, 3, true, 0x4b4b4b, 0x6fd3ff);
        MinecraftForge.EVENT_BUS.register(new RunicEvents());
        proxy.preInit();
    }

    @EventHandler
    public void init(FMLInitializationEvent e) {
        for (int i = 0; i <= 3; i++)
            if (RunicBlocks.survivalBricks != null) OreDictionary.registerOre("stonebrick", new ItemStack(RunicBlocks.survivalBricks, 1, i));
        RunicRecipes.register();
        RunicLoot.init();
        RunicWorld.init();
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent e) {
        RunicBlocks.resolveBoots();
        RunicLoot.resolve();
    }

    @EventHandler
    public void serverStart(FMLServerStartingEvent e) {
        e.registerServerCommand(new CommandDungeonScore(false));
        e.registerServerCommand(new CommandDungeonScore(true));
    }
}
