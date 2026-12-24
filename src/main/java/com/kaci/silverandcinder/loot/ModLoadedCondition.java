package com.kaci.silverandcinder.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.kaci.silverandcinder.ModLootModifiers;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.Serializer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.fml.ModList;

public record ModLoadedCondition(String mod) implements LootItemCondition {
    public static final Serializer<ModLoadedCondition> SERIALIZER = new Serializer<>() {
        @Override
        public void serialize(JsonObject json, ModLoadedCondition condition, JsonSerializationContext context) {
            json.addProperty("mod", condition.mod());
        }

        @Override
        public ModLoadedCondition deserialize(JsonObject json, JsonDeserializationContext context) {
            return new ModLoadedCondition(GsonHelper.getAsString(json, "mod"));
        }
    };

    @Override
    public LootItemConditionType getType() {
        return ModLootModifiers.MOD_LOADED.get();
    }

    @Override
    public boolean test(LootContext context) {
        return ModList.get().isLoaded(mod);
    }
}
