package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.ArrayList;
import java.util.List;

public class BiomeBlockSwapProcessor extends StructureProcessor {

    public record Swap(Block from, Block to) {
        public static final Codec<Swap> CODEC = RecordCodecBuilder.create(i -> i.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("from").forGetter(Swap::from),
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("to").forGetter(Swap::to)
        ).apply(i, Swap::new));
    }

    public static final MapCodec<BiomeBlockSwapProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            TagKey.hashedCodec(Registries.BIOME).fieldOf("biomes").forGetter(p -> p.biomes),
            Swap.CODEC.listOf().fieldOf("swaps").forGetter(p -> p.swaps)
    ).apply(i, BiomeBlockSwapProcessor::new));

    private final TagKey<Biome> biomes;
    private final List<Swap> swaps;

    public BiomeBlockSwapProcessor(TagKey<Biome> biomes, List<Swap> swaps) {
        this.biomes = biomes;
        this.swaps = swaps;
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
        long sx = 0, sy = 0, sz = 0;
        for (StructureTemplate.StructureBlockInfo b : processed) {
            sx += b.pos().getX(); sy += b.pos().getY(); sz += b.pos().getZ();
        }
        int n = processed.size();
        BlockPos center = new BlockPos((int) (sx / n), (int) (sy / n), (int) (sz / n));
        if (!level.getBiome(center).is(biomes)) return processed;

        List<StructureTemplate.StructureBlockInfo> out = new ArrayList<>(n);
        for (StructureTemplate.StructureBlockInfo b : processed) {
            StructureTemplate.StructureBlockInfo r = b;
            for (Swap s : swaps) {
                if (b.state().is(s.from())) {
                    r = new StructureTemplate.StructureBlockInfo(b.pos(), s.to().withPropertiesOf(b.state()), b.nbt());
                    break;
                }
            }
            out.add(r);
        }
        return out;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.BIOME_BLOCK_SWAP.get();
    }
}
