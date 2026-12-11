package com.electrifiedded.runicdungeons.client;

import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderGuardian extends RenderLiving<EntityGuardian> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("runicdungeons", "textures/entity/guardian.png");

    public RenderGuardian(RenderManager manager) {
        super(manager, new ModelGuardian(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityGuardian entity) {
        return TEXTURE;
    }

    @Override
    protected void applyRotations(EntityGuardian e, float age, float yaw, float partial) {
        super.applyRotations(e, age, yaw, partial);
        if (e.limbSwingAmount >= 0.01) { // body sway while walking (1.7 iron golem style)
            float period = 13.0F;
            float f = e.limbSwing - e.limbSwingAmount * (1.0F - partial) + 6.0F;
            float w = (Math.abs(f % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
            GlStateManager.rotate(6.5F * w, 0, 0, 1);
        }
    }
}
