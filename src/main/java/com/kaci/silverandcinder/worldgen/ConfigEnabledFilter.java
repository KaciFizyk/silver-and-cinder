package com.kaci.silverandcinder.worldgen;

import com.kaci.silverandcinder.ModPlacementModifiers;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.function.Supplier;

public class ConfigEnabledFilter extends PlacementFilter {

    public enum Option implements StringRepresentable {
        SILVER_ORE("silver_ore", () -> SilverAndCinderConfig.GEN_SILVER_ORE),
        SILVER_VEINS("silver_veins", () -> SilverAndCinderConfig.GEN_SILVER_VEINS),
        ARGENTITE("argentite", () -> SilverAndCinderConfig.GEN_ARGENTITE),
        PYTHRACITE("pythracite", () -> SilverAndCinderConfig.GEN_PYTHRACITE),
        NETHER_QUARTZ_GEODES("nether_quartz_geodes", () -> SilverAndCinderConfig.GEN_NETHER_QUARTZ_GEODES),
        SILVER_MINES("silver_mines", () -> SilverAndCinderConfig.GEN_SILVER_MINES);

        public static final Codec<Option> CODEC = StringRepresentable.fromEnum(Option::values);

        private final String name;
        private final Supplier<ModConfigSpec.BooleanValue> value;

        Option(String name, Supplier<ModConfigSpec.BooleanValue> value) {
            this.name = name;
            this.value = value;
        }

        @Override
        public String getSerializedName() {
            return name;
        }

        public boolean enabled() {
            return SilverAndCinderConfig.get(value.get());
        }
    }

    public static final MapCodec<ConfigEnabledFilter> CODEC =
            Option.CODEC.fieldOf("option").xmap(ConfigEnabledFilter::new, f -> f.option);

    private final Option option;

    public ConfigEnabledFilter(Option option) {
        this.option = option;
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        return option.enabled();
    }

    @Override
    public PlacementModifierType<?> type() {
        return ModPlacementModifiers.CONFIG_ENABLED.get();
    }
}
