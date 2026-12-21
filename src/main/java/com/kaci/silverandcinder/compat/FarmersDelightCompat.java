package com.kaci.silverandcinder.compat;

import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.ModToolTiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.common.item.KnifeItem;

public final class FarmersDelightCompat {
    private FarmersDelightCompat() {}

    public static final DeferredHolder<Item, Item> SILVER_KNIFE = ModItems.ITEMS.register("silver_knife",
            () -> knife(ModToolTiers.SILVER, 2.0f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ROSE_GOLD_KNIFE = ModItems.ITEMS.register("rose_gold_knife",
            () -> knife(ModToolTiers.ROSE_GOLD, 1.5f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLACK_BRONZE_KNIFE = ModItems.ITEMS.register("black_bronze_knife",
            () -> knife(ModToolTiers.BLACK_BRONZE, 3.0f, new Item.Properties()));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_KNIFE = ModItems.ITEMS.register("blazesteel_knife",
            () -> knife(ModToolTiers.BLAZESTEEL, 3.5f, new Item.Properties().fireResistant()));

    public static final DeferredHolder<Item, Item> CINDERSTEEL_KNIFE = ModItems.ITEMS.register("cindersteel_knife",
            () -> knife(ModToolTiers.CINDERSTEEL, 4.5f, new Item.Properties().fireResistant()));

    private static Item knife(Tier tier, float damage, Item.Properties properties) {
        return new KnifeItem(tier, properties.attributes(KnifeItem.createAttributes(tier, damage, -2.0f)));
    }

    public static void init() {}
}
