package com.kaci.silverandcinder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;

public class ModTags {
    public static final TagKey<Block> NEEDS_SILVER_TOOL =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "needs_silver_tool"));

    public static final TagKey<Block> NEEDS_ROSE_GOLD_TOOL =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "needs_rose_gold_tool"));

    public static final TagKey<Block> NEEDS_BLACK_BRONZE_TOOL =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "needs_black_bronze_tool"));

    public static final TagKey<Block> NEEDS_BLAZESTEEL_TOOL =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "needs_blazesteel_tool"));

    public static final TagKey<Block> NEEDS_CINDERSTEEL_TOOL =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "needs_cindersteel_tool"));

    public static final TagKey<Item> BLAZING =
            ItemTags.create(new ResourceLocation(SilverAndCinder.MODID, "blazing"));

    public static final TagKey<Item> MAGMA_WALKERS =
            ItemTags.create(new ResourceLocation(SilverAndCinder.MODID, "magma_walkers"));

    public static final TagKey<Block> REPELS_UNDEAD =
            BlockTags.create(new ResourceLocation(SilverAndCinder.MODID, "repels_undead"));

    public static final TagKey<EntityType<?>> IGNORES_SILVER_LIGHT =
            TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(SilverAndCinder.MODID, "ignores_silver_light"));

    public static final TagKey<Item> UNDEAD_THORNS =
            ItemTags.create(new ResourceLocation(SilverAndCinder.MODID, "undead_thorns"));

    public static final TagKey<Item> UNDEAD_BANE =
            ItemTags.create(new ResourceLocation(SilverAndCinder.MODID, "undead_bane"));

    public static final TagKey<Block> SILVER_MINE_LAMPS =
            TagKey.create(Registries.BLOCK, new ResourceLocation(SilverAndCinder.MODID, "silver_mine_lamps"));

    public static final TagKey<Biome> SILVER_MINE_OAK_WOOD =
            TagKey.create(Registries.BIOME, new ResourceLocation(SilverAndCinder.MODID, "silver_mine_oak_wood"));

    public static final TagKey<Biome> SILVER_MINE_CHERRY_WOOD =
            TagKey.create(Registries.BIOME, new ResourceLocation(SilverAndCinder.MODID, "silver_mine_cherry_wood"));

    public static final TagKey<Biome> SILVER_MINE_STONE_ENTRANCE =
            TagKey.create(Registries.BIOME, new ResourceLocation(SilverAndCinder.MODID, "silver_mine_stone_entrance"));

    public static final TagKey<Structure> ON_SILVER_MINE_MAPS =
            TagKey.create(Registries.STRUCTURE, new ResourceLocation(SilverAndCinder.MODID, "on_silver_mine_maps"));
}
