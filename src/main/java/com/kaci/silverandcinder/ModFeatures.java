package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.SilverVeinFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, SilverAndCinder.MODID);

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> SILVER_VEIN =
            FEATURES.register("silver_vein", SilverVeinFeature::new);
}
