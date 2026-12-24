package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PondProcessor extends StructureProcessor {
    public static final MapCodec<PondProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            ExtraCodecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("bed").forGetter(p -> p.bed),
            ExtraCodecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("shore").forGetter(p -> p.shore),
            BlockState.CODEC.fieldOf("bridge").forGetter(p -> p.bridge)
    ).apply(i, PondProcessor::new));

    private final List<BlockState> bed;
    private final List<BlockState> shore;
    private final BlockState bridge;

    public PondProcessor(List<BlockState> bed, List<BlockState> shore, BlockState bridge) {
        this.bed = bed;
        this.shore = shore;
        this.bridge = bridge;
    }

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
        Set<BlockPos> taken = new HashSet<>();
        for (StructureTemplate.StructureBlockInfo info : processed) taken.add(info.pos());
        List<StructureTemplate.StructureBlockInfo> out = new ArrayList<>(processed.size() + 32);
        for (StructureTemplate.StructureBlockInfo info : processed) {
            BlockPos p = info.pos();
            if (!info.state().is(Blocks.WATER)) {
                out.add(info);
            } else if (!isGround(level, p)) {
                out.add(new StructureTemplate.StructureBlockInfo(p, bridge, null));
            } else if (isEnclosed(level, taken, p)) {
                out.add(info);
                out.add(new StructureTemplate.StructureBlockInfo(p.below(), Util.getRandom(bed, settings.getRandom(p)), null));
            } else {
                out.add(new StructureTemplate.StructureBlockInfo(p, Util.getRandom(shore, settings.getRandom(p)), null));
            }
        }
        return out;
    }

    private static boolean isEnclosed(ServerLevelAccessor level, Set<BlockPos> taken, BlockPos pos) {
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos next = pos.relative(side);
            if (!isGround(level, next) || !taken.contains(next) && !isSolid(level, next)) return false;
        }
        return true;
    }

    private static boolean isGround(ServerLevelAccessor level, BlockPos pos) {
        return isSolid(level, pos.below()) && isSolid(level, pos.below(2));
    }

    private static boolean isSolid(ServerLevelAccessor level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir() && state.getFluidState().isEmpty() && !state.canBeReplaced();
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.POND.get();
    }
}
