package com.kaci.silverandcinder.block;

import com.kaci.silverandcinder.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingNetherQuartzBlock extends Block {
    private static final Direction[] DIRECTIONS = Direction.values();
    private static final int GROWTH_CHANCE = 5;

    public BuddingNetherQuartzBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROWTH_CHANCE) != 0) return;

        Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
        BlockPos target = pos.relative(direction);
        BlockState current = level.getBlockState(target);

        Block next = null;
        if (canClusterGrowAtState(current)) {
            next = ModBlocks.SMALL_NETHER_QUARTZ_BUD.get();
        } else if (current.hasProperty(AmethystClusterBlock.FACING)
                && current.getValue(AmethystClusterBlock.FACING) == direction) {
            if (current.is(ModBlocks.SMALL_NETHER_QUARTZ_BUD.get())) next = ModBlocks.MEDIUM_NETHER_QUARTZ_BUD.get();
            else if (current.is(ModBlocks.MEDIUM_NETHER_QUARTZ_BUD.get())) next = ModBlocks.LARGE_NETHER_QUARTZ_BUD.get();
            else if (current.is(ModBlocks.LARGE_NETHER_QUARTZ_BUD.get())) next = ModBlocks.NETHER_QUARTZ_CLUSTER.get();
        }

        if (next != null) {
            level.setBlockAndUpdate(target, next.defaultBlockState()
                    .setValue(AmethystClusterBlock.FACING, direction)
                    .setValue(AmethystClusterBlock.WATERLOGGED, current.getFluidState().getType() == Fluids.WATER));
        }
    }

    public static boolean canClusterGrowAtState(BlockState state) {
        return state.isAir() || state.is(net.minecraft.world.level.block.Blocks.WATER) && state.getFluidState().getAmount() == 8;
    }
}
