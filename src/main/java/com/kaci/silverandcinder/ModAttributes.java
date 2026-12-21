package com.kaci.silverandcinder;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, SilverAndCinder.MODID);

    public static final RegistryObject<Attribute> BLAST_RESISTANCE = ATTRIBUTES.register("generic.blast_resistance",
            () -> new RangedAttribute("attribute.name.silverandcinder.generic.blast_resistance", 0.0, 0.0, 100.0)
                    .setSyncable(true));

    public static final RegistryObject<Attribute> FIRE_RESISTANCE = ATTRIBUTES.register("generic.fire_resistance",
            () -> new RangedAttribute("attribute.name.silverandcinder.generic.fire_resistance", 0.0, 0.0, 100.0)
                    .setSyncable(true));

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }
}
