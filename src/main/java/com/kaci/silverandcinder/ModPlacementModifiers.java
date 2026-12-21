package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.ConfigEnabledFilter;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModPlacementModifiers {
    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIERS =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, SilverAndCinder.MODID);

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ConfigEnabledFilter>> CONFIG_ENABLED =
            PLACEMENT_MODIFIERS.register("config_enabled", () -> configEnabledType());

    private static PlacementModifierType<ConfigEnabledFilter> configEnabledType() {
        return () -> ConfigEnabledFilter.CODEC;
    }

    public static void register(IEventBus eventBus) {
        PLACEMENT_MODIFIERS.register(eventBus);
    }
}
