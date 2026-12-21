package com.kaci.silverandcinder;

import com.kaci.silverandcinder.entity.SilverArrowEntity;
import com.kaci.silverandcinder.entity.PrimedExplosiveBarrel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, SilverAndCinder.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<SilverArrowEntity>> SILVER_ARROW =
            ENTITY_TYPES.register("silver_arrow", () -> EntityType.Builder
                    .<SilverArrowEntity>of(SilverArrowEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build("silver_arrow"));

    public static final DeferredHolder<EntityType<?>, EntityType<PrimedExplosiveBarrel>> EXPLOSIVE_BARREL =
            ENTITY_TYPES.register("explosive_barrel", () -> EntityType.Builder
                    .<PrimedExplosiveBarrel>of(PrimedExplosiveBarrel::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.98f, 0.98f)
                    .clientTrackingRange(10)
                    .updateInterval(10)
                    .build("explosive_barrel"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
