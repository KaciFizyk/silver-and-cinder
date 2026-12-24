package com.kaci.silverandcinder.block;

import com.kaci.silverandcinder.ModSounds;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.mixin.ServerGamePacketListenerImplAccessor;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.joml.Vector3f;

public class PiezoelectricBlock extends Block {
    public static final IntegerProperty POWER = BlockStateProperties.POWER;
    private static final int MAX_POWER = 15;
    private static final int PULSE_TICKS = 8;
    private static final double MIN_HEIGHT = 0.95;
    private static final double HEIGHT_PER_SPEED_SQUARED = 9.0;
    private static final double MIN_SLOW_FALL_SPEED = 0.12;
    private static final double POWER_PER_PROJECTILE_SPEED = 5.0;
    private static final Vector3f DUST_COLOR = new Vector3f(0.45f, 0.92f, 1.0f);

    public PiezoelectricBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(POWER, 0));
    }

    public static int lightLevel(BlockState state) {
        int power = state.getValue(POWER);
        return power == 0 ? 0 : 7 + power / 5;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWER);
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        super.fallOn(level, state, pos, entity, fallDistance);
        if (!(level instanceof ServerLevel serverLevel)) return;
        if (entity instanceof ItemEntity || entity instanceof ExperienceOrb) return;

        double height = fallDistance + Math.max(0.0, previousY(entity) - entity.getY());
        if (height < MIN_HEIGHT) return;
        if (entity instanceof Mob mob && !(mob.getControllingPassenger() instanceof Player)) {
            double speed = mob.getDeltaMovement().y;
            height = Math.min(height, HEIGHT_PER_SPEED_SQUARED * speed * speed);
        }

        int power = Mth.clamp(Mth.floor(height + 0.05), 1, MAX_POWER);
        pulse(serverLevel, pos, power);
        if (power == MAX_POWER && entity instanceof ServerPlayer player && player.isAlive()) {
            awardUnderPressure(player);
        }
    }

    @Override
    public void updateEntityAfterFallOn(BlockGetter level, Entity entity) {
        if (level instanceof ServerLevel serverLevel && entity instanceof LivingEntity living
                && living.hasEffect(MobEffects.SLOW_FALLING)
                && living.getDeltaMovement().y < -MIN_SLOW_FALL_SPEED) {
            pulse(serverLevel, living.getOnPosLegacy(), 1);
        }
        super.updateEntityAfterFallOn(level, entity);
    }

    @Override
    protected void spawnDestroyParticles(Level level, Player player, BlockPos pos, BlockState state) {
        super.spawnDestroyParticles(level, player, pos, state);
        level.playSound(player, pos, ModSounds.NETHER_QUARTZ_BREAK.get(), SoundSource.BLOCKS, 0.6f, 0.8f);
    }

    private static double previousY(Entity entity) {
        return entity instanceof ServerPlayer player
                ? ((ServerGamePacketListenerImplAccessor) player.connection).silverandcinder$getLastGoodY()
                : entity.yo;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        double speed = projectile.getDeltaMovement().length();
        pulse(serverLevel, hit.getBlockPos(), Mth.clamp(Mth.ceil(speed * POWER_PER_PROJECTILE_SPEED), 1, MAX_POWER));
    }

    private void pulse(ServerLevel level, BlockPos pos, int power) {
        BlockState state = level.getBlockState(pos);
        if (!state.is(this) || level.getBlockTicks().hasScheduledTick(pos, this)) return;

        level.setBlock(pos, state.setValue(POWER, power), Block.UPDATE_ALL);
        level.scheduleTick(pos, this, PULSE_TICKS);
        level.playSound(null, pos, ModSounds.PIEZOELECTRIC_BLOCK_ACTIVATE.get(), SoundSource.BLOCKS,
                0.4f + power * 0.02f, 0.8f + power * 0.04f);
        spawnDust(level, pos, power);
    }

    private static void spawnDust(ServerLevel level, BlockPos pos, int power) {
        DustParticleOptions dust = new DustParticleOptions(DUST_COLOR, 0.5f + power * 0.02f);
        int count = 2 + power / 2;
        for (Direction side : Direction.values()) {
            BlockPos neighbor = pos.relative(side);
            if (level.getBlockState(neighbor).isSolidRender(level, neighbor)) continue;

            level.sendParticles(dust,
                    pos.getX() + 0.5 + side.getStepX() * 0.5625,
                    pos.getY() + 0.5 + side.getStepY() * 0.5625,
                    pos.getZ() + 0.5 + side.getStepZ() * 0.5625,
                    count,
                    side.getAxis() == Direction.Axis.X ? 0.0 : 0.3,
                    side.getAxis() == Direction.Axis.Y ? 0.0 : 0.2,
                    side.getAxis() == Direction.Axis.Z ? 0.0 : 0.3,
                    0.0);
        }
    }

    private static void awardUnderPressure(ServerPlayer player) {
        Advancement advancement = player.server.getAdvancements()
                .getAdvancement(new ResourceLocation(SilverAndCinder.MODID, "main/under_pressure"));
        if (advancement != null) player.getAdvancements().award(advancement, "under_pressure");
    }

    @Override
    @SuppressWarnings("deprecation")
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWER) > 0) {
            level.setBlock(pos, state.setValue(POWER, 0), Block.UPDATE_ALL);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (level.isClientSide || state.is(oldState.getBlock())) return;
        if (state.getValue(POWER) > 0 && !level.getBlockTicks().hasScheduledTick(pos, this)) {
            level.setBlock(pos, state.setValue(POWER, 0), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    @SuppressWarnings("deprecation")
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWER);
    }
}
