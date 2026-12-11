package com.electrifiedded.runicdungeons.entity;

import com.electrifiedded.archaiclib.legacy.world.LegacyParticles;
import com.electrifiedded.runicdungeons.RDConfig;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIMoveTowardsTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;

/** Dungeon Guardian: iron golem-like mini boss woken at a guardian altar; hits harder the more players are around. */
public class EntityGuardian extends EntityGolem {
    private int attackTimer;

    public EntityGuardian(World world) {
        super(world);
        setSize(1.4F, 2.9F);
        setHealth(200.0F);
        experienceValue = 50;
    }

    @Override
    protected void initEntityAI() {
        tasks.addTask(1, new EntityAIAttackMelee(this, 1.0, true));
        tasks.addTask(2, new EntityAIMoveTowardsTarget(this, 0.9, 32.0F));
        tasks.addTask(3, new EntityAIWander(this, 0.6));
        tasks.addTask(4, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
        targetTasks.addTask(5, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
        targetTasks.addTask(6, new EntityAIHurtByTarget(this, false));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(420.0);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.25);
        getAttributeMap().registerAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(6.0);
        getEntityAttribute(SharedMonsterAttributes.ARMOR).setBaseValue(4.0);
    }

    @Override
    protected int decreaseAirSupply(int air) {
        return air;
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (attackTimer > 0) attackTimer--;
        if (motionX * motionX + motionZ * motionZ > 2.5E-7 && rand.nextInt(5) == 0) {
            BlockPos p = new BlockPos(MathHelper.floor(posX), MathHelper.floor(posY - 0.2), MathHelper.floor(posZ));
            IBlockState s = world.getBlockState(p);
            if (s.getMaterial() != Material.AIR)
                world.spawnParticle(EnumParticleTypes.BLOCK_CRACK, posX + (rand.nextFloat() - 0.5) * width, getEntityBoundingBox().minY + 0.1,
                        posZ + (rand.nextFloat() - 0.5) * width, 4.0 * (rand.nextFloat() - 0.5), 0.5, (rand.nextFloat() - 0.5) * 4.0, Block.getStateId(s));
        }
    }

    @Override
    public boolean canAttackClass(Class<? extends net.minecraft.entity.EntityLivingBase> cls) {
        return true;
    }

    @Override
    public boolean attackEntityAsMob(Entity target) {
        attackTimer = 20;
        world.setEntityState(this, (byte) 4);
        float multiplier = switch (world.getDifficulty()) {
            case PEACEFUL -> 0.0F;
            case EASY -> 0.5F;
            case NORMAL -> 1.0F;
            case HARD -> 1.5F;
        };
        List<EntityPlayer> players = world.getEntitiesWithinAABB(EntityPlayer.class, getEntityBoundingBox().grow(50.0, 100.0, 50.0));
        multiplier *= players.size() * 0.75F;
        boolean hit = target.attackEntityFrom(DamageSource.causeMobDamage(this), rand.nextInt(7) * multiplier);
        if (hit) target.motionY += 0.4;
        playSound(SoundEvents.ENTITY_IRONGOLEM_ATTACK, 1.0F, 1.0F);
        return hit;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void handleStatusUpdate(byte id) {
        if (id == 4) attackTimer = 20;
        else super.handleStatusUpdate(id);
    }

    @SideOnly(Side.CLIENT)
    public int getAttackTimer() {
        return attackTimer;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_IRONGOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_IRONGOLEM_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, Block block) {
        playSound(SoundEvents.ENTITY_IRONGOLEM_STEP, 1.0F, 1.0F);
        world.spawnParticle(EnumParticleTypes.BLOCK_CRACK, posX + (rand.nextFloat() - 0.5) * width, getEntityBoundingBox().minY + 0.1,
                posZ + (rand.nextFloat() - 0.5) * width, 4.0 * (rand.nextFloat() - 0.5), 0.5, (rand.nextFloat() - 0.5) * 4.0,
                Block.getStateId(world.getBlockState(pos)));
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }

    @Override
    protected void dropFewItems(boolean recentlyHit, int looting) {
        if (dimension == RDConfig.dimId) dropItem(RunicItems.key, 1);
        if (RunicBlocks.survivalBricks != null) dropItem(Item.getItemFromBlock(RunicBlocks.survivalBricks), rand.nextInt(64));
        List<Item> drops = new ArrayList<>();
        for (Object o : new Object[]{RunicItems.rider, RunicItems.stacker, RunicItems.trapRemover, RunicItems.magicChalk, RunicBlocks.chaoticSand,
                RunicBlocks.witherBricks, RunicBlocks.survivalLamp, RunicBlocks.witherGlass}) {
            if (o instanceof Item i) drops.add(i);
            else if (o instanceof Block b) drops.add(Item.getItemFromBlock(b));
        }
        if (drops.isEmpty()) return;
        int n = rand.nextInt(4) + 1;
        for (int k = 0; k < n; k++) dropItem(drops.get(rand.nextInt(drops.size())), 1);
    }
}
