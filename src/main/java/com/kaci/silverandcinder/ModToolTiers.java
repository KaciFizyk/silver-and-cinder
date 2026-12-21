package com.kaci.silverandcinder;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    public static final Tier SILVER = TierSortingRegistry.registerTier(
            new ForgeTier(2, 191, 7f, 0f, 19,
                    ModTags.NEEDS_SILVER_TOOL,
                    () -> Ingredient.of(ModItems.SILVER_INGOT.get())),
            new ResourceLocation(SilverAndCinder.MODID, "silver"),
            List.of(Tiers.IRON),
            List.of(Tiers.DIAMOND));

    public static final Tier ROSE_GOLD = TierSortingRegistry.registerTier(
            new ForgeTier(1, 125, 11f, 0f, 21,
                    ModTags.NEEDS_ROSE_GOLD_TOOL,
                    () -> Ingredient.of(ModItems.ROSE_GOLD_INGOT.get())),
            new ResourceLocation(SilverAndCinder.MODID, "rose_gold"),
            List.of(Tiers.GOLD),
            List.of(Tiers.IRON));

    public static final Tier BLACK_BRONZE = TierSortingRegistry.registerTier(
            new ForgeTier(3, 720, 7f, 0f, 20,
                    ModTags.NEEDS_BLACK_BRONZE_TOOL,
                    () -> Ingredient.of(ModItems.BLACK_BRONZE_INGOT.get())),
            new ResourceLocation(SilverAndCinder.MODID, "black_bronze"),
            List.of(Tiers.DIAMOND),
            List.of(Tiers.NETHERITE));

    public static final Tier BLAZESTEEL = TierSortingRegistry.registerTier(
            new ForgeTier(3, 1246, 8f, 0f, 10,
                    ModTags.NEEDS_BLAZESTEEL_TOOL,
                    () -> Ingredient.of(ModItems.BLAZESTEEL_INGOT.get())),
            new ResourceLocation(SilverAndCinder.MODID, "blazesteel"),
            List.of(Tiers.DIAMOND),
            List.of(Tiers.NETHERITE));

    public static final Tier CINDERSTEEL = TierSortingRegistry.registerTier(
            new ForgeTier(4, 1620, 9f, 0f, 15,
                    ModTags.NEEDS_CINDERSTEEL_TOOL,
                    () -> Ingredient.of(Items.NETHERITE_INGOT)),
            new ResourceLocation(SilverAndCinder.MODID, "cindersteel"),
            List.of(Tiers.NETHERITE),
            List.of());
}
