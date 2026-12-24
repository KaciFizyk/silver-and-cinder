package com.kaci.silverandcinder.worldgen.structure;

import com.kaci.silverandcinder.ModTags;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public enum MineWood implements StringRepresentable {
    SPRUCE("spruce"),
    OAK("oak"),
    CHERRY("cherry");

    public static final Codec<MineWood> CODEC = StringRepresentable.fromEnum(MineWood::values);

    private final String name;

    MineWood(String name) {
        this.name = name;
    }

    static MineWood of(Holder<Biome> biome) {
        if (biome.is(ModTags.SILVER_MINE_CHERRY_WOOD)) return CHERRY;
        if (biome.is(ModTags.SILVER_MINE_OAK_WOOD)) return OAK;
        return SPRUCE;
    }

    static MineWood byName(String name) {
        for (MineWood wood : values()) if (wood.name.equals(name)) return wood;
        return SPRUCE;
    }

    public BlockState convert(BlockState state) {
        if (this == SPRUCE) return state;
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (!id.getPath().contains(SPRUCE.name)) return state;
        ResourceLocation target = id.withPath(id.getPath().replace(SPRUCE.name, name));
        if (!BuiltInRegistries.BLOCK.containsKey(target)) return state;
        Block block = BuiltInRegistries.BLOCK.get(target);
        return block.withPropertiesOf(state);
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
