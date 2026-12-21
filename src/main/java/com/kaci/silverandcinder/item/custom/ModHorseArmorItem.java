package com.kaci.silverandcinder.item.custom;

import com.kaci.silverandcinder.ModArmorMaterials;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.List;

public class ModHorseArmorItem extends AnimalArmorItem {

    private final List<ArmorBonus> bonuses;
    private ItemAttributeModifiers modifiers;

    public ModHorseArmorItem(ModArmorMaterials material, Properties properties, List<ArmorBonus> bonuses) {
        super(material.holder(), BodyType.EQUESTRIAN, false, properties.stacksTo(1));
        this.bonuses = bonuses;
    }

    public List<ArmorBonus> getBonuses() {
        return bonuses;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        if (bonuses.isEmpty()) return super.getDefaultAttributeModifiers();
        if (modifiers == null) {
            ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
            super.getDefaultAttributeModifiers().modifiers()
                    .forEach(e -> builder.add(e.attribute(), e.modifier(), e.slot()));
            for (ArmorBonus bonus : bonuses) {
                ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID,
                        "horse_armor." + bonus.attribute().unwrapKey().map(k -> k.location().getPath()).orElse("bonus"));
                builder.add(bonus.attribute(), new AttributeModifier(id, bonus.amount(), bonus.operation()),
                        EquipmentSlotGroup.BODY);
            }
            modifiers = builder.build();
        }
        return modifiers;
    }



}
