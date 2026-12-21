package com.kaci.silverandcinder;

import com.kaci.silverandcinder.block.entity.CandelabraBlockEntity;
import com.kaci.silverandcinder.block.entity.SilverBellBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, SilverAndCinder.MODID);

    @SuppressWarnings("DataFlowIssue")
    public static final RegistryObject<BlockEntityType<SilverBellBlockEntity>> SILVER_BELL =
            BLOCK_ENTITIES.register("silver_bell", () -> BlockEntityType.Builder
                    .of(SilverBellBlockEntity::new, ModBlocks.SILVER_BELL.get()).build(null));

    @SuppressWarnings("DataFlowIssue")
    public static final RegistryObject<BlockEntityType<CandelabraBlockEntity>> CANDELABRA =
            BLOCK_ENTITIES.register("candelabra", () -> BlockEntityType.Builder
                    .of(CandelabraBlockEntity::new, ModBlocks.SILVER_CANDELABRA.get(), ModBlocks.ROSE_GOLD_CANDELABRA.get())
                    .build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
