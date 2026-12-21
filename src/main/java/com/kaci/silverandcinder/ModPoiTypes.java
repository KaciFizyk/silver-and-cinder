package com.kaci.silverandcinder;

import com.google.common.collect.ImmutableSet;
import com.kaci.silverandcinder.block.SilverBulbBlock;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModPoiTypes {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, SilverAndCinder.MODID);

    public static final RegistryObject<PoiType> SILVER_LIGHT = POI_TYPES.register("silver_light", () -> {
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
