package com.kaci.silverandcinder;

import com.kaci.silverandcinder.entity.SilverArrowEntity;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@Mod(SilverAndCinder.MODID)
public class SilverAndCinder
{
    public static final String MODID = "silverandcinder";

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<CreativeModeTab> SILVER_AND_CINDER_TAB = CREATIVE_MODE_TABS.register("silverandcinder_tab", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .icon(() -> ModItems.SILVER_INGOT.get().getDefaultInstance())
            .title(Component.translatable("creativetab.silverandcinder_tab"))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.RAW_SILVER.get());
                output.accept(ModItems.SILVER_NUGGET.get());
                output.accept(ModItems.SILVER_INGOT.get());

                output.accept(ModBlocks.SILVER_ORE.get());
                output.accept(ModBlocks.DEEPSLATE_SILVER_ORE.get());
                output.accept(ModBlocks.RAW_SILVER_BLOCK.get());

                output.accept(ModBlocks.SILVER_BLOCK.get());
                output.accept(ModBlocks.CUT_SILVER.get());
                output.accept(ModBlocks.CUT_SILVER_STAIRS.get());
                output.accept(ModBlocks.CUT_SILVER_SLAB.get());
                output.accept(ModBlocks.CHISELED_SILVER.get());
                output.accept(ModBlocks.SILVER_GRATE.get());
                output.accept(ModBlocks.SILVER_BULB.get());

                output.accept(ModBlocks.SILVER_DOOR.get());
                output.accept(ModBlocks.SILVER_TRAPDOOR.get());
                output.accept(ModBlocks.SILVER_PRESSURE_PLATE.get());
                output.accept(ModBlocks.SILVER_CHAIN.get());
                output.accept(ModBlocks.SILVER_LANTERN.get());
                output.accept(ModBlocks.SILVER_CANDELABRA.get());
                output.accept(ModBlocks.SILVER_BELL.get());

                output.accept(ModItems.SILVER_SWORD.get());
                output.accept(ModItems.SILVER_PICKAXE.get());
                output.accept(ModItems.SILVER_AXE.get());
                output.accept(ModItems.SILVER_SHOVEL.get());
                output.accept(ModItems.SILVER_HOE.get());
                if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) output.accept(com.kaci.silverandcinder.compat.FarmersDelightCompat.SILVER_KNIFE.get());
                output.accept(ModItems.SILVER_ARROW.get());
                output.accept(ModItems.SILVER_HELMET.get());
                output.accept(ModItems.SILVER_CHESTPLATE.get());
                output.accept(ModItems.SILVER_LEGGINGS.get());
                output.accept(ModItems.SILVER_BOOTS.get());
                output.accept(ModItems.SILVER_HORSE_ARMOR.get());
                output.accept(ModItems.SILVER_AMULET.get());

                output.accept(ModItems.ROSE_GOLD_NUGGET.get());
                output.accept(ModItems.ROSE_GOLD_INGOT.get());
                output.accept(ModBlocks.ROSE_GOLD_BLOCK.get());
                output.accept(ModBlocks.ROSE_GOLD_CHAIN.get());
                output.accept(ModBlocks.ROSE_GOLD_LANTERN.get());
                output.accept(ModBlocks.ROSE_GOLD_CANDELABRA.get());
                output.accept(ModBlocks.ROSE_GOLD_FLOWER_POT.get());
                output.accept(ModItems.ROSE_GOLD_SWORD.get());
                output.accept(ModItems.ROSE_GOLD_PICKAXE.get());
                output.accept(ModItems.ROSE_GOLD_AXE.get());
                output.accept(ModItems.ROSE_GOLD_SHOVEL.get());
                output.accept(ModItems.ROSE_GOLD_HOE.get());
                if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) output.accept(com.kaci.silverandcinder.compat.FarmersDelightCompat.ROSE_GOLD_KNIFE.get());
                output.accept(ModItems.ROSE_GOLD_HELMET.get());
                output.accept(ModItems.ROSE_GOLD_CHESTPLATE.get());
                output.accept(ModItems.ROSE_GOLD_LEGGINGS.get());
                output.accept(ModItems.ROSE_GOLD_BOOTS.get());
                output.accept(ModItems.ROSE_GOLD_HORSE_ARMOR.get());
                output.accept(ModItems.ROSE_GOLD_BERRIES.get());
                output.accept(ModItems.ROSE_GOLD_APPLE.get());

                output.accept(ModItems.BLACK_BRONZE_NUGGET.get());
                output.accept(ModItems.BLACK_BRONZE_INGOT.get());
                output.accept(ModBlocks.BLACK_BRONZE_BLOCK.get());
                output.accept(ModBlocks.BLACK_BRONZE_CHAIN.get());
                output.accept(ModBlocks.BLACK_BRONZE_LANTERN.get());
                output.accept(ModItems.BLACK_BRONZE_SWORD.get());
                output.accept(ModItems.BLACK_BRONZE_PICKAXE.get());
                output.accept(ModItems.BLACK_BRONZE_AXE.get());
                output.accept(ModItems.BLACK_BRONZE_SHOVEL.get());
                output.accept(ModItems.BLACK_BRONZE_HOE.get());
                if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) output.accept(com.kaci.silverandcinder.compat.FarmersDelightCompat.BLACK_BRONZE_KNIFE.get());
                output.accept(ModItems.BLACK_BRONZE_HELMET.get());
                output.accept(ModItems.BLACK_BRONZE_CHESTPLATE.get());
                output.accept(ModItems.BLACK_BRONZE_LEGGINGS.get());
                output.accept(ModItems.BLACK_BRONZE_BOOTS.get());
                output.accept(ModItems.BLACK_BRONZE_HORSE_ARMOR.get());

                output.accept(ModItems.PYTHRACITE.get());
                output.accept(ModBlocks.NETHER_PYTHRACITE_ORE.get());
                output.accept(ModBlocks.BLACKSTONE_PYTHRACITE_ORE.get());
                output.accept(ModBlocks.PYTHRACITE_BLOCK.get());

                output.accept(ModItems.BLAZESTEEL_INGOT.get());
                output.accept(ModBlocks.BLAZESTEEL_BLOCK.get());
                output.accept(ModItems.BLAZESTEEL_SWORD.get());
                output.accept(ModItems.BLAZESTEEL_PICKAXE.get());
                output.accept(ModItems.BLAZESTEEL_AXE.get());
                output.accept(ModItems.BLAZESTEEL_SHOVEL.get());
                output.accept(ModItems.BLAZESTEEL_HOE.get());
                if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) output.accept(com.kaci.silverandcinder.compat.FarmersDelightCompat.BLAZESTEEL_KNIFE.get());
                output.accept(ModItems.BLAZESTEEL_HELMET.get());
                output.accept(ModItems.BLAZESTEEL_CHESTPLATE.get());
                output.accept(ModItems.BLAZESTEEL_LEGGINGS.get());
                output.accept(ModItems.BLAZESTEEL_BOOTS.get());
                output.accept(ModItems.BLAZESTEEL_HORSE_ARMOR.get());
                output.accept(ModItems.PYTHRACITE_AND_STEEL.get());

                output.accept(ModItems.CINDERSTEEL_SWORD.get());
                output.accept(ModItems.CINDERSTEEL_PICKAXE.get());
                output.accept(ModItems.CINDERSTEEL_AXE.get());
                output.accept(ModItems.CINDERSTEEL_SHOVEL.get());
                output.accept(ModItems.CINDERSTEEL_HOE.get());
                if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) output.accept(com.kaci.silverandcinder.compat.FarmersDelightCompat.CINDERSTEEL_KNIFE.get());
                output.accept(ModItems.CINDERSTEEL_HELMET.get());
                output.accept(ModItems.CINDERSTEEL_CHESTPLATE.get());
                output.accept(ModItems.CINDERSTEEL_LEGGINGS.get());
                output.accept(ModItems.CINDERSTEEL_BOOTS.get());
                output.accept(ModItems.CINDERSTEEL_HORSE_ARMOR.get());

                output.accept(ModBlocks.EXPLOSIVE_BARREL.get());

                output.accept(ModBlocks.ARGENTITE.get());
                output.accept(ModBlocks.ARGENTITE_STAIRS.get());
                output.accept(ModBlocks.ARGENTITE_SLAB.get());
                output.accept(ModBlocks.ARGENTITE_WALL.get());
                output.accept(ModBlocks.POLISHED_ARGENTITE.get());
                output.accept(ModBlocks.POLISHED_ARGENTITE_STAIRS.get());
                output.accept(ModBlocks.POLISHED_ARGENTITE_SLAB.get());

                output.accept(ModBlocks.NETHER_QUARTZ_GEODE_BLOCK.get());
                output.accept(ModBlocks.BUDDING_NETHER_QUARTZ.get());
                output.accept(ModBlocks.SMALL_NETHER_QUARTZ_BUD.get());
                output.accept(ModBlocks.MEDIUM_NETHER_QUARTZ_BUD.get());
                output.accept(ModBlocks.LARGE_NETHER_QUARTZ_BUD.get());
                output.accept(ModBlocks.NETHER_QUARTZ_CLUSTER.get());
                output.accept(ModBlocks.PIEZOELECTRIC_BLOCK.get());

            }).build());

    public SilverAndCinder(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) {
            com.kaci.silverandcinder.compat.FarmersDelightCompat.init();
        }
        ModItems.register(modEventBus);
        ModSounds.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModPlacementModifiers.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModEntities.register(modEventBus);
        ModAttributes.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModPoiTypes.register(modEventBus);
        ModProcessors.register(modEventBus);
        ModStructures.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        context.registerConfig(net.minecraftforge.fml.config.ModConfig.Type.COMMON, SilverAndCinderConfig.SPEC);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> com.kaci.silverandcinder.ai.SilverPathing.SILVER.name());
        event.enqueueWork(() -> ModBlocks.ROSE_GOLD_POTTED.forEach((plant, potted) ->
                ((net.minecraft.world.level.block.FlowerPotBlock) ModBlocks.ROSE_GOLD_FLOWER_POT.get())
                        .addPlant(net.minecraftforge.registries.ForgeRegistries.BLOCKS.getKey(plant), potted)));
        event.enqueueWork(() -> DispenserBlock.registerBehavior(ModItems.PYTHRACITE_AND_STEEL.get(),
                new com.kaci.silverandcinder.item.custom.IgniterDispenseBehavior()));
        event.enqueueWork(() -> DispenserBlock.registerBehavior(ModItems.SILVER_ARROW.get(),
                new AbstractProjectileDispenseBehavior() {
                    @Override
                    protected Projectile getProjectile(Level level, Position pos, ItemStack stack) {
                        SilverArrowEntity arrow = new SilverArrowEntity(level, pos.x(), pos.y(), pos.z());
                        arrow.pickup = AbstractArrow.Pickup.ALLOWED;
                        return arrow;
                    }
                }));
    }
}
