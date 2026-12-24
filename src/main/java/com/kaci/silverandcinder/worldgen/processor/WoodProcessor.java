package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.kaci.silverandcinder.worldgen.structure.MineWood;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.ArrayList;
import java.util.List;

public class WoodProcessor extends StructureProcessor {
    public static final Codec<WoodProcessor> CODEC = MineWood.CODEC.fieldOf("wood").xmap(WoodProcessor::new, (WoodProcessor p) -> p.wood).codec();

    private final MineWood wood;

    public WoodProcessor(MineWood wood) {
        this.wood = wood;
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
        List<StructureTemplate.StructureBlockInfo> out = new ArrayList<>(processed.size());
        for (StructureTemplate.StructureBlockInfo info : processed) {
            BlockState state = wood.convert(info.state());
            out.add(state == info.state() ? info : new StructureTemplate.StructureBlockInfo(info.pos(), state, info.nbt()));
        }
        return out;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.WOOD.get();
    }
}
