package com.kaci.silverandcinder.item.custom;

import com.kaci.silverandcinder.ModArmorMaterials;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.List;

public class ModArmorItem extends ArmorItem {
    private final List<ArmorBonus> bonuses;
    private ItemAttributeModifiers modifiers;

    public ModArmorItem(ModArmorMaterials material, Type type, Properties properties) {
        super(material.holder(), type, properties.durability(material.durability(type)));
        this.bonuses = material.getBonuses();
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        if (bonuses.isEmpty()) return super.getDefaultAttributeModifiers();
        if (modifiers == null) {
            ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
            super.getDefaultAttributeModifiers().modifiers()
                    .forEach(e -> builder.add(e.attribute(), e.modifier(), e.slot()));
            EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(getEquipmentSlot());
            for (ArmorBonus bonus : bonuses) {
                ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID,
                        "armor." + bonus.attribute().unwrapKey().map(k -> k.location().getPath()).orElse("bonus")
                                + "." + getType().getName());
                builder.add(bonus.attribute(), new AttributeModifier(id, bonus.amount(), bonus.operation()), group);
            }
            modifiers = builder.build();
        }
        return modifiers;
    }
}
