package com.kaci.silverandcinder.entity;

import com.kaci.silverandcinder.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.advancements.Advancement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import com.kaci.silverandcinder.block.ExplosiveBarrelBlock;

public class PrimedExplosiveBarrel extends PrimedTnt {
    private float power = 4f;

    public PrimedExplosiveBarrel(EntityType<? extends PrimedTnt> type, Level level) {
        super(type, level);
    }

    public PrimedExplosiveBarrel(Level level, BlockPos pos, float power) {
        this(ModEntities.EXPLOSIVE_BARREL.get(), level);
        setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
        setNoGravity(true);
        setFuse(com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.BARREL_FUSE_TICKS));
        xo = getX(); yo = getY(); zo = getZ();
        this.power = power;
    }

    @Override
    protected void explode() {
        awardMaxBoom();
        level().explode(this, getX(), getY(0.0625), getZ(), power, Level.ExplosionInteraction.TNT);
    }

    private void awardMaxBoom() {
        if (!(level() instanceof ServerLevel sl)) return;
        double max = SilverAndCinderConfig.get(SilverAndCinderConfig.BARREL_BASE_POWER)
                + ExplosiveBarrelBlock.MAX_CHARGE * SilverAndCinderConfig.get(SilverAndCinderConfig.BARREL_POWER_PER_CHARGE);
        if (power < max - 0.01) return;
        Advancement adv = sl.getServer().getAdvancements()
                .getAdvancement(new ResourceLocation(SilverAndCinder.MODID, "main/max_boom"));
        if (adv == null) return;
        for (ServerPlayer p : sl.getEntitiesOfClass(ServerPlayer.class, getBoundingBox().inflate(24))) {
            p.getAdvancements().award(adv, "max_boom");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Power", power);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Power")) power = tag.getFloat("Power");
    }
}
