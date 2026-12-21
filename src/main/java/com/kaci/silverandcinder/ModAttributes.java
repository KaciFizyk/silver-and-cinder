package com.kaci.silverandcinder;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ATTRIBUTE, SilverAndCinder.MODID);

    public static final DeferredHolder<Attribute, Attribute> BLAST_RESISTANCE = ATTRIBUTES.register("generic.blast_resistance",
            () -> new RangedAttribute("attribute.name.silverandcinder.generic.blast_resistance", 0.0, 0.0, 100.0)
                    .setSyncable(true));

    public static final DeferredHolder<Attribute, Attribute> FIRE_RESISTANCE = ATTRIBUTES.register("generic.fire_resistance",
            () -> new RangedAttribute("attribute.name.silverandcinder.generic.fire_resistance", 0.0, 0.0, 100.0)
                    .setSyncable(true));

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }
}
