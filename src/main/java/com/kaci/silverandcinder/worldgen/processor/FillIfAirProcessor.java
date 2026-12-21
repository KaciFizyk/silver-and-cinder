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
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FillIfAirProcessor extends StructureProcessor {

    public static final MapCodec<FillIfAirProcessor> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("marker").forGetter(p -> p.marker),
            BlockState.CODEC.fieldOf("fill").forGetter(p -> p.fill),
            BlockState.CODEC.fieldOf("deep_fill").forGetter(p -> p.deepFill),
            Codec.INT.optionalFieldOf("deep_below", 0).forGetter(p -> p.deepBelow),
            Ragged.CODEC.listOf().optionalFieldOf("ragged", List.of()).forGetter(p -> p.ragged)
    ).apply(i, FillIfAirProcessor::new));

    public record Ragged(Block marker, float chance) {
        public static final Codec<Ragged> CODEC = RecordCodecBuilder.create(i -> i.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("marker").forGetter(Ragged::marker),
                Codec.floatRange(0f, 1f).fieldOf("chance").forGetter(Ragged::chance)
        ).apply(i, Ragged::new));
    }

    private final Block marker;
    private final BlockState fill;
    private final BlockState deepFill;
    private final int deepBelow;
    private final List<Ragged> ragged;

    public FillIfAirProcessor(Block marker, BlockState fill, BlockState deepFill, int deepBelow, List<Ragged> ragged) {
        this.marker = marker;
        this.fill = fill;
        this.deepFill = deepFill;
        this.deepBelow = deepBelow;
        this.ragged = ragged;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos,
                                                            StructureTemplate.StructureBlockInfo original,
                                                            StructureTemplate.StructureBlockInfo current,
                                                            StructurePlaceSettings settings) {
        float chance;
        if (current.state().is(marker)) {
            chance = 1f;
        } else {
            Ragged layer = null;
            for (Ragged r : ragged) if (current.state().is(r.marker())) { layer = r; break; }
            if (layer == null) return current;
            chance = layer.chance();
        }

        BlockPos worldPos = current.pos();
        BlockState existing = level.getBlockState(worldPos);
        boolean empty = existing.isAir() || !existing.getFluidState().isEmpty() || existing.canBeReplaced();
        if (!empty) return null;
        if (chance < 1f && RandomSource.create(Mth.getSeed(worldPos)).nextFloat() >= chance) return null;

        return new StructureTemplate.StructureBlockInfo(worldPos,
                worldPos.getY() < deepBelow ? deepFill : fill, null);
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.FILL_IF_AIR.get();
    }
}
