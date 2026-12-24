package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HangingProcessor extends StructureProcessor {
    public static final HangingProcessor INSTANCE = new HangingProcessor();
    public static final MapCodec<HangingProcessor> CODEC = MapCodec.unit(() -> INSTANCE);

    private HangingProcessor() {}

    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos,
                                                            StructureTemplate.StructureBlockInfo original,
                                                            StructureTemplate.StructureBlockInfo current,
                                                            StructurePlaceSettings settings) {
        return current;
    }

    @Override
    public List<StructureTemplate.StructureBlockInfo> finalizeProcessing(ServerLevelAccessor level, BlockPos offset, BlockPos pos,
                                                                       List<StructureTemplate.StructureBlockInfo> originals,
                                                                       List<StructureTemplate.StructureBlockInfo> processed,
                                                                       StructurePlaceSettings settings) {
        Map<BlockPos, BlockState> placed = new HashMap<>();
        for (StructureTemplate.StructureBlockInfo info : processed) placed.put(info.pos(), info.state());
        return processed.stream().filter(info -> !hangs(info.state()) || isHeld(level, placed, info.pos())).toList();
    }

    private static boolean isHeld(ServerLevelAccessor level, Map<BlockPos, BlockState> placed, BlockPos pos) {
        BlockPos above = pos.above();
        BlockState state = placed.get(above);
        while (state != null && hangs(state)) {
            above = above.above();
            state = placed.get(above);
        }
        if (state == null) state = level.getBlockState(above);
        return hangs(state) || !state.isAir() && state.getFluidState().isEmpty() && !state.canBeReplaced();
    }

    private static boolean hangs(BlockState state) {
        if (state.is(Blocks.DRIPSTONE_BLOCK) || state.is(Blocks.HANGING_ROOTS)) return true;
        if (state.is(Blocks.CHAIN)) return state.getValue(BlockStateProperties.AXIS) == Direction.Axis.Y;
        if (state.is(Blocks.POINTED_DRIPSTONE)) return state.getValue(BlockStateProperties.VERTICAL_DIRECTION) == Direction.DOWN;
        return state.getBlock() instanceof LanternBlock && state.getValue(LanternBlock.HANGING);
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.HANGING.get();
    }
}
