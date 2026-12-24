package com.kaci.silverandcinder;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import com.kaci.silverandcinder.item.custom.FuelBlockItem;
import net.minecraft.util.valueproviders.UniformInt;
import com.kaci.silverandcinder.block.CandelabraBlock;
import com.kaci.silverandcinder.block.CandelabraCandleBlock;
import com.kaci.silverandcinder.block.GrateBlock;
import com.kaci.silverandcinder.block.ExplosiveBarrelBlock;
import net.minecraft.world.level.block.Blocks;
import com.kaci.silverandcinder.block.SilverBulbBlock;
import com.kaci.silverandcinder.block.SilverBellBlock;
import com.kaci.silverandcinder.block.SilverPressurePlateBlock;
import com.kaci.silverandcinder.block.PiezoelectricBlock;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.ChainBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.BLOCK, SilverAndCinder.MODID);

    public static final DeferredHolder<Block, Block> SILVER_ORE = registerBlock("silver_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredHolder<Block, Block> DEEPSLATE_SILVER_ORE = registerBlock("deepslate_silver_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(4.5f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredHolder<Block, Block> SILVER_BLOCK = registerBlock("silver_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(3f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Block, Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .strength(5f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredHolder<Block, Block> ROSE_GOLD_BLOCK = registerBlock("rose_gold_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(3f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Block, Block> BLACK_BRONZE_BLOCK = registerBlock("black_bronze_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(5f, 7f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Block, Block> CUT_SILVER = registerBlock("cut_silver",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(3f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Block, Block> CUT_SILVER_STAIRS = registerBlock("cut_silver_stairs",
            () -> new StairBlock(CUT_SILVER.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(CUT_SILVER.get())));

    public static final DeferredHolder<Block, Block> CUT_SILVER_SLAB = registerBlock("cut_silver_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(CUT_SILVER.get())));

    public static final DeferredHolder<Block, Block> SILVER_GRATE = registerBlock("silver_grate",
            () -> new GrateBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, type) -> false)
                    .isRedstoneConductor((state, level, pos) -> false)
                    .isSuffocating((state, level, pos) -> false)
                    .isViewBlocking((state, level, pos) -> false)));

    public static final DeferredHolder<Block, Block> CHISELED_SILVER = registerBlock("chiseled_silver",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(CUT_SILVER.get())));

    public static final DeferredHolder<Block, Block> SILVER_BULB = registerBlock("silver_bulb",
            () -> new SilverBulbBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(3f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)
                    .lightLevel(state -> state.getValue(SilverBulbBlock.LIT) ? 15 : 0)
                    .isRedstoneConductor((state, level, pos) -> false)));

    public static final DeferredHolder<Block, Block> SILVER_CANDELABRA = registerBlock("silver_candelabra",
            () -> new CandelabraBlock(candelabraProperties().lightLevel(CandelabraBlock::lightLevel)));

    public static final DeferredHolder<Block, Block> ROSE_GOLD_CANDELABRA = registerBlock("rose_gold_candelabra",
            () -> new CandelabraBlock(candelabraProperties().lightLevel(CandelabraBlock::lightLevel)));

    public static final Map<Block, DeferredHolder<Block, Block>> CANDELABRA_BY_CANDLE = new LinkedHashMap<>();
    public static final Map<Block, DeferredHolder<Block, Block>> ROSE_GOLD_CANDELABRA_BY_CANDLE = new LinkedHashMap<>();
    static {
        CANDELABRA_BY_CANDLE.put(Blocks.CANDLE, registerCandelabraVariant("candle_silver_candelabra", Blocks.CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.WHITE_CANDLE, registerCandelabraVariant("white_candle_silver_candelabra", Blocks.WHITE_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.ORANGE_CANDLE, registerCandelabraVariant("orange_candle_silver_candelabra", Blocks.ORANGE_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.MAGENTA_CANDLE, registerCandelabraVariant("magenta_candle_silver_candelabra", Blocks.MAGENTA_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.LIGHT_BLUE_CANDLE, registerCandelabraVariant("light_blue_candle_silver_candelabra", Blocks.LIGHT_BLUE_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.YELLOW_CANDLE, registerCandelabraVariant("yellow_candle_silver_candelabra", Blocks.YELLOW_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.LIME_CANDLE, registerCandelabraVariant("lime_candle_silver_candelabra", Blocks.LIME_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.PINK_CANDLE, registerCandelabraVariant("pink_candle_silver_candelabra", Blocks.PINK_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.GRAY_CANDLE, registerCandelabraVariant("gray_candle_silver_candelabra", Blocks.GRAY_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.LIGHT_GRAY_CANDLE, registerCandelabraVariant("light_gray_candle_silver_candelabra", Blocks.LIGHT_GRAY_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.CYAN_CANDLE, registerCandelabraVariant("cyan_candle_silver_candelabra", Blocks.CYAN_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.PURPLE_CANDLE, registerCandelabraVariant("purple_candle_silver_candelabra", Blocks.PURPLE_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.BLUE_CANDLE, registerCandelabraVariant("blue_candle_silver_candelabra", Blocks.BLUE_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.BROWN_CANDLE, registerCandelabraVariant("brown_candle_silver_candelabra", Blocks.BROWN_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.GREEN_CANDLE, registerCandelabraVariant("green_candle_silver_candelabra", Blocks.GREEN_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.RED_CANDLE, registerCandelabraVariant("red_candle_silver_candelabra", Blocks.RED_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));
        CANDELABRA_BY_CANDLE.put(Blocks.BLACK_CANDLE, registerCandelabraVariant("black_candle_silver_candelabra", Blocks.BLACK_CANDLE, () -> ModBlocks.SILVER_CANDELABRA.get()));

        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.CANDLE, registerCandelabraVariant("candle_rose_gold_candelabra", Blocks.CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.WHITE_CANDLE, registerCandelabraVariant("white_candle_rose_gold_candelabra", Blocks.WHITE_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.ORANGE_CANDLE, registerCandelabraVariant("orange_candle_rose_gold_candelabra", Blocks.ORANGE_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.MAGENTA_CANDLE, registerCandelabraVariant("magenta_candle_rose_gold_candelabra", Blocks.MAGENTA_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.LIGHT_BLUE_CANDLE, registerCandelabraVariant("light_blue_candle_rose_gold_candelabra", Blocks.LIGHT_BLUE_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.YELLOW_CANDLE, registerCandelabraVariant("yellow_candle_rose_gold_candelabra", Blocks.YELLOW_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.LIME_CANDLE, registerCandelabraVariant("lime_candle_rose_gold_candelabra", Blocks.LIME_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.PINK_CANDLE, registerCandelabraVariant("pink_candle_rose_gold_candelabra", Blocks.PINK_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.GRAY_CANDLE, registerCandelabraVariant("gray_candle_rose_gold_candelabra", Blocks.GRAY_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.LIGHT_GRAY_CANDLE, registerCandelabraVariant("light_gray_candle_rose_gold_candelabra", Blocks.LIGHT_GRAY_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.CYAN_CANDLE, registerCandelabraVariant("cyan_candle_rose_gold_candelabra", Blocks.CYAN_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.PURPLE_CANDLE, registerCandelabraVariant("purple_candle_rose_gold_candelabra", Blocks.PURPLE_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.BLUE_CANDLE, registerCandelabraVariant("blue_candle_rose_gold_candelabra", Blocks.BLUE_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.BROWN_CANDLE, registerCandelabraVariant("brown_candle_rose_gold_candelabra", Blocks.BROWN_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.GREEN_CANDLE, registerCandelabraVariant("green_candle_rose_gold_candelabra", Blocks.GREEN_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.RED_CANDLE, registerCandelabraVariant("red_candle_rose_gold_candelabra", Blocks.RED_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
        ROSE_GOLD_CANDELABRA_BY_CANDLE.put(Blocks.BLACK_CANDLE, registerCandelabraVariant("black_candle_rose_gold_candelabra", Blocks.BLACK_CANDLE, () -> ModBlocks.ROSE_GOLD_CANDELABRA.get()));
    }

    private static BlockBehaviour.Properties candelabraProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(2f, 3f)
                .sound(SoundType.METAL)
                .noOcclusion()
                .pushReaction(PushReaction.DESTROY);
    }

    private static DeferredHolder<Block, Block> registerCandelabraVariant(String name, Block candle, Supplier<Block> emptyCandelabra) {
        return BLOCKS.register(name, () -> new CandelabraCandleBlock(candle, emptyCandelabra, candelabraProperties()
                .lightLevel(state -> state.getValue(CandelabraCandleBlock.LIT)
                        ? 4 * state.getValue(CandelabraCandleBlock.CANDLES) : 0)));
    }

    public static final DeferredHolder<Block, Block> BLAZESTEEL_BLOCK = BLOCKS.register("blazesteel_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(5f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Item, Item> BLAZESTEEL_BLOCK_ITEM = ModItems.ITEMS.register("blazesteel_block",
            () -> new BlockItem(BLAZESTEEL_BLOCK.get(), new Item.Properties().fireResistant()));

    public static final DeferredHolder<Block, Block> SILVER_BELL = registerBlock("silver_bell",
            () -> new SilverBellBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(5f)
                    .sound(SoundType.ANVIL)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> ROSE_GOLD_FLOWER_POT = registerBlock("rose_gold_flower_pot",
            () -> new FlowerPotBlock(null, () -> Blocks.AIR, flowerPotProperties()));

    public static final Map<Block, DeferredHolder<Block, Block>> ROSE_GOLD_POTTED = new LinkedHashMap<>();
    static {
        ROSE_GOLD_POTTED.put(Blocks.TORCHFLOWER, registerRoseGoldPotted("torchflower", () -> Blocks.TORCHFLOWER));
        ROSE_GOLD_POTTED.put(Blocks.OAK_SAPLING, registerRoseGoldPotted("oak_sapling", () -> Blocks.OAK_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.SPRUCE_SAPLING, registerRoseGoldPotted("spruce_sapling", () -> Blocks.SPRUCE_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.BIRCH_SAPLING, registerRoseGoldPotted("birch_sapling", () -> Blocks.BIRCH_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.JUNGLE_SAPLING, registerRoseGoldPotted("jungle_sapling", () -> Blocks.JUNGLE_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.ACACIA_SAPLING, registerRoseGoldPotted("acacia_sapling", () -> Blocks.ACACIA_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.CHERRY_SAPLING, registerRoseGoldPotted("cherry_sapling", () -> Blocks.CHERRY_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.DARK_OAK_SAPLING, registerRoseGoldPotted("dark_oak_sapling", () -> Blocks.DARK_OAK_SAPLING));
        ROSE_GOLD_POTTED.put(Blocks.MANGROVE_PROPAGULE, registerRoseGoldPotted("mangrove_propagule", () -> Blocks.MANGROVE_PROPAGULE));
        ROSE_GOLD_POTTED.put(Blocks.FERN, registerRoseGoldPotted("fern", () -> Blocks.FERN));
        ROSE_GOLD_POTTED.put(Blocks.DANDELION, registerRoseGoldPotted("dandelion", () -> Blocks.DANDELION));
        ROSE_GOLD_POTTED.put(Blocks.POPPY, registerRoseGoldPotted("poppy", () -> Blocks.POPPY));
        ROSE_GOLD_POTTED.put(Blocks.BLUE_ORCHID, registerRoseGoldPotted("blue_orchid", () -> Blocks.BLUE_ORCHID));
        ROSE_GOLD_POTTED.put(Blocks.ALLIUM, registerRoseGoldPotted("allium", () -> Blocks.ALLIUM));
        ROSE_GOLD_POTTED.put(Blocks.AZURE_BLUET, registerRoseGoldPotted("azure_bluet", () -> Blocks.AZURE_BLUET));
        ROSE_GOLD_POTTED.put(Blocks.RED_TULIP, registerRoseGoldPotted("red_tulip", () -> Blocks.RED_TULIP));
        ROSE_GOLD_POTTED.put(Blocks.ORANGE_TULIP, registerRoseGoldPotted("orange_tulip", () -> Blocks.ORANGE_TULIP));
        ROSE_GOLD_POTTED.put(Blocks.WHITE_TULIP, registerRoseGoldPotted("white_tulip", () -> Blocks.WHITE_TULIP));
        ROSE_GOLD_POTTED.put(Blocks.PINK_TULIP, registerRoseGoldPotted("pink_tulip", () -> Blocks.PINK_TULIP));
        ROSE_GOLD_POTTED.put(Blocks.OXEYE_DAISY, registerRoseGoldPotted("oxeye_daisy", () -> Blocks.OXEYE_DAISY));
        ROSE_GOLD_POTTED.put(Blocks.CORNFLOWER, registerRoseGoldPotted("cornflower", () -> Blocks.CORNFLOWER));
        ROSE_GOLD_POTTED.put(Blocks.LILY_OF_THE_VALLEY, registerRoseGoldPotted("lily_of_the_valley", () -> Blocks.LILY_OF_THE_VALLEY));
        ROSE_GOLD_POTTED.put(Blocks.WITHER_ROSE, registerRoseGoldPotted("wither_rose", () -> Blocks.WITHER_ROSE));
        ROSE_GOLD_POTTED.put(Blocks.RED_MUSHROOM, registerRoseGoldPotted("red_mushroom", () -> Blocks.RED_MUSHROOM));
        ROSE_GOLD_POTTED.put(Blocks.BROWN_MUSHROOM, registerRoseGoldPotted("brown_mushroom", () -> Blocks.BROWN_MUSHROOM));
        ROSE_GOLD_POTTED.put(Blocks.DEAD_BUSH, registerRoseGoldPotted("dead_bush", () -> Blocks.DEAD_BUSH));
        ROSE_GOLD_POTTED.put(Blocks.CACTUS, registerRoseGoldPotted("cactus", () -> Blocks.CACTUS));
        ROSE_GOLD_POTTED.put(Blocks.BAMBOO, registerRoseGoldPotted("bamboo", () -> Blocks.BAMBOO));
        ROSE_GOLD_POTTED.put(Blocks.CRIMSON_FUNGUS, registerRoseGoldPotted("crimson_fungus", () -> Blocks.CRIMSON_FUNGUS));
        ROSE_GOLD_POTTED.put(Blocks.WARPED_FUNGUS, registerRoseGoldPotted("warped_fungus", () -> Blocks.WARPED_FUNGUS));
        ROSE_GOLD_POTTED.put(Blocks.CRIMSON_ROOTS, registerRoseGoldPotted("crimson_roots", () -> Blocks.CRIMSON_ROOTS));
        ROSE_GOLD_POTTED.put(Blocks.WARPED_ROOTS, registerRoseGoldPotted("warped_roots", () -> Blocks.WARPED_ROOTS));
        ROSE_GOLD_POTTED.put(Blocks.AZALEA, registerRoseGoldPotted("azalea_bush", () -> Blocks.AZALEA));
        ROSE_GOLD_POTTED.put(Blocks.FLOWERING_AZALEA, registerRoseGoldPotted("flowering_azalea_bush", () -> Blocks.FLOWERING_AZALEA));
    }

    private static BlockBehaviour.Properties flowerPotProperties() {
        return BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    private static DeferredHolder<Block, Block> registerRoseGoldPotted(String plant, Supplier<Block> content) {
        return BLOCKS.register("rose_gold_potted_" + plant, () -> new FlowerPotBlock(
                () -> (FlowerPotBlock) ROSE_GOLD_FLOWER_POT.get(), content, flowerPotProperties()));
    }

    public static final DeferredHolder<Block, Block> SILVER_PRESSURE_PLATE = registerBlock("silver_pressure_plate",
            () -> new SilverPressurePlateBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .noCollission()
                    .strength(0.5f)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> EXPLOSIVE_BARREL = registerBlock("explosive_barrel",
            () -> new ExplosiveBarrelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2.5f, 5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)));

    private static BlockBehaviour.Properties argentiteProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_GRAY)
                .strength(1.5f, 6f)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    public static final DeferredHolder<Block, Block> ARGENTITE = registerBlock("argentite",
            () -> new Block(argentiteProperties()));
    public static final DeferredHolder<Block, Block> ARGENTITE_STAIRS = registerBlock("argentite_stairs",
            () -> new StairBlock(ARGENTITE.get().defaultBlockState(), argentiteProperties()));
    public static final DeferredHolder<Block, Block> ARGENTITE_SLAB = registerBlock("argentite_slab",
            () -> new SlabBlock(argentiteProperties()));
    public static final DeferredHolder<Block, Block> ARGENTITE_WALL = registerBlock("argentite_wall",
            () -> new WallBlock(argentiteProperties().forceSolidOn()));

    public static final DeferredHolder<Block, Block> POLISHED_ARGENTITE = registerBlock("polished_argentite",
            () -> new Block(argentiteProperties()));
    public static final DeferredHolder<Block, Block> POLISHED_ARGENTITE_STAIRS = registerBlock("polished_argentite_stairs",
            () -> new StairBlock(POLISHED_ARGENTITE.get().defaultBlockState(), argentiteProperties()));
    public static final DeferredHolder<Block, Block> POLISHED_ARGENTITE_SLAB = registerBlock("polished_argentite_slab",
            () -> new SlabBlock(argentiteProperties()));

    public static final BlockSetType SILVER_SET = BlockSetType.register(new BlockSetType("silverandcinder:silver", true, true, false,
            BlockSetType.PressurePlateSensitivity.MOBS, SoundType.METAL,
            SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
            SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));

    public static final DeferredHolder<Block, Block> SILVER_DOOR = registerBlock("silver_door",
            () -> new DoorBlock(SILVER_SET, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> SILVER_TRAPDOOR = registerBlock("silver_trapdoor",
            () -> new TrapDoorBlock(SILVER_SET, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, type) -> false)));

    public static final DeferredHolder<Block, Block> SILVER_LANTERN = registerBlock("silver_lantern",
            () -> new LanternBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(3.5f)
                    .sound(SoundType.LANTERN)
                    .lightLevel(state -> 13)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> ROSE_GOLD_LANTERN = registerBlock("rose_gold_lantern",
            () -> new LanternBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(3.5f)
                    .sound(SoundType.LANTERN)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> SILVER_CHAIN = registerBlock("silver_chain",
            () -> new ChainBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(4f, 5f)
                    .sound(SoundType.CHAIN)
                    .noOcclusion()));

    public static final DeferredHolder<Block, Block> ROSE_GOLD_CHAIN = registerBlock("rose_gold_chain",
            () -> new ChainBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(4f, 5f)
                    .sound(SoundType.CHAIN)
                    .noOcclusion()));

    public static final DeferredHolder<Block, Block> BLACK_BRONZE_LANTERN = registerBlock("black_bronze_lantern",
            () -> new LanternBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(5f, 8f)
                    .sound(SoundType.LANTERN)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> BLACK_BRONZE_CHAIN = registerBlock("black_bronze_chain",
            () -> new ChainBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(5.5f, 8f)
                    .sound(SoundType.CHAIN)
                    .noOcclusion()));

    public static final DeferredHolder<Block, Block> NETHER_QUARTZ_GEODE_BLOCK = registerBlock("nether_quartz_geode_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(ModSounds.NETHER_QUARTZ)));

    public static final DeferredHolder<Block, Block> BUDDING_NETHER_QUARTZ = registerBlock("budding_nether_quartz",
            () -> new com.kaci.silverandcinder.block.BuddingNetherQuartzBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .randomTicks()
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(ModSounds.NETHER_QUARTZ)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> NETHER_QUARTZ_CLUSTER = registerBlock("nether_quartz_cluster",
            () -> new net.minecraft.world.level.block.AmethystClusterBlock(7, 3, quartzBudProperties(3)));
    public static final DeferredHolder<Block, Block> LARGE_NETHER_QUARTZ_BUD = registerBlock("large_nether_quartz_bud",
            () -> new net.minecraft.world.level.block.AmethystClusterBlock(5, 3, quartzBudProperties(2)));
    public static final DeferredHolder<Block, Block> MEDIUM_NETHER_QUARTZ_BUD = registerBlock("medium_nether_quartz_bud",
            () -> new net.minecraft.world.level.block.AmethystClusterBlock(4, 3, quartzBudProperties(1)));
    public static final DeferredHolder<Block, Block> SMALL_NETHER_QUARTZ_BUD = registerBlock("small_nether_quartz_bud",
            () -> new net.minecraft.world.level.block.AmethystClusterBlock(3, 4, quartzBudProperties(1)));

    private static BlockBehaviour.Properties quartzBudProperties(int light) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.QUARTZ)
                .forceSolidOn()
                .noOcclusion()
                .strength(1.5f)
                .sound(ModSounds.NETHER_QUARTZ_BUD)
                .lightLevel(state -> light)
                .pushReaction(PushReaction.DESTROY);
    }

    public static final DeferredHolder<Block, Block> PIEZOELECTRIC_BLOCK = registerBlock("piezoelectric_block",
            () -> new PiezoelectricBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(1.5f, 6f)
                    .requiresCorrectToolForDrops()
                    .lightLevel(PiezoelectricBlock::lightLevel)
                    .sound(SoundType.METAL)));

    public static final DeferredHolder<Block, Block> NETHER_PYTHRACITE_ORE = registerBlock("nether_pythracite_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NETHER)
                    .strength(3f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHER_ORE)));

    public static final DeferredHolder<Block, Block> BLACKSTONE_PYTHRACITE_ORE = registerBlock("blackstone_pythracite_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(3f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredHolder<Block, Block> PYTHRACITE_BLOCK = BLOCKS.register("pythracite_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(5f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredHolder<Item, Item> PYTHRACITE_BLOCK_ITEM = ModItems.ITEMS.register("pythracite_block",
            () -> new FuelBlockItem(PYTHRACITE_BLOCK.get(), new Item.Properties(), 10 * ModItems.PYTHRACITE_BURN_TIME));

    private static <T extends Block> DeferredHolder<Block, T> registerBlock(String name, Supplier<T> block) {
        DeferredHolder<Block, T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}