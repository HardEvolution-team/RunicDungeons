package com.electrifiedded.runicdungeons.client;

import com.electrifiedded.archaiclib.legacy.client.LegacyItemIcons;
import com.electrifiedded.runicdungeons.CommonProxy;
import com.electrifiedded.runicdungeons.RunicDungeons;
import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        LegacyItemIcons.bakeAll(RunicDungeons.MODID, RunicItems.TEXTURES);
        RenderingRegistry.registerEntityRenderingHandler(EntityGuardian.class, RenderGuardian::new);
    }
}
