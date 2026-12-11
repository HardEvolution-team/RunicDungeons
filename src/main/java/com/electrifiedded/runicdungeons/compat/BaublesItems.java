package com.electrifiedded.runicdungeons.compat;

import baubles.api.BaubleType;
import baubles.api.BaublesApi;
import baubles.api.IBauble;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.item.ItemRunic;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;

/** Baubles items (amulets and belts), only loaded when Baubles is installed. */
public final class BaublesItems {
    private BaublesItems() {}

    public static void init() {
        if (RDConfig.allowAmuletSpeed) RunicItems.amuletSpeed = amulet(MobEffects.SPEED, "amuletSpeed", "amulet.descSpeed");
        if (RDConfig.allowAmuletHaste) RunicItems.amuletHaste = amulet(MobEffects.HASTE, "amuletHaste", "amulet.descHaste");
        if (RDConfig.allowAmuletStrong) RunicItems.amuletStrong = amulet(MobEffects.STRENGTH, "amuletStrong", "amulet.descStrong");
        if (RDConfig.allowAmuletJump) RunicItems.amuletJump = amulet(MobEffects.JUMP_BOOST, "amuletJump", "amulet.descJump");
        if (RDConfig.allowAmuletRegen) RunicItems.amuletRegen = amulet(MobEffects.REGENERATION, "amuletRegen", "amulet.descRegen");
        if (RDConfig.allowAmuletResist) RunicItems.amuletResist = amulet(MobEffects.RESISTANCE, "amuletResist", "amulet.descResist");
        if (RDConfig.allowAmuletFResist) RunicItems.amuletFResist = amulet(MobEffects.FIRE_RESISTANCE, "amuletFResist", "amulet.descFResist");
        if (RDConfig.allowAmuletBreath) RunicItems.amuletBreath = amulet(MobEffects.WATER_BREATHING, "amuletBreath", "amulet.descBreath");
        if (RDConfig.allowAmuletNVision) RunicItems.amuletNVision = amulet(MobEffects.NIGHT_VISION, "amuletNVision", "amulet.descNVision");
        if (RDConfig.allowBeltArrow) RunicItems.beltArrow = RunicItems.reg(new ArrowBelt(), "beltArrow");
        if (RDConfig.allowBeltFly) RunicItems.beltFly = RunicItems.reg(new FlyingBelt(), "flyBelt");
        if (RDConfig.allowBasicBelt) RunicItems.basicBelt = RunicItems.reg(new ItemRunic("basicBelt", false), "generic");
        if (RDConfig.allowAdvancedBelt) RunicItems.advancedBelt = RunicItems.reg(new ItemRunic("advancedBelt", true), "generic");
    }

    private static ItemRunic amulet(Potion potion, String name, String desc) {
        return (ItemRunic) RunicItems.reg(new Amulet(potion, name, desc), name);
    }

    /** Keeps its potion effect on the wearer. */
    static final class Amulet extends ItemRunic implements IBauble {
        private final Potion potion;
        private final String desc;

        Amulet(Potion potion, String name, String desc) {
            super(name, true);
            this.potion = potion;
            this.desc = desc;
            setMaxStackSize(1);
        }

        @Override
        public BaubleType getBaubleType(ItemStack stack) {
            return BaubleType.AMULET;
        }

        @Override
        public void onWornTick(ItemStack stack, EntityLivingBase player) {
            if (player.getActivePotionEffect(potion) != null) player.removePotionEffect(potion);
            player.addPotionEffect(new PotionEffect(potion, 416, stack.getCount() - 1, true, true));
        }

        @Override
        public void onUnequipped(ItemStack stack, EntityLivingBase player) {
            if (player.getActivePotionEffect(potion) != null) player.removePotionEffect(potion);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public void addInformationLegacy(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advanced) {
            String s = I18n.format(desc);
            if (!s.isEmpty() && !s.equals(desc)) tooltip.add(s);
        }
    }

    /** Pulls arrows out of the wearer (sometimes dropping them) and gives full knockback resistance. */
    static final class ArrowBelt extends ItemRunic implements IBauble {
        ArrowBelt() {
            super("beltArrow", false);
            setMaxStackSize(1);
        }

        @Override
        public BaubleType getBaubleType(ItemStack stack) {
            return BaubleType.BELT;
        }

        @Override
        public void onWornTick(ItemStack stack, EntityLivingBase player) {
            if (player.getArrowCountInEntity() < 1) return;
            if (!player.world.isRemote && player.getRNG().nextInt(5) == 3)
                player.world.spawnEntity(new EntityItem(player.world, player.posX, player.posY, player.posZ, new ItemStack(Items.ARROW)));
            player.setArrowCountInEntity(player.getArrowCountInEntity() - 1);
        }

        @Override
        public void onEquipped(ItemStack stack, EntityLivingBase player) {
            player.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(1.0);
        }

        @Override
        public void onUnequipped(ItemStack stack, EntityLivingBase player) {
            player.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(0.0);
        }
    }

    /** Lets the wearer fly. */
    static final class FlyingBelt extends ItemRunic implements IBauble {
        FlyingBelt() {
            super("flyBelt", false);
            setMaxStackSize(1);
        }

        @Override
        public BaubleType getBaubleType(ItemStack stack) {
            return BaubleType.BELT;
        }

        @Override
        public void onWornTick(ItemStack stack, EntityLivingBase entity) {
            if (entity instanceof EntityPlayer p && !p.capabilities.allowFlying) {
                p.capabilities.allowFlying = true;
                if (!p.world.isRemote) p.sendPlayerAbilities();
            }
        }

        @Override
        public void onEquipped(ItemStack stack, EntityLivingBase entity) {
            onWornTick(stack, entity);
        }

        @Override
        public void onUnequipped(ItemStack stack, EntityLivingBase entity) {
            if (!(entity instanceof EntityPlayer p) || p.isCreative() || p.isSpectator()) return;
            p.capabilities.allowFlying = false;
            p.capabilities.isFlying = false;
            if (!p.world.isRemote) p.sendPlayerAbilities();
        }
    }

    /** 1.7 fixFly: flight comes back after relog / dimension change while the belt is worn. */
    public static boolean wearsFlyBelt(EntityPlayer player) {
        return RunicItems.beltFly != null && BaublesApi.isBaubleEquipped(player, RunicItems.beltFly) >= 0;
    }
}
