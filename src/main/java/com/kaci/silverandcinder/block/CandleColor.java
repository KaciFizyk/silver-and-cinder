package com.kaci.silverandcinder.block;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

public enum CandleColor {
    NONE("none", null),
    PLAIN("candle", Blocks.CANDLE),
    WHITE("white_candle", Blocks.WHITE_CANDLE),
    ORANGE("orange_candle", Blocks.ORANGE_CANDLE),
    MAGENTA("magenta_candle", Blocks.MAGENTA_CANDLE),
    LIGHT_BLUE("light_blue_candle", Blocks.LIGHT_BLUE_CANDLE),
    YELLOW("yellow_candle", Blocks.YELLOW_CANDLE),
    LIME("lime_candle", Blocks.LIME_CANDLE),
    PINK("pink_candle", Blocks.PINK_CANDLE),
    GRAY("gray_candle", Blocks.GRAY_CANDLE),
    LIGHT_GRAY("light_gray_candle", Blocks.LIGHT_GRAY_CANDLE),
    CYAN("cyan_candle", Blocks.CYAN_CANDLE),
    PURPLE("purple_candle", Blocks.PURPLE_CANDLE),
    BLUE("blue_candle", Blocks.BLUE_CANDLE),
    BROWN("brown_candle", Blocks.BROWN_CANDLE),
    GREEN("green_candle", Blocks.GREEN_CANDLE),
    RED("red_candle", Blocks.RED_CANDLE),
    BLACK("black_candle", Blocks.BLACK_CANDLE);

    private final String id;
    private final Block candle;

    CandleColor(String id, @Nullable Block candle) {
        this.id = id;
        this.candle = candle;
    }

    public String id() {
        return id;
    }

    public ItemStack toStack() {
        return candle == null ? ItemStack.EMPTY : new ItemStack(candle);
    }

    @Nullable
    public static CandleColor fromItem(ItemStack stack) {
        if (stack.isEmpty()) return null;
        Item item = stack.getItem();
        for (CandleColor c : values()) {
            if (c.candle != null && c.candle.asItem() == item) return c;
        }
        return null;
    }

    public static CandleColor fromBlock(Block block) {
        for (CandleColor c : values()) {
            if (c.candle == block) return c;
        }
        return PLAIN;
    }

    public static CandleColor byId(String id) {
        for (CandleColor c : values()) {
            if (c.id.equals(id)) return c;
        }
        return NONE;
    }
}
