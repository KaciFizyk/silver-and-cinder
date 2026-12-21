package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;

public class BridgeFloorProcessor extends StructureProcessor {

    public static final MapCodec<BridgeFloorProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("markers").forGetter(p -> p.markers),
            BlockState.CODEC.fieldOf("bridge").forGetter(p -> p.bridge)
    ).apply(i, BridgeFloorProcessor::new));

    private final List<Block> markers;
    private final BlockState bridge;

    public BridgeFloorProcessor(List<Block> markers, BlockState bridge) {
        this.markers = markers;
        this.bridge = bridge;
    }

    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos,
                                                            StructureTemplate.StructureBlockInfo original,
                                                            StructureTemplate.StructureBlockInfo current,
                                                            StructurePlaceSettings settings) {
        if (!markers.contains(current.state().getBlock())) return current;
        BlockState existing = level.getBlockState(current.pos());
        if (existing.isAir() || !existing.getFluidState().isEmpty() || existing.canBeReplaced()) {
            return new StructureTemplate.StructureBlockInfo(current.pos(), bridge, null);
        }
        return current;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.BRIDGE_FLOOR.get();
    }
}
