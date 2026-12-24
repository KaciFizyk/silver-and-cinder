package com.kaci.silverandcinder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, SilverAndCinder.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BREAK = register("block.nether_quartz.break");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_STEP = register("block.nether_quartz.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_PLACE = register("block.nether_quartz.place");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_HIT = register("block.nether_quartz.hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_FALL = register("block.nether_quartz.fall");

    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BUD_BREAK = register("block.nether_quartz_bud.break");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BUD_STEP = register("block.nether_quartz_bud.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BUD_PLACE = register("block.nether_quartz_bud.place");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BUD_HIT = register("block.nether_quartz_bud.hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> NETHER_QUARTZ_BUD_FALL = register("block.nether_quartz_bud.fall");

    public static final DeferredHolder<SoundEvent, SoundEvent> PIEZOELECTRIC_BLOCK_ACTIVATE = register("block.piezoelectric_block.activate");

    public static final DeferredSoundType NETHER_QUARTZ = new DeferredSoundType(1.0f, 1.0f,
            NETHER_QUARTZ_BREAK, NETHER_QUARTZ_STEP, NETHER_QUARTZ_PLACE, NETHER_QUARTZ_HIT, NETHER_QUARTZ_FALL);

    public static final DeferredSoundType NETHER_QUARTZ_BUD = new DeferredSoundType(1.0f, 1.0f,
            NETHER_QUARTZ_BUD_BREAK, NETHER_QUARTZ_BUD_STEP, NETHER_QUARTZ_BUD_PLACE, NETHER_QUARTZ_BUD_HIT, NETHER_QUARTZ_BUD_FALL);

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name,
                () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
