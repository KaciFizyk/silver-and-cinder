package com.kaci.silverandcinder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, SilverAndCinder.MODID);

    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BREAK = register("block.nether_quartz.break");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_STEP = register("block.nether_quartz.step");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_PLACE = register("block.nether_quartz.place");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_HIT = register("block.nether_quartz.hit");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_FALL = register("block.nether_quartz.fall");

    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BUD_BREAK = register("block.nether_quartz_bud.break");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BUD_STEP = register("block.nether_quartz_bud.step");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BUD_PLACE = register("block.nether_quartz_bud.place");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BUD_HIT = register("block.nether_quartz_bud.hit");
    public static final RegistryObject<SoundEvent> NETHER_QUARTZ_BUD_FALL = register("block.nether_quartz_bud.fall");

    public static final RegistryObject<SoundEvent> PIEZOELECTRIC_BLOCK_ACTIVATE = register("block.piezoelectric_block.activate");

    public static final ForgeSoundType NETHER_QUARTZ = new ForgeSoundType(1.0f, 1.0f,
            NETHER_QUARTZ_BREAK, NETHER_QUARTZ_STEP, NETHER_QUARTZ_PLACE, NETHER_QUARTZ_HIT, NETHER_QUARTZ_FALL);

    public static final ForgeSoundType NETHER_QUARTZ_BUD = new ForgeSoundType(1.0f, 1.0f,
            NETHER_QUARTZ_BUD_BREAK, NETHER_QUARTZ_BUD_STEP, NETHER_QUARTZ_BUD_PLACE, NETHER_QUARTZ_BUD_HIT, NETHER_QUARTZ_BUD_FALL);

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(SilverAndCinder.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
