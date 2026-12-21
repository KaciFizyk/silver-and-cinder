package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import java.util.ArrayList;
import java.util.Optional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SupportPillarProcessor extends StructureProcessor {

    public static final MapCodec<SupportPillarProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("post").forGetter(p -> p.post),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("bridge").forGetter(p -> p.bridge),
            BlockState.CODEC.fieldOf("support").forGetter(p -> p.support),
            Codec.intRange(1, 128).optionalFieldOf("max_depth", 24).forGetter(p -> p.maxDepth),
            BlockState.CODEC.optionalFieldOf("foot").forGetter(p -> p.foot),
            BlockState.CODEC.optionalFieldOf("broken_end").forGetter(p -> p.brokenEnd)
    ).apply(i, SupportPillarProcessor::new));

    private final Block post;
    private final Block bridge;
    private final BlockState support;
    private final int maxDepth;
    private final Optional<BlockState> foot;
    private final Optional<BlockState> brokenEnd;

    public SupportPillarProcessor(Block post, Block bridge, BlockState support, int maxDepth,
                                  Optional<BlockState> foot, Optional<BlockState> brokenEnd) {
        this.post = post;
        this.bridge = bridge;
        this.support = support;
        this.maxDepth = maxDepth;
        this.foot = foot;
        this.brokenEnd = brokenEnd;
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
        Set<BlockPos> bridges = new HashSet<>();
        for (StructureTemplate.StructureBlockInfo b : processed) {
            if (b.state().is(bridge)) bridges.add(b.pos());
        }
        if (bridges.isEmpty()) return processed;

        List<StructureTemplate.StructureBlockInfo> out = new ArrayList<>(processed);
        for (StructureTemplate.StructureBlockInfo b : processed) {
            BlockState s = b.state();
            if (!s.is(post) || !s.hasProperty(BlockStateProperties.AXIS)
                    || s.getValue(BlockStateProperties.AXIS) != Direction.Axis.Y) continue;
            BlockPos floor = b.pos().below();
            if (!bridges.contains(floor)) continue;

            BlockPos top = floor.below();
            int depth = 0;
            boolean grounded = false;
            BlockPos.MutableBlockPos p = top.mutable();
            while (depth < maxDepth && p.getY() > level.getMinBuildHeight()) {
                BlockState w = level.getBlockState(p);
                if (!(w.isAir() || !w.getFluidState().isEmpty() || w.canBeReplaced())) { grounded = true; break; }
                depth++;
                p.move(Direction.DOWN);
            }
            if (depth == 0) continue;

            if (grounded) {
                for (int k = 0; k < depth; k++) {
                    BlockState st = (k == depth - 1 && foot.isPresent()) ? foot.get() : support;
                    out.add(new StructureTemplate.StructureBlockInfo(top.below(k), st, null));
                }
            } else {
                RandomSource r = RandomSource.create(Mth.getSeed(top));
                int len = Math.min(depth, 2 + r.nextInt(4));
                for (int k = 0; k < len; k++) {
                    BlockState st = (k == len - 1 && brokenEnd.isPresent()) ? brokenEnd.get() : support;
                    out.add(new StructureTemplate.StructureBlockInfo(top.below(k), st, null));
                }
            }
        }
        return out;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.SUPPORT_PILLARS.get();
    }
}
