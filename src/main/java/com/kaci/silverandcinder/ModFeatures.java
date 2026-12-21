package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.SilverVeinFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.FEATURE, SilverAndCinder.MODID);

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SILVER_VEIN =
            FEATURES.register("silver_vein", SilverVeinFeature::new);
}
