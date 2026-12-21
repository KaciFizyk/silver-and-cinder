package com.kaci.silverandcinder.loot;

import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public final class RoseGoldBartering {
    private RoseGoldBartering() {}

    public static final ResourceKey<LootTable> LOOT_TABLE = ResourceKey.create(Registries.LOOT_TABLE,
            ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "gameplay/rose_gold_bartering"));

    public static final ThreadLocal<Boolean> PAID_WITH_ROSE_GOLD = ThreadLocal.withInitial(() -> false);
}
