package com.kaci.silverandcinder.block;

import com.kaci.silverandcinder.block.entity.CandelabraBlockEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.AbstractCandleBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CandelabraCandleBlock extends AbstractCandleBlock implements SimpleWaterloggedBlock {
    public static final IntegerProperty CANDLES = IntegerProperty.create("candles", 1, 3);
    public static final BooleanProperty LIT = AbstractCandleBlock.LIT;
    public static final BooleanProperty WATERLOGGED = CandelabraBlock.WATERLOGGED;
    public static final EnumProperty<Direction.Axis> AXIS = CandelabraBlock.AXIS;

    private final Block candle;
    private final Supplier<Block> emptyCandelabra;

    public CandelabraCandleBlock(Block candle, Supplier<Block> emptyCandelabra, Properties properties) {
        super(properties);
        this.candle = candle;
        this.emptyCandelabra = emptyCandelabra;
        registerDefaultState(stateDefinition.any().setValue(CANDLES, 1).setValue(LIT, false)
                .setValue(WATERLOGGED, false).setValue(AXIS, Direction.Axis.X));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CANDLES, LIT, WATERLOGGED, AXIS);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) convert(state, level, pos);
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) convert(state, level, pos);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        convert(state, level, pos);
    }

    private void convert(BlockState state, Level level, BlockPos pos) {
        int candles = state.getValue(CANDLES);
        boolean[] filled = candles == 1 ? new boolean[]{false, true, false}
                : candles == 2 ? new boolean[]{true, false, true}
                : new boolean[]{true, true, true};
        BlockState converted = emptyCandelabra.get().defaultBlockState()
                .setValue(CandelabraBlock.AXIS, state.getValue(AXIS))
                .setValue(CandelabraBlock.WATERLOGGED, state.getValue(WATERLOGGED))
                .setValue(CandelabraBlock.LIT, state.getValue(LIT));
        for (int i = 0; i < 3; i++) converted = converted.setValue(CandelabraBlock.SLOTS[i], filled[i]);
        level.setBlock(pos, converted, Block.UPDATE_ALL);
        if (level.getBlockEntity(pos) instanceof CandelabraBlockEntity candelabra) {
            CandleColor color = CandleColor.fromBlock(candle);
            for (int i = 0; i < 3; i++) if (filled[i]) candelabra.set(i, color);
        }
    }

    @Override
    protected Iterable<Vec3> getParticleOffsets(BlockState state) {
        return CandelabraShapes.wicks(state.getValue(AXIS), state.getValue(CANDLES));
    }

    @Override
    protected boolean canBeLit(BlockState state) {
        return !state.getValue(LIT) && !state.getValue(WATERLOGGED);
    }

    @Override
    protected MapCodec<? extends AbstractCandleBlock> codec() {
        return simpleCodec(p -> new CandelabraCandleBlock(Blocks.CANDLE, () -> Blocks.AIR, p));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(emptyCandelabra.get());
    }

    @Override
    @SuppressWarnings("deprecation")
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return CandelabraShapes.get(state.getValue(AXIS), state.getValue(CANDLES));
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
    @SuppressWarnings("deprecation")
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    @SuppressWarnings("deprecation")
    public BlockState updateShape(BlockState state, Direction dir, BlockState neighbor,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, dir, neighbor, level, pos, neighborPos);
    }
}
