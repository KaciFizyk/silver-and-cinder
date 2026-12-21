package com.kaci.silverandcinder.block;

import com.kaci.silverandcinder.block.entity.CandelabraBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CandelabraBlock extends Block implements SimpleWaterloggedBlock, EntityBlock {
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty LEFT = BooleanProperty.create("left");
    public static final BooleanProperty CENTER = BooleanProperty.create("center");
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");
    public static final BooleanProperty[] SLOTS = {LEFT, CENTER, RIGHT};

    public CandelabraBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AXIS, Direction.Axis.X).setValue(WATERLOGGED, false)
                .setValue(LIT, false).setValue(LEFT, false).setValue(CENTER, false).setValue(RIGHT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS, WATERLOGGED, LIT, LEFT, CENTER, RIGHT);
    }

    public static int slotMask(BlockState state) {
        int mask = 0;
        for (int i = 0; i < 3; i++) if (state.getValue(SLOTS[i])) mask |= 1 << i;
        return mask;
    }

    public static int candleCount(BlockState state) {
        return Integer.bitCount(slotMask(state));
    }

    public static int lightLevel(BlockState state) {
        return state.getValue(LIT) ? 4 * candleCount(state) : 0;
    }

    public static int slotAt(BlockState state, BlockPos pos, Vec3 hit) {
        double along = state.getValue(AXIS) == Direction.Axis.X ? hit.x - pos.getX() : hit.z - pos.getZ();
        if (along < 5.5 / 16.0) return 0;
        if (along > 10.5 / 16.0) return 2;
        return 1;
    }

    private static boolean canBeLit(BlockState state) {
        return !state.getValue(LIT) && !state.getValue(WATERLOGGED) && candleCount(state) > 0;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CandelabraBlockEntity(pos, state);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        boolean water = ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER;
        return defaultBlockState()
                .setValue(AXIS, ctx.getHorizontalDirection().getClockWise().getAxis())
                .setValue(WATERLOGGED, water);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof CandelabraBlockEntity candelabra)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        CandleColor color = CandleColor.fromItem(stack);
        if (color != null) {
            int slot = slotAt(state, pos, hit.getLocation());
            if (candelabra.get(slot) != CandleColor.NONE) return ItemInteractionResult.CONSUME;
            if (!level.isClientSide) {
                boolean wasEmpty = candleCount(state) == 0;
                candelabra.set(slot, color);
                BlockState placed = state.setValue(SLOTS[slot], true);
                if (wasEmpty) placed = placed.setValue(LIT, false);
                level.setBlock(pos, placed, Block.UPDATE_ALL);
                level.playSound(null, pos, SoundEvents.CANDLE_PLACE, SoundSource.BLOCKS, 1f, 1f);
                level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
                if (!player.getAbilities().instabuild) stack.shrink(1);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }

        boolean flint = stack.getItem() instanceof FlintAndSteelItem;
        if (flint || stack.is(Items.FIRE_CHARGE)) {
            if (!canBeLit(state)) return ItemInteractionResult.CONSUME;
            if (!level.isClientSide) {
                setLit(level, pos, state, true, player);
                if (flint) {
                    level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1f,
                            level.getRandom().nextFloat() * 0.4f + 0.8f);
                    stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                } else {
                    level.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1f,
                            (level.getRandom().nextFloat() - level.getRandom().nextFloat()) * 0.2f + 1f);
                    if (!player.getAbilities().instabuild) stack.shrink(1);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.getAbilities().mayBuild) return InteractionResult.PASS;
        if (state.getValue(LIT)) {
            extinguish(player, state, level, pos);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (!(level.getBlockEntity(pos) instanceof CandelabraBlockEntity candelabra)) return InteractionResult.PASS;
        int slot = slotAt(state, pos, hit.getLocation());
        CandleColor color = candelabra.get(slot);
        if (color == CandleColor.NONE) return InteractionResult.PASS;
        if (!level.isClientSide) {
            candelabra.set(slot, CandleColor.NONE);
            level.setBlock(pos, state.setValue(SLOTS[slot], false), Block.UPDATE_ALL);
            ItemStack candle = color.toStack();
            if (!player.addItem(candle)) player.drop(candle, false);
            level.playSound(null, pos, SoundEvents.CANDLE_BREAK, SoundSource.BLOCKS, 1f, 1f);
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static void setLit(Level level, BlockPos pos, BlockState state, boolean lit, @Nullable Player player) {
        level.setBlock(pos, state.setValue(LIT, lit), Block.UPDATE_ALL_IMMEDIATE);
        level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }

    public static void extinguish(@Nullable Player player, BlockState state, LevelAccessor level, BlockPos pos) {
        Direction.Axis axis = state.getValue(AXIS);
        for (int i = 0; i < 3; i++) {
            if (!state.getValue(SLOTS[i])) continue;
            Vec3 w = CandelabraShapes.wick(axis, i);
            level.addParticle(ParticleTypes.SMOKE, pos.getX() + w.x, pos.getY() + w.y, pos.getZ() + w.z, 0, 0.1, 0);
        }
        level.playSound(player, pos, SoundEvents.CANDLE_EXTINGUISH, SoundSource.BLOCKS, 1f, 1f);
        level.setBlock(pos, state.setValue(LIT, false), Block.UPDATE_ALL_IMMEDIATE);
        level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }

    @Override
    public void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
        if (!level.isClientSide && projectile.isOnFire() && canBeLit(state)) {
            setLit(level, hit.getBlockPos(), state, true, null);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) return;
        Direction.Axis axis = state.getValue(AXIS);
        for (int i = 0; i < 3; i++) {
            if (!state.getValue(SLOTS[i])) continue;
            Vec3 w = CandelabraShapes.wick(axis, i);
            double x = pos.getX() + w.x, y = pos.getY() + w.y, z = pos.getZ() + w.z;
            float f = random.nextFloat();
            if (f < 0.3f) {
                level.addParticle(ParticleTypes.SMOKE, x, y, z, 0, 0, 0);
                if (f < 0.17f) {
                    level.playLocalSound(x + 0.5, y + 0.5, z + 0.5, SoundEvents.CANDLE_AMBIENT, SoundSource.BLOCKS,
                            1f + random.nextFloat(), random.nextFloat() * 0.7f + 0.3f, false);
                }
            }
            level.addParticle(ParticleTypes.SMALL_FLAME, x, y, z, 0, 0, 0);
        }
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> drops = new ArrayList<>(super.getDrops(state, builder));
        if (builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof CandelabraBlockEntity candelabra) {
            for (int i = 0; i < 3; i++) {
                ItemStack candle = candelabra.get(i).toStack();
                if (!candle.isEmpty()) drops.add(candle);
            }
        }
        return drops;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return CandelabraShapes.forSlots(state.getValue(AXIS), slotMask(state));
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        if (!state.getValue(WATERLOGGED) && fluid.getType() == Fluids.WATER) {
            BlockState wet = state.setValue(WATERLOGGED, true);
            if (state.getValue(LIT)) {
                extinguish(null, wet, level, pos);
            } else {
                level.setBlock(pos, wet, Block.UPDATE_ALL);
            }
            Fluid water = fluid.getType();
            level.scheduleTick(pos, water, water.getTickDelay(level));
            return true;
        }
        return false;
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction dir, BlockState neighbor,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, dir, neighbor, level, pos, neighborPos);
    }
}
