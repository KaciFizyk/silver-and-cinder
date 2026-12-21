package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Tier;

public class FractionalHoeItem extends HoeItem {
    public FractionalHoeItem(Tier tier, float damage, float speed, Properties props) {
        super(tier, props.attributes(ToolAttributes.create(damage, speed)));
    }
}
