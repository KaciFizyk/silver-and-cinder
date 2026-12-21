package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RemoveIfExposedProcessor extends StructureProcessor {

    public static final MapCodec<RemoveIfExposedProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("blocks").forGetter(p -> p.blocks),
            Codec.intRange(1, 64).optionalFieldOf("min_cover", 1).forGetter(p -> p.minCover)
    ).apply(i, RemoveIfExposedProcessor::new));

    private final List<Block> blocks;
    private final int minCover;

    public RemoveIfExposedProcessor(List<Block> blocks, int minCover) {
        this.blocks = blocks;
        this.minCover = minCover;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos,
                                                            StructureTemplate.StructureBlockInfo original,
                                                            StructureTemplate.StructureBlockInfo current,
                                                            StructurePlaceSettings settings) {
        if (!blocks.contains(current.state().getBlock())) return current;
        BlockPos p = current.pos();
        int surface = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, p.getX(), p.getZ());
        return surface <= p.getY() + minCover ? null : current;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.REMOVE_IF_EXPOSED.get();
    }
}
