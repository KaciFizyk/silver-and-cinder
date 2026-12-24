package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class YardProcessor extends StructureProcessor {
    public static final MapCodec<YardProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("ground").forGetter(p -> p.ground),
            Codec.intRange(0, 64).optionalFieldOf("floor", 0).forGetter(p -> p.floor),
            Codec.intRange(1, 32).optionalFieldOf("max_depth", 10).forGetter(p -> p.maxDepth)
    ).apply(i, YardProcessor::new));

    private final Block ground;
    private final int floor;
    private final int maxDepth;

    public YardProcessor(Block ground, int floor, int maxDepth) {
        this.ground = ground;
        this.floor = floor;
        this.maxDepth = maxDepth;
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
        List<StructureTemplate.StructureBlockInfo> out = new ArrayList<>(processed.size() + 64);
        for (StructureTemplate.StructureBlockInfo info : processed) {
            BlockPos p = info.pos();
            boolean isGround = info.state().is(ground);
            if (p.getY() != offset.getY() + floor || !info.state().canOcclude()) {
                out.add(info);
                continue;
            }
            if (settings.getBoundingBox() != null && !settings.getBoundingBox().isInside(p)) continue;
            BlockPos top = new BlockPos(p.getX(), level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, p.getX(), p.getZ()) - 1, p.getZ());
            BlockState surface = natural(level.getBlockState(top), Blocks.GRASS_BLOCK);
            BlockState soil = natural(level.getBlockState(top.below()), Blocks.DIRT);
            out.add(isGround ? new StructureTemplate.StructureBlockInfo(p, surface, null) : info);
            for (int y = Math.max(top.getY(), p.getY() - maxDepth); y < p.getY(); y++) {
                BlockPos below = new BlockPos(p.getX(), y, p.getZ());
                if (!taken.contains(below)) out.add(new StructureTemplate.StructureBlockInfo(below, soil, null));
            }
        }
        return out;
    }

    private static BlockState natural(BlockState state, Block fallback) {
        return state.isAir() || !state.getFluidState().isEmpty() || state.canBeReplaced() ? fallback.defaultBlockState() : state;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.YARD.get();
    }
}
