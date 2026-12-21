package com.kaci.silverandcinder;

import com.kaci.silverandcinder.item.custom.ArmorBonus;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
    SILVER("silver", 12, new int[]{2, 5, 4, 2}, 20,
            SoundEvents.ARMOR_EQUIP_IRON, 0f, 0f,
            () -> Ingredient.of(ModItems.SILVER_INGOT.get()),
            List.of()),

    ROSE_GOLD("rose_gold", 9, new int[]{2, 5, 3, 1}, 24,
    SoundEvents.ARMOR_EQUIP_GOLD, 0f, 0f,
            () -> Ingredient.of(ModItems.ROSE_GOLD_INGOT.get()),
            List.of()),

    BLACK_BRONZE("black_bronze", 26, new int[]{3, 7, 5, 3}, 22,
            SoundEvents.ARMOR_EQUIP_IRON, 1f, 0.05f,
            () -> Ingredient.of(ModItems.BLACK_BRONZE_INGOT.get()),
            List.of(ArmorBonus.add(ModAttributes.BLAST_RESISTANCE, 5))),

    BLAZESTEEL("blazesteel", 28, new int[]{3, 8, 6, 3}, 10,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0f,
            () -> Ingredient.of(ModItems.BLAZESTEEL_INGOT.get()),
            List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 10))),

    CINDERSTEEL("cindersteel", 32, new int[]{3, 8, 6, 3}, 15,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 3f, 0.1f,
            () -> Ingredient.of(Items.NETHERITE_INGOT),
            List.of(ArmorBonus.add(ModAttributes.FIRE_RESISTANCE, 15)));

    private static final int[] BASE_DURABILITY = {12, 16, 15, 13};

    private final String name;
    private final int durabilityMultiplier;
    private final int[] protectionAmounts;
    private final int enchantmentValue;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;
    private final List<ArmorBonus> bonuses;

    ModArmorMaterials(String name, int durabilityMultiplier, int[] protectionAmounts,
                      int enchantmentValue, SoundEvent equipSound, float toughness,
                      float knockbackResistance, Supplier<Ingredient> repairIngredient,
                      List<ArmorBonus> bonuses) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.protectionAmounts = protectionAmounts;
        this.enchantmentValue = enchantmentValue;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
        this.bonuses = bonuses;
    }

    public List<ArmorBonus> getBonuses() {
        return bonuses;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return BASE_DURABILITY[type.ordinal()] * durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return protectionAmounts[type.ordinal()];
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public String getName() {
        return SilverAndCinder.MODID + ":" + name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}