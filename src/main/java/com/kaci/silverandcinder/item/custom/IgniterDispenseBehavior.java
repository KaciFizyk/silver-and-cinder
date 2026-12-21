package com.kaci.silverandcinder.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.GameEvent;

public class IgniterDispenseBehavior extends OptionalDispenseItemBehavior {
    @Override
    protected ItemStack execute(BlockSource source, ItemStack stack) {
        ServerLevel level = source.getLevel();
        setSuccess(true);
        Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
        BlockPos pos = source.getPos().relative(direction);
        BlockState state = level.getBlockState(pos);

        if (BaseFireBlock.canBePlacedAt(level, pos, direction)) {
            level.setBlockAndUpdate(pos, BaseFireBlock.getState(level, pos));
            level.gameEvent(null, GameEvent.BLOCK_PLACE, pos);
        } else if (CampfireBlock.canLight(state) || CandleBlock.canLight(state) || CandleCakeBlock.canLight(state)) {
            level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, true));
            level.gameEvent(null, GameEvent.BLOCK_CHANGE, pos);
        } else if (state.getBlock() instanceof TntBlock) {
            state.onCaughtFire(level, pos, direction.getOpposite(), null);
            level.removeBlock(pos, false);
        } else {
            setSuccess(false);
        }

        if (isSuccess() && stack.hurt(1, level.random, null)) {
            stack.setCount(0);
        }
        return stack;
    }
}
