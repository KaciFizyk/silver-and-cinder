package com.kaci.silverandcinder;

import com.google.common.collect.ImmutableSet;
import com.kaci.silverandcinder.block.SilverBulbBlock;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModPoiTypes {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.POINT_OF_INTEREST_TYPE, SilverAndCinder.MODID);

    public static final DeferredHolder<PoiType, PoiType> SILVER_LIGHT = POI_TYPES.register("silver_light", () -> {
        Set<BlockState> states = Stream.concat(
                ModBlocks.SILVER_BULB.get().getStateDefinition().getPossibleStates().stream()
                        .filter(state -> state.getValue(SilverBulbBlock.LIT)),
                ModBlocks.SILVER_LANTERN.get().getStateDefinition().getPossibleStates().stream()
        ).collect(Collectors.toSet());
        return new PoiType(ImmutableSet.copyOf(states), 0, 1);
    });

    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
    }
}
