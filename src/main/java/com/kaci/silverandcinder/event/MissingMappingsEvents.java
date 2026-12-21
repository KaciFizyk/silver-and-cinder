package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModBlocks;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;

/**
 * Przekierowanie zmienionych ID: przy wczytaniu świata Forge pyta o wpisy, których już nie ma w rejestrze.
 * Stare "silverandcinder:silver_lamp" zamieniamy na nowe "silver_bulb" - postawione bloki i przedmioty w ekwipunku zostają.
 */
@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MissingMappingsEvents {
    @SubscribeEvent
    public static void onMissingMappings(MissingMappingsEvent event) {
        for (MissingMappingsEvent.Mapping<net.minecraft.world.level.block.Block> mapping
                : event.getMappings(ForgeRegistries.Keys.BLOCKS, SilverAndCinder.MODID)) {
            if (mapping.getKey().getPath().equals("silver_lamp")) mapping.remap(ModBlocks.SILVER_BULB.get());
        }
        for (MissingMappingsEvent.Mapping<net.minecraft.world.item.Item> mapping
                : event.getMappings(ForgeRegistries.Keys.ITEMS, SilverAndCinder.MODID)) {
            if (mapping.getKey().getPath().equals("silver_lamp")) mapping.remap(ModBlocks.SILVER_BULB.get().asItem());
        }
    }
}
