package com.kaci.silverandcinder.loot;

import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.resources.ResourceLocation;

public final class RoseGoldBartering {
    private RoseGoldBartering() {}

    public static final ResourceLocation LOOT_TABLE = new ResourceLocation(SilverAndCinder.MODID, "gameplay/rose_gold_bartering");

    public static final ThreadLocal<Boolean> PAID_WITH_ROSE_GOLD = ThreadLocal.withInitial(() -> false);
}
