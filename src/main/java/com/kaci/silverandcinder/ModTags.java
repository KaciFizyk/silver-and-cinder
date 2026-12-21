package com.kaci.silverandcinder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> NEEDS_SILVER_TOOL =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "needs_silver_tool"));

    public static final TagKey<Block> NEEDS_ROSE_GOLD_TOOL =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "needs_rose_gold_tool"));

    public static final TagKey<Block> NEEDS_BLACK_BRONZE_TOOL =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "needs_black_bronze_tool"));

    public static final TagKey<Block> NEEDS_BLAZESTEEL_TOOL =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "needs_blazesteel_tool"));

    public static final TagKey<Block> NEEDS_CINDERSTEEL_TOOL =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "needs_cindersteel_tool"));

    public static final TagKey<Item> BLAZING =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "blazing"));

    public static final TagKey<Item> MAGMA_WALKERS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "magma_walkers"));

    public static final TagKey<Block> REPELS_UNDEAD =
            BlockTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "repels_undead"));

    public static final TagKey<EntityType<?>> IGNORES_SILVER_LIGHT =
            TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "ignores_silver_light"));

    public static final TagKey<Item> UNDEAD_THORNS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "undead_thorns"));

    public static final TagKey<Item> UNDEAD_BANE =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "undead_bane"));
}
