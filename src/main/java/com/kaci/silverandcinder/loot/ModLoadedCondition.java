package com.kaci.silverandcinder.loot;

import com.kaci.silverandcinder.ModLootModifiers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.fml.ModList;

public record ModLoadedCondition(String mod) implements LootItemCondition {
    public static final MapCodec<ModLoadedCondition> CODEC =
            Codec.STRING.fieldOf("mod").xmap(ModLoadedCondition::new, ModLoadedCondition::mod);

    @Override
    public LootItemConditionType getType() {
        return ModLootModifiers.MOD_LOADED.get();
    }

    @Override
    public boolean test(LootContext context) {
        return ModList.get().isLoaded(mod);
    }
}
