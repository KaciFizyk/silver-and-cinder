package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class FractionalSwordItem extends SwordItem {
    public FractionalSwordItem(Tier tier, float damage, float speed, Properties props) {
        super(tier, props.attributes(ToolAttributes.create(damage, speed)));
    }
}
