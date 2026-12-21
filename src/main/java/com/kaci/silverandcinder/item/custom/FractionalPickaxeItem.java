package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

public class FractionalPickaxeItem extends PickaxeItem {
    public FractionalPickaxeItem(Tier tier, float damage, float speed, Properties props) {
        super(tier, props.attributes(ToolAttributes.create(damage, speed)));
    }
}
