package com.kaci.silverandcinder;

import com.kaci.silverandcinder.item.custom.*;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ArmorItem;
import java.util.List;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ITEM, SilverAndCinder.MODID);

    public static final DeferredHolder<Item, Item> SILVER_INGOT =
            ITEMS.register("silver_ingot", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> RAW_SILVER =
            ITEMS.register("raw_silver", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_SWORD = ITEMS.register("silver_sword",
            () -> new FractionalSwordItem(ModToolTiers.SILVER, 4.5f, -2.4f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_PICKAXE = ITEMS.register("silver_pickaxe",
            () -> new FractionalPickaxeItem(ModToolTiers.SILVER, 2.5f, -2.8f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_AXE = ITEMS.register("silver_axe",
            () -> new AxeItem(ModToolTiers.SILVER, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.SILVER, 8f, -3.15f))));

    public static final DeferredHolder<Item, Item> SILVER_SHOVEL = ITEMS.register("silver_shovel",
            () -> new ShovelItem(ModToolTiers.SILVER, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.SILVER, 3f, -3.0f))));

    public static final DeferredHolder<Item, Item> SILVER_HOE = ITEMS.register("silver_hoe",
            () -> new FractionalHoeItem(ModToolTiers.SILVER, 0f, -1.5f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_HELMET = ITEMS.register("silver_helmet",
            () -> new ModArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_CHESTPLATE = ITEMS.register("silver_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_LEGGINGS = ITEMS.register("silver_leggings",
            () -> new ModArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_BOOTS = ITEMS.register("silver_boots",
            () -> new ModArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_HORSE_ARMOR = ITEMS.register("silver_horse_armor",
            () -> new ModHorseArmorItem(ModArmorMaterials.SILVER,
                    new Item.Properties().stacksTo(1), List.of()));

    public static final DeferredHolder<Item, Item> SILVER_NUGGET =
            ITEMS.register("silver_nugget", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_INGOT =
            ITEMS.register("rose_gold_ingot", () -> new RoseGoldIngotItem(new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_SWORD = ITEMS.register("rose_gold_sword",
            () -> new FractionalSwordItem(ModToolTiers.ROSE_GOLD, 4.0f, -2.4f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_PICKAXE = ITEMS.register("rose_gold_pickaxe",
            () -> new FractionalPickaxeItem(ModToolTiers.ROSE_GOLD, 2.0f, -2.8f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_AXE = ITEMS.register("rose_gold_axe",
            () -> new AxeItem(ModToolTiers.ROSE_GOLD, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.ROSE_GOLD, 7f, -3.2f))));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_SHOVEL = ITEMS.register("rose_gold_shovel",
            () -> new ShovelItem(ModToolTiers.ROSE_GOLD, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.ROSE_GOLD, 2.5f, -3.0f))));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_HOE = ITEMS.register("rose_gold_hoe",
            () -> new FractionalHoeItem(ModToolTiers.ROSE_GOLD, 0f, -2.0f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_HELMET = ITEMS.register("rose_gold_helmet",
            () -> new PiglinSafeArmorItem(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_CHESTPLATE = ITEMS.register("rose_gold_chestplate",
            () -> new PiglinSafeArmorItem(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_LEGGINGS = ITEMS.register("rose_gold_leggings",
            () -> new PiglinSafeArmorItem(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_BOOTS = ITEMS.register("rose_gold_boots",
            () -> new PiglinSafeArmorItem(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_HORSE_ARMOR = ITEMS.register("rose_gold_horse_armor",
            () -> new ModHorseArmorItem(ModArmorMaterials.ROSE_GOLD,
                    new Item.Properties().stacksTo(1), List.of()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_NUGGET =
            ITEMS.register("rose_gold_nugget", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_BERRIES = ITEMS.register("rose_gold_berries",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(0.5f)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0f)
                    .build())));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_APPLE = ITEMS.register("rose_gold_apple",
            () -> new Item(new Item.Properties()
                    .rarity(Rarity.RARE)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(1.2f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 1), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0f)
                            .build())));

    public static final DeferredHolder<Item, Item> SILVER_ARROW = ITEMS.register("silver_arrow",
            () -> new SilverArrowItem(new Item.Properties()));

    public static final DeferredHolder<Item, Item> SILVER_AMULET = ITEMS.register("silver_amulet",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final int PYTHRACITE_BURN_TIME = 2400;

    public static final DeferredHolder<Item, Item> PYTHRACITE = ITEMS.register("pythracite",
            () -> new FuelItem(new Item.Properties(), PYTHRACITE_BURN_TIME));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_INGOT =
            ITEMS.register("black_bronze_ingot", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_NUGGET =
            ITEMS.register("black_bronze_nugget", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_SWORD = ITEMS.register("black_bronze_sword",
            () -> new FractionalSwordItem(ModToolTiers.BLACK_BRONZE, 5.5f, -2.4f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_PICKAXE = ITEMS.register("black_bronze_pickaxe",
            () -> new FractionalPickaxeItem(ModToolTiers.BLACK_BRONZE, 3.5f, -2.8f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_AXE = ITEMS.register("black_bronze_axe",
            () -> new AxeItem(ModToolTiers.BLACK_BRONZE, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.BLACK_BRONZE, 8f, -3.05f))));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_SHOVEL = ITEMS.register("black_bronze_shovel",
            () -> new ShovelItem(ModToolTiers.BLACK_BRONZE, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.BLACK_BRONZE, 4f, -3.0f))));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_HOE = ITEMS.register("black_bronze_hoe",
            () -> new FractionalHoeItem(ModToolTiers.BLACK_BRONZE, 0f, -1.0f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_HELMET = ITEMS.register("black_bronze_helmet",
            () -> new ModArmorItem(ModArmorMaterials.BLACK_BRONZE, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_CHESTPLATE = ITEMS.register("black_bronze_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.BLACK_BRONZE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_LEGGINGS = ITEMS.register("black_bronze_leggings",
            () -> new ModArmorItem(ModArmorMaterials.BLACK_BRONZE, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_BOOTS = ITEMS.register("black_bronze_boots",
            () -> new ModArmorItem(ModArmorMaterials.BLACK_BRONZE, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_INGOT =
            ITEMS.register("blazesteel_ingot", () -> new Item(new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_SWORD = ITEMS.register("blazesteel_sword",
            () -> new FractionalSwordItem(ModToolTiers.BLAZESTEEL, 6f, -2.4f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_PICKAXE = ITEMS.register("blazesteel_pickaxe",
            () -> new FractionalPickaxeItem(ModToolTiers.BLAZESTEEL, 4f, -2.8f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_AXE = ITEMS.register("blazesteel_axe",
            () -> new AxeItem(ModToolTiers.BLAZESTEEL, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.BLAZESTEEL, 8f, -3.0f)).fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_SHOVEL = ITEMS.register("blazesteel_shovel",
            () -> new ShovelItem(ModToolTiers.BLAZESTEEL, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.BLAZESTEEL, 4.5f, -3.0f)).fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_HOE = ITEMS.register("blazesteel_hoe",
            () -> new FractionalHoeItem(ModToolTiers.BLAZESTEEL, 0f, 0f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_HELMET = ITEMS.register("blazesteel_helmet",
            () -> new ModArmorItem(ModArmorMaterials.BLAZESTEEL, ArmorItem.Type.HELMET, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_CHESTPLATE = ITEMS.register("blazesteel_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.BLAZESTEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_LEGGINGS = ITEMS.register("blazesteel_leggings",
            () -> new ModArmorItem(ModArmorMaterials.BLAZESTEEL, ArmorItem.Type.LEGGINGS, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_BOOTS = ITEMS.register("blazesteel_boots",
            () -> new ModArmorItem(ModArmorMaterials.BLAZESTEEL, ArmorItem.Type.BOOTS, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_HORSE_ARMOR = ITEMS.register("black_bronze_horse_armor",
            () -> new ModHorseArmorItem(ModArmorMaterials.BLACK_BRONZE,
                    new Item.Properties().stacksTo(1),
                    List.of(ArmorBonus.add(ModAttributes.BLAST_RESISTANCE, 20))));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_HORSE_ARMOR = ITEMS.register("blazesteel_horse_armor",
            () -> new ModHorseArmorItem(ModArmorMaterials.BLAZESTEEL,
                    new Item.Properties().stacksTo(1).fireResistant(),
                    List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 40))));

    public static final DeferredHolder<Item, Item> PYTHRACITE_AND_STEEL = ITEMS.register("pythracite_and_steel",
            () -> new PythraciteAndSteelItem(new Item.Properties().durability(128)));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_SWORD = ITEMS.register("cindersteel_sword",
            () -> new FractionalSwordItem(ModToolTiers.CINDERSTEEL, 7f, -2.4f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_PICKAXE = ITEMS.register("cindersteel_pickaxe",
            () -> new FractionalPickaxeItem(ModToolTiers.CINDERSTEEL, 5f, -2.8f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_AXE = ITEMS.register("cindersteel_axe",
            () -> new AxeItem(ModToolTiers.CINDERSTEEL, new Item.Properties().attributes(AxeItem.createAttributes(ModToolTiers.CINDERSTEEL, 9f, -3.0f)).fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_SHOVEL = ITEMS.register("cindersteel_shovel",
            () -> new ShovelItem(ModToolTiers.CINDERSTEEL, new Item.Properties().attributes(ShovelItem.createAttributes(ModToolTiers.CINDERSTEEL, 5.5f, -3.0f)).fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_HOE = ITEMS.register("cindersteel_hoe",
            () -> new FractionalHoeItem(ModToolTiers.CINDERSTEEL, 0f, 0f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_HELMET = ITEMS.register("cindersteel_helmet",
            () -> new ModArmorItem(ModArmorMaterials.CINDERSTEEL, ArmorItem.Type.HELMET, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_CHESTPLATE = ITEMS.register("cindersteel_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.CINDERSTEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_LEGGINGS = ITEMS.register("cindersteel_leggings",
            () -> new ModArmorItem(ModArmorMaterials.CINDERSTEEL, ArmorItem.Type.LEGGINGS, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_BOOTS = ITEMS.register("cindersteel_boots",
            () -> new ModArmorItem(ModArmorMaterials.CINDERSTEEL, ArmorItem.Type.BOOTS, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_HORSE_ARMOR = ITEMS.register("cindersteel_horse_armor",
            () -> new ModHorseArmorItem(ModArmorMaterials.CINDERSTEEL,
                    new Item.Properties().stacksTo(1).fireResistant(),
                    List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 60))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}