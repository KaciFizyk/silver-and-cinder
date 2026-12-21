package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.processor.FillIfAirProcessor;
import com.kaci.silverandcinder.worldgen.processor.RequireCoverProcessor;
import com.kaci.silverandcinder.worldgen.processor.BridgeFloorProcessor;
import com.kaci.silverandcinder.worldgen.processor.SupportPillarProcessor;
import com.kaci.silverandcinder.worldgen.processor.RemoveIfExposedProcessor;
import com.kaci.silverandcinder.worldgen.processor.BiomeBlockSwapProcessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModProcessors {
    public static final DeferredRegister<StructureProcessorType<?>> PROCESSORS =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, SilverAndCinder.MODID);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<FillIfAirProcessor>> FILL_IF_AIR =
            PROCESSORS.register("fill_if_air", () -> () -> FillIfAirProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<RequireCoverProcessor>> REQUIRE_COVER =
            PROCESSORS.register("require_cover", () -> () -> RequireCoverProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<BridgeFloorProcessor>> BRIDGE_FLOOR =
            PROCESSORS.register("bridge_floor", () -> () -> BridgeFloorProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<SupportPillarProcessor>> SUPPORT_PILLARS =
            PROCESSORS.register("support_pillars", () -> () -> SupportPillarProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<RemoveIfExposedProcessor>> REMOVE_IF_EXPOSED =
            PROCESSORS.register("remove_if_exposed", () -> () -> RemoveIfExposedProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<BiomeBlockSwapProcessor>> BIOME_BLOCK_SWAP =
            PROCESSORS.register("biome_block_swap", () -> () -> BiomeBlockSwapProcessor.CODEC);

    public static void register(IEventBus bus) {
        PROCESSORS.register(bus);
    }
}
