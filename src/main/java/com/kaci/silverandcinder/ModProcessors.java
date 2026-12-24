package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.processor.ExtinguishProcessor;
import com.kaci.silverandcinder.worldgen.processor.FillIfAirProcessor;
import com.kaci.silverandcinder.worldgen.processor.BridgeFloorProcessor;
import com.kaci.silverandcinder.worldgen.processor.HangingProcessor;
import com.kaci.silverandcinder.worldgen.processor.PondProcessor;
import com.kaci.silverandcinder.worldgen.processor.SupportPillarProcessor;
import com.kaci.silverandcinder.worldgen.processor.WoodProcessor;
import com.kaci.silverandcinder.worldgen.processor.YardProcessor;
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

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<BridgeFloorProcessor>> BRIDGE_FLOOR =
            PROCESSORS.register("bridge_floor", () -> () -> BridgeFloorProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<SupportPillarProcessor>> SUPPORT_PILLARS =
            PROCESSORS.register("support_pillars", () -> () -> SupportPillarProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<WoodProcessor>> WOOD =
            PROCESSORS.register("wood", () -> () -> WoodProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<YardProcessor>> YARD =
            PROCESSORS.register("yard", () -> () -> YardProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<PondProcessor>> POND =
            PROCESSORS.register("pond", () -> () -> PondProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<HangingProcessor>> HANGING =
            PROCESSORS.register("hanging", () -> () -> HangingProcessor.CODEC);

    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<ExtinguishProcessor>> EXTINGUISH =
            PROCESSORS.register("extinguish", () -> () -> ExtinguishProcessor.CODEC);

    public static void register(IEventBus bus) {
        PROCESSORS.register(bus);
    }
}
