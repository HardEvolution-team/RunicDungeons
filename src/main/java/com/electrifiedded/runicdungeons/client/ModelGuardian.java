package com.electrifiedded.runicdungeons.client;

import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

/** Big golem: head, wide body with a waist, long arms swinging on attack, two legs (128x128 skin). */
public class ModelGuardian extends ModelBase {
    private final ModelRenderer head, body, rightArm, leftArm, leftLeg, rightLeg;

    public ModelGuardian() {
        float g = 0.6F, y0 = -11.0F;
        textureWidth = textureHeight = 128;
        head = new ModelRenderer(this).setTextureSize(128, 128);
        head.setRotationPoint(0, y0, -2);
        head.setTextureOffset(0, 0).addBox(-4, -12, -5.5F, 8, 10, 8, g);
        body = new ModelRenderer(this).setTextureSize(128, 128);
        body.setRotationPoint(0, y0, 0);
        body.setTextureOffset(0, 40).addBox(-9, -2, -6, 18, 12, 11, g);
        body.setTextureOffset(0, 70).addBox(-4.5F, 10, -3, 9, 5, 6, g + 0.5F);
        rightArm = new ModelRenderer(this).setTextureSize(128, 128);
        rightArm.setRotationPoint(0, -7, 0);
        rightArm.setTextureOffset(60, 21).addBox(-13, -2.5F, -3, 4, 30, 6, g);
        leftArm = new ModelRenderer(this).setTextureSize(128, 128);
        leftArm.setRotationPoint(0, -7, 0);
        leftArm.setTextureOffset(60, 58).addBox(9, -2.5F, -3, 4, 30, 6, g);
        leftLeg = new ModelRenderer(this, 0, 22).setTextureSize(128, 128);
        leftLeg.setRotationPoint(-4, 18 + y0, 0);
        leftLeg.setTextureOffset(37, 0).addBox(-3.5F, -3, -3, 6, 16, 5, g);
        rightLeg = new ModelRenderer(this, 0, 22).setTextureSize(128, 128);
        rightLeg.mirror = true;
        rightLeg.setTextureOffset(60, 0).setRotationPoint(5, 18 + y0, 0);
        rightLeg.addBox(-3.5F, -3, -3, 6, 16, 5, g);
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbAmount, float age, float yaw, float pitch, float scale) {
        setRotationAngles(limbSwing, limbAmount, age, yaw, pitch, scale, entity);
        head.render(scale);
        body.render(scale);
        leftLeg.render(scale);
        rightLeg.render(scale);
        rightArm.render(scale);
        leftArm.render(scale);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbAmount, float age, float yaw, float pitch, float scale, Entity entity) {
        head.rotateAngleY = yaw * 0.017453292F;
        head.rotateAngleX = pitch * 0.017453292F;
        leftLeg.rotateAngleX = -1.5F * tri(limbSwing, 13.0F) * limbAmount;
        rightLeg.rotateAngleX = 1.5F * tri(limbSwing, 13.0F) * limbAmount;
        leftLeg.rotateAngleY = rightLeg.rotateAngleY = 0;
    }

    @Override
    public void setLivingAnimations(EntityLivingBase entity, float limbSwing, float limbAmount, float partial) {
        int t = ((EntityGuardian) entity).getAttackTimer();
        if (t > 0) {
            rightArm.rotateAngleX = leftArm.rotateAngleX = -2.0F + 1.5F * tri(t - partial, 10.0F);
        } else {
            rightArm.rotateAngleX = (-0.2F + 1.5F * tri(limbSwing, 13.0F)) * limbAmount;
            leftArm.rotateAngleX = (-0.2F - 1.5F * tri(limbSwing, 13.0F)) * limbAmount;
        }
    }

    /** Triangle wave in -1..1 with the given period. */
    private static float tri(float v, float period) {
        return (Math.abs(v % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
    }
}
