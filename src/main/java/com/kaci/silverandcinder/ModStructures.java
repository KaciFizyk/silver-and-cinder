package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.structure.DeepJigsawStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, SilverAndCinder.MODID);

    public static final DeferredHolder<StructureType<?>, StructureType<DeepJigsawStructure>> DEEP_JIGSAW =
            STRUCTURE_TYPES.register("deep_jigsaw", () -> () -> DeepJigsawStructure.CODEC);

    public static void register(IEventBus bus) {
        STRUCTURE_TYPES.register(bus);
    }
}
