package com.kaci.silverandcinder.entity;

import com.kaci.silverandcinder.ModEntities;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import com.kaci.silverandcinder.block.ExplosiveBarrelBlock;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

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
        xo = getX(); yo = getY(); zo = getZ();
        setFuse(SilverAndCinderConfig.get(SilverAndCinderConfig.BARREL_FUSE_TICKS));
        this.power = power;
    }

    @Override
    public void tick() {
        handlePortal();
        applyGravity();
        move(MoverType.SELF, getDeltaMovement());
        setDeltaMovement(getDeltaMovement().scale(0.98));
        if (onGround()) {
            setDeltaMovement(getDeltaMovement().multiply(0.7, -0.5, 0.7));
        }
        int fuse = getFuse() - 1;
        setFuse(fuse);
        if (fuse <= 0) {
            discard();
            if (!level().isClientSide) {
                awardMaxBoom();
                level().explode(this, getX(), getY(0.0625), getZ(), power, Level.ExplosionInteraction.TNT);
            }
        } else {
            updateInWaterStateAndDoFluidPushing();
            if (level().isClientSide) {
                level().addParticle(ParticleTypes.SMOKE, getX(), getY() + 0.5, getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    private void awardMaxBoom() {
        if (!(level() instanceof ServerLevel sl)) return;
        double max = SilverAndCinderConfig.get(SilverAndCinderConfig.BARREL_BASE_POWER)
                + ExplosiveBarrelBlock.MAX_CHARGE * SilverAndCinderConfig.get(SilverAndCinderConfig.BARREL_POWER_PER_CHARGE);
        if (power < max - 0.01) return;
        AdvancementHolder adv = sl.getServer().getAdvancements()
                .get(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "main/max_boom"));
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
