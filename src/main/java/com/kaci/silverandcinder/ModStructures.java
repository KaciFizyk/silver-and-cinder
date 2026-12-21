package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.structure.DeepJigsawStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, SilverAndCinder.MODID);

    public static final RegistryObject<StructureType<DeepJigsawStructure>> DEEP_JIGSAW =
            STRUCTURE_TYPES.register("deep_jigsaw", () -> () -> DeepJigsawStructure.CODEC);

    public static void register(IEventBus bus) {
        STRUCTURE_TYPES.register(bus);
    }
}
