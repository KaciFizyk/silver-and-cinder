package com.kaci.silverandcinder;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier SILVER = new SimpleTier(BlockTags.INCORRECT_FOR_IRON_TOOL,
            191, 7f, 0f, 19, () -> Ingredient.of(ModItems.SILVER_INGOT.get()));

    public static final Tier ROSE_GOLD = new SimpleTier(BlockTags.INCORRECT_FOR_STONE_TOOL,
            125, 11f, 0f, 21, () -> Ingredient.of(ModItems.ROSE_GOLD_INGOT.get()));

    public static final Tier BLACK_BRONZE = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            720, 7f, 0f, 20, () -> Ingredient.of(ModItems.BLACK_BRONZE_INGOT.get()));

    public static final Tier BLAZESTEEL = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1246, 8f, 0f, 10, () -> Ingredient.of(ModItems.BLAZESTEEL_INGOT.get()));

    public static final Tier CINDERSTEEL = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1620, 9f, 0f, 15, () -> Ingredient.of(Items.NETHERITE_INGOT));
}
