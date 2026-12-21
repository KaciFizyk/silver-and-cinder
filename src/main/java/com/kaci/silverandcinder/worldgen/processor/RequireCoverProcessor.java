package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;

public class RequireCoverProcessor extends StructureProcessor {

    public static final MapCodec<RequireCoverProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Codec.intRange(0, 32).optionalFieldOf("min_cover", 2).forGetter(p -> p.minCover)
    ).apply(i, RequireCoverProcessor::new));

    private final int minCover;

    public RequireCoverProcessor(int minCover) {
        this.minCover = minCover;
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
        if (processed.isEmpty()) return processed;
        int minX = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (StructureTemplate.StructureBlockInfo b : processed) {
            BlockPos p = b.pos();
            minX = Math.min(minX, p.getX()); maxX = Math.max(maxX, p.getX());
            minZ = Math.min(minZ, p.getZ()); maxZ = Math.max(maxZ, p.getZ());
            maxY = Math.max(maxY, p.getY());
        }
        int midX = (minX + maxX) / 2, midZ = (minZ + maxZ) / 2;
        int[] xs = {minX, midX, maxX};
        int[] zs = {minZ, midZ, maxZ};
        for (int x : xs) {
            for (int z : zs) {
                int surface = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z);
                if (surface < maxY + 1 + minCover) return List.of();
            }
        }
        return processed;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.REQUIRE_COVER.get();
    }
}
