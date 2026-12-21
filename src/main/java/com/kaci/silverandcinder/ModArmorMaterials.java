package com.kaci.silverandcinder;

import com.kaci.silverandcinder.item.custom.ArmorBonus;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public enum ModArmorMaterials {
    SILVER("silver", 12, new int[]{2, 5, 4, 2}, 8, 20, SoundEvents.ARMOR_EQUIP_IRON, 0f, 0f,
            () -> Ingredient.of(ModItems.SILVER_INGOT.get()), List.of()),
    ROSE_GOLD("rose_gold", 9, new int[]{2, 5, 3, 1}, 7, 24, SoundEvents.ARMOR_EQUIP_GOLD, 0f, 0f,
            () -> Ingredient.of(ModItems.ROSE_GOLD_INGOT.get()), List.of()),
    BLACK_BRONZE("black_bronze", 26, new int[]{3, 7, 5, 3}, 10, 22, SoundEvents.ARMOR_EQUIP_IRON, 1f, 0.05f,
            () -> Ingredient.of(ModItems.BLACK_BRONZE_INGOT.get()),
            List.of(ArmorBonus.add(ModAttributes.BLAST_RESISTANCE, 5))),
    BLAZESTEEL("blazesteel", 28, new int[]{3, 8, 6, 3}, 11, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0f,
            () -> Ingredient.of(ModItems.BLAZESTEEL_INGOT.get()),
            List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 10))),
    CINDERSTEEL("cindersteel", 32, new int[]{3, 8, 6, 3}, 17, 15, SoundEvents.ARMOR_EQUIP_NETHERITE, 3f, 0.1f,
            () -> Ingredient.of(Items.NETHERITE_INGOT),
            List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 15)));

    private final int durabilityMultiplier;
    private final List<ArmorBonus> bonuses;
    private final DeferredHolder<ArmorMaterial, ArmorMaterial> holder;

    ModArmorMaterials(String name, int durabilityMultiplier, int[] protection, int horseProtection,
                      int enchantmentValue, Holder<SoundEvent> equipSound, float toughness,
                      float knockbackResistance, Supplier<Ingredient> repairIngredient, List<ArmorBonus> bonuses) {
        this.durabilityMultiplier = durabilityMultiplier;
        this.bonuses = bonuses;
        this.holder = Registry.register(name, () -> {
            EnumMap<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
            defense.put(ArmorItem.Type.HELMET, protection[0]);
            defense.put(ArmorItem.Type.CHESTPLATE, protection[1]);
            defense.put(ArmorItem.Type.LEGGINGS, protection[2]);
            defense.put(ArmorItem.Type.BOOTS, protection[3]);
            defense.put(ArmorItem.Type.BODY, horseProtection);
            return new ArmorMaterial(defense, enchantmentValue, equipSound, repairIngredient,
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, name))),
                    toughness, knockbackResistance);
        });
    }

    public Holder<ArmorMaterial> holder() {
        return holder;
    }

    public int durability(ArmorItem.Type type) {
        int base = switch (type) {
            case HELMET -> 12;
            case CHESTPLATE -> 16;
            case LEGGINGS -> 15;
            case BOOTS -> 13;
            case BODY -> 16;
        };
        return base * durabilityMultiplier;
    }

    public List<ArmorBonus> getBonuses() {
        return bonuses;
    }

    public static void register(IEventBus eventBus) {
        Registry.ARMOR_MATERIALS.register(eventBus);
    }

    private static final class Registry {
        static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
                DeferredRegister.create(Registries.ARMOR_MATERIAL, SilverAndCinder.MODID);

        static DeferredHolder<ArmorMaterial, ArmorMaterial> register(String name, Supplier<ArmorMaterial> sup) {
            return ARMOR_MATERIALS.register(name, sup);
        }
    }
}
