package com.electrifiedded.runicdungeons.ench;

import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.RunicDungeons;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.Random;

/** Thorns-like armour enchantments (poison, knockback, fire) and Magic Resistance. */
public final class RunicEnchantments {
    private RunicEnchantments() {}

    private static final EntityEquipmentSlot[] ARMOR = {EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET};

    public static Enchantment poisonThorns, knockbackThorns, fireThorns, magicResist;

    public static void init() {
        if (RDConfig.enablePoisonThorns) poisonThorns = reg(new Retaliate(Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_LEGS, 1, 0, 50, Kind.POISON), "poisonThorns");
        if (RDConfig.enableKnockbackThorns) knockbackThorns = reg(new Retaliate(Enchantment.Rarity.RARE, EnumEnchantmentType.ARMOR_FEET, 4, -1, 50, Kind.KNOCKBACK), "knockbackThorns");
        if (RDConfig.enableFireThorns) fireThorns = reg(new Retaliate(Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_HEAD, 3, 0, 30, Kind.FIRE), "fireThorns");
        if (RDConfig.enableMagicResist) magicResist = reg(new MagicResist(), "magicProtection");
    }

    private static Enchantment reg(Enchantment e, String name) {
        e.setName(name);
        e.setRegistryName(new ResourceLocation(RunicDungeons.MODID, name.toLowerCase(java.util.Locale.ROOT)));
        ForgeRegistries.ENCHANTMENTS.register(e);
        return e;
    }

    enum Kind { POISON, KNOCKBACK, FIRE }

    /** 15% per level to strike back at a living attacker; wears the enchanted armour piece 3 (hit) or 1 (miss). */
    static final class Retaliate extends Enchantment {
        private final int maxLevel, minShift, range;
        private final Kind kind;

        Retaliate(Rarity rarity, EnumEnchantmentType type, int maxLevel, int minShift, int range, Kind kind) {
            super(rarity, type, ARMOR);
            this.maxLevel = maxLevel;
            this.minShift = minShift;
            this.range = range;
            this.kind = kind;
        }

        @Override
        public int getMinEnchantability(int level) {
            return 10 + 20 * (level - 1 + minShift);
        }

        @Override
        public int getMaxEnchantability(int level) {
            return super.getMinEnchantability(level) + range;
        }

        @Override
        public int getMaxLevel() {
            return maxLevel;
        }

        @Override
        public boolean canApply(ItemStack stack) {
            return stack.getItem() instanceof ItemArmor || super.canApply(stack);
        }

        @Override
        public void onUserHurt(EntityLivingBase wearer, Entity attacker, int level) {
            Random random = wearer.getRNG();
            ItemStack piece = EnchantmentHelper.getEnchantedItem(this, wearer);
            if (level > 0 && random.nextFloat() < 0.15F * level) {
                if (attacker instanceof EntityLivingBase living) {
                    switch (kind) {
                        case POISON -> living.addPotionEffect(new PotionEffect(MobEffects.POISON, 15, 4 * level, true, true));
                        case KNOCKBACK -> living.knockBack(wearer, 0.4F, 5.0 * level, -5.0 * level); // 1.7 knockBack(e, dmg, x, z) used a fixed 0.4 strength
                        case FIRE -> living.setFire(15 * level);
                    }
                    if (!piece.isEmpty()) piece.damageItem(3, wearer);
                }
            } else if (!piece.isEmpty()) {
                piece.damageItem(1, wearer);
            }
        }
    }

    /** Protection against magic damage; does not stack with the vanilla protections. */
    static final class MagicResist extends Enchantment {
        MagicResist() {
            super(Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_CHEST, ARMOR);
        }

        @Override
        public int getMinEnchantability(int level) {
            return 10 + 20 * (level - 1);
        }

        @Override
        public int getMaxEnchantability(int level) {
            return super.getMinEnchantability(level) + 40;
        }

        @Override
        public int getMaxLevel() {
            return 4;
        }

        @Override
        public boolean canApply(ItemStack stack) {
            return stack.getItem() instanceof ItemArmor || super.canApply(stack);
        }

        @Override
        protected boolean canApplyTogether(Enchantment other) {
            return !(other instanceof EnchantmentProtection) && super.canApplyTogether(other);
        }

        @Override
        public int calcModifierDamage(int level, DamageSource source) {
            if (source.canHarmInCreative()) return 0;
            float f = (6 + level * level) / 3.0F;
            return source.isMagicDamage() ? MathHelper.floor(f * 0.5F) : 1;
        }
    }
}
