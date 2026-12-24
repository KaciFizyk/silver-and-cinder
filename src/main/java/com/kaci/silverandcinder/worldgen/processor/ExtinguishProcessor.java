package com.kaci.silverandcinder.worldgen.processor;

import com.kaci.silverandcinder.ModProcessors;
import com.kaci.silverandcinder.ModTags;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class ExtinguishProcessor extends StructureProcessor {
    public static final ExtinguishProcessor INSTANCE = new ExtinguishProcessor();
    public static final MapCodec<ExtinguishProcessor> CODEC = MapCodec.unit(() -> INSTANCE);

    private static final float CHAIN_CHANCE = 0.35F;

    private ExtinguishProcessor() {}

    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos,
                                                            StructureTemplate.StructureBlockInfo original,
                                                            StructureTemplate.StructureBlockInfo current,
                                                            StructurePlaceSettings settings) {
        if (!current.state().is(ModTags.SILVER_MINE_LAMPS)) return current;
        return new StructureTemplate.StructureBlockInfo(current.pos(),
                extinguish(current.state(), settings.getRandom(current.pos())), current.nbt());
    }

    private static BlockState extinguish(BlockState state, RandomSource random) {
        if (state.getBlock() instanceof LanternBlock) {
            boolean chain = state.getValue(LanternBlock.HANGING) && random.nextFloat() < CHAIN_CHANCE;
            return (chain ? Blocks.CHAIN : Blocks.AIR).defaultBlockState();
        }
        if (state.is(Blocks.LAVA_CAULDRON)) return Blocks.CAULDRON.defaultBlockState();
        return state.hasProperty(BlockStateProperties.LIT) ? state.setValue(BlockStateProperties.LIT, false) : state;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModProcessors.EXTINGUISH.get();
    }
}
