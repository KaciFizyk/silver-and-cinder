package com.kaci.silverandcinder.block.entity;

import com.kaci.silverandcinder.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class SilverBellBlockEntity extends BlockEntity {
    private static final int SHAKE_DURATION = 50;

    public int ticks;
    public boolean shaking;
    public Direction clickDirection;

    public SilverBellBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SILVER_BELL.get(), pos, state);
    }

    public void onHit(Direction direction) {
        clickDirection = direction;
        if (shaking) ticks = 0; else shaking = true;
        level.blockEvent(worldPosition, getBlockState().getBlock(), 1, direction.get3DDataValue());
        revealUndead();
    }

    @Override
    public boolean triggerEvent(int id, int type) {
        if (id == 1) {
            clickDirection = Direction.from3DDataValue(type);
            ticks = 0;
            shaking = true;
            return true;
        }
        return super.triggerEvent(id, type);
    }

    private void revealUndead() {
        if (!(level instanceof ServerLevel)) return;
        AABB area = new AABB(worldPosition).inflate(com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_BELL_RADIUS));
        List<LivingEntity> undead = level.getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity.isAlive() && entity.getType().is(EntityTypeTags.UNDEAD));
        for (LivingEntity entity : undead) {
            entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_BELL_GLOW_SECONDS) * 20));
        }
        if (!undead.isEmpty()) {
            level.playSound(null, worldPosition, SoundEvents.BELL_RESONATE, SoundSource.BLOCKS, 1f, 1f);
        }
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SilverBellBlockEntity bell) {
        if (bell.shaking) bell.ticks++;
        if (bell.ticks >= SHAKE_DURATION) {
            bell.shaking = false;
            bell.ticks = 0;
        }
    }
}
