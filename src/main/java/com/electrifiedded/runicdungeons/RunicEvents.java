package com.electrifiedded.runicdungeons;

import com.electrifiedded.runicdungeons.block.BlockRunicCircle;
import com.electrifiedded.runicdungeons.block.RunicBlocks;
import com.electrifiedded.runicdungeons.entity.EntityGuardian;
import com.electrifiedded.runicdungeons.item.RunicItems;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/** 1.7 RunicEventHandler: dungeon dimension rules, buffed undead, circle breaking, ore traps. */
public class RunicEvents {
    private static boolean inDungeon(Entity e) {
        return e.dimension == RDConfig.dimId;
    }

    @SubscribeEvent
    public void specialSpawn(LivingSpawnEvent.SpecialSpawn event) {
        EntityLivingBase e = event.getEntityLiving();
        if (!inDungeon(e) || !(e instanceof EntityZombie || e instanceof EntitySkeleton)) return;
        if (e.getRNG().nextInt(100) < RDConfig.strongChance) e.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 999, 1));
        if (e.getRNG().nextInt(100) < RDConfig.speedChance) e.addPotionEffect(new PotionEffect(MobEffects.SPEED, 999, 1));
    }

    @SubscribeEvent
    public void checkSpawn(LivingSpawnEvent.CheckSpawn event) {
        EntityLivingBase e = event.getEntityLiving();
        if (e instanceof EntityGuardian && !inDungeon(e)) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (!inDungeon(e)) return;
        if (e.posY > 4.0 + RDConfig.baseY) {
            event.setResult(Event.Result.DENY);
            return;
        }
        // 1.7 setSkeletonType(1): 1.12 wither skeletons are their own entity, so swap it in
        if (e instanceof EntitySkeleton && RDConfig.witherSkeletonChance > 0 && e.getRNG().nextInt(100) < RDConfig.witherSkeletonChance) {
            World w = event.getWorld();
            EntityWitherSkeleton ws = new EntityWitherSkeleton(w);
            ws.setLocationAndAngles(e.posX, e.posY, e.posZ, e.rotationYaw, 0);
            ws.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, new ItemStack(Items.STONE_SWORD));
            if (ws.getCanSpawnHere() && ws.isNotColliding()) {
                w.spawnEntity(ws);
                event.setResult(Event.Result.DENY);
            }
        }
    }

    @SubscribeEvent
    public void joinWorld(EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityPlayer p && Loader.isModLoaded("baubles")
                && com.electrifiedded.runicdungeons.compat.BaublesItems.wearsFlyBelt(p))
            p.capabilities.allowFlying = true;
    }

    @SubscribeEvent
    public void bonemeal(BonemealEvent event) {
        if (event.getEntityPlayer() != null && inDungeon(event.getEntityPlayer())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void drops(LivingDropsEvent event) {
        EntityLivingBase e = event.getEntityLiving();
        if (e instanceof EntityWither && inDungeon(e) && event.getSource().getTrueSource() instanceof EntityPlayer)
            event.getDrops().add(new EntityItem(e.world, e.posX, e.posY, e.posZ, new ItemStack(RunicItems.key)));
    }

    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer p = event.player;
        if (event.phase != TickEvent.Phase.END || p.world.isRemote || !inDungeon(p) || p.capabilities.isCreativeMode) return;
        if ((p.posY > 9.0 + RDConfig.baseY || p.posY <= 0.0) && !RDConfig.allowTop) p.setPositionAndUpdate(7.5, 4.0 + RDConfig.baseY, 7.5);
        if (!RDConfig.allowFlight && p.capabilities.isFlying) {
            p.capabilities.isFlying = false;
            p.sendPlayerAbilities();
        }
    }

    @SubscribeEvent
    public void enderTeleport(EnderTeleportEvent event) {
        if (inDungeon(event.getEntityLiving())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void blockBreak(BlockEvent.BreakEvent event) {
        Block b = event.getState().getBlock();
        World world = event.getWorld();
        EntityPlayer player = event.getPlayer();
        BlockPos pos = event.getPos();
        if (b instanceof BlockRunicCircle circle) {
            if (inDungeon(player)) {
                if (!player.capabilities.isCreativeMode) event.setCanceled(true);
            } else {
                restoreFrame(world, pos.getX(), pos.getY() - 1, pos.getZ(), circle.size);
            }
            return;
        }
        if (inDungeon(player) && b.getTranslationKey().toLowerCase(java.util.Locale.ROOT).contains("ore")
                && world.rand.nextInt(100) < RDConfig.explosionOreChance)
            world.createExplosion(null, pos.getX(), pos.getY(), pos.getZ(), 2.0F, true);
    }

    /** Puts the stone brick frame (chiseled inside) back and drops the Magical Staff. */
    private static void restoreFrame(World world, int i, int j, int k, int size) {
        for (int a = 0; a < size; a++)
            for (int c = 0; c < size; c++) {
                boolean inner = a > 0 && c > 0 && a < size - 1 && c < size - 1;
                world.setBlockState(new BlockPos(i + a, j, k + c), Blocks.STONEBRICK.getStateFromMeta(inner ? 3 : 0), 2);
            }
        world.spawnEntity(new EntityItem(world, i, j + 1, k, new ItemStack(RunicItems.magicalStaff)));
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.register(new RunicEvents());
    }
}
